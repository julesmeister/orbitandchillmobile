# Zodiac Text Rotation Debug Log

## Goal
Make degree/minute text in zodiac ring follow the arc angle - text should be horizontal relative to each wedge's position on the circle, readable all the way around.

---

## Current State: Only LEFT side is correct

**Date**: October 27, 2025, 03:30

### Current Formula
```kotlin
val relativeAngle = (wedgeCenterAngle - ascendant + 360) % 360
val canvasAngle = (relativeAngle + 180) % 360
var rotationAngle = (-canvasAngle + 90).toFloat()

// Flip condition
if (canvasAngle > 90 && canvasAngle < 270) {
    rotationAngle += 180f
}
```

### What's Working
- ✅ **LEFT side** (270° to 90° through 0°): Text is perfectly horizontal and readable
- ✅ Text properly follows the arc angle on the left

### What's NOT Working
- ❌ **RIGHT side** (90° to 270°): Text is upside down
- Text on the right side is inverted and unreadable

### Wedge Positions Reference
Based on canvas coordinate system after `(relativeAngle + 180) % 360`:
- **0°**: Bottom of circle (6 o'clock)
- **90°**: Left side (9 o'clock)
- **180°**: Top of circle (12 o'clock)
- **270°**: Right side (3 o'clock)
- **360°**: Back to bottom (6 o'clock)

### Current Flip Logic
- **NOT flipped** (0° to 90° and 270° to 360°): LEFT side - CORRECT ✅
- **Flipped by 180°** (90° to 270°): RIGHT side - INCORRECT ❌ (text upside down)

### What We Need
The RIGHT side text needs to be flipped to be readable, but the current flip is making it upside down. We need to reverse the flip condition.

---

## Previous States

### State 1: Only RIGHT side correct (before this)
**Flip condition**: `if (canvasAngle < 90 || canvasAngle > 270)`
- ✅ RIGHT side readable
- ❌ LEFT side upside down

### State 2: Both top and bottom working
**Flip condition**: `if (canvasAngle > 180 && canvasAngle < 360)`
- ✅ Some parts correct
- ❌ But not aligned properly with left/right

---

## Next Step
Need to reverse the flip logic - flip the LEFT side instead of the RIGHT side.

**Try**: `if (canvasAngle < 90 || canvasAngle > 270)`
- This should flip the left side only
- Keep the right side normal

---

## Update: Test Result - October 27, 2025, 03:35

**Flip condition tried**: `if (canvasAngle < 90 || canvasAngle > 270)`

### Result: STILL Only LEFT side is correct! ❌

**This is the KEY INSIGHT**:
Toggling the flip condition just switches which side is correct, but never makes BOTH sides correct simultaneously.

### The Problem
The base rotation formula `(-canvasAngle + 90)` produces different results for left vs right:
- **LEFT side**: Formula naturally produces correct rotation
- **RIGHT side**: Formula naturally produces INCORRECT rotation (upside down)

Simply flipping by 180° doesn't fix this because:
- When we flip the right side → left becomes wrong
- When we flip the left side → right becomes wrong
- **We're stuck in a toggle loop!**

### The Solution
**We need DIFFERENT rotation formulas for left and right sides**, not just a flip!

The base formula needs to be calculated differently based on which side of the circle we're on:

```kotlin
// LEFT side (0° to 90° and 270° to 360°) - use one formula
// RIGHT side (90° to 270°) - use a DIFFERENT formula
```

Options to try:
1. Use `(-canvasAngle + 90)` for left, and `(-canvasAngle - 90)` for right
2. Use different angle offsets entirely
3. Calculate rotation based on actual canvas position (x, y coordinates)

---

## Update: Test Result - October 27, 2025, 03:40

**Formula tried**: Different rotation formulas for left vs right sides

```kotlin
val rotationAngle = if (canvasAngle < 90 || canvasAngle > 270) {
    // LEFT side (0° to 90° and 270° to 360°)
    (-canvasAngle + 90).toFloat()
} else {
    // RIGHT side (90° to 270°)
    (-canvasAngle - 90).toFloat()
}
```

### Result: STILL TOGGLING! Only RIGHT side is correct now ❌

**User feedback**: "okay with this new code.. update documentation that it only made the right side correct.. while the texts on the left side are updside down"

### Analysis
We're STILL stuck in the toggle pattern even with different formulas:
- ✅ **RIGHT side** (90° to 270°): Text is perfectly horizontal and readable
- ❌ **LEFT side** (0° to 90° and 270° to 360°): Text is upside down

**The pattern continues**: Changing the formula just switches which side works.

### Next Approach to Try
Instead of changing the offset (+90 vs -90), try **inverting the sign** of canvasAngle for one side:
- **LEFT side**: `(canvasAngle - 90).toFloat()` (positive canvasAngle)
- **RIGHT side**: `(-canvasAngle - 90).toFloat()` (negative canvasAngle, keep as is)
