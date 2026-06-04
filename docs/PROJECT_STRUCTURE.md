# Project Structure & Implementation Status

## Documentation Organization

The `docs/` folder is grouped by purpose. This file (`PROJECT_STRUCTURE.md`) stays at the root because it's referenced by `CLAUDE.md` and the README.

```
docs/
├── PROJECT_STRUCTURE.md          # This file — code organization & implementation status
│
├── architecture/                 # How the system works
│   ├── TECHNICAL_NOTES.md        # Astronomy Engine integration, coordinate systems
│   ├── CHART_ANATOMY.md          # Natal chart anatomy reference
│   ├── CHART_RENDERING_ISSUES.md # Chart rendering bug log
│   └── CHART_SYSTEM_SWITCHING.md # PLAC/DRAC/VEDIC system switching (scaffolding only)
│
├── features/                     # Per-feature deep dives
│   ├── CHIRON.md                 # Chiron research & removal rationale
│   ├── VERTEX.md                 # Vertex (Electric Ascendant)
│   ├── PART_OF_FORTUNE.md        # Lot of Fortune (day/night formula)
│   ├── MATRIX.md                 # Destiny Matrix feature
│   ├── MATRIX_FUN_INTERPRETATIONS.md
│   ├── MATRIX_SCROLL_SOLUTION.md
│   ├── ASTROCARTOGRAPHY_POSITIONING_INVESTIGATION.md
│   ├── CELESTIAL_POINTS_FINAL_STATUS.md
│   ├── QIMEN_DUNJIA_RESEARCH.md  # Chinese metaphysics research
│   ├── TIMING_TECHNIQUES.md      # Electional & timing techniques
│   ├── ARCHETYPE_STRENGTH_SCORING.md
│   └── transit_aspects.md        # Transit calc verification + AstroSeek compat + perf
│
├── performance/                  # Performance investigations & fixes
│   ├── PERFORMANCE.md            # Consolidated scroll/render perf history
│   └── ZODIAC_TEXT_ROTATION_DEBUG.md
│
├── releases/                     # Ship & monetization
│   ├── PLAY_STORE_CHECKLIST.md
│   ├── MONETIZATION.md
│   └── EXPORT_IMPORT_GUIDE.md
│
├── legal/
│   ├── PRIVACY_POLICY.md
│   └── TERMS_OF_SERVICE.md
│
├── process/                      # Workflows
│   ├── TESTING_GUIDE.md
│   └── CHANGELOG.md              # Notable changes, newest first
│
├── playstore-assets/             # Screenshots, icons, feature graphics
└── podcast_reference/            # Reference material
```

**Conventions:**
- `architecture/` answers "how does it work"
- `features/` answers "what is feature X"
- `performance/` is for investigations that have shipped (otherwise use `CHANGELOG.md`)
- `releases/` is for anything tied to shipping (store, monetization, data export)
- `process/` is for repeatable workflows and chronological logs
- `legal/` is for user-facing legal text
- Asset folders (`playstore-assets/`, `podcast_reference/`) stay at the root

## Project Structure

