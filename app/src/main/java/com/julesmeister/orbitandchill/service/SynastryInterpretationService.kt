package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.service.synastry.*

/**
 * Synastry Interpretation Service
 *
 * Provides relationship-focused interpretations for cross-chart aspects between two people.
 * Unlike natal aspects which describe internal dynamics, synastry aspects describe
 * the energetic exchange and compatibility between partners.
 *
 * Interpretations are organized in modular files by planet pairs in the synastry/ subfolder:
 *
 * Personal Planet Combinations (Same-Planet Aspects):
 * - SunSunSynastry: Identity resonance (5 aspects)
 * - MoonMoonSynastry: Emotional resonance (5 aspects)
 * - MercuryMercurySynastry: Mental connection (5 aspects)
 * - VenusVenusSynastry: Shared values (5 aspects)
 * - MarsMarsSynastry: Energy dynamics (5 aspects)
 *
 * Personal Planet Cross-Aspects:
 * - SunMoonSynastry: Core compatibility (5 aspects)
 * - SunMercurySynastry: Mental illumination (5 aspects)
 * - SunVenusSynastry: Romantic affection (5 aspects)
 * - SunMarsSynastry: Will and action (5 aspects)
 * - MoonMercurySynastry: Emotional communication (5 aspects)
 * - MoonVenusSynastry: Emotional tenderness (5 aspects)
 * - MoonMarsSynastry: Emotional desire (5 aspects)
 * - MercuryVenusSynastry: Charming communication (5 aspects)
 * - MercuryMarsSynastry: Mental sparring (5 aspects)
 * - VenusMarsSynastry: Sexual chemistry (5 aspects)
 *
 * Outer Planet Aspects (Karmic, Generational, Transformational):
 * - OuterPlanetSynastry: Jupiter, Saturn, Uranus, Neptune, Pluto (125 aspects)
 *   - Sun with outer planets (25 aspects: 5 each for Jupiter, Saturn, Uranus, Neptune, Pluto)
 *   - Moon with outer planets (25 aspects: 5 each for Jupiter, Saturn, Uranus, Neptune, Pluto)
 *   - Mercury with outer planets (25 aspects: 5 each for Jupiter, Saturn, Uranus, Neptune, Pluto)
 *   - Venus with outer planets (25 aspects: 5 each for Jupiter, Saturn, Uranus, Neptune, Pluto)
 *   - Mars with outer planets (25 aspects: 5 each for Jupiter, Saturn, Uranus, Neptune, Pluto)
 *
 * Total: 200 synastry aspect interpretations (complete coverage of all major aspects)
 */
object SynastryInterpretationService {

    data class SynastryInterpretation(
        val planet1: String,
        val planet2: String,
        val aspect: String,
        val interpretation: String,
        val relationshipTheme: String, // e.g., "Romantic Attraction", "Mental Connection", "Power Dynamics"
        val strengths: List<String>,
        val challenges: List<String>
    )

    // Combine all modular interpretation maps
    private val interpretations = buildMap {
        // Same-planet aspects
        putAll(SunSunSynastry.interpretations)
        putAll(MoonMoonSynastry.interpretations)
        putAll(MercuryMercurySynastry.interpretations)
        putAll(VenusVenusSynastry.interpretations)
        putAll(MarsMarsSynastry.interpretations)

        // Personal planet cross-aspects
        putAll(SunMoonSynastry.interpretations)
        putAll(SunMercurySynastry.interpretations)
        putAll(SunVenusSynastry.interpretations)
        putAll(SunMarsSynastry.interpretations)
        putAll(MoonMercurySynastry.interpretations)
        putAll(MoonVenusSynastry.interpretations)
        putAll(MoonMarsSynastry.interpretations)
        putAll(MercuryVenusSynastry.interpretations)
        putAll(MercuryMarsSynastry.interpretations)
        putAll(VenusMarsSynastry.interpretations)

        // Outer planet aspects
        putAll(OuterPlanetSynastry.interpretations)
    }

    /**
     * Get synastry interpretation for a specific aspect between two planets
     */
    fun getSynastryInterpretation(planet1: String, planet2: String, aspect: String): SynastryInterpretation? {
        // Normalize planet names and aspect to capitalized form
        // e.g., "sun" -> "Sun", "conjunction" -> "Conjunction"
        val normalizedPlanet1 = planet1.lowercase().replaceFirstChar { it.uppercase() }
        val normalizedPlanet2 = planet2.lowercase().replaceFirstChar { it.uppercase() }
        val normalizedAspect = aspect.lowercase().replaceFirstChar { it.uppercase() }

        // Try both orderings since synastry aspects are directional but we store them one way
        val key1 = "$normalizedPlanet1-$normalizedPlanet2-$normalizedAspect"
        val key2 = "$normalizedPlanet2-$normalizedPlanet1-$normalizedAspect"

        // Debug logging
        println("=== SYNASTRY INTERPRETATION LOOKUP ===")
        println("Input: planet1='$planet1', planet2='$planet2', aspect='$aspect'")
        println("Normalized: planet1='$normalizedPlanet1', planet2='$normalizedPlanet2', aspect='$normalizedAspect'")
        println("Trying key1: '$key1'")
        println("Trying key2: '$key2'")
        println("Found in key1: ${interpretations.containsKey(key1)}")
        println("Found in key2: ${interpretations.containsKey(key2)}")

        val result = interpretations[key1] ?: interpretations[key2]
        println("Result: ${if (result != null) "FOUND" else "NOT FOUND"}")

        return result
    }

    /**
     * Get all available synastry interpretations (for reference/testing)
     */
    fun getAllInterpretations(): Map<String, SynastryInterpretation> = interpretations
}