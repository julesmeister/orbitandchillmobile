# Orbit & Chill Mobile - Developer Guide for Claude Code

> **This file contains instructions for Claude Code instances working in this repository.**

## Build, Lint & Test Commands

### Fast Development
```bash
# Build debug APK (fast dev build, no minification)
gradlew.bat assembleDebug
```

### Release (AAB)
```bash
# Quick: build AAB with current version (versionCode auto-increments from git history)
gradlew.bat bundleRelease

# Full release: set version name + build AAB in one command
.\release.ps1                    # prompts for version name
.\release.ps1 -Version "1.3"     # non-interactive, CI-friendly
```

The `release.ps1` script updates `versionName` in `build.gradle.kts`, builds the AAB, and prints the output path + suggested git commit message.

### Build Optimizations
- `gradlew.bat assembleDebug` is the fastest build — use for iterative development
- `gradlew.bat bundleRelease` runs R8 minification which takes 5-7 minutes
- DO NOT use Select-String or pipe commands with gradlew — they cause errors on this system
- If KSP is out of date after Room schema changes: `gradlew.bat clean assembleDebug`

### Common Build Issues
- **Unresolved imports**: Check that package names match directory structure
- **KSP errors**: Room database changes may require clean build
- **Material 3 Adaptive API**: Use `androidx.compose.material3.adaptive.currentWindowAdaptiveInfo()` and `androidx.window.core.layout.WindowWidthSizeClass`, NOT `windowsizeclass` package
- **Astronomy Engine imports**: Must explicitly import `io.github.cosinekitty.astronomy.Observer` and other classes

### Version Management
- **`versionCode`**: Auto-computed from `git rev-list --count HEAD` — increments with every commit
- **`versionName`**: Only field to update manually, in `app/build.gradle.kts`
- **`APP_VERSION`** (`data/AppConfig.kt`): Reads from `BuildConfig.VERSION_NAME` — always in sync
- Use `.\release.ps1 -Version "1.3"` to set version and build in one step

### Lint Configuration
- `NotificationPermission` lint is disabled in app/build.gradle.kts
- No specific lint commands configured yet

### Testing
- JUnit tests: `gradlew.bat test`
- Android instrumentation tests: `gradlew.bat connectedAndroidTest`
- Testing coverage: See docs/process/TESTING_GUIDE.md for manual testing workflows

## High-Level Architecture

### Tech Stack
- **Language**: Kotlin
- **UI**: Jetpack Compose with Material 3 Design System
- **Database**: Room (v2.8.5) with KSP compiler
- **Astronomy Engine**: Cosinekitty Astronomy v2.1.19 (JitPack)
- **Architecture**: MVVM with StateFlow
- **Build**: Gradle with Kotlin DSL (.kts)
- **Min SDK**: 29, Target SDK: 36

### Layer Architecture

```
┌─────────────────────────────────────────────┐
│             UI Layer (Compose)              │
│  Screens, Components, Dialogs, ViewModels  │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│           Service Layer (Logic)             │
│  Chart Rendering, Astro Calculations,      │
│  Interpretations, Transits, Moon Magic     │
└─────────────────┬───────────────────────────┘
                  │
┌─────────────────▼───────────────────────────┐
│          Data Layer (Persistence)           │
│  Room Database, DAOs, Repositories,        │
│  Data Models, Constants                     │
└─────────────────────────────────────────────┘
```

### Modular Component Organization

The codebase follows a **modular, single-responsibility** pattern with files kept under 300 lines:

**UI Components** (ui/components/):
- Form components (FormTextField, FormDatePicker, FormTimePicker)
- Chart display (ChartContentView, ChartHeader, ChartStateComponents)
- Planet dialogs (PlanetInfoDialog, AspectInfoDialog, DignityInfoDialog)
- Transit components (TransitComponents, TransitDialogs, TransitAspectRow)
- Bubble overlays (BubbleComponents)
- Aspect display (AspectComponents)

**Screen Components** (ui/screens/):
- Main screens: PersonsScreen, ChartScreen, MoonScreen, SynastryScreen, AstronomyScreen
- Moon screen modular split (ui/screens/moon/):
  - MoonPhaseComponents.kt (83 lines)
  - MoonTransitComponents.kt (239 lines)
  - MoonCorrespondenceComponents.kt (333 lines)

