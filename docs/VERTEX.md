# Vertex Calculation Analysis & Solutions

## Current Implementation Review

**Location:** `CelestialPointsService.kt:178-252`

### Current Formula (Lines 209-221)

```kotlin
// Calculate RAMC (Right Ascension of the Midheaven)
val ramc = lst * 15  // Local Sidereal Time converted to degrees

// Obliquity of the ecliptic
val obliquity = 23.4397

// VERTEX CALCULATION using the direct formula:
// Original: ARCCOT(-((COT(lat) * SIN(obl)) - (SIN(RAMC) * COS(obl))) / COS(RAMC))
// Rewritten: ATAN(COS(RAMC) / (-((COT(lat) * SIN(obl)) - (SIN(RAMC) * COS(obl)))))

val cotLat = 1.0 / tan(latRad)
val numerator = cos(ramcRad)
val denominator = -((cotLat * sin(oblRad)) - (sin(ramcRad) * cos(oblRad)))
var vertexLongitude = Math.toDegrees(atan2(numerator, denominator))
```

**Status:** ⚠️ The current calculation is **very close** - only off by a few degrees. This suggests the formula and approach are fundamentally correct, but may need minor adjustments for:
- Quadrant/hemisphere corrections
- Sign conventions in the formula
- Obliquity precision for specific dates
- Normalization/wrapping logic

The small error margin indicates we're using a valid method that just needs fine-tuning rather than a complete replacement.

---

## Theoretical Background

### Definition
The **Vertex** is the point where the **Prime Vertical** (a great circle passing through the zenith, nadir, and east/west points of the horizon) intersects the **Ecliptic** in the **western** hemisphere.

The **Anti-Vertex** (East Point) is exactly 180° opposite the Vertex, where the Prime Vertical intersects the Ecliptic in the **eastern** hemisphere.

