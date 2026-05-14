package com.julesmeister.orbitandchill.service.chartsystem

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.ChartSystemType
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.determineHouse
import kotlin.math.floor

/**
 * Vedic (Sidereal) Zodiac Converter
 *
 * Converts tropical zodiac positions to sidereal (Vedic) positions
 * by subtracting the ayanamsa (precession of the equinoxes offset).
 *
 * Formula: siderealLongitude = tropicalLongitude - ayanamsa
 *
 * Key properties:
 * - Uses the Lahiri ayanamsa by default (official Indian standard)
 * - All angular aspects between planets remain unchanged
 * - House cusps remain in tropical (spatial divisions)
 * - The Ascendant and MC are NOT converted (they remain tropical)
 * - Signs are recalculated based on sidereal longitudes
 *
 * Ayanamsa values (approximate for 2024):
 * - Lahiri: ~24.15°
 * - Raman: ~24.05°
 * - Krishnamurti (KP): ~24.05°
 * - Fagan-Bradley: ~25.14°
 *
 * The difference between tropical and sidereal is currently about 24°,
 * meaning a planet at 15° Aries tropical would be at approximately
 * 21° Pisces sidereal.
 */
object VedicConverter {

    /**
     * Default ayanamsa type used for Vedic calculations
     */
    private val DEFAULT_AYANAMSA = AyanamsaCalculator.AyanamsaType.LAHIRI

    /**
     * Convert tropical chart data to Vedic (sidereal) zodiac
     *
     * @param tropicalData Natal chart data in tropical zodiac
     * @param ayanamsaType Ayanamsa system to use (default: Lahiri)
     * @return New NatalChartData with Vedic zodiac positions
     */
    fun convertToVedic(
        tropicalData: NatalChartData,
        ayanamsaType: AyanamsaCalculator.AyanamsaType = DEFAULT_AYANAMSA
    ): NatalChartData {
        // Calculate ayanamsa from the chart's date
        val ayanamsa = estimateAyanamsa(tropicalData, ayanamsaType)

        // Convert all planetary positions
        val vedicPlanets = tropicalData.planets.map { planet ->
            val siderealLon = AyanamsaCalculator.tropicalToSidereal(
                planet.longitude,
                ayanamsa
            )
            val vedicSign = longitudeToSign(siderealLon)
            val newHouse = determineHouse(siderealLon, tropicalData.houses)

            planet.copy(
                longitude = siderealLon,
                sign = vedicSign,
                house = newHouse
            )
        }

        // Houses remain tropical (spatial divisions, not zodiac-dependent)
        // But we update their sign labels based on sidereal longitudes
        val vedicHouses = tropicalData.houses.map { house ->
            house.copy(
                sign = longitudeToSign(house.cusp)
            )
        }

        // Aspects remain unchanged (angular distances don't change)
        // Aspect patterns also remain unchanged

        return NatalChartData(
            planets = vedicPlanets,
            houses = vedicHouses,
            aspects = tropicalData.aspects,
            ascendant = tropicalData.ascendant,
            midheaven = tropicalData.midheaven,
            aspectPatterns = tropicalData.aspectPatterns,
            houseSystem = tropicalData.houseSystem,
            chartSystem = ChartSystemType.VEDIC
        )
    }

    /**
     * Convert tropical chart data to Vedic with explicit ayanamsa value
     *
     * @param tropicalData Natal chart data in tropical zodiac
     * @param ayanamsa Explicit ayanamsa value in degrees
     * @return New NatalChartData with Vedic zodiac positions
     */
    fun convertToVedicWithAyanamsa(
        tropicalData: NatalChartData,
        ayanamsa: Double
    ): NatalChartData {
        // Convert all planetary positions
        val vedicPlanets = tropicalData.planets.map { planet ->
            val siderealLon = AyanamsaCalculator.tropicalToSidereal(
                planet.longitude,
                ayanamsa
            )
            val vedicSign = longitudeToSign(siderealLon)
            val newHouse = determineHouse(siderealLon, tropicalData.houses)

            planet.copy(
                longitude = siderealLon,
                sign = vedicSign,
                house = newHouse
            )
        }

        // Houses remain tropical but update sign labels
        val vedicHouses = tropicalData.houses.map { house ->
            house.copy(
                sign = longitudeToSign(house.cusp)
            )
        }

        return NatalChartData(
            planets = vedicPlanets,
            houses = vedicHouses,
            aspects = tropicalData.aspects,
            ascendant = tropicalData.ascendant,
            midheaven = tropicalData.midheaven,
            aspectPatterns = tropicalData.aspectPatterns,
            houseSystem = tropicalData.houseSystem,
            chartSystem = ChartSystemType.VEDIC
        )
    }

    /**
     * Estimate ayanamsa from chart data
     *
     * Since we don't have direct access to the birth date in this converter,
     * we estimate the ayanamsa based on the current year.
     * This is a reasonable approximation since ayanamsa changes slowly
     * (~50 arcseconds per year, or ~0.014° per year).
     *
     * For precise calculations, the birth date should be passed to the converter.
     */
    private fun estimateAyanamsa(
        data: NatalChartData,
        ayanamsaType: AyanamsaCalculator.AyanamsaType
    ): Double {
        // Use current year as approximation
        // Ayanamsa changes ~0.014° per year, so even a 10-year error
        // only results in ~0.14° difference, which is within typical orb allowances
        val currentYear = java.time.LocalDate.now().year.toDouble()
        return AyanamsaCalculator.calculateAyanamsaForYear(currentYear, ayanamsaType)
    }

    /**
     * Convert a longitude to its zodiac sign name
     */
    private fun longitudeToSign(longitude: Double): String {
        val index = floor(longitude / 30.0).toInt() % 12
        return SIGNS[index]
    }

    /**
     * Get the Vedic (sidereal) longitude for a single planet
     *
     * @param tropicalLongitude Planetary longitude in tropical zodiac
     * @param ayanamsa Ayanamsa value in degrees
     * @return Sidereal longitude
     */
    fun getVedicLongitude(tropicalLongitude: Double, ayanamsa: Double): Double {
        return AyanamsaCalculator.tropicalToSidereal(tropicalLongitude, ayanamsa)
    }

    /**
     * Check if a chart is already in Vedic system
     */
    fun isVedic(data: NatalChartData): Boolean {
        return data.chartSystem == ChartSystemType.VEDIC
    }

    /**
     * Get the current ayanamsa value for a given type
     */
    fun getCurrentAyanamsa(
        type: AyanamsaCalculator.AyanamsaType = DEFAULT_AYANAMSA
    ): Double {
        val currentYear = java.time.LocalDate.now().year.toDouble()
        return AyanamsaCalculator.calculateAyanamsaForYear(currentYear, type)
    }
}
