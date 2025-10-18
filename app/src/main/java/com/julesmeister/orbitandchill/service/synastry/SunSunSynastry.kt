package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Sun-Sun synastry aspects - Identity resonance and ego dynamics
 */
object SunSunSynastry {
    val interpretations = mapOf(
        "Sun-Sun-Conjunction" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Sun",
            aspect = "Conjunction",
            interpretation = "Powerful identity resonance - you understand each other's core essence naturally. Sharing the same Sun sign (or very close degrees) creates instant recognition and similar life purposes. This aspect brings mutual understanding of goals and values, though it can also create competition if egos clash.",
            relationshipTheme = "Identity Twin",
            strengths = listOf("Mutual understanding", "Shared values", "Similar life paths", "Natural compatibility", "Recognition"),
            challenges = listOf("Ego competition", "Too similar", "Lack of balance", "No contrast", "May reinforce blind spots")
        ),
        "Sun-Sun-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Sun",
            aspect = "Sextile",
            interpretation = "Harmonious identity support and compatible life purposes. Your core values and goals align well without being identical, creating mutual support and encouragement. This aspect brings comfortable compatibility that grows with conscious effort.",
            relationshipTheme = "Compatible Goals",
            strengths = listOf("Mutual support", "Compatible values", "Encouragement", "Comfortable together", "Shared purpose"),
            challenges = listOf("Requires active engagement", "May be too comfortable", "Can lack excitement")
        ),
        "Sun-Sun-Trine" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Sun",
            aspect = "Trine",
            interpretation = "Effortless harmony in identity and purpose. Your life paths flow together naturally, creating easy mutual support and shared direction. This aspect brings comfortable companionship, shared values, and natural respect for each other's individuality.",
            relationshipTheme = "Natural Harmony",
            strengths = listOf("Easy compatibility", "Natural respect", "Shared direction", "Mutual support", "Comfortable together"),
            challenges = listOf("May lack growth tension", "Can be too easy", "Risk of taking for granted")
        ),
        "Sun-Sun-Square" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Sun",
            aspect = "Square",
            interpretation = "Friction between different approaches to life and identity. Your core values and life purposes clash, creating challenges but also opportunities for growth. This aspect requires conscious effort to respect different paths and can create competitive ego battles or mutual growth.",
            relationshipTheme = "Growth Through Friction",
            strengths = listOf("Growth opportunity", "Learning from differences", "Building character", "Developing flexibility", "Never boring"),
            challenges = listOf("Ego clashes", "Different values", "Competing priorities", "Frustration", "Power struggles")
        ),
        "Sun-Sun-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Sun",
            aspect = "Opposition",
            interpretation = "Complementary but opposite approaches to life. You see each other as 'the other half' - what one emphasizes, the other balances. This aspect creates attraction through contrast, mutual fascination, and the need to integrate opposite qualities.",
            relationshipTheme = "Complementary Opposites",
            strengths = listOf("Complementary strengths", "Balancing each other", "Learning from contrast", "Mutual fascination", "Wholeness together"),
            challenges = listOf("Opposite priorities", "Conflicting goals", "Ego battles", "Need for compromise", "Polarization")
        )
    )
}