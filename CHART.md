# Natal Chart System - Documentation Index

Welcome to the Orbit and Chill Mobile natal chart system documentation! This Android app generates professional-grade natal charts with accurate astronomical calculations.

## 📚 Documentation Files

### [📁 Project Structure & Implementation](docs/PROJECT_STRUCTURE.md)
Complete overview of the codebase structure, implementation status, and file dependencies.
- Project file organization
- Implementation checklist (what's done, what's pending)
- Data flow diagrams
- Service layer architecture

### [🔧 Technical Notes](docs/architecture/TECHNICAL_NOTES.md)
Technical details about astronomy calculations, coordinate systems, and build status.
- Astronomy Engine integration and usage
- Coordinate system explanations (Ecliptic, Equatorial, Horizontal)
- Placidus house system details
- Chiron and Lunar Nodes calculations
- Current build status

### [🧪 Testing Guide](docs/process/TESTING_GUIDE.md)
How to test the app and what features to expect.
- Build and run instructions
- Step-by-step testing workflow
- Visual guide to chart features
- Expected astronomical output
- Future testing priorities

### [✨ Changelog](docs/process/CHANGELOG.md)
All recent critical fixes and feature additions (January 2025).
- **Native Canvas renderer** - 90% faster chart rendering (Oct 24, 2025)
- Moon sign calculation timezone fix (Oct 23, 2025)
- Timezone & UTC conversion fix (Ascendant accuracy)
- Readable date format
- Planet info stack rings
- Cardinal angle labels (ASC, DSC, IC, MC)
- Clickable planets with information dialog
- Planet-specific color gradients
- Planet info alignment fix
- UI polish (dropdown menu)

### [🐛 Chart Rendering Issues](docs/architecture/CHART_RENDERING_ISSUES.md)
Known rendering bugs and issues that need fixing.
- **CRITICAL**: Zodiac arc color bleeding - Colors bleed into adjacent signs (DAMN STUBBORN!)

### [🔄 Chart System Switching](docs/architecture/CHART_SYSTEM_SWITCHING.md)
Architecture and implementation plan for switching between PLACIDUS, DRACONIAN, and VEDIC chart systems.
- **Current status**: UI scaffolding only — calculations not implemented
- **Important**: Do not wire up switcher until calculation logic is complete

## 🚀 Quick Start

1. **Build the app**
   ```bash
   ./gradlew assembleDebug
   ```

2. **Add a person** with birth data (date, time, location with coordinates)

3. **View natal chart** with:
   - 10 planets + 5 celestial points (15 total bodies)
   - 12 houses with Placidus system
   - Major and minor aspects
   - Interactive features (clickable planets)
   - Beautiful Material 3 design
   - **Note**: Chiron removed due to insufficient accuracy (see docs/features/CHIRON.md)

## ✅ Current Status

**BUILD SUCCESSFUL** - All features working!

### Core Features Complete
- ✅ Accurate astronomical calculations (Astronomy Engine v2.1.19)
- ✅ Timezone-aware UTC conversion
- ✅ Beautiful SVG chart rendering (matches React design)
- ✅ **Bi-wheel transit charts** - Natal + current transits overlay
- ✅ **Moon magic features** - Moon transits, phases, void of course, correspondences
- ✅ Interactive planet information dialogs
- ✅ Cardinal angle labels (ASC, DSC, IC, MC)
- ✅ Person management with database persistence
- ✅ Location picker with global coverage

### Notable Achievements
- ✅ **Native Canvas renderer** - 90% faster chart rendering with Compose Canvas (20-50ms)
- ✅ **Performance breakthrough** - 80% less memory, smooth 60fps scrolling
- ✅ **Ascendant accuracy fix** - Proper UTC conversion ensures correct calculations
- ✅ **Planet info alignment** - Perfect synchronization between symbols and data
- ✅ **Cosmic UI** - Planet-specific gradients and elegant dialog design
- ✅ **Professional quality** - Matches features of commercial astrology software
- ✅ **Transit system** - Real-time planetary positions with aspect calculations
- ✅ **Modular codebase** - Chart rendering split into maintainable modules
- ✅ **Moon astrology** - Complete lunar transit tracking with magical correspondences

### Recent Updates

**Latest: Oct 24, 2025**
- ✅ **Native Canvas Renderer** - Replaced WebView with Compose Canvas for 90% faster rendering
- ✅ **Performance Breakthrough** - Chart viewing now instant (20-50ms vs 300-500ms)
- ✅ **Memory Optimization** - 80% less memory usage per chart (5-10MB vs 30-50MB)

