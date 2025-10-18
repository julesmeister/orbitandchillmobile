package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Moon-Moon synastry aspects - Emotional resonance and compatibility
 */
object MoonMoonSynastry {
    val interpretations = mapOf(
        "Moon-Moon-Conjunction" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Moon",
            aspect = "Conjunction",
            interpretation = "Deep emotional understanding and intuitive connection. You share similar emotional rhythms, needs for security, and ways of processing feelings. This aspect creates a sense of 'coming home' emotionally, where you intuitively understand each other's moods and needs without words.",
            relationshipTheme = "Emotional Twin",
            strengths = listOf("Intuitive understanding", "Emotional safety", "Shared emotional needs", "Deep empathy"),
            challenges = listOf("May reinforce each other's emotional patterns", "Echo chamber of feelings", "Lack of emotional challenge")
        ),
        "Moon-Moon-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Moon",
            aspect = "Sextile",
            interpretation = "Compatible emotional rhythms with gentle harmony. You understand each other's feelings and support each other's emotional needs with ease. This aspect creates comfortable emotional rapport that deepens with conscious attention to each other's inner worlds.",
            relationshipTheme = "Emotional Harmony",
            strengths = listOf("Emotional support", "Understanding moods", "Compatible needs", "Gentle nurturing"),
            challenges = listOf("Requires active engagement", "May be too comfortable")
        ),
        "Moon-Moon-Trine" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Moon",
            aspect = "Trine",
            interpretation = "Effortless emotional flow and mutual nurturing. Your emotional natures complement each other naturally, creating easy comfort and domestic harmony. This aspect brings intuitive understanding of each other's feelings and a shared sense of what 'home' means.",
            relationshipTheme = "Emotional Flow",
            strengths = listOf("Natural comfort", "Emotional ease", "Domestic harmony", "Mutual nurturing"),
            challenges = listOf("May lack emotional growth", "Can be too comfortable", "Risk of stagnation")
        ),
        "Moon-Moon-Square" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Moon",
            aspect = "Square",
            interpretation = "Emotional friction from different security needs. Your emotional rhythms and ways of processing feelings clash, creating opportunities for growth through emotional challenges. What comforts one may trigger the other, requiring conscious work to understand different emotional needs.",
            relationshipTheme = "Emotional Growth",
            strengths = listOf("Growth opportunity", "Emotional learning", "Deepening through challenge", "Breaking patterns"),
            challenges = listOf("Clashing emotional needs", "Timing mismatches", "Hurt feelings", "Different coping styles")
        ),
        "Moon-Moon-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Moon",
            aspect = "Opposition",
            interpretation = "Complementary emotional needs creating polarity. You approach emotions from opposite perspectives, which can create both attraction and friction. This aspect teaches emotional balance through seeing feelings from the 'other side' and integrating different emotional approaches.",
            relationshipTheme = "Emotional Polarity",
            strengths = listOf("Complementary perspectives", "Emotional balance", "Learning from differences", "Broadening emotional range"),
            challenges = listOf("Opposite emotional needs", "Conflicting moods", "Different nurturing styles", "Timing issues")
        )
    )
}