**Dialog Components** (ui/dialogs/):
- AddPersonDialog.kt (178 lines, orchestrator)
- AddPersonDialogForm.kt (263 lines, extracted form components: NameField, DateTimeRow, BirthPlaceSection with autocomplete)
- LocationPickerDialog.kt (220 lines, refactored)
- Location picker modules (ui/dialogs/location/):
  - LocationModels.kt (data classes)
  - LocationItemComponents.kt (display components)
  - LocationSelectionComponents.kt (selection screens)
  - GlobalSearchComponents.kt (search with API fallback)

**Service Layer** (service/):
- **Chart Rendering** (modular architecture):
  - ChartRenderingService.kt (natal charts, 413 lines)
  - BiWheelChartService.kt (transit charts, 181 lines)
  - ChartConstants.kt (colors, symbols, 65 lines)
  - ChartHelpers.kt (utilities, 85 lines)
- **Calculations**:
  - AstroCalculationService.kt (main planetary calculations)
  - HouseSystemService.kt (Placidus houses)
  - CelestialPointsService.kt (Lilith, Chiron, Nodes, Part of Fortune, Vertex)
  - TransitService.kt (real-time transits with retrograde detection)
  - MoonTransitService.kt (lunar transits, phases, VOC detection)
- **Interpretations** (726+ total):
  - AspectInterpretationService.kt (270+ aspects with 246 real-world scenarios)
  - SignInterpretationService.kt (132 planet-in-sign)
  - HouseInterpretationService.kt (120 planet-in-house + 144 house cusp signs)
  - RisingSignInterpretationService.kt (12 rising signs)
  - DignityInterpretationService.kt (28 essential dignities)
  - RetrogradeInterpretationService.kt (8 retrograde planets)
  - TransitInterpretationService.kt (12 major outer planet transits)
- **Modular Interpretation Data**:
  - Dignity split (service/dignity/): SunDignities, MoonDignities, MercuryDignities, VenusDignities, MarsDignities, JupiterDignities, SaturnDignities, UranusDignities, NeptuneDignities, PlutoDignities
  - Aspect scenarios split (service/): MoonAspectScenarios, MercuryAspectScenarios, VenusAspectScenarios, MarsAspectScenarios, JupiterAspectScenarios, SaturnAspectScenarios, UranusAspectScenarios, NeptuneAspectScenarios
  - Transit interpretations (service/transit/): TransitInterpretationData, JupiterTransits, SaturnTransits, OuterPlanetTransits

### Key Data Flow: Person → Chart

```
PersonsScreen (select person)
    ↓
ChartViewModel.selectPerson()
    ↓
ChartViewModel.calculateChart()
    ├→ Convert local birth time to UTC using person.timezone
    ├→ AstroCalculationService.calculatePlanetaryPositions()
    │   ├→ Astronomy Engine (planetary positions)
    │   ├→ HouseSystemService (Placidus houses, ASC, MC)
    │   └→ CelestialPointsService (special points)
    ├→ ChartRenderingService.generateNatalChartSVG()
    │   OR BiWheelChartService.generateBiWheelChartSVG()
    └→ Update UI state with SVG
    ↓
ChartScreen displays chart in WebView
```

## Important Patterns & Conventions

### 1. Timezone & UTC Handling (CRITICAL)

**The Astronomy Engine requires UTC time, not local time.** Person entity includes a `timezone` field (e.g., "Asia/Manila", "America/New_York") used to convert local birth time to UTC before astronomical calculations.

```kotlin
// CORRECT - Convert to UTC first
val birthDateTime = person.birthDateTime // Local time (9:28 AM)
val timezone = ZoneId.of(person.timezone) // "Asia/Manila"
val utcDateTime = birthDateTime.atZone(timezone).withZoneSameInstant(ZoneOffset.UTC)
val time = Time(utc.year, utc.monthValue, utc.dayOfMonth,
                utc.hour, utc.minute, utc.second.toDouble())

// INCORRECT - Using local time directly
val time = Time(person.birthDateTime.year, ...) // WRONG!
```

This ensures accurate Ascendant and house calculations. Without proper timezone conversion, the Ascendant can be completely wrong (e.g., 125° Leo instead of 5.9° Aries).

### 2. Material 3 Adaptive Layout

Use `currentWindowAdaptiveInfo()` for responsive tablet/phone layouts:

```kotlin
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

val windowAdaptiveInfo = currentWindowAdaptiveInfo()
val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

if (isTablet) {
    Row { /* Side-by-side layout */ }
} else {
    Column { /* Stacked layout */ }
}
```

