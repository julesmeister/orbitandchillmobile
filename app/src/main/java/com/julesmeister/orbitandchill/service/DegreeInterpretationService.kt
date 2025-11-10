package com.julesmeister.orbitandchill.service

/**
 * Degree Interpretation Service
 *
 * Provides interpretations based on specific degree positions within zodiac signs.
 * Uses a simplified system based on degree ranges with thematic meanings.
 * Includes Nikola Stojanovic's empirical degree research from observing celebrity charts.
 * For more detailed work, Sabian Symbols can be added for each individual degree.
 */

object DegreeInterpretationService {

    data class DegreeInfo(
        val degree: Int,
        val theme: String,
        val interpretation: String,
        val isCritical: Boolean = false,
        val stojanovic: StojanovicDegree? = null
    )

    /**
     * Nikola Stojanovic's empirical degree findings
     * Based on statistical observation of real charts, NOT theoretical zodiac associations
     */
    data class StojanovicDegree(
        val degree: Int,
        val observation: String,
        val meaning: String,
        val examples: String? = null
    )

    /**
     * Stojanovic's Degree Theory - Complete 30-degree system
     * Each degree corresponds to a zodiac sign (0° = Aries through 29° = Pisces)
     * Based on empirical chart research and pattern observation
     */
    private val stojanovicDegrees = mapOf(
        0 to StojanovicDegree(
            degree = 0,
            observation = "Aries degree - pure initiation and beginnings",
            meaning = "Raw courage, pioneering spirit, immediate action. New beginnings, leadership, independence. The warrior energy at its purest - act first, think later.",
            examples = "Leaders, pioneers, those who blaze new trails"
        ),
        1 to StojanovicDegree(
            degree = 1,
            observation = "Taurus degree - building foundations",
            meaning = "Stability, material security, sensual pleasure. Slow and steady progress, valuing what lasts. Building something of enduring value through patience and persistence.",
            examples = "Builders, artists, those who create lasting value"
        ),
        2 to StojanovicDegree(
            degree = 2,
            observation = "Gemini degree - communication and duality",
            meaning = "Curiosity, versatility, communication. The messenger, the connector, the one who spreads information. Mental agility, adaptability, seeing both sides.",
            examples = "Writers, journalists, communicators, networkers"
        ),
        3 to StojanovicDegree(
            degree = 3,
            observation = "Cancer degree - emotional nurturing",
            meaning = "Nurturing, protection, emotional sensitivity. Home, family, roots. The caretaker who feels deeply and creates sanctuary for others.",
            examples = "Caregivers, emotional healers, those who create home"
        ),
        4 to StojanovicDegree(
            degree = 4,
            observation = "Leo degree - creative self-expression",
            meaning = "Creativity, performance, authentic self-expression. Generosity, warmth, natural leadership through heart. Shining your light without apology.",
            examples = "Performers, artists, those who lead from the heart"
        ),
        5 to StojanovicDegree(
            degree = 5,
            observation = "Leo degree - found frequently in celebrity birth charts",
            meaning = "Short-term fame or recognition. The '5 minutes of fame' degree where the native rises to prominence but may be quickly forgotten. Flash-in-the-pan success. Creative expression that gets noticed fast.",
            examples = "Reality TV stars, viral sensations, one-hit wonders"
        ),
        6 to StojanovicDegree(
            degree = 6,
            observation = "Virgo degree - service and refinement",
            meaning = "Analysis, precision, service to others. Health consciousness, craftmanship, attention to detail. Perfecting skills through practice and dedication.",
            examples = "Healers, craftspeople, analysts, those who serve"
        ),
        7 to StojanovicDegree(
            degree = 7,
            observation = "Libra degree - balance and partnership",
            meaning = "Harmony, relationships, aesthetic beauty. Diplomacy, fairness, seeing all perspectives. The mediator who brings people together.",
            examples = "Diplomats, artists, relationship counselors, peacemakers"
        ),
        8 to StojanovicDegree(
            degree = 8,
            observation = "Scorpio degree - transformation and depth",
            meaning = "Intensity, transformation, exploring depths. Power dynamics, shared resources, rebirth. The detective uncovering what's hidden beneath the surface.",
            examples = "Researchers, psychologists, transformational healers"
        ),
        9 to StojanovicDegree(
            degree = 9,
            observation = "Sagittarius degree - philosophy and expansion",
            meaning = "Wisdom, expansion, seeking truth. Higher education, travel, belief systems. The philosopher-teacher who shares discovered knowledge.",
            examples = "Teachers, philosophers, travelers, truth-seekers"
        ),
        10 to StojanovicDegree(
            degree = 10,
            observation = "Capricorn degree - ambition and mastery",
            meaning = "Achievement, authority, long-term goals. Professional success, responsibility, legacy building. The architect who plans for generations.",
            examples = "Executives, masters of craft, legacy builders"
        ),
        11 to StojanovicDegree(
            degree = 11,
            observation = "Aquarius degree - found in charts of wealthy individuals",
            meaning = "Massive wealth indicator. Innovation, breakthrough thinking, humanitarian vision. This degree appears in charts of those who accumulate significant resources through revolutionary ideas.",
            examples = "Billionaires, tech innovators, wealthy humanitarians"
        ),
        12 to StojanovicDegree(
            degree = 12,
            observation = "Pisces degree - spirituality and compassion",
            meaning = "Mysticism, empathy, dissolving boundaries. Spiritual gifts, artistic inspiration, universal love. The mystic who feels everything and everyone.",
            examples = "Mystics, artists, empaths, spiritual healers"
        ),
        13 to StojanovicDegree(
            degree = 13,
            observation = "Aries degree - bold action repeated",
            meaning = "Double Aries energy - extreme courage, aggressive pursuit, warrior spirit amplified. Critical degree in cardinal signs. Fearless initiative.",
            examples = "Warriors, competitors, those who fight for causes"
        ),
        14 to StojanovicDegree(
            degree = 14,
            observation = "Taurus degree - material mastery",
            meaning = "Building wealth, accumulating resources, sensual mastery. Strong connection to physical world and material success through persistence.",
            examples = "Successful business owners, luxury creators"
        ),
        15 to StojanovicDegree(
            degree = 15,
            observation = "Gemini degree - communication mastery",
            meaning = "Master communicator, information hub, social butterfly. Exceptional ability to connect people and ideas. Media and publishing success.",
            examples = "Media personalities, publishers, social connectors"
        ),
        16 to StojanovicDegree(
            degree = 16,
            observation = "Cancer degree - deep emotional intelligence",
            meaning = "Strong family ties, ancestral connection, emotional depth. Creating security for self and others. Protective instincts and nurturing abilities.",
            examples = "Family counselors, emotional intelligence experts"
        ),
        17 to StojanovicDegree(
            degree = 17,
            observation = "Leo degree - found repeatedly in celebrity birth charts",
            meaning = "Long-term fame and lasting success. Unlike 5°, this shows enduring recognition and sustained achievement. The career has serious staying power and creative legacy.",
            examples = "Kim Kardashian, Freddie Mercury - lasting celebrities"
        ),
        18 to StojanovicDegree(
            degree = 18,
            observation = "Virgo degree - health and service mastery",
            meaning = "Advanced healing abilities, service excellence, perfectionist standards. Strong connection to health, wellness, and helping others improve their lives.",
            examples = "Master healers, health practitioners, service leaders"
        ),
        19 to StojanovicDegree(
            degree = 19,
            observation = "Libra degree - relationship expertise",
            meaning = "Relationship wisdom, aesthetic mastery, diplomatic skill. Creating harmony and beauty in all partnerships. Natural mediator and peacemaker.",
            examples = "Marriage counselors, artists, diplomats"
        ),
        20 to StojanovicDegree(
            degree = 20,
            observation = "Scorpio degree - power and transformation",
            meaning = "Intense transformational power, dealing with taboos, mastery over life/death matters. Depth psychology, crisis management, regeneration.",
            examples = "Crisis counselors, death workers, deep healers"
        ),
        21 to StojanovicDegree(
            degree = 21,
            observation = "Sagittarius degree - wisdom and teaching",
            meaning = "Advanced teaching abilities, philosophical depth, spreading wisdom. Publishing, higher education, cultural bridge-building. Critical degree in fixed signs.",
            examples = "University professors, published authors, wisdom keepers"
        ),
        22 to StojanovicDegree(
            degree = 22,
            observation = "Capricorn degree - appeared in charts of murderers AND victims",
            meaning = "The 'kill or be killed' degree. Extreme ambition or extreme victimhood. Found in charts of both perpetrators and victims of violence. Ultimate power or ultimate powerlessness. Handle with awareness.",
            examples = "Stojanovic documented this in actual criminal cases"
        ),
        23 to StojanovicDegree(
            degree = 23,
            observation = "Aquarius degree - revolutionary thinking",
            meaning = "Breakthrough ideas, technological innovation, progressive social change. Thinking ahead of the times, humanitarian reform, collective consciousness.",
            examples = "Inventors, social reformers, futurists"
        ),
        24 to StojanovicDegree(
            degree = 24,
            observation = "Pisces degree - artistic transcendence",
            meaning = "Transcendent creativity, spiritual artistry, channeling the collective unconscious. Dreams, visions, dissolving into universal oneness.",
            examples = "Visionary artists, spiritual channels, dream workers"
        ),
        25 to StojanovicDegree(
            degree = 25,
            observation = "Aries degree - leadership amplified",
            meaning = "Triple Aries influence - extreme independence, pioneering multiple fields, unstoppable forward momentum. Natural born leader.",
            examples = "Multi-industry pioneers, serial entrepreneurs"
        ),
        26 to StojanovicDegree(
            degree = 26,
            observation = "Taurus degree - substantial wealth creation",
            meaning = "Building empires, substantial material success, resource mastery. Critical degree in cardinal signs. Creating something that lasts generations.",
            examples = "Empire builders, generational wealth creators"
        ),
        27 to StojanovicDegree(
            degree = 27,
            observation = "Gemini degree - media and communication power",
            meaning = "Mass communication, media influence, information dissemination. Broadcasting to large audiences, shaping public opinion through words.",
            examples = "Major media figures, influential communicators"
        ),
        28 to StojanovicDegree(
            degree = 28,
            observation = "Cancer degree - found in highly recognizable public figures",
            meaning = "Household name recognition. Widespread public awareness where everyone knows who you are. The family's favorite, mass emotional appeal, universal nurturing presence.",
            examples = "Celebrities known by first name only, beloved public figures"
        ),
        29 to StojanovicDegree(
            degree = 29,
            observation = "Leo degree - found in charts of clairvoyants and celebrities",
            meaning = "Clairvoyance AND final mastery. The anaretic degree of ultimate completion. Stojanovic himself had 29° and predicted Obama 10 years early. Prophetic gifts, lasting creative legacy, seeing the future.",
            examples = "Famous psychics, accurate predictors, legendary performers"
        )
    )

