package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.util.DebugLog
import kotlin.math.abs

/**
 * Planet Dominance Service
 *
 * Calculates which planets are most dominant in a natal chart using AstroSeek's ACTUAL method:
 *
 * 1. Sign Strength:
 *    - Ruler/Former ruler: +6 points
 *    - Exaltation: +5 points
 *    - Friendly: +4 points
 *    - Neutral: +3 points
 *    - Hostile: +2 points
 *    - Fall: +1 point
 *    - Detriment: +0 points
 *
 * 2. House Placement:
 *    - House 1 or 10: +1 point
 *    - Planet in house it symbolically rules: +1 point
 *
 * 3. Conjunction with Angles (within 6° orb):
 *    - MC: +5 points
 *    - ASC: +5 points
 *    - IC: +3 points
 *    - DSC: +3 points
 *
 * 4. Rulerships:
 *    - Ruler of ASC: +3 points
 *    - Ruler of Sun sign: +1 point
 *    - Ruler of Moon sign: +1 point
 *    - Ruler of MC sign: +1 point
 *    - Ruler of each other planet's sign: +1 point each
 *
 * 5. Aspects:
 *    - Harmonious (trine 120°, sextile 60°): +3 points
 *    - Conjunction (0°): +2 points
 *    - Tense (square 90°, opposition 180°): +1 point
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
     * Sign rulers map (traditional and modern)
     */
    private val signRulers = mapOf(
        "aries" to listOf("mars"),
        "taurus" to listOf("venus"),
        "gemini" to listOf("mercury"),
        "cancer" to listOf("moon"),
        "leo" to listOf("sun"),
        "virgo" to listOf("mercury"),
        "libra" to listOf("venus"),
        "scorpio" to listOf("mars", "pluto"),
        "sagittarius" to listOf("jupiter"),
        "capricorn" to listOf("saturn"),
        "aquarius" to listOf("saturn", "uranus"),
        "pisces" to listOf("jupiter", "neptune")
    )

    /**
     * Symbolic house rulers (for house placement bonus)
     */
    private val symbolicHouseRulers = mapOf(
        1 to "mars",
        2 to "venus",
        3 to "mercury",
        4 to "moon",
        5 to "sun",
        6 to "mercury",
        7 to "venus",
        8 to "pluto",
        9 to "jupiter",
        10 to "saturn",
        11 to "uranus",
        12 to "neptune"
    )

    /**
     * Calculate sign strength score
     * Ruler: +6, Exaltation: +5, Friendly: +4, Neutral: +3, Hostile: +2, Fall: +1, Detriment: +0
     */
    private fun calculateSignScore(planet: String, sign: String): Int {
        val dignity = DignityInterpretationService.getDignity(planet, sign)

        return when (dignity) {
            DignityType.DOMICILE -> 6  // Ruler
            DignityType.EXALTATION -> 5
            DignityType.FALL -> 1
            DignityType.DETRIMENT -> 0
            null -> 3  // Neutral (no special dignity)
        }
        // Note: Friendly (+4) and Hostile (+2) would require additional relationship data
    }

    /**
     * Calculate house placement score
     * House 1 or 10: +1 point
     * Planet in house it symbolically rules: +1 point
     */
    private fun calculateHouseScore(planetName: String, houseNumber: Int): Int {
        var score = 0

        // +1 for house 1 or 10
        if (houseNumber == 1 || houseNumber == 10) {
            score += 1
        }

        // +1 if planet symbolically rules this house
        if (symbolicHouseRulers[houseNumber] == planetName) {
            score += 1
        }

        return score
    }

    /**
     * Calculate angle proximity score (within 6.5° orb to match AstroSeek)
     * MC: +5, ASC: +5, IC: +3, DSC: +3
     */
    private fun calculateAngleScore(planetLongitude: Double, chartData: NatalChartData): Int {
        val ascendant = chartData.ascendant
        val descendant = (ascendant + 180) % 360
        val midheaven = chartData.midheaven
        val ic = (midheaven + 180) % 360

        // Check each angle with 6.5° orb (AstroSeek appears to use slightly larger orb)
        val angles = listOf(
            Pair(ascendant, 5) to "ASC",
            Pair(midheaven, 5) to "MC",
            Pair(descendant, 3) to "DSC",
            Pair(ic, 3) to "IC"
        )

        for ((angleData, angleName) in angles) {
            val (angle, points) = angleData
            val diff = abs(planetLongitude - angle)
            val distance = minOf(diff, 360 - diff)  // Handle wraparound

            DebugLog.d("PlanetDominance", "  Angle check: planet at $planetLongitude° vs $angleName at $angle° = ${distance}° apart")

            if (distance <= 6.5) {
                DebugLog.d("PlanetDominance", "  -> Within 6.5° of $angleName! +$points points")
                return points  // Return first matching angle
            }
        }

        return 0
    }

    /**
     * Calculate rulership score
     * Ruler of ASC: +3, Ruler of Sun/Moon/MC: +1 each, Ruler of other planets: +1 each
     */
    private fun calculateRulerScore(planetName: String, chartData: NatalChartData): Int {
        var score = 0

        // Ruler of ASC: +3 points
        val ascendantSign = chartData.houses.firstOrNull { it.number == 1 }?.sign?.lowercase()
        if (ascendantSign != null && signRulers[ascendantSign]?.contains(planetName) == true) {
            score += 3
        }

        // Ruler of Sun sign: +1 point
        val sunSign = chartData.planets.find { it.name.lowercase() == "sun" }?.sign?.lowercase()
        if (sunSign != null && signRulers[sunSign]?.contains(planetName) == true) {
            score += 1
        }

        // Ruler of Moon sign: +1 point
        val moonSign = chartData.planets.find { it.name.lowercase() == "moon" }?.sign?.lowercase()
        if (moonSign != null && signRulers[moonSign]?.contains(planetName) == true) {
            score += 1
        }

        // Ruler of MC sign: +1 point
        val mcSign = chartData.houses.firstOrNull { it.number == 10 }?.sign?.lowercase()
        if (mcSign != null && signRulers[mcSign]?.contains(planetName) == true) {
            score += 1
        }

        // Ruler of other planets' signs: +1 point each
        val otherPlanets = chartData.planets.filter {
            it.name.lowercase() != planetName &&
            it.name.lowercase() != "sun" &&
            it.name.lowercase() != "moon"
        }

        for (otherPlanet in otherPlanets) {
            val otherSign = otherPlanet.sign.lowercase()
            if (signRulers[otherSign]?.contains(planetName) == true) {
                score += 1
            }
        }

        return score
    }

    /**
     * Calculate aspect score
     * Harmonious (trine, sextile): +3 points
     * Conjunction: +2 points
     * Tense (square, opposition): +1 point
     * ONLY counts aspects between major planets (not angles, nodes, etc.)
     * ONLY counts aspects within standard orbs (max 8°)
     * NOTE: May only count aspects to traditional planets (Sun-Saturn) for accuracy
     */
    private fun calculateAspectScore(planetName: String, chartData: NatalChartData): Int {
        val normalizedName = planetName.lowercase()
        var totalScore = 0

        // List of major planets only (all 10)
        val majorPlanetNames = planetDisplayNames.keys

        // Traditional planets + luminaries (for stricter aspect counting)
        val traditionalPlanets = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn")

        // Debug: Log ALL aspects for this planet first
        val allAspects = chartData.aspects.filter { aspect ->
            aspect.planet1.lowercase() == normalizedName || aspect.planet2.lowercase() == normalizedName
        }
        if (allAspects.isNotEmpty()) {
            DebugLog.d("PlanetDominance", "  All aspects for $normalizedName:")
            allAspects.forEach { aspect ->
                val other = if (aspect.planet1.lowercase() == normalizedName) aspect.planet2 else aspect.planet1
                DebugLog.d("PlanetDominance", "    ${aspect.aspect} to $other (orb: ${aspect.orb}°)")
            }
        }

        // Standard orbs for aspects (in degrees)
        // AstroSeek appears to use tighter orbs than standard
        val maxOrbs = mapOf(
            "conjunction" to 8.0,
            "opposition" to 8.0,
            "trine" to 8.0,
            "square" to 7.0,
            "sextile" to 5.0  // Tighter orb for sextiles (Pluto-Mars at 5.19° not counted)
        )

        // Find all aspects involving this planet with other planets
        // AstroSeek counts:
        // 1. Aspects to traditional planets
        // 2. Conjunctions between outer planets (but not other aspects between them)
        val planetAspects = chartData.aspects.filter { aspect ->
            val planet1 = aspect.planet1.lowercase()
            val planet2 = aspect.planet2.lowercase()
            val aspectType = aspect.aspect.lowercase()

            // Must involve this planet
            if (planet1 != normalizedName && planet2 != normalizedName) return@filter false

            // Both planets must be in major planets list
            if (planet1 !in majorPlanetNames || planet2 !in majorPlanetNames) return@filter false

            // Get the OTHER planet (not the current one)
            val otherPlanet = if (planet1 == normalizedName) planet2 else planet1

            // Check if other planet is traditional
            val otherIsTraditional = otherPlanet in traditionalPlanets

            // Allow if:
            // 1. Other planet is traditional (any aspect type)
            // 2. OR it's a conjunction between outer planets
            otherIsTraditional || (aspectType == "conjunction" && !otherIsTraditional)
        }

        // Score each aspect (only if within orb)
        for (aspect in planetAspects) {
            val aspectType = aspect.aspect.lowercase()
            val orbWidth = abs(aspect.orb)
            val maxOrb = maxOrbs[aspectType] ?: 6.0

            // Log which planets are involved
            val otherPlanet = if (aspect.planet1.lowercase() == normalizedName) aspect.planet2 else aspect.planet1

            // Only count if within standard orb
            if (orbWidth <= maxOrb) {
                val points = when (aspectType) {
                    "trine", "sextile" -> 3         // Harmonious
                    "conjunction" -> 2               // Conjunction
                    "square", "opposition" -> 1      // Tense
                    else -> 0                        // Other aspects
                }
                DebugLog.d("PlanetDominance", "  -> Aspect: $aspectType to $otherPlanet with orb $orbWidth° (+$points points)")
                totalScore += points
            } else {
                DebugLog.d("PlanetDominance", "  -> Skipping $aspectType to $otherPlanet: orb $orbWidth° exceeds max $maxOrb°")
            }
        }

        return totalScore
    }

    /**
     * Get the house number a planet is in based on its longitude
     */
    private fun getPlanetHouseNumber(planetLongitude: Double, chartData: NatalChartData): Int {
        val sortedHouses = chartData.houses.sortedBy { house ->
            val cuspLong = house.cusp % 360
            if (cuspLong < 0) cuspLong + 360 else cuspLong
        }

        val normalizedPlanetLong = planetLongitude % 360

        for (i in sortedHouses.indices) {
            val currentHouse = sortedHouses[i]
            val nextHouse = sortedHouses[(i + 1) % 12]

            val currentCusp = currentHouse.cusp % 360
            val nextCusp = nextHouse.cusp % 360

            val isInHouse = if (nextCusp > currentCusp) {
                normalizedPlanetLong >= currentCusp && normalizedPlanetLong < nextCusp
            } else {
                normalizedPlanetLong >= currentCusp || normalizedPlanetLong < nextCusp
            }

            if (isInHouse) {
                return currentHouse.number
            }
        }

        return 1
    }

    /**
     * Calculate dominance for all major planets in a chart
     * Returns list sorted by dominance score (highest first)
     */
    fun calculatePlanetDominance(chartData: NatalChartData): List<DominantPlanet> {
        val dominantPlanets = mutableListOf<DominantPlanet>()

        // Only consider major planets
        val majorPlanets = chartData.planets.filter { planet ->
            planet.name.lowercase() in planetDisplayNames.keys
        }

        majorPlanets.forEach { planet ->
            val planetName = planet.name.lowercase()
            val houseNumber = getPlanetHouseNumber(planet.longitude, chartData)

            // Calculate all five component scores (AstroSeek method)
            val signScore = calculateSignScore(planetName, planet.sign.lowercase())
            val houseScore = calculateHouseScore(planetName, houseNumber)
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