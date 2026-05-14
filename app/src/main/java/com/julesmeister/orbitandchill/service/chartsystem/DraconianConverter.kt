package com.julesmeister.orbitandchill.service.chartsystem

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.determineHouse
import kotlin.math.floor

/**
 * Draconian Zodiac Converter
 *
 * The Draconian (or Draconic) zodiac is calculated by subtracting the
 * North Node's tropical longitude from all planetary positions.
 *
 * This effectively rotates the entire chart so that the North Node
 * is always at 0° Aries in the Draconian system.
 *
 * Formula: draconianLongitude = (tropicalLongitude - northNodeLongitude + 360) % 360
 *
 * Key properties:
 * - North Node is always at 0° Aries (0°)
 * - South Node is always at 0° Libra (180°)
 * - All angular aspects between planets remain unchanged
 * - House cusps remain in tropical (houses are spatial, not zodiacal)
 * - The Ascendant and MC are NOT rotated (they remain tropical)
 *
 * Interpretation:
 * The Draconian chart is said to reveal the "soul's purpose" or karmic
 * patterns, as opposed to the tropical chart which shows personality
 * and earthly concerns.
 */
object DraconianConverter {

    /**
     * Convert tropical chart data to Draconian zodiac
     *
     * @param tropicalData Natal chart data in tropical zodiac
     * @return New NatalChartData with Draconian zodiac positions
     */
    fun convertToDraconian(tropicalData: NatalChartData): NatalChartData {
        // Find North Node in tropical data
        val northNode = tropicalData.planets.find { it.name == "northNode" }
            ?: return tropicalData.copy(chartSystem = ChartSystemType.DRACONIAN)

        val northNodeLon = northNode.longitude

        // Convert all planetary positions
        val draconianPlanets = tropicalData.planets.map { planet ->
            val draconianLon = toDraconianLongitude(planet.longitude, northNodeLon)
            val draconianSign = longitudeToSign(draconianLon)
            val newHouse = determineHouse(draconianLon, tropicalData.houses)
            planet.copy(
                longitude = draconianLon,
                sign = draconianSign,
                house = newHouse
            )
        }

        // Houses remain tropical (spatial divisions, not zodiac-dependent)
        // But we update their sign labels based on Draconian longitudes
        val draconianHouses = tropicalData.houses.map { house ->
            house.copy(
                sign = longitudeToSign(house.cusp)
            )
        }

        // Aspects remain unchanged (angular distances don't change)
        // Aspect patterns also remain unchanged

        return NatalChartData(
            planets = draconianPlanets,
            houses = draconianHouses,
            aspects = tropicalData.aspects,
            ascendant = tropicalData.ascendant,
            midheaven = tropicalData.midheaven,
            aspectPatterns = tropicalData.aspectPatterns,
            houseSystem = tropicalData.houseSystem,
            chartSystem = ChartSystemType.DRACONIAN
        )
    }

    /**
     * Convert a tropical longitude to Draconian longitude
     *
     * @param tropicalLongitude Planetary longitude in tropical zodiac (0-360)
     * @param northNodeLongitude North Node's tropical longitude (0-360)
     * @return Draconian longitude (0-360)
     */
    fun toDraconianLongitude(tropicalLongitude: Double, northNodeLongitude: Double): Double {
        var result = (tropicalLongitude - northNodeLongitude) % 360.0
        if (result < 0) result += 360.0
        return result
    }

    /**
     * Convert a longitude to its zodiac sign name
     *
     * @param longitude Longitude in degrees (0-360)
     * @return Sign name (e.g., "aries", "taurus", etc.)
     */
    private fun longitudeToSign(longitude: Double): String {
        val index = floor(longitude / 30.0).toInt() % 12
        return SIGNS[index]
    }

    /**
     * Get the Draconian longitude for a single planet
     *
     * @param tropicalLongitude Planetary longitude in tropical zodiac
     * @param northNodeLongitude North Node's tropical longitude
     * @return Draconian longitude
     */
    fun getDraconianLongitude(tropicalLongitude: Double, northNodeLongitude: Double): Double {
        return toDraconianLongitude(tropicalLongitude, northNodeLongitude)
    }

    /**
     * Check if a chart is already in Draconian system
     */
    fun isDraconian(data: NatalChartData): Boolean {
        return data.chartSystem == ChartSystemType.DRACONIAN
    }
}
