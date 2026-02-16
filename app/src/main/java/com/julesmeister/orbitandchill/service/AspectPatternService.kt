package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Service for detecting major aspect patterns in natal charts
 * Detects: Grand Trines and T-Squares
 */
object AspectPatternService {

    // Only major planets should form aspect patterns (not celestial points)
    private val MAJOR_PLANETS = setOf(
        "Sun", "Moon", "Mercury", "Venus", "Mars",
        "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto"
    )

    private val ELEMENT_BY_SIGN = mapOf(
        "Aries" to "Fire", "Leo" to "Fire", "Sagittarius" to "Fire",
        "Taurus" to "Earth", "Virgo" to "Earth", "Capricorn" to "Earth",
        "Gemini" to "Air", "Libra" to "Air", "Aquarius" to "Air",
        "Cancer" to "Water", "Scorpio" to "Water", "Pisces" to "Water"
    )

    private val QUALITY_BY_SIGN = mapOf(
        "Aries" to "Cardinal", "Cancer" to "Cardinal", "Libra" to "Cardinal", "Capricorn" to "Cardinal",
        "Taurus" to "Fixed", "Leo" to "Fixed", "Scorpio" to "Fixed", "Aquarius" to "Fixed",
        "Gemini" to "Mutable", "Virgo" to "Mutable", "Sagittarius" to "Mutable", "Pisces" to "Mutable"
    )

    /**
     * Detect all aspect patterns in a chart
     */
    fun detectPatterns(
        planets: List<PlanetPosition>,
        aspects: List<ChartAspect>
    ): List<AspectPattern> {
        val patterns = mutableListOf<AspectPattern>()

        // Filter to only major planets (not celestial points)
        val majorPlanetAspects = aspects.filter { aspect ->
            aspect.planet1 in MAJOR_PLANETS && aspect.planet2 in MAJOR_PLANETS
        }

        // Detect Grand Trines
        patterns.addAll(detectGrandTrines(planets, majorPlanetAspects))

        // Detect T-Squares
        patterns.addAll(detectTSquares(planets, majorPlanetAspects))

        return patterns.sortedByDescending { it.strength }
    }

    /**
     * Detect Grand Trines (3 planets in same element, each 120° apart)
     */
    private fun detectGrandTrines(
        planets: List<PlanetPosition>,
        aspects: List<ChartAspect>
    ): List<AspectPattern> {
        val patterns = mutableListOf<AspectPattern>()
        val trines = aspects.filter { it.aspect.lowercase() == "trine" }

        // For each pair of trines, check if they form a grand trine
        for (i in trines.indices) {
            for (j in i + 1 until trines.size) {
                val trine1 = trines[i]
                val trine2 = trines[j]

                // Find common planet
                val commonPlanet = when {
                    trine1.planet1 == trine2.planet1 -> trine1.planet1
                    trine1.planet1 == trine2.planet2 -> trine1.planet1
                    trine1.planet2 == trine2.planet1 -> trine1.planet2
                    trine1.planet2 == trine2.planet2 -> trine1.planet2
                    else -> null
                }

                if (commonPlanet != null) {
                    // Get the other two planets
                    val planet2 = if (trine1.planet1 == commonPlanet) trine1.planet2 else trine1.planet1
                    val planet3 = if (trine2.planet1 == commonPlanet) trine2.planet2 else trine2.planet1

                    // Check if planet2 and planet3 are also trine to each other
                    val closingTrine = aspects.find { aspect ->
                        aspect.aspect.lowercase() == "trine" &&
                        ((aspect.planet1 == planet2 && aspect.planet2 == planet3) ||
                         (aspect.planet1 == planet3 && aspect.planet2 == planet2))
                    }

                    if (closingTrine != null) {
                        // We have a Grand Trine!
                        val involvedPlanets = listOf(commonPlanet, planet2, planet3)
                        val involvedAspects = listOf(trine1, trine2, closingTrine)

                        // Determine element (all should be same element for a true grand trine)
                        val planetPositions = planets.filter { it.name in involvedPlanets }
                        val elements = planetPositions.mapNotNull { ELEMENT_BY_SIGN[it.sign] }
                        val element = elements.groupingBy { it }.eachCount().maxByOrNull { it.value }?.key

                        // Calculate strength (based on average orb tightness)
                        val avgOrb = involvedAspects.map { kotlin.math.abs(it.orb) }.average()
                        val strength = 1.0 - (avgOrb / 8.0) // Assuming max orb for trine is 8°

                        // Only add if not already detected (check for duplicate planets)
                        val isDuplicate = patterns.any { existing ->
                            existing.patternType == "grand_trine" &&
                            existing.planets.toSet() == involvedPlanets.toSet()
                        }

                        if (!isDuplicate) {
                            patterns.add(
                                AspectPattern(
                                    name = "Grand Trine",
                                    patternType = "grand_trine",
                                    element = element,
                                    planets = involvedPlanets.sorted(),
                                    strength = strength.coerceIn(0.0, 1.0),
                                    aspects = involvedAspects
                                )
                            )
                        }
                    }
                }
            }
        }

        return patterns
    }

