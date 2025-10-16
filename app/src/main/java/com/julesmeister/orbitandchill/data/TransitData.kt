package com.julesmeister.orbitandchill.data

import java.time.LocalDateTime

/**
 * Data models for planetary transits
 */

data class Transit(
    val planetName: String,
    val sign: String,
    val degree: Double,
    val retrograde: Boolean = false,
    val transitDateTime: LocalDateTime
)

data class TransitAspect(
    val transitingPlanet: String,
    val natalPlanet: String,
    val aspectType: String,
    val orb: Double,
    val applying: Boolean,
    val transitDegree: Double,
    val natalDegree: Double,
    val exactDate: LocalDateTime?
)

/**
 * Grouped transit aspects by transiting planet
 */
data class GroupedTransitAspects(
    val transitingPlanet: String,
    val transit: Transit,
    val aspects: List<TransitAspect>,
    val weightedSummary: String,
    val overallTone: AspectTone
)

/**
 * Overall tone/theme of transit aspects
 */
enum class AspectTone {
    HIGHLY_BENEFICIAL,  // Mostly trines and sextiles
    BENEFICIAL,         // Mix with more positive
    MIXED,              // Balanced
    CHALLENGING,        // Mix with more difficult
    HIGHLY_CHALLENGING  // Mostly squares and oppositions
}

/**
 * Transit aspect interpretations
 */