### 3. Chart Rendering Architecture

**SVG Generation with Coordinate Systems:**
- **Ascendant at 9 o'clock**: Charts rotate to place Ascendant at 180° (left side)
- **Custom SVG symbols**: Zodiac signs use custom SVG paths (not Unicode fonts) via `renderZodiacSymbol()`
- **Bi-wheel charts**: Inner wheel (natal, r=420-525), outer wheel (transits, r=525-610)
- **House lines**: Extend from inner circle through both wheels
- **Aspect lines**: Drawn INSIDE at r=150 with varying dash patterns
- **Degree markers**: Four sizes (major at 0°, 30°, 60°, etc.)

**Key Services:**
- `ChartRenderingService.generateNatalChartSVG()` - Single natal chart
- `BiWheelChartService.generateBiWheelChartSVG()` - Natal + transit overlay
- `ChartHelpers.getChartCoordinates()` - Convert astronomical longitude to SVG coordinates

### 4. Google Sign-In & Auth Bridge

**Authentication flow:**
1. User taps "Sign In with Google" in Settings
2. `GoogleSignInHelper` launches Google account picker via `rememberLauncherForActivityResult`
3. On success, gets ID token from `GoogleSignInAccount.idToken`
4. `AuthBridgeClient` POSTs `{ provider: "google", token, deviceInfo }` to `BACKEND_URL/api/auth/mobile`
5. Backend verifies token with Google's `tokeninfo?id_token=...` endpoint
6. On success, backend returns JWT + user data; `UserSession` stores in SharedPreferences
7. Admin (`orbitandchill@gmail.com`) auto-gains admin panel access — no manual toggle

**Key files:**
- `auth/GoogleSignInHelper.kt` — Android Google Sign-In SDK wrapper, calls `requestIdToken(webClientId)`
- `auth/AuthBridgeClient.kt` — OkHttp POST to backend `/api/auth/mobile`
- `auth/UserSession.kt` — JWT + user info in SharedPreferences
- `data/AppConfig.kt` — `BACKEND_BASE_URL`, `GOOGLE_WEB_CLIENT_ID`, `GOOGLE_ANDROID_CLIENT_ID`

**OAuth Credential Architecture (three client IDs in one GCP project):**

| Client ID (suffix) | Type | Purpose |
|---|---|---|
| `u1fcv0...` | Web | Passed to `requestIdToken()` — same for debug + release |
| `088mbs0...` | Android | SHA-1 `25:AE:4B:...` (debug keystore) — validates Android Studio installs |
| `94i75...` | Android | SHA-1 `06:D6:2F:...` (Play App Signing) — validates Play Store installs |

The web client ID is used in code for the actual token request. The two Android client IDs coexist in the GCP project solely for SHA-1 fingerprint validation by Google Play Services — they are never passed to `requestIdToken()`. `GOOGLE_ANDROID_CLIENT_ID` is a `buildConfigField` that varies by build type (debug vs release) for reference/documentation.

**Adding a new debug machine:** Create another Android OAuth client ID in GCP with the new machine's debug SHA-1. Add to `defaultConfig.buildConfigField` in `build.gradle.kts`. No other code changes needed.

**Backend dependency:** The web project at `orbit-and-chill` must have its `/api/auth/mobile` route deployed. The `verifyGoogleToken` function must accept ID tokens (`?id_token=...` not `?access_token=...`) and accept both `accounts.google.com` and `https://accounts.google.com` as valid issuers.

**Fallback:** If backend is unreachable, the app still shows signed-in state locally (Toasts explain the sync status).

### 5. Modular File Organization

**Rule: Keep files under 300 lines.** When a file exceeds this:

1. Create a subdirectory for the module (e.g., `moon/`, `location/`, `dignity/`)
2. Split into focused, single-responsibility components
3. Keep main file as orchestrator that imports components
4. Use descriptive file names indicating contents

**Example splits:**
- MoonScreen.kt (728 → 172) split into moon/ subdirectory with 3 component files
- LocationPickerDialog.kt (692 → 220) split into location/ subdirectory with 4 component files
- DignityInterpretations.kt (1474 → 26) split into dignity/ subdirectory with 10 planet files

### 5. Interpretation Services Pattern

All interpretation services follow a consistent pattern:

