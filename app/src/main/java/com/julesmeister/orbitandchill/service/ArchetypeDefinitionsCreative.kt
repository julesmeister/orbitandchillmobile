package com.julesmeister.orbitandchill.service

/**
 * Creative and Intellectual Archetype Definitions
 *
 * Archetypes related to creativity, intellect, healing, and career-specific traits.
 */

val creativeArchetypes: List<ArchetypeDefinition> = listOf(
    // CREATIVE ARCHETYPES
    ArchetypeDefinition(
        name = "Artist",
        category = ArchetypeCategory.CREATIVE,
        description = "You're naturally creative and artistic. Venus-Neptune gives you artistic vision, while Venus-Uranus makes your style unique and original.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "neptune", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("venus", "uranus", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "venus", listOf("conjunction", "trine"), weight = 2),
            ArchetypeAspectPattern("moon", "venus", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "pisces" to "Pisces placements give you visionary artistic abilities.",
            "taurus" to "Taurus placements enhance your aesthetic sense.",
            "libra" to "Libra placements give you refined artistic taste.",
            "leo" to "Leo placements make you dramatic and expressive in your art."
        )
    ),

    // INTELLECTUAL ARCHETYPES
    ArchetypeDefinition(
        name = "Genius",
        category = ArchetypeCategory.INTELLECTUAL,
        description = "You're exceptionally intelligent and innovative. Mercury-Uranus gives you brilliant ideas, while Mercury-Jupiter expands your mental capabilities.",
        patterns = listOf(
            ArchetypeAspectPattern("mercury", "uranus", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mercury", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("sun", "mercury", listOf("conjunction", "trine"), weight = 2),
            ArchetypeAspectPattern("mercury", "neptune", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "aquarius" to "Aquarius placements give you innovative thinking.",
            "gemini" to "Gemini placements make your mind exceptionally quick.",
            "virgo" to "Virgo placements give you analytical genius.",
            "sagittarius" to "Sagittarius placements give you philosophical intelligence."
        )
    ),
    ArchetypeDefinition(
        name = "Detective",
        category = ArchetypeCategory.INTELLECTUAL,
        description = "You're naturally curious and love solving mysteries. Mercury-Pluto gives you deep insight, and you always find hidden meanings in everything.",
        patterns = listOf(
            ArchetypeAspectPattern("mercury", "pluto", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mercury", "pluto", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mercury", "saturn", listOf("conjunction", "trine"), weight = 2),
            ArchetypeAspectPattern("mercury", "uranus", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "scorpio" to "Scorpio placements enhance your investigative skills.",
            "virgo" to "Virgo placements make you detail-oriented in analysis.",
            "gemini" to "Gemini placements make you skilled at gathering information.",
            "capricorn" to "Capricorn placements make you persistent in solving cases."
        )
    ),
    ArchetypeDefinition(
        name = "Teacher",
        category = ArchetypeCategory.INTELLECTUAL,
        description = "You're naturally gifted at teaching and mentoring. Mercury-Jupiter gives you the ability to explain complex ideas simply and inspire others to learn.",
        patterns = listOf(
            ArchetypeAspectPattern("mercury", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("jupiter", "saturn", listOf("trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("mercury", "saturn", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "sagittarius" to "Sagittarius placements give you a natural talent for inspiring others.",
            "virgo" to "Virgo placements make you excellent at breaking down complex topics.",
            "gemini" to "Gemini placements make you versatile in teaching various subjects.",
            "leo" to "Leo placements make you a charismatic and dramatic educator."
        )
    ),

    // CAREER-SPECIFIC ARCHETYPES
    ArchetypeDefinition(
        name = "Soldier",
        category = ArchetypeCategory.LEADERSHIP,
        description = "You're naturally suited for military or police work. Sun-Mars-Saturn gives you disciplined action and the ability to follow orders while being tough.",
        patterns = listOf(
            ArchetypeAspectPattern("mars", "saturn", listOf("conjunction"), weight = 4),
            ArchetypeAspectPattern("sun", "mars", listOf("conjunction"), weight = 4),
            ArchetypeAspectPattern("sun", "saturn", listOf("conjunction", "square"), weight = 3),
            ArchetypeAspectPattern("mars", "pluto", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "aries" to "Aries placements give you natural warrior energy.",
            "capricorn" to "Capricorn placements make you disciplined and strategic.",
            "scorpio" to "Scorpio placements give you tactical and intense focus.",
            "leo" to "Leo placements make you a natural leader in command."
        )
    ),
    ArchetypeDefinition(
        name = "Spy",
        category = ArchetypeCategory.INTELLECTUAL,
        description = "You're naturally secretive and good at gathering intelligence. Mars-Uranus and Mercury-Pluto give you the skills for covert operations.",
        patterns = listOf(
            ArchetypeAspectPattern("mars", "uranus", listOf("conjunction", "square"), weight = 4),
            ArchetypeAspectPattern("mercury", "pluto", listOf("conjunction", "square"), weight = 4),
            ArchetypeAspectPattern("mars", "pluto", listOf("conjunction", "square"), weight = 3),
            ArchetypeAspectPattern("sun", "pluto", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "scorpio" to "Scorpio placements enhance your secrecy skills.",
            "gemini" to "Gemini placements make you adapt quickly to cover stories.",
            "aquarius" to "Aquarius placements give you unconventional espionage tactics.",
            "virgo" to "Virgo placements make you detail-oriented in intelligence work."
        )
    ),

    // HEALING ARCHETYPES
    ArchetypeDefinition(
        name = "Healer",
        category = ArchetypeCategory.HEALING,
        description = "You have natural healing abilities and want to help others. Chiron aspects give you deep understanding of pain and how to transform it into wisdom.",
        patterns = listOf(
            ArchetypeAspectPattern("chiron", "sun", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("chiron", "moon", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("chiron", "venus", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("chiron", "jupiter", listOf("conjunction", "trine"), weight = 3)
        ),
        signSpecificDescriptions = mapOf(
            "pisces" to "Pisces placements give you deep empathy for others' suffering.",
            "cancer" to "Cancer placements make you nurturing and protective in healing.",
            "virgo" to "Virgo placements make you skilled at practical healing methods.",
            "scorpio" to "Scorpio placements give you transformative healing power."
        )
    ),
    ArchetypeDefinition(
        name = "Peacemaker",
        category = ArchetypeCategory.HEALING,
        description = "You naturally mediate conflicts and bring people together. Venus-Jupiter and Venus-Saturn harmonious aspects give you diplomatic skills.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "jupiter", listOf("trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("venus", "saturn", listOf("trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("venus", "neptune", listOf("trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("mercury", "venus", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "libra" to "Libra placements enhance your natural diplomatic abilities.",
            "pisces" to "Pisces placements give you deep empathy in conflicts.",
            "cancer" to "Cancer placements make you emotionally attuned to peace-making.",
            "taurus" to "Taurus placements make you patient and steady in mediation."
        )
    ),

    // WORK/ACHIEVEMENT ARCHETYPES
    ArchetypeDefinition(
        name = "Workaholic",
        category = ArchetypeCategory.BUSINESS,
        description = "You're obsessed with work and achievement. Sun-Saturn makes you prove yourself through constant work, while Mars-Saturn gives you endless endurance.",
        patterns = listOf(
            ArchetypeAspectPattern("sun", "saturn", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("mars", "saturn", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "pluto", listOf("conjunction", "trine"), weight = 2),
            ArchetypeAspectPattern("mercury", "saturn", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "capricorn" to "Capricorn placements intensify your drive for professional success.",
            "virgo" to "Virgo placements make you perfectionistic about your work.",
            "aries" to "Aries placements make you competitively driven to work harder.",
            "scorpio" to "Scorpio placements make you obsessively focused on work goals."
        )
    ),
    ArchetypeDefinition(
        name = "Overachiever",
        category = ArchetypeCategory.LEADERSHIP,
        description = "You're driven to be the best at everything. Sun-Jupiter gives you big ambitions, while Sun-Saturn makes you work harder than anyone else to prove your worth.",
        patterns = listOf(
            ArchetypeAspectPattern("sun", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("sun", "saturn", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("mars", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "pluto", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "capricorn" to "Capricorn placements intensify your drive for achievement.",
            "aries" to "Aries placements make you competitive about being the best.",
            "leo" to "Leo placements make you ambitious for recognition and status.",
            "sagittarius" to "Sagittarius placements drive you to achieve big goals."
        )
    ),

    // VISIONARY/INTUITIVE ARCHETYPES
    ArchetypeDefinition(
        name = "Visionary",
        category = ArchetypeCategory.SPIRITUAL,
        description = "You have a natural ability to see future possibilities and trends. Jupiter-Neptune gives you prophetic insight, while Uranus aspects provide innovative vision beyond the present.",
        patterns = listOf(
            ArchetypeAspectPattern("jupiter", "neptune", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("sun", "neptune", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("mercury", "uranus", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("moon", "neptune", listOf("conjunction", "trine", "sextile"), weight = 2),
            ArchetypeAspectPattern("sun", "uranus", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "aquarius" to "Aquarius placements give you futuristic and innovative vision.",
            "pisces" to "Pisces placements make your visions intuitive and spiritually guided.",
            "sagittarius" to "Sagittarius placements expand your vision to philosophical horizons."
        )
    ),

    // PROTECTIVE/LEADERSHIP ARCHETYPES
    ArchetypeDefinition(
        name = "Protector",
        category = ArchetypeCategory.LEADERSHIP,
        description = "You naturally defend and protect others, often aggressively. Mars-Sun aspects make you a warrior for others, while Mars-Saturn gives you disciplined protective instincts.",
        patterns = listOf(
            ArchetypeAspectPattern("mars", "sun", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mars", "saturn", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("mars", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "pluto", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "aries" to "Aries placements make you aggressively protective and defensive.",
            "leo" to "Leo placements make you nobly protective of those you care about.",
            "scorpio" to "Scorpio placements make you intensely protective and vengeful if crossed."
        )
    )
)