fun getTransitAspectInterpretation(
    transitPlanet: String,
    natalPlanet: String,
    aspectType: String
): String {
    val key = "${transitPlanet.lowercase()}_${aspectType.lowercase()}_${natalPlanet.lowercase()}"

    return when (key) {
        // Sun transits
        "sun_conjunction_sun" -> "A time of renewed vitality and self-expression. New beginnings and fresh starts are favored."
        "sun_conjunction_moon" -> "Emotional clarity and alignment between your feelings and identity. Good time for introspection."
        "sun_trine_sun" -> "Harmonious energy flow. Things come easily and naturally. Good for leadership and creativity."
        "sun_square_sun" -> "Challenge to your ego and identity. Time to overcome obstacles through self-awareness."
        "sun_opposition_sun" -> "Relationships highlight. You see yourself through others. Balance is key."

        // Moon transits (fast-moving, daily influences)
        "moon_conjunction_sun" -> "Emotional renewal. Good day for new beginnings aligned with your feelings."
        "moon_conjunction_moon" -> "Heightened emotions and intuition. Monthly emotional reset."
        "moon_trine_moon" -> "Emotional ease and comfort. Good day for nurturing activities."
        "moon_square_moon" -> "Emotional tension. Minor challenges requiring emotional adjustment."

        // Mercury transits
        "mercury_conjunction_sun" -> "Mental clarity about your identity and goals. Good for important communications."
        "mercury_conjunction_mercury" -> "Mental renewal. Excellent for learning, writing, and planning."
        "mercury_trine_mercury" -> "Easy communication and clear thinking. Ideas flow smoothly."
        "mercury_square_mercury" -> "Mental challenges. Misunderstandings possible. Think before speaking."
        "mercury_retrograde_conjunction_sun" -> "Review your identity and goals. Past issues resurface for resolution."

        // Venus transits
        "venus_conjunction_sun" -> "Charm and attractiveness heightened. Good for relationships and creative pursuits."
        "venus_conjunction_venus" -> "Love and beauty emphasized. Excellent for romance and artistic endeavors."
        "venus_trine_venus" -> "Harmonious relationships. Social activities favored. Easy affection."
        "venus_square_venus" -> "Relationship tensions. Financial or aesthetic disagreements possible."
        "venus_opposition_venus" -> "Relationship awareness. Balance give and take in partnerships."

        // Mars transits
        "mars_conjunction_sun" -> "High energy and assertiveness. Take initiative but avoid aggression."
        "mars_conjunction_mars" -> "Peak physical energy. New action cycles begin. Channel energy constructively."
        "mars_trine_mars" -> "Confident action. Energy flows smoothly toward goals. Good for sports and competition."
        "mars_square_mars" -> "Frustration and conflict possible. Manage anger. Avoid impulsive actions."
        "mars_opposition_mars" -> "Confrontations likely. Assert yourself but choose battles wisely."

        // Jupiter transits (beneficial, expansive)
        "jupiter_conjunction_sun" -> "Major growth period. Opportunities expand. Confidence and optimism high."
        "jupiter_conjunction_moon" -> "Emotional expansion. Optimism and generosity. Good for home and family matters."
        "jupiter_conjunction_mercury" -> "Mental expansion. Learning opportunities. Travel and higher education favored."
        "jupiter_conjunction_venus" -> "Love and abundance. Relationships flourish. Financial benefits possible."
        "jupiter_conjunction_mars" -> "Energy and enthusiasm. Take bold action. Success in endeavors."
        "jupiter_trine_sun" -> "Easy growth and opportunity. Things fall into place. Good fortune."
        "jupiter_square_sun" -> "Overconfidence or excess. Moderate enthusiasm. Opportunities require effort."
        "jupiter_opposition_sun" -> "Growth through relationships. Balance optimism with realism."

        // Saturn transits (challenging, lessons)
        "saturn_conjunction_sun" -> "Major life restructuring. Maturity and responsibility increase. Important lessons."
        "saturn_conjunction_moon" -> "Emotional maturity required. Face feelings honestly. Restructure emotional life."
        "saturn_conjunction_mercury" -> "Mental discipline. Serious thinking. Important decisions and commitments."
        "saturn_conjunction_venus" -> "Relationship tests. Commitment or endings. Financial discipline required."
        "saturn_conjunction_mars" -> "Energy restricted. Patience required. Build foundations for future action."
        "saturn_square_sun" -> "Major challenges to ego. Hard work required. Character building time."
        "saturn_opposition_sun" -> "Relationship responsibilities. Face limitations. Mature decisions needed."
        "saturn_trine_sun" -> "Stable progress. Discipline pays off. Concrete achievements possible."

        // Uranus transits (sudden changes)
        "uranus_conjunction_sun" -> "Revolutionary period. Sudden changes to identity. Liberation and awakening."
        "uranus_conjunction_moon" -> "Emotional breakthroughs. Sudden changes at home. Need for freedom."
        "uranus_square_sun" -> "Unexpected disruptions. Break free from limitations. Embrace change."
        "uranus_opposition_sun" -> "Sudden relationship changes. Unpredictable events. Need for independence."
        "uranus_trine_sun" -> "Easy changes. Innovation and originality. Positive breakthroughs."

        // Neptune transits (spiritual, dissolving)
        "neptune_conjunction_sun" -> "Spiritual awakening. Ego dissolution. Confusion or inspiration. Seek clarity."
        "neptune_conjunction_moon" -> "Enhanced intuition. Emotional sensitivity. Possible confusion. Creative inspiration."
        "neptune_square_sun" -> "Identity confusion. Idealism vs reality. Avoid deception. Seek spiritual grounding."
        "neptune_opposition_sun" -> "Relationship idealization or disillusionment. Compassion needed. See clearly."
        "neptune_trine_sun" -> "Creative inspiration. Spiritual growth. Easy connection to higher realms."

        // Pluto transits (transformation, power)
        "pluto_conjunction_sun" -> "Total transformation. Death and rebirth of identity. Deep psychological work."
        "pluto_conjunction_moon" -> "Emotional transformation. Deep feelings surface. Psychological healing."
        "pluto_square_sun" -> "Power struggles. Forced transformation. Let go of control. Embrace change."
        "pluto_opposition_sun" -> "Intense relationships. Power dynamics. Transform through others."
        "pluto_trine_sun" -> "Empowering transformation. Deep insights. Positive regeneration."

        // Default interpretations by aspect type
        else -> when (aspectType.lowercase()) {
            "conjunction" -> "${transitPlanet} merges with your natal ${natalPlanet}, intensifying its themes."
            "trine" -> "${transitPlanet} harmonizes with your natal ${natalPlanet}, bringing ease and flow."
            "square" -> "${transitPlanet} challenges your natal ${natalPlanet}, requiring growth and adjustment."
            "opposition" -> "${transitPlanet} opposes your natal ${natalPlanet}, bringing awareness and balance."
            "sextile" -> "${transitPlanet} supports your natal ${natalPlanet}, creating opportunities."
            else -> "Transit ${transitPlanet} ${aspectType} natal ${natalPlanet}."
        }
    }
}

