package com.julesmeister.orbitandchill.service.humandesign

/**
 * Detailed Gate Interpretations
 * Simplified interpretations for all 64 gates
 */

object GateInterpretations {
    
    fun getInterpretation(gate: Int): GateInterpretation {
        return GATE_MEANINGS[gate] ?: GateInterpretation(
            gate = gate,
            name = "Gate $gate",
            theme = "Individual expression",
            description = "This gate represents a unique aspect of your energy and potential."
        )
    }
    
    data class GateInterpretation(
        val gate: Int,
        val name: String,
        val theme: String,
        val description: String
    )
    
    private val GATE_MEANINGS = mapOf(
        1 to GateInterpretation(
            1, "Self-Expression", "Creativity and direction",
            "The gate of self-expression and creative direction. You're here to initiate and lead through your unique creative vision."
        ),
        2 to GateInterpretation(
            2, "Higher Direction", "Intuition and guidance",
            "The gate of higher direction and intuition. You receive guidance from higher sources and can sense the right path forward."
        ),
        3 to GateInterpretation(
            3, "Ordering", "Innovation and mutation",
            "The gate of ordering and innovation. You bring new perspectives and can see patterns others miss."
        ),
        4 to GateInterpretation(
            4, "Formulation", "Logic and structure",
            "The gate of formulation and logic. You excel at creating structure and finding logical solutions."
        ),
        5 to GateInterpretation(
            5, "Rhythm", "Waiting and timing",
            "The gate of rhythm and waiting. You understand the importance of timing and natural cycles."
        ),
        6 to GateInterpretation(
            6, "Conflict", "Emotional intimacy",
            "The gate of conflict and emotional depth. You experience emotions intensely and can navigate complex emotional landscapes."
        ),
        7 to GateInterpretation(
            7, "Leadership", "Direction and influence",
            "The gate of leadership and direction. You naturally guide others and can see the way forward."
        ),
        8 to GateInterpretation(
            8, "Contribution", "Service and support",
            "The gate of contribution and service. You find fulfillment in supporting others and making meaningful contributions."
        ),
        9 to GateInterpretation(
            9, "Focus", "Concentration and detail",
            "The gate of focus and concentration. You can dive deep into details and maintain sustained attention."
        ),
        10 to GateInterpretation(
            10, "Self-Love", "Awakening and behavior",
            "The gate of self-love and awakening. Your journey involves learning to love yourself and live authentically."
        ),
        11 to GateInterpretation(
            11, "Ideas", "Curiosity and exploration",
            "The gate of ideas and curiosity. You're constantly exploring new concepts and seeking understanding."
        ),
        12 to GateInterpretation(
            12, "Openness", "Communication and expression",
            "The gate of openness and communication. You express yourself freely and value authentic dialogue."
        ),
        13 to GateInterpretation(
            13, "Listener", "Leadership and guidance",
            "The gate of the listener and witness. You observe deeply and can guide others through your insights."
        ),
        14 to GateInterpretation(
            14, "Power Skills", "Empowerment and competence",
            "The gate of power skills and empowerment. You have natural abilities that can be developed into mastery."
        ),
        15 to GateInterpretation(
            15, "Extremes", "Love and magnetism",
            "The gate of extremes and love. You experience life intensely and attract through your magnetic presence."
        ),
        16 to GateInterpretation(
            16, "Skills", "Talents and abilities",
            "The gate of skills and talents. You have specific abilities that can be honed into expertise."
        ),
        17 to GateInterpretation(
            17, "Opinion", "Acceptance and judgment",
            "The gate of opinion and acceptance. You form strong opinions and can judge what's right for you."
        ),
        18 to GateInterpretation(
            18, "Correction", "Judgment and improvement",
            "The gate of correction and judgment. You see what needs fixing and can improve systems."
        ),
        19 to GateInterpretation(
            19, "Wanting", "Need and desire",
            "The gate of wanting and need. You're aware of your needs and can identify what's essential."
        ),
        20 to GateInterpretation(
            20, "The Now", "Charisma and communication",
            "The gate of the now and presence. You have charisma when fully present and communicate effectively."
        ),
        21 to GateInterpretation(
            21, "Control", "Will and determination",
            "The gate of control and will. You have strong willpower and can exert control when needed."
        ),
        22 to GateInterpretation(
            22, "Openness", "Emotion and grace",
            "The gate of emotional openness. You experience emotions gracefully and can express them authentically."
        ),
        23 to GateInterpretation(
            23, "Structuring", "Logic and insight",
            "The gate of structuring and logic. You can organize complex information and find patterns."
        ),
        24 to GateInterpretation(
            24, "Rationalization", "Awareness and understanding",
            "The gate of rationalization and awareness. You process information logically and seek understanding."
        ),
        25 to GateInterpretation(
            25, "Universal Love", "Initiation and spirit",
            "The gate of universal love. You're connected to unconditional love and can initiate from love."
        ),
        26 to GateInterpretation(
            26, "Ego", "Surrender and transformation",
            "The gate of ego and surrender. You're learning to balance ego with surrender and humility."
        ),
        27 to GateInterpretation(
            27, "Caring", "Nourishment and support",
            "The gate of caring and nourishment. You naturally care for others and provide support."
        ),
        28 to GateInterpretation(
            28, "Preponderance", "Struggle and perseverance",
            "The gate of struggle and perseverance. You face challenges head-on and develop strength through adversity."
        ),
        29 to GateInterpretation(
            29, "Commitment", "Discovery and saying yes",
            "The gate of commitment and discovery. When you say yes, you commit fully and discover what's possible."
        ),
        30 to GateInterpretation(
            30, "Desire", "Recognition and feeling",
            "The gate of desire and recognition. You have strong desires and seek recognition for your feelings."
        ),
        31 to GateInterpretation(
            31, "Leadership", "Influence and direction",
            "The gate of leadership and influence. You naturally lead and can influence others toward shared goals."
        ),
        32 to GateInterpretation(
            32, "Continuity", "Transformation and change",
            "The gate of continuity and transformation. You navigate change and maintain what's essential."
        ),
        33 to GateInterpretation(
            33, "Retreat", "Leadership and withdrawal",
            "The gate of retreat and reflection. You lead by sometimes withdrawing to gain perspective."
        ),
        34 to GateInterpretation(
            34, "Power", "Charisma and force",
            "The gate of power and charisma. You have powerful energy that can influence others."
        ),
        35 to GateInterpretation(
            35, "Change", "Progression and evolution",
            "The gate of change and progression. You embrace change and facilitate evolution."
        ),
        36 to GateInterpretation(
            36, "Crisis", "Emotion and transformation",
            "The gate of crisis and emotion. You experience emotional crises that lead to transformation."
        ),
        37 to GateInterpretation(
            37, "Friendship", "Community and bonding",
            "The gate of friendship and community. You build strong bonds and value community."
        ),
        38 to GateInterpretation(
            38, "Opposition", "Struggle and seeker",
            "The gate of opposition and struggle. You face opposition and seek truth through conflict."
        ),
        39 to GateInterpretation(
            39, "Provocation", "Emotion and challenge",
            "The gate of provocation and emotion. You provoke emotional responses and challenge others."
        ),
        40 to GateInterpretation(
            40, "Aloneness", "Will and support",
            "The gate of aloneness and will. You find strength in solitude and can support yourself."
        ),
        41 to GateInterpretation(
            41, "Decrease", "Dream and contraction",
            "The gate of decrease and dreaming. You understand cycles of contraction and dream deeply."
        ),
        42 to GateInterpretation(
            42, "Growth", "Maturity and development",
            "The gate of growth and maturity. You develop steadily and reach maturity through experience."
        ),
        43 to GateInterpretation(
            43, "Insight", "Breakthrough and genius",
            "The gate of insight and breakthrough. You have flashes of genius and can see through to truth."
        ),
        44 to GateInterpretation(
            44, "Alertness", "Surrender and efficiency",
            "The gate of alertness and surrender. You're highly aware and learn to surrender control."
        ),
        45 to GateInterpretation(
            45, "Gathering", "Sharing and distribution",
            "The gate of gathering and sharing. You bring people together and distribute resources."
        ),
        46 to GateInterpretation(
            46, "Determination", "Success and body",
            "The gate of determination and success. You achieve through determination and physical effort."
        ),
        47 to GateInterpretation(
            47, "Realization", "Abstraction and clarity",
            "The gate of realization and abstraction. You can abstract complex ideas into clear understanding."
        ),
        48 to GateInterpretation(
            48, "Depth", "Wisdom and understanding",
            "The gate of depth and wisdom. You seek deep understanding and have profound insights."
        ),
        49 to GateInterpretation(
            49, "Principles", "Synthesis and values",
            "The gate of principles and synthesis. You synthesize information based on core values."
        ),
        50 to GateInterpretation(
            50, "Values", "Preservation and care",
            "The gate of values and preservation. You protect what's valuable and care for what matters."
        ),
        51 to GateInterpretation(
            51, "Shock", "Initiation and awakening",
            "The gate of shock and initiation. You initiate through sudden realizations and awakenings."
        ),
        52 to GateInterpretation(
            52, "Stillness", "Concentration and focus",
            "The gate of stillness and concentration. You find power in stillness and focused attention."
        ),
        53 to GateInterpretation(
            53, "Development", "Maturation and growth",
            "The gate of development and maturation. You develop steadily over time through experience."
        ),
        54 to GateInterpretation(
            54, "Ambition", "Transformation and drive",
            "The gate of ambition and transformation. You're driven to transform and achieve your goals."
        ),
        55 to GateInterpretation(
            55, "Spirit", "Abundance and emotion",
            "The gate of spirit and abundance. You have emotional abundance and spiritual depth."
        ),
        56 to GateInterpretation(
            56, "Stimulation", "Expansion and adventure",
            "The gate of stimulation and expansion. You seek stimulation and embrace adventure."
        ),
        57 to GateInterpretation(
            57, "Intuition", "Clarity and insight",
            "The gate of intuition and clarity. You have clear intuitive insights and can guide others."
        ),
        58 to GateInterpretation(
            58, "Joy", "Aliveness and vitality",
            "The gate of joy and aliveness. You bring joy and vitality to those around you."
        ),
        59 to GateInterpretation(
            59, "Dissemination", "Sexuality and connection",
            "The gate of dissemination and connection. You spread energy and connect deeply with others."
        ),
        60 to GateInterpretation(
            60, "Acceptance", "Truth and limitation",
            "The gate of acceptance and truth. You accept limitations and find truth within them."
        ),
        61 to GateInterpretation(
            61, "Inner Truth", "Mystery and knowing",
            "The gate of inner truth and mystery. You know truth internally and navigate life's mysteries."
        ),
        62 to GateInterpretation(
            62, "Details", "Logic and precision",
            "The gate of details and logic. You excel with details and logical precision."
        ),
        63 to GateInterpretation(
            63, "Doubt", "Investigation and questioning",
            "The gate of doubt and investigation. You question to find truth and investigate deeply."
        ),
        64 to GateInterpretation(
            64, "Confusion", "Possibilities and diversity",
            "The gate of confusion and possibilities. You see many possibilities and navigate confusion to find clarity."
        )
    )
}
