package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Sun-Moon synastry aspects - Core compatibility and emotional-identity integration
 */
object SunMoonSynastry {
    val interpretations = mapOf(
        "Sun-Moon-Conjunction" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Moon",
            aspect = "Conjunction",
            interpretation = "A deeply nurturing and supportive connection. The Sun person energizes and validates the Moon person's emotional nature, while the Moon person intuitively understands and reflects the Sun person's identity. This aspect creates a natural sense of 'home' together, where both feel seen and accepted.",
            relationshipTheme = "Soul Recognition",
            strengths = listOf("Mutual understanding", "Emotional safety", "Natural compatibility", "Supportive dynamic"),
            challenges = listOf("Moon person may feel overshadowed", "Sun person may take Moon's support for granted")
        ),
        "Sun-Moon-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Moon",
            aspect = "Opposition",
            interpretation = "A magnetic attraction with complementary energies. You see each other as 'the other half' - what one lacks, the other provides. The Sun person brings conscious direction to the Moon person's instincts, while the Moon person adds emotional depth to the Sun person's purpose. This polarity can create both fascination and friction.",
            relationshipTheme = "Complementary Attraction",
            strengths = listOf("Strong initial attraction", "Balancing energies", "Learning from differences", "Passionate connection"),
            challenges = listOf("Conflicting needs for attention vs. nurturing", "Emotional misunderstandings", "Power struggles")
        ),
        "Sun-Moon-Trine" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Moon",
            aspect = "Trine",
            interpretation = "Effortless emotional harmony and mutual support. You 'get' each other on a fundamental level. The Sun person naturally uplifts the Moon person's spirits, while the Moon person provides genuine emotional nourishment. This aspect creates a relationship that feels easy, comfortable, and sustainable over time.",
            relationshipTheme = "Natural Harmony",
            strengths = listOf("Easy communication", "Emotional flow", "Mutual encouragement", "Long-term compatibility"),
            challenges = listOf("May lack excitement if other aspects aren't present", "Risk of taking each other for granted")
        ),
        "Sun-Moon-Square" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Moon",
            aspect = "Square",
            interpretation = "Dynamic tension between ego and emotions. The Sun person's way of expressing identity may inadvertently hurt the Moon person's feelings, while the Moon person's emotional reactions can feel draining to the Sun person. This aspect requires conscious effort to understand each other's different needs and communication styles.",
            relationshipTheme = "Growth Through Friction",
            strengths = listOf("Passionate connection", "Opportunities for growth", "Neither boring", "Can strengthen through conflict resolution"),
            challenges = listOf("Frequent misunderstandings", "Hurt feelings", "Ego clashes", "Emotional exhaustion")
        ),
        "Sun-Moon-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Moon",
            aspect = "Sextile",
            interpretation = "Harmonious flow between identity and emotions when you actively engage. The Sun person helps the Moon person feel confident and valued, while the Moon person offers emotional support to the Sun person. This aspect creates comfortable compatibility that grows stronger with conscious effort.",
            relationshipTheme = "Growing Harmony",
            strengths = listOf("Supportive dynamic", "Emotional understanding", "Comfortable compatibility", "Mutual respect"),
            challenges = listOf("Requires active engagement", "Can be too comfortable without growth")
        )
    )
}