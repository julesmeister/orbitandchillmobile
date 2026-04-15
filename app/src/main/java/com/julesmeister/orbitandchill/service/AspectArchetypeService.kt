package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Combined list of all archetypes from category-specific files
 */
val allArchetypes: List<ArchetypeDefinition> = challengingArchetypes + socialArchetypes + creativeArchetypes

/**
 * Aspect Archetype Service
 *
 * Groups individual aspects into meaningful archetypes/qualities like "Painter", "Scammer", "Healer"
 * This makes aspect analysis more digestible by identifying dominant patterns instead of listing every aspect.
 */
object AspectArchetypeService {

    /**
     * Detect archetypes present in the given aspects
     * Returns detected archetypes sorted by score with improved ranking
     * @param aspects List of aspects in the chart
     * @param planetPositions Optional map of planet names to their positions (house, sign) for enhanced scoring
     */
    fun detectArchetypes(
        aspects: List<ChartAspect>,
        planetPositions: Map<String, PlanetPosition>? = null
    ): List<DetectedArchetype> {
        val detected = mutableListOf<DetectedArchetype>()

        // DEBUG: Log incoming data
        android.util.Log.d("ArchetypeDebug", "=== detectArchetypes called ===")
        android.util.Log.d("ArchetypeDebug", "Aspects count: ${aspects.size}")
        android.util.Log.d("ArchetypeDebug", "PlanetPositions: ${planetPositions?.keys}")
        planetPositions?.forEach { (name, pos) ->
            android.util.Log.d("ArchetypeDebug", "  $name: sign='${pos.sign}', house=${pos.house}")
        }

        // Get all signs present in the chart
        val presentSigns = if (planetPositions != null) {
            planetPositions.values.map { 
                it.sign.trim().lowercase() 
            }.toSet()
        } else {
            emptySet()
        }
        android.util.Log.d("ArchetypeDebug", "Extracted present signs: $presentSigns")

        allArchetypes.forEach { archetype ->
            var totalScore = 0.0
            val matchingAspects = mutableListOf<ChartAspect>()
            val contributingPatterns = mutableListOf<String>()

            archetype.patterns.forEach { pattern ->
                aspects.forEach { aspect ->
                    if (matchesPattern(aspect, pattern)) {
                        // Calculate score based on weight, orb, applying/separating, and aspect type
                        val orbMultiplier = calculateOrbMultiplier(aspect.orb)
                        val applyingBonus = if (aspect.applying) 1.2 else 1.0
                        val aspectTypeMultiplier = calculateAspectTypeMultiplier(aspect.aspect)

                        // Calculate house/sign multipliers if planet positions are available
                        val houseSignMultiplier = if (planetPositions != null) {
                            calculateHouseSignMultiplier(aspect, pattern, planetPositions)
                        } else {
                            1.0
                        }

                        val score = pattern.weight * orbMultiplier * applyingBonus * aspectTypeMultiplier * houseSignMultiplier
                        totalScore += score
                        matchingAspects.add(aspect)
                        contributingPatterns.add("${aspect.planet1}-${aspect.planet2} ${aspect.aspect}")
                    }
                }
            }

            if (totalScore > 0) {
                // Build dynamic description with sign-specific parts
                // Pass matching aspects to check planets involved in the pattern, not all planets
                val dynamicDescription = buildDynamicDescription(
                    archetype.description,
                    archetype.signSpecificDescriptions,
                    presentSigns,
                    matchingAspects,
                    planetPositions
                )

                detected.add(
                    DetectedArchetype(
                        name = archetype.name,
                        category = archetype.category,
                        description = dynamicDescription,
                        score = totalScore.toInt(),
                        contributingPatterns = contributingPatterns,
                        matchingAspects = matchingAspects
                    )
                )
            }
        }

        // Sort by score (highest first) and return top results
        return detected.sortedByDescending { it.score }
    }

