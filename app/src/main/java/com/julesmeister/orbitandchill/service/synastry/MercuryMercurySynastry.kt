package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Mercury-Mercury synastry aspects - Mental connection and communication compatibility
 */
object MercuryMercurySynastry {
    val interpretations = mapOf(
        "Mercury-Mercury-Conjunction" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Mercury",
            aspect = "Conjunction",
            interpretation = "Mental wavelength synchronization - you think alike and communication flows easily. You understand each other's thought processes, finish each other's sentences, and share similar ways of processing information. Great for friendship, collaboration, and intellectual partnership.",
            relationshipTheme = "Mental Compatibility",
            strengths = listOf("Easy communication", "Shared interests", "Understanding", "Intellectual connection"),
            challenges = listOf("May reinforce each other's biases", "Echo chamber risk", "Lack of mental challenge")
        ),
        "Mercury-Mercury-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Mercury",
            aspect = "Sextile",
            interpretation = "Compatible thinking styles and communication. You understand each other easily and enjoy exchanging ideas. This aspect creates pleasant conversations, shared intellectual interests, and collaborative problem-solving.",
            relationshipTheme = "Mental Harmony",
            strengths = listOf("Pleasant communication", "Shared interests", "Easy understanding", "Collaborative thinking"),
            challenges = listOf("May lack challenge", "Can be too comfortable")
        ),
        "Mercury-Mercury-Trine" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Mercury",
            aspect = "Trine",
            interpretation = "Flowing mental connection and effortless communication. Your minds work in complementary ways, creating easy conversations and natural intellectual rapport. This aspect is excellent for teaching, learning, and sharing ideas together.",
            relationshipTheme = "Effortless Communication",
            strengths = listOf("Easy conversation", "Mental flow", "Shared understanding", "Intellectual rapport"),
            challenges = listOf("May avoid intellectual challenge", "Can be too easy")
        ),
        "Mercury-Mercury-Square" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Mercury",
            aspect = "Square",
            interpretation = "Friction in communication and thinking styles. You may misunderstand each other or process information differently, creating mental tension. Despite challenges, this aspect forces both to expand thinking and develop better communication skills.",
            relationshipTheme = "Mental Challenge",
            strengths = listOf("Growth in communication", "Expanding perspectives", "Mental stimulation", "Learning from differences"),
            challenges = listOf("Misunderstandings", "Different thinking styles", "Communication gaps", "Frustration")
        ),
        "Mercury-Mercury-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Mercury",
            aspect = "Opposition",
            interpretation = "Complementary mental approaches creating polarity. You think from opposite perspectives, which can create both insight and misunderstanding. This aspect teaches balanced thinking through integrating different viewpoints.",
            relationshipTheme = "Opposite Minds",
            strengths = listOf("Complementary perspectives", "Balanced thinking", "Learning from differences", "Broadening views"),
            challenges = listOf("Opposite viewpoints", "Communication challenges", "Misunderstandings", "Debates")
        )
    )
}