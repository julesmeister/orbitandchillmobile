# Astrocartography Positioning Investigation

## Overview
This document tracks the investigation into positioning/overlay issues with astrocartography lines on MapLibre.

**Status:** 🔍 IN PROGRESS  
**Last Updated:** April 23, 2026  
**Files Investigated:** 8 core files

---

## 🔴 CRITICAL ISSUES IDENTIFIED

### 1. Antimeridian Crossing (MOST LIKELY CULPRIT)
**Problem:** Lines crossing the 180°/-180° longitude boundary (antimeridian) are not being split properly for MapLibre rendering.

**Evidence:**
- `AstrocartographyService.kt:295-300` - Longitude normalized to `-180..+180` range
- `Globe3DMapCard.kt:139-183` - Lines added as continuous coordinate lists
- MapLibre GeoJSON lines that jump from +179° to -179° will render incorrectly across the entire map

**Impact:** HIGH - Causes lines to appear in wrong locations or stretch incorrectly

**Test Case:**
- Find a planet with MC line near 180° longitude (e.g., 179°E)
- The line should appear near the right edge of the map
- If bug exists: line will stretch across entire map or appear on wrong side

**Fix Required:**
```kotlin
// Split lines that cross antimeridian into two segments
fun splitLineAtAntimeridian(coordinates: List<AstroLinePoint>): List<List<AstroLinePoint>> {
    val segments = mutableListOf<MutableList<AstroLinePoint>>()
    var currentSegment = mutableListOf<AstroLinePoint>()
    
    coordinates.forEachIndexed { index, point ->
        if (index > 0) {
            val prev = coordinates[index - 1]
            val delta = abs(point.lng - prev.lng)
            
            if (delta > 180) {
                // Antimeridian crossing detected
                // Split and add both segments
                val splitPoint = calculateAntimeridianIntersection(prev, point)
                currentSegment.add(splitPoint)
                segments.add(currentSegment)
                
                currentSegment = mutableListOf()
                currentSegment.add(splitPoint.copy(lng = if (point.lng > 0) 180.0 else -180.0))
            }
        }
        currentSegment.add(point)
    }
    
    segments.add(currentSegment)
    return segments
}
```

---

### 2. Coordinate Order Verification
**Problem:** Potential confusion between `lat,lng` vs `lng,lat` order in different contexts.

**Evidence:**
- `AstroLinePoint` data class: `lat, lng` order (✅ CORRECT for data model)
- `Globe3DView.kt:120-123` - GeoJSON adds `lng, lat` (✅ CORRECT for GeoJSON spec)
- `AstroMapCanvas2D.kt:261-262` - Canvas uses `point.lng, point.lat` (✅ CORRECT)

**Status:** ✅ VERIFIED - Coordinate order is consistent

**Action:** None required - coordinate order is correct throughout the codebase

---

### 3. GMST (Greenwich Mean Sidereal Time) Calculation
**Problem:** The simplified GMST formula may not match standard astronomical calculations.

**Evidence:**
```kotlin
// AstrocartographyService.kt:135-144
var gmst = 280.46061837 +
           360.98564736629 * (jd - 2451545.0) +
           0.000387933 * T * T -
           T * T * T / 38710000.0
gmst = gmst % 360.0
```

**Issues:**
1. Formula doesn't account for nutation corrections
2. No DUT1 (UT1-UTC) correction
3. Returns hours (division by 15.0) but used directly in degree calculations

**Verification Steps:**
1. Compare GMST output with known astronomical almanac values
2. Test with J2000.0 epoch (should give known reference value)
3. Check if `gmst % 360` normalization preserves correct sign

**Test Case:**
- Date: January 1, 2000, 12:00 UTC (J2000.0)
- Expected GMST: ~18.6974 hours (or ~280.46 degrees)
- Actual: Check debug output

---

### 4. MC/IC Longitude Calculation
**Problem:** MC longitude formula may have sign issues.

**Evidence:**
```kotlin
// AstrocartographyService.kt:160
val mcLongitude = 15.0 * (planetRA - gmst)
```

**Question:** Is this formula producing correct longitudes?

**Standard Formula:**
- MC Longitude = Local Sidereal Time converted to degrees
- LST = GMST + longitude (for observer)
- MC = LST in degrees = 15 × LST (hours)

**But here:** Using planet RA instead of LST