**Oct 23, 2025**
- ✅ **Chiron Removed** - After research, removed from charts (now 15 bodies: 10 planets + 5 points)
- ✅ **Transit Interpretations Rewritten** - All 15 interpretations now beginner-friendly

**For detailed release notes and bug fixes, see [Changelog](docs/process/CHANGELOG.md)**

## 📊 Interpretation Services Status

### ✅ Completed Interpretations
- ✅ **Planet Aspects** (AspectInterpretationService.kt + 7 modular scenario files)
  - All major aspects: conjunction, sextile, square, trine, opposition, quincunx
  - 270+ specific planet-pair interpretations
  - ✨ **NEW: ALL 246 aspects now have practical scenarios!**
  - Separate "interpretation" and "scenario" fields for rich, relatable content
  - **Modular architecture**: Scenarios organized in separate files by planet
    - MoonAspectScenarios.kt (42 scenarios)
    - MercuryAspectScenarios.kt (30 scenarios)
    - VenusAspectScenarios.kt (30 scenarios)
    - MarsAspectScenarios.kt (30 scenarios)
    - JupiterAspectScenarios.kt (24 scenarios)
    - SaturnAspectScenarios.kt (18 scenarios)
    - UranusAspectScenarios.kt (12 scenarios)
    - NeptuneAspectScenarios.kt (6 scenarios)
- ✅ **Planet in Sign** (SignInterpretationService.kt)
  - Sun through Pluto + Lilith in all 12 signs
  - 132 comprehensive interpretations
- ✅ **Planet in House** (HouseInterpretationService.kt)
  - ✨ **NEW: Just ported!**
  - Sun through Pluto in all 12 houses
  - 120 detailed interpretations

### ✅ Completed Interpretations (Continued)
- ✅ **House Cusp Signs** (HouseInterpretationService.kt)
  - ✨ **NEW: Just completed!**
  - All 12 houses × 12 signs (144 interpretations)
  - Complete coverage of how each zodiac sign manifests on each house cusp
- ✅ **Rising Sign Interpretations** (RisingSignInterpretationService.kt)
  - ✨ **NEW: Just ported!**
  - All 12 zodiac signs as Ascendant (12 interpretations)
  - Detailed descriptions of how each rising sign appears to others
- ✅ **Dignity Interpretations** (DignityInterpretationService.kt)
  - ✨ **NEW: Just ported!**
  - Essential dignities: Domicile, Exaltation, Detriment, Fall
  - All 7 traditional planets (Sun through Saturn)
  - 28 comprehensive interpretations
- ✅ **Retrograde Interpretations** (RetrogradeInterpretationService.kt)
  - ✨ **NEW: Just ported!**
  - Mercury through Pluto retrograde in natal charts
  - 8 detailed interpretations with gifts, challenges, and integration guidance
  - Deep psychological and karmic insights
- ✅ **Transit Interpretations** (TransitInterpretationService.kt)
  - ✨ **NEW: Just created!**
  - Major outer planet transits (Jupiter through Pluto) to Sun and Moon
  - 12 comprehensive transit interpretations with timing, phases, and navigation guidance
  - Includes: what's happening, challenges, opportunities, how to navigate, long-term impact
  - Personal planet transits (Moon-Mars) available in TransitData.kt

### ❌ Missing Interpretations & Gaps

**Not Yet Ported from React App:**
- ❌ **Event Interpretations** (eventInterpretations.ts)
- ❌ **Moon Phase Interpretations** (moonPhaseInterpretations.ts)

**Natal Chart Aspect Gaps:**
- ✅ Sun aspects: Complete (all 9 planets)
- ✅ Moon aspects: Complete (all 9 planets)
- ✅ Mercury aspects: Complete (all 8 planets)
- ✅ Venus aspects: Complete (all 7 planets)
- ✅ Mars aspects: Complete (all 6 planets)
- ✅ Jupiter aspects: Complete (all 5 planets)
- ✅ Saturn aspects: Complete (all 4 planets)
- ✅ Uranus aspects: Complete (all 3 planets - Neptune, Pluto, Chiron)
- ✅ Neptune aspects: Complete (all 2 planets - Pluto, Chiron)
- ⚠️ **Ascendant aspects**: Not implemented (would need Ascendant-Planet interpretations)
- ⚠️ **Midheaven aspects**: Not implemented (would need MC-Planet interpretations)
- ⚠️ **Minor aspects**: Not implemented (semi-sextile 30°, semi-square 45°, sesquiquadrate 135°, quintile 72°, bi-quintile 144°)

