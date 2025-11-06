package com.julesmeister.orbitandchill.service.synastry.outer

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Sun aspects to outer planets (Jupiter, Saturn, Uranus, Neptune, Pluto)
 * These aspects bring expansion, structure, awakening, spirituality, and transformation to the core identity
 */
object SunOuterPlanetSynastry {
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
        "Sun-Jupiter-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Jupiter",
            aspect = "Sextile",
            interpretation = "Supportive growth and positive encouragement. The Jupiter person gently expands the Sun person's confidence and opportunities when actively engaged. This aspect creates easy optimism and mutual support with conscious effort.",
            relationshipTheme = "Growing Confidence",
            strengths = listOf("Positive support", "Growth opportunities", "Optimistic outlook", "Mutual encouragement", "Shared adventures"),
            challenges = listOf("Requires conscious effort", "May not activate without intention", "Can be too comfortable")
        ),
        "Sun-Jupiter-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Jupiter",
            aspect = "Opposition",
            interpretation = "Magnetic attraction between ego and expansion. The Jupiter person sees the Sun person as someone to inspire and grow, while the Sun person sees Jupiter as the embodiment of optimism. This polarity creates mutual fascination but potential excess or over-extension.",
            relationshipTheme = "Excessive Attraction",
            strengths = listOf("Strong initial attraction", "Mutual inspiration", "Complementary energies", "Learning from each other", "Growth potential"),
            challenges = listOf("Over-promising", "Excessive indulgence", "Different priorities", "Lack of boundaries", "Unrealistic expectations")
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
        "Sun-Saturn-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Saturn",
            aspect = "Sextile",
            interpretation = "Supportive structure and realistic growth. The Saturn person offers practical guidance to the Sun person's goals when invited. This aspect creates steady, mature support with active collaboration.",
            relationshipTheme = "Practical Support",
            strengths = listOf("Realistic guidance", "Steady progress", "Mutual respect", "Practical help", "Long-term support"),
            challenges = listOf("Needs active engagement", "May feel too practical", "Requires effort")
        ),
        "Sun-Saturn-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Saturn",
            aspect = "Opposition",
            interpretation = "Polarized authority dynamics and karmic attraction. The Saturn person represents structure and limitation to the Sun person, while the Sun person embodies what Saturn must learn to support. This aspect creates powerful lessons through contrast.",
            relationshipTheme = "Karmic Authority",
            strengths = listOf("Complementary strengths", "Learning through contrast", "Maturity development", "Balancing freedom and responsibility", "Long-term potential"),
            challenges = listOf("Authority conflicts", "Sun feels restricted", "Saturn feels irresponsible", "Power struggles", "Criticism")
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
        "Sun-Uranus-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Uranus",
            aspect = "Sextile",
            interpretation = "Stimulating innovation and fresh perspectives. The Uranus person brings exciting new ideas to the Sun person's identity with conscious engagement. This aspect creates progressive growth through mutual openness.",
            relationshipTheme = "Innovative Growth",
            strengths = listOf("Fresh perspectives", "Innovation", "Intellectual stimulation", "Progressive thinking", "Mutual growth"),
            challenges = listOf("Requires openness", "May not activate spontaneously", "Needs conscious effort")
        ),
        "Sun-Uranus-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Uranus",
            aspect = "Opposition",
            interpretation = "Electric attraction between identity and revolution. The Uranus person represents freedom and change to the Sun person, while the Sun person embodies what Uranus seeks to liberate. This aspect creates exciting but unstable dynamics.",
            relationshipTheme = "Revolutionary Polarity",
            strengths = listOf("Intense attraction", "Mutual awakening", "Complementary perspectives", "Liberation", "Excitement"),
            challenges = listOf("Instability", "Sudden changes", "Conflicting needs", "Unpredictability", "Commitment issues")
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
        "Sun-Neptune-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Neptune",
            aspect = "Sextile",
            interpretation = "Gentle spiritual inspiration and creative support. The Neptune person offers artistic and compassionate insights to the Sun person when welcomed. This aspect creates subtle spiritual growth with intention.",
            relationshipTheme = "Creative Inspiration",
            strengths = listOf("Spiritual support", "Creative inspiration", "Compassion", "Artistic collaboration", "Gentle growth"),
            challenges = listOf("Subtle influence", "Requires conscious attention", "May be overlooked")
        ),
        "Sun-Neptune-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Neptune",
            aspect = "Opposition",
            interpretation = "Mystical attraction between ego and dissolution. The Neptune person represents spiritual transcendence to the Sun person, while the Sun person gives form to Neptune's dreams. This aspect creates soulmate feelings but risks projection and disappointment.",
            relationshipTheme = "Mystical Projection",
            strengths = listOf("Spiritual attraction", "Soulmate feelings", "Complementary energies", "Artistic inspiration", "Compassionate bond"),
            challenges = listOf("Projection", "Disappointment", "Illusions", "Identity confusion", "Unrealistic idealization")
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
        "Sun-Pluto-Sextile" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Pluto",
            aspect = "Sextile",
            interpretation = "Gradual empowerment and gentle transformation. The Pluto person offers powerful insights to the Sun person's growth when invited. This aspect creates deep personal development through willing engagement.",
            relationshipTheme = "Empowering Growth",
            strengths = listOf("Gradual empowerment", "Deep insights", "Personal transformation", "Psychological growth", "Mutual strength"),
            challenges = listOf("Requires openness to depth", "May not activate without intention", "Needs trust")
        ),
        "Sun-Pluto-Opposition" to SynastryInterpretation(
            planet1 = "Sun",
            planet2 = "Pluto",
            aspect = "Opposition",
            interpretation = "Intense magnetic attraction between ego and power. The Pluto person represents transformation and intensity to the Sun person, while the Sun person embodies what Pluto seeks to transform. This aspect creates obsessive attraction and power dynamics.",
            relationshipTheme = "Power Polarity",
            strengths = listOf("Magnetic attraction", "Deep transformation", "Complementary power", "Intense connection", "Mutual growth"),
            challenges = listOf("Power struggles", "Obsession", "Control battles", "Manipulation", "Intense conflicts")
        )
    )
}
