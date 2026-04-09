# Widget Development Lessons Learned

## Executive Summary

After extensive testing of Android home screen widgets with Jetpack Glance, we discovered that **Samsung One UI does not support widget resizing**. The widget is permanently locked at 1×2 cells (89×109dp) regardless of XML configuration.

## Key Findings

### 1. Samsung One UI is Widget-Hostile
- **Finding:** Samsung ignores `resizeMode` and all resize constraints
- **Result:** Widget always 89×109dp (1×2 cells) regardless of XML
- **Impact:** Multi-size widget design is impossible on Samsung devices

### 2. SizeMode.Responsive Behavior
- **Documentation says:** Maps actual size to closest defined bucket
- **Reality:** Exact DpSize matching (`when (size) { DpSize(...) }`) almost never triggers
- **Better approach:** Use dimension ranges (`when { width < 120.dp }`)

### 3. SizeMode.Single for Debugging
- **Benefit:** `LocalSize.current` returns ACTUAL widget bounds
- **Use case:** Better for understanding what sizes the launcher reports
- **Limitation:** Still constrained by launcher (Samsung ignores everything)

### 4. Widget XML Attributes Are Guidelines
Launchers interpret attributes differently:
- `minResizeWidth` - Samsung uses as hard minimum
- `targetCellWidth` - Some launchers ignore, others use as constraints
- `resizeMode` - Samsung ignores completely
- `maxResizeWidth/Height` - Rarely respected

## Recommendations

### Design Strategy
1. **Design for minimum size first** - Make 1×2 view useful before adding larger views
2. **Single robust view > multiple broken views** - One good 1×2 view beats 5 views that don't work
3. **Content density over layout variety** - Pack useful info in small space

### Technical Implementation
```kotlin
// Use SizeMode.Single for actual bounds
override val sizeMode = SizeMode.Single

// Use dimension-based detection
val sizeMode = when {
    width < 120.dp -> WidgetSizeMode.TINY
    width < 240.dp -> WidgetSizeMode.COMPACT
    else -> WidgetSizeMode.WIDE
}

// Add logging from day one
android.util.Log.d("Widget", "Size: ${width}x${height}")
```

### Testing Protocol
1. **Day 1:** Test on target device (Samsung) with logging
2. **Day 2:** Verify resize works on Pixel/pure Android
3. **Day 3:** Test on other launchers (Nova, etc.)
4. **Never assume:** Emulator ≠ Real device, Docs ≠ Reality

### Samsung-Specific Approach
- Accept that widget will be 1×2 cells (89×109dp)
- Design ONE view that shows:
  - Primary info (planet, time)
  - Secondary info (countdown, day indicator)
  - Tap to open app for full details
- Don't waste time on multi-size layouts for Samsung

## Alternative Approaches Attempted

### 1. Multiple Widget Providers ❌ FAILED
**Attempted:** Created separate widget providers:
- `TinyWidgetProvider` (1×2) with `SizeMode.Single`
- `CompactWidgetProvider` (2×2) with `SizeMode.Single`
- `WideWidgetProvider` (4×2) with `SizeMode.Single`
- Each with dedicated `WideWidgetContent` bypassing size detection

**Result:** Samsung still reports 89×109dp for ALL widgets regardless of XML `targetCellWidth/Height`

**Conclusion:** Samsung ignores `targetCellWidth` and creates all widgets at 1×2 minimum size

### 2. SizeMode.Single with Direct View Routing ❌ FAILED
**Attempted:** Bypass all size detection and directly call `WideView` from `WideWidgetContent`

**Result:** Still only shows 3 planets instead of 6

**Root Cause Unknown:** The issue is NOT size detection - even with dedicated content that always calls `WideView`, the timeline still limits to 3 items. Need to investigate `getExtendedHours()` or `CompactWideTimeline` composable.

### 3. Still Not Tried
- **AppWidgetManager.getAppWidgetOptions()** - Get size from options bundle
- **Live wallpaper** - More control but different UX
- **Quick Settings tile** - Alternative to widget
- **Persistent notification** - Custom layout notification

## Updated Bottom Line

**Samsung One UI is fundamentally broken for widgets.** Not only does it ignore resizeMode, it also ignores:
- `targetCellWidth/targetCellHeight`
- Multiple widget providers with fixed sizes
- `SizeMode.Single` actual bounds reporting

**The widget ALWAYS reports 89×109dp regardless of configuration.**

This suggests Samsung creates a 1×2 cell container for ALL widgets, then clips content. The actual widget bounds never change.

## For This Project: Option A Accepted

We will design ONE view at 89×109dp that shows:
- Planet symbol (prominent)
- Current planetary hour
- Time remaining
- Small day ruler indicator
- Tap opens full app

All multi-size code remains for non-Samsung devices, but primary focus is making the 1×2 experience excellent.
