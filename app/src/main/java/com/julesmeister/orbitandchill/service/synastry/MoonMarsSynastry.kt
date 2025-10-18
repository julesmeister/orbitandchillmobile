package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Moon-Mars synastry aspects - Emotional desire and passionate chemistry
 */
object MoonMarsSynastry {
    val interpretations = mapOf(
        "Moon-Mars-Conjunction" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Mars",
            aspect = "Conjunction",
            interpretation = "Intense emotional and physical connection. The Mars person stirs up the Moon person's emotions and desires, while the Moon person triggers the Mars person's protective and passionate instincts. This aspect creates strong domestic and sexual chemistry, though it can also lead to emotional volatility.",
            relationshipTheme = "Passionate Emotions",
            strengths = listOf("Strong chemistry", "Passionate connection", "Protective instincts", "Domestic energy", "Sexual attraction"),
            challenges = listOf("Emotional reactivity", "Arguments", "Mars can hurt Moon's feelings", "Volatility")
        ),
        "Moon-Mars-Trine" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Mars",
            aspect = "Trine",
            interpretation = "Harmonious blend of emotion and desire. The Mars person energizes the Moon person without overwhelming them, while the Moon person soothes and nurtures Mars. This aspect creates comfortable domestic life, sexual compatibility, and mutual support.",
            relationshipTheme = "Comfortable Passion",
            strengths = listOf("Sexual harmony", "Emotional support", "Domestic compatibility", "Mutual care", "Balanced energy"),
            challenges = listOf("May lack excitement", "Can be too comfortable")
        ),
        "Moon-Mars-Square" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Mars",
            aspect = "Square",
            interpretation = "Emotional friction and sexual tension. The Mars person may be too aggressive or insensitive for the Moon person, while the Moon person's emotional reactions can frustrate Mars. Despite challenges, this aspect creates passionate intensity and opportunities to learn emotional intelligence.",
            relationshipTheme = "Emotional Volatility",
            strengths = listOf("Passionate intensity", "Sexual attraction", "Growth opportunity", "Never dull"),
            challenges = listOf("Hurt feelings", "Anger", "Emotional battles", "Insensitivity", "Reactive fights")
        ),
        "Moon-Mars-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Mars",
            aspect = "Opposition",
            interpretation = "Polarized emotional and physical energies. The Moon person seeks emotional security while Mars person pushes for action, creating dynamic tension. This aspect can manifest as strong attraction but requires balancing nurturing needs with passionate desires.",
            relationshipTheme = "Emotional Polarity",
            strengths = listOf("Magnetic attraction", "Balancing forces", "Sexual tension", "Complementary"),
            challenges = listOf("Opposing needs", "Timing issues", "Emotional vs. physical focus", "Conflict")
        ),
        "Moon-Mars-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Mars",
            aspect = "Sextile",
            interpretation = "Compatible emotional and physical energies. The Mars person gently energizes the Moon person, while the Moon person provides emotional warmth to Mars. This aspect creates growing chemistry and comfortable domestic collaboration.",
            relationshipTheme = "Growing Chemistry",
            strengths = listOf("Comfortable chemistry", "Emotional warmth", "Domestic harmony", "Growing passion"),
            challenges = listOf("Requires active engagement", "May be too comfortable")
        )
    )
}