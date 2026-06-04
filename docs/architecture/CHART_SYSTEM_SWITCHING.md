# Chart System Switching - Architecture & Implementation

> **Status: Fully Implemented — PLACIDUS, DRACONIAN, VEDIC all working**
> **Created: May 15, 2026**
> **Last Updated: May 15, 2026**

## Overview

The app supports three chart systems: **PLACIDUS** (tropical), **DRACONIAN** (North Node-based), and **VEDIC** (sidereal). The implementation uses a **converter pattern** that keeps the existing tropical calculation code untouched and applies zodiac transformations as a post-processing step.

### Architecture: Converter Pattern

```
AstroCalculationService (always tropical/Placidus)
    │
    ▼
ChartViewModel stores tropical data as source of truth
    │
    ▼
ChartSystemConverter converts tropical → target system
    │
    ├─ DraconianConverter (North Node offset)
    ├─ VedicConverter (ayanamsa subtraction)
    └─ PLACIDUS (no conversion needed)
    │
    ▼
UI displays converted chart data
```

This approach ensures:
- **Zero disruption** to existing working tropical calculations
- **Instant switching** — no recalculation needed, just conversion
- **Isolated files** — each converter is independently testable
- **Easy to extend** — add new zodiac systems without touching existing code

---

## Current State Matrix

| Component | File | Status | Notes |
|-----------|------|--------|-------|
| `ChartSystemType` enum | `data/NatalChartData.kt` | ✅ Complete | PLACIDUS, DRACONIAN, VEDIC with abbreviations |
| `NatalChartData.chartSystem` field | `data/NatalChartData.kt` | ✅ Complete | Set by converters |
| `ChartSystemSwitcher` UI | `ui/components/chartheader/ChartSystemSwitcher.kt` | ✅ Active | Tab-style switcher showing PLAC \| DRAC \| VEDIC |
| Header integration | `PhoneChartHeader.kt`, `TabletChartHeader.kt`, `ChartHeader.kt` | ✅ Complete | Switcher wired up in all header variants |
| `ChartViewModel` chartSystem state | `viewmodel/ChartViewModel.kt` | ✅ Complete | StateFlow + `setChartSystem()` method |
| `_tropicalChartData` storage | `viewmodel/ChartViewModel.kt` | ✅ Complete | Source of truth for conversions |
| `onSystemChanged` callback chain | `ChartScreen.kt` → `ChartContentView.kt` → `ChartHeader.kt` | ✅ Complete | Fully wired |
| `AstroCalculationService` | `service/AstroCalculationService.kt` | ✅ Untouched | Always returns tropical (by design) |
| `AyanamsaCalculator` | `service/chartsystem/AyanamsaCalculator.kt` | ✅ Complete | 5 ayanamsa systems supported |
| `DraconianConverter` | `service/chartsystem/DraconianConverter.kt` | ✅ Complete | North Node offset conversion |
| `VedicConverter` | `service/chartsystem/VedicConverter.kt` | ✅ Complete | Sidereal conversion with Lahiri default |
| `ChartSystemConverter` | `service/chartsystem/ChartSystemConverter.kt` | ✅ Complete | Orchestrator |

---

## Chart System Details

### PLACIDUS (Tropical) — Default
- **Zodiac**: Tropical (ecliptic longitude directly from Astronomy Engine)
- **Houses**: Placidus system
- **Conversion**: None — this is the source of truth
- **Status**: ✅ Production ready (unchanged from original)

### DRACONIAN — Implemented
- **Zodiac**: Draconian — North Node rotated to 0° Aries
- **Formula**: `draconianLon = (tropicalLon - northNodeLon + 360) % 360`
- **Properties**:
  - North Node is always at 0° Aries
  - South Node is always at 0° Libra (180°)
  - All angular aspects between planets remain unchanged
  - House cusps remain tropical (spatial divisions)
  - Ascendant and MC remain tropical
