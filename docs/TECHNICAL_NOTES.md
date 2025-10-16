# Technical Notes

## Astronomy Engine Integration

- Using `io.github.cosinekitty:astronomy` v2.1.19 from JitPack
- Provides professional-grade accuracy (±1 arcminute)
- MIT licensed
- **Important:** Requires explicit `import io.github.cosinekitty.astronomy.Observer` in Kotlin
- **Critical:** The `Time(year, month, day, hour, minute, second)` constructor expects **UTC time**, not local time
  - Must convert local birth time to UTC using timezone before passing to astronomy engine
  - Example: 9:28 AM in Asia/Manila (GMT+8) → 1:28 AM UTC
  - This ensures correct Ascendant and house calculations

### Functions Used

- `Time()` - Create time instance (requires UTC values)
- `geoVector()` - Geocentric position vectors
- `equatorialToEcliptic()` - Convert vectors to ecliptic coordinates
- `equator()` - Equatorial coordinates (RA/Dec)
- `Observer()` - Observer location for calculations
- `siderealTime()` - Greenwich Sidereal Time
- `searchLunarApsis()` - Moon apogee for Lilith

## Coordinate Systems

### Ecliptic Coordinates
Longitude along the zodiac (0-360°)
- Used for zodiac sign placement
- 0° Aries = 0°, 30° = 0° Taurus, etc.

### Equatorial Coordinates
Right Ascension (hours) & Declination (degrees)
- Used for astrocartography
- Independent of zodiac system

### Horizontal Coordinates
Altitude & Azimuth
- Observer-specific
- Used for rise/set times (not in natal charts)

## Placidus House System

- Most commonly used house system in Western astrology
- Unequal houses based on latitude and time
- Cardinal angles (ASC, IC, DC, MC) calculated first
- Intermediate cusps calculated proportionally
- Handles polar latitudes with minimum house size

## Chiron Calculation

- Uses Swiss Ephemeris reference points (1990-2025)
- Linear interpolation between yearly positions
- Accuracy: ~0.5° between reference points
- Retrograde detection: Approximate seasonal pattern

## Lunar Nodes

- Uses Mean Node formula (not True Node)
- Mean Node = astronomical average position
- Always retrograde (moves backward through zodiac)
- North & South Node always exactly 180° apart

## Build Status

✅ **All services compiled successfully** (assembleDebug: BUILD SUCCESSFUL in 1s)
✅ **UI updated to match React design** (ChartScreen.kt redesigned with colorful header and transparent chart)
✅ **Chart rendering completely rewritten** (ChartRenderingService.kt now matches React UnifiedAstrologicalChart)
  - ✅ Custom SVG zodiac symbols (not Unicode fonts)
  - ✅ Degree labels at every 30° (0°, 30°, 60°, etc.)
  - ✅ Aspect lines drawn INSIDE at r=150 with proper dash patterns
  - ✅ Dashed circles around all planets
  - ✅ **Planet info stack rings** showing degrees, zodiac symbols, minutes, and retrograde indicators
  - ✅ **Planet info alignment fix** - symbols and info perfectly synchronized
  - ✅ **Cardinal angle labels** (ASC, DSC, IC, MC) positioned outside chart at r=570
  - ✅ Full-height chart display with preserveAspectRatio
  - ✅ Ascendant-based coordinate system
  - ✅ Colorful zodiac and house wedges with black strokes
  - ✅ Angular house emphasis
  - ✅ Vibrant color palette matching React design
✅ **Interactive planet features**
  - ✅ Clickable planets with JavaScript bridge
  - ✅ Beautiful cosmic-themed planet information dialog
  - ✅ Planet-specific color gradients (16 unique palettes)
  - ✅ Comprehensive planet descriptions and keywords
✅ **Timezone support added** (Person entity v2 with timezone field)
  - ✅ Auto-timezone detection based on coordinates
  - ✅ Proper UTC conversion for astronomy calculations
  - ✅ **Ascendant now calculates correctly!** (e.g., 5.9° Aries instead of 125° Leo)
✅ **Readable date format** ("February 1, 1994 at 9:28 AM" instead of "1994-02-01T09:28")
✅ **UI Polish**
  - ✅ Person dropdown menu with clean Material 3 design
  - ✅ Proper spacing and padding throughout
