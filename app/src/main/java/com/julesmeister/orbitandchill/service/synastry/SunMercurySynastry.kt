package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Sun-Mercury synastry aspects - Mental illumination and communication of identity
 */
object SunMercurySynastry {
    val interpretations = mapOf(
        "Sun-Mercury-Conjunction" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Mercury",
            aspect = "Conjunction",
            interpretation = "Mental illumination and clear communication of identity. The Mercury person understands and articulates the Sun person's core essence, while the Sun person gives purpose to Mercury's ideas. This aspect creates excellent communication about important matters and intellectual respect.",
            relationshipTheme = "Intellectual Recognition",
            strengths = listOf("Clear communication", "Mutual understanding", "Intellectual respect", "Articulating identity", "Mental connection"),
            challenges = listOf("Mercury may rationalize Sun's being", "Sun may overshadow Mercury's ideas", "Too much talking about self")
        ),
        "Sun-Mercury-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Mercury",
            aspect = "Sextile",
            interpretation = "Harmonious communication and intellectual stimulation. The Mercury person enjoys discussing ideas with the Sun person, while the Sun person feels intellectually appreciated. This aspect creates pleasant conversations and mental rapport.",
            relationshipTheme = "Pleasant Communication",
            strengths = listOf("Easy conversations", "Intellectual stimulation", "Mental harmony", "Shared interests"),
            challenges = listOf("May be superficial", "Requires active engagement")
        ),
        "Sun-Mercury-Trine" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Mercury",
            aspect = "Trine",
            interpretation = "Flowing intellectual connection and effortless communication. The Mercury person naturally understands how the Sun person thinks and communicates it clearly, while the Sun person trusts Mercury's perception. This aspect creates easy mental rapport and productive discussions.",
            relationshipTheme = "Mental Flow",
            strengths = listOf("Effortless communication", "Intellectual rapport", "Clear understanding", "Productive discussions"),
            challenges = listOf("May lack depth", "Can be too easy")
        ),
        "Sun-Mercury-Square" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Mercury",
            aspect = "Square",
            interpretation = "Friction in communication about identity. The Mercury person may misunderstand or misrepresent the Sun person, while the Sun person feels incorrectly perceived. Despite challenges, this aspect forces clearer self-expression and better listening.",
            relationshipTheme = "Communication Challenge",
            strengths = listOf("Growth in communication", "Learning to express clearly", "Developing listening skills"),
            challenges = listOf("Misunderstandings", "Feeling misrepresented", "Communication gaps", "Frustration")
        ),
        "Sun-Mercury-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Mercury",
            aspect = "Opposition",
            interpretation = "Complementary perspectives creating dialogue. The Mercury person sees the Sun person from an opposite viewpoint, offering alternative perspectives, while the Sun person challenges Mercury's ideas. This aspect creates dynamic intellectual exchange.",
            relationshipTheme = "Intellectual Dialogue",
            strengths = listOf("Dynamic exchange", "Different perspectives", "Intellectual stimulation", "Balanced communication"),
            challenges = listOf("Opposite viewpoints", "Communication tension", "Debates")
        )
    )
}