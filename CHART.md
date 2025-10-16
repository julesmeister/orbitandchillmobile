# Natal Chart System - Documentation Index

Welcome to the Orbit and Chill Mobile natal chart system documentation! This Android app generates professional-grade natal charts with accurate astronomical calculations.

## 📚 Documentation Files

### [📁 Project Structure & Implementation](docs/PROJECT_STRUCTURE.md)
Complete overview of the codebase structure, implementation status, and file dependencies.
- Project file organization
- Implementation checklist (what's done, what's pending)
- Data flow diagrams
- Service layer architecture

### [🔧 Technical Notes](docs/TECHNICAL_NOTES.md)
Technical details about astronomy calculations, coordinate systems, and build status.
- Astronomy Engine integration and usage
- Coordinate system explanations (Ecliptic, Equatorial, Horizontal)
- Placidus house system details
- Chiron and Lunar Nodes calculations
- Current build status

### [🧪 Testing Guide](docs/TESTING_GUIDE.md)
How to test the app and what features to expect.
- Build and run instructions
- Step-by-step testing workflow
- Visual guide to chart features
- Expected astronomical output
- Future testing priorities

### [✨ Recent Fixes & Improvements](docs/RECENT_FIXES.md)
All recent critical fixes and feature additions (January 2025).
- Timezone & UTC conversion fix (Ascendant accuracy)
- Readable date format
- Planet info stack rings
- Cardinal angle labels (ASC, DSC, IC, MC)
- Clickable planets with information dialog
- Planet-specific color gradients
- Planet info alignment fix
- UI polish (dropdown menu)

## 🚀 Quick Start

1. **Build the app**
   ```bash
   ./gradlew assembleDebug
   ```

2. **Add a person** with birth data (date, time, location with coordinates)

3. **View natal chart** with:
   - 10 planets + 6 celestial points (16 total bodies)
   - 12 houses with Placidus system
   - Major and minor aspects
   - Interactive features (clickable planets)
   - Beautiful Material 3 design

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
- ✅ **Ascendant accuracy fix** - Proper UTC conversion ensures correct calculations
- ✅ **Planet info alignment** - Perfect synchronization between symbols and data
- ✅ **Cosmic UI** - Planet-specific gradients and elegant dialog design
- ✅ **Professional quality** - Matches features of commercial astrology software
- ✅ **Transit system** - Real-time planetary positions with aspect calculations
- ✅ **Modular codebase** - Chart rendering split into maintainable modules
- ✅ **Moon astrology** - Complete lunar transit tracking with magical correspondences

### Recent Updates (Latest)
- ✅ **Code refactoring** - Split ChartRenderingService into 4 organized modules
- ✅ **Transit features** - Bi-wheel charts, transit aspects, planet filtering
- ✅ **Moon screen** - Zodiac transits, phases, VOC detection, spell correspondences

## 🎯 Next Priorities

1. **Interpretations** (High Priority)
   - Port interpretation services from React project
   - Planet in sign/house descriptions
   - Aspect interpretations
   - Transit interpretations

2. **Testing & Validation**
   - Edge cases and polar latitudes
   - Comparison with professional software
   - Transit accuracy verification

3. **Features**
   - Export charts as images
   - Progressive/Solar Return charts
   - Synastry charts

## 📖 Additional Resources

- [Astronomy Engine Documentation](https://github.com/cosinekitty/astronomy)
- [Placidus House System](https://www.astro.com/astrology/in_house_e.htm)
- [Swiss Ephemeris](https://www.astro.com/swisseph/)

---

**Last Updated:** January 2025
**Status:** Production Ready ✅
