package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Combined list of all archetypes from category-specific files
 */
val allArchetypes: List<ArchetypeDefinition> = challengingArchetypes + socialArchetypes + creativeArchetypes + temperamentArchetypes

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
}
