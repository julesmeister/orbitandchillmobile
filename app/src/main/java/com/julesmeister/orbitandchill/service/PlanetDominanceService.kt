package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.util.DebugLog
import kotlin.math.abs

/**
 * Planet Dominance Service
 *
 * Calculates which planets are most dominant in a natal chart using AstroSeek's method:
 * 1. Sign strength - Planet in domicile (+6 points) or exaltation (+4 points)
 * 2. House strength - Angular houses 1,4,7,10 (+1 point)
 * 3. Angle proximity - Conjunct ASC/MC/DSC/IC (+3 points if <5°)
 * 4. Rulership - Planet rules ASC (+4 points) or other houses (+1 point each)
 * 5. Aspects - Quality and number of aspects (+0-6 points)
 *
 * Based on: https://horoscopes.astro-seek.com/calculate-planet-dominants-astrology
 */
object PlanetDominanceService {

    /**
     * Scored planet with dominance value
     */
    data class DominantPlanet(
        val planetName: String,
        val displayName: String,
        val score: Int,
        val signScore: Int,
        val houseScore: Int,
        val angleScore: Int,
        val rulerScore: Int,
        val aspectScore: Int
    )

    /**
     * Base planet importance weights
     * These reflect the planet's intrinsic significance
     */
    private val basePlanetWeights = mapOf(
        "sun" to 10,
        "moon" to 10,
        "mercury" to 8,
        "venus" to 8,
        "mars" to 7,
        "jupiter" to 6,
        "saturn" to 6,
        "uranus" to 4,
        "neptune" to 4,
        "pluto" to 4
    )

    /**
     * Display names for planets (capitalized)
     */
    private val planetDisplayNames = mapOf(
        "sun" to "Sun",
        "moon" to "Moon",
        "mercury" to "Mercury",
        "venus" to "Venus",
        "mars" to "Mars",
        "jupiter" to "Jupiter",
        "saturn" to "Saturn",
        "uranus" to "Uranus",
        "neptune" to "Neptune",
        "pluto" to "Pluto"
    )

    /**
     * Calculate sign strength score (AstroSeek method)
     * Domicile: +6 points, Exaltation: +4 points
     */
    private fun calculateSignScore(planet: String, sign: String): Int {
        val dignity = DignityInterpretationService.getDignity(planet, sign)
        return when (dignity) {
            DignityType.DOMICILE -> 6
            DignityType.EXALTATION -> 4
            else -> 0
        }
    }

    /**
     * Calculate house strength score (AstroSeek method)
     * Angular houses (1, 4, 7, 10): +1 point
     */
    private fun calculateHouseScore(houseNumber: Int): Int {
        return if (houseNumber in listOf(1, 4, 7, 10)) 1 else 0
    }

    /**
     * Calculate angle proximity score (AstroSeek method)
     * Conjunct ASC/MC/DSC/IC within 5°: +3 points
     */
    private fun calculateAngleScore(planetLongitude: Double, chartData: NatalChartData): Int {
        val ascendant = chartData.ascendant
        val descendant = (ascendant + 180) % 360
        val midheaven = chartData.midheaven
        val ic = (midheaven + 180) % 360

        val angles = listOf(ascendant, midheaven, descendant, ic)

        // Find closest angle distance
        val closestAngleDistance = angles.minOfOrNull { angle ->
            val diff = abs(planetLongitude - angle)
            // Handle wraparound at 0°/360°
            minOf(diff, 360 - diff)
        } ?: 360.0

        // AstroSeek: +3 points if within 5° of any angle
        return if (closestAngleDistance <= 5.0) 3 else 0
    }

    /**
     * Sign rulers map for rulership calculation
     */
    private val signRulers = mapOf(
        "aries" to listOf("mars"),
        "taurus" to listOf("venus"),
        "gemini" to listOf("mercury"),
        "cancer" to listOf("moon"),
        "leo" to listOf("sun"),
        "virgo" to listOf("mercury"),
        "libra" to listOf("venus"),
        "scorpio" to listOf("mars", "pluto"),  // Traditional & modern
        "sagittarius" to listOf("jupiter"),
        "capricorn" to listOf("saturn"),
        "aquarius" to listOf("saturn", "uranus"),  // Traditional & modern
        "pisces" to listOf("jupiter", "neptune")  // Traditional & modern
    )

    /**
     * Calculate rulership score (AstroSeek method)
     * Planet rules ASC: +4 points
     * Planet rules other house cusps: +1 point each (max +4 total)
     */
    private fun calculateRulerScore(planetName: String, chartData: NatalChartData): Int {
        var score = 0

        // Get ascendant sign (1st house cusp)
        val ascendantSign = chartData.houses.firstOrNull { it.number == 1 }?.sign?.lowercase()

        // Check if planet rules the ascendant
        if (ascendantSign != null && signRulers[ascendantSign]?.contains(planetName) == true) {
            score += 4
        } else {
            // Check other house cusps (up to +4 total from other houses)
            val housesRuled = chartData.houses.count { house ->
                house.number != 1 && signRulers[house.sign.lowercase()]?.contains(planetName) == true
            }
            score += minOf(housesRuled, 4)  // Cap at +4
        }

        return score
    }