    /**
     * Get degree interpretation for a specific degree within a sign
     * @param degreeInSign Degree position within the sign (0-29)
     * @return DegreeInfo object with thematic interpretation
     */
    fun getDegreeInterpretation(degreeInSign: Int): DegreeInfo {
        val normalizedDegree = degreeInSign.coerceIn(0, 29)
        val stojanovicInfo = stojanovicDegrees[normalizedDegree]

        return when (normalizedDegree) {
            // Critical degrees (0-1 and 29 are especially potent)
            0 -> DegreeInfo(
                degree = 0,
                theme = "Pure Beginning",
                interpretation = "At 0°, this planet hits hard and fast - pure instinct, zero filter. You act on this energy immediately, often before you fully understand it. Expect bold moves, quick reactions, and a tendency to dive in headfirst. The rest of the sign will teach you control; right now it's all impulse.",
                isCritical = true,
                stojanovic = stojanovicInfo
            )
            29 -> DegreeInfo(
                degree = 29,
                theme = "Last Chance / Clairvoyance",
                interpretation = "The anaretic degree - shit's urgent. Whatever this planet represents, you feel like you're running out of time to get it right. This creates intensity, sometimes desperation. You'll repeat old patterns until you finally master them and move on. Crisis mode that eventually forces growth.",
                isCritical = true,
                stojanovic = stojanovicInfo
            )

            // All other degrees 1-28 get Stojanovic interpretations
            1 -> DegreeInfo(
                degree = 1,
                theme = "Taurus Degree - Building Foundations",
                interpretation = "This planet builds something of enduring value. Slow and steady wins. You value stability and material security here. This placement wants to create something that lasts through patient, persistent effort.",
                stojanovic = stojanovicInfo
            )
            2 -> DegreeInfo(
                degree = 2,
                theme = "Gemini Degree - Communication",
                interpretation = "This planet becomes the messenger, the connector. You're curious and versatile here, seeing both sides of everything. Communication and mental agility define how this energy expresses.",
                stojanovic = stojanovicInfo
            )
            3 -> DegreeInfo(
                degree = 3,
                theme = "Cancer Degree - Nurturing",
                interpretation = "This planet becomes deeply emotional and nurturing. You feel everything here. Home, family, and creating emotional sanctuary drive this placement. The caretaker who protects what they love.",
                stojanovic = stojanovicInfo
            )
            4 -> DegreeInfo(
                degree = 4,
                theme = "Leo Degree - Creative Expression",
                interpretation = "This planet shines with creative self-expression. You're generous, warm, and authentic here. Leading from the heart, performing without apology. Radiant confidence and artistic flair.",
                stojanovic = stojanovicInfo
            )
            5 -> DegreeInfo(
                degree = 5,
                theme = "Leo Degree - Short-Term Fame",
                interpretation = "This planet can bring quick recognition but it may not last. Flash-in-the-pan success. You'll get noticed fast with this placement - the challenge is sustaining it. '5 minutes of fame' energy.",
                isCritical = false,
                stojanovic = stojanovicInfo
            )
            6 -> DegreeInfo(
                degree = 6,
                theme = "Virgo Degree - Service & Precision",
                interpretation = "This planet perfects through practice. You're analytical, health-conscious, and detail-oriented here. Service to others and refinement of craft define this placement.",
                stojanovic = stojanovicInfo
            )
            7 -> DegreeInfo(
                degree = 7,
                theme = "Libra Degree - Balance",
                interpretation = "This planet seeks harmony and partnership. You're diplomatic, fair, and aesthetically aware here. The mediator who brings beauty and balance to relationships.",
                stojanovic = stojanovicInfo
            )
            8 -> DegreeInfo(
                degree = 8,
                theme = "Scorpio Degree - Transformation",
                interpretation = "This planet goes deep. Intense, transformational, uncovering hidden truths. You merge completely here, dealing with power, taboos, and rebirth. The detective of the soul.",
                stojanovic = stojanovicInfo
            )
            9 -> DegreeInfo(
                degree = 9,
                theme = "Sagittarius Degree - Wisdom",
                interpretation = "This planet seeks ultimate truth. You're philosophical, optimistic, and expansive here. Teaching what you've learned through travel, study, and exploration. The eternal student turned teacher.",
                stojanovic = stojanovicInfo
            )
            10 -> DegreeInfo(
                degree = 10,
                theme = "Capricorn Degree - Mastery",
                interpretation = "This planet builds legacy. You're ambitious, disciplined, and focused on long-term achievement here. Professional mastery, authority, and creating something that outlasts you.",
                stojanovic = stojanovicInfo
            )
            11 -> DegreeInfo(
                degree = 11,
                theme = "Aquarius Degree - Massive Wealth",
                interpretation = "This planet can bring breakthrough wealth through innovation. Revolutionary thinking, humanitarian vision, and being ahead of your time. Empirically found in charts of billionaires and tech innovators.",
                isCritical = false,
                stojanovic = stojanovicInfo
            )
            12 -> DegreeInfo(
                degree = 12,
                theme = "Pisces Degree - Spirituality",
                interpretation = "This planet dissolves boundaries. You're mystical, empathic, and spiritually gifted here. Feeling everything, dreaming transcendently, channeling the collective. The artist-mystic.",
                stojanovic = stojanovicInfo
            )
            13 -> DegreeInfo(
                degree = 13,
                theme = "Aries Degree - Double Courage",
                interpretation = "This planet has extreme courage and bold initiative. Warrior spirit amplified. You act fearlessly here, pioneering new ground with aggressive pursuit. Critical degree in cardinal signs.",
                isCritical = true,
                stojanovic = stojanovicInfo
            )
            14 -> DegreeInfo(
                degree = 14,
                theme = "Taurus Degree - Material Success",
                interpretation = "This planet builds wealth methodically. Strong connection to material world, accumulating resources through persistence. Sensual mastery and creating tangible value.",
                stojanovic = stojanovicInfo
            )
            15 -> DegreeInfo(
                degree = 15,
                theme = "Gemini Degree - Communication Master",
                interpretation = "This planet becomes a master communicator. Information hub, social butterfly, exceptional connector. Media, publishing, and networking success. The voice that reaches many.",
                stojanovic = stojanovicInfo
            )
            16 -> DegreeInfo(
                degree = 16,
                theme = "Cancer Degree - Emotional Depth",
                interpretation = "This planet has deep emotional intelligence. Strong family ties, ancestral wisdom, creating security for others. Protective nurturing at its finest.",
                stojanovic = stojanovicInfo
            )
            17 -> DegreeInfo(
                degree = 17,
                theme = "Leo Degree - Long-Term Fame",
                interpretation = "This planet brings lasting recognition. Unlike 5°, this is enduring success - careers with staying power. Empirically found in Kim K, Freddie Mercury, and other legendary figures. This is the REAL fame degree.",
                isCritical = true, // Also a critical degree in mutable signs
                stojanovic = stojanovicInfo
            )
            18 -> DegreeInfo(
                degree = 18,
                theme = "Virgo Degree - Healing Mastery",
                interpretation = "This planet heals and serves at the highest level. Advanced healing abilities, health expertise, service excellence. Perfectionist standards applied to helping others.",
                stojanovic = stojanovicInfo
            )
            19 -> DegreeInfo(
                degree = 19,
                theme = "Libra Degree - Relationship Wisdom",
                interpretation = "This planet has relationship expertise. Aesthetic mastery, diplomatic genius, creating harmony in all partnerships. Natural mediator and peacemaker.",
                stojanovic = stojanovicInfo
            )
            20 -> DegreeInfo(
                degree = 20,
                theme = "Scorpio Degree - Power",
                interpretation = "This planet wields transformational power. Dealing with taboos, life/death matters, crisis management. Depth psychology and regenerative healing. Late-degree maturity is developing.",
                stojanovic = stojanovicInfo
            )
            21 -> DegreeInfo(
                degree = 21,
                theme = "Sagittarius Degree - Teaching",
                interpretation = "This planet teaches and spreads wisdom. Advanced philosophical understanding, publishing, higher education. You're the wisdom keeper here. Critical degree in fixed signs.",
                isCritical = true,
                stojanovic = stojanovicInfo
            )
            22 -> DegreeInfo(
                degree = 22,
                theme = "Capricorn Degree - Kill or Be Killed",
                interpretation = "This planet deals with extreme power dynamics. Empirically found in charts of both murderers AND victims. Ultimate power or ultimate powerlessness. Extreme ambition or victimhood. Handle this energy with awareness.",
                isCritical = false,
                stojanovic = stojanovicInfo
            )
            23 -> DegreeInfo(
                degree = 23,
                theme = "Aquarius Degree - Revolutionary",
                interpretation = "This planet brings breakthrough thinking. Technological innovation, progressive social change, thinking ahead of the times. Humanitarian reform and collective consciousness.",
                stojanovic = stojanovicInfo
            )
            24 -> DegreeInfo(
                degree = 24,
                theme = "Pisces Degree - Transcendence",
                interpretation = "This planet channels the universal. Transcendent creativity, spiritual artistry, dissolving into oneness. Dreams, visions, and cosmic downloads.",
                stojanovic = stojanovicInfo
            )
            25 -> DegreeInfo(
                degree = 25,
                theme = "Aries Degree - Triple Leadership",
                interpretation = "This planet has unstoppable momentum. Extreme independence, pioneering multiple fields. Natural born leader who doesn't know how to follow. Late-degree mastery emerging.",
                stojanovic = stojanovicInfo
            )
            26 -> DegreeInfo(
                degree = 26,
                theme = "Taurus Degree - Empire Building",
                interpretation = "This planet creates generational wealth. Building empires, substantial material success. You're mastering resources at the highest level. Critical degree in cardinal signs.",
                isCritical = true,
                stojanovic = stojanovicInfo
            )
            27 -> DegreeInfo(
                degree = 27,
                theme = "Gemini Degree - Media Power",
                interpretation = "This planet influences masses through communication. Broadcasting to huge audiences, shaping public opinion. Major media presence and information dissemination.",
                stojanovic = stojanovicInfo
            )
            28 -> DegreeInfo(
                degree = 28,
                theme = "Cancer Degree - Household Name",
                interpretation = "This planet brings widespread recognition. Everyone knows who you are. Household name status - the kind of fame where first name is enough. Empirically found in beloved public figures.",
                isCritical = false,
                stojanovic = stojanovicInfo
            )

            else -> DegreeInfo(
                degree = normalizedDegree,
                theme = "Unknown",
                interpretation = "Degree interpretation not available.",
                stojanovic = stojanovicInfo
            )
        }
    }