/**
 * Get short transit description
 */
fun getTransitDescription(transit: Transit): String {
    return if (transit.retrograde) {
        "${transit.planetName} ℞ in ${transit.sign} ${String.format("%.1f", transit.degree)}°"
    } else {
        "${transit.planetName} in ${transit.sign} ${String.format("%.1f", transit.degree)}°"
    }
}

/**
 * Get aspect weight for prioritization
 * Higher weight = more significant aspect
 */
fun getAspectWeight(aspectType: String, orb: Double): Double {
    val baseWeight = when (aspectType.lowercase()) {
        "conjunction" -> 10.0
        "opposition" -> 9.0
        "square" -> 8.0
        "trine" -> 7.0
        "sextile" -> 5.0
        else -> 3.0
    }

    // Tighter orbs are more significant
    val orbMultiplier = 1.0 - (orb / 8.0).coerceIn(0.0, 1.0)

    return baseWeight * (0.5 + 0.5 * orbMultiplier)
}

/**
 * Determine overall tone of multiple aspects
 */
fun calculateAspectTone(aspects: List<TransitAspect>): AspectTone {
    if (aspects.isEmpty()) return AspectTone.MIXED

    var beneficScore = 0.0
    var challengingScore = 0.0

    for (aspect in aspects) {
        val weight = getAspectWeight(aspect.aspectType, aspect.orb)

        when (aspect.aspectType.lowercase()) {
            "trine", "sextile" -> beneficScore += weight
            "square", "opposition" -> challengingScore += weight
            "conjunction" -> {
                // Conjunctions are neutral but intense
                beneficScore += weight * 0.3
                challengingScore += weight * 0.3
            }
        }
    }

    val totalScore = beneficScore + challengingScore
    if (totalScore == 0.0) return AspectTone.MIXED

    val beneficRatio = beneficScore / totalScore

    return when {
        beneficRatio >= 0.75 -> AspectTone.HIGHLY_BENEFICIAL
        beneficRatio >= 0.60 -> AspectTone.BENEFICIAL
        beneficRatio >= 0.40 -> AspectTone.MIXED
        beneficRatio >= 0.25 -> AspectTone.CHALLENGING
        else -> AspectTone.HIGHLY_CHALLENGING
    }
}

/**
 * Create weighted summary interpretation
 */
fun createWeightedSummary(
    transitingPlanet: String,
    aspects: List<TransitAspect>
): String {
    if (aspects.isEmpty()) return "No significant aspects."

    // Sort by weight
    val sortedAspects = aspects.sortedByDescending {
        getAspectWeight(it.aspectType, it.orb)
    }

    // Get the most significant aspect
    val primaryAspect = sortedAspects.first()

    // Build summary based on tone
    val tone = calculateAspectTone(aspects)

    val planetTheme = when (transitingPlanet.lowercase()) {
        "sun" -> "vitality and self-expression"
        "moon" -> "emotions and instincts"
        "mercury" -> "communication and thinking"
        "venus" -> "relationships and values"
        "mars" -> "energy and action"
        "jupiter" -> "growth and expansion"
        "saturn" -> "structure and responsibility"
        "uranus" -> "change and innovation"
        "neptune" -> "spirituality and dreams"
        "pluto" -> "transformation and power"
        else -> "life themes"
    }

    val tonePrefix = when (tone) {
        AspectTone.HIGHLY_BENEFICIAL -> "Excellent time for"
        AspectTone.BENEFICIAL -> "Favorable period for"
        AspectTone.MIXED -> "Complex influences on"
        AspectTone.CHALLENGING -> "Challenging period for"
        AspectTone.HIGHLY_CHALLENGING -> "Intense challenges to"
    }

    val aspectCount = aspects.size
    val aspectList = aspects.joinToString(", ") {
        "${it.aspectType} natal ${it.natalPlanet}"
    }

    return "$tonePrefix $planetTheme. ${transitingPlanet} forms $aspectCount aspect${if (aspectCount > 1) "s" else ""}: $aspectList."
}
