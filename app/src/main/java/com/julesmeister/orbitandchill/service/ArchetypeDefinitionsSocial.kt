package com.julesmeister.orbitandchill.service

/**
 * Social Archetype Definitions
 *
 * Archetypes related to social traits: luck, wealth, relationships,
 * communication, and social interaction patterns.
 */

val socialArchetypes: List<ArchetypeDefinition> = listOf(
    // LUCKY/WEALTH ARCHETYPES
    ArchetypeDefinition(
        name = "Lucky",
        category = ArchetypeCategory.BUSINESS,
        description = "Things just work out for you. Venus-Jupiter brings good fortune and opportunities, while Sun-Jupiter gives you natural luck in life.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("sun", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("jupiter", "neptune", listOf("conjunction", "trine"), weight = 2),
            ArchetypeAspectPattern("venus", "neptune", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "sagittarius" to "Sagittarius placements amplify your natural good fortune.",
            "pisces" to "Pisces placements bring you lucky timing and serendipity.",
            "leo" to "Leo placements attract lucky breaks through confidence.",
            "libra" to "Libra placements bring luck through social connections."
        )
    ),
    ArchetypeDefinition(
        name = "Rich Friends",
        category = ArchetypeCategory.SOCIAL,
        description = "You attract wealthy and successful people. Jupiter-Venus aspects bring influential friends and networking opportunities.",
        patterns = listOf(
            ArchetypeAspectPattern("jupiter", "venus", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("jupiter", "sun", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("venus", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "jupiter", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "libra" to "Libra placements help you network with influential people.",
            "aquarius" to "Aquarius placements connect you with successful unconventional friends.",
            "leo" to "Leo placements attract wealthy, high-status friends.",
            "taurus" to "Taurus placements bring you materially successful connections."
        )
    ),

    // SOCIAL/RELATIONSHIP ARCHETYPES
    ArchetypeDefinition(
        name = "Party Animal",
        category = ArchetypeCategory.SOCIAL,
        description = "You live for socializing and having fun. Venus-Jupiter makes you popular and generous, while Mars-Jupiter gives you endless energy for parties.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mars", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "jupiter", listOf("conjunction", "trine"), weight = 2),
            ArchetypeAspectPattern("venus", "mars", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "leo" to "Leo placements make you the life of every party.",
            "sagittarius" to "Sagittarius placements give you adventurous social energy.",
            "gemini" to "Gemini placements make you the social butterfly of every gathering.",
            "libra" to "Libra placements make you the charming host of social events."
        )
    ),
    ArchetypeDefinition(
        name = "Social Butterfly",
        category = ArchetypeCategory.SOCIAL,
        description = "You're naturally charming and everyone likes you. Venus-Jupiter gives you social grace, while Mercury-Jupiter makes you great at conversation.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mercury", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("venus", "sun", listOf("conjunction", "trine", "sextile"), weight = 2),
            ArchetypeAspectPattern("mercury", "venus", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "libra" to "Libra placements enhance your natural social charm.",
            "gemini" to "Gemini placements make you adapt easily to any social situation.",
            "leo" to "Leo placements make you magnetic and charismatic in crowds.",
            "sagittarius" to "Sagittarius placements make you friendly and approachable to all."
        )
    ),
    ArchetypeDefinition(
        name = "Drama Queen",
        category = ArchetypeCategory.CHALLENGING,
        description = "You need constant attention and create drama to get it. Sun aspects make you dramatic and crave the spotlight.",
        patterns = listOf(
            ArchetypeAspectPattern("sun", "uranus", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("sun", "jupiter", listOf("conjunction", "square"), weight = 3),
            ArchetypeAspectPattern("venus", "uranus", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mars", "uranus", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "leo" to "Leo placements amplify your need for dramatic attention and being center stage.",
            "scorpio" to "Scorpio placements make your drama more intense and emotional.",
            "aries" to "Aries placements make you impulsive in creating dramatic scenes.",
            "gemini" to "Gemini placements make you gossip and spread drama through words."
        )
    ),

    // POSITIVE SOCIAL ARCHETYPES
    ArchetypeDefinition(
        name = "Optimist",
        category = ArchetypeCategory.SOCIAL,
        description = "You're naturally positive and see the bright side of everything. Jupiter-Sun and Jupiter-Moon aspects give you an optimistic outlook that attracts people to you.",
        patterns = listOf(
            ArchetypeAspectPattern("jupiter", "sun", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("jupiter", "moon", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("jupiter", "venus", listOf("conjunction", "trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "sagittarius" to "Sagittarius placements amplify your natural optimism.",
            "pisces" to "Pisces placements add a hopeful, visionary quality to your outlook.",
            "leo" to "Leo placements make you optimistically confident in social situations.",
            "aries" to "Aries placements make you optimistically charge toward new opportunities."
        )
    ),
    ArchetypeDefinition(
        name = "Adventurer",
        category = ArchetypeCategory.SOCIAL,
        description = "You love adventure and exploring new places. Jupiter-Uranus gives you a restless spirit, while Mars-Jupiter makes you want to travel and experience the world.",
        patterns = listOf(
            ArchetypeAspectPattern("jupiter", "uranus", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mars", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("jupiter", "neptune", listOf("conjunction", "trine"), weight = 2),
            ArchetypeAspectPattern("sun", "uranus", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "sagittarius" to "Sagittarius placements fuel your desire for freedom and exploration.",
            "aries" to "Aries placements make you eager to start new adventures impulsively.",
            "aquarius" to "Aquarius placements make you seek unconventional adventures.",
            "gemini" to "Gemini placements make you adventurous in learning and communication."
        )
    ),

    // LOVE ARCHETYPES
    ArchetypeDefinition(
        name = "Heartbreaker",
        category = ArchetypeCategory.CHALLENGING,
        description = "You leave a trail of broken hearts. Venus-Uranus makes you unpredictable in love, while Mars-Venus makes you passionate but commitment-phobic.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "uranus", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("mars", "venus", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("venus", "neptune", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mars", "uranus", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "aquarius" to "Aquarius placements make you emotionally detached in relationships.",
            "aries" to "Aries placements make you impulsive about ending relationships.",
            "sagittarius" to "Sagittarius placements make you leave when feeling trapped.",
            "gemini" to "Gemini placements make you lose interest quickly in partners."
        )
    ),
    ArchetypeDefinition(
        name = "Romantic",
        category = ArchetypeCategory.CREATIVE,
        description = "You're a hopeless romantic who falls in love deeply. Venus-Jupiter makes you generous in love, while Venus-Neptune gives you idealistic romantic visions.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("venus", "neptune", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "venus", listOf("conjunction", "trine", "sextile"), weight = 2),
            ArchetypeAspectPattern("moon", "venus", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "libra" to "Libra placements make you seek ideal romantic partnerships.",
            "pisces" to "Pisces placements give you dreamy romantic fantasies.",
            "cancer" to "Cancer placements make you romantically nurturing and devoted.",
            "leo" to "Leo placements make you grand and passionate in expressing love."
        )
    )
)
