# Recent Critical Fixes & Improvements (January 2025)

## ✅ Timezone & UTC Conversion Fix

### Problem
Ascendant was calculating ~120° off (showing Leo instead of Aries for test chart)
- Birth time: Feb 1, 1994, 9:28 AM in Zamboanga City (GMT+8)
- Expected: 5.9° Aries
- Was getting: 125.45° Leo (off by ~120°)

### Root Cause
- The astronomy `Time(year, month, day, hour, minute, second)` constructor expects **UTC time**
- App was passing **local time** directly without timezone conversion
- This caused LST (Local Sidereal Time) to be off by ~2 hours, shifting Ascendant by ~120°

### Solution
1. Added `timezone` field to Person entity (database v2)
2. Auto-detect timezone based on coordinates (e.g., Asia/Manila for Philippines)
3. Convert local birth time to UTC in ChartViewModel before passing to astronomy engine
4. Changed function signatures to accept `Time` directly instead of `Date`

### Files Modified
- `Person.kt` - Added timezone field
- `AppDatabase.kt` - Bumped version to 2, enabled destructive migration
- `AddPersonDialog.kt` - Auto-timezone detection logic
- `ChartViewModel.kt` - UTC conversion using ZoneId
- `AstroCalculationService.kt` - Accept `Time` instead of `Date`
- `HouseSystemService.kt` - Accept `Time` instead of `Date`

### Result
✅ Ascendant now calculates correctly! (5.9° Aries as expected)

---

## ✅ Readable Date Format Fix

### Problem
Birth date showing as "1994-02-01T09:28" (ISO 8601 format)

### Solution
Added DateTimeFormatter in ChartScreen.kt
```kotlin
val dateFormatter = DateTimeFormatter.ofPattern("MMMM d, yyyy 'at' h:mm a")
```

### Result
✅ Now shows "February 1, 1994 at 9:28 AM"

---

## ✅ Planet Info Stack Rings

### What Was Added
Concentric rings showing detailed planet position data
- r=340: Degrees within sign (e.g., "5°")
- r=310: Zodiac symbol (scaled 0.8x)
- r=280: Minutes within sign (e.g., "54'")
- r=260: Retrograde indicator "℞" (if applicable)

### Files Modified
- `ChartRenderingService.kt` - Added `generatePlanetInfoStack()` function
- Updated `renderZodiacSymbol()` to accept size multiplier parameter

---

## ✅ Chart Angle Labels (ASC, DSC, IC, MC)

### What Was Added
Cardinal angle labels positioned outside the chart perimeter
- **ASC** (1st house cusp) - Left side, vertical text with rotation
- **DSC** (7th house cusp) - Right side, vertical text with rotation
- **IC** (4th house cusp) - Bottom, horizontal text
- **MC** (10th house cusp) - Top, horizontal text

Each label shows:
- Angle abbreviation
- Degree within sign (e.g., "5°")
- Sign name (e.g., "Aries")
- Full ecliptic longitude (e.g., "5.90°")

### Files Modified
- `ChartRenderingService.kt` - Added angle labels at r=570 (lines 111-136)

---

## ✅ Clickable Planets with Information Dialog

### What Was Added
Interactive planet symbols that display detailed information when clicked

### Planet Clickability (ChartRenderingService.kt)
- Wrapped each planet symbol in clickable SVG group with `onclick` handler
- JavaScript interface bridge: `Android.onPlanetClick(planetName)`
- Cursor pointer style on hover (for web preview)

### WebView JavaScript Bridge (ChartScreen.kt)
- Enabled JavaScript in WebView: `settings.javaScriptEnabled = true`
- Added JavascriptInterface object with `@JavascriptInterface` annotation
- `onPlanetClick(planetName)` updates `selectedPlanetName` state
- Shows PlanetInfoDialog when planet is selected