```
orbitandchillmobile/
├── app/src/main/java/com/julesmeister/orbitandchill/
│   ├── constants/
│   │   └── AstrologyConstants.kt ✅
│   ├── data/
│   │   ├── NatalChartData.kt ✅
│   │   ├── Person.kt ✅
│   │   ├── PersonDao.kt ✅
│   │   ├── AppDatabase.kt ✅
│   │   ├── Converters.kt ✅
│   │   ├── WorldCities.kt ✅ (370+ major cities)
│   │   └── repository/
│   │       ├── PersonRepository.kt ✅
│   │       ├── PersonSyncRepository.kt ✅ (Turso Cloud Sync)
│   │       ├── UserRepository.kt ✅
│   │       ├── UserRepositoryLocal.kt ✅ (Mock)
│   │       └── UserRepositoryTurso.kt ✅ (Production Remote)
│   ├── service/
│   │   ├── AstroCalculationService.kt ✅
│   │   ├── BaziCompatibilityService.kt ✅ (Synastry Logic)
│   │   ├── CelestialPointsService.kt ✅
│   │   ├── HouseSystemService.kt ✅
│   │   ├── ChartRenderingService.kt ✅
│   │   ├── BiWheelChartService.kt ✅
│   │   ├── TransitService.kt ✅
│   │   ├── MoonTransitService.kt ✅
│   │   └── MoonCorrespondences.kt ✅
│   ├── ui/
│   │   ├── screens/
│   │   │   ├── chart/                  # Chart-specific components
│   │   │   ├── persons/                # Persons-specific components
│   │   │   │   ├── PersonsAppBar.kt    # NEW: Refactored TopAppBar
│   │   │   │   └── ...
│   │   │   ├── synastry/               # Synastry-specific components
│   │   │   │   ├── SynastryResultsComponents.kt # NEW: Refactored components
│   │   │   │   └── ...
│   │   │   ├── ChartScreen.kt ✅
│   │   │   ├── PersonsScreen.kt ✅ (Refactored < 300 lines)
│   │   │   ├── MoonScreen.kt ✅
│   │   │   ├── SynastryScreen.kt ✅
│   │   │   └── settings/admin/UserManagementScreen.kt ✅
│   │   ├── components/
│   │   │   ├── WavyDivider.kt ✅
│   │   │   ├── AspectsComponents.kt ✅
│   │   │   └── lifestory/ ✅
│   │   └── dialogs/
│   │       ├── AddPersonDialog.kt ✅
│   │       └── LocationPickerDialog.kt ✅
│   ├── viewmodel/
│   │   └── PersonsViewModel.kt ✅
│   └── repository/
│       └── PersonRepository.kt ✅
└── build.gradle.kts ✅
```

## Implementation Checklist

### ✅ Completed

#### Data Layer
- [x] **NatalChartData.kt** - Core data models
  - `PlanetPosition` - Planet/celestial point data
  - `HousePosition` - House cusp data
  - `ChartAspect` - Aspect relationships
  - `NatalChartData` - Complete chart data
  - `ChartMetadata` - Chart metadata with coordinates
  - `Coordinates` - Lat/lon wrapper

- [x] **Person.kt** - Person entity for Room database
  - Birth date/time/place (LocalDateTime)
  - Geographic coordinates (latitude, longitude)
  - **Timezone field** for proper UTC conversion (e.g., "Asia/Manila", "America/New_York")

- [x] **PersonDao.kt** - Database access object
  - CRUD operations for persons

- [x] **AppDatabase.kt** - Room database singleton
  - Type converters for LocalDateTime
  - **Database version 2** (added timezone field)
  - Destructive migration enabled for development

#### Constants Layer
- [x] **AstrologyConstants.kt** - Astrological constants
  - `SIGNS` - 12 zodiac signs
  - `PLANETS` - 10 main planets
  - `CELESTIAL_POINTS` - Special points (Lilith, Chiron, Nodes, etc.)
  - `ASPECTS` - Aspect definitions with orbs
  - `ASTRONOMY_BODIES` - Astronomy Engine body mapping

- [x] **TransitData.kt** - Transit system data models
  - `Transit` - Current planetary position with retrograde status
  - `TransitAspect` - Transit-to-natal aspect with orb and applying/separating
  - `GroupedTransitAspects` - Aspects grouped by transiting planet
  - `AspectTone` - Overall tone classification (beneficial/challenging)
  - Helper functions for interpretations, weights, and summaries

- [x] **MoonData.kt** - Moon transit data models
  - `MoonTransit` - Moon through zodiac signs
  - `MoonPhase` - Phase name, illumination, emoji
  - `MoonDay` - Daily moon calendar entry with VOC info
  - `MoonSignCorrespondences` - Magical correspondences per sign

#### Service Layer
- [x] **HouseSystemService.kt** - Placidus house calculations
  - `calculatePlacidusHouses()` - Calculate 12 house cusps
  - `determineHouse()` - Determine which house a planet is in
  - Accurate Ascendant & Midheaven calculations
  - Handles house wraparound at 0°

