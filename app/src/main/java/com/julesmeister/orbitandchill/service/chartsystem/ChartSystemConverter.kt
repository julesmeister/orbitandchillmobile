package com.julesmeister.orbitandchill.service.chartsystem

import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Chart System Converter Orchestrator
 *
 * Converts tropical (default) chart data to other zodiac systems.
 *
 * Architecture:
 * 1. AstroCalculationService always calculates tropical/Placidus charts
 * 2. This converter transforms the tropical result into the target system
 * 3. Original tropical data is never modified
 *
 * This approach ensures:
 * - No disruption to existing working code
 * - Tropical charts remain the source of truth
 * - Each converter is isolated and independently testable
 * - Easy to add new zodiac systems in the future
 */
object ChartSystemConverter {

    /**
     * Convert tropical chart data to the specified chart system
     *
     * @param tropicalData Natal chart data in tropical zodiac (from AstroCalculationService)
     * @param targetSystem The target chart system (PLACIDUS, DRACONIAN, VEDIC)
     * @return NatalChartData in the target system
     */
    fun convert(
        tropicalData: NatalChartData,
        targetSystem: ChartSystemType
    ): NatalChartData {
        return when (targetSystem) {
            ChartSystemType.PLACIDUS -> {
                // Tropical is the default, no conversion needed
                tropicalData.copy(chartSystem = ChartSystemType.PLACIDUS)
            }
            ChartSystemType.DRACONIAN -> {
                DraconianConverter.convertToDraconian(tropicalData)
            }
            ChartSystemType.VEDIC -> {
                VedicConverter.convertToVedic(tropicalData)
            }
        }
    }

    /**
     * Check if conversion is needed
     *
     * @param data Current chart data
     * @param targetSystem Target system
     * @return true if conversion is needed
     */
    fun needsConversion(data: NatalChartData, targetSystem: ChartSystemType): Boolean {
        return data.chartSystem != targetSystem
    }

    /**
     * Get a description of the chart system
     */
    fun getSystemDescription(system: ChartSystemType): String {
        return when (system) {
            ChartSystemType.PLACIDUS -> "Tropical zodiac with Placidus houses"
            ChartSystemType.DRACONIAN -> "Draconian zodiac (North Node at 0° Aries)"
            ChartSystemType.VEDIC -> "Sidereal zodiac (Lahiri ayanamsa)"
        }
    }
}