**Transit Interpretation Gaps:**
- ✅ Jupiter transits: Sun, Moon (2 natal planets covered)
- ✅ Saturn transits: Sun (1 natal planet covered)
- ✅ Uranus transits: Sun (1 natal planet covered)
- ✅ Neptune transits: Sun (1 natal planet covered)
- ✅ Pluto transits: Sun (1 natal planet covered)
- ⏳ **Missing**: Transits to natal Mercury, Venus, Mars, Jupiter, Saturn, Uranus, Neptune, Pluto
- ⏳ **Missing**: Personal planet transits (Moon, Sun, Mercury, Venus, Mars) have basic fallback only

### 📈 Interpretation Coverage
- **Total Available**: 726+ interpretations (48 new interpretations: Dignity, Retrograde, Transit!)
  - 270+ aspect interpretations
  - 246 aspect scenarios (real-world examples)
  - 132 planet-in-sign interpretations
  - 120 planet-in-house interpretations
  - 144 house cusp sign interpretations
  - 12 rising sign interpretations
  - 28 dignity interpretations
  - 8 retrograde interpretations
  - 12 major transit interpretations (outer planets to Sun/Moon)
- **Aspect Scenarios**: ✨ **246 TOTAL** - ALL aspects now have real-world examples!
  - 54 Sun aspects (all aspects complete)
  - 42 Moon aspects (all aspects complete)
  - 30 Mercury aspects (all aspects complete)
  - 30 Venus aspects (all aspects complete)
  - 30 Mars aspects (all aspects complete)
  - 24 Jupiter aspects (all aspects complete)
  - 18 Saturn aspects (all aspects complete)
  - 12 Uranus aspects (all aspects complete)
  - 6 Neptune aspects (all aspects complete)
- **Coverage**: ~86% of React app interpretation library

## 📖 Interpretation System Architecture

This app uses a multi-layered interpretation system that combines traditional astrological data with modern, beginner-friendly language.

### 🎯 How Interpretations Work

**Layer 1: Traditional Interpretations** (Text-Based)
- **Planet in Sign** - How each planet expresses through zodiac signs (132 interpretations)
- **Planet in House** - Life areas where planetary energies manifest (120 interpretations)
- **House Cusp Signs** - How zodiac signs color each life area (144 interpretations)
- **Rising Signs** - First impressions and life approach (12 interpretations)
- **Aspects** - Relationships between planets (270+ interpretations + 246 scenarios)
- **Dignities** - Essential dignities (Domicile, Exaltation, Detriment, Fall) for traditional planets (28 interpretations)
- **Retrogrades** - Internalized planetary energies (8 interpretations)
- **Transits** - Current planetary influences (12 major outer planet transits)

**Layer 2: Life Guidance System** (Attribute-Based)
- **Combined Interpretations** - Synthesizes Planet + Sign + House into actionable attributes
- **9 Life Categories** - Career, Love, Money, Learning, Health, Hobbies, Life Purpose, Home, Social
- **Frequency Scoring** - Items supported by multiple placements rank higher (⭐⭐⭐ system)
- **50+ Attributes** - Strengths, challenges, motivations, talents, core traits per placement

### 📊 Interpretation Style Guide

**Writing Tone & Language**:
- ✅ **Conversational** - Write like texting a friend, not a textbook
- ✅ **Short sentences** - 10-15 words max per sentence
- ✅ **Everyday language** - "luck" not "fortune", "turned up" not "amplified"
- ✅ **Second person YOU** - Make it personal and direct
- ✅ **Relatable metaphors** - Compare to everyday experiences
- ✅ **No jargon** - Explain concepts simply or skip them
- ✅ **Action-oriented** - Tell them WHAT to do, not just WHAT it means

**Example Transformation**:

❌ **Before (Too Formal)**:
> "This is one of the most beneficial transits you can experience. Jupiter expands everything it touches, and your Sun represents your core identity, vitality, and life purpose."

✅ **After (Beginner-Friendly)**:
> "Lucky you! This is like having the universe say 'YES' to everything you do. Think of it as your personal lucky streak - the kind of timing when doors open easily and life just... flows."

