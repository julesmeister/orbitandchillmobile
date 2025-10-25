package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Planet Dominance Service
 *
 * Calculates which planets are most dominant in a natal chart based on:
 * 1. Essential dignities (domicile, exaltation, detriment, fall)
 * 2. Planet weights (luminaries, personal planets, social planets)
 * 3. Aspect strength (number and importance of aspects)
 * 4. Angular positions (planets on angles: ASC, MC, DSC, IC)
 *
 * Dominant planets have the strongest influence on the personality and life path.
 */
object PlanetDominanceService {

    /**
     * Scored planet with dominance value
     */
    data class DominantPlanet(
        val planetName: String,
        val displayName: String,
        val score: Int,
        val dignityScore: Int,
        val aspectScore: Int,
        val angularScore: Int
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
     * Calculate dignity score for a planet
     * Domicile: +150, Exaltation: +100, Detriment: -50, Fall: -75
     */
    private fun calculateDignityScore(planet: String, sign: String): Int {
        val dignity = DignityInterpretationService.getDignity(planet, sign)
        return when (dignity) {
            DignityType.DOMICILE -> 150
            DignityType.EXALTATION -> 100
            DignityType.DETRIMENT -> -50
            DignityType.FALL -> -75
            null -> 0
        }
    }

    /**
     * Calculate aspect score for a planet
     * Based on number of aspects and their strength
     */
    private fun calculateAspectScore(planetName: String, chartData: NatalChartData): Int {
        val normalizedName = planetName.lowercase()

        // Find all aspects involving this planet
        val planetAspects = chartData.aspects.filter { aspect ->
            aspect.planet1.lowercase() == normalizedName ||
            aspect.planet2.lowercase() == normalizedName
        }

        // Score each aspect and sum
        var totalScore = 0
        planetAspects.forEach { aspect ->
            val scoredAspect = ChartScoringService.calculateAspectScore(aspect)
            // Use absolute value - we care about strength, not harmony/challenge
            totalScore += abs(scoredAspect.score) / 10 // Divide to scale down
        }

        return totalScore
    }

    /**
     * Calculate angular score for a planet
     * Planets within 10° of ASC, MC, DSC, or IC get bonus points
     */
    private fun calculateAngularScore(planetLongitude: Double, chartData: NatalChartData): Int {
        val ascendant = chartData.ascendant
        val descendant = (ascendant + 180) % 360
        val midheaven = chartData.midheaven
        val ic = (midheaven + 180) % 360

        val angles = listOf(ascendant, midheaven, descendant, ic)

        // Find closest angle
        val closestAngleDistance = angles.minOfOrNull { angle ->
            val diff = abs(planetLongitude - angle)
            // Handle wraparound at 0°/360°
            minOf(diff, 360 - diff)
        } ?: 360.0

        // Score based on proximity to angle
        return when {
            closestAngleDistance <= 3.0 -> 100  // Very angular (conjunct)
            closestAngleDistance <= 5.0 -> 70   // Angular
            closestAngleDistance <= 8.0 -> 40   // Near angular
            closestAngleDistance <= 10.0 -> 20  // Slightly angular
            else -> 0
        }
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
            val baseWeight = basePlanetWeights[planetName] ?: 0

            // Calculate component scores
            val dignityScore = calculateDignityScore(planetName, planet.sign.lowercase())
            val aspectScore = calculateAspectScore(planetName, chartData)
            val angularScore = calculateAngularScore(planet.longitude, chartData)

            // Total score = base weight * 10 + dignity + aspects + angular position
            val totalScore = (baseWeight * 10) + dignityScore + aspectScore + angularScore

            dominantPlanets.add(
                DominantPlanet(
                    planetName = planetName,
                    displayName = planetDisplayNames[planetName] ?: planetName.capitalize(),
                    score = totalScore,
                    dignityScore = dignityScore,
                    aspectScore = aspectScore,
                    angularScore = angularScore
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