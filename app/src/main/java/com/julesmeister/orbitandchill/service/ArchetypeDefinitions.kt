package com.julesmeister.orbitandchill.service

/**
 * Archetype Definitions
 *
 * Complete list of archetype definitions with their aspect patterns
 * and sign-specific descriptions
 */

val archetypes: List<ArchetypeDefinition> = listOf(
    // MANIPULATIVE ARCHETYPES
    ArchetypeDefinition(
        name = "Scammer",
        category = ArchetypeCategory.CHALLENGING,
        description = "You're naturally deceptive and can manipulate people easily. Mercury-Neptune makes you great at lying, while Mercury-Pluto gives you the cunning to get away with it.",
        patterns = listOf(
            ArchetypeAspectPattern("mercury", "neptune", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("mercury", "pluto", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("venus", "neptune", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mercury", "uranus", listOf("square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "gemini" to "Gemini placements make you exceptionally skilled at deception through words.",
            "scorpio" to "Scorpio placements give you the ability to manipulate without detection.",
            "pisces" to "Pisces placements make your deception more subtle and emotionally manipulative.",
            "libra" to "Libra placements make your lies charming and socially acceptable."
        )
    ),
    ArchetypeDefinition(
        name = "Narcissist",
        category = ArchetypeCategory.CHALLENGING,
        description = "You believe you deserve everything and don't care about others' feelings. Sun-Pluto gives you an inflated ego, while Venus-Pluto makes you use people for your own gain.",
        patterns = listOf(
            ArchetypeAspectPattern("sun", "pluto", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("venus", "pluto", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("sun", "jupiter", listOf("conjunction", "square"), weight = 3),
            ArchetypeAspectPattern("mars", "pluto", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "leo" to "Leo placements amplify your need for attention and admiration.",
            "scorpio" to "Scorpio placements make your narcissism more intense and controlling.",
            "aries" to "Aries placements make you aggressively demand to be first and best.",
            "capricorn" to "Capricorn placements make you narcissistic about status and achievements."
        )
    ),
    ArchetypeDefinition(
        name = "Manipulator",
        category = ArchetypeCategory.CHALLENGING,
        description = "You're charming but dangerous. Venus-Pluto makes you magnetic and emotionally controlling, while Mercury-Pluto gives you the ability to manipulate through words.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "pluto", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("mercury", "pluto", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("venus", "neptune", listOf("conjunction", "square"), weight = 2),
            ArchetypeAspectPattern("mars", "pluto", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "libra" to "Libra placements make your manipulation more charming and subtle.",
            "scorpio" to "Scorpio placements intensify your psychological control over others."
        )
    ),

    // LAZY/QUITTING ARCHETYPES
    ArchetypeDefinition(
        name = "Sloth",
        category = ArchetypeCategory.CHALLENGING,
        description = "You're naturally lazy and procrastinate constantly. Saturn-Mars makes you resist action, while Jupiter-Saturn delays everything you try to start.",
        patterns = listOf(
            ArchetypeAspectPattern("mars", "saturn", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("jupiter", "saturn", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("sun", "saturn", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mars", "neptune", listOf("square", "opposition"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "taurus" to "Taurus placements make you even more resistant to change and action.",
            "pisces" to "Pisces placements add to your tendency to procrastinate through escapism."
        )
    ),
    ArchetypeDefinition(
        name = "Quitter",
        category = ArchetypeCategory.CHALLENGING,
        description = "You give up easily and resist endings and beginnings. Mars-Saturn makes you fight against change, and you never finish what you start.",
        patterns = listOf(
            ArchetypeAspectPattern("mars", "saturn", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("sun", "saturn", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mercury", "saturn", listOf("square", "opposition"), weight = 2),
            ArchetypeAspectPattern("mars", "neptune", listOf("square", "opposition"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "capricorn" to "Capricorn placements make you stubborn about quitting before completion.",
            "cancer" to "Cancer placements make you emotionally resistant to endings."
        )
    ),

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
            "pisces" to "Pisces placements bring you lucky timing and serendipity."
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
            "virgo" to "Virgo placements make you perfectionistic about your work."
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
            "aries" to "Aries placements make you competitive about being the best."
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
            "sagittarius" to "Sagittarius placements give you adventurous social energy."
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
            "gemini" to "Gemini placements make you adapt easily to any social situation."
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

    // ISOLATION ARCHETYPES
    ArchetypeDefinition(
        name = "Hermit",
        category = ArchetypeCategory.CHALLENGING,
        description = "You prefer being alone and isolate yourself from others. Moon-Saturn makes you emotionally distant and self-contained.",
        patterns = listOf(
            ArchetypeAspectPattern("moon", "saturn", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("saturn", "sun", listOf("conjunction", "square", "opposition"), weight = 3),
            ArchetypeAspectPattern("saturn", "mercury", listOf("conjunction", "square"), weight = 2),
            ArchetypeAspectPattern("saturn", "venus", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "capricorn" to "Capricorn placements make you comfortable in solitude.",
            "aquarius" to "Aquarius placements give you a detached, independent nature.",
            "scorpio" to "Scorpio placements make your hermit energy more intense and private.",
            "virgo" to "Virgo placements make you retreat to analyze and perfect things alone."
        )
    ),
    ArchetypeDefinition(
        name = "Loner",
        category = ArchetypeCategory.CHALLENGING,
        description = "You're naturally introverted and struggle to connect with people. Saturn aspects make you feel alienated, and you often prefer your own company.",
        patterns = listOf(
            ArchetypeAspectPattern("moon", "saturn", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("sun", "saturn", listOf("conjunction", "square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mercury", "saturn", listOf("conjunction", "square"), weight = 2),
            ArchetypeAspectPattern("venus", "saturn", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "capricorn" to "Capricorn placements reinforce your solitary tendencies.",
            "scorpio" to "Scorpio placements make you keep others at a distance."
        )
    ),

    // CREATIVE/INTELLECTUAL ARCHETYPES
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
            "taurus" to "Taurus placements enhance your aesthetic sense."
        )
    ),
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
            "gemini" to "Gemini placements make your mind exceptionally quick."
        )
    ),

    // REBELLIOUS ARCHETYPES
    ArchetypeDefinition(
        name = "Rebel",
        category = ArchetypeCategory.CHALLENGING,
        description = "You hate authority and break all the rules. Mars-Uranus makes you impulsive and unpredictable, while Uranus-Sun makes you refuse to follow anyone else.",
        patterns = listOf(
            ArchetypeAspectPattern("mars", "uranus", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("uranus", "sun", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("uranus", "saturn", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mars", "uranus", listOf("conjunction"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "aquarius" to "Aquarius placements intensify your rebellious nature.",
            "aries" to "Aries placements make you act without thinking about consequences."
        )
    ),
    ArchetypeDefinition(
        name = "Risk-Taker",
        category = ArchetypeCategory.CHALLENGING,
        description = "You take dangerous risks and love gambling with your life. Jupiter-Mars makes you overconfident, while Jupiter-Uranus makes you act without thinking.",
        patterns = listOf(
            ArchetypeAspectPattern("jupiter", "mars", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("jupiter", "uranus", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("mars", "neptune", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("jupiter", "neptune", listOf("square", "opposition"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "sagittarius" to "Sagittarius placements make you reckless in pursuing thrills.",
            "aries" to "Aries placements make you impulsive about taking risks."
        )
    ),

    // INTENSE/DEEP ARCHETYPES
    ArchetypeDefinition(
        name = "Obsessive",
        category = ArchetypeCategory.CHALLENGING,
        description = "You get obsessed with people and ideas easily. Pluto aspects give you intense focus, and you can't let go of anything once you start.",
        patterns = listOf(
            ArchetypeAspectPattern("sun", "pluto", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("venus", "pluto", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("mercury", "pluto", listOf("conjunction", "square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mars", "pluto", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "scorpio" to "Scorpio placements intensify your obsessive tendencies.",
            "pluto" to "Pluto placements give you psychological intensity."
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
            "virgo" to "Virgo placements make you detail-oriented in analysis."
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
            "capricorn" to "Capricorn placements make you disciplined and strategic."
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
            "gemini" to "Gemini placements make you adapt quickly to cover stories."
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
            "aries" to "Aries placements make you impulsive about ending relationships."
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
            "pisces" to "Pisces placements give you dreamy romantic fantasies."
        )
    ),

    // COMMUNICATION ARCHETYPES
    ArchetypeDefinition(
        name = "Gossip",
        category = ArchetypeCategory.CHALLENGING,
        description = "You can't keep secrets and love to talk. Mercury-Jupiter makes you talkative and prone to exaggeration, while Mercury-Uranus makes you spread news quickly.",
        patterns = listOf(
            ArchetypeAspectPattern("mercury", "jupiter", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("mercury", "uranus", listOf("conjunction", "square"), weight = 3),
            ArchetypeAspectPattern("mercury", "neptune", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "gemini" to "Gemini placements make you even more eager to share information.",
            "sagittarius" to "Sagittarius placements make you prone to exaggeration."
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
            "virgo" to "Virgo placements make you excellent at breaking down complex topics."
        )
    ),

    // JEALOUSY ARCHETYPES
    ArchetypeDefinition(
        name = "Jealous",
        category = ArchetypeCategory.CHALLENGING,
        description = "You get jealous easily in relationships. Venus-Mars hard aspects make you possessive, while Venus-Pluto adds intense jealousy and fear of abandonment.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "mars", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("venus", "pluto", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("mars", "pluto", listOf("conjunction", "square"), weight = 3),
            ArchetypeAspectPattern("moon", "mars", listOf("square", "opposition"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "scorpio" to "Scorpio placements intensify your jealousy to obsessive levels.",
            "taurus" to "Taurus placements make you possessive of what you consider yours."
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
            "cancer" to "Cancer placements make you nurturing and protective in healing."
        )
    ),

    // ADDITIONAL PERSONALITY ARCHETYPES
    ArchetypeDefinition(
        name = "Perfectionist",
        category = ArchetypeCategory.CHALLENGING,
        description = "You're obsessed with perfection and can be overly critical. Mercury-Saturn makes you picky about details.",
        patterns = listOf(
            ArchetypeAspectPattern("mercury", "saturn", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("venus", "saturn", listOf("conjunction", "square", "opposition"), weight = 3),
            ArchetypeAspectPattern("sun", "saturn", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "virgo" to "Virgo placements add to your need for everything to be just right.",
            "capricorn" to "Capricorn placements make you even more disciplined about standards."
        )
    ),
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
            "pisces" to "Pisces placements add a hopeful, visionary quality to your outlook."
        )
    ),
    ArchetypeDefinition(
        name = "Pessimist",
        category = ArchetypeCategory.CHALLENGING,
        description = "You tend to see the negative side of situations. Saturn hard aspects to personal planets make you cautious and prone to worry.",
        patterns = listOf(
            ArchetypeAspectPattern("saturn", "sun", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("saturn", "moon", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("saturn", "mercury", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("saturn", "venus", listOf("square", "opposition"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "capricorn" to "Capricorn placements intensify your tendency to expect the worst.",
            "scorpio" to "Scorpio placements make you hyper-aware of potential problems."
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
            "aries" to "Aries placements make you eager to start new adventures impulsively."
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
            "pisces" to "Pisces placements give you deep empathy in conflicts."
        )
    ),
    ArchetypeDefinition(
        name = "Troublemaker",
        category = ArchetypeCategory.CHALLENGING,
        description = "You stir up drama and conflict wherever you go. Mars-Uranus and Mars-Pluto hard aspects make you disruptive and provocative.",
        patterns = listOf(
            ArchetypeAspectPattern("mars", "uranus", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("mars", "pluto", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("mars", "saturn", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("uranus", "pluto", listOf("conjunction", "square"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "aries" to "Aries placements make you more aggressive in stirring things up.",
            "scorpio" to "Scorpio placements intensify your desire to transform situations dramatically."
        )
    )
)