**Analysis:**
- Planet RA is the "celestial longitude" in equatorial coordinates
- MC is where the planet culminates (highest point)
- At culmination: LST = planet RA
- Therefore: MC longitude = 15 × (planet RA - GMST) gives offset from Greenwich

**Status:** ⚠️ REQUIRES VERIFICATION

**Test Case:**
- For an observer at Greenwich (0° longitude):
  - If planet RA = GMST, MC should be at 0° (Greenwich)
  - If planet RA = GMST + 1 hour, MC should be at 15°E
  - If planet RA = GMST - 1 hour, MC should be at 15°W

---

### 5. AC/DC Rising/Setting Calculations
**Problem:** Hour angle calculation may have issues at high latitudes.

**Evidence:**
```kotlin
// AstrocartographyService.kt:261-268
val cosH = -tan(latRad) * tan(decRad)
if (abs(cosH) > 1.0) {
    return null  // Planet doesn't rise/set at this latitude
}
val H = acos(cosH)
```

**Issues:**
1. Circumpolar check may be too restrictive
2. When `abs(cosH) > 1.0`, the planet is circumpolar, but this check might be excluding valid edge cases
3. Step size variation (0.25° vs 0.5°) at high latitudes is good but may still miss precision

**Status:** ⚠️ NEEDS TESTING

---

### 6. Paran Intersection Calculation
**Problem:** Paran coordinates may be incorrectly calculated due to longitude wrapping.

**Evidence:**
```kotlin
// ParanCalculator.kt:229-262
calculateSegmentIntersection() uses linear interpolation
// but doesn't account for longitude wrapping at antimeridian
```

**Specific Issues:**
1. `calculateSegmentIntersection()` uses Cartesian math on spherical coordinates
2. When two points are on opposite sides of the antimeridian (e.g., 179°E and -179°W = 179°W), the linear interpolation is wrong
3. Distance calculation `couldIntersect()` uses simple min/max which fails at antimeridian

**Impact:** Paran locations may be offset significantly, especially near the Pacific Ocean

**Fix Required:**
- Normalize longitudes before segment intersection calculations
- Handle antimeridian wraparound in the `couldIntersect` function

---

## 🟡 MEDIUM PRIORITY ISSUES

### 7. Observer Location for Equatorial Coordinates
**Problem:** Using birth location as observer for equatorial coordinates.

**Evidence:**
```kotlin
// AstrocartographyService.kt:109-113
val observer = Observer(birthLat, birthLng, 0.0)
val equator = equator(body, time, observer, EquatorEpoch.OfDate, Aberration.Corrected)
```

**Question:** Should equatorial coordinates be independent of observer location?