    /**
     * Build dynamic description by appending sign-specific parts if those signs are present
     * Only checks signs of planets INVOLVED IN THE MATCHING ASPECTS, not all chart placements
     */
    private fun buildDynamicDescription(
        baseDescription: String,
        signSpecificDescriptions: Map<String, String>,
        presentSigns: Set<String>,
        matchingAspects: List<ChartAspect>,
        planetPositions: Map<String, PlanetPosition>?
    ): String {
        val signSpecificParts = mutableListOf<String>()

        // Get signs of ONLY the planets involved in matching aspects
        val relevantPlanetSigns = if (planetPositions != null && matchingAspects.isNotEmpty()) {
            matchingAspects.flatMap { listOf(it.planet1, it.planet2) }
                .distinct()
                .mapNotNull { planetName ->
                    planetPositions[planetName.lowercase()]?.sign?.trim()?.lowercase()
                }
                .toSet()
        } else {
            emptySet()
        }

        // DEBUG: Log what we're checking
        android.util.Log.d("ArchetypeDebug", "All chart signs: $presentSigns")
        android.util.Log.d("ArchetypeDebug", "Relevant planet signs (from matching aspects): $relevantPlanetSigns")
        android.util.Log.d("ArchetypeDebug", "Matching aspects planets: ${matchingAspects.flatMap { listOf(it.planet1, it.planet2) }.distinct()}")
        android.util.Log.d("ArchetypeDebug", "Sign-specific keys: ${signSpecificDescriptions.keys}")

        signSpecificDescriptions.forEach { (sign, description) ->
            val signLower = sign.lowercase()
            // Only show conditional if sign is in the RELEVANT planets (from matching aspects)
            val isRelevant = relevantPlanetSigns.contains(signLower)
            android.util.Log.d("ArchetypeDebug", "  Checking sign '$sign': relevant=$isRelevant (in $relevantPlanetSigns)")
            if (isRelevant) {
                signSpecificParts.add(description)
            }
        }

        val result = if (signSpecificParts.isEmpty()) {
            baseDescription
        } else {
            "$baseDescription ${signSpecificParts.joinToString(" ")}"
        }

        android.util.Log.d("ArchetypeDebug", "Final description: $result")
        return result
    }

    /**
     * Get top archetypes (limit to specified number)
     */
    fun getTopArchetypes(
        aspects: List<ChartAspect>,
        planetPositions: Map<String, PlanetPosition>? = null,
        limit: Int = 5
    ): List<DetectedArchetype> {
        return detectArchetypes(aspects, planetPositions).take(limit)
    }

    /**
     * Get archetypes by category
     */
    fun getArchetypesByCategory(
        aspects: List<ChartAspect>,
        category: ArchetypeCategory,
        planetPositions: Map<String, PlanetPosition>? = null
    ): List<DetectedArchetype> {
        return detectArchetypes(aspects, planetPositions).filter { it.category == category }
    }

    private fun String.capitalizedFirst(): String {
        return this.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
    }

    /**
     * Test function to verify sign conditional logic
     * Returns diagnostic info about which signs were detected and matched
     */
    fun testSignConditionals(
        planetPositions: Map<String, PlanetPosition>
    ): Map<String, Any> {
        val presentSigns = planetPositions.values.map { it.sign.lowercase() }.toSet()

        val results = mutableMapOf<String, Any>()
        results["presentSigns"] = presentSigns
        results["planetSigns"] = planetPositions.mapValues { it.value.sign }

        val testArchetypes = listOf("Hermit", "Scammer", "Artist", "Genius")
        val archetypeResults = mutableMapOf<String, Map<String, Any>>()

        testArchetypes.forEach { archetypeName ->
            val archetype = allArchetypes.find { it.name == archetypeName }
            if (archetype != null) {
                val matchedSigns = mutableListOf<String>()
                archetype.signSpecificDescriptions.forEach { (sign, description) ->
                    val isPresent = presentSigns.contains(sign.lowercase())
                    if (isPresent) {
                        matchedSigns.add(sign)
                    }
                }
                archetypeResults[archetypeName] = mapOf(
                    "signSpecificKeys" to archetype.signSpecificDescriptions.keys.toList(),
                    "matchedSigns" to matchedSigns,
                    "signCount" to archetype.signSpecificDescriptions.size
                )
            }
        }
        results["archetypeTests"] = archetypeResults

        return results
    }

