package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Moon-Mercury synastry aspects - Emotional communication and understanding
 */
object MoonMercurySynastry {
    val interpretations = mapOf(
        "Moon-Mercury-Conjunction" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Mercury",
            aspect = "Conjunction",
            interpretation = "Deep emotional understanding through communication. The Mercury person can articulate the Moon person's feelings, while the Moon person helps Mercury connect emotionally to ideas. This aspect creates telepathic rapport and the ability to talk about anything.",
            relationshipTheme = "Emotional Understanding",
            strengths = listOf("Deep talks", "Emotional intelligence", "Understanding", "Easy communication", "Telepathic connection"),
            challenges = listOf("Mercury may intellectualize emotions", "Moon may be too sensitive to logic")
        ),
        "Moon-Mercury-Trine" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Mercury",
            aspect = "Trine",
            interpretation = "Flowing emotional communication. The Mercury person naturally knows how to talk to the Moon person in ways that feel safe and understood, while the Moon person provides emotional depth to Mercury's ideas. This aspect creates comfortable conversations and intuitive understanding.",
            relationshipTheme = "Easy Communication",
            strengths = listOf("Natural rapport", "Comfortable talking", "Intuitive understanding", "Emotional openness"),
            challenges = listOf("May avoid difficult topics", "Can be too casual")
        ),
        "Moon-Mercury-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Mercury",
            aspect = "Sextile",
            interpretation = "Harmonious blend of feelings and thoughts. The Mercury person helps the Moon person express emotions clearly, while the Moon person adds emotional intelligence to Mercury's communication. This aspect creates comfortable emotional conversations.",
            relationshipTheme = "Emotional Clarity",
            strengths = listOf("Clear emotional expression", "Comfortable talks", "Mutual understanding", "Emotional intelligence"),
            challenges = listOf("Requires active engagement", "May be superficial")
        ),
        "Moon-Mercury-Square" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Mercury",
            aspect = "Square",
            interpretation = "Friction between feelings and logic. The Mercury person may intellectualize the Moon person's emotions, while the Moon person's feelings may overwhelm Mercury's rational approach. This aspect challenges both to integrate heart and mind.",
            relationshipTheme = "Head vs. Heart",
            strengths = listOf("Growth in communication", "Emotional learning", "Developing empathy", "Balancing perspectives"),
            challenges = listOf("Misunderstandings", "Emotional vs. logical conflicts", "Hurt feelings", "Communication gaps")
        ),
        "Moon-Mercury-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Mercury",
            aspect = "Opposition",
            interpretation = "Complementary emotional and mental approaches. The Moon person brings emotional depth to Mercury's ideas, while Mercury provides clarity to Moon's feelings. This polarity creates opportunities to balance intuition and logic.",
            relationshipTheme = "Intuition vs. Logic",
            strengths = listOf("Balancing perspectives", "Complementary strengths", "Learning from differences", "Broadening understanding"),
            challenges = listOf("Opposite approaches", "Communication challenges", "Different priorities", "Timing issues")
        )
    )
}