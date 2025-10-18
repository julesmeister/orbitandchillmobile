package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Venus-Venus synastry aspects - Shared values and aesthetic compatibility
 */
object VenusVenusSynastry {
    val interpretations = mapOf(
        "Venus-Venus-Conjunction" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Venus",
            aspect = "Conjunction",
            interpretation = "Shared values, aesthetics, and ways of loving. You appreciate the same things, enjoy similar pleasures, and express affection in compatible ways. This aspect creates natural harmony in relationships, shared tastes, and mutual appreciation for beauty and pleasure.",
            relationshipTheme = "Shared Values",
            strengths = listOf("Similar tastes", "Compatible love languages", "Shared aesthetics", "Mutual appreciation"),
            challenges = listOf("May lack variety", "Can be too similar", "Limited growth through difference")
        ),
        "Venus-Venus-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Venus",
            aspect = "Sextile",
            interpretation = "Harmonious values and affection styles. You enjoy each other's company, share compatible tastes, and appreciate similar things. This aspect brings ease in romance, pleasant social interactions, and mutual enjoyment of beauty and culture.",
            relationshipTheme = "Compatible Pleasures",
            strengths = listOf("Pleasant companionship", "Shared enjoyment", "Cultural compatibility", "Easy affection"),
            challenges = listOf("May be too comfortable", "Can lack passion")
        ),
        "Venus-Venus-Trine" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Venus",
            aspect = "Trine",
            interpretation = "Flowing harmony in love, values, and aesthetics. Your ways of giving and receiving affection complement each other beautifully. This aspect creates graceful romance, shared appreciation for beauty, and natural compatibility in relationships.",
            relationshipTheme = "Graceful Love",
            strengths = listOf("Romantic harmony", "Shared values", "Aesthetic compatibility", "Natural affection"),
            challenges = listOf("May avoid conflict", "Can be too harmonious", "Lack of growth tension")
        ),
        "Venus-Venus-Square" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Venus",
            aspect = "Square",
            interpretation = "Friction in values and affection styles. What one finds beautiful or valuable may clash with the other's tastes. Different love languages and relationship expectations create challenges that force both to expand their understanding of love and beauty.",
            relationshipTheme = "Value Conflicts",
            strengths = listOf("Growth in appreciation", "Expanding tastes", "Learning different love styles", "Deepening through difference"),
            challenges = listOf("Different values", "Clashing tastes", "Incompatible love languages", "Relationship expectations differ")
        ),
        "Venus-Venus-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Venus",
            aspect = "Opposition",
            interpretation = "Complementary approaches to love and beauty. You appreciate opposite qualities, which creates both attraction and the need for compromise. This aspect teaches balance in relationships through integrating different value systems and aesthetic preferences.",
            relationshipTheme = "Complementary Values",
            strengths = listOf("Balancing perspectives", "Learning from differences", "Complementary tastes", "Broadening appreciation"),
            challenges = listOf("Opposite values", "Different relationship needs", "Compromises required", "Clashing aesthetics")
        )
    )
}