**Analysis:**
- Right Ascension and Declination are theoretically independent of observer
- However, topocentric parallax (observer position on Earth's surface) can cause slight differences
- For planets, this difference is minimal (~arcseconds)
- For Moon, can be significant (~1 arcminute)

**Status:** Minor issue - unlikely to cause visible positioning errors

---

### 8. Coordinate Precision in GeoJSON
**Problem:** Floating point precision may cause rendering artifacts.

**Evidence:**
```kotlin
// Globe3DView.kt:114-133
val geoJson = JsonObject().apply {
    // ... creating GeoJSON with doubles
}
```

**Issue:** Double precision coordinates may not round-trip correctly through GeoJSON serialization.

**Status:** Low priority - unlikely to cause major positioning issues

---

## ✅ VERIFIED AS CORRECT

| Item | Status | Notes |
|------|--------|-------|
| GeoJSON coordinate order | ✅ | [lng, lat] format correct per GeoJSON spec |
| Canvas coordinate mapping | ✅ | 2D canvas correctly maps -180..+180 to 0..width |
| Paran strength calculation | ✅ | Major/minor classification is correct |
| Line type filtering | ✅ | MC/IC/AC/DC filtering works correctly |
| Planet color consistency | ✅ | Colors match between filter chips and lines |

---

## 📋 INVESTIGATION CHECKLIST

### Phase 1: Antimeridian Issues (HIGHEST PRIORITY)
- [ ] Add logging to track when lines cross antimeridian
- [ ] Identify all planets with MC/IC/AC/DC lines near ±180° longitude
- [ ] Test render with antimeridian-crossing lines
- [ ] Implement line splitting at antimeridian
- [ ] Verify paran calculation handles antimeridian correctly

### Phase 2: Calculation Verification
- [ ] Create unit tests for GMST calculation with known reference dates
- [ ] Verify MC longitude formula with astronomical reference
- [ ] Test AC/DC calculation for known rising/setting times
- [ ] Compare calculated line positions with external astrocartography software
- [ ] Validate paran intersections with manual calculations

### Phase 3: Visualization Debugging
- [ ] Add debug overlay showing coordinate values at line points
- [ ] Implement tap-to-show-coordinate feature for debugging
- [ ] Create "expert mode" that displays raw RA/Dec/LST values
- [ ] Add visual grid overlay showing 15° longitude increments
- [ ] Test with known reference charts (celebrity birth charts with published relocations)

### Phase 4: Integration Testing
- [ ] Test with birth locations in different hemispheres
- [ ] Test with birth times spanning different sidereal days
- [ ] Verify paran locations match expected "power zones"
- [ ] Compare line positions between 2D canvas and MapLibre globe
- [ ] Validate against professional astrocartography software (Astro.com, etc.)

---

## 🔧 QUICK FIXES TO TRY

### Fix 1: Antimeridian Line Splitting
**File:** `Globe3DMapCard.kt`
**Location:** After line 139, before calling `addPlanetaryLine`
**Change:** Split coordinate lists that cross antimeridian

### Fix 2: GMST Verification
**File:** `AstrocartographyService.kt`
**Location:** Line 135-144
**Action:** Add debug logging to output GMST value
```kotlin
val gmst = calculateGMST(time)
Log.d("AstroCarto", "GMST for $time: $gmst hours")
```

### Fix 3: MC Longitude Debug
**File:** `AstrocartographyService.kt`
**Location:** Line 160-161
**Action:** Add verification logging
```kotlin
val mcLongitude = 15.0 * (planetRA - gmst)
val normalizedMC = normalizeLongitude(mcLongitude)
Log.d("AstroCarto", "Planet $planetName: RA=$planetRA, GMST=$gmst, MC=$normalizedMC")
```

---

## 📁 RELEVANT FILES

### Core Calculation Files
| File | Lines | Purpose |
|------|-------|---------|
| `AstrocartographyService.kt` | 1-568 | Main calculation engine - MC/IC/AC/DC lines |
| `ParanCalculator.kt` | 1-320 | Paran intersection calculations |
| `AstrocartographyCalculator.kt` | 1-236 | Distance calculations and location analysis |

### UI/Rendering Files
| File | Lines | Purpose |
|------|-------|---------|
| `Globe3DMapCard.kt` | 1-265 | MapLibre 3D globe with line rendering |
| `Globe3DView.kt` | 1-158 | MapLibre integration and GeoJSON generation |
| `AstroMapCanvas2D.kt` | 1-318 | 2D Canvas fallback rendering |

### Data Models
| File | Lines | Purpose |
|------|-------|---------|
| `AstrocartographyModels.kt` | 1-152 | Core data structures |
| `AstrocartographyAnalysisModels.kt` | 1-152 | Analysis results and paran models |
| `AstrocartographyContent.kt` | 1-159 | Main UI component integration |

---

## 🎯 NEXT STEPS

1. **Immediate:** Add debug logging to `AstrocartographyService.kt` to output calculated MC/IC longitudes
2. **Today:** Test with a known chart (e.g., your own) and compare with Astro.com astrocartography map
3. **This Week:** Implement antimeridian line splitting and verify fix
4. **Ongoing:** Create unit tests for calculation accuracy

---

## 🔗 REFERENCE MATERIALS

### Astrocartography Calculation Standards
- MC (Midheaven): Point where planet culminates (highest point in sky)
- IC (Imum Coeli): Opposite MC, 180° away
- AC (Ascendant): Eastern horizon where planet rises
- DC (Descendant): Western horizon where planet sets

### Coordinate Systems
- **Equatorial:** RA (hours 0-24), Dec (degrees -90 to +90)
- **Geographic:** Latitude (-90 to +90), Longitude (-180 to +180)
- **GeoJSON:** [longitude, latitude] order per RFC 7946

### Key Formulas
```
GMST (hours) = 18.697374558 + 24.06570982441908 × D
  where D = days since J2000.0

MC Longitude = 15 × (Planet RA - GMST)  [in degrees]

Hour Angle H = acos(-tan(lat) × tan(dec))
  (for rising/setting calculation)
```

---

**Document Version:** 1.0  
**Created By:** Cascade AI Assistant  
**Purpose:** Track astrocartography positioning investigation and fixes