    /**
     * Calculate multiplier based on orb tightness
     * Tighter orbs get higher multipliers
     */
    private fun calculateOrbMultiplier(orb: Double): Double {
        return when {
            orb <= 1.0 -> 2.0
            orb <= 3.0 -> 1.5
            orb <= 5.0 -> 1.2
            orb <= 7.0 -> 1.0
            else -> 0.8
        }
    }

    /**
     * Calculate multiplier based on aspect type
     * Hard aspects (conjunction, square, opposition) get higher weight
     */
    private fun calculateAspectTypeMultiplier(aspectType: String): Double {
        return when (aspectType.lowercase()) {
            "conjunction" -> 1.5
            "square", "opposition" -> 1.3
            "trine", "sextile" -> 1.0
            else -> 0.8
        }
    }

    /**
     * Check if an aspect matches a pattern
     * Compares planets and aspect type
     */
    private fun matchesPattern(aspect: ChartAspect, pattern: ArchetypeAspectPattern): Boolean {
        val planet1Match = aspect.planet1.equals(pattern.planet1, ignoreCase = true) ||
                           aspect.planet2.equals(pattern.planet1, ignoreCase = true)
        val planet2Match = aspect.planet1.equals(pattern.planet2, ignoreCase = true) ||
                           aspect.planet2.equals(pattern.planet2, ignoreCase = true)
        val aspectMatch = pattern.aspectTypes.any { aspect.aspect.equals(it, ignoreCase = true) }

        return planet1Match && planet2Match && aspectMatch
    }

    /**
     * Calculate multiplier based on house and sign placements
     * Considers planet dignity, house rulership, and element alignment
     */
    private fun calculateHouseSignMultiplier(
        aspect: ChartAspect,
        pattern: ArchetypeAspectPattern,
        planetPositions: Map<String, PlanetPosition>
    ): Double {
        var multiplier = 1.0

        val planet1Pos = planetPositions[aspect.planet1.lowercase()]
        val planet2Pos = planetPositions[aspect.planet2.lowercase()]

        // Check planet dignity for both planets
        if (planet1Pos != null) {
            multiplier *= getDignityMultiplier(aspect.planet1, planet1Pos.sign)
            multiplier *= getHouseMultiplier(aspect.planet1, planet1Pos.house)
        }
        if (planet2Pos != null) {
            multiplier *= getDignityMultiplier(aspect.planet2, planet2Pos.sign)
            multiplier *= getHouseMultiplier(aspect.planet2, planet2Pos.house)
        }

        return multiplier
    }