    /**
     * Detect T-Squares (2 planets in opposition, both square a 3rd planet at apex)
     */
    private fun detectTSquares(
        planets: List<PlanetPosition>,
        aspects: List<ChartAspect>
    ): List<AspectPattern> {
        val patterns = mutableListOf<AspectPattern>()
        val oppositions = aspects.filter { it.aspect.lowercase() == "opposition" }
        val squares = aspects.filter { it.aspect.lowercase() == "square" }

        // For each opposition, find if both planets square a third planet
        for (opposition in oppositions) {
            val planet1 = opposition.planet1
            val planet2 = opposition.planet2

            // Find planets that are square to planet1
            val planet1Squares = squares.filter {
                it.planet1 == planet1 || it.planet2 == planet1
            }

            // Find planets that are square to planet2
            val planet2Squares = squares.filter {
                it.planet1 == planet2 || it.planet2 == planet2
            }

            // Find common apex planet (squared by both opposition planets)
            for (sq1 in planet1Squares) {
                val apexCandidate = if (sq1.planet1 == planet1) sq1.planet2 else sq1.planet1

                // Check if this planet also squares planet2
                val sq2 = planet2Squares.find { square ->
                    (square.planet1 == apexCandidate && square.planet2 == planet2) ||
                    (square.planet2 == apexCandidate && square.planet1 == planet2)
                }

                if (sq2 != null) {
                    // We have a T-Square!
                    val involvedPlanets = listOf(planet1, planet2, apexCandidate)
                    val involvedAspects = listOf(opposition, sq1, sq2)

                    // Determine quality (cardinal, fixed, mutable)
                    val planetPositions = planets.filter { it.name in involvedPlanets }
                    val qualities = planetPositions.mapNotNull { QUALITY_BY_SIGN[it.sign] }
                    val quality = qualities.groupingBy { it }.eachCount().maxByOrNull { it.value }?.key

                    // Calculate strength (based on average orb tightness)
                    val avgOrb = involvedAspects.map { kotlin.math.abs(it.orb) }.average()
                    val strength = 1.0 - (avgOrb / 8.0) // Assuming max orb is 8°

                    // Only add if not already detected
                    val isDuplicate = patterns.any { existing ->
                        existing.patternType == "t_square" &&
                        existing.planets.toSet() == involvedPlanets.toSet()
                    }

                    if (!isDuplicate) {
                        patterns.add(
                            AspectPattern(
                                name = "T-Square",
                                patternType = "t_square",
                                quality = quality,
                                planets = involvedPlanets.sorted(),
                                apexPlanet = apexCandidate,
                                strength = strength.coerceIn(0.0, 1.0),
                                aspects = involvedAspects
                            )
                        )
                    }
                }
            }
        }

        return patterns
    }
}
