package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Mercury-Venus synastry aspects - Charming communication and intellectual affection
 */
object MercuryVenusSynastry {
    val interpretations = mapOf(
        "Mercury-Venus-Conjunction" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Venus",
            aspect = "Conjunction",
            interpretation = "Sweet, harmonious communication. The Mercury person charms the Venus person with words, while the Venus person makes Mercury feel appreciated and understood. This aspect creates pleasant conversations, shared aesthetics, and verbal affection.",
            relationshipTheme = "Sweet Talk",
            strengths = listOf("Pleasant communication", "Compliments", "Shared tastes", "Verbal affection", "Harmony"),
            challenges = listOf("May avoid conflict", "Can be superficial", "Difficulty with hard truths")
        ),
        "Mercury-Venus-Trine" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Venus",
            aspect = "Trine",
            interpretation = "Graceful, flowing communication about love and values. The Mercury person naturally expresses appreciation for the Venus person, while the Venus person finds Mercury's mind attractive. This aspect creates easy rapport, shared interests, and diplomatic conversations.",
            relationshipTheme = "Graceful Rapport",
            strengths = listOf("Easy conversations", "Shared interests", "Appreciation", "Diplomacy", "Cultural compatibility"),
            challenges = listOf("May be too polite", "Can lack depth")
        ),
        "Mercury-Venus-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Venus",
            aspect = "Opposition",
            interpretation = "Complementary communication and appreciation styles. The Mercury person brings intellectual perspective to the Venus person's values, while the Venus person adds grace and diplomacy to Mercury's ideas. This polarity creates attraction through difference and the need to bridge analytical and aesthetic viewpoints.",
            relationshipTheme = "Complementary Expression",
            strengths = listOf("Learning from differences", "Intellectual-emotional balance", "Diplomatic debates", "Mutual fascination"),
            challenges = listOf("Different communication styles", "Head vs. heart conflicts", "Mismatched priorities")
        ),
        "Mercury-Venus-Square" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Venus",
            aspect = "Square",
            interpretation = "Creative tension between thinking and feeling. The Mercury person's logical approach may clash with the Venus person's aesthetic or relational values, while the Venus person's emphasis on harmony may frustrate Mercury's need for truth. This aspect challenges both to integrate mind and heart.",
            relationshipTheme = "Mind-Heart Tension",
            strengths = listOf("Growth in communication", "Balancing logic and emotion", "Deepening understanding"),
            challenges = listOf("Different value systems", "Communication style clashes", "Intellectual vs. relational focus")
        ),
        "Mercury-Venus-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Venus",
            aspect = "Sextile",
            interpretation = "Gentle harmony between mind and heart. The Mercury person expresses appreciation thoughtfully, while the Venus person values Mercury's ideas. This aspect creates pleasant conversations, shared cultural interests, and the ability to discuss feelings with clarity.",
            relationshipTheme = "Thoughtful Affection",
            strengths = listOf("Pleasant communication", "Shared interests", "Intellectual attraction", "Diplomatic discussions"),
            challenges = listOf("May be too casual", "Can avoid depth")
        )
    )
}