```kotlin
object AspectInterpretationService {
    private val interpretations = mapOf(
        "Sun-Moon-Conjunction" to AspectInterpretation(
            planet1 = "Sun",
            planet2 = "Moon",
            aspect = "Conjunction",
            interpretation = "Core interpretation...",
            scenario = "Real-world example..." // Added modularly
        ),
        // More interpretations...
    )

    fun getInterpretation(planet1: String, planet2: String, aspect: String): AspectInterpretation? {
        val key = listOf("$planet1-$planet2-$aspect", "$planet2-$planet1-$aspect")
        return key.firstNotNullOfOrNull { interpretations[it] }
    }
}
```

**Separation of concerns:**
- Core interpretation text in main service file
- Real-world scenarios in separate modular files (e.g., MoonAspectScenarios.kt)
- Planet-specific files for large datasets (dignity/, transit/)

### Card Color & Contrast Standard

Reference implementations: Solar Return tab (color variety) and Profections tab (contrast).

- **Shared palettes**: `ui/components/OrbitAccentCards.kt` (`OrbitAccent`, `AccentSectionCard`, `TintedItem`, `TintedCircleText`, `TintedChip`) and `ui/components/OrbitReadablePalette.kt` (`OrbitPalette.sign()/planet()/element()`). Tab-level color helpers must delegate to `OrbitPalette` rather than define their own hex maps.
- **Readable data colors**: sign/planet/element colors double as text and icon colors, so use deep ~600–800 shades. Never use pastels (e.g. `0xFFFDD835`, `0xFFBDBDBD`, `0xFF90CAF9`) for text. Use `color.copy(alpha = 0.06f–0.20f)` only for fills.
- **Containers**: a tinted card gets `OrbitWhite` inner panels. A neutral card is `OrbitWhite`, with accent-tinted or `surfaceContainer` inner panels. Don't use the translucent `OrbitCardBg`; it goes muddy when stacked.
- **No faded accent text** (`accent.copy(alpha = 0.7f)`): use the full accent or `onSurfaceVariant`.
- **No off-theme M3 slots** (`secondary*`, `tertiary*`, `primaryContainer`); use an `OrbitAccent` tint fill with full-accent text.
- **Variety**: give each section on a screen a different accent.

### 6. State Management with ViewModels

```kotlin
@Composable
fun ChartScreen(viewModel: ChartViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsState()

    when (uiState) {
        is ChartUiState.Empty -> EmptyState()
        is ChartUiState.Loading -> LoadingState()
        is ChartUiState.Success -> DisplayChart((uiState as ChartUiState.Success).chartData)
        is ChartUiState.Error -> ErrorState((uiState as ChartUiState.Error).message)
    }
}
```

All ViewModels use sealed classes for UI state and StateFlow for reactive updates.

### 7. Room Database with Type Converters

```kotlin
@Entity(tableName = "persons")
data class Person(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val birthDateTime: LocalDateTime,
    val timezone: String, // Added in v2 - e.g., "Asia/Manila"
    val birthPlace: String,
    val latitude: Double,
    val longitude: Double
)

// Type converters handle LocalDateTime serialization
class Converters {
    @TypeConverter
    fun fromTimestamp(value: String?): LocalDateTime? {
        return value?.let { LocalDateTime.parse(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: LocalDateTime?): String? {
        return date?.toString()
    }
}
```

**Database version**: 2 (added timezone field)
**Migration strategy**: Destructive (development phase)

## Key Files Reference

### Core Configuration
- `app/build.gradle.kts` - Dependencies, SDK versions (minSdk 29, targetSdk 36)
- `settings.gradle.kts` - Project settings
- `build.gradle.kts` - Root build file

### Entry Point
- `MainActivity.kt` - App entry, navigation setup

### Critical Services
- `AstroCalculationService.kt` - **Main planetary calculations** with UTC handling
- `ChartRenderingService.kt` - **Natal chart SVG generation** (refactored, 413 lines)
- `BiWheelChartService.kt` - **Transit bi-wheel charts** (refactored, 181 lines)
- `HouseSystemService.kt` - **Placidus house calculations** with accurate ASC/MC
- `TransitService.kt` - **Real-time planetary transits** with retrograde detection
- `MoonTransitService.kt` - **Lunar transits, phases, VOC** with binary search precision
- `GeocodingService.kt` - **Nominatim API location lookup** via orbitandchill.com proxy

### Important Constants
- `AstrologyConstants.kt` - Planets, signs, aspects, orbs, body mappings
- `ChartConstants.kt` - Colors, symbols, rendering constants