### Planet Information Dialog Design
- **Cosmic-themed card** with rounded 24dp corners and 8dp elevation
- **Header section** (200dp height):
  - Planet-specific gradient background (3-color vertical gradient)
  - 6 decorative star dots scattered across header
  - Large planet symbol (72sp) centered with glow effect
  - Semi-transparent white circle behind symbol (100dp, 10% opacity)
  - Bottom overlay gradient showing planet name and position
  - Retrograde badge with rounded corners if applicable
- **Content section** (scrollable):
  - Comprehensive planet description with increased line height
  - Horizontal divider separator
  - "Key Themes" section title in planet color
  - Keywords displayed as chips in FlowRow layout
  - Chips have rounded corners, light background, and colored border
- **Close button**:
  - Full-width pill-shaped button (rounded 24dp)
  - Background color matches planet theme
  - White bold text with flat elevation

### Planet-Specific Color Gradients

Each planet has unique 3-color gradient:

| Planet | Gradient Colors |
|--------|----------------|
| **Sun** | Orange (#FFB347 → #FF8C42 → #FF6B35) |
| **Moon** | Purple (#7B68EE → #6A5ACD → #483D8B) |
| **Mercury** | Teal (#4ECDC4 → #44A08D → #2C7873) |
| **Venus** | Pink (#FF6B9D → #E91E63 → #C2185B) |
| **Mars** | Red (#FF4757 → #E84118 → #C23616) |
| **Jupiter** | Purple (#9B59B6 → #8E44AD → #6C3483) |
| **Saturn** | Brown (#5D4E37 → #8B7355 → #6B5D4F) |
| **Uranus** | Cyan (#00B8D4 → #0097A7 → #006064) |
| **Neptune** | Blue (#3F51B5 → #303F9F → #1A237E) |
| **Pluto** | Deep Purple (#4A148C → #6A1B9A → #38006B) |
| **North Node** | Teal (#26A69A → #00897B → #00695C) |
| **South Node** | Gray (#78909C → #546E7A → #37474F) |
| **Lilith** | Purple (#8E24AA → #7B1FA2 → #4A148C) |
| **Chiron** | Green (#66BB6A → #4CAF50 → #388E3C) |
| **Part of Fortune** | Gold (#FFD54F → #FFCA28 → #FFA000) |
| **Vertex** | Red (#EF5350 → #E53935 → #C62828) |

### Planet Information Data
Comprehensive data for all 16 celestial bodies including:
- Symbol (Unicode astronomical symbol)
- Display name
- Detailed description (personality, themes, life areas)
- Keywords (displayed as chips)

### Files Modified
- `ChartScreen.kt` - Added JavaScript bridge, PlanetInfoDialog, getPlanetInfo(), getPlanetGradientColors()
- `ChartRenderingService.kt` - Wrapped planets in clickable SVG groups (line 416)

### Dependencies
- `@OptIn(ExperimentalLayoutApi::class)` for FlowRow
- Material 3 components: AlertDialog, Card, Button, Surface, HorizontalDivider

---

## ✅ Planet Info Alignment Fix

### Problem
Planet info text (degrees, signs, minutes) was misaligned with planet symbols
- Pluto showed 2 different sets of info at different positions
- North Node had no info text below it
- Root cause: Planet symbols used **adjusted positions** (for collision avoidance), but info text used **original positions**

### Solution
Synchronized positioning between planet markers and info stack
- Both now use the same adjusted positions from `adjustPlanetPositions()`
- Info text correctly shows astronomical data from original positions
- Visual alignment is perfect - each planet has its info directly below it

### Files Modified
- `ChartRenderingService.kt` - Updated `generatePlanetInfoStack()` to use sorted planets and adjusted positions (lines 322-324)

---

## ✅ UI Polish (Dropdown Menu)

### What Was Fixed
Person selector dropdown styling and positioning
- Added right margin to dropdown button (16dp padding)
- Changed dropdown background from gray `surfaceContainerHigh` to clean `surface`
- Reduced item padding from (8dp, 4dp) to (4dp, 2dp) for compact look
- Proper offset positioning (0dp horizontal, 4dp vertical)

### Files Modified
- `ChartScreen.kt` - Wrapped FilledTonalButton in Box with padding, updated DropdownMenu styling
