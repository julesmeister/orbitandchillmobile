package com.julesmeister.orbitandchill.service.synastry.outer

import com.julesmeister.orbitandchill.service.SynastryInterpretationService.SynastryInterpretation

/**
 * Mercury aspects to outer planets (Jupiter, Saturn, Uranus, Neptune, Pluto)
 * These aspects bring mental expansion, structured thinking, innovative ideas, intuitive communication, and transformative conversations
 */
object MercuryOuterPlanetSynastry {
    val interpretations = mapOf(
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
        "Mercury-Jupiter-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Jupiter",
            aspect = "Sextile",
            interpretation = "Supportive intellectual growth and optimistic communication. The Jupiter person expands the Mercury person's thinking with conscious encouragement. This aspect creates positive learning through active engagement.",
            relationshipTheme = "Intellectual Growth",
            strengths = listOf("Learning together", "Optimistic thinking", "Supportive communication", "Shared ideas", "Positive discussions"),
            challenges = listOf("Requires active engagement", "May not manifest without effort", "Needs conscious communication")
        ),
        "Mercury-Jupiter-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Jupiter",
            aspect = "Opposition",
            interpretation = "Intellectual polarity between details and big picture. The Jupiter person offers expansive thinking to the Mercury person, while the Mercury person provides practical details to Jupiter. This aspect creates learning through contrast.",
            relationshipTheme = "Details vs Vision",
            strengths = listOf("Complementary thinking", "Learning from each other", "Balanced perspectives", "Intellectual growth"),
            challenges = listOf("Different scales of thinking", "Mercury feels dismissed", "Jupiter seems impractical", "Communication friction")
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
        "Mercury-Saturn-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Saturn",
            aspect = "Sextile",
            interpretation = "Constructive mental discipline and practical thinking. The Saturn person offers realistic guidance to the Mercury person's ideas with trust. This aspect creates productive communication through mutual effort.",
            relationshipTheme = "Practical Wisdom",
            strengths = listOf("Practical communication", "Mental discipline", "Realistic thinking", "Productive discussions", "Careful planning"),
            challenges = listOf("Needs trust to develop", "May feel limiting", "Requires patience")
        ),
        "Mercury-Saturn-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Saturn",
            aspect = "Opposition",
            interpretation = "Polarized mental dynamic between ideas and structure. The Saturn person represents critical thinking to the Mercury person, while the Mercury person embodies communication Saturn must discipline. This aspect creates mental tension.",
            relationshipTheme = "Ideas vs Structure",
            strengths = listOf("Complementary mental strengths", "Learning through contrast", "Balancing creativity and realism"),
            challenges = listOf("Harsh criticism", "Mercury feels inadequate", "Saturn feels frustrated", "Communication blocks", "Intellectual intimidation")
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
        "Mercury-Uranus-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Uranus",
            aspect = "Sextile",
            interpretation = "Stimulating intellectual innovation and fresh ideas. The Uranus person brings original thinking to the Mercury person with openness. This aspect creates progressive communication through conscious exploration.",
            relationshipTheme = "Innovative Thinking",
            strengths = listOf("Original ideas", "Intellectual stimulation", "Fresh perspectives", "Progressive thinking", "Mutual inspiration"),
            challenges = listOf("Requires openness", "May not manifest spontaneously", "Needs engagement")
        ),
        "Mercury-Uranus-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Uranus",
            aspect = "Opposition",
            interpretation = "Electric mental polarity between logic and innovation. The Uranus person represents breakthrough thinking to the Mercury person, while the Mercury person embodies communication Uranus disrupts. This aspect creates exciting but chaotic mental dynamics.",
            relationshipTheme = "Logic vs Innovation",
            strengths = listOf("Complementary thinking", "Intellectual excitement", "Breakthrough insights", "Original ideas"),
            challenges = listOf("Mental instability", "Communication chaos", "Unpredictable ideas", "Misunderstandings", "Erratic thinking")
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
        "Mercury-Neptune-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Neptune",
            aspect = "Sextile",
            interpretation = "Gentle intuitive communication and creative thinking. The Neptune person offers artistic, spiritual insights to the Mercury person when welcomed. This aspect creates subtle mental and spiritual connection with attention.",
            relationshipTheme = "Intuitive Ideas",
            strengths = listOf("Intuitive communication", "Creative thinking", "Spiritual rapport", "Artistic ideas", "Compassionate understanding"),
            challenges = listOf("Subtle influence", "May be overlooked", "Requires conscious attention")
        ),
        "Mercury-Neptune-Opposition" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Neptune",
            aspect = "Opposition",
            interpretation = "Mystical mental polarity between logic and intuition. The Neptune person represents psychic communication to the Mercury person, while the Mercury person embodies clarity Neptune dissolves. This aspect creates psychic bonds or mental confusion.",
            relationshipTheme = "Logic vs Intuition",
            strengths = listOf("Complementary mental approaches", "Psychic communication", "Creative thinking", "Spiritual rapport"),
            challenges = listOf("Confusion", "Miscommunication", "Deception", "Mercury feels deceived", "Neptune feels misunderstood")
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
        "Mercury-Pluto-Sextile" to SynastryInterpretation(
            planet1 = "Mercury",
            planet2 = "Pluto",
            aspect = "Sextile",
            interpretation = "Gradual mental transformation and deepening insight. The Pluto person offers powerful psychological understanding to the Mercury person through trust. This aspect creates profound mental growth with willing participation.",
            relationshipTheme = "Deep Insight",
            strengths = listOf("Psychological insight", "Deep understanding", "Transformative thinking", "Growing wisdom", "Mental empowerment"),
            challenges = listOf("Requires openness to depth", "Needs trust", "May not activate without intention")
        ),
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