### ViewModels
- `ChartViewModel.kt` - Chart state management with UTC conversion
- `PersonsViewModel.kt` - Person CRUD operations
- `MoonTransitViewModel.kt` - Moon transit state

### Documentation
- `docs/PROJECT_STRUCTURE.md` - **Complete file organization and implementation status**
- `docs/architecture/TECHNICAL_NOTES.md` - **Astronomy Engine integration, coordinate systems**
- `docs/process/TESTING_GUIDE.md` - Manual testing workflows
- `docs/process/CHANGELOG.md` - Notable changes, newest first
- `docs/architecture/CHART_SYSTEM_SWITCHING.md` - **Chart system (PLAC/DRAC/VEDIC) architecture — UI scaffolding only, do not wire up yet**
- `CHART.md` - **Natal chart system documentation** and interpretation coverage (726+ interpretations, 86% complete)
- `SYNASTRY.md` - **Compatibility analysis framework** (planning phase)

## Astronomy Engine Integration

### Key Concepts

**Coordinate Systems:**
- **Ecliptic** (0-360°): Zodiac longitude, 0° Aries = 0°, 30° = 0° Taurus
- **Equatorial** (RA/Dec): Right Ascension in hours, Declination in degrees
- **Horizontal** (Alt/Az): Observer-specific, for rise/set times

**Time Handling:**
- `Time()` constructor expects **UTC values only**
- Convert local birth time to UTC using timezone before calculations
- Example: 9:28 AM Asia/Manila (GMT+8) → 1:28 AM UTC

**House Systems:**
- **Placidus**: Most common, unequal houses based on latitude/time
- Cardinal angles (ASC, IC, DC, MC) calculated first
- Intermediate cusps calculated proportionally

**Special Calculations:**
- **Chiron**: Linear interpolation between Swiss Ephemeris reference points (1990-2025)
- **Lunar Nodes**: Mean Node formula (always retrograde, 180° apart)
- **Lilith**: Black Moon Lilith via `searchLunarApsis()` for moon apogee
- **Part of Fortune**: Day/night formula based on Sun/Moon/Ascendant

### Common Functions

```kotlin
import io.github.cosinekitty.astronomy.*

val time = Time(year, month, day, hour, minute, second) // UTC!
val observer = Observer(latitude, longitude, elevation)

// Planetary positions
val vector = geoVector(Body.Jupiter, time, Aberration.None)
val ecliptic = equatorialToEcliptic(vector)
val longitude = ecliptic.elon // 0-360°

// Sidereal time for houses
val siderealTime = siderealTime(time)

// Moon calculations
val moonVector = geoVector(Body.Moon, time, Aberration.None)
val apsis = searchLunarApsis(time) // For Lilith
```

## Recent Major Updates

### June 2026 - Geocoding API Fallback & Build Automation
- **Nominatim Geocoding**: New `GeocodingService.kt` — API fallback when location not found locally via orbitandchill.com proxy (direct openstreetmap.org fallback)
- **WorldCities Expansion**: Added 39 new entries (Puerto Rico, Guam, USVI, Cuba, Dominican Republic, Haiti, Belize, 20+ Caribbean/South American territories)
- **File Split**: AddPersonDialog (330→178) split into AddPersonDialogForm.kt (263) with NameField, DateTimeRow, BirthPlaceSection
- **Build Automation**: `release.ps1` script for one-command version bump + AAB build; versionCode auto-computes from git history
- **Snackbar Feedback**: Location selection confirmations in AddPersonDialog + reusable snackbar param on OrbitFormDialog
- **Deprecation Fixes**: Suppressed Google Sign-In API warnings

### May 2026 - Production Integration & Remote Database
- **Turso Integration**: Switched to `UserRepositoryTurso` for production user management.
- **Cloud Sync**: Integrated `PersonSyncRepository` for automatic backup of chart data.
- **Bazi Synastry**: Implemented advanced compatibility logic with priority weighting.
- **UI Polish**: Standardized `WavyDivider` (2dp/15dp) across all feature cards.
- **City Database**: Expanded `WorldCities.kt` to include 400+ global major cities.

### October 2025 - Tablet Adaptive Layouts & File Refactoring
- **Synastry screen**: Side-by-side person selectors on tablets, red heart icon
- **PersonsScreen**: Magnifying bubble indicator for alphabet scroller
- **File splits**: MoonScreen (728→172), LocationPickerDialog (692→220)
- **Import fix**: Corrected Material 3 Adaptive API imports in SynastryScreen

