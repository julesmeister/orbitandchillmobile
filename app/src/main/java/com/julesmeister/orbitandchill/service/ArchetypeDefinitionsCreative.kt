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
            "scorpio" to "Scorpio placements make you intensely protective and vengeful if crossed.",
            "capricorn" to "Capricorn placements make you disciplined and responsible in protecting others."
        )
    ),

    // POSITIVE LEADERSHIP ARCHETYPES
    ArchetypeDefinition(
        name = "Leader",
        category = ArchetypeCategory.LEADERSHIP,
        description = "You have a natural ability to inspire and guide others toward a common goal. Sun-Mars harmonious aspects give you confidence and charisma, while Sun-Jupiter expands your vision and makes others want to follow you.",
        patterns = listOf(
            ArchetypeAspectPattern("sun", "mars", listOf("trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("sun", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mars", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "pluto", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "leo" to "Leo placements give you a natural regal presence that commands respect.",
            "aries" to "Aries placements make you a bold, pioneering leader who takes initiative.",
            "capricorn" to "Capricorn placements make you a strategic, long-term leader.",
            "sagittarius" to "Sagittarius placements give you an inspiring, philosophical leadership style."
        )
    ),
    ArchetypeDefinition(
        name = "Strategist",
        category = ArchetypeCategory.INTELLECTUAL,
        description = "You excel at planning, organizing, and executing complex plans with precision. Mercury-Saturn harmonious aspects give you methodical thinking and attention to detail, while Mercury-Jupiter helps you see the big picture.",
        patterns = listOf(
            ArchetypeAspectPattern("mercury", "saturn", listOf("trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mercury", "jupiter", listOf("trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("saturn", "jupiter", listOf("trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("mercury", "pluto", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "virgo" to "Virgo placements make your strategies meticulous and detail-oriented.",
            "capricorn" to "Capricorn placements give you patient, long-term strategic vision.",
            "scorpio" to "Scorpio placements make your strategies deeply insightful and transformative.",
            "aquarius" to "Aquarius placements bring innovative, unconventional strategic thinking."
        )
    ),
    ArchetypeDefinition(
        name = "Motivator",
        category = ArchetypeCategory.SOCIAL,
        description = "You have an infectious energy that inspires others to take action and believe in themselves. Mars-Jupiter aspects give you enthusiasm and optimism, while Sun-Jupiter makes your confidence contagious.",
        patterns = listOf(
            ArchetypeAspectPattern("mars", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("sun", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mercury", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("venus", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "sagittarius" to "Sagittarius placements give you boundless enthusiasm and big-picture optimism.",
            "leo" to "Leo placements make you dramatically inspiring and heart-centered.",
            "aries" to "Aries placements give you energetic, action-oriented motivation.",
            "gemini" to "Gemini placements make you a persuasive communicator who motivates through words."
        )
    ),

    // POSITIVE SOCIAL ARCHETYPES
    ArchetypeDefinition(
        name = "Harmonizer",
        category = ArchetypeCategory.SOCIAL,
        description = "You naturally bring people together and create peaceful resolutions to conflicts. Venus-Mercury gives you diplomatic communication, while Venus-Jupiter makes you generous and fair-minded in dealings with others.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "mercury", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("venus", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mercury", "jupiter", listOf("trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("moon", "venus", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "libra" to "Libra placements give you natural diplomatic grace and fairness.",
            "taurus" to "Taurus placements make you a steady, reliable peace-maker.",
            "pisces" to "Pisces placements give you empathetic, compassionate harmonizing abilities.",
            "cancer" to "Cancer placements make you emotionally attuned to group harmony."
        )
    ),
    ArchetypeDefinition(
        name = "Loyal Friend",
        category = ArchetypeCategory.SOCIAL,
        description = "You build deep, lasting relationships based on trust and mutual support. Venus-Saturn harmonious aspects give you commitment and reliability, while Moon-Venus makes you emotionally supportive.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "saturn", listOf("trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("moon", "venus", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "saturn", listOf("trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("venus", "pluto", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "taurus" to "Taurus placements make you steadfast and dependable in friendships.",
            "scorpio" to "Scorpio placements give you intensely loyal, all-or-nothing friendships.",
            "cancer" to "Cancer placements make you nurturing and protective of friends.",
            "capricorn" to "Capricorn placements make you a long-term, reliable friend who stands the test of time."
        )
    ),
    ArchetypeDefinition(
        name = "Networker",
        category = ArchetypeCategory.BUSINESS,
        description = "You excel at connecting people and building valuable professional relationships. Mercury-Venus makes you socially articulate, while Jupiter aspects expand your circle and bring fortunate connections.",
        patterns = listOf(
            ArchetypeAspectPattern("mercury", "venus", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mercury", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("venus", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "mercury", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "gemini" to "Gemini placements make you a master conversationalist at networking events.",
            "libra" to "Libra placements give you natural social charm and relationship-building skills.",
            "aquarius" to "Aquarius placements help you network with unconventional, innovative people.",
            "sagittarius" to "Sagittarius placements expand your network through travel and broad connections."
        )
    ),

    // POSITIVE CREATIVE/INTELLECTUAL ARCHETYPES
    ArchetypeDefinition(
        name = "Innovator",
        category = ArchetypeCategory.INTELLECTUAL,
        description = "You think outside the box and create revolutionary solutions others haven't considered. Uranus-Sun gives you unique self-expression, while Uranus-Mercury provides lightning-fast, unconventional thinking.",
        patterns = listOf(
            ArchetypeAspectPattern("uranus", "sun", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("uranus", "mercury", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("uranus", "venus", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("mercury", "jupiter", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "aquarius" to "Aquarius placements give you truly revolutionary, ahead-of-your-time ideas.",
            "gemini" to "Gemini placements make you an innovative communicator with fresh perspectives.",
            "aries" to "Aries placements give you pioneering, first-mover innovative energy.",
            "sagittarius" to "Sagittarius placements expand innovation to philosophical and global levels."
        )
    ),
    ArchetypeDefinition(
        name = "Storyteller",
        category = ArchetypeCategory.CREATIVE,
        description = "You have a gift for communicating ideas in compelling, memorable ways. Mercury-Jupiter gives you expansive, engaging narratives, while Moon-Mercury adds emotional depth and imagination to your stories.",
        patterns = listOf(
            ArchetypeAspectPattern("mercury", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("moon", "mercury", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("mercury", "venus", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "mercury", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "gemini" to "Gemini placements make you a versatile, engaging raconteur.",
            "sagittarius" to "Sagittarius placements give you epic, adventure-filled storytelling.",
            "pisces" to "Pisces placements add mystical, emotionally resonant narratives.",
            "leo" to "Leo placements make you a dramatic, captivating performer of stories."
        )
    ),
    ArchetypeDefinition(
        name = "Wisdom Keeper",
        category = ArchetypeCategory.SPIRITUAL,
        description = "You balance practical experience with expansive understanding, offering guidance that stands the test of time. Jupiter-Saturn harmonious aspects give you mature judgment and the ability to see both details and the big picture.",
        patterns = listOf(
            ArchetypeAspectPattern("jupiter", "saturn", listOf("trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("sun", "jupiter", listOf("trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("sun", "saturn", listOf("trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("mercury", "saturn", listOf("trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "capricorn" to "Capricorn placements give you practical, time-tested wisdom.",
            "sagittarius" to "Sagittarius placements add philosophical, expansive understanding.",
            "virgo" to "Virgo placements make your wisdom detail-oriented and useful.",
            "pisces" to "Pisces placements give you intuitive, spiritually profound wisdom."
        )
    ),

    // POSITIVE HEALING/NURTURING ARCHETYPES
    ArchetypeDefinition(
        name = "Nurturer",
        category = ArchetypeCategory.HEALING,
        description = "You naturally care for others' emotional and physical wellbeing, creating safe spaces for growth. Moon-Venus gives you gentle, loving support, while Moon-Jupiter expands your nurturing to uplift and encourage.",
        patterns = listOf(
            ArchetypeAspectPattern("moon", "venus", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("moon", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("venus", "jupiter", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("moon", "neptune", listOf("conjunction", "trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "cancer" to "Cancer placements make you the ultimate nurturer, protective and mothering.",
            "taurus" to "Taurus placements give you steady, reliable nurturing through practical care.",
            "pisces" to "Pisces placements make your nurturing deeply empathetic and spiritually healing.",
            "virgo" to "Virgo placements make your nurturing helpful through practical service."
        )
    ),
    ArchetypeDefinition(
        name = "Guide",
        category = ArchetypeCategory.SPIRITUAL,
        description = "You help others navigate life's challenges and find their path forward. Sun-Neptune harmonious aspects give you intuitive understanding, while Chiron-Sun helps you transform your own wounds into guidance for others.",
        patterns = listOf(
            ArchetypeAspectPattern("sun", "neptune", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("chiron", "sun", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("jupiter", "neptune", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("mercury", "neptune", listOf("conjunction", "trine", "sextile"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "pisces" to "Pisces placements give you deeply intuitive, spiritual guidance abilities.",
            "sagittarius" to "Sagittarius placements make you a philosophical, wisdom-sharing guide.",
            "scorpio" to "Scorpio placements give you transformative, deep psychological guidance.",
            "virgo" to "Virgo placements make your guidance practical and actionable."
        )
    )
)
