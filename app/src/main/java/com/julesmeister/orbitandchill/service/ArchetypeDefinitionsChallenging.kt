package com.julesmeister.orbitandchill.service

/**
 * Challenging Archetype Definitions
 *
 * Archetypes related to challenging traits: manipulation, laziness,
 * isolation, rebellion, intensity, jealousy, and negative patterns.
 */

val challengingArchetypes: List<ArchetypeDefinition> = listOf(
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
            "scorpio" to "Scorpio placements intensify your psychological control over others.",
            "gemini" to "Gemini placements make you manipulate through clever words and stories.",
            "pisces" to "Pisces placements make you emotionally manipulative through victimhood."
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
            "pisces" to "Pisces placements add to your tendency to procrastinate through escapism.",
            "libra" to "Libra placements make you indecisive and avoid taking action.",
            "cancer" to "Cancer placements make you passive and emotionally avoidant."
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
            "cancer" to "Cancer placements make you emotionally resistant to endings.",
            "gemini" to "Gemini placements make you lose interest and quit when bored.",
            "aries" to "Aries placements make you quit impulsively when frustrated."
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
            "scorpio" to "Scorpio placements make you keep others at a distance.",
            "virgo" to "Virgo placements make you critical of others and prefer solitude.",
            "cancer" to "Cancer placements make you retreat into your shell to protect yourself."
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
            "aries" to "Aries placements make you act without thinking about consequences.",
            "scorpio" to "Scorpio placements make your rebellion more intense and secretive.",
            "sagittarius" to "Sagittarius placements make you rebel against restrictions on your freedom."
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
            "aries" to "Aries placements make you impulsive about taking risks.",
            "leo" to "Leo placements make you gamble with your reputation for attention.",
            "gemini" to "Gemini placements make you take risks on a whim without planning."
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
            "taurus" to "Taurus placements make you stubbornly obsessed with possessions.",
            "leo" to "Leo placements make you obsess over attention and recognition.",
            "virgo" to "Virgo placements make you obsess over details and perfection."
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
            "sagittarius" to "Sagittarius placements make you prone to exaggeration.",
            "leo" to "Leo placements make you gossip for attention and drama.",
            "libra" to "Libra placements make you share secrets to maintain social harmony."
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
            "taurus" to "Taurus placements make you possessive of what you consider yours.",
            "leo" to "Leo placements make you jealous when not getting enough attention.",
            "cancer" to "Cancer placements make you emotionally jealous and clingy."
        )
    ),

    // ADDITIONAL CHALLENGING ARCHETYPES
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
            "capricorn" to "Capricorn placements make you even more disciplined about standards.",
            "libra" to "Libra placements make you obsessed with perfect balance and aesthetics."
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
            "scorpio" to "Scorpio placements make you hyper-aware of potential problems.",
            "virgo" to "Virgo placements make you worry about everything being imperfect.",
            "cancer" to "Cancer placements make you emotionally pessimistic and defensive."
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
            "scorpio" to "Scorpio placements intensify your desire to transform situations dramatically.",
            "gemini" to "Gemini placements make you stir trouble through words and gossip."
        )
    ),

    // VICTIM/SELF-SABOTAGE ARCHETYPES
    ArchetypeDefinition(
        name = "Victim",
        category = ArchetypeCategory.CHALLENGING,
        description = "You tend to see yourself as a victim of circumstances and others. Saturn-Neptune makes you feel helpless and misunderstood, while Moon-Neptune creates emotional confusion that others take advantage of.",
        patterns = listOf(
            ArchetypeAspectPattern("saturn", "neptune", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("moon", "neptune", listOf("square", "opposition"), weight = 4),
            ArchetypeAspectPattern("sun", "neptune", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mercury", "neptune", listOf("square", "opposition"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "pisces" to "Pisces placements make you dissolve boundaries and play the victim naturally.",
            "cancer" to "Cancer placements make you emotionally manipulative as a victim.",
            "libra" to "Libra placements make you play victim to avoid confrontation."
        )
    ),
    ArchetypeDefinition(
        name = "Addict",
        category = ArchetypeCategory.CHALLENGING,
        description = "You're prone to escapism and addiction. Neptune afflictions to personal planets make you seek escape through substances, fantasy, or destructive behaviors.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "neptune", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("moon", "neptune", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("sun", "neptune", listOf("conjunction", "square", "opposition"), weight = 3),
            ArchetypeAspectPattern("mars", "neptune", listOf("conjunction", "square", "opposition"), weight = 3),
            ArchetypeAspectPattern("jupiter", "neptune", listOf("conjunction", "square", "opposition"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "pisces" to "Pisces placements intensify your tendency toward addiction and escapism.",
            "scorpio" to "Scorpio placements make your addictions more intense and secretive.",
            "sagittarius" to "Sagittarius placements lead to excess through overindulgence."
        )
    ),
    ArchetypeDefinition(
        name = "Seducer",
        category = ArchetypeCategory.CHALLENGING,
        description = "You use sexuality and charm to manipulate and control others. Venus-Pluto makes you magnetic and sexually dominant, while Venus-Neptune creates an alluring but deceptive romantic facade.",
        patterns = listOf(
            ArchetypeAspectPattern("venus", "pluto", listOf("conjunction", "trine", "sextile"), weight = 4),
            ArchetypeAspectPattern("venus", "neptune", listOf("conjunction", "trine", "sextile"), weight = 3),
            ArchetypeAspectPattern("mars", "venus", listOf("conjunction", "trine"), weight = 3),
            ArchetypeAspectPattern("venus", "uranus", listOf("conjunction", "trine"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "scorpio" to "Scorpio placements make your seduction intense and sexually magnetic.",
            "libra" to "Libra placements make your seduction charming and socially graceful.",
            "leo" to "Leo placements make you seductive through dramatic displays and attention."
        )
    ),
    ArchetypeDefinition(
        name = "Martyr",
        category = ArchetypeCategory.CHALLENGING,
        description = "You sacrifice yourself for others to the point of self-destruction. Saturn-Neptune makes you take on burdens that aren't yours, while Chiron aspects create a pattern of suffering for others' benefit.",
        patterns = listOf(
            ArchetypeAspectPattern("saturn", "neptune", listOf("conjunction", "square", "opposition"), weight = 4),
            ArchetypeAspectPattern("chiron", "sun", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("chiron", "moon", listOf("square", "opposition"), weight = 3),
            ArchetypeAspectPattern("saturn", "venus", listOf("conjunction", "square", "opposition"), weight = 2)
        ),
        signSpecificDescriptions = mapOf(
            "pisces" to "Pisces placements make you sacrifice yourself for others unconditionally.",
            "virgo" to "Virgo placements make you serve others to the point of burnout.",
            "cancer" to "Cancer placements make you martyr yourself for family and loved ones."
        )
    )
)