### Recent Interpretation Additions
- **Transit Interpretations** (12 major): Jupiter, Saturn, Uranus, Neptune, Pluto to Sun/Moon
- **Dignity Interpretations** (28 total): Domicile, Exaltation, Detriment, Fall for 7 traditional planets
- **Retrograde Interpretations** (8 total): Mercury through Pluto with gifts, challenges, integration
- **Aspect Scenarios** (246 total): Real-world examples for ALL planetary aspects
- **House Cusp Signs** (144 total): All 12 houses × 12 signs complete

### Chart Rendering Evolution
- **Modular refactor**: Split into 4 files (ChartRenderingService, BiWheelChartService, ChartConstants, ChartHelpers)
- **Bi-wheel charts**: Natal + transit overlay with independent house rotation
- **Custom SVG symbols**: All zodiac signs use custom paths (not Unicode fonts)
- **Planet info rings**: Degrees, zodiac symbols, minutes, retrograde indicators
- **Cardinal angle labels**: ASC, DSC, IC, MC positioned outside chart at r=570
- **Interactive planets**: JavaScript bridge with cosmic-themed dialogs

### Moon Magic Features
- **MoonScreen**: Lunar transits, phases, void of course detection
- **Moon calendar**: 30-day calendar with VOC warnings (6 hours before sign change)
- **Correspondences**: 60+ spell types, herbs, crystals per zodiac sign
- **Binary search precision**: Transit times accurate to 1 minute

## Current Status & Next Steps

### Completed (Production Ready ✅)
- Accurate astronomical calculations with timezone support
- Beautiful SVG chart rendering (natal + bi-wheel transits)
- 726+ interpretations (86% coverage from React app)
- Interactive planet information dialogs
- Moon magic system with correspondences
- Person management with Room database & **Turso Cloud Sync**
- Remote User Management for Admins (Turso connected)
- Bazi Compatibility & Synastry Framework
- Expanded World Cities database (400+ cities)
- Tablet-responsive adaptive layouts
- Modular, maintainable codebase architecture
- **Monetization & Ad System documentation** ✅
- **Google Sign-In & Auth Bridge** — Full auth flow with orbitandchill.com backend, admin auto-detect
- **Geocoding API Fallback** — Nominatim via orbitandchill.com proxy

### In Progress / Next Priorities
1. **Complete interpretation porting**:
   - Moon Phase interpretations
   - Event interpretations
   - Expand transit interpretations to more planet pairs

2. **Synastry features** (see SYNASTRY.md):
   - Compatibility score calculator (Venus, Moon, Juno, Descendant, 5th House)
   - Aspect grid between charts
   - Bi-wheel synastry visualization
   - Element compatibility service

3. **Export & sharing**:
   - Save charts as images
   - PDF export
   - Share chart data

4. **Advanced charts**:
   - Progressive/Solar Return charts
   - Composite/Davison charts

## Common Pitfalls to Avoid

1. **Never use local time directly with Astronomy Engine** - Always convert to UTC using person.timezone first
2. **Don't use lowercase `windowsizeclass` package** - It doesn't exist; use Material 3 Adaptive API
3. **Don't create files over 300 lines** - Split into modular components in subdirectories
4. **Don't forget explicit imports for Astronomy Engine** - Must import `Observer`, `Time`, etc. explicitly
5. **Don't modify database schema without version bump** - Currently using destructive migration
6. **Don't use Unicode fonts for zodiac symbols in charts** - Use `renderZodiacSymbol()` with custom SVG paths
7. **Don't batch-complete tasks in todo list** - Mark completed immediately after finishing each task
8. **Don't overwrite large files before extracting data** - Work in batches when splitting files

## Code Style & Best Practices

- **Kotlin idiomatic**: Use data classes, sealed classes, extension functions
- **Compose patterns**: Use `remember`, `mutableStateOf`, `collectAsState` appropriately
- **Material 3 theming**: Use `MaterialTheme.colorScheme.*` for colors
- **Naming**: PascalCase for classes, camelCase for functions/properties
- **Comments**: Document complex astronomical calculations and formulas
- **Error handling**: Provide user-friendly error messages in UI state
- **State management**: Keep UI state in ViewModels, not in Composables
- **File organization**: Group related files in subdirectories (moon/, location/, dignity/, transit/)

---

**Last Updated**: June 13, 2026
**Project Status**: Production Ready (Remote Connected)
**Build Status**: ✅ BUILD SUCCESSFUL
