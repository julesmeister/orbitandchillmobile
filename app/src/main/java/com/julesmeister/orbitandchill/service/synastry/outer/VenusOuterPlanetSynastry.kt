package com.julesmeister.orbitandchill.service.synastry.outer

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Venus aspects to outer planets (Jupiter, Saturn, Uranus, Neptune, Pluto)
 * These aspects bring abundance, commitment, unconventional love, idealism, and passionate transformation
 */
object VenusOuterPlanetSynastry {
    val interpretations = mapOf(
        // Venus-Jupiter Aspects - Love and Abundance
        "Venus-Jupiter-Conjunction" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Jupiter",
            aspect = "Conjunction",
            interpretation = "Generous, joyful romantic connection. The Jupiter person expands the Venus person's capacity for love and pleasure, while the Venus person brings beauty to Jupiter's optimism. This lucky aspect creates warm, abundant, celebrating relationships.",
            relationshipTheme = "Abundant Love",
            strengths = listOf("Generosity", "Joy", "Celebration", "Abundance", "Optimistic love"),
            challenges = listOf("Over-indulgence", "Excess", "Taking for granted", "Unrealistic expectations")
        ),
        "Venus-Jupiter-Trine" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Jupiter",
            aspect = "Trine",
            interpretation = "Flowing abundance and romantic joy. The Jupiter person naturally supports the Venus person's happiness, while the Venus person brings grace to Jupiter's generosity. This aspect creates easy, joyful, abundant romantic connections.",
            relationshipTheme = "Joyful Romance",
            strengths = listOf("Easy joy", "Abundance", "Generosity", "Celebration", "Good fortune in love"),
            challenges = listOf("May take for granted", "Over-indulgence", "Complacency")
        ),
        "Venus-Jupiter-Square" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Jupiter",
            aspect = "Square",
            interpretation = "Friction between love and excess. The Jupiter person may overwhelm the Venus person with too much affection or unrealistic expectations, while the Venus person can't match Jupiter's expansiveness. Despite tension, this aspect brings generosity and growth in love.",
            relationshipTheme = "Excessive Love",
            strengths = listOf("Generous affection", "Growth in love", "Optimism", "Celebration"),
            challenges = listOf("Excess", "Unrealistic expectations", "Over-indulgence", "Taking for granted")
        ),
        "Venus-Jupiter-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Jupiter",
            aspect = "Sextile",
            interpretation = "Gentle romantic generosity and growing affection. The Jupiter person expands the Venus person's capacity for joy and love with conscious engagement. This aspect creates pleasant romantic growth when nurtured.",
            relationshipTheme = "Growing Affection",
            strengths = listOf("Romantic generosity", "Growing love", "Joyful connection", "Mutual celebration", "Comfortable romance"),
            challenges = listOf("Requires active engagement", "May feel too comfortable", "Needs conscious effort")
        ),
        "Venus-Jupiter-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Jupiter",
            aspect = "Opposition",
            interpretation = "Abundant romantic polarity between love and expansion. The Jupiter person offers generous affection to the Venus person, while the Venus person provides beauty to Jupiter's optimism. This aspect creates warmth but potential romantic excess.",
            relationshipTheme = "Romantic Abundance",
            strengths = listOf("Generous love", "Mutual attraction", "Complementary affection", "Celebration", "Warmth"),
            challenges = listOf("Over-indulgence", "Romantic excess", "Different love styles", "Unrealistic expectations", "Taking for granted")
        ),

        // Venus-Saturn Aspects - Love and Commitment
        "Venus-Saturn-Conjunction" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Saturn",
            aspect = "Conjunction",
            interpretation = "Serious, committed romantic connection. The Saturn person brings loyalty and commitment to the Venus person, though may feel cold or limiting. The Venus person softens Saturn's severity. This aspect creates enduring but sometimes heavy romantic bonds.",
            relationshipTheme = "Committed Love",
            strengths = listOf("Loyalty", "Commitment", "Endurance", "Stability", "Realistic love"),
            challenges = listOf("Coldness", "Venus feels unloved", "Saturn feels burdened", "Duty over pleasure", "Rejection fears")
        ),
        "Venus-Saturn-Trine" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Saturn",
            aspect = "Trine",
            interpretation = "Harmonious commitment and loyal love. The Saturn person provides steady, reliable affection, while the Venus person brings warmth to Saturn's commitment. This aspect creates mature, enduring romantic relationships built on respect.",
            relationshipTheme = "Mature Love",
            strengths = listOf("Steady affection", "Loyalty", "Reliability", "Long-term commitment", "Mature romance"),
            challenges = listOf("May lack passion", "Too serious", "Cautious love")
        ),
        "Venus-Saturn-Square" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Saturn",
            aspect = "Square",
            interpretation = "Difficult romantic dynamic with karmic lessons. The Saturn person criticizes or rejects the Venus person's affection, while the Venus person feels unloved. This challenging aspect teaches self-worth and mature love through difficulty.",
            relationshipTheme = "Love Lessons",
            strengths = listOf("Learning self-worth", "Maturity in love", "Depth through difficulty", "Character building"),
            challenges = listOf("Rejection", "Feeling unloved", "Criticism", "Coldness", "Unrequited love feelings")
        ),
        "Venus-Saturn-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Saturn",
            aspect = "Sextile",
            interpretation = "Gradual commitment and stable affection. The Saturn person offers steady, reliable love to the Venus person through trust. This aspect creates mature romantic bonds with mutual effort.",
            relationshipTheme = "Stable Romance",
            strengths = listOf("Steady affection", "Growing commitment", "Reliable love", "Mature romance", "Long-term potential"),
            challenges = listOf("Needs time to develop", "May lack initial passion", "Requires patience")
        ),
        "Venus-Saturn-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Saturn",
            aspect = "Opposition",
            interpretation = "Polarized romantic dynamic between love and commitment. The Saturn person represents serious commitment to the Venus person, while the Venus person embodies affection Saturn must learn to express. This karmic aspect creates difficult romantic lessons.",
            relationshipTheme = "Love vs Duty",
            strengths = listOf("Complementary romantic strengths", "Learning through contrast", "Commitment potential", "Balancing love and responsibility"),
            challenges = listOf("Feeling unloved", "Coldness", "Rejection", "Different love needs", "Saturn feels burdened")
        ),

        // Venus-Uranus Aspects - Unconventional Love
        "Venus-Uranus-Conjunction" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Uranus",
            aspect = "Conjunction",
            interpretation = "Electric, unconventional romantic attraction. The Uranus person brings excitement and freedom to the Venus person's love life, while the Venus person softens Uranus's detachment. This aspect creates sudden, exciting but unstable romantic connections.",
            relationshipTheme = "Electric Romance",
            strengths = listOf("Excitement", "Freedom", "Unconventional love", "Authenticity", "Sudden attraction"),
            challenges = listOf("Instability", "Unpredictability", "Commitment issues", "Sudden breakups", "Detachment")
        ),
        "Venus-Uranus-Trine" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Uranus",
            aspect = "Trine",
            interpretation = "Flowing freedom and innovative romance. The Uranus person brings refreshing freedom to the Venus person without disruption, while the Venus person appreciates Uranus's uniqueness. This aspect creates progressive, exciting romantic connections with mutual respect for independence.",
            relationshipTheme = "Progressive Romance",
            strengths = listOf("Mutual freedom", "Excitement", "Innovation", "Authenticity", "Fresh romance"),
            challenges = listOf("May lack depth", "Too independent", "Detachment")
        ),
        "Venus-Uranus-Square" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Uranus",
            aspect = "Square",
            interpretation = "Disruptive romantic dynamics. The Uranus person's unpredictability disrupts the Venus person's need for romantic security, while the Venus person feels threatened by Uranus's freedom needs. This aspect creates exciting but unstable romantic patterns.",
            relationshipTheme = "Romantic Disruption",
            strengths = listOf("Exciting", "Breaking patterns", "Authentic love", "Liberation"),
            challenges = listOf("Instability", "Sudden changes", "Commitment fears", "Unpredictability", "Breakups")
        ),
        "Venus-Uranus-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Uranus",
            aspect = "Sextile",
            interpretation = "Refreshing romantic innovation and gentle excitement. The Uranus person brings fresh romantic energy to the Venus person with openness. This aspect creates progressive love through conscious exploration.",
            relationshipTheme = "Fresh Romance",
            strengths = listOf("Romantic freshness", "Gentle excitement", "Innovation", "Mutual freedom", "Progressive love"),
            challenges = listOf("Requires openness", "May not manifest without effort", "Needs conscious engagement")
        ),
        "Venus-Uranus-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Uranus",
            aspect = "Opposition",
            interpretation = "Electric romantic polarity between love and freedom. The Uranus person represents liberation in love to the Venus person, while the Venus person embodies connection Uranus resists. This aspect creates exciting but unstable romance.",
            relationshipTheme = "Love vs Freedom",
            strengths = listOf("Intense romantic attraction", "Excitement", "Complementary needs", "Authenticity", "Liberation"),
            challenges = listOf("Romantic instability", "Sudden changes", "Conflicting needs", "Commitment issues", "Unpredictability")
        ),

        // Venus-Neptune Aspects - Idealistic Love
        "Venus-Neptune-Conjunction" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Neptune",
            aspect = "Conjunction",
            interpretation = "Mystical, idealistic romantic connection. The Neptune person brings spiritual, unconditional love to the Venus person, while the Venus person gives form to Neptune's romantic dreams. This aspect creates soulmate feelings but risks disillusionment.",
            relationshipTheme = "Idealized Love",
            strengths = listOf("Unconditional love", "Spiritual romance", "Compassion", "Artistic connection", "Soulmate feelings"),
            challenges = listOf("Illusions", "Disappointment", "Idealization", "Deception", "Unrealistic expectations")
        ),
        "Venus-Neptune-Trine" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Neptune",
            aspect = "Trine",
            interpretation = "Flowing spiritual romantic connection. The Neptune person inspires the Venus person's creativity and compassion in love, while the Venus person brings beauty to Neptune's dreams. This aspect creates gentle, spiritually-oriented romantic bonds.",
            relationshipTheme = "Spiritual Romance",
            strengths = listOf("Spiritual love", "Artistic romance", "Compassion", "Intuitive connection", "Gentle affection"),
            challenges = listOf("May be too idealistic", "Avoiding reality", "Unclear boundaries")
        ),
        "Venus-Neptune-Square" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Neptune",
            aspect = "Square",
            interpretation = "Romantic illusions and disappointment. The Neptune person idealizes or deceives the Venus person in love, while the Venus person projects fantasies onto Neptune. This challenging aspect creates beautiful illusions followed by painful disillusionment.",
            relationshipTheme = "Romantic Illusion",
            strengths = listOf("Spiritual love lessons", "Compassion development", "Artistic romance", "Unconditional love potential"),
            challenges = listOf("Deception", "Illusions", "Disappointment", "Unrealistic love", "Victim/savior dynamics", "Affairs")
        ),
        "Venus-Neptune-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Neptune",
            aspect = "Sextile",
            interpretation = "Gentle romantic idealism and spiritual affection. The Neptune person offers compassionate, artistic love to the Venus person when welcomed. This aspect creates subtle romantic and spiritual connection with attention.",
            relationshipTheme = "Gentle Idealism",
            strengths = listOf("Spiritual romance", "Compassionate love", "Artistic affection", "Gentle connection", "Subtle beauty"),
            challenges = listOf("Subtle influence", "May be overlooked", "Requires conscious attention")
        ),
        "Venus-Neptune-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Neptune",
            aspect = "Opposition",
            interpretation = "Mystical romantic polarity between love and idealization. The Neptune person represents spiritual love to the Venus person, while the Venus person embodies romance Neptune idealizes. This aspect creates soulmate illusions and romantic projection.",
            relationshipTheme = "Romantic Idealization",
            strengths = listOf("Soulmate feelings", "Spiritual romance", "Complementary love", "Artistic connection", "Compassion"),
            challenges = listOf("Illusions", "Disappointment", "Projection", "Unrealistic love", "Deception")
        ),

        // Venus-Pluto Aspects - Passionate Transformation
        "Venus-Pluto-Conjunction" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Pluto",
            aspect = "Conjunction",
            interpretation = "Intensely passionate, transformative romantic connection. The Pluto person profoundly transforms the Venus person's capacity for love, while the Venus person brings light to Pluto's darkness. This aspect creates obsessive attraction, deep intimacy, or possessiveness.",
            relationshipTheme = "Passionate Obsession",
            strengths = listOf("Deep passion", "Transformation in love", "Intense intimacy", "Empowerment", "Magnetic attraction"),
            challenges = listOf("Obsession", "Jealousy", "Possessiveness", "Power games", "Manipulation in love")
        ),
        "Venus-Pluto-Trine" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Pluto",
            aspect = "Trine",
            interpretation = "Flowing transformative passion and deep love. The Pluto person empowers the Venus person's capacity for love naturally, while the Venus person trusts Pluto's intensity. This aspect creates deeply passionate, transformative romantic bonds.",
            relationshipTheme = "Empowered Passion",
            strengths = listOf("Deep passion", "Transformation", "Empowerment in love", "Intense intimacy", "Magnetic bond"),
            challenges = listOf("May be too intense", "Difficulty with casualness", "Deep focus on relationship")
        ),
        "Venus-Pluto-Square" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Pluto",
            aspect = "Square",
            interpretation = "Explosive passion and power struggles in love. The Pluto person may manipulate or control the Venus person through love, while the Venus person feels obsessed or trapped. This volatile aspect creates intense attraction but dangerous romantic dynamics.",
            relationshipTheme = "Love Power Battles",
            strengths = listOf("Transformation through crisis", "Deep passion", "Growth through difficulty", "Breaking patterns"),
            challenges = listOf("Manipulation", "Obsession", "Jealousy", "Control through love", "Abuse potential", "Possessiveness")
        ),
        "Venus-Pluto-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Pluto",
            aspect = "Sextile",
            interpretation = "Gradual romantic transformation and deepening passion. The Pluto person offers powerful romantic growth to the Venus person through trust. This aspect creates deep love with willing participation.",
            relationshipTheme = "Deepening Love",
            strengths = listOf("Deep romantic growth", "Transformative love", "Growing passion", "Empowerment", "Intense intimacy"),
            challenges = listOf("Requires emotional openness", "Needs trust to develop", "May not activate without intention")
        ),
        "Venus-Pluto-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Pluto",
            aspect = "Opposition",
            interpretation = "Intense romantic polarity between love and transformation. The Pluto person represents passionate transformation to the Venus person, while the Venus person embodies love Pluto seeks to possess. This aspect creates obsessive romantic attraction.",
            relationshipTheme = "Passionate Possession",
            strengths = listOf("Magnetic attraction", "Deep passion", "Transformative love", "Intense intimacy", "Complementary power"),
            challenges = listOf("Obsession", "Jealousy", "Possessiveness", "Power games", "Control through love")
        )
    )
}