    /**
     * Get a brief description of the degree position
     * @param degreeInSign Degree position within the sign (0-29)
     * @return Brief description of what this degree position means
     */
    fun getDegreeBriefDescription(degreeInSign: Int): String {
        val normalizedDegree = degreeInSign.coerceIn(0, 29)

        return when (normalizedDegree) {
            0 -> "First Degree - Pure Beginning"
            29 -> "Anaretic Degree - Last Chance Energy"
            in 1..9 -> "Early Degree - Raw & Unfiltered"
            in 10..19 -> "Middle Degree - Finding Your Style"
            in 20..28 -> "Late Degree - Playing the Long Game"
            else -> "Unknown"
        }
    }

    /**
     * Check if a degree is considered "critical"
     * Critical degrees: 0, 13, 26 in cardinal signs; 9, 21 in fixed signs; 4, 17 in mutable signs
     * Plus 29 (anaretic) is always critical
     */
    fun isCriticalDegree(degreeInSign: Int, sign: String): Boolean {
        val normalizedDegree = degreeInSign.coerceIn(0, 29)

        // 0 and 29 are always critical
        if (normalizedDegree == 0 || normalizedDegree == 29) return true

        val cardinalSigns = listOf("aries", "cancer", "libra", "capricorn")
        val fixedSigns = listOf("taurus", "leo", "scorpio", "aquarius")
        val mutableSigns = listOf("gemini", "virgo", "sagittarius", "pisces")

        val signLower = sign.lowercase()

        return when {
            signLower in cardinalSigns && (normalizedDegree == 13 || normalizedDegree == 26) -> true
            signLower in fixedSigns && (normalizedDegree == 9 || normalizedDegree == 21) -> true
            signLower in mutableSigns && (normalizedDegree == 4 || normalizedDegree == 17) -> true
            else -> false
        }
    }

