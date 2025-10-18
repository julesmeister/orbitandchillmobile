package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Mercury-Mars synastry aspects - Mental sparring and communication dynamics
 */
object MercuryMarsSynastry {
    val interpretations = mapOf(
        "Mercury-Mars-Conjunction" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Mars",
            aspect = "Conjunction",
            interpretation = "Direct, energized communication. The Mars person activates Mercury's mind and challenges their ideas, while the Mercury person gives Mars intellectual stimulation. This aspect creates lively debates, quick wit, and mental excitement, though conversations can turn combative.",
            relationshipTheme = "Mental Sparring",
            strengths = listOf("Stimulating talks", "Quick wit", "Mental energy", "Lively debates", "Intellectual passion"),
            challenges = listOf("Arguments", "Harsh words", "Impatience", "Mental aggression", "Cutting remarks")
        ),
        "Mercury-Mars-Square" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Mars",
            aspect = "Square",
            interpretation = "Friction in communication styles. The Mars person may be too blunt or aggressive for Mercury, while Mercury's words can trigger Mars's anger. Despite challenges, this aspect creates passionate intellectual exchange and forces both to develop communication skills.",
            relationshipTheme = "Communication Friction",
            strengths = listOf("Passionate debates", "Mental challenge", "Growth in communication", "Never boring"),
            challenges = listOf("Arguments", "Misunderstandings", "Harsh words", "Impatience", "Verbal fights")
        ),
        "Mercury-Mars-Trine" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Mars",
            aspect = "Trine",
            interpretation = "Harmonious mental energy and decisive communication. The Mars person energizes Mercury's thoughts without aggression, while Mercury gives Mars clear articulation. This aspect creates productive discussions, quick decision-making, and intellectual teamwork.",
            relationshipTheme = "Productive Communication",
            strengths = listOf("Clear communication", "Quick decisions", "Mental teamwork", "Energizing discussions"),
            challenges = listOf("May lack depth", "Can be too quick")
        ),
        "Mercury-Mars-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Mars",
            aspect = "Opposition",
            interpretation = "Polarized thinking and action styles. The Mercury person wants to talk while the Mars person wants to act, creating dynamic tension. This aspect teaches balance between thought and action through complementary approaches.",
            relationshipTheme = "Thought vs. Action",
            strengths = listOf("Complementary strengths", "Balanced approach", "Learning from differences", "Dynamic exchange"),
            challenges = listOf("Opposing approaches", "Frustration", "Timing conflicts", "Verbal battles")
        ),
        "Mercury-Mars-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Mars",
            aspect = "Sextile",
            interpretation = "Compatible mental energy and communication. The Mars person motivates Mercury to express ideas, while Mercury helps Mars communicate effectively. This aspect creates productive collaboration and energizing conversations.",
            relationshipTheme = "Energizing Communication",
            strengths = listOf("Productive talks", "Mental motivation", "Effective communication", "Collaboration"),
            challenges = listOf("Requires active engagement", "May be too casual")
        )
    )
}