    /**
     * Get multiplier based on planet dignity (ruling sign, exaltation, detriment, fall)
     */
    private fun getDignityMultiplier(planet: String, sign: String): Double {
        val signLower = sign.lowercase()
        val planetLower = planet.lowercase()

        return when (planetLower) {
            "sun" -> when (signLower) {
                "leo" -> 1.3 // Ruling sign
                "aries" -> 1.15 // Exalted
                "libra" -> 0.85 // Detriment
                "aquarius" -> 0.7 // Fall
                else -> 1.0
            }
            "moon" -> when (signLower) {
                "cancer" -> 1.3 // Ruling sign
                "taurus" -> 1.15 // Exalted
                "capricorn" -> 0.85 // Detriment
                "scorpio" -> 0.7 // Fall
                else -> 1.0
            }
            "mercury" -> when (signLower) {
                "gemini", "virgo" -> 1.3 // Ruling signs
                "virgo" -> 1.15 // Exalted
                "sagittarius", "pisces" -> 0.85 // Detriment
                "pisces" -> 0.7 // Fall
                else -> 1.0
            }
            "venus" -> when (signLower) {
                "taurus", "libra" -> 1.3 // Ruling signs
                "pisces" -> 1.15 // Exalted
                "aries", "scorpio" -> 0.85 // Detriment
                "virgo" -> 0.7 // Fall
                else -> 1.0
            }
            "mars" -> when (signLower) {
                "aries", "scorpio" -> 1.3 // Ruling signs
                "capricorn" -> 1.15 // Exalted
                "libra", "taurus" -> 0.85 // Detriment
                "cancer" -> 0.7 // Fall
                else -> 1.0
            }
            "jupiter" -> when (signLower) {
                "sagittarius", "pisces" -> 1.3 // Ruling signs
                "cancer" -> 1.15 // Exalted
                "gemini", "virgo" -> 0.85 // Detriment
                "capricorn" -> 0.7 // Fall
                else -> 1.0
            }
            "saturn" -> when (signLower) {
                "capricorn", "aquarius" -> 1.3 // Ruling signs
                "libra" -> 1.15 // Exalted
                "cancer", "leo" -> 0.85 // Detriment
                "aries" -> 0.7 // Fall
                else -> 1.0
            }
            "pluto" -> when (signLower) {
                "scorpio" -> 1.3 // Ruling sign (modern)
                "aries" -> 0.85 // Detriment (modern)
                else -> 1.0
            }
            "uranus" -> when (signLower) {
                "aquarius" -> 1.3 // Ruling sign (modern)
                "leo" -> 0.85 // Detriment (modern)
                else -> 1.0
            }
            "neptune" -> when (signLower) {
                "pisces" -> 1.3 // Ruling sign (modern)
                "virgo" -> 0.85 // Detriment (modern)
                else -> 1.0
            }
            else -> 1.0
        }
    }

    /**
     * Get multiplier based on house placement
     * Certain houses amplify specific planetary energies
     */
    private fun getHouseMultiplier(planet: String, house: Int): Double {
        val planetLower = planet.lowercase()

        return when (planetLower) {
            "sun" -> when (house) {
                1, 5, 10 -> 1.2 // Identity, creativity, career - Sun shines here
                7, 8, 12 -> 0.9 // Partnerships, transformation, hidden - Sun challenged
                else -> 1.0
            }
            "moon" -> when (house) {
                1, 4, 7 -> 1.2 // Self, home, relationships - Moon comfortable
                8, 10, 12 -> 0.9 // Transformation, career, hidden - Moon challenged
                else -> 1.0
            }
            "mercury" -> when (house) {
                1, 3, 6 -> 1.2 // Self, communication, work - Mercury active
                12 -> 0.85 // Hidden - Mercury scattered
                else -> 1.0
            }
            "venus" -> when (house) {
                2, 5, 7 -> 1.2 // Values, love, partnerships - Venus happy
                6, 8, 12 -> 0.9 // Work, transformation, hidden - Venus challenged
                else -> 1.0
            }
            "mars" -> when (house) {
                1, 6, 10 -> 1.2 // Action, work, career - Mars strong
                4, 7, 12 -> 0.9 // Home, partnerships, hidden - Mars frustrated
                else -> 1.0
            }
            "jupiter" -> when (house) {
                1, 5, 9, 11 -> 1.2 // Self, creativity, philosophy, friends - Jupiter expansive
                12 -> 0.85 // Hidden - Jupiter isolated
                else -> 1.0
            }
            "saturn" -> when (house) {
                4, 7, 10 -> 1.2 // Home, partnerships, career - Saturn dignified
                1, 5 -> 0.85 // Self, creativity - Saturn challenged
                else -> 1.0
            }
            "pluto" -> when (house) {
                8, 12 -> 1.2 // Transformation, hidden - Pluto powerful
                else -> 1.0
            }
            "uranus" -> when (house) {
                11 -> 1.2 // Friends/groups - Uranus innovative
                4, 7 -> 0.85 // Home, partnerships - Uranus disruptive
                else -> 1.0
            }
            "neptune" -> when (house) {
                12 -> 1.2 // Hidden/spiritual - Neptune transcendent
                6, 10 -> 0.85 // Work, career - Neptune confused
                else -> 1.0
            }
            else -> 1.0
        }
    }
}
