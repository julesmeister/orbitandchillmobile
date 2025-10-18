package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Venus-Mars synastry aspects - Sexual chemistry and romantic passion
 */
object VenusMarsSynastry {
    val interpretations = mapOf(
        "Venus-Mars-Conjunction" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Mars",
            aspect = "Conjunction",
            interpretation = "Intense sexual and romantic magnetism. The Mars person is powerfully attracted to the Venus person's beauty and charm, while the Venus person finds the Mars person's assertiveness exciting and desirable. This classic attraction aspect creates strong physical chemistry and passionate desire.",
            relationshipTheme = "Sexual Magnetism",
            strengths = listOf("Strong physical attraction", "Sexual chemistry", "Passionate energy", "Romantic excitement"),
            challenges = listOf("Mars may be too aggressive", "Venus may feel objectified", "Lust vs. love confusion")
        ),
        "Venus-Mars-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Mars",
            aspect = "Opposition",
            interpretation = "Electric attraction of opposites. The polarity between masculine and feminine energies creates magnetic pull and sexual tension. While intensely attractive, this aspect can also create push-pull dynamics where pursuit and retreat become a pattern.",
            relationshipTheme = "Magnetic Polarity",
            strengths = listOf("Intense attraction", "Sexual excitement", "Dynamic energy", "Passionate connection"),
            challenges = listOf("Chase and retreat patterns", "Timing issues", "Different speeds", "Power plays")
        ),
        "Venus-Mars-Trine" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Mars",
            aspect = "Trine",
            interpretation = "Harmonious blend of romance and passion. Sexual and romantic energies flow naturally between you. The Mars person's desire perfectly matches the Venus person's receptivity, creating satisfying intimacy and mutual fulfillment. This aspect combines friendship with chemistry.",
            relationshipTheme = "Harmonious Passion",
            strengths = listOf("Natural chemistry", "Balanced give-and-take", "Sexual compatibility", "Romantic flow"),
            challenges = listOf("May lack drama some crave", "Can become routine without effort")
        ),
        "Venus-Mars-Square" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Mars",
            aspect = "Square",
            interpretation = "Friction creates heat - intense attraction with timing challenges. The Mars person's approach may feel too aggressive or poorly timed to the Venus person, while the Venus person's indirect approach may frustrate the Mars person. Despite difficulties, the sexual tension can be powerful.",
            relationshipTheme = "Passionate Friction",
            strengths = listOf("Strong sexual tension", "Never boring", "Growth potential", "Passionate intensity"),
            challenges = listOf("Timing mismatches", "Hurt feelings", "Sexual frustration", "Aggression vs. receptivity conflicts")
        ),
        "Venus-Mars-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Mars",
            aspect = "Sextile",
            interpretation = "Gentle romantic and sexual compatibility. The Mars person's desire complements the Venus person's affection when actively engaged. This aspect creates growing chemistry, playful romance, and comfortable passion.",
            relationshipTheme = "Playful Romance",
            strengths = listOf("Growing chemistry", "Playful romance", "Comfortable passion", "Mutual attraction"),
            challenges = listOf("Requires active engagement", "May be too casual")
        )
    )
}