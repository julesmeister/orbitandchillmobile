package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Sun-Venus synastry aspects - Romantic affection and appreciation
 */
object SunVenusSynastry {
    val interpretations = mapOf(
        "Sun-Venus-Conjunction" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Venus",
            aspect = "Conjunction",
            interpretation = "Pure romantic chemistry and mutual adoration. The Sun person feels beautiful and appreciated around the Venus person, while the Venus person is naturally drawn to express love and affection toward the Sun person. This aspect creates warmth, generosity, and a desire to make each other happy.",
            relationshipTheme = "Romantic Bliss",
            strengths = listOf("Strong attraction", "Mutual appreciation", "Generous affection", "Enjoyment of each other"),
            challenges = listOf("May be superficial without depth", "Venus person may feel pressured to please")
        ),
        "Sun-Venus-Trine" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Venus",
            aspect = "Trine",
            interpretation = "Graceful, flowing affection and appreciation. You bring out the best in each other. The Sun person feels genuinely loved for who they are, while the Venus person naturally knows how to make the Sun person happy. This aspect adds sweetness, harmony, and pleasure to the relationship.",
            relationshipTheme = "Sweet Harmony",
            strengths = listOf("Easy affection", "Shared values", "Aesthetic compatibility", "Mutual generosity"),
            challenges = listOf("May avoid necessary conflicts", "Can become complacent")
        ),
        "Sun-Venus-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Venus",
            aspect = "Opposition",
            interpretation = "Attraction through contrast and complementary qualities. You see each other as 'the other half' in love and values. The Sun person illuminates what the Venus person finds beautiful, while the Venus person reflects what the Sun person values. This creates strong attraction but requires balancing different love languages.",
            relationshipTheme = "Complementary Love",
            strengths = listOf("Strong attraction", "Balancing energies", "Learning from differences", "Romantic fascination"),
            challenges = listOf("Different expressions of love", "Opposite value systems", "Need for compromise")
        ),
        "Sun-Venus-Square" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Venus",
            aspect = "Square",
            interpretation = "Creative tension in romantic expression. The Sun person's way of being may clash with the Venus person's values or idea of romance. Despite friction, this aspect can create passionate attraction and forces both to grow in understanding different forms of love and appreciation.",
            relationshipTheme = "Passionate Friction",
            strengths = listOf("Growth through challenge", "Passionate intensity", "Never boring", "Deepens understanding"),
            challenges = listOf("Different love styles", "Frustration", "Timing issues", "Value conflicts")
        ),
        "Sun-Venus-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Venus",
            aspect = "Sextile",
            interpretation = "Gentle affection and appreciation that blossoms with effort. The Sun person feels valued by the Venus person, while the Venus person finds the Sun person naturally attractive. This aspect brings warmth and friendliness that can develop into romance when nurtured.",
            relationshipTheme = "Gentle Affection",
            strengths = listOf("Natural liking", "Friendly warmth", "Growing attraction", "Easy appreciation"),
            challenges = listOf("May remain platonic without effort", "Can be too casual")
        )
    )
}