    /**
     * Calculate aspect score (AstroSeek method)
     * Based on quality and number of aspects: 0-6 points
     * More aspects with major planets = higher score
     */
    private fun calculateAspectScore(planetName: String, chartData: NatalChartData): Int {
        val normalizedName = planetName.lowercase()

        // Find all major aspects (conjunction, opposition, trine, square, sextile)
        val majorAspectTypes = listOf("conjunction", "opposition", "trine", "square", "sextile")
        val majorAspects = chartData.aspects.filter { aspect ->
            (aspect.planet1.lowercase() == normalizedName || aspect.planet2.lowercase() == normalizedName) &&
            aspect.aspect.lowercase() in majorAspectTypes
        }

        // Count aspects by type and quality
        val aspectCount = majorAspects.size

        // AstroSeek scoring: 0-6 points based on number of major aspects
        return when {
            aspectCount >= 8 -> 6   // Many aspects
            aspectCount >= 6 -> 5   // Several aspects
            aspectCount >= 4 -> 4   // Moderate aspects
            aspectCount >= 3 -> 3   // Few aspects
            aspectCount >= 2 -> 2   // Couple aspects
            aspectCount == 1 -> 1   // One aspect
            else -> 0               // No major aspects
        }
    }

    /**
     * Get the house number a planet is in based on its longitude
     */
    private fun getPlanetHouseNumber(planetLongitude: Double, chartData: NatalChartData): Int {
        // Houses are ordered by cusp longitude
        // Planet is in the house whose cusp it has just passed
        val sortedHouses = chartData.houses.sortedBy { house ->
            // Normalize house cusp longitude to 0-360
            val cuspLong = house.cuspLongitude % 360
            if (cuspLong < 0) cuspLong + 360 else cuspLong
        }

        val normalizedPlanetLong = planetLongitude % 360

        // Find which house the planet is in
        for (i in sortedHouses.indices) {
            val currentHouse = sortedHouses[i]
            val nextHouse = sortedHouses[(i + 1) % 12]

            val currentCusp = currentHouse.cuspLongitude % 360
            val nextCusp = nextHouse.cuspLongitude % 360

            // Handle wraparound at 0°
            val isInHouse = if (nextCusp > currentCusp) {
                normalizedPlanetLong >= currentCusp && normalizedPlanetLong < nextCusp
            } else {
                normalizedPlanetLong >= currentCusp || normalizedPlanetLong < nextCusp
            }

            if (isInHouse) {
                return currentHouse.number
            }
        }

        // Fallback to house 1 if calculation fails
        return 1
    }

    /**
     * Calculate dominance for all major planets in a chart
     * Returns list sorted by dominance score (highest first)
     */
    fun calculatePlanetDominance(chartData: NatalChartData): List<DominantPlanet> {
        val dominantPlanets = mutableListOf<DominantPlanet>()

        // Only consider major planets (not angles, nodes, or special points)
        val majorPlanets = chartData.planets.filter { planet ->
            planet.name.lowercase() in basePlanetWeights.keys
        }

        majorPlanets.forEach { planet ->
            val planetName = planet.name.lowercase()

            // Get house number for this planet
            val houseNumber = getPlanetHouseNumber(planet.longitude, chartData)

            // Calculate all five component scores (AstroSeek method)
            val signScore = calculateSignScore(planetName, planet.sign.lowercase())
            val houseScore = calculateHouseScore(houseNumber)
            val angleScore = calculateAngleScore(planet.longitude, chartData)
            val rulerScore = calculateRulerScore(planetName, chartData)
            val aspectScore = calculateAspectScore(planetName, chartData)

            // Total score = sum of all components
            val totalScore = signScore + houseScore + angleScore + rulerScore + aspectScore

            DebugLog.d("PlanetDominance", "$planetName: sign=$signScore house=$houseScore angle=$angleScore ruler=$rulerScore aspect=$aspectScore TOTAL=$totalScore (in ${planet.sign}, house $houseNumber)")

            dominantPlanets.add(
                DominantPlanet(
                    planetName = planetName,
                    displayName = planetDisplayNames[planetName] ?: planetName.replaceFirstChar { it.uppercase() },
                    score = totalScore,
                    signScore = signScore,
                    houseScore = houseScore,
                    angleScore = angleScore,
                    rulerScore = rulerScore,
                    aspectScore = aspectScore
                )
            )
        }

        // Sort by total score (descending)
        return dominantPlanets.sortedByDescending { it.score }
    }

    /**
     * Get top N dominant planets
     */
    fun getTopDominantPlanets(chartData: NatalChartData, count: Int = 3): List<DominantPlanet> {
        return calculatePlanetDominance(chartData).take(count)
    }

    /**
     * Get interpretation of dominant planets
     */
    fun getDominanceInterpretation(dominantPlanets: List<DominantPlanet>): String {
        if (dominantPlanets.isEmpty()) return "No dominant planets calculated."

        val top = dominantPlanets.first()
        val second = dominantPlanets.getOrNull(1)
        val third = dominantPlanets.getOrNull(2)

        val interpretation = buildString {
            append("Your ${top.displayName} is your most dominant planet, ")
            append("shaping your core personality and life expression. ")

            if (second != null) {
                append("${second.displayName} and ")
                if (third != null) {
                    append("${third.displayName} also play ")
                } else {
                    append("others also play ")
                }
                append("significant roles in your chart's energy.")
            }
        }

        return interpretation
    }
}