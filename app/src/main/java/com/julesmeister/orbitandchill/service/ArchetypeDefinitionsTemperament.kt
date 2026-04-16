package com.julesmeister.orbitandchill.service

/**
 * Personality Temperament Archetype Definitions
 *
 * Archetypes related to fundamental personality dimensions and temperaments:
 * core ways of being and experiencing the world.
 */

val temperamentArchetypes: List<ArchetypeDefinition> = listOf(
    ArchetypeDefinition(
        name = "Competitive",
        category = ArchetypeCategory.ATHLETIC,
        description = "You have a strong drive to win and assert yourself. Mars-Sun aspects give you competitive energy, while Mars-Jupiter amplifies your desire to be the best.",
        patterns = listOf(
            ArchetypeAspectPattern("mars", "sun", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mars", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mars", "pluto", listOf("conjunction", "trine"), weight = 3),
            ArchetypeAspectPattern("sun", "jupiter", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "aries" to "Aries placements intensify your competitive drive and need to win.",
            "leo" to "Leo placements make you competitive for recognition and status.",
            "scorpio" to "Scorpio placements give you intense, strategic competitive energy.",
            "capricorn" to "Capricorn placements make you competitively driven toward achievement."
        )
    ),
    ArchetypeDefinition(
        name = "Stoic",
        category = ArchetypeCategory.SPIRITUAL,
        description = "You have exceptional emotional control and steady resilience. Saturn-Moon harmonious aspects give you emotional discipline, while Saturn-Sun provides inner strength under pressure.",
        patterns = listOf(
            ArchetypeAspectPattern("saturn", "moon", listOf("trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("saturn", "sun", listOf("trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("saturn", "mercury", listOf("trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("moon", "sun", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "capricorn" to "Capricorn placements enhance your natural stoicism and self-control.",
            "taurus" to "Taurus placements give you steady, unshakeable emotional resilience.",
            "virgo" to "Virgo placements make you disciplined and composed under pressure.",
            "scorpio" to "Scorpio placements give you stoic strength through emotional depth."
        )
    ),
    ArchetypeDefinition(
        name = "Empath",
        category = ArchetypeCategory.HEALING,
        description = "You feel others' emotions deeply and have strong emotional sensitivity. Moon-Neptune aspects give you empathic abilities, while Venus-Neptune enhances your emotional connection to others.",
        patterns = listOf(
            ArchetypeAspectPattern("moon", "neptune", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("venus", "neptune", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("moon", "venus", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "neptune", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "pisces" to "Pisces placements amplify your natural empathic sensitivity.",
            "cancer" to "Cancer placements make you deeply attuned to others' emotions.",
            "scorpio" to "Scorpio placements give you intense emotional perception.",
            "libra" to "Libra placements enhance your ability to feel and understand others."
        )
    ),
    ArchetypeDefinition(
        name = "Creative",
        category = ArchetypeCategory.CREATIVE,
        description = "You're naturally imaginative and expressive. Venus-Neptune gives you artistic vision, while Venus-Uranus makes your creativity unique and original.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "neptune", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("venus", "uranus", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("sun", "neptune", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("moon", "neptune", listOf("conjunction", "trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "pisces" to "Pisces placements give you visionary creative imagination.",
            "leo" to "Leo placements make your creativity dramatic and expressive.",
            "aquarius" to "Aquarius placements give you innovative, unconventional creativity.",
            "libra" to "Libra placements enhance your aesthetic creative sense."
        )
    ),
    ArchetypeDefinition(
        name = "Intuitive",
        category = ArchetypeCategory.SPIRITUAL,
        description = "You have strong gut knowing and inner guidance. Neptune-Mercury aspects give you intuitive insight, while Neptune-Sun enhances your inner knowing and spiritual connection.",
        patterns = listOf(
            ArchetypeAspectPattern("neptune", "mercury", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("neptune", "sun", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("uranus", "mercury", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("moon", "neptune", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "pisces" to "Pisces placements enhance your natural intuitive abilities.",
            "scorpio" to "Scorpio placements give you deep, penetrating intuition.",
            "aquarius" to "Aquarius placements make your intuition innovative and futuristic.",
            "cancer" to "Cancer placements give you emotionally-guided intuitive knowing."
        )
    )
)