- **File**: `service/chartsystem/DraconianConverter.kt`
- **Status**: ✅ Implemented and wired up

### VEDIC (Sidereal) — Implemented
- **Zodiac**: Sidereal — ayanamsa subtracted from tropical longitudes
- **Formula**: `siderealLon = tropicalLon - ayanamsa`
- **Default Ayanamsa**: Lahiri (Chitra Paksha) — official Indian standard
- **Supported Ayanamsas**: Lahiri, Raman, Krishnamurti (KP), Fagan-Bradley, Djwhal Khool
- **Properties**:
  - All angular aspects between planets remain unchanged
  - House cusps remain tropical (spatial divisions)
  - Ascendant and MC remain tropical
  - Signs recalculated based on sidereal longitudes
- **Files**: `service/chartsystem/VedicConverter.kt`, `service/chartsystem/AyanamsaCalculator.kt`
- **Status**: ✅ Implemented and wired up

---

## File Structure

```
service/chartsystem/
├── ChartSystemConverter.kt      # Orchestrator — routes to correct converter
├── DraconianConverter.kt        # North Node offset conversion
├── VedicConverter.kt            # Sidereal conversion with ayanamsa
└── AyanamsaCalculator.kt        # Ayanamsa calculations (5 systems)
```

### Key Design Decisions

1. **Tropical is always the source of truth**
   - `AstroCalculationService` is never modified
   - Tropical data is cached in `_tropicalChartData`
   - All conversions start from tropical, never from converted data

2. **Converters return new data, never mutate**
   - Each converter creates a new `NatalChartData` instance
   - Original tropical data is preserved for re-conversion

3. **Aspects and patterns are unchanged**
   - Angular distances between planets don't change with zodiac conversion
   - Aspect patterns (Grand Trines, T-Squares) remain valid

4. **Houses remain tropical**
   - House cusps are spatial divisions based on time/location
   - Only the sign labels on house cusps are updated

---

## How Switching Works

```kotlin
// User taps "DRAC" in the switcher
ChartScreen → chartViewModel.setChartSystem(ChartSystemType.DRACONIAN)

// ViewModel converts stored tropical data
ChartViewModel.setChartSystem() {
    _chartSystem.value = system
    val tropicalData = _tropicalChartData  // Source of truth
    val convertedData = ChartSystemConverter.convert(tropicalData, system)
    _chartUiState.value = ChartUiState.Success(convertedData)
}

// UI updates instantly — no recalculation needed
```

---

## Critical Warnings

### ⚠️ DO NOT modify `AstroCalculationService.kt`
The tropical/Placidus calculations are production-ready and accurate. The converter pattern exists specifically to avoid touching this file.

### ⚠️ DO NOT remove `_tropicalChartData` from ViewModel
It's the source of truth for all conversions. Without it, switching systems would require full recalculation.

### ⚠️ DO NOT convert from converted data
Always convert from tropical data. Converting from already-converted data would compound errors.

### ⚠️ Ayanamsa estimation in VedicConverter
The Vedic converter currently estimates ayanamsa from the current year rather than the birth date. This introduces a small error (~0.014° per year difference). For production accuracy, the birth date should be passed through the conversion chain.

---

## Related Files

- `data/NatalChartData.kt` — Enum and data model
- `ui/components/chartheader/ChartSystemSwitcher.kt` — Tab switcher UI
- `ui/components/chartheader/PhoneChartHeader.kt` — Phone header
- `ui/components/chartheader/TabletChartHeader.kt` — Tablet header
- `ui/components/ChartHeader.kt` — Main header orchestrator
- `ui/screens/ChartScreen.kt` — Screen with state collection
- `ui/components/ChartContentView.kt` — Content view with passthrough
- `viewmodel/ChartViewModel.kt` — State management + conversion trigger
- `service/AstroCalculationService.kt` — Tropical calculation (untouched)
- `service/chartsystem/` — All converter files

---

**Last Updated**: May 15, 2026
**Status**: Fully Implemented ✅
