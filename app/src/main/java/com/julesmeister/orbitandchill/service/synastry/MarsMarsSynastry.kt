package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Mars-Mars synastry aspects - Energy dynamics, competition, and action styles
 */
object MarsMarsSynastry {
    val interpretations = mapOf(
        "Mars-Mars-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Mars",
            aspect = "Conjunction",
            interpretation = "Powerful energy connection - you motivate each other to take action. When aligned, you accomplish great things together. When in conflict, battles can be fierce. This aspect works best when you're working toward shared goals rather than competing with each other.",
            relationshipTheme = "Dynamic Energy",
            strengths = listOf("Mutual motivation", "Shared drive", "Energizing connection", "Accomplishment together"),
            challenges = listOf("Competitive battles", "Anger escalation", "Power struggles", "Aggressive conflicts")
        ),
        "Mars-Mars-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Mars",
            aspect = "Sextile",
            interpretation = "Compatible drive and action styles. You motivate each other without competition, supporting each other's goals and initiatives. This aspect creates productive collaboration, mutual respect for each other's energy, and healthy sexual chemistry.",
            relationshipTheme = "Compatible Drive",
            strengths = listOf("Mutual motivation", "Productive collaboration", "Respect for action styles", "Sexual compatibility"),
            challenges = listOf("May lack challenge", "Can be too comfortable")
        ),
        "Mars-Mars-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Mars",
            aspect = "Trine",
            interpretation = "Harmonious energy and drive. Your ways of taking action and pursuing desires complement each other naturally. This aspect creates easy collaboration, mutual encouragement, and flowing sexual energy without competition or conflict.",
            relationshipTheme = "Harmonious Action",
            strengths = listOf("Easy collaboration", "Natural teamwork", "Sexual harmony", "Mutual encouragement"),
            challenges = listOf("May lack productive tension", "Can become complacent")
        ),
        "Mars-Mars-Square" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Mars",
            aspect = "Square",
            interpretation = "Friction in action styles and desires. You may compete, clash, or trigger each other's anger. Different approaches to pursuing goals create conflict but also passionate intensity and opportunities to develop strength through challenge.",
            relationshipTheme = "Competitive Fire",
            strengths = listOf("Passionate intensity", "Growth through challenge", "Develops strength", "Never boring"),
            challenges = listOf("Competition", "Anger clashes", "Fighting", "Aggressive conflicts", "Power struggles")
        ),
        "Mars-Mars-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Mars",
            aspect = "Opposition",
            interpretation = "Polarized drives creating dynamic tension. You approach action and desire from opposite angles, which can manifest as attraction or conflict. This aspect requires conscious cooperation to channel opposing energies productively rather than combatively.",
            relationshipTheme = "Opposing Forces",
            strengths = listOf("Dynamic tension", "Complementary strengths", "Balancing forces", "Passionate intensity"),
            challenges = listOf("Power struggles", "Opposing goals", "Conflicts", "Competitive battles")
        )
    )
}