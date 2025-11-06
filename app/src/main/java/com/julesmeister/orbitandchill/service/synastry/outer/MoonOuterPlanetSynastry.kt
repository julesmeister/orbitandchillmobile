package com.julesmeister.orbitandchill.service.synastry.outer

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Moon aspects to outer planets (Jupiter, Saturn, Uranus, Neptune, Pluto)
 * These aspects bring emotional expansion, structure, awakening, sensitivity, and transformation
 */
object MoonOuterPlanetSynastry {
    val interpretations = mapOf(
        // Moon-Jupiter Aspects - Emotional Expansion
        "Moon-Jupiter-Conjunction" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Jupiter",
            aspect = "Conjunction",
            interpretation = "Generous emotional support and optimism. The Jupiter person encourages and uplifts the Moon person's emotions, while the Moon person makes Jupiter feel emotionally nourished. This aspect creates warm, supportive relationships with mutual celebration.",
            relationshipTheme = "Emotional Generosity",
            strengths = listOf("Emotional support", "Optimism", "Generosity", "Celebration", "Growth together"),
            challenges = listOf("Over-indulgence", "Unrealistic emotional expectations", "Excess")
        ),
        "Moon-Jupiter-Trine" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Jupiter",
            aspect = "Trine",
            interpretation = "Flowing emotional abundance and joy. The Jupiter person naturally knows how to make the Moon person feel safe and abundant, while the Moon person brings emotional warmth to Jupiter's optimism. This lucky aspect creates comfortable, joyful relationships.",
            relationshipTheme = "Emotional Abundance",
            strengths = listOf("Emotional comfort", "Joy", "Abundance", "Optimism", "Mutual support"),
            challenges = listOf("May take for granted", "Over-eating/indulging", "Complacency")
        ),
        "Moon-Jupiter-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Jupiter",
            aspect = "Sextile",
            interpretation = "Gentle emotional uplift and optimistic support. The Jupiter person encourages the Moon person's emotional well-being with conscious care. This aspect creates comfortable emotional growth when nurtured.",
            relationshipTheme = "Emotional Uplift",
            strengths = listOf("Emotional encouragement", "Optimistic support", "Comfort", "Growth together", "Mutual joy"),
            challenges = listOf("Requires active nurturing", "May feel too easy", "Needs engagement")
        ),
        "Moon-Jupiter-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Jupiter",
            aspect = "Opposition",
            interpretation = "Emotional attraction between nurturing and expansion. The Jupiter person offers abundant emotional support to the Moon person, while the Moon person provides emotional grounding to Jupiter. This polarity creates warmth but potential emotional excess.",
            relationshipTheme = "Emotional Abundance",
            strengths = listOf("Emotional generosity", "Mutual support", "Complementary care", "Optimistic bond", "Warmth"),
            challenges = listOf("Over-indulgence", "Emotional excess", "Different emotional needs", "Taking for granted", "Lack of boundaries")
        ),

        // Moon-Saturn Aspects - Emotional Structure
        "Moon-Saturn-Conjunction" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Saturn",
            aspect = "Conjunction",
            interpretation = "Complex emotional dynamic requiring maturity. The Saturn person provides stability and grounding to the Moon person's emotions, but can also inhibit emotional expression. The Moon person softens Saturn's defenses but may feel controlled. This aspect works best when Saturn offers security rather than criticism.",
            relationshipTheme = "Emotional Grounding",
            strengths = listOf("Emotional stability", "Security", "Loyalty", "Mature love", "Dependability"),
            challenges = listOf("Emotional coldness", "Criticism", "Moon feels unsafe", "Saturn feels burdened", "Emotional restriction")
        ),
        "Moon-Saturn-Trine" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Saturn",
            aspect = "Trine",
            interpretation = "Harmonious emotional security and support. The Saturn person provides steady emotional grounding without coldness, while the Moon person brings warmth to Saturn's structure. This aspect creates reliable, enduring emotional bonds.",
            relationshipTheme = "Reliable Support",
            strengths = listOf("Emotional security", "Reliability", "Steady support", "Mature love", "Long-term stability"),
            challenges = listOf("May lack excitement", "Too serious", "Cautious emotions")
        ),
        "Moon-Saturn-Square" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Saturn",
            aspect = "Square",
            interpretation = "Difficult emotional dynamic with karmic lessons. The Saturn person criticizes or restricts the Moon person's emotional expression, while the Moon person feels emotionally unsafe. This challenging aspect requires working through emotional wounds and abandonment fears.",
            relationshipTheme = "Emotional Lessons",
            strengths = listOf("Emotional maturity", "Learning boundaries", "Depth through difficulty", "Character building"),
            challenges = listOf("Emotional coldness", "Rejection", "Criticism", "Feeling unloved", "Depression")
        ),
        "Moon-Saturn-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Saturn",
            aspect = "Sextile",
            interpretation = "Gentle emotional grounding and supportive structure. The Saturn person provides steady emotional security to the Moon person when trusted. This aspect creates mature emotional support with mutual effort.",
            relationshipTheme = "Emotional Security",
            strengths = listOf("Emotional stability", "Gentle grounding", "Steady support", "Mature care", "Reliable comfort"),
            challenges = listOf("Needs trust to develop", "May feel restrained", "Requires effort")
        ),
        "Moon-Saturn-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Saturn",
            aspect = "Opposition",
            interpretation = "Polarized emotional dynamic between nurturing and structure. The Saturn person represents emotional control to the Moon person, while the Moon person embodies emotional needs Saturn must address. This karmic aspect creates difficult lessons.",
            relationshipTheme = "Emotional Polarity",
            strengths = listOf("Complementary emotional strengths", "Learning through contrast", "Maturity development", "Balancing emotion and logic"),
            challenges = listOf("Emotional coldness", "Moon feels rejected", "Saturn feels overwhelmed", "Criticism", "Emotional distance")
        ),

        // Moon-Uranus Aspects - Emotional Freedom
        "Moon-Uranus-Conjunction" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Uranus",
            aspect = "Conjunction",
            interpretation = "Exciting but unstable emotional connection. The Uranus person brings sudden changes and awakening to the Moon person's emotional life, while the Moon person grounds Uranus's erratic energy. This aspect creates unconventional, exciting but unpredictable emotional dynamics.",
            relationshipTheme = "Emotional Awakening",
            strengths = listOf("Excitement", "Freedom", "Authenticity", "Innovation", "Breaking patterns"),
            challenges = listOf("Emotional instability", "Unpredictability", "Sudden changes", "Commitment issues", "Coldness")
        ),
        "Moon-Uranus-Trine" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Uranus",
            aspect = "Trine",
            interpretation = "Flowing emotional freedom and innovation. The Uranus person helps the Moon person break free from emotional patterns without trauma, while the Moon person appreciates Uranus's uniqueness. This aspect creates progressive, authentic emotional connections.",
            relationshipTheme = "Emotional Liberation",
            strengths = listOf("Emotional freedom", "Authenticity", "Innovation", "Excitement", "Mutual independence"),
            challenges = listOf("May lack closeness", "Emotional detachment", "Too independent")
        ),
        "Moon-Uranus-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Uranus",
            aspect = "Sextile",
            interpretation = "Refreshing emotional freedom and gentle awakening. The Uranus person brings fresh emotional perspectives to the Moon person with openness. This aspect creates progressive emotional growth through conscious exploration.",
            relationshipTheme = "Emotional Renewal",
            strengths = listOf("Emotional freshness", "Gentle freedom", "Progressive feelings", "Mutual openness", "Exciting growth"),
            challenges = listOf("Requires openness to change", "May not manifest spontaneously", "Needs engagement")
        ),
        "Moon-Uranus-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Uranus",
            aspect = "Opposition",
            interpretation = "Electric emotional polarity between security and freedom. The Uranus person represents liberation from emotional patterns to the Moon person, while the Moon person embodies emotional needs Uranus resists. This aspect creates exciting but unstable emotional dynamics.",
            relationshipTheme = "Emotional Liberation",
            strengths = listOf("Exciting emotional connection", "Awakening", "Complementary needs", "Liberation", "Authenticity"),
            challenges = listOf("Emotional instability", "Sudden changes", "Conflicting needs for security vs freedom", "Unpredictability", "Commitment issues")
        ),

        // Moon-Neptune Aspects - Emotional Sensitivity
        "Moon-Neptune-Conjunction" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Neptune",
            aspect = "Conjunction",
            interpretation = "Deeply intuitive, mystical emotional bond. The Neptune person brings spiritual sensitivity and compassion to the Moon person's emotions, while the Moon person grounds Neptune's dreams. This aspect creates psychic emotional connections but risks codependency and confusion.",
            relationshipTheme = "Psychic Bond",
            strengths = listOf("Psychic connection", "Compassion", "Spiritual bond", "Unconditional love", "Emotional sensitivity"),
            challenges = listOf("Codependency", "Confusion", "Emotional boundaries dissolve", "Illusions", "Victim/savior")
        ),
        "Moon-Neptune-Trine" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Neptune",
            aspect = "Trine",
            interpretation = "Flowing spiritual emotional connection. The Neptune person intuitively understands the Moon person's feelings, while the Moon person appreciates Neptune's compassion. This aspect creates gentle, spiritually-oriented emotional bonds with artistic sensitivity.",
            relationshipTheme = "Spiritual Empathy",
            strengths = listOf("Emotional empathy", "Spiritual connection", "Compassion", "Artistic sensitivity", "Intuitive understanding"),
            challenges = listOf("May avoid reality", "Idealization", "Boundaries unclear")
        ),
        "Moon-Neptune-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Neptune",
            aspect = "Sextile",
            interpretation = "Gentle psychic empathy and spiritual emotional connection. The Neptune person offers intuitive understanding to the Moon person when welcomed. This aspect creates subtle emotional and spiritual bonding with conscious attention.",
            relationshipTheme = "Intuitive Connection",
            strengths = listOf("Psychic empathy", "Spiritual bonding", "Compassion", "Artistic sensitivity", "Gentle understanding"),
            challenges = listOf("Subtle connection", "May be overlooked", "Requires conscious attention")
        ),
        "Moon-Neptune-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Neptune",
            aspect = "Opposition",
            interpretation = "Mystical emotional polarity between feeling and transcendence. The Neptune person represents spiritual dissolution to the Moon person, while the Moon person embodies emotions Neptune seeks to transcend. This aspect creates psychic bonds but confusion.",
            relationshipTheme = "Psychic Polarity",
            strengths = listOf("Psychic connection", "Spiritual empathy", "Complementary sensitivity", "Compassion", "Artistic bond"),
            challenges = listOf("Codependency", "Emotional confusion", "Projection", "Boundary dissolution", "Victim/savior dynamics")
        ),

        // Moon-Pluto Aspects - Emotional Intensity
        "Moon-Pluto-Conjunction" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Pluto",
            aspect = "Conjunction",
            interpretation = "Profoundly intense emotional bond. The Pluto person transforms the Moon person's emotional life deeply, while the Moon person triggers Pluto's buried feelings. This aspect creates obsessive emotional attachment, deep healing, or emotional manipulation.",
            relationshipTheme = "Emotional Transformation",
            strengths = listOf("Deep emotional bonding", "Transformation", "Healing", "Intensity", "Psychological depth"),
            challenges = listOf("Emotional manipulation", "Obsession", "Power over emotions", "Jealousy", "Control")
        ),
        "Moon-Pluto-Trine" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Pluto",
            aspect = "Trine",
            interpretation = "Flowing emotional depth and transformation. The Pluto person helps the Moon person access emotional power naturally, while the Moon person trusts Pluto's intensity. This aspect creates deep, transformative emotional healing and empowerment.",
            relationshipTheme = "Emotional Empowerment",
            strengths = listOf("Emotional healing", "Deep trust", "Transformation", "Empowerment", "Psychological insight"),
            challenges = listOf("May be too intense", "Difficulty with lightness", "Deep emotional focus")
        ),
        "Moon-Pluto-Square" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Pluto",
            aspect = "Square",
            interpretation = "Volatile emotional power struggles. The Pluto person may manipulate or control the Moon person's emotions, while the Moon person feels emotionally violated or obsessed. This dangerous aspect creates intense emotional drama and potential abuse.",
            relationshipTheme = "Emotional Power Battles",
            strengths = listOf("Transformation through crisis", "Emotional depth", "Breaking patterns", "Empowerment after struggle"),
            challenges = listOf("Emotional manipulation", "Obsession", "Control", "Abuse potential", "Jealousy", "Possessiveness")
        ),
        "Moon-Pluto-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Pluto",
            aspect = "Sextile",
            interpretation = "Gradual emotional transformation and gentle empowerment. The Pluto person offers deep emotional healing to the Moon person through trust. This aspect creates profound emotional growth with willing participation.",
            relationshipTheme = "Emotional Healing",
            strengths = listOf("Gentle transformation", "Emotional healing", "Deep trust", "Empowerment", "Psychological insight"),
            challenges = listOf("Requires emotional openness", "Needs trust", "May not activate without intention")
        ),
        "Moon-Pluto-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Pluto",
            aspect = "Opposition",
            interpretation = "Intense emotional polarity between nurturing and transformation. The Pluto person represents emotional power and depth to the Moon person, while the Moon person embodies vulnerable emotions Pluto seeks to transform. This aspect creates obsessive emotional bonds.",
            relationshipTheme = "Emotional Intensity",
            strengths = listOf("Deep emotional connection", "Transformative bond", "Complementary emotional power", "Intensity", "Healing potential"),
            challenges = listOf("Emotional manipulation", "Power struggles", "Obsession", "Control", "Volatile emotions")
        )
    )
}
