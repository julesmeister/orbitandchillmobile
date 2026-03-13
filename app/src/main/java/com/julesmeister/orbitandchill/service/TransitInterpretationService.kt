package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.service.transit.*

/**
 * Transit Interpretation Service
 *
 * Provides comprehensive interpretations for planetary transits to natal chart positions
 * Transits are the current positions of planets as they aspect your natal planets
 *
 * Transit speeds and durations:
 * - Moon: 2.5 days per sign, aspects last hours to 1 day
 * - Sun: 30 days per sign, aspects last 1-3 days
 * - Mercury: 3-4 weeks per sign, aspects last 1-2 days (longer if retrograde)
 * - Venus: 4-5 weeks per sign, aspects last 2-5 days
 * - Mars: 6-7 weeks per sign, aspects last 3-7 days
 * - Jupiter: 1 year per sign, aspects last 1-2 weeks
 * - Saturn: 2.5 years per sign, aspects last 2-4 weeks
 * - Uranus: 7 years per sign, aspects last 1-2 months (with retrograde cycles)
 * - Neptune: 14 years per sign, aspects last 2-3 months (with retrograde cycles)
 * - Pluto: 12-30 years per sign, aspects last 6-12 months (with retrograde cycles)
 *
 * This service focuses on major transits (Jupiter through Pluto) which have the most
 * significant life impact. Personal planet transits (Moon-Mars) are covered in TransitData.kt
 *
 * Architecture:
 * - TransitInterpretationData.kt: Data classes for structured transit information
 * - JupiterTransits.kt: Jupiter transit interpretations (growth, expansion)
 * - SaturnTransits.kt: Saturn transit interpretations (discipline, lessons)
 * - OuterPlanetTransits.kt: Uranus, Neptune, Pluto (transformation, awakening)
 */
object TransitInterpretationService {

    /**
     * Get detailed transit interpretation
     * @param transitPlanet Transiting planet name (lowercase)
     * @param natalPlanet Natal planet being aspected (lowercase)
     * @param aspectType Type of aspect (conjunction, sextile, square, trine, opposition)
     * @param format Output format: "full" for complete interpretation, "summary" for brief
     * @return Comprehensive transit interpretation
     */
    fun getTransitInterpretation(
        transitPlanet: String,
        natalPlanet: String,
        aspectType: String,
        format: String = "full"
    ): String {
        val tp = transitPlanet.lowercase()
        val np = natalPlanet.lowercase()
        val aspect = aspectType.lowercase()

        // Try to get structured interpretation from modular files
        val transitData = getTransitData(tp, np, aspect)

        return if (transitData != null) {
            when (format) {
                "summary" -> transitData.toSummary()
                else -> transitData.toFullInterpretation()
            }
        } else {
            // Fallback to simple interpretation
            getFallbackInterpretation(tp, np, aspect)
        }
    }

    /**
     * Get structured transit data from modular files
     */
    private fun getTransitData(
        transitPlanet: String,
        natalPlanet: String,
        aspectType: String
    ): TransitInterpretation? {
        return when (transitPlanet) {
            "jupiter" -> JupiterTransits.getJupiterTransits()[natalPlanet]?.get(aspectType)
            "saturn" -> SaturnTransits.getSaturnTransits()[natalPlanet]?.get(aspectType)
            "uranus", "neptune", "pluto" -> {
                OuterPlanetTransits.getOuterPlanetTransits()[transitPlanet]?.get(natalPlanet)?.get(aspectType)
            }
            else -> null
        }
    }

    /**
     * Get general transit theme by planet
     */
    fun getTransitPlanetTheme(planet: String): String {
        return when (planet.lowercase()) {
            "jupiter" -> "Growth, expansion, opportunity, optimism, abundance, learning"
            "saturn" -> "Responsibility, discipline, limitation, maturity, structure, lessons"
            "uranus" -> "Change, awakening, liberation, innovation, disruption, breakthrough"
            "neptune" -> "Spirituality, dissolution, inspiration, confusion, idealism, transcendence"
            "pluto" -> "Transformation, power, death/rebirth, intensity, deep change, regeneration"
            "sun" -> "Vitality, identity, self-expression, consciousness, purpose"
            "moon" -> "Emotions, instincts, needs, habits, security, nurturing"
            "mercury" -> "Communication, thinking, learning, perception, information"
            "venus" -> "Love, values, pleasure, beauty, relationships, harmony"
            "mars" -> "Action, desire, assertion, energy, courage, sexuality"
            else -> "Life themes and personal development"
        }
    }