- [x] **CelestialPointsService.kt** - Special point calculations
  - `calculateLilith()` - Black Moon Lilith (Mean Lunar Apogee)
  - `calculateChiron()` - Chiron with ephemeris interpolation
  - `calculateLunarNodes()` - Mean North & South Nodes
  - `calculatePartOfFortune()` - Lot of Fortune (day/night formula)
  - `calculateVertex()` - Electric Ascendant

- [x] **AstroCalculationService.kt** - Main planetary calculations
  - `calculatePlanetaryPositions()` - Complete natal chart calculation (accepts `Time` directly)
  - `calculateAspects()` - Aspect detection between all bodies
  - Retrograde motion detection
  - Geocentric coordinates
  - Equatorial coordinates (RA/Dec) for astrocartography
  - Validation of coordinates and dates
  - **UTC time handling** for accurate astronomical calculations

#### UI Layer - Data Entry
- [x] **PersonsScreen.kt** - Person management screen
  - List view of saved persons
  - Empty state with add prompt
  - Integration with ViewModel & Database

- [x] **AddPersonDialog.kt** - Person creation dialog
  - Form validation
  - Name, birth date/time, location
  - Integration with LocationPickerDialog
  - **Auto-timezone detection** based on coordinates (Asia/Manila, America/New_York, etc.)

- [x] **LocationPickerDialog.kt** - Location selection
  - Hierarchical navigation (Country → Region → City)
  - Comprehensive Philippines data (17 regions, 150+ cities)
  - Global search
  - Recent countries with pastel colors
  - Returns coordinates with location name

- [x] **Form Components**
  - FormTextField - Custom text input
  - FormDatePicker - Material 3 date picker
  - FormTimePicker - Material 3 time picker

#### Repository & ViewModel Layer
- [x] **PersonRepository.kt** - Data access layer
  - Abstracts database operations
  - Flow-based reactive data

- [x] **PersonsViewModel.kt** - State management
  - Persons list as StateFlow
  - Add/remove/update operations

#### Build Configuration
- [x] **build.gradle.kts** - Dependencies
  - Astronomy Engine (v2.1.19) via JitPack
  - Room Database (2.6.1) with KSP
  - Material Icons Extended
  - ViewModel Compose

- [x] **TransitService.kt** - Real-time planetary transit calculations
  - `getCurrentTransits()` - Calculate current planetary positions with retrograde detection
  - `checkRetrograde()` - Detect retrograde motion by comparing positions 1 day apart
  - `calculateTransitAspects()` - Find aspects between transiting and natal planets
  - `groupTransitAspects()` - Group aspects by transiting planet with weighted summaries
  - `getPlanetGlyph()` - Get Unicode symbols for planets

- [x] **MoonTransitService.kt** - Lunar transit and phase calculations
  - `getMoonSign()` - Current moon's zodiac sign
  - `calculateMoonTransits()` - Moon sign changes over date range (binary search precision to 1 minute)
  - `findExactTransitTime()` - Precise sign change timing using binary search
  - `getCurrentMoonPhase()` - Phase name and illumination percentage
  - `generateMoonCalendar()` - Daily moon calendar with VOC info
  - `checkVoidOfCourse()` - VOC detection (6 hours before sign change)
  - `getMoonLongitude()` - Current ecliptic longitude
  - `findNextSignEntry()` - When moon enters specific sign

- [x] **MoonCorrespondences.kt** - Magical correspondences database
  - `getMoonSignCorrespondences()` - Sign-specific magical data
  - `getPhaseEmoji()` - Moon phase emoji symbols
  - Comprehensive spell types and correspondences for all 12 signs
  - Herbs, crystals, colors, energies per sign

- [x] **ChartConstants.kt** - Chart rendering constants (NEW - refactored from ChartRenderingService)
  - `ZODIAC_COLORS` - 12 zodiac colors
  - `HOUSE_COLORS` - 12 house colors
  - `PLANET_SYMBOLS` - Unicode planet glyphs
  - `PLANET_COLORS` - Natal planet colors
  - `TRANSIT_COLORS` - Transit planet colors (brighter)
  - `SIGN_NAMES` - Zodiac sign names