### 🗂️ Interpretation Services

**Core Services** (`service/`):
- `AspectInterpretationService.kt` - Planet aspect meanings
- `SignInterpretationService.kt` - Planet-in-sign meanings
- `HouseInterpretationService.kt` - Planet-in-house + house cusp signs
- `RisingSignInterpretationService.kt` - Ascendant interpretations
- `DignityInterpretationService.kt` - Essential dignities (modular by planet)
- `RetrogradeInterpretationService.kt` - Retrograde meanings
- `TransitInterpretationService.kt` - Current planetary influences
- `CombinedInterpretationService.kt` - Life guidance orchestrator

**Modular Data Files** (`service/`):
- **Aspect Scenarios**: `MoonAspectScenarios.kt`, `MercuryAspectScenarios.kt`, etc. (7 files)
- **Dignity Data**: `service/dignity/` (10 planet files)
- **Transit Data**: `service/transit/` (JupiterTransits, SaturnTransits, OuterPlanetTransits)
- **Placement Attributes**: `service/placements/` (144 Sun files, 1,296+ more planned)

### 🎯 Next Priorities

1. **Improve Interpretation Accessibility** (IN PROGRESS!)

   **✅ Completed Accessibility Rewrites:**
   - ✅ Transit Interpretations - 15/15 (100%) - JupiterTransits, SaturnTransits, OuterPlanetTransits
   - ✅ Planet-in-Sign Interpretations - 132/132 (100%) - SignInterpretationService.kt
   - ✅ Planet-in-House Interpretations - 120/120 (100%) - HouseInterpretationService.kt

   **⏳ Remaining Accessibility Work:**
   - ⏳ Simplify aspect interpretations (270+ interpretations) - NEXT PRIORITY
   - ⏳ Add "Explain Like I'm 5" mode toggle
   - ⏳ Create glossary for astrological terms
   - ⏳ Add audio pronunciation for planet/sign names

   _For detailed completion checklists, see [CHANGELOG.md](docs/process/CHANGELOG.md)_

2. **Complete Life Guidance System** (IN PROGRESS)
   - ✅ Sun placements: 144/144 complete (100%)
   - ⏳ Moon placements: 0/144 (next priority)
   - ⏳ Mercury placements: 0/144
   - ⏳ Venus placements: 0/144
   - ⏳ Mars placements: 0/144
   - ⏳ Jupiter placements: 0/144
   - ⏳ Saturn placements: 0/144
   - ⏳ Uranus placements: 0/144
   - ⏳ Neptune placements: 0/144
   - ⏳ Pluto placements: 0/144
   - **Total**: 144/1,440 combinations (10%)

3. **Expand Traditional Interpretations**
   - ⏳ Port Moon Phase interpretations
   - ⏳ Port Event interpretations
   - ⏳ Expand transit interpretations to cover more planet pairs
   - ⏳ Add minor aspect interpretations (semi-sextile, semi-square, sesquiquadrate)

4. **Testing & Validation**
   - ⏳ Edge cases and polar latitudes
   - ⏳ Comparison with professional software
   - ⏳ Transit accuracy verification
   - ⏳ User testing with astrology beginners

5. **Additional Features**
   - ⏳ Export charts as images
   - ⏳ Progressive/Solar Return charts
   - ⏳ Synastry charts (see SYNASTRY.md)

## 🎯 Chart Wheel Anatomy

For a complete visual breakdown of the chart wheel structure with precise measurements and technical terminology, see **[Chart Anatomy Documentation](docs/architecture/CHART_ANATOMY.md)**.

This reference document covers:
- **Natal Chart Anatomy** - 6 concentric layers with exact radii (r=0 to r=570)
- **Bi-Wheel Transit Chart** - Dual wheels with independent house systems
- **Synastry Chart** - Two-person compatibility chart structure
- **SVG Coordinate System** - ViewBox, rotation formulas, positioning
- **Visual Boundaries Tables** - Complete radius reference for all components
- **Technical Terminology** - Astronomical and SVG terms used throughout the codebase

---

## 📖 Additional Resources

- [Astronomy Engine Documentation](https://github.com/cosinekitty/astronomy)
- [Placidus House System](https://www.astro.com/astrology/in_house_e.htm)
- [Swiss Ephemeris](https://www.astro.com/swisseph/)

---

**Last Updated:** January 2025
**Status:** Production Ready ✅