    /**
     * Get transit duration information
     */
    fun getTransitDuration(transitPlanet: String): String {
        return when (transitPlanet.lowercase()) {
            "moon" -> "Hours to 1 day"
            "sun" -> "1-3 days"
            "mercury" -> "1-2 days (longer if retrograde)"
            "venus" -> "2-5 days"
            "mars" -> "3-7 days"
            "jupiter" -> "1-2 weeks (influence lasts months)"
            "saturn" -> "2-4 weeks (influence lasts months)"
            "uranus" -> "1-2 months with multiple passes over months/years"
            "neptune" -> "2-3 months with multiple passes over years"
            "pluto" -> "6-12 months with multiple passes over 2-3 years"
            else -> "Variable duration"
        }
    }

    /**
     * Get transit significance level
     */
    fun getTransitSignificance(transitPlanet: String): TransitSignificance {
        return when (transitPlanet.lowercase()) {
            "moon" -> TransitSignificance.MINOR
            "sun", "mercury", "venus", "mars" -> TransitSignificance.MODERATE
            "jupiter" -> TransitSignificance.MAJOR
            "saturn", "uranus", "neptune", "pluto" -> TransitSignificance.CRITICAL
            else -> TransitSignificance.MODERATE
        }
    }

    /**
     * Check if transit interpretation is available
     */
    fun hasDetailedInterpretation(
        transitPlanet: String,
        natalPlanet: String,
        aspectType: String
    ): Boolean {
        return getTransitData(
            transitPlanet.lowercase(),
            natalPlanet.lowercase(),
            aspectType.lowercase()
        ) != null
    }

    /**
     * Get all available transit interpretations for a transiting planet
     */
    fun getAvailableInterpretations(transitPlanet: String): Map<String, List<String>> {
        val result = mutableMapOf<String, List<String>>()

        when (transitPlanet.lowercase()) {
            "jupiter" -> {
                val transits = JupiterTransits.getJupiterTransits()
                transits.forEach { (natalPlanet, aspects) ->
                    result[natalPlanet] = aspects.keys.toList()
                }
            }
            "saturn" -> {
                val transits = SaturnTransits.getSaturnTransits()
                transits.forEach { (natalPlanet, aspects) ->
                    result[natalPlanet] = aspects.keys.toList()
                }
            }
            "uranus", "neptune", "pluto" -> {
                val transits = OuterPlanetTransits.getOuterPlanetTransits()[transitPlanet.lowercase()]
                transits?.forEach { (natalPlanet, aspects) ->
                    result[natalPlanet] = aspects.keys.toList()
                }
            }
        }

        return result
    }

    /**
     * Fallback interpretation for unlisted transits
     */
    private fun getFallbackInterpretation(
        transitPlanet: String,
        natalPlanet: String,
        aspectType: String
    ): String {
        val transitTheme = getTransitPlanetTheme(transitPlanet)
        val natalTheme = getTransitPlanetTheme(natalPlanet)
        val duration = getTransitDuration(transitPlanet)

        val aspectQuality = when (aspectType) {
            "conjunction" -> "intensifies and merges with"
            "sextile" -> "harmoniously supports"
            "square" -> "challenges and pushes growth in"
            "trine" -> "flows easily with"
            "opposition" -> "brings awareness and balance to"
            else -> "aspects"
        }

        return """
**Transit ${transitPlanet.replaceFirstChar { it.uppercase() }} ${aspectType.replaceFirstChar { it.uppercase() }} Natal ${natalPlanet.replaceFirstChar { it.uppercase() }}**

Duration: $duration

Transit $transitPlanet $aspectQuality natal $natalPlanet. Themes of $transitTheme interact with your natal expression of $natalTheme.

Use this time to integrate these energies consciously. Pay attention to how ${transitPlanet}'s themes are activating your natal ${natalPlanet}.

For more detailed interpretations, consult an astrologer or refer to transit interpretation resources.
        """.trimIndent()
    }
}
