package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Moon-Venus synastry aspects - Emotional tenderness and affection
 */
object MoonVenusSynastry {
    val interpretations = mapOf(
        "Moon-Venus-Conjunction" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Venus",
            aspect = "Conjunction",
            interpretation = "Tender emotional connection and intuitive affection. The Venus person knows just how to comfort and please the Moon person, while the Moon person's vulnerability and emotional openness brings out the Venus person's most loving qualities. This aspect creates a gentle, caring, emotionally safe bond.",
            relationshipTheme = "Emotional Tenderness",
            strengths = listOf("Gentle care", "Emotional understanding", "Intuitive connection", "Mutual nurturing"),
            challenges = listOf("May be overly sensitive", "Codependency risk")
        ),
        "Moon-Venus-Trine" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Venus",
            aspect = "Trine",
            interpretation = "Flowing emotional affection and comfort. The Venus person naturally knows how to soothe the Moon person's emotions, while the Moon person makes the Venus person feel loved and appreciated. This aspect creates gentle care, emotional harmony, and mutual nurturing.",
            relationshipTheme = "Flowing Tenderness",
            strengths = listOf("Emotional comfort", "Natural care", "Gentle love", "Mutual appreciation", "Easy affection"),
            challenges = listOf("May avoid necessary conflicts", "Can become too comfortable")
        ),
        "Moon-Venus-Square" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Venus",
            aspect = "Square",
            interpretation = "Emotional and romantic needs don't quite align. The Moon person's emotional expression may clash with the Venus person's love language, creating hurt feelings despite good intentions. This aspect requires learning each other's different ways of giving and receiving care.",
            relationshipTheme = "Mismatched Care",
            strengths = listOf("Growth in understanding", "Learning different love languages", "Deepening through effort"),
            challenges = listOf("Hurt feelings", "Different needs", "Misunderstandings", "Emotional friction")
        ),
        "Moon-Venus-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Venus",
            aspect = "Opposition",
            interpretation = "Complementary emotional and affectionate energies. The Moon person's nurturing nature balances the Venus person's romantic expression. This polarity creates attraction through different but complementary ways of caring and loving.",
            relationshipTheme = "Complementary Care",
            strengths = listOf("Balancing energies", "Complementary love styles", "Learning from differences", "Mutual fascination"),
            challenges = listOf("Different expressions of care", "Opposite needs", "Compromise required")
        ),
        "Moon-Venus-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Venus",
            aspect = "Sextile",
            interpretation = "Gentle harmony between emotions and affection. The Venus person appreciates the Moon person's emotional depth, while the Moon person values Venus's expressions of love. This aspect creates comfortable tenderness that grows with conscious nurturing.",
            relationshipTheme = "Gentle Harmony",
            strengths = listOf("Comfortable affection", "Mutual appreciation", "Emotional warmth", "Growing intimacy"),
            challenges = listOf("Requires active engagement", "May be too comfortable")
        )
    )
}