package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Sun-Mars synastry aspects - Will, action, and dynamic energy exchange
 */
object SunMarsSynastry {
    val interpretations = mapOf(
        "Sun-Mars-Conjunction" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Mars",
            aspect = "Conjunction",
            interpretation = "Powerful energizing connection. The Mars person activates the Sun person's vitality and confidence, while the Sun person gives the Mars person clear direction for their drive. This aspect creates dynamic attraction and mutual motivation, though it can also trigger competitive battles if egos clash.",
            relationshipTheme = "Dynamic Drive",
            strengths = listOf("Energizing", "Motivation", "Action-oriented", "Confidence boost", "Sexual attraction"),
            challenges = listOf("Ego battles", "Competitiveness", "Aggression", "Impatience with each other")
        ),
        "Sun-Mars-Trine" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Mars",
            aspect = "Trine",
            interpretation = "Natural synergy between will and action. The Mars person energizes the Sun person without conflict, while the Sun person directs the Mars person's drive purposefully. This aspect creates easy accomplishment together, mutual encouragement, and healthy sexual energy.",
            relationshipTheme = "Harmonious Action",
            strengths = listOf("Easy collaboration", "Mutual respect", "Energizing", "Shared victories", "Sexual compatibility"),
            challenges = listOf("May lack productive tension", "Can become too comfortable")
        ),
        "Sun-Mars-Square" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Mars",
            aspect = "Square",
            interpretation = "Friction creates heat and intensity. The Mars person may trigger the Sun person's ego or feel criticized by them, while the Sun person may find Mars too aggressive or impulsive. Despite conflicts, this aspect creates passionate attraction and forces both to develop strength through challenges.",
            relationshipTheme = "Combative Passion",
            strengths = listOf("Passionate intensity", "Growth through conflict", "Never boring", "Sexual tension"),
            challenges = listOf("Frequent arguments", "Ego clashes", "Aggression", "Impatience", "Anger")
        ),
        "Sun-Mars-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Mars",
            aspect = "Opposition",
            interpretation = "Polarized energies creating attraction and conflict. You may alternate between being motivated by each other and butting heads. The Sun person feels challenged by Mars, while the Mars person feels either energized or frustrated by Sun. This aspect requires conscious cooperation.",
            relationshipTheme = "Polarized Energy",
            strengths = listOf("Magnetic attraction", "Complementary strengths", "Energizing", "Balancing forces"),
            challenges = listOf("Power struggles", "Opposing agendas", "Timing conflicts", "Competitive battles")
        ),
        "Sun-Mars-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Mars",
            aspect = "Sextile",
            interpretation = "Productive energy flow with mutual encouragement. The Mars person motivates the Sun person to take action, while the Sun person helps Mars focus their drive. This aspect creates healthy competition, shared accomplishments, and growing chemistry.",
            relationshipTheme = "Productive Energy",
            strengths = listOf("Mutual motivation", "Healthy competition", "Growing attraction", "Accomplishment together"),
            challenges = listOf("Requires active engagement", "May be too casual")
        )
    )
}