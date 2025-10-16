# Testing Guide

## ✅ Ready for Testing!

All core components are complete and compiled successfully. The app is ready to generate and display natal charts!

## How to Test

### 1. Build and Run
```bash
./gradlew assembleDebug
# or run from Android Studio
```

### 2. Important: Database Schema Update
- If you have existing data, **uninstall the app first** to clear the old database
- Database version 2 adds timezone support (incompatible with v1)
- You'll need to re-add persons after reinstalling

### 3. Add a Person
- Go to "Persons" tab
- Tap FAB (+ button)
- Enter birth details:
  - Name (e.g., "Jules Meister")
  - Birth date (e.g., February 1, 1994)
  - Birth time (e.g., 9:28 AM)
  - Birth place - tap to open location picker
    - Select Philippines → Zamboanga Peninsula → Zamboanga City
    - **Timezone auto-detected as "Asia/Manila" based on coordinates**
- Tap "Save"

### 4. View Natal Chart
- Go to "Chart" tab
- Tap "Choose person..." button (or dropdown in app bar)
- Select the person you just added
- Watch the chart calculate (Loading indicator)
- **Ascendant now shows correctly!** (e.g., 5.9° Aries for Feb 1, 1994, 9:28 AM in Zamboanga)
- Zoom/pan the SVG chart!
- **NEW:** Click any planet to see detailed information with cosmic-themed dialog
- **NEW:** Cardinal angles (ASC, DSC, IC, MC) labeled outside the chart

## What You'll See

### App Bar
Person dropdown selector with adaptive Material 3 design

### Colorful Header (#ff91e9 pink)
- Circular avatar with person icon
- Person's name with "Natal Chart" title
- Black info card with **readable birth date** ("February 1, 1994 at 9:28 AM"), location, and coordinates

### Chart Visualization (NEW DESIGN matching React)

#### Outer Ring (r=420-525)
Colorful zodiac wedges with symbols
- Vibrant zodiac colors with 60% opacity
- Black strokes (#19181a) with 2px width
- Zodiac symbols centered in each wedge

#### Degree Markers
Colored tick marks pointing inward from outer edge
- Every 10° with colors matching zodiac signs
- Major marks every 30° (at sign boundaries)

#### House Ring (r=150-200)
Colorful house wedges
- Vibrant repeating colors: pink, green, yellow, blue, orange
- House numbers centered in each wedge

#### House Cusp Lines
Radial lines from r=200 to r=420
- Angular houses (1, 4, 7, 10) emphasized with thicker lines

#### Planet Ring (r=380)
Planets with dashed circles and colored symbols
- Dashed circles (stroke-dasharray="4,2") around each planet
- Retrograde indicators ("℞") in red
- Collision avoidance for overlapping planets
- **Clickable** - tap any planet to see detailed information

#### Planet Info Stack
Concentric rings showing detailed position data
- **r=340**: Degree within sign (e.g., "5°") in dark gray, bold
- **r=310**: Zodiac symbol (scaled 0.8x) for the planet's sign
- **r=280**: Minutes within sign (e.g., "54'") in lighter gray
- **r=260**: Retrograde symbol "℞" in red (if retrograde)

#### Cardinal Angles
Labels positioned outside the chart (r=570)
- **ASC** (left side, vertical)
- **DSC** (right side, vertical)
- **MC** (top, horizontal)
- **IC** (bottom, horizontal)

Each showing: degree, sign name, and full longitude

#### Center Area (r=150)
Aspect lines with different dash patterns
- Conjunction/Opposition: solid lines (no dashes)
- Trine/Sextile: dashed (4,2)
- Square: dashed (8,4)
- Minor aspects: dashed (2,2)
- Applying aspects: thicker lines (2.5 vs 1.5)
- Small circle at midpoint of each line

#### Coordinate System
Ascendant fixed at 9 o'clock (180°) position
- Transparent background (no white box)
- Full-page scroll (entire content scrolls together)

### Planet Information Dialog

When you click a planet, you'll see:

#### Header (200dp height)
- Planet-specific gradient background (unique colors for each planet)
- 6 decorative stars scattered across the header
- Large planet symbol (72sp) with glow effect
- Planet name and current position
- Retrograde badge (if applicable)

#### Content Section
- Comprehensive planet description
- "Key Themes" section with keyword chips
- Scrollable content for longer descriptions

#### Close Button
- Full-width curved button
- Background color matches planet theme
- Smooth, elegant design

## Expected Output

The chart will show positions for:
- ✅ 10 Planets (Sun through Pluto)
- ✅ Black Moon Lilith
- ✅ Chiron
- ✅ North & South Nodes
- ✅ Part of Fortune
- ✅ Vertex
- ✅ All major & minor aspects (conjunction, sextile, square, trine, opposition, quincunx)

## Next Steps

### Testing & Validation
- ✅ Test timezone conversion (FIXED!)
- Test with various birth dates (edge cases, historical dates)
- Test polar latitudes
- Verify accuracy against professional software (astro.com, etc.)
- Test different time zones (especially edge cases like Australia/Lord_Howe)

### Timezone Improvements
- Replace simple coordinate-based detection with proper timezone database
- Add timezone picker in AddPersonDialog for manual override
- Support daylight saving time (DST) handling

### Polish & Features
- Export chart as PNG/PDF
- Share functionality
- Chart animation on load
- Aspect table view
- Transit calculations
- Synastry charts

## Reference Links

- [Astronomy Engine Documentation](https://github.com/cosinekitty/astronomy)
- [Placidus House System](https://www.astro.com/astrology/in_house_e.htm)
- [Swiss Ephemeris](https://www.astro.com/swisseph/)
- [React Project Documentation](C:\Users\User\Documents\orbit-and-chill\CHART_SHARING_DOCUMENTATION.md)
