# Chart Rendering Issues

## Active Issues

### 🔴 CRITICAL: Zodiac Arc Color Bleeding

**Status**: Active Bug - Requires Fix
**Priority**: High
**File**: `app/src/main/java/com/julesmeister/orbitandchill/ui/components/chart/ChartStructureRendering.kt`
**Function**: `drawZodiacWedges()` (lines 87-165)

#### Problem Description

The zodiac wedge colors are bleeding into adjacent arcs instead of respecting the 30° boundaries of each zodiac sign. The arc colors should be based on the **partitions of the planets** (0-360° ecliptic longitude), but the current implementation is **stubborn as hell** and doesn't properly contain the colors within their zodiac boundaries.

#### Current Behavior

- Zodiac arc colors extend beyond their 30° segments
- Colors bleed into neighboring signs
- Arc boundaries don't align with zodiac sign divisions

#### Expected Behavior

- Each zodiac sign should have **exactly** 30° of arc space (Aries: 0-30°, Taurus: 30-60°, etc.)
- Arc colors must be **strictly contained** within their zodiac boundaries
- No color bleeding between adjacent signs
- Clean visual separation between zodiac wedges

#### Technical Details

**Current Implementation** (ChartStructureRendering.kt:87-165):
```kotlin
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawZodiacWedges(ascendant: Double, textMeasurer: TextMeasurer) {
    val innerRadius = 420f
    val outerRadius = 525f

    for (index in 0 until 12) {
        val signStartLongitude = index * 30.0
        val signEndLongitude = signStartLongitude + 30

        // Draw wedge path - only draw the fill, not stroke to avoid visible connecting lines
        val path = Path().apply {
            // Outer arc
            arcToRad(...)
            // Inner arc (reverse direction)
            arcToRad(...)
            close()
        }

        val color = parseHexColor(ZODIAC_COLORS[index])
        drawPath(
            path = path,
            color = color.copy(alpha = 0.6f)
        )
        // ... separator lines and symbols ...
    }
}
```

**Issue**: The `arcToRad()` calls or the path construction is not properly constraining the arcs to their zodiac boundaries, causing color bleed.

#### Attempted Fixes

- ❌ Adjusting arc angles
- ❌ Modifying sweep angles
- ❌ Adding separator lines (line 133-141)
- ❌ Tweaking alpha transparency

**This bug is DAMN STUBBORN!**

#### Suggested Solutions

1. **Path Construction Review**
   - Verify `calculateAngleRad()` function produces correct angles
   - Check if `arcToRad()` is using correct start/end angles
   - Ensure `forceMoveTo` parameter is set correctly

2. **Alternative Approach: Draw Order**
   - Draw all arcs first (background)
   - Draw separator lines second (foreground)
   - Increase separator line width to mask bleeding

3. **Radical Solution: Clip Paths**
   - Use `clipPath()` to strictly enforce zodiac boundaries
   - Draw each wedge in an isolated clip region

4. **Debug Approach**
   - Add logging to output actual start/end angles being drawn
   - Verify `ZODIAC_COLORS` array has 12 distinct colors
   - Check if coordinate transformation (`calculateAngleRad()`) is correct

#### Related Files

- `ChartStructureRendering.kt` - Main rendering file
- `ChartConstants.kt` - Contains `ZODIAC_COLORS` array
- `ChartHelpers.kt` - Contains `calculateAngleRad()` function
- `ChartRenderingService.kt` - Orchestrates chart rendering

#### Next Steps

- [ ] Debug `calculateAngleRad()` output for each zodiac sign
- [ ] Verify arc sweep calculations are exactly 30° per sign
- [ ] Test with different ascendant values to see if bleeding is rotation-dependent
- [ ] Consider using `Canvas.save()` and `Canvas.restore()` with clip regions
- [ ] Review Compose Canvas arc drawing documentation

---

**Last Updated**: October 24, 2025
**Reported By**: User
**Assigned To**: Pending