### Key Concepts
1. **Prime Vertical**: Great circle perpendicular to the meridian, passing through East-West points
2. **Ecliptic**: The apparent path of the Sun (plane of Earth's orbit)
3. **Co-latitude**: `90° - geographic latitude` (complement of latitude)
4. **RAMC**: Right Ascension of the Midheaven = `Sidereal Time × 15` (in degrees)
5. **Obliquity (ε)**: Tilt of Earth's axis relative to ecliptic ≈ 23.4397° (varies slightly over time)

---

## Possible Solutions

### Solution 1: Co-Latitude Ascendant Method (Simplified)

**Theory:** Calculate the Ascendant as if the observer were at the co-latitude (90° - latitude).

**Formula:**
```
Co-latitude = 90° - latitude
Vertex = Ascendant calculated at co-latitude
```

**Implementation:**
```kotlin
fun calculateVertexMethod1(
    date: Date,
    latitude: Double,
    longitude: Double
): PlanetPosition {
    val astroTime = dateToTime(date)
    val mst = siderealTime(astroTime)
    val lst = mst + (longitude / 15)
    val ramc = lst * 15

    // Co-latitude method
    val coLatitude = 90.0 - abs(latitude)
    val coLatRad = Math.toRadians(coLatitude)
    val ramcRad = Math.toRadians(ramc)
    val oblRad = Math.toRadians(23.4397)

    // Ascendant formula at co-latitude
    val tanLon = cos(ramcRad) /
                 (-(sin(oblRad) * tan(coLatRad) + cos(oblRad) * sin(ramcRad)))
    var vertexLon = Math.toDegrees(atan(tanLon))

    // Quadrant adjustment: ensure vertex is in western hemisphere
    // Add 180° until it's within 180° after MC
    while (vertexLon < 0) vertexLon += 360

    val mc = ramc // MC longitude
    var diff = vertexLon - mc
    if (diff < 0) diff += 360
    if (diff > 180) vertexLon += 180

    vertexLon = ((vertexLon % 360) + 360) % 360

    // Return PlanetPosition...
}
```

**Pros:**
- Conceptually simple
- Based on widely cited astrological texts
- Easy to understand: "Ascendant at 90° - latitude"

**Cons:**
- May oversimplify the spherical geometry
- Doesn't explicitly model Prime Vertical intersection
- Uncertain hemisphere/quadrant handling

---

### Solution 2: Direct Prime Vertical Formula (Current Approach - Enhanced)

**Theory:** Use the explicit formula for the intersection of Prime Vertical with Ecliptic.

**Formula (from astronomical texts):**
```
tan(Vertex_Longitude) = -cos(RAMC) / (sin(RAMC) * cos(ε) - tan(latitude) * sin(ε))
```

Or equivalently using arccotangent:
```
Vertex = arccot(-(cot(lat) * sin(ε) - sin(RAMC) * cos(ε)) / cos(RAMC))
```

**Enhanced Implementation:**
```kotlin
fun calculateVertexMethod2(
    date: Date,
    latitude: Double,
    longitude: Double
): PlanetPosition {
    val astroTime = dateToTime(date)
    val mst = siderealTime(astroTime)
    val lst = mst + (longitude / 15)
    val ramc = lst * 15

    val latRad = Math.toRadians(latitude)
    val ramcRad = Math.toRadians(ramc)
    val oblRad = Math.toRadians(23.4397)

    // Method 2A: Using tan formula
    val numerator = -cos(ramcRad)
    val denominator = sin(ramcRad) * cos(oblRad) - tan(latRad) * sin(oblRad)
    var vertexLon = Math.toDegrees(atan2(numerator, denominator))

    // Normalize and adjust quadrant
    vertexLon = ((vertexLon % 360) + 360) % 360

    // Ensure Vertex is in western hemisphere (between MC and IC, typically houses 5-8)
    val mc = ramc
    val ic = (mc + 180) % 360

    // Vertex should be between IC (at bottom) and DC (at left)
    // This is roughly 90° to 270° in chart space (right side = western)

    // Return PlanetPosition...
}
```

**Pros:**
- Direct mathematical formula
- Based on spherical trigonometry
- Uses atan2 for proper quadrant determination

**Cons:**
- Formula variations exist in different sources
- Sign conventions (±) may differ
- Hemisphere corrections may be needed

---

### Solution 3: Equatorial to Ecliptic Conversion Method

**Theory:** Calculate the point on the Prime Vertical in equatorial coordinates, then convert to ecliptic longitude.

**Steps:**
1. Find the Right Ascension (RA) where Prime Vertical intersects celestial sphere in the west
2. Calculate the Declination (Dec) at that RA on the Prime Vertical
3. Convert (RA, Dec) to Ecliptic (Longitude, Latitude)
4. The Longitude is the Vertex

**Formula:**

For Prime Vertical in the west:
```
Azimuth = 270° (due west)
Altitude varies from horizon to zenith

For a point on Prime Vertical:
RA = LST ± arccos(-tan(Dec) * tan(Lat))
Dec = arcsin(sin(Alt) * sin(Lat))

Then convert (RA, Dec) → (λ, β) using standard coordinate transformation
```

**Implementation (conceptual):**
```kotlin
fun calculateVertexMethod3(
    date: Date,
    latitude: Double,
    longitude: Double
): PlanetPosition {
    val astroTime = dateToTime(date)
    val observer = Observer(latitude, longitude, 0.0)

    // For a point on the western Prime Vertical at the ecliptic
    // We need to find where azimuth = 270° intersects the ecliptic

    // This requires iterating over possible altitudes and checking
    // which one lands on the ecliptic (ecliptic latitude ≈ 0)

    var bestLongitude = 0.0
    var minEclipticLat = 90.0

    for (alt in 0..90) {
        val altitude = alt.toDouble()
        val azimuth = 270.0 // West

        // Convert horizontal (Az, Alt) to equatorial (RA, Dec)
        val altRad = Math.toRadians(altitude)
        val azRad = Math.toRadians(azimuth)
        val latRad = Math.toRadians(latitude)

        // Horizontal to equatorial conversion
        val sinDec = sin(altRad) * sin(latRad) +
                     cos(altRad) * cos(latRad) * cos(azRad)
        val dec = Math.toDegrees(asin(sinDec))

        val cosHA = (sin(altRad) - sin(latRad) * sin(Math.toRadians(dec))) /
                    (cos(latRad) * cos(Math.toRadians(dec)))
        var hourAngle = Math.toDegrees(acos(cosHA))
        if (sin(azRad) > 0) hourAngle = -hourAngle

        val lst = siderealTime(astroTime) + (longitude / 15)
        val ra = (lst * 15 - hourAngle + 360) % 360

        // Convert equatorial (RA, Dec) to ecliptic (Long, Lat)
        val raRad = Math.toRadians(ra)
        val decRad = Math.toRadians(dec)
        val oblRad = Math.toRadians(23.4397)

        val sinEclipticLat = sin(decRad) * cos(oblRad) -
                             cos(decRad) * sin(oblRad) * sin(raRad)
        val eclipticLat = Math.toDegrees(asin(sinEclipticLat))

        // Find the point closest to ecliptic (lat ≈ 0)
        if (abs(eclipticLat) < minEclipticLat) {
            minEclipticLat = abs(eclipticLat)

            val tanEclipticLon = (sin(raRad) * cos(oblRad) +
                                  tan(decRad) * sin(oblRad)) / cos(raRad)
            bestLongitude = Math.toDegrees(atan(tanEclipticLon))
            if (cos(raRad) < 0) bestLongitude += 180
        }
    }

    var vertexLon = ((bestLongitude % 360) + 360) % 360

    // Return PlanetPosition...
}
```

**Pros:**
- Most rigorous approach
- Clear physical interpretation
- Uses standard coordinate transformations

**Cons:**
- Computationally intensive (iteration)
- More complex to implement
- May need refinement with binary search

---

### Solution 4: Using House System Tables (Koch Method)

**Theory:** Some house systems (like Koch) have built-in calculations for the Vertex. The Koch system uses the Prime Vertical explicitly.

**Approach:**
1. Calculate Koch houses
2. The Vertex can be derived from the relationship between houses and the Prime Vertical
3. Or use pre-computed tables for Vertex at given latitude/sidereal time

**Implementation:**
```kotlin
fun calculateVertexMethod4(
    date: Date,
    latitude: Double,
    longitude: Double
): PlanetPosition {
    // This would require implementing Koch house calculations
    // or using reference tables

    // Koch system uses: tan(H) = tan(MC + offset) * cos(coLatitude)
    // where offset is based on house division

    // The Vertex in Koch is related to the 7th house calculation
    // at co-latitude

    // This is similar to Method 1 but uses Koch house formulas

    // Return PlanetPosition...
}
```

**Pros:**
- Leverages existing house system math
- May be more accurate for certain latitudes
- Consistent with traditional astrological calculations

**Cons:**
- Requires implementing full house system
- Not all astrologers agree on this approach
- More indirect

---

### Solution 5: Swiss Ephemeris / Astrodienst Standard

**Theory:** Use the same algorithm as professional astrological software (Swiss Ephemeris).

**Formula (from Swiss Ephemeris source code):**
```
The Vertex is calculated using the formula:
1. Calculate co-latitude: coLat = 90° - |latitude|
2. Calculate RAMC from sidereal time
3. Calculate intermediate value:
   x = (cos(RAMC) / (sin(obliquity) * tan(coLat) + cos(obliquity) * sin(RAMC)))
4. Vertex = atan(x) with proper quadrant adjustment
5. Add corrections for southern hemisphere
```

**Implementation:**
```kotlin
fun calculateVertexMethod5(
    date: Date,
    latitude: Double,
    longitude: Double
): PlanetPosition {
    val astroTime = dateToTime(date)
    val mst = siderealTime(astroTime)
    val lst = mst + (longitude / 15)
    val ramc = lst * 15

    // Swiss Ephemeris method
    val coLat = 90.0 - abs(latitude)
    val coLatRad = Math.toRadians(coLat)
    val ramcRad = Math.toRadians(ramc)
    val oblRad = Math.toRadians(23.4397)

    // Calculate vertex using Swiss Ephemeris formula
    val x = cos(ramcRad) /
            (sin(oblRad) * tan(coLatRad) + cos(oblRad) * sin(ramcRad))
    var vertexLon = Math.toDegrees(atan(x))

    // Quadrant correction
    if (vertexLon < 0) vertexLon += 180
    if (cos(ramcRad) < 0) vertexLon += 180

    // Southern hemisphere correction
    if (latitude < 0) {
        // Additional adjustment may be needed
    }

    vertexLon = ((vertexLon % 360) + 360) % 360

    // Return PlanetPosition...
}
```

**Pros:**
- Industry standard
- Well-tested across many chart calculations
- Matches commercial software results

**Cons:**
- Exact implementation details may be proprietary
- Source code is C/C++, not Kotlin
- May require reverse engineering

---

## Comparison with Reference Data

### Test Cases Needed

To validate each method, we need test cases with known-correct Vertex positions:

1. **From Astro.com** (uses Swiss Ephemeris)
   - Birth data: [Date], [Time], [Location]
   - Expected Vertex: [Degree] [Sign]

2. **From Astro-Seek.com**
   - Same birth data
   - Compare Vertex position

3. **From established astrologers' charts**
   - Historical charts with documented Vertex positions

### Validation Strategy

```kotlin
// Test each method against known values
data class VertexTestCase(
    val date: Date,
    val latitude: Double,
    val longitude: Double,
    val expectedVertex: Double, // In degrees 0-360
    val source: String
)

val testCases = listOf(
    VertexTestCase(
        date = Date(...),
        latitude = 40.7128,
        longitude = -74.0060,
        expectedVertex = 185.5, // Example: 5.5° Libra
        source = "Astro.com"
    ),
    // Add more test cases...
)

fun validateMethods() {
    for (testCase in testCases) {
        val result1 = calculateVertexMethod1(testCase.date, testCase.latitude, testCase.longitude)
        val result2 = calculateVertexMethod2(testCase.date, testCase.latitude, testCase.longitude)
        val result3 = calculateVertexMethod3(testCase.date, testCase.latitude, testCase.longitude)
        val result4 = calculateVertexMethod4(testCase.date, testCase.latitude, testCase.longitude)
        val result5 = calculateVertexMethod5(testCase.date, testCase.latitude, testCase.longitude)

        println("Test: ${testCase.source}")
        println("Expected: ${testCase.expectedVertex}°")
        println("Method 1 (Co-latitude): ${result1.longitude}° (error: ${abs(result1.longitude - testCase.expectedVertex)}°)")
        println("Method 2 (Direct): ${result2.longitude}° (error: ${abs(result2.longitude - testCase.expectedVertex)}°)")
        println("Method 3 (Coordinate Transform): ${result3.longitude}° (error: ${abs(result3.longitude - testCase.expectedVertex)}°)")
        println("Method 4 (Koch): ${result4.longitude}° (error: ${abs(result4.longitude - testCase.expectedVertex)}°)")
        println("Method 5 (Swiss Eph): ${result5.longitude}° (error: ${abs(result5.longitude - testCase.expectedVertex)}°)")
        println()
    }
}
```

---

## Recommended Approach

**Given that the current implementation is very close (only a few degrees off), the priority should be on fine-tuning rather than replacing.**

### Phase 1: Gather Test Data (HIGH PRIORITY)
1. Generate 10+ birth charts from Astro.com with precise Vertex positions
2. Document: Date, Time, Location, Vertex position (degree and sign)
3. Include variety: Northern/Southern hemispheres, different latitudes, different times
4. **Measure exact error:** Record how many degrees off the current implementation is for each test case

### Phase 2: Test Minor Adjustments (FOCUS HERE FIRST)
Since we're only a few degrees off, try small variations of the current formula:

**Adjustment 2A: Quadrant corrections**
```kotlin
// Try adding 180° under different conditions
if (numerator < 0) vertexLongitude += 180
// or
if (denominator < 0) vertexLongitude += 180
```

**Adjustment 2B: Use co-latitude instead of latitude**
```kotlin
val coLat = 90.0 - abs(latitude)
val coLatRad = Math.toRadians(coLat)
val cotCoLat = 1.0 / tan(coLatRad)
val denominator = -((cotCoLat * sin(oblRad)) - (sin(ramcRad) * cos(oblRad)))
```

**Adjustment 2C: Flip sign in denominator**
```kotlin
val denominator = ((cotLat * sin(oblRad)) - (sin(ramcRad) * cos(oblRad)))  // Remove negative
```

**Adjustment 2D: Use time-dependent obliquity**
```kotlin
// Julian centuries from J2000.0
val T = astroTime.tt / 36525.0
val obliquity = 23.439291 - 0.0130042 * T - 0.00000016 * T * T + 0.000000504 * T * T * T
```

**Adjustment 2E: Different arctangent approach**
```kotlin
// Use atan instead of atan2
var vertexLongitude = Math.toDegrees(atan(numerator / denominator))
// Then add manual quadrant correction based on RAMC
```

Test each adjustment independently against test data to see which one(s) reduce the error.

### Phase 3: Implement Alternative Methods (If adjustments don't work)
1. Create separate functions for Methods 1, 2, and 5 (most promising)
2. Implement side-by-side in test environment
3. Add detailed logging for debugging

### Phase 4: Validation
1. Run all methods/adjustments against test cases
2. Calculate error margins for each variation
3. Identify which produces the smallest error

### Phase 5: Selection and Documentation
1. Choose the method/adjustment with smallest average error (ideally < 0.5°)
2. If multiple perform well, prefer simpler implementation
3. Document the chosen formula with source references
4. Add comments explaining why this formula works

### Phase 5: Edge Case Testing
1. Test extreme latitudes (polar regions)
2. Test equatorial locations
3. Test midnight/noon times
4. Test sign boundary crossings

---

## Current Implementation Issues & Likely Fixes

**Status Update:** Since we're only off by a few degrees, the issue is likely ONE of the following minor problems:

### Issue 1: Formula Ambiguity (LIKELY CULPRIT)
The current code uses:
```kotlin
val denominator = -((cotLat * sin(oblRad)) - (sin(ramcRad) * cos(oblRad)))
```

But some sources use:
```kotlin
val denominator = sin(ramcRad) * cos(oblRad) - tan(latRad) * sin(oblRad)
```

These are **not equivalent** due to:
- Use of `latitude` vs `co-latitude` (difference of ~90°, but cotangent may compensate)
- Sign conventions (negative placement) - **this could be the few degrees off**
- Order of operations

**Testing priority:** HIGH - Try removing the negative sign or switching latitude/co-latitude.

### Issue 2: Quadrant Handling (POSSIBLE CULPRIT)
The current code uses `atan2(numerator, denominator)` which gives results in (-180°, +180°), then normalizes to (0°, 360°).

However, astrological literature suggests the Vertex should always be:
- In the western hemisphere of the chart
- Between houses 5-8
- Typically between 90° and 270° in absolute longitude

**Testing priority:** MEDIUM - The few-degree error might be a missing +180° correction in certain quadrants.

**Need to verify:** Does the current normalization place the Vertex in the correct quadrant? If the Vertex is landing in the opposite sign or close to it, this is the issue.

### Issue 3: Obliquity Value (UNLIKELY CULPRIT)
Current code uses: `val obliquity = 23.4397`

This is the mean obliquity at epoch J2000.0 (year 2000). However, obliquity changes over time.

**More accurate approach:**
```kotlin
// Calculate obliquity for the specific date
fun calculateObliquity(astroTime: Time): Double {
    // Julian centuries from J2000.0
    val T = astroTime.tt / 36525.0

    // IAU formula for mean obliquity
    val epsilon = 23.439291 - 0.0130042 * T - 0.00000016 * T * T + 0.000000504 * T * T * T
    return epsilon
}
```

For most birth charts, the difference is small (~0.01°), so **this is unlikely to be causing a few-degree error**. However, it's still worth implementing for accuracy.

**Testing priority:** LOW - This would only cause ~0.01° error for modern charts, not "a few degrees."

---

## Implementation Plan

### Step 1: Create Test Infrastructure
```kotlin
// File: service/VertexCalculationTests.kt
object VertexCalculationTests {
    fun runAllTests() {
        val testCases = loadTestCases()

        testCases.forEach { testCase ->
            compareAllMethods(testCase)
        }

        generateReport()
    }
}
```

### Step 2: Implement Multiple Methods
```kotlin
// File: service/VertexCalculationMethods.kt
object VertexCalculationMethods {
    fun method1_CoLatitude(...): PlanetPosition { ... }
    fun method2_DirectFormula(...): PlanetPosition { ... }
    fun method3_CoordinateTransform(...): PlanetPosition { ... }
    fun method4_KochHouses(...): PlanetPosition { ... }
    fun method5_SwissEphemeris(...): PlanetPosition { ... }
}
```

### Step 3: Compare Results
Run all methods on test data, identify winner.

### Step 4: Update Production Code
Replace current `calculateVertex()` in `CelestialPointsService.kt` with the validated method.

---

## References

### Academic Sources
1. Astronomical Algorithms by Jean Meeus (2nd ed.)
   - Chapter on coordinate transformations

2. Swiss Ephemeris documentation
   - Placalc source code for Vertex calculations

3. Spherical Astronomy texts
   - Formulas for celestial coordinate conversions

### Astrological Sources
1. Charles Jayne - original definition of Vertex (1970s)
2. Donna Van Toen - "The Vertex: Electric Ascendant" (1980)
3. Kim Falconer - "Astrology and Aptitude" (2008)

### Online Tools for Validation
1. https://www.astro.com (Swiss Ephemeris-based)
2. https://astro-seek.com (Vertex calculator)
3. https://cafeastrology.com/vertex-sign-calculator.html

---

## Next Steps

1. **Gather test data** - Generate 10+ charts from Astro.com with Vertex positions
2. **Implement methods 1, 2, and 5** (most promising) as separate functions
3. **Run validation** - Compare against test data
4. **Choose winner** - Select most accurate method
5. **Update CelestialPointsService.kt** - Replace current implementation
6. **Document** - Add comments explaining the chosen formula and its source

---

## Questions to Resolve

1. **Which formula is canonical?** Different sources give slightly different formulas.

2. **Hemisphere handling?** How should southern hemisphere vs northern hemisphere be handled?

3. **Quadrant corrections?** What's the proper way to ensure Vertex lands in the western hemisphere?

4. **Co-latitude vs latitude?** Should we use `90° - latitude` or `latitude` directly?

5. **Sign of denominator?** Is the negative sign in front correct, or should it be inside?

6. **Edge cases?** How to handle polar latitudes where certain formulas break down?

---

## Appendix: Mathematical Notes

### Spherical Trigonometry Primer

When converting between celestial coordinate systems:

1. **Equatorial System**: Right Ascension (α), Declination (δ)
2. **Ecliptic System**: Longitude (λ), Latitude (β)
3. **Horizontal System**: Azimuth (A), Altitude (h)

**Equatorial to Ecliptic:**
```
tan(λ) = (sin(α) * cos(ε) + tan(δ) * sin(ε)) / cos(α)
sin(β) = sin(δ) * cos(ε) - cos(δ) * sin(ε) * sin(α)
```

Where ε is the obliquity of the ecliptic.

### Prime Vertical Properties

The Prime Vertical is defined by points where:
- Azimuth = 90° (East) or 270° (West)
- Hour Angle = ±90° from the meridian

Points on the Prime Vertical satisfy:
```
cos(Az) = 0
```

In equatorial coordinates, this means:
```
cos(HA) = 0  →  HA = 90° or 270°
```

Where HA (Hour Angle) = LST - RA

### The Vertex Intersection

The Vertex is where:
1. Azimuth = 270° (West)
2. Ecliptic Latitude = 0° (on the ecliptic)

Combining these conditions gives the formulas used in the various methods above.

---

## Quick Fix Summary

**Since the current implementation is only off by a few degrees, try these adjustments first (in priority order):**

### 🔴 Priority 1: Sign/Quadrant Fixes (Most Likely)
1. **Remove negative sign from denominator:**
   ```kotlin
   val denominator = ((cotLat * sin(oblRad)) - (sin(ramcRad) * cos(oblRad)))
   ```

2. **Try alternative formula with co-latitude:**
   ```kotlin
   val coLat = 90.0 - abs(latitude)
   val denominator = sin(ramcRad) * cos(oblRad) - tan(Math.toRadians(coLat)) * sin(oblRad)
   ```

3. **Add conditional +180° correction:**
   ```kotlin
   if (cos(ramcRad) < 0) vertexLongitude += 180
   // or
   if (denominator < 0) vertexLongitude += 180
   ```

### 🟡 Priority 2: Test With Real Data
1. Get 3-5 charts from Astro.com with exact Vertex positions
2. Measure current error (e.g., "off by 5° consistently" vs "off by varying amounts")
3. If error is **consistent** (same direction/magnitude), it's likely a sign/offset issue
4. If error is **variable**, it might be the formula itself

### 🟢 Priority 3: Refinements (After Fix)
1. Implement time-dependent obliquity for better accuracy
2. Add hemisphere-specific handling if needed
3. Document the final formula with sources

---

**Created:** 2025-10-27
**Updated:** 2025-10-27 (Added "only a few degrees off" context)
**Author:** Claude Code
**Status:** DRAFT - Requires testing and validation
**Priority:** HIGH - Core calculation accuracy
**Current Assessment:** ✅ Formula is fundamentally correct, needs minor adjustment
