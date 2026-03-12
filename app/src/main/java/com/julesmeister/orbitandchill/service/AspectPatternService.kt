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
        val foundPatternKeys = mutableSetOf<List<String>>() // sorted planet lists for dedup
        val trines = aspects.filter { it.aspect.lowercase() == "trine" }

        // Pre-index: build a set of trine pairs for O(1) closing-trine lookup
        val trinePairSet = mutableSetOf<Pair<String, String>>()
        val trinePairMap = mutableMapOf<Pair<String, String>, ChartAspect>()
        for (trine in trines) {
            val key = if (trine.planet1 < trine.planet2) Pair(trine.planet1, trine.planet2)
                      else Pair(trine.planet2, trine.planet1)
            trinePairSet.add(key)
            trinePairMap[key] = trine
        }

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
                } ?: continue

                val planet2 = if (trine1.planet1 == commonPlanet) trine1.planet2 else trine1.planet1
                val planet3 = if (trine2.planet1 == commonPlanet) trine2.planet2 else trine2.planet1

                // O(1) lookup for closing trine
                val closingKey = if (planet2 < planet3) Pair(planet2, planet3) else Pair(planet3, planet2)
                val closingTrine = trinePairMap[closingKey] ?: continue

                // Dedup using sorted planet list
                val sortedPlanets = listOf(commonPlanet, planet2, planet3).sorted()
                if (!foundPatternKeys.add(sortedPlanets)) continue

                // Determine element
                val planetPositions = planets.filter { it.name in sortedPlanets }
                val elements = planetPositions.mapNotNull { ELEMENT_BY_SIGN[it.sign] }
                val element = elements.groupingBy { it }.eachCount().maxByOrNull { it.value }?.key

                val involvedAspects = listOf(trine1, trine2, closingTrine)
                val avgOrb = involvedAspects.map { kotlin.math.abs(it.orb) }.average()
                val strength = 1.0 - (avgOrb / 8.0)

                patterns.add(
                    AspectPattern(
                        name = "Grand Trine",
                        patternType = "grand_trine",
                        element = element,
                        planets = sortedPlanets,
                        strength = strength.coerceIn(0.0, 1.0),
                        aspects = involvedAspects
                    )
                )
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
        val foundPatternKeys = mutableSetOf<List<String>>()
        val oppositions = aspects.filter { it.aspect.lowercase() == "opposition" }
        val squares = aspects.filter { it.aspect.lowercase() == "square" }

        // Pre-index squares by planet for O(1) lookup
        val squaresByPlanet = mutableMapOf<String, MutableList<ChartAspect>>()
        for (sq in squares) {
            squaresByPlanet.getOrPut(sq.planet1) { mutableListOf() }.add(sq)
            squaresByPlanet.getOrPut(sq.planet2) { mutableListOf() }.add(sq)
        }

        // Pre-index square pairs for O(1) existence check
        val squarePairMap = mutableMapOf<Pair<String, String>, ChartAspect>()
        for (sq in squares) {
            val key = if (sq.planet1 < sq.planet2) Pair(sq.planet1, sq.planet2)
                      else Pair(sq.planet2, sq.planet1)
            squarePairMap[key] = sq
        }

        for (opposition in oppositions) {
            val planet1 = opposition.planet1
            val planet2 = opposition.planet2

            // Find apex candidates: planets that square planet1
            val planet1Squares = squaresByPlanet[planet1] ?: continue

            for (sq1 in planet1Squares) {
                val apexCandidate = if (sq1.planet1 == planet1) sq1.planet2 else sq1.planet1

                // O(1) check if apex also squares planet2
                val pairKey = if (apexCandidate < planet2) Pair(apexCandidate, planet2)
                              else Pair(planet2, apexCandidate)
                val sq2 = squarePairMap[pairKey] ?: continue

                // Dedup using sorted planet list
                val sortedPlanets = listOf(planet1, planet2, apexCandidate).sorted()
                if (!foundPatternKeys.add(sortedPlanets)) continue

                // Determine quality (cardinal, fixed, mutable)
                val planetPositions = planets.filter { it.name in sortedPlanets }
                val qualities = planetPositions.mapNotNull { QUALITY_BY_SIGN[it.sign] }
                val quality = qualities.groupingBy { it }.eachCount().maxByOrNull { it.value }?.key

                val involvedAspects = listOf(opposition, sq1, sq2)
                val avgOrb = involvedAspects.map { kotlin.math.abs(it.orb) }.average()
                val strength = 1.0 - (avgOrb / 8.0)

                patterns.add(
                    AspectPattern(
                        name = "T-Square",
                        patternType = "t_square",
                        quality = quality,
                        planets = sortedPlanets,
                        apexPlanet = apexCandidate,
                        strength = strength.coerceIn(0.0, 1.0),
                        aspects = involvedAspects
                    )
                )
            }
        }

        return patterns
    }
}
