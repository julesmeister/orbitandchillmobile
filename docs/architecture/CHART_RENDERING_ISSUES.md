# Chart Rendering Issues

## Active Issues

### 🟡 Zodiac Sign Border Rotation Issue

**Status**: Active - Needs Investigation
**Priority**: Medium
**Affected File**: `app/src/main/java/com/julesmeister/orbitandchill/ui/components/chart/ChartStructureRendering.kt` (Canvas renderer)
**Function**: `drawZodiacWedges()` (lines 87-166)
**Location**: Outer ring at radius 420-525

#### Problem Description

The zodiac sign borders appear to have shifted/rotated from their expected positions. This issue became apparent after fixing the house wedge bleeding issue (which was solved by replacing `arcToRad()` with manual polygon approximation).

**Expected Behavior:**
- Zodiac sign boundaries should align at exact 30° intervals
- Aries should start at Ascendant position (9 o'clock in canvas space)
- Each sign should occupy exactly 30° of ecliptic longitude

**Current Behavior:**
- Zodiac borders may be rotated/misaligned
- Sign boundaries don't match expected positions

#### Investigation Needed

1. Check `calculateAngleRad()` coordinate transformation
2. Verify Ascendant rotation is applied correctly to zodiac wedges
3. Compare zodiac rendering between Canvas (ChartStructureRendering.kt) and SVG (ChartRenderingService.kt)
4. Test with different Ascendant values (0°, 90°, 180°, 270°)

#### Related Code

**Canvas Zodiac Rendering** (ChartStructureRendering.kt:87-166):
```kotlin
internal fun DrawScope.drawZodiacWedges(ascendant: Double, textMeasurer: TextMeasurer) {
    val innerRadius = 420f
    val outerRadius = 525f

    for (index in 0 until 12) {
        val signStartLongitude = index * 30.0
        val signEndLongitude = signStartLongitude + 30

        // Uses arcToRad() for zodiac wedges
        val path = Path().apply {
            arcToRad(...)
        }
    }
}
```

#### Possible Causes

1. **Coordinate transformation issue**: `calculateAngleRad()` may have incorrect Ascendant offset
2. **SVG vs Canvas difference**: Canvas renderer may handle rotation differently than SVG
3. **Degree marker misalignment**: Zodiac borders correct, but degree ticks are off
4. **Recent changes side effect**: House wedge fix may have exposed existing zodiac issue

---

## Resolved Issues ✅

### ✅ RESOLVED: House Arc Color Bleeding (October 24, 2025)

**Problem**: House wedge colors were bleeding beyond their calculated Placidus boundaries into adjacent house sectors.

**Root Cause**: `arcToRad()` function in Compose Canvas has unreliable behavior with **variable-width arcs**. While zodiac wedges (fixed 30° width) rendered correctly, house wedges (variable 25-35° widths based on Placidus) would bleed beyond their boundaries.

**Solution**: Replaced `arcToRad()` with **manual polygon approximation** using 60 line segments per arc (ChartStructureRendering.kt:207-238).

**Implementation**:
```kotlin
// BEFORE (using arcToRad - UNRELIABLE for variable widths):
val path = Path().apply {
    arcToRad(
        rect = ...,
        startAngleRadians = calculateAngleRad(currentHouseCusp, ascendant).toFloat(),
        sweepAngleRadians = (houseSize * PI / 180.0).toFloat(),
        forceMoveTo = true
    )
    arcToRad(
        rect = ...,
        startAngleRadians = calculateAngleRad(normalizedNextCusp, ascendant).toFloat(),
        sweepAngleRadians = -(houseSize * PI / 180.0).toFloat(),
        forceMoveTo = false
    )
    close()
}

// AFTER (manual polygon - RELIABLE):
val segments = 60
val path = Path().apply {
    // Outer arc: 60 points from START to END
    for (seg in 0..segments) {
        val fraction = seg.toDouble() / segments
        val angle = currentHouseCusp + (houseSize * fraction)
        val coords = getCanvasCoordinates(angle, ascendant, outerRadius.toDouble())
        if (seg == 0) moveTo(...) else lineTo(...)
    }

    // Inner arc: 60 points from END to START (reverse)
    for (seg in segments downTo 0) {
        val fraction = seg.toDouble() / segments
        val angle = currentHouseCusp + (houseSize * fraction)
        val coords = getCanvasCoordinates(angle, ascendant, innerRadius.toDouble())
        lineTo(...)
    }

    close()
}
```

**Why This Works**:
- `getCanvasCoordinates()` calculates **exact** boundary positions
- Manual line segments create polygon that **perfectly respects** calculated boundaries
- 60 segments provides smooth circular appearance (visually indistinguishable from true arc)
- Works reliably with **any arc width** (fixed or variable)

**Key Insight**: `arcToRad()` works fine for **fixed-width arcs** (zodiac signs) but fails for **variable-width arcs** (Placidus houses). The manual polygon approach guarantees boundary adherence.

**Status**: ✅ SOLVED - Colors now stay within house boundaries perfectly

**Related Files**:
- ChartStructureRendering.kt:207-238 (solution implementation)
- HouseSystemService.kt (Placidus calculations - working correctly)

---

## Previously Attempted Solutions (Failed)

The following solutions were attempted for the house bleeding issue but **did NOT work**:

❌ **Solution 1**: `clipPath()` boundaries - Colors still bled outside clip region
❌ **Solution 2**: Canvas save/restore isolation - No effect on bleeding
❌ **Solution 3**: Exact angle calculations - Floating point precision wasn't the issue
❌ **Solution 4**: Separator lines drawn first - Only masked bleeding, didn't fix root cause
❌ **Solution 5**: Radial line segments with `lineTo()` - Created rectangle artifacts (forbidden approach per docs)
❌ **Solution 6**: SVG-matching path construction - Same `lineTo()` artifact issue
❌ **Solution 7**: BlendMode.Clear masking - Didn't prevent bleeding, just erased after the fact
❌ **Solution 8**: Normalized angle calculations - Angles were already correct

**Lesson Learned**: The issue was never with angle calculations, coordinate transformations, or boundary definitions. The problem was that `arcToRad()` itself **draws beyond specified sweep angles** when arc width varies. Manual polygon construction was the only reliable solution.

---

**Last Updated**: October 24, 2025
**Maintainer**: Claude Code + User