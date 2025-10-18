package com.julesmeister.orbitandchill.service.synastry

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Outer planet and other special synastry aspects
 * Includes Jupiter, Saturn, Uranus, Neptune, Pluto aspects to personal planets
 * These aspects bring generational, karmic, and transformational themes to relationships
 */
object OuterPlanetSynastry {
    val interpretations = mapOf(
        // Sun-Jupiter Aspects - Expansion and Optimism
        "Sun-Jupiter-Conjunction" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Jupiter",
            aspect = "Conjunction",
            interpretation = "Optimistic and growth-oriented connection. The Jupiter person brings enthusiasm, faith, and expansion to the Sun person's life, while the Sun person gives the Jupiter person a sense of purpose for their generosity. This aspect creates mutual encouragement, adventure, and positive growth.",
            relationshipTheme = "Mutual Growth",
            strengths = listOf("Optimism", "Encouragement", "Adventure", "Generosity", "Faith in each other"),
            challenges = listOf("Over-expansion", "Unrealistic expectations", "Excessiveness", "Lack of boundaries")
        ),
        "Sun-Jupiter-Trine" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Jupiter",
            aspect = "Trine",
            interpretation = "Flowing generosity and natural expansion. The Jupiter person effortlessly supports the Sun person's growth and confidence, while the Sun person inspires Jupiter's optimism. This aspect brings luck, abundance, and mutual celebration of life.",
            relationshipTheme = "Natural Abundance",
            strengths = listOf("Easy growth", "Luck together", "Mutual support", "Celebration", "Shared philosophy"),
            challenges = listOf("May take for granted", "Over-indulgence", "Complacency")
        ),
        "Sun-Jupiter-Square" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Jupiter",
            aspect = "Square",
            interpretation = "Friction between ego and expansion. The Jupiter person may over-promise or inflate the Sun person's expectations, while the Sun person may resist Jupiter's push for growth. Despite tension, this aspect can motivate ambitious achievements.",
            relationshipTheme = "Ambitious Tension",
            strengths = listOf("Ambitious motivation", "Growth through challenge", "Big thinking", "Confidence building"),
            challenges = listOf("Unrealistic expectations", "Over-promising", "Excess", "Conflicting beliefs")
        ),

        // Sun-Saturn Aspects - Structure and Commitment
        "Sun-Saturn-Conjunction" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Saturn",
            aspect = "Conjunction",
            interpretation = "Serious, committed connection with lessons to learn. The Saturn person brings structure, discipline, and maturity to the Sun person's life, though sometimes feeling critical or limiting. The Sun person energizes Saturn's sense of responsibility. This aspect matures both people and can create lasting bonds through shared commitment.",
            relationshipTheme = "Commitment and Maturity",
            strengths = listOf("Long-term potential", "Maturity", "Stability", "Mutual respect", "Realistic foundation"),
            challenges = listOf("Saturn can feel heavy", "Sun may feel criticized", "Duty over joy", "Restriction feelings")
        ),
        "Sun-Saturn-Trine" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Saturn",
            aspect = "Trine",
            interpretation = "Harmonious structure and support. The Saturn person provides steady, reliable support to the Sun person's goals, while the Sun person brings warmth to Saturn's discipline. This aspect creates enduring relationships built on respect and shared achievement.",
            relationshipTheme = "Enduring Support",
            strengths = listOf("Steady support", "Realistic goals", "Mutual respect", "Long-term building", "Reliability"),
            challenges = listOf("May lack spontaneity", "Too serious", "Cautious")
        ),
        "Sun-Saturn-Square" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Saturn",
            aspect = "Square",
            interpretation = "Karmic challenges and lessons in authority. The Saturn person may criticize or limit the Sun person, while the Sun person feels burdened by Saturn's expectations. This difficult aspect requires working through power dynamics and self-worth issues.",
            relationshipTheme = "Karmic Lessons",
            strengths = listOf("Character building", "Learning responsibility", "Overcoming obstacles", "Depth through struggle"),
            challenges = listOf("Criticism", "Feeling limited", "Power struggles", "Low confidence", "Heaviness")
        ),

        // Sun-Uranus Aspects - Awakening and Freedom
        "Sun-Uranus-Conjunction" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Uranus",
            aspect = "Conjunction",
            interpretation = "Electric, awakening connection. The Uranus person brings excitement, freedom, and sudden insights to the Sun person's life, while the Sun person grounds Uranus's revolutionary energy. This aspect creates unconventional relationships with sudden attraction and potential instability.",
            relationshipTheme = "Electric Awakening",
            strengths = listOf("Exciting", "Liberating", "Innovative", "Authentic expression", "Breakthrough insights"),
            challenges = listOf("Unpredictable", "Unstable", "Commitment issues", "Sudden changes", "Restlessness")
        ),
        "Sun-Uranus-Trine" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Uranus",
            aspect = "Trine",
            interpretation = "Flowing freedom and innovation. The Uranus person inspires the Sun person's authentic self-expression without disruption, while the Sun person appreciates Uranus's uniqueness. This aspect creates progressive, exciting relationships with mutual respect for independence.",
            relationshipTheme = "Progressive Freedom",
            strengths = listOf("Mutual freedom", "Innovation", "Authenticity", "Excitement", "Progressive thinking"),
            challenges = listOf("May lack closeness", "Too independent", "Detached")
        ),
        "Sun-Uranus-Square" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Uranus",
            aspect = "Square",
            interpretation = "Disruptive awakening through friction. The Uranus person's unpredictability disturbs the Sun person's sense of self, while the Sun person feels threatened by Uranus's need for freedom. This aspect creates exciting but unstable dynamics with sudden breakups possible.",
            relationshipTheme = "Disruptive Freedom",
            strengths = listOf("Breaking patterns", "Awakening", "Authenticity", "Growth through shock", "Liberation"),
            challenges = listOf("Instability", "Sudden changes", "Rebellion", "Unreliability", "Chaos")
        ),

        // Sun-Neptune Aspects - Spiritual and Idealistic
        "Sun-Neptune-Conjunction" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Neptune",
            aspect = "Conjunction",
            interpretation = "Mystical, idealistic connection. The Neptune person brings spirituality, compassion, and fantasy to the Sun person's life, while the Sun person gives form to Neptune's dreams. This aspect creates soulmate feelings but risks illusion and disappointment when reality sets in.",
            relationshipTheme = "Mystical Union",
            strengths = listOf("Spiritual connection", "Compassion", "Idealism", "Artistic inspiration", "Unconditional love"),
            challenges = listOf("Illusions", "Disappointment", "Deception", "Unrealistic expectations", "Boundary issues")
        ),
        "Sun-Neptune-Trine" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Neptune",
            aspect = "Trine",
            interpretation = "Flowing spiritual and creative connection. The Neptune person inspires the Sun person's creativity and compassion, while the Sun person helps Neptune manifest dreams. This aspect brings gentle spirituality, artistic collaboration, and intuitive understanding.",
            relationshipTheme = "Spiritual Harmony",
            strengths = listOf("Spiritual bond", "Creativity", "Compassion", "Intuitive understanding", "Artistic flow"),
            challenges = listOf("May be too idealistic", "Avoiding reality", "Lack of boundaries")
        ),
        "Sun-Neptune-Square" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Neptune",
            aspect = "Square",
            interpretation = "Confusing, dissolving dynamic. The Neptune person may deceive or confuse the Sun person, while the Sun person feels their identity dissolving. This challenging aspect creates illusions, disappointments, and questions about who you really are with each other.",
            relationshipTheme = "Dissolving Illusions",
            strengths = listOf("Spiritual lessons", "Compassion development", "Letting go of ego", "Artistic sensitivity"),
            challenges = listOf("Deception", "Confusion", "Disappointment", "Lost boundaries", "Victim/savior dynamics")
        ),

        // Sun-Pluto Aspects - Transformation and Power
        "Sun-Pluto-Conjunction" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Pluto",
            aspect = "Conjunction",
            interpretation = "Intense, transformative connection. The Pluto person profoundly transforms the Sun person's sense of identity, while the Sun person brings Pluto's power to light. This aspect creates obsessive attraction, deep bonding, and potential power struggles.",
            relationshipTheme = "Transformative Power",
            strengths = listOf("Deep bonding", "Transformation", "Empowerment", "Intensity", "Healing"),
            challenges = listOf("Power struggles", "Obsession", "Control", "Jealousy", "Manipulation")
        ),
        "Sun-Pluto-Trine" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Pluto",
            aspect = "Trine",
            interpretation = "Flowing transformation and empowerment. The Pluto person helps the Sun person access personal power without force, while the Sun person trusts Pluto's intensity. This aspect creates deep, empowering relationships with natural psychological insight.",
            relationshipTheme = "Natural Empowerment",
            strengths = listOf("Empowerment", "Deep understanding", "Transformation", "Psychological insight", "Strength together"),
            challenges = listOf("May be too intense", "Difficulty with lightness", "Deep focus")
        ),
        "Sun-Pluto-Square" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Pluto",
            aspect = "Square",
            interpretation = "Explosive power struggles and transformation. The Pluto person may try to control or transform the Sun person forcefully, while the Sun person resists or fights back. This volatile aspect creates intense attraction but dangerous power dynamics.",
            relationshipTheme = "Power Struggles",
            strengths = listOf("Transformation through crisis", "Empowerment through challenge", "Depth", "Breaking patterns"),
            challenges = listOf("Control battles", "Manipulation", "Obsession", "Destruction", "Abuse potential")
        ),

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

        // Mars-Jupiter Aspects - Action and Expansion
        "Mars-Jupiter-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Jupiter",
            aspect = "Conjunction",
            interpretation = "Energizing, adventurous connection. The Jupiter person expands the Mars person's drive and ambition, while the Mars person activates Jupiter's enthusiasm. This aspect creates mutual motivation for adventure, accomplishment, and taking risks together.",
            relationshipTheme = "Adventurous Drive",
            strengths = listOf("Mutual motivation", "Adventure", "Confidence", "Accomplishment", "Enthusiasm"),
            challenges = listOf("Over-confidence", "Recklessness", "Excess", "Over-reaching")
        ),
        "Mars-Jupiter-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Jupiter",
            aspect = "Trine",
            interpretation = "Flowing energy and optimistic action. The Jupiter person naturally supports the Mars person's initiatives, while the Mars person energizes Jupiter's expansion. This aspect creates easy accomplishment, shared adventures, and mutual encouragement.",
            relationshipTheme = "Flowing Success",
            strengths = listOf("Easy success", "Shared adventures", "Confidence", "Mutual encouragement", "Optimistic action"),
            challenges = listOf("May take for granted", "Over-confidence", "Recklessness")
        ),

        // Mars-Saturn Aspects - Action and Discipline
        "Mars-Saturn-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Saturn",
            aspect = "Conjunction",
            interpretation = "Disciplined, controlled energy dynamic. The Saturn person restricts or channels the Mars person's drive, while the Mars person activates Saturn's sense of responsibility. This aspect creates disciplined accomplishment or frustration and blocked energy.",
            relationshipTheme = "Controlled Energy",
            strengths = listOf("Discipline", "Controlled action", "Long-term building", "Patience", "Strategic planning"),
            challenges = listOf("Frustration", "Blocked energy", "Mars feels restricted", "Anger at limits", "Coldness")
        ),
        "Mars-Saturn-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Saturn",
            aspect = "Trine",
            interpretation = "Harmonious discipline and productive energy. The Saturn person helps the Mars person channel energy productively, while the Mars person energizes Saturn's plans. This aspect creates steady, strategic accomplishment together.",
            relationshipTheme = "Strategic Action",
            strengths = listOf("Productive energy", "Discipline", "Strategic action", "Steady progress", "Mutual respect"),
            challenges = listOf("May lack spontaneity", "Too cautious", "Controlled")
        ),
        "Mars-Saturn-Square" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Saturn",
            aspect = "Square",
            interpretation = "Frustrating energy blockage and conflict. The Saturn person blocks or criticizes the Mars person's actions, while the Mars person rebels against Saturn's restrictions. This difficult aspect creates anger, frustration, and power struggles.",
            relationshipTheme = "Blocked Energy",
            strengths = listOf("Learning discipline", "Patience development", "Overcoming obstacles", "Strength through resistance"),
            challenges = listOf("Frustration", "Anger", "Blocked action", "Criticism", "Feeling inadequate", "Resentment")
        ),

        // Mercury-Jupiter Aspects - Mental Expansion
        "Mercury-Jupiter-Conjunction" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Jupiter",
            aspect = "Conjunction",
            interpretation = "Optimistic, expansive communication. The Jupiter person encourages and expands the Mercury person's thinking, while the Mercury person articulates Jupiter's philosophy. This aspect creates enthusiastic discussions, shared learning, and intellectual optimism.",
            relationshipTheme = "Expansive Mind",
            strengths = listOf("Optimistic thinking", "Intellectual growth", "Enthusiastic discussions", "Shared learning", "Big ideas"),
            challenges = listOf("Over-promising", "Exaggeration", "Unrealistic ideas", "Lack of focus")
        ),
        "Mercury-Jupiter-Trine" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Jupiter",
            aspect = "Trine",
            interpretation = "Flowing intellectual growth and optimistic communication. The Jupiter person naturally supports the Mercury person's ideas and learning, while the Mercury person helps Jupiter articulate wisdom. This aspect creates easy learning together and shared philosophy.",
            relationshipTheme = "Natural Learning",
            strengths = listOf("Easy learning", "Intellectual harmony", "Shared philosophy", "Optimistic communication", "Wisdom sharing"),
            challenges = listOf("May be too optimistic", "Lack of critical thinking")
        ),
        "Mercury-Jupiter-Square" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Jupiter",
            aspect = "Square",
            interpretation = "Friction between details and big picture. The Jupiter person may dismiss the Mercury person's details as petty, while the Mercury person finds Jupiter's ideas impractical. Despite tension, this aspect can create ambitious intellectual projects.",
            relationshipTheme = "Details vs Vision",
            strengths = listOf("Balancing perspectives", "Ambitious thinking", "Growth through debate", "Expanding ideas"),
            challenges = listOf("Different scales of thinking", "Dismissiveness", "Impractical ideas", "Missing details")
        ),

        // Mercury-Saturn Aspects - Mental Structure
        "Mercury-Saturn-Conjunction" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Saturn",
            aspect = "Conjunction",
            interpretation = "Serious, structured communication. The Saturn person brings discipline and realism to the Mercury person's thinking, while the Mercury person articulates Saturn's wisdom. This aspect creates serious discussions, practical thinking, but potential criticism.",
            relationshipTheme = "Structured Thinking",
            strengths = listOf("Practical thinking", "Serious discussions", "Realistic plans", "Disciplined learning", "Wisdom"),
            challenges = listOf("Criticism", "Pessimism", "Mercury feels stupid", "Heavy conversations", "Discouragement")
        ),
        "Mercury-Saturn-Trine" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Saturn",
            aspect = "Trine",
            interpretation = "Harmonious mental discipline and practical thinking. The Saturn person helps the Mercury person think more carefully and realistically, while the Mercury person brings clarity to Saturn's plans. This aspect creates productive, structured communication.",
            relationshipTheme = "Productive Communication",
            strengths = listOf("Practical plans", "Structured thinking", "Careful communication", "Realistic ideas", "Productive discussions"),
            challenges = listOf("May lack creativity", "Too serious", "Cautious thinking")
        ),
        "Mercury-Saturn-Square" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Saturn",
            aspect = "Square",
            interpretation = "Difficult mental dynamic with criticism. The Saturn person criticizes or dismisses the Mercury person's ideas, while the Mercury person feels intellectually inadequate. This challenging aspect requires learning to communicate with authority.",
            relationshipTheme = "Mental Criticism",
            strengths = listOf("Learning discipline", "Developing precision", "Overcoming doubt", "Mental strength"),
            challenges = listOf("Harsh criticism", "Feeling stupid", "Communication blocks", "Intellectual intimidation", "Discouragement")
        ),

        // Mercury-Uranus Aspects - Mental Innovation
        "Mercury-Uranus-Conjunction" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Uranus",
            aspect = "Conjunction",
            interpretation = "Electric, innovative mental connection. The Uranus person brings breakthrough insights and original thinking to the Mercury person, while the Mercury person articulates Uranus's genius. This aspect creates exciting, unconventional intellectual exchange.",
            relationshipTheme = "Breakthrough Thinking",
            strengths = listOf("Original ideas", "Intellectual excitement", "Innovation", "Breakthrough insights", "Unconventional thinking"),
            challenges = listOf("Scattered thinking", "Restlessness", "Too unconventional", "Impractical ideas", "Instability")
        ),
        "Mercury-Uranus-Trine" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Uranus",
            aspect = "Trine",
            interpretation = "Flowing innovation and progressive thinking. The Uranus person inspires the Mercury person's originality without disruption, while the Mercury person communicates Uranus's insights clearly. This aspect creates progressive, innovative intellectual connections.",
            relationshipTheme = "Progressive Ideas",
            strengths = listOf("Progressive thinking", "Easy innovation", "Original communication", "Intellectual freedom", "Fresh perspectives"),
            challenges = listOf("May lack depth", "Too detached", "Impractical")
        ),
        "Mercury-Uranus-Square" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Uranus",
            aspect = "Square",
            interpretation = "Disruptive mental dynamics. The Uranus person's erratic thinking disrupts the Mercury person's mental processes, while the Mercury person finds Uranus unreliable. Despite challenges, this aspect can spark original insights through friction.",
            relationshipTheme = "Mental Disruption",
            strengths = listOf("Breaking mental patterns", "Original insights", "Awakening", "Innovation through friction"),
            challenges = listOf("Communication chaos", "Unreliability", "Mental instability", "Misunderstandings", "Erratic ideas")
        ),

        // Mercury-Neptune Aspects - Intuitive Communication
        "Mercury-Neptune-Conjunction" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Neptune",
            aspect = "Conjunction",
            interpretation = "Mystical, intuitive mental connection. The Neptune person brings spiritual and creative inspiration to the Mercury person's thinking, while the Mercury person articulates Neptune's dreams. This aspect creates psychic communication but risks confusion and deception.",
            relationshipTheme = "Psychic Communication",
            strengths = listOf("Intuitive understanding", "Creative inspiration", "Spiritual discussions", "Psychic connection", "Artistic collaboration"),
            challenges = listOf("Confusion", "Miscommunication", "Deception", "Unclear thinking", "Fantasy vs reality")
        ),
        "Mercury-Neptune-Trine" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Neptune",
            aspect = "Trine",
            interpretation = "Flowing intuitive and creative communication. The Neptune person inspires the Mercury person's imagination and compassion, while the Mercury person helps Neptune communicate dreams. This aspect creates artistic, spiritual intellectual connections.",
            relationshipTheme = "Creative Communication",
            strengths = listOf("Creative thinking", "Intuitive communication", "Spiritual rapport", "Artistic collaboration", "Imagination"),
            challenges = listOf("May avoid reality", "Idealistic thinking", "Unclear boundaries")
        ),
        "Mercury-Neptune-Square" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Neptune",
            aspect = "Square",
            interpretation = "Confusing, deceptive communication. The Neptune person may confuse or deceive the Mercury person, while the Mercury person struggles to pin Neptune down. This challenging aspect creates miscommunication, lies, or unrealistic thinking.",
            relationshipTheme = "Mental Confusion",
            strengths = listOf("Spiritual lessons", "Developing intuition", "Compassionate thinking", "Creative problem-solving"),
            challenges = listOf("Lies", "Deception", "Confusion", "Miscommunication", "Unrealistic ideas", "Mental fog")
        ),

        // Mercury-Pluto Aspects - Deep Mental Transformation
        "Mercury-Pluto-Conjunction" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Pluto",
            aspect = "Conjunction",
            interpretation = "Intense, transformative mental connection. The Pluto person profoundly impacts the Mercury person's thinking and perception, while the Mercury person articulates Pluto's depth. This aspect creates psychological insight, deep conversations, or mental manipulation.",
            relationshipTheme = "Mental Transformation",
            strengths = listOf("Deep conversations", "Psychological insight", "Transformative thinking", "Uncovering truth", "Mental power"),
            challenges = listOf("Mental manipulation", "Obsessive thinking", "Power through words", "Intimidation", "Secrets")
        ),
        "Mercury-Pluto-Trine" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Pluto",
            aspect = "Trine",
            interpretation = "Flowing depth and psychological insight. The Pluto person helps the Mercury person access deeper truths naturally, while the Mercury person articulates Pluto's insights. This aspect creates powerful, transformative intellectual connections.",
            relationshipTheme = "Deep Understanding",
            strengths = listOf("Psychological depth", "Deep understanding", "Transformative conversations", "Uncovering truth", "Mental empowerment"),
            challenges = listOf("May be too intense", "Difficulty with small talk", "Deep focus")
        ),
        "Mercury-Pluto-Square" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Pluto",
            aspect = "Square",
            interpretation = "Power struggles through communication. The Pluto person may manipulate or intimidate the Mercury person mentally, while the Mercury person feels controlled through words. This volatile aspect creates intense debates or mental abuse potential.",
            relationshipTheme = "Mental Power Games",
            strengths = listOf("Transformation through conflict", "Deep insights", "Breaking mental patterns", "Empowerment after struggle"),
            challenges = listOf("Mental manipulation", "Intimidation", "Obsessive thoughts", "Control through words", "Verbal abuse potential")
        ),

        // Additional Venus-Mars outer planet aspects
        "Venus-Jupiter-Square" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Jupiter",
            aspect = "Square",
            interpretation = "Friction between love and excess. The Jupiter person may overwhelm the Venus person with too much affection or unrealistic expectations, while the Venus person can't match Jupiter's expansiveness. Despite tension, this aspect brings generosity and growth in love.",
            relationshipTheme = "Excessive Love",
            strengths = listOf("Generous affection", "Growth in love", "Optimism", "Celebration"),
            challenges = listOf("Excess", "Unrealistic expectations", "Over-indulgence", "Taking for granted")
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
        "Venus-Neptune-Square" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Neptune",
            aspect = "Square",
            interpretation = "Romantic illusions and disappointment. The Neptune person idealizes or deceives the Venus person in love, while the Venus person projects fantasies onto Neptune. This challenging aspect creates beautiful illusions followed by painful disillusionment.",
            relationshipTheme = "Romantic Illusion",
            strengths = listOf("Spiritual love lessons", "Compassion development", "Artistic romance", "Unconditional love potential"),
            challenges = listOf("Deception", "Illusions", "Disappointment", "Unrealistic love", "Victim/savior dynamics", "Affairs")
        ),
        "Mars-Uranus-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Uranus",
            aspect = "Conjunction",
            interpretation = "Explosive, exciting energy connection. The Uranus person electrifies the Mars person's drive and desire, while the Mars person activates Uranus's rebellious energy. This aspect creates exciting, impulsive action but potential accidents or sudden breakups.",
            relationshipTheme = "Electric Action",
            strengths = listOf("Excitement", "Innovation", "Breakthrough action", "Liberation", "Authentic expression"),
            challenges = listOf("Impulsiveness", "Accidents", "Instability", "Recklessness", "Sudden conflicts")
        ),
        "Mars-Uranus-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Uranus",
            aspect = "Trine",
            interpretation = "Flowing innovation and liberated action. The Uranus person inspires the Mars person to act authentically and originally, while the Mars person energizes Uranus's innovations. This aspect creates progressive, exciting action together.",
            relationshipTheme = "Progressive Action",
            strengths = listOf("Original action", "Innovation", "Freedom", "Excitement", "Authentic expression"),
            challenges = listOf("May lack follow-through", "Too impulsive", "Unstable")
        ),
        "Mars-Uranus-Square" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Uranus",
            aspect = "Square",
            interpretation = "Volatile, accident-prone energy. The Uranus person's erratic energy disrupts the Mars person's actions, while the Mars person triggers Uranus's rebellious outbursts. This dangerous aspect creates sudden conflicts, accidents, or explosive breakups.",
            relationshipTheme = "Explosive Conflict",
            strengths = listOf("Breaking patterns", "Liberation", "Authentic action", "Awakening"),
            challenges = listOf("Accidents", "Explosive fights", "Sudden endings", "Recklessness", "Instability", "Violence potential")
        ),
        "Mars-Neptune-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Neptune",
            aspect = "Conjunction",
            interpretation = "Confusing, spiritual energy connection. The Neptune person dissolves or confuses the Mars person's drive and desire, while the Mars person tries to activate Neptune's dreams. This aspect creates spiritual action, artistic collaboration, or loss of direction.",
            relationshipTheme = "Spiritual Action",
            strengths = listOf("Spiritual action", "Artistic collaboration", "Compassionate drive", "Selfless action", "Creative energy"),
            challenges = listOf("Confusion", "Loss of direction", "Deception", "Passive-aggression", "Victim/savior dynamics")
        ),
        "Mars-Neptune-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Neptune",
            aspect = "Trine",
            interpretation = "Flowing spiritual and creative energy. The Neptune person inspires the Mars person's compassion and creativity in action, while the Mars person helps Neptune manifest dreams. This aspect creates artistic, spiritual action together.",
            relationshipTheme = "Creative Flow",
            strengths = listOf("Artistic action", "Spiritual energy", "Compassionate drive", "Creative collaboration", "Inspired action"),
            challenges = listOf("May lack boundaries", "Too idealistic", "Avoiding conflict")
        ),
        "Mars-Neptune-Square" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Neptune",
            aspect = "Square",
            interpretation = "Confusing, passive-aggressive dynamics. The Neptune person undermines or confuses the Mars person's actions, while the Mars person feels frustrated by Neptune's evasiveness. This challenging aspect creates passive-aggression, deception, or victim dynamics.",
            relationshipTheme = "Passive Aggression",
            strengths = listOf("Spiritual lessons", "Developing compassion", "Releasing anger", "Creative problem-solving"),
            challenges = listOf("Passive-aggression", "Deception", "Confusion", "Undermining", "Victim/savior", "Sexual deception")
        ),
        "Mars-Pluto-Conjunction" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Pluto",
            aspect = "Conjunction",
            interpretation = "Explosive, transformative power connection. The Pluto person profoundly transforms the Mars person's drive and sexuality, while the Mars person triggers Pluto's power. This intense aspect creates obsessive passion, empowerment, or violence potential.",
            relationshipTheme = "Power Passion",
            strengths = listOf("Powerful passion", "Transformation", "Empowerment", "Intense sexuality", "Accomplishment"),
            challenges = listOf("Violence potential", "Obsession", "Power struggles", "Destruction", "Control battles", "Abuse risk")
        ),
        "Mars-Pluto-Trine" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Pluto",
            aspect = "Trine",
            interpretation = "Flowing power and transformative action. The Pluto person empowers the Mars person's drive naturally, while the Mars person activates Pluto's transformation. This aspect creates powerful, accomplishing energy together with intense sexuality.",
            relationshipTheme = "Empowered Action",
            strengths = listOf("Powerful action", "Empowerment", "Accomplishment", "Intense sexuality", "Transformation"),
            challenges = listOf("May be too intense", "Difficulty relaxing", "Power focus")
        ),
        "Mars-Pluto-Square" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Pluto",
            aspect = "Square",
            interpretation = "Dangerous power struggles and potential violence. The Pluto person tries to control the Mars person's actions and sexuality, while the Mars person fights back aggressively. This volatile aspect creates explosive conflicts and abuse potential.",
            relationshipTheme = "Violent Power Battles",
            strengths = listOf("Transformation through crisis", "Empowerment after struggle", "Breaking patterns", "Depth"),
            challenges = listOf("Violence potential", "Abuse risk", "Control battles", "Explosive rage", "Destruction", "Obsession")
        ),

        // ========== SEXTILE ASPECTS - Opportunity and Growth ==========

        // Sun-Jupiter Sextile
        "Sun-Jupiter-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Jupiter",
            aspect = "Sextile",
            interpretation = "Supportive growth and positive encouragement. The Jupiter person gently expands the Sun person's confidence and opportunities when actively engaged. This aspect creates easy optimism and mutual support with conscious effort.",
            relationshipTheme = "Growing Confidence",
            strengths = listOf("Positive support", "Growth opportunities", "Optimistic outlook", "Mutual encouragement", "Shared adventures"),
            challenges = listOf("Requires conscious effort", "May not activate without intention", "Can be too comfortable")
        ),

        // Sun-Saturn Sextile
        "Sun-Saturn-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Saturn",
            aspect = "Sextile",
            interpretation = "Supportive structure and realistic growth. The Saturn person offers practical guidance to the Sun person's goals when invited. This aspect creates steady, mature support with active collaboration.",
            relationshipTheme = "Practical Support",
            strengths = listOf("Realistic guidance", "Steady progress", "Mutual respect", "Practical help", "Long-term support"),
            challenges = listOf("Needs active engagement", "May feel too practical", "Requires effort")
        ),

        // Sun-Uranus Sextile
        "Sun-Uranus-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Uranus",
            aspect = "Sextile",
            interpretation = "Stimulating innovation and fresh perspectives. The Uranus person brings exciting new ideas to the Sun person's identity with conscious engagement. This aspect creates progressive growth through mutual openness.",
            relationshipTheme = "Innovative Growth",
            strengths = listOf("Fresh perspectives", "Innovation", "Intellectual stimulation", "Progressive thinking", "Mutual growth"),
            challenges = listOf("Requires openness", "May not activate spontaneously", "Needs conscious effort")
        ),

        // Sun-Neptune Sextile
        "Sun-Neptune-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Neptune",
            aspect = "Sextile",
            interpretation = "Gentle spiritual inspiration and creative support. The Neptune person offers artistic and compassionate insights to the Sun person when welcomed. This aspect creates subtle spiritual growth with intention.",
            relationshipTheme = "Creative Inspiration",
            strengths = listOf("Spiritual support", "Creative inspiration", "Compassion", "Artistic collaboration", "Gentle growth"),
            challenges = listOf("Subtle influence", "Requires conscious attention", "May be overlooked")
        ),

        // Sun-Pluto Sextile
        "Sun-Pluto-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Pluto",
            aspect = "Sextile",
            interpretation = "Gradual empowerment and gentle transformation. The Pluto person offers powerful insights to the Sun person's growth when invited. This aspect creates deep personal development through willing engagement.",
            relationshipTheme = "Empowering Growth",
            strengths = listOf("Gradual empowerment", "Deep insights", "Personal transformation", "Psychological growth", "Mutual strength"),
            challenges = listOf("Requires openness to depth", "May not activate without intention", "Needs trust")
        ),

        // Moon-Jupiter Sextile
        "Moon-Jupiter-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Jupiter",
            aspect = "Sextile",
            interpretation = "Gentle emotional uplift and optimistic support. The Jupiter person encourages the Moon person's emotional well-being with conscious care. This aspect creates comfortable emotional growth when nurtured.",
            relationshipTheme = "Emotional Uplift",
            strengths = listOf("Emotional encouragement", "Optimistic support", "Comfort", "Growth together", "Mutual joy"),
            challenges = listOf("Requires active nurturing", "May feel too easy", "Needs engagement")
        ),

        // Moon-Saturn Sextile
        "Moon-Saturn-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Saturn",
            aspect = "Sextile",
            interpretation = "Gentle emotional grounding and supportive structure. The Saturn person provides steady emotional security to the Moon person when trusted. This aspect creates mature emotional support with mutual effort.",
            relationshipTheme = "Emotional Security",
            strengths = listOf("Emotional stability", "Gentle grounding", "Steady support", "Mature care", "Reliable comfort"),
            challenges = listOf("Needs trust to develop", "May feel restrained", "Requires effort")
        ),

        // Moon-Uranus Sextile
        "Moon-Uranus-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Uranus",
            aspect = "Sextile",
            interpretation = "Refreshing emotional freedom and gentle awakening. The Uranus person brings fresh emotional perspectives to the Moon person with openness. This aspect creates progressive emotional growth through conscious exploration.",
            relationshipTheme = "Emotional Renewal",
            strengths = listOf("Emotional freshness", "Gentle freedom", "Progressive feelings", "Mutual openness", "Exciting growth"),
            challenges = listOf("Requires openness to change", "May not manifest spontaneously", "Needs engagement")
        ),

        // Moon-Neptune Sextile
        "Moon-Neptune-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Neptune",
            aspect = "Sextile",
            interpretation = "Gentle psychic empathy and spiritual emotional connection. The Neptune person offers intuitive understanding to the Moon person when welcomed. This aspect creates subtle emotional and spiritual bonding with conscious attention.",
            relationshipTheme = "Intuitive Connection",
            strengths = listOf("Psychic empathy", "Spiritual bonding", "Compassion", "Artistic sensitivity", "Gentle understanding"),
            challenges = listOf("Subtle connection", "May be overlooked", "Requires conscious attention")
        ),

        // Moon-Pluto Sextile
        "Moon-Pluto-Sextile" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Pluto",
            aspect = "Sextile",
            interpretation = "Gradual emotional transformation and gentle empowerment. The Pluto person offers deep emotional healing to the Moon person through trust. This aspect creates profound emotional growth with willing participation.",
            relationshipTheme = "Emotional Healing",
            strengths = listOf("Gentle transformation", "Emotional healing", "Deep trust", "Empowerment", "Psychological insight"),
            challenges = listOf("Requires emotional openness", "Needs trust", "May not activate without intention")
        ),

        // Venus-Jupiter Sextile
        "Venus-Jupiter-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Jupiter",
            aspect = "Sextile",
            interpretation = "Gentle romantic generosity and growing affection. The Jupiter person expands the Venus person's capacity for joy and love with conscious engagement. This aspect creates pleasant romantic growth when nurtured.",
            relationshipTheme = "Growing Affection",
            strengths = listOf("Romantic generosity", "Growing love", "Joyful connection", "Mutual celebration", "Comfortable romance"),
            challenges = listOf("Requires active engagement", "May feel too comfortable", "Needs conscious effort")
        ),

        // Venus-Saturn Sextile
        "Venus-Saturn-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Saturn",
            aspect = "Sextile",
            interpretation = "Gradual commitment and stable affection. The Saturn person offers steady, reliable love to the Venus person through trust. This aspect creates mature romantic bonds with mutual effort.",
            relationshipTheme = "Stable Romance",
            strengths = listOf("Steady affection", "Growing commitment", "Reliable love", "Mature romance", "Long-term potential"),
            challenges = listOf("Needs time to develop", "May lack initial passion", "Requires patience")
        ),

        // Venus-Uranus Sextile
        "Venus-Uranus-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Uranus",
            aspect = "Sextile",
            interpretation = "Refreshing romantic innovation and gentle excitement. The Uranus person brings fresh romantic energy to the Venus person with openness. This aspect creates progressive love through conscious exploration.",
            relationshipTheme = "Fresh Romance",
            strengths = listOf("Romantic freshness", "Gentle excitement", "Innovation", "Mutual freedom", "Progressive love"),
            challenges = listOf("Requires openness", "May not manifest without effort", "Needs conscious engagement")
        ),

        // Venus-Neptune Sextile
        "Venus-Neptune-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Neptune",
            aspect = "Sextile",
            interpretation = "Gentle romantic idealism and spiritual affection. The Neptune person offers compassionate, artistic love to the Venus person when welcomed. This aspect creates subtle romantic and spiritual connection with attention.",
            relationshipTheme = "Gentle Idealism",
            strengths = listOf("Spiritual romance", "Compassionate love", "Artistic affection", "Gentle connection", "Subtle beauty"),
            challenges = listOf("Subtle influence", "May be overlooked", "Requires conscious attention")
        ),

        // Venus-Pluto Sextile
        "Venus-Pluto-Sextile" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Pluto",
            aspect = "Sextile",
            interpretation = "Gradual romantic transformation and deepening passion. The Pluto person offers powerful romantic growth to the Venus person through trust. This aspect creates deep love with willing participation.",
            relationshipTheme = "Deepening Love",
            strengths = listOf("Deep romantic growth", "Transformative love", "Growing passion", "Empowerment", "Intense intimacy"),
            challenges = listOf("Requires emotional openness", "Needs trust to develop", "May not activate without intention")
        ),

        // Mars-Jupiter Sextile
        "Mars-Jupiter-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Jupiter",
            aspect = "Sextile",
            interpretation = "Supportive action and growing confidence. The Jupiter person encourages the Mars person's initiatives with conscious support. This aspect creates mutual motivation and accomplishment through effort.",
            relationshipTheme = "Motivated Action",
            strengths = listOf("Mutual motivation", "Supportive action", "Growing confidence", "Shared goals", "Positive energy"),
            challenges = listOf("Requires active engagement", "May not manifest without effort", "Needs conscious support")
        ),

        // Mars-Saturn Sextile
        "Mars-Saturn-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Saturn",
            aspect = "Sextile",
            interpretation = "Constructive discipline and productive action. The Saturn person helps the Mars person channel energy effectively with trust. This aspect creates steady accomplishment through mutual effort.",
            relationshipTheme = "Productive Discipline",
            strengths = listOf("Constructive action", "Productive discipline", "Steady progress", "Mutual respect", "Strategic planning"),
            challenges = listOf("Needs trust to develop", "May feel restrictive", "Requires patience")
        ),

        // Mars-Uranus Sextile
        "Mars-Uranus-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Uranus",
            aspect = "Sextile",
            interpretation = "Innovative action and refreshing energy. The Uranus person inspires the Mars person's originality with openness. This aspect creates progressive action through conscious collaboration.",
            relationshipTheme = "Innovative Drive",
            strengths = listOf("Original action", "Innovative energy", "Fresh approaches", "Mutual inspiration", "Progressive drive"),
            challenges = listOf("Requires openness to change", "May not manifest spontaneously", "Needs engagement")
        ),

        // Mars-Neptune Sextile
        "Mars-Neptune-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Neptune",
            aspect = "Sextile",
            interpretation = "Gentle creative action and spiritual drive. The Neptune person offers compassionate, artistic motivation to the Mars person when welcomed. This aspect creates inspired action with conscious intention.",
            relationshipTheme = "Inspired Action",
            strengths = listOf("Creative drive", "Spiritual action", "Compassionate motivation", "Artistic collaboration", "Inspired energy"),
            challenges = listOf("Subtle influence", "May lack direction", "Requires conscious focus")
        ),

        // Mars-Pluto Sextile
        "Mars-Pluto-Sextile" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Pluto",
            aspect = "Sextile",
            interpretation = "Gradual empowerment and transformative action. The Pluto person offers powerful motivation to the Mars person through trust. This aspect creates deep accomplishment with willing effort.",
            relationshipTheme = "Empowered Drive",
            strengths = listOf("Growing power", "Transformative action", "Deep motivation", "Accomplishment", "Strategic intensity"),
            challenges = listOf("Requires trust", "Needs conscious engagement", "May not activate without intention")
        ),

        // Mercury-Jupiter Sextile
        "Mercury-Jupiter-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Jupiter",
            aspect = "Sextile",
            interpretation = "Supportive intellectual growth and optimistic communication. The Jupiter person expands the Mercury person's thinking with conscious encouragement. This aspect creates positive learning through active engagement.",
            relationshipTheme = "Intellectual Growth",
            strengths = listOf("Learning together", "Optimistic thinking", "Supportive communication", "Shared ideas", "Positive discussions"),
            challenges = listOf("Requires active engagement", "May not manifest without effort", "Needs conscious communication")
        ),

        // Mercury-Saturn Sextile
        "Mercury-Saturn-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Saturn",
            aspect = "Sextile",
            interpretation = "Constructive mental discipline and practical thinking. The Saturn person offers realistic guidance to the Mercury person's ideas with trust. This aspect creates productive communication through mutual effort.",
            relationshipTheme = "Practical Wisdom",
            strengths = listOf("Practical communication", "Mental discipline", "Realistic thinking", "Productive discussions", "Careful planning"),
            challenges = listOf("Needs trust to develop", "May feel limiting", "Requires patience")
        ),

        // Mercury-Uranus Sextile
        "Mercury-Uranus-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Uranus",
            aspect = "Sextile",
            interpretation = "Stimulating intellectual innovation and fresh ideas. The Uranus person brings original thinking to the Mercury person with openness. This aspect creates progressive communication through conscious exploration.",
            relationshipTheme = "Innovative Thinking",
            strengths = listOf("Original ideas", "Intellectual stimulation", "Fresh perspectives", "Progressive thinking", "Mutual inspiration"),
            challenges = listOf("Requires openness", "May not manifest spontaneously", "Needs engagement")
        ),

        // Mercury-Neptune Sextile
        "Mercury-Neptune-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Neptune",
            aspect = "Sextile",
            interpretation = "Gentle intuitive communication and creative thinking. The Neptune person offers artistic, spiritual insights to the Mercury person when welcomed. This aspect creates subtle mental and spiritual connection with attention.",
            relationshipTheme = "Intuitive Ideas",
            strengths = listOf("Intuitive communication", "Creative thinking", "Spiritual rapport", "Artistic ideas", "Compassionate understanding"),
            challenges = listOf("Subtle influence", "May be overlooked", "Requires conscious attention")
        ),

        // Mercury-Pluto Sextile
        "Mercury-Pluto-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Pluto",
            aspect = "Sextile",
            interpretation = "Gradual mental transformation and deepening insight. The Pluto person offers powerful psychological understanding to the Mercury person through trust. This aspect creates profound mental growth with willing participation.",
            relationshipTheme = "Deep Insight",
            strengths = listOf("Psychological insight", "Deep understanding", "Transformative thinking", "Growing wisdom", "Mental empowerment"),
            challenges = listOf("Requires openness to depth", "Needs trust", "May not activate without intention")
        ),

        // ========== OPPOSITION ASPECTS - Attraction and Balance ==========

        // Sun-Jupiter Opposition
        "Sun-Jupiter-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Jupiter",
            aspect = "Opposition",
            interpretation = "Magnetic attraction between ego and expansion. The Jupiter person sees the Sun person as someone to inspire and grow, while the Sun person sees Jupiter as the embodiment of optimism. This polarity creates mutual fascination but potential excess or over-extension.",
            relationshipTheme = "Excessive Attraction",
            strengths = listOf("Strong initial attraction", "Mutual inspiration", "Complementary energies", "Learning from each other", "Growth potential"),
            challenges = listOf("Over-promising", "Excessive indulgence", "Different priorities", "Lack of boundaries", "Unrealistic expectations")
        ),

        // Sun-Saturn Opposition
        "Sun-Saturn-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Saturn",
            aspect = "Opposition",
            interpretation = "Polarized authority dynamics and karmic attraction. The Saturn person represents structure and limitation to the Sun person, while the Sun person embodies what Saturn must learn to support. This aspect creates powerful lessons through contrast.",
            relationshipTheme = "Karmic Authority",
            strengths = listOf("Complementary strengths", "Learning through contrast", "Maturity development", "Balancing freedom and responsibility", "Long-term potential"),
            challenges = listOf("Authority conflicts", "Sun feels restricted", "Saturn feels irresponsible", "Power struggles", "Criticism")
        ),

        // Sun-Uranus Opposition
        "Sun-Uranus-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Uranus",
            aspect = "Opposition",
            interpretation = "Electric attraction between identity and revolution. The Uranus person represents freedom and change to the Sun person, while the Sun person embodies what Uranus seeks to liberate. This aspect creates exciting but unstable dynamics.",
            relationshipTheme = "Revolutionary Polarity",
            strengths = listOf("Intense attraction", "Mutual awakening", "Complementary perspectives", "Liberation", "Excitement"),
            challenges = listOf("Instability", "Sudden changes", "Conflicting needs", "Unpredictability", "Commitment issues")
        ),

        // Sun-Neptune Opposition
        "Sun-Neptune-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Neptune",
            aspect = "Opposition",
            interpretation = "Mystical attraction between ego and dissolution. The Neptune person represents spiritual transcendence to the Sun person, while the Sun person gives form to Neptune's dreams. This aspect creates soulmate feelings but risks projection and disappointment.",
            relationshipTheme = "Mystical Projection",
            strengths = listOf("Spiritual attraction", "Soulmate feelings", "Complementary energies", "Artistic inspiration", "Compassionate bond"),
            challenges = listOf("Projection", "Disappointment", "Illusions", "Identity confusion", "Unrealistic idealization")
        ),

        // Sun-Pluto Opposition
        "Sun-Pluto-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Pluto",
            aspect = "Opposition",
            interpretation = "Intense magnetic attraction between ego and power. The Pluto person represents transformation and intensity to the Sun person, while the Sun person embodies what Pluto seeks to transform. This aspect creates obsessive attraction and power dynamics.",
            relationshipTheme = "Power Polarity",
            strengths = listOf("Magnetic attraction", "Deep transformation", "Complementary power", "Intense connection", "Mutual growth"),
            challenges = listOf("Power struggles", "Obsession", "Control battles", "Manipulation", "Intense conflicts")
        ),

        // Moon-Jupiter Opposition
        "Moon-Jupiter-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Jupiter",
            aspect = "Opposition",
            interpretation = "Emotional attraction between nurturing and expansion. The Jupiter person offers abundant emotional support to the Moon person, while the Moon person provides emotional grounding to Jupiter. This polarity creates warmth but potential emotional excess.",
            relationshipTheme = "Emotional Abundance",
            strengths = listOf("Emotional generosity", "Mutual support", "Complementary care", "Optimistic bond", "Warmth"),
            challenges = listOf("Over-indulgence", "Emotional excess", "Different emotional needs", "Taking for granted", "Lack of boundaries")
        ),

        // Moon-Saturn Opposition
        "Moon-Saturn-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Saturn",
            aspect = "Opposition",
            interpretation = "Polarized emotional dynamic between nurturing and structure. The Saturn person represents emotional control to the Moon person, while the Moon person embodies emotional needs Saturn must address. This karmic aspect creates difficult lessons.",
            relationshipTheme = "Emotional Polarity",
            strengths = listOf("Complementary emotional strengths", "Learning through contrast", "Maturity development", "Balancing emotion and logic"),
            challenges = listOf("Emotional coldness", "Moon feels rejected", "Saturn feels overwhelmed", "Criticism", "Emotional distance")
        ),

        // Moon-Uranus Opposition
        "Moon-Uranus-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Uranus",
            aspect = "Opposition",
            interpretation = "Electric emotional polarity between security and freedom. The Uranus person represents liberation from emotional patterns to the Moon person, while the Moon person embodies emotional needs Uranus resists. This aspect creates exciting but unstable emotional dynamics.",
            relationshipTheme = "Emotional Liberation",
            strengths = listOf("Exciting emotional connection", "Awakening", "Complementary needs", "Liberation", "Authenticity"),
            challenges = listOf("Emotional instability", "Sudden changes", "Conflicting needs for security vs freedom", "Unpredictability", "Commitment issues")
        ),

        // Moon-Neptune Opposition
        "Moon-Neptune-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Neptune",
            aspect = "Opposition",
            interpretation = "Mystical emotional polarity between feeling and transcendence. The Neptune person represents spiritual dissolution to the Moon person, while the Moon person embodies emotions Neptune seeks to transcend. This aspect creates psychic bonds but confusion.",
            relationshipTheme = "Psychic Polarity",
            strengths = listOf("Psychic connection", "Spiritual empathy", "Complementary sensitivity", "Compassion", "Artistic bond"),
            challenges = listOf("Codependency", "Emotional confusion", "Projection", "Boundary dissolution", "Victim/savior dynamics")
        ),

        // Moon-Pluto Opposition
        "Moon-Pluto-Opposition" to SynastryInterpretation(
            planet1 = "Moon",
            planet2 = "Pluto",
            aspect = "Opposition",
            interpretation = "Intense emotional polarity between nurturing and transformation. The Pluto person represents emotional power and depth to the Moon person, while the Moon person embodies vulnerable emotions Pluto seeks to transform. This aspect creates obsessive emotional bonds.",
            relationshipTheme = "Emotional Intensity",
            strengths = listOf("Deep emotional connection", "Transformative bond", "Complementary emotional power", "Intensity", "Healing potential"),
            challenges = listOf("Emotional manipulation", "Power struggles", "Obsession", "Control", "Volatile emotions")
        ),

        // Venus-Jupiter Opposition
        "Venus-Jupiter-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Jupiter",
            aspect = "Opposition",
            interpretation = "Abundant romantic polarity between love and expansion. The Jupiter person offers generous affection to the Venus person, while the Venus person provides beauty to Jupiter's optimism. This aspect creates warmth but potential romantic excess.",
            relationshipTheme = "Romantic Abundance",
            strengths = listOf("Generous love", "Mutual attraction", "Complementary affection", "Celebration", "Warmth"),
            challenges = listOf("Over-indulgence", "Romantic excess", "Different love styles", "Unrealistic expectations", "Taking for granted")
        ),

        // Venus-Saturn Opposition
        "Venus-Saturn-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Saturn",
            aspect = "Opposition",
            interpretation = "Polarized romantic dynamic between love and commitment. The Saturn person represents serious commitment to the Venus person, while the Venus person embodies affection Saturn must learn to express. This karmic aspect creates difficult romantic lessons.",
            relationshipTheme = "Love vs Duty",
            strengths = listOf("Complementary romantic strengths", "Learning through contrast", "Commitment potential", "Balancing love and responsibility"),
            challenges = listOf("Feeling unloved", "Coldness", "Rejection", "Different love needs", "Saturn feels burdened")
        ),

        // Venus-Uranus Opposition
        "Venus-Uranus-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Uranus",
            aspect = "Opposition",
            interpretation = "Electric romantic polarity between love and freedom. The Uranus person represents liberation in love to the Venus person, while the Venus person embodies connection Uranus resists. This aspect creates exciting but unstable romance.",
            relationshipTheme = "Love vs Freedom",
            strengths = listOf("Intense romantic attraction", "Excitement", "Complementary needs", "Authenticity", "Liberation"),
            challenges = listOf("Romantic instability", "Sudden changes", "Conflicting needs", "Commitment issues", "Unpredictability")
        ),

        // Venus-Neptune Opposition
        "Venus-Neptune-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Neptune",
            aspect = "Opposition",
            interpretation = "Mystical romantic polarity between love and idealization. The Neptune person represents spiritual love to the Venus person, while the Venus person embodies romance Neptune idealizes. This aspect creates soulmate illusions and romantic projection.",
            relationshipTheme = "Romantic Idealization",
            strengths = listOf("Soulmate feelings", "Spiritual romance", "Complementary love", "Artistic connection", "Compassion"),
            challenges = listOf("Illusions", "Disappointment", "Projection", "Unrealistic love", "Deception")
        ),

        // Venus-Pluto Opposition
        "Venus-Pluto-Opposition" to SynastryInterpretation(
            planet1 = "Venus",
            planet2 = "Pluto",
            aspect = "Opposition",
            interpretation = "Intense romantic polarity between love and transformation. The Pluto person represents passionate transformation to the Venus person, while the Venus person embodies love Pluto seeks to possess. This aspect creates obsessive romantic attraction.",
            relationshipTheme = "Passionate Possession",
            strengths = listOf("Magnetic attraction", "Deep passion", "Transformative love", "Intense intimacy", "Complementary power"),
            challenges = listOf("Obsession", "Jealousy", "Possessiveness", "Power games", "Control through love")
        ),

        // Mars-Jupiter Opposition
        "Mars-Jupiter-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Jupiter",
            aspect = "Opposition",
            interpretation = "Dynamic polarity between action and expansion. The Jupiter person encourages the Mars person's ambitions, while the Mars person energizes Jupiter's optimism. This aspect creates mutual motivation but potential recklessness.",
            relationshipTheme = "Ambitious Polarity",
            strengths = listOf("Mutual motivation", "Complementary drive", "Ambitious energy", "Confidence", "Shared goals"),
            challenges = listOf("Recklessness", "Over-reaching", "Different approaches", "Excessive risk-taking", "Lack of caution")
        ),

        // Mars-Saturn Opposition
        "Mars-Saturn-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Saturn",
            aspect = "Opposition",
            interpretation = "Polarized energy dynamic between drive and discipline. The Saturn person represents control to the Mars person, while the Mars person embodies action Saturn must manage. This aspect creates productive tension or frustration.",
            relationshipTheme = "Action vs Control",
            strengths = listOf("Complementary energy", "Learning balance", "Productive discipline", "Strategic action"),
            challenges = listOf("Frustration", "Blocked energy", "Anger", "Different approaches", "Power struggles")
        ),

        // Mars-Uranus Opposition
        "Mars-Uranus-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Uranus",
            aspect = "Opposition",
            interpretation = "Electric polarity between action and revolution. The Uranus person represents radical change to the Mars person, while the Mars person embodies direct action Uranus liberates. This volatile aspect creates excitement and sudden conflicts.",
            relationshipTheme = "Explosive Polarity",
            strengths = listOf("Intense energy", "Complementary action", "Liberation", "Excitement", "Breakthrough potential"),
            challenges = listOf("Volatility", "Accidents", "Sudden conflicts", "Unstable energy", "Recklessness")
        ),

        // Mars-Neptune Opposition
        "Mars-Neptune-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Neptune",
            aspect = "Opposition",
            interpretation = "Mystical polarity between action and dissolution. The Neptune person represents spiritual action to the Mars person, while the Mars person embodies direct drive Neptune confuses. This aspect creates creative collaboration or passive-aggressive dynamics.",
            relationshipTheme = "Action vs Confusion",
            strengths = listOf("Creative collaboration", "Spiritual action", "Complementary energy", "Artistic work", "Compassion"),
            challenges = listOf("Confusion", "Passive-aggression", "Lost direction", "Deception", "Victim/savior dynamics")
        ),

        // Mars-Pluto Opposition
        "Mars-Pluto-Opposition" to SynastryInterpretation(
            planet1 = "Mars",
            planet2 = "Pluto",
            aspect = "Opposition",
            interpretation = "Explosive power polarity between action and transformation. The Pluto person represents intense power to the Mars person, while the Mars person embodies direct action Pluto seeks to control. This dangerous aspect creates power battles.",
            relationshipTheme = "Power Opposition",
            strengths = listOf("Powerful energy", "Transformative action", "Complementary power", "Deep intensity", "Accomplishment potential"),
            challenges = listOf("Power struggles", "Violence potential", "Control battles", "Obsession", "Explosive conflicts")
        ),

        // Mercury-Jupiter Opposition
        "Mercury-Jupiter-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Jupiter",
            aspect = "Opposition",
            interpretation = "Intellectual polarity between details and big picture. The Jupiter person offers expansive thinking to the Mercury person, while the Mercury person provides practical details to Jupiter. This aspect creates learning through contrast.",
            relationshipTheme = "Details vs Vision",
            strengths = listOf("Complementary thinking", "Learning from each other", "Balanced perspectives", "Intellectual growth"),
            challenges = listOf("Different scales of thinking", "Mercury feels dismissed", "Jupiter seems impractical", "Communication friction")
        ),

        // Mercury-Saturn Opposition
        "Mercury-Saturn-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Saturn",
            aspect = "Opposition",
            interpretation = "Polarized mental dynamic between ideas and structure. The Saturn person represents critical thinking to the Mercury person, while the Mercury person embodies communication Saturn must discipline. This aspect creates mental tension.",
            relationshipTheme = "Ideas vs Structure",
            strengths = listOf("Complementary mental strengths", "Learning through contrast", "Balancing creativity and realism"),
            challenges = listOf("Harsh criticism", "Mercury feels inadequate", "Saturn feels frustrated", "Communication blocks", "Intellectual intimidation")
        ),

        // Mercury-Uranus Opposition
        "Mercury-Uranus-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Uranus",
            aspect = "Opposition",
            interpretation = "Electric mental polarity between logic and innovation. The Uranus person represents breakthrough thinking to the Mercury person, while the Mercury person embodies communication Uranus disrupts. This aspect creates exciting but chaotic mental dynamics.",
            relationshipTheme = "Logic vs Innovation",
            strengths = listOf("Complementary thinking", "Intellectual excitement", "Breakthrough insights", "Original ideas"),
            challenges = listOf("Mental instability", "Communication chaos", "Unpredictable ideas", "Misunderstandings", "Erratic thinking")
        ),

        // Mercury-Neptune Opposition
        "Mercury-Neptune-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Neptune",
            aspect = "Opposition",
            interpretation = "Mystical mental polarity between logic and intuition. The Neptune person represents psychic communication to the Mercury person, while the Mercury person embodies clarity Neptune dissolves. This aspect creates psychic bonds or mental confusion.",
            relationshipTheme = "Logic vs Intuition",
            strengths = listOf("Complementary mental approaches", "Psychic communication", "Creative thinking", "Spiritual rapport"),
            challenges = listOf("Confusion", "Miscommunication", "Deception", "Mercury feels deceived", "Neptune feels misunderstood")
        ),

        // Mercury-Pluto Opposition
        "Mercury-Pluto-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Pluto",
            aspect = "Opposition",
            interpretation = "Intense mental polarity between communication and transformation. The Pluto person represents deep psychological power to the Mercury person, while the Mercury person embodies ideas Pluto seeks to control. This aspect creates powerful debates or mental manipulation.",
            relationshipTheme = "Communication vs Power",
            strengths = listOf("Deep conversations", "Complementary mental power", "Psychological insight", "Transformative thinking"),
            challenges = listOf("Mental manipulation", "Power through words", "Intimidation", "Obsessive debates", "Control battles")
        )
    )
}