    /**
     * Get detailed decan interpretation with meanings
     */
    fun getDecanInterpretation(degreeInSign: Int, sign: String): String {
        val normalizedDegree = degreeInSign.coerceIn(0, 29)
        val signLower = sign.lowercase()

        return when (normalizedDegree) {
            in 0..9 -> getFirstDecanInterpretation(signLower)
            in 10..19 -> getSecondDecanInterpretation(signLower)
            else -> getThirdDecanInterpretation(signLower)
        }
    }

    private fun getFirstDecanInterpretation(sign: String): String {
        return when (sign) {
            "aries" -> "First Decan of Aries (0-9°) - Pure Mars energy. The pioneer at their most raw and instinctive. You lead with courage, act on impulse, and blaze trails fearlessly."
            "taurus" -> "First Decan of Taurus (0-9°) - Pure Venus energy. The builder establishing foundations. You ground yourself through the senses, value stability, and cultivate what endures."
            "gemini" -> "First Decan of Gemini (0-9°) - Pure Mercury energy. The messenger in full curiosity mode. You connect ideas, communicate freely, and explore information with childlike wonder."
            "cancer" -> "First Decan of Cancer (0-9°) - Pure Moon energy. The nurturer at their most protective. You feel deeply, create sanctuary, and mother everything you touch."
            "leo" -> "First Decan of Leo (0-9°) - Pure Sun energy. The performer in full radiance. You shine authentically, create generously, and lead from the heart with natural confidence."
            "virgo" -> "First Decan of Virgo (0-9°) - Pure Mercury energy. The craftsperson perfecting their art. You analyze precisely, serve devotedly, and refine everything with discriminating care."
            "libra" -> "First Decan of Libra (0-9°) - Pure Venus energy. The diplomat seeking perfect balance. You harmonize conflicts, beautify spaces, and relate with natural grace and fairness."
            "scorpio" -> "First Decan of Scorpio (0-9°) - Pure Plutonian intensity. The detective uncovering hidden truths. You penetrate depths, transform completely, and merge with absolute commitment."
            "sagittarius" -> "First Decan of Sagittarius (0-9°) - Pure Jupiter expansion. The philosopher seeking ultimate truth. You explore widely, believe optimistically, and teach what you've discovered."
            "capricorn" -> "First Decan of Capricorn (0-9°) - Pure Saturn discipline. The architect building legacies. You climb methodically, master structures, and take responsibility with quiet authority."
            "aquarius" -> "First Decan of Aquarius (0-9°) - Pure Uranian innovation. The revolutionary breaking new ground. You innovate freely, connect universally, and envision humanity's potential."
            "pisces" -> "First Decan of Pisces (0-9°) - Pure Neptunian mysticism. The mystic dissolving boundaries. You feel everything, dream transcendently, and channel the collective unconscious."
            else -> "First Decan - Pure sign expression"
        }
    }

    private fun getSecondDecanInterpretation(sign: String): String {
        return when (sign) {
            "aries" -> "Second Decan of Aries (10-19°) - Leo influence adds theatrical flair. Your pioneering spirit gains royal confidence and creative self-expression. The warrior becomes a leader who inspires."
            "taurus" -> "Second Decan of Taurus (10-19°) - Virgo influence adds practical refinement. Your grounded nature gains analytical precision and service orientation. The builder becomes the craftsperson."
            "gemini" -> "Second Decan of Gemini (10-19°) - Libra influence adds social grace. Your curiosity gains diplomatic charm and aesthetic appreciation. The messenger becomes the peacemaker."
            "cancer" -> "Second Decan of Cancer (10-19°) - Scorpio influence adds emotional depth. Your nurturing gains transformative power and psychic intensity. The caretaker becomes the healer."
            "leo" -> "Second Decan of Leo (10-19°) - Sagittarius influence adds philosophical breadth. Your radiance gains wisdom and adventurous spirit. The performer becomes the teacher."
            "virgo" -> "Second Decan of Virgo (10-19°) - Capricorn influence adds strategic ambition. Your precision gains executive authority and long-term vision. The craftsperson becomes the master."
            "libra" -> "Second Decan of Libra (10-19°) - Aquarius influence adds humanitarian vision. Your harmony gains innovative ideals and collective consciousness. The diplomat becomes the reformer."
            "scorpio" -> "Second Decan of Scorpio (10-19°) - Pisces influence adds spiritual compassion. Your intensity gains mystical understanding and empathic connection. The detective becomes the shaman."
            "sagittarius" -> "Second Decan of Sagittarius (10-19°) - Aries influence adds bold initiative. Your philosophy gains courageous action and pioneering zeal. The teacher becomes the crusader."
            "capricorn" -> "Second Decan of Capricorn (10-19°) - Taurus influence adds material mastery. Your ambition gains sensual appreciation and resource building. The architect becomes the empire builder."
            "aquarius" -> "Second Decan of Aquarius (10-19°) - Gemini influence adds intellectual versatility. Your innovation gains communicative brilliance and adaptive thinking. The revolutionary becomes the networker."
            "pisces" -> "Second Decan of Pisces (10-19°) - Cancer influence adds emotional security. Your mysticism gains protective nurturing and intuitive safety. The mystic becomes the healer."
            else -> "Second Decan - Evolving expression"
        }
    }