- [x] **ChartHelpers.kt** - Chart rendering utilities (NEW - refactored from ChartRenderingService)
  - `darkenColor()` - Hex color darkening
  - `getChartCoordinates()` - Astronomical longitude to SVG coordinates (Ascendant at 9 o'clock)
  - `renderZodiacSymbol()` - Custom SVG paths for all 12 zodiac signs
  - `getStrokeDashArray()` - Aspect line dash patterns

- [x] **BiWheelChartService.kt** - Bi-wheel chart generation (NEW - refactored from ChartRenderingService)
  - `generateBiWheelChartSVG()` - Main bi-wheel (natal + transits) chart generator
  - `generateTransitPlanets()` - Transit planets on outer wheel (no circles, larger symbols)
  - `generateNatalZodiacDegreeMarkers()` - Detailed 360° degree markers (4 sizes)
  - `generateBiWheelHouseCusps()` - House lines extending to outer transit ring
  - Separate inner natal wheel (420-525) and outer transit wheel (525-610, touching)

- [x] **ChartRenderingService.kt** - SVG natal chart generation (REFACTORED - now focused on natal charts only)
  - `generateNatalChartSVG()` - Main SVG with `preserveAspectRatio="xMidYMid meet"` for full height
  - `getChartCoordinates()` - Unified coordinate conversion (Ascendant at 9 o'clock/180°)
  - `renderZodiacSymbol()` - **Custom SVG paths for all 12 zodiac signs** (not Unicode, accepts size multiplier)
  - `generateDegreeMarkers()` - Degree markers with **degree labels** (0°, 30°, 60°, etc.)
  - `generateZodiacWedges()` - Zodiac wedges (r=420-525) with **custom SVG symbols**
  - `generateHouseWedges()` - House wedges (r=150-200) with cusp lines (r=200-420)
  - `generatePlanetMarkers()` - Planets at r=380 with **dashed circles** (stroke-dasharray="4,2")
  - `generatePlanetInfoStack()` - **Planet info rings** showing degrees (r=340), zodiac symbols (r=310), minutes (r=280), and retrograde indicators (r=260)
  - `generateAspectLines()` - Aspect lines **INSIDE inner circle** at r=150 with dash patterns
  - `getStrokeDashArray()` - Different dash patterns per aspect type
  - `darkenColor()` - Color darkening utility for degree markers
  - `adjustPlanetPositions()` - Collision avoidance for overlapping planets
  - **Major Fixes:**
    - ✅ Custom SVG zodiac symbols (Aries, Taurus, Gemini, etc.) instead of Unicode
    - ✅ Degree labels showing actual numbers (0°, 30°, 60°, 90°, etc.)
    - ✅ Aspect lines drawn INSIDE at r=150 (not outside)
    - ✅ Different dash patterns: Conjunction/Opposition (solid), Trine/Sextile (4,2), Square (8,4), Minor (2,2)
    - ✅ Applying aspects thicker (2.5) vs separating (1.5)
    - ✅ Small circle at midpoint of each aspect line (r=4)
    - ✅ Dashed circles around all planets (stroke-dasharray="4,2")
    - ✅ Full height chart display (no width/height on SVG, only viewBox)
    - ✅ Correct zodiac colors from React (#ff6b6b, #4ecdc4, #ffe66d, etc.)
    - ✅ **Planet info stack rings** with degrees, zodiac symbols (scaled 0.8x), minutes, and retrograde indicators
    - ✅ **Cardinal angle labels** (ASC, DSC, IC, MC) positioned outside chart at r=570
    - ✅ **Planet info alignment fix** - symbols and info perfectly synchronized

- [x] **ChartScreen.kt** - Chart display integration
  - Person selection dropdown in app bar (Material 3 design)
  - Adaptive person selector with OutlinedButton and DropdownMenu
  - Colorful header with person avatar and compact birth details (#ff91e9)
  - Black info card with white text (birth date in **readable format** "February 1, 1994 at 9:28 AM", location, coordinates)
  - Chart calculation on person selection
  - SVG display using Android WebView with transparent background
  - Full-page scrollable content (not just chart area)
  - Loading/error/empty state handling
  - Zoom support for chart visualization
  - **Clickable planets** with JavaScript bridge
  - **PlanetInfoDialog** with cosmic theme and planet-specific colors

- [x] **ChartViewModel.kt** - Chart state management
  - `ChartUiState` sealed class (Empty, Loading, Success, Error)
  - `selectPerson()` - Triggers chart calculation
  - `calculateChart()` - Asynchronous chart generation with **proper UTC conversion** using person's timezone
  - Error handling with user-friendly messages
  - Converts local birth time to UTC before astronomical calculations

- [x] **BaziCompatibilityService.kt** - Synastry Analysis
  - `calculateCompatibility()` - Multi-factor scoring
  - Element Harmony (30%), Spouse Palace (25%), Day Master (15%)
  - Priority-based analysis with strengths and challenges logic
  - Contextual advice based on Day Master interactions

- [x] **Turso Cloud Sync** - Remote Data Integration
  - `TursoHttpClient` - HTTP-based SQL pipeline execution
  - `UserRepositoryTurso` - Remote user authentication and management
  - `PersonSyncRepository` - Two-way sync between Room DB and Turso
  - `UserManagementViewModel` - Admin tools connected to remote database


### 📋 Future/Pending

#### High Priority - Interpretations (Not Yet Ported)

The React project has extensive interpretation utilities that need porting:

- [ ] **SignInterpretationsService.kt**
  - Port from `signInterpretations.ts`
  - Planet in sign interpretations
  - Rising sign interpretations (from `risingSignInterpretations.ts`)

- [ ] **HouseInterpretationsService.kt**
  - Port from `houseInterpretations.ts`
  - Planet in house interpretations
  - House themes (from `houseThemes.ts`)

- [ ] **AspectInterpretationsService.kt**
  - Port from `aspectInterpretations.ts`, `aspectUtilities.ts`
  - Planet-to-planet aspects (from `planetaryAspects.ts`)
  - Celestial point aspects (from `celestialPointAspects.ts`)
  - Angle aspects (from `angleAspects.ts`)

- [ ] **DignityInterpretationsService.kt**
  - Port from `dignityInterpretations.ts`
  - Rulership, exaltation, detriment, fall
  - Essential dignities

- [ ] **EventInterpretationsService.kt**
  - Port from `eventInterpretations.ts`, `eventData.ts`
  - Transit data (from `transitData.ts`)
  - Retrograde stations (from `retrogradeStations.ts`)

- [ ] **Interpretation UI Components**
  - Text display for interpretations
  - Expandable sections for each planet/house/aspect
  - Summary view vs detailed view

#### Lower Priority

- [ ] **SynastryScreen.kt** - Synastry chart comparison
  - Two-person chart comparison
  - Aspect grid between charts
  - Composite/Davison charts

- [ ] **Export/Sharing**
  - Save chart as image
  - PDF export
  - Share chart data

## Dependencies Between Files

### Core Flow: Person → Chart Generation

```
PersonsScreen.kt
    ↓ (selects person)
ChartScreen.kt
    ↓ (extracts birth data)
AstroCalculationService.kt
    ├→ HouseSystemService.kt (houses, ASC, MC)
    ├→ CelestialPointsService.kt (Lilith, Chiron, Nodes, etc.)
    ├→ AstrologyConstants.kt (planets, signs, aspects)
    └→ Astronomy Engine (planetary positions)
    ↓ (returns NatalChartData)
ChartRenderingService.kt
    ↓ (generates SVG)
ChartScreen.kt (displays chart)
```

### Data Flow: Add Person

```
PersonsScreen.kt
    ↓ (tap add button)
AddPersonDialog.kt
    ↓ (tap birth place field)
LocationPickerDialog.kt
    ↓ (select location)
AddPersonDialog.kt (receives coordinates)
    ↓ (tap save)
PersonsViewModel.kt
    ↓ (insert via repository)
PersonRepository.kt
    ↓ (insert via DAO)
PersonDao.kt
    ↓ (persist to Room DB)
AppDatabase.kt
    ↓ (Flow emits update)
PersonsScreen.kt (updated list)
```