    private fun getThirdDecanInterpretation(sign: String): String {
        return when (sign) {
            "aries" -> "Third Decan of Aries (20-29°) - Sagittarius influence adds visionary scope. Your courage gains philosophical wisdom and adventurous expansion. The warrior becomes the wise explorer."
            "taurus" -> "Third Decan of Taurus (20-29°) - Capricorn influence adds professional mastery. Your stability gains executive prowess and legacy building. The builder becomes the institution."
            "gemini" -> "Third Decan of Gemini (20-29°) - Aquarius influence adds progressive innovation. Your communication gains humanitarian ideals and collective vision. The messenger becomes the visionary."
            "cancer" -> "Third Decan of Cancer (20-29°) - Pisces influence adds universal compassion. Your nurturing gains spiritual transcendence and boundless empathy. The caretaker becomes the saint."
            "leo" -> "Third Decan of Leo (20-29°) - Aries influence adds pioneering courage. Your creativity gains warrior spirit and bold initiative. The performer becomes the champion."
            "virgo" -> "Third Decan of Virgo (20-29°) - Taurus influence adds enduring value. Your service gains patient persistence and material manifestation. The craftsperson becomes the artisan."
            "libra" -> "Third Decan of Libra (20-29°) - Gemini influence adds intellectual agility. Your diplomacy gains versatile communication and curious exploration. The peacemaker becomes the mediator."
            "scorpio" -> "Third Decan of Scorpio (20-29°) - Cancer influence adds emotional wisdom. Your transformation gains nurturing protection and intuitive care. The detective becomes the guardian."
            "sagittarius" -> "Third Decan of Sagittarius (20-29°) - Leo influence adds creative leadership. Your philosophy gains dramatic expression and generous heart. The teacher becomes the inspirational guide."
            "capricorn" -> "Third Decan of Capricorn (20-29°) - Virgo influence adds perfectionist standards. Your ambition gains meticulous craft and analytical precision. The architect becomes the expert."
            "aquarius" -> "Third Decan of Aquarius (20-29°) - Libra influence adds aesthetic harmony. Your innovation gains relational grace and beauty consciousness. The revolutionary becomes the artist."
            "pisces" -> "Third Decan of Pisces (20-29°) - Scorpio influence adds transformative depth. Your mysticism gains regenerative power and emotional intensity. The mystic becomes the alchemist."
            else -> "Third Decan - Mature expression"
        }
    }

    /**
     * Get element-based interpretation for degree ranges (legacy method)
     */
    fun getDecanRuler(degreeInSign: Int, sign: String): String {
        return getDecanInterpretation(degreeInSign, sign)
    }
}