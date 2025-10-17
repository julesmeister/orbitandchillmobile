package com.julesmeister.orbitandchill.service

/**
 * Dignity Interpretation Service
 *
 * Provides interpretations for planetary dignities (essential dignities)
 * Dignities determine how well a planet functions in a particular sign
 *
 * Types of dignities:
 * - Domicile/Ruler: Planet is in its home sign (strongest)
 * - Exaltation: Planet functions exceptionally well (elevated)
 * - Detriment: Planet is in opposite of home sign (challenged)
 * - Fall: Planet is in opposite of exaltation (weakened)
 *
 * Enhanced with practical guidance:
 * - For strong dignities (Domicile/Exaltation): How to use advantages
 * - For weak dignities (Detriment/Fall): How to work around challenges
 *
 * Architecture:
 * - DignityInterpretationData.kt: Structured data classes
 * - DignityInterpretations.kt: Detailed interpretations with practical guidance
 * - This service: Main API with backward compatibility
 */
object DignityInterpretationService {

    /**
     * Get dignity type for a planet in a sign
     * @param planet Planet name (lowercase: sun, moon, mercury, etc.)
     * @param sign Sign name (lowercase: aries, taurus, etc.)
     * @return DignityType or null if no special dignity
     */
    fun getDignity(planet: String, sign: String): DignityType? {
        val p = planet.lowercase()
        val s = sign.lowercase()

        return when {
            domicileMap[p]?.contains(s) == true -> DignityType.DOMICILE
            exaltationMap[p] == s -> DignityType.EXALTATION
            detrimentMap[p]?.contains(s) == true -> DignityType.DETRIMENT
            fallMap[p] == s -> DignityType.FALL
            else -> null
        }
    }

    /**
     * Get structured dignity interpretation with practical guidance
     * @param planet Planet name (lowercase)
     * @param sign Sign name (lowercase)
     * @return DignityInterpretation object or null if no special dignity
     */
    fun getStructuredInterpretation(planet: String, sign: String): DignityInterpretation? {
        val dignity = getDignity(planet, sign) ?: return null
        val p = planet.lowercase()

        return DignityInterpretations.getAllDignityInterpretations()[p]?.get(dignity)
    }

    /**
     * Get interpretation for a planet's dignity in a sign
     * @param planet Planet name (lowercase)
     * @param sign Sign name (lowercase)
     * @param format Output format: "full" for complete interpretation, "summary" for brief, "legacy" for old format
     * @return Interpretation string or empty if no special dignity
     */
    fun getDignityInterpretation(planet: String, sign: String, format: String = "full"): String {
        val dignity = getDignity(planet, sign) ?: return ""
        val p = planet.lowercase()

        // Try structured interpretation first (new format with practical guidance)
        val structured = getStructuredInterpretation(planet, sign)
        if (structured != null) {
            return when (format) {
                "summary" -> structured.toSummary()
                "legacy" -> getLegacyInterpretation(p, dignity)
                else -> structured.toFullInterpretation()
            }
        }

        // Fallback to legacy interpretations
        return getLegacyInterpretation(p, dignity)
    }

    /**
     * Get legacy interpretation (backward compatibility)
     */
    private fun getLegacyInterpretation(planet: String, dignity: DignityType): String {
        return when (dignity) {
            DignityType.DOMICILE -> domicileInterpretations[planet] ?: ""
            DignityType.EXALTATION -> exaltationInterpretations[planet] ?: ""
            DignityType.DETRIMENT -> detrimentInterpretations[planet] ?: ""
            DignityType.FALL -> fallInterpretations[planet] ?: ""
        }
    }

    /**
     * Check if detailed structured interpretation is available
     */
    fun hasDetailedInterpretation(planet: String, sign: String): Boolean {
        return getStructuredInterpretation(planet, sign) != null
    }

    /**
     * Domicile (Rulership) - Planets in their home signs
     * Includes modern rulerships for outer planets
     */
    private val domicileMap = mapOf(
        "sun" to listOf("leo"),
        "moon" to listOf("cancer"),
        "mercury" to listOf("gemini", "virgo"),
        "venus" to listOf("taurus", "libra"),
        "mars" to listOf("aries", "scorpio"),
        "jupiter" to listOf("sagittarius", "pisces"),
        "saturn" to listOf("capricorn", "aquarius"),
        "uranus" to listOf("aquarius"),
        "neptune" to listOf("pisces"),
        "pluto" to listOf("scorpio")
    )

    /**
     * Exaltation - Planets at their highest expression
     * Includes modern exaltations for outer planets
     */
    private val exaltationMap = mapOf(
        "sun" to "aries",
        "moon" to "taurus",
        "mercury" to "virgo",
        "venus" to "pisces",
        "mars" to "capricorn",
        "jupiter" to "cancer",
        "saturn" to "libra",
        "uranus" to "scorpio",
        "neptune" to "cancer",
        "pluto" to "aries"
    )

    /**
     * Detriment - Planets opposite their home (challenged)
     * Includes modern detriments for outer planets
     */
    private val detrimentMap = mapOf(
        "sun" to listOf("aquarius"),
        "moon" to listOf("capricorn"),
        "mercury" to listOf("sagittarius", "pisces"),
        "venus" to listOf("scorpio", "aries"),
        "mars" to listOf("libra", "taurus"),
        "jupiter" to listOf("gemini", "virgo"),
        "saturn" to listOf("cancer", "leo"),
        "uranus" to listOf("leo"),
        "neptune" to listOf("virgo"),
        "pluto" to listOf("taurus")
    )

    /**
     * Fall - Planets opposite their exaltation (weakened)
     * Includes modern falls for outer planets
     */
    private val fallMap = mapOf(
        "sun" to "libra",
        "moon" to "scorpio",
        "mercury" to "pisces",
        "venus" to "virgo",
        "mars" to "cancer",
        "jupiter" to "capricorn",
        "saturn" to "aries",
        "uranus" to "taurus",
        "neptune" to "capricorn",
        "pluto" to "libra"
    )

    /**
     * DOMICILE (Rulership) Interpretations
     */
    private val domicileInterpretations = mapOf(
        "sun" to "The Sun in Leo is in its domicile, radiating natural confidence and creative power. You express your authentic self effortlessly and shine without trying. Leadership comes naturally, and you embody solar qualities in their purest form - warmth, generosity, creativity, and natural authority. This placement strengthens the Sun's expression, allowing its energy to flow freely and powerfully.",

        "moon" to "The Moon in Cancer is in its domicile, expressing emotional depth and nurturing instincts in their most natural form. You feel deeply and instinctively understand emotional needs - yours and others'. This placement gives powerful intuition, strong connection to family and home, and the ability to create emotional safety. Your feelings flow naturally and you're comfortable with emotional expression.",

        "mercury" to "Mercury in Gemini or Virgo is in its domicile, giving exceptional mental abilities and communication skills. Your mind works quickly, clearly, and effectively. In Gemini, Mercury expresses through versatile thinking and social communication. In Virgo, it manifests as analytical precision and practical intelligence. Either way, mental faculties function at their peak - learning, communicating, and processing information come naturally.",

        "venus" to "Venus in Taurus or Libra is in its domicile, expressing love and aesthetic appreciation in pure form. In Taurus, Venus manifests as sensual pleasure and material beauty. In Libra, as social grace and relationship harmony. Either placement enhances your natural charm, artistic abilities, and capacity for love. You understand beauty, value, and relationship dynamics instinctively and create harmony effortlessly.",

        "mars" to "Mars in Aries or Scorpio is in its domicile, giving powerful drive and effective action. In Aries, Mars expresses as direct, pioneering courage and immediate action. In Scorpio, as strategic power and transformative will. Either placement strengthens your ability to assert yourself, pursue goals, and overcome obstacles. Your energy, courage, and competitive spirit function at their strongest.",

        "jupiter" to "Jupiter in Sagittarius or Pisces is in its domicile, expressing expansion and wisdom naturally. In Sagittarius, Jupiter manifests as philosophical seeking and adventurous growth. In Pisces, as spiritual compassion and transcendent faith. Either placement enhances your optimism, generosity, and ability to find meaning. You naturally expand consciousness, inspire others, and attract good fortune.",

        "saturn" to "Saturn in Capricorn or Aquarius is in its domicile, bringing powerful discipline and authentic authority. In Capricorn, Saturn expresses as practical mastery and sustained achievement. In Aquarius, as structured innovation and social responsibility. Either placement strengthens your ability to build lasting structures, exercise wise authority, and achieve through patient effort. Discipline and maturity come naturally."
    )

    /**
     * EXALTATION Interpretations
     */
    private val exaltationInterpretations = mapOf(
        "sun" to "The Sun exalted in Aries shines with pioneering courage and dynamic initiative. Your self-expression is bold, direct, and fearless. You naturally take leadership roles and aren't afraid to stand out or go first. This placement elevates the Sun's confidence and willpower, giving you exceptional ability to assert your identity and inspire others through brave action.",

        "moon" to "The Moon exalted in Taurus brings stable, grounded emotional nature. Your feelings are steady and reliable, not prone to excessive fluctuation. You find emotional security through material comfort, sensual pleasure, and connection to nature. This placement elevates the Moon's nurturing quality, giving you exceptional ability to provide emotional stability and create lasting comfort for yourself and others.",

        "mercury" to "Mercury exalted in Virgo brings precision, analytical power, and practical intelligence to peak expression. Your mind excels at detailed analysis, problem-solving, and useful application of knowledge. You think systematically and communicate with clarity and purpose. This placement elevates Mercury's mental faculties, giving you exceptional ability to organize information and apply intelligence practically.",

        "venus" to "Venus exalted in Pisces expresses love in its most transcendent, unconditional form. You love with compassion, empathy, and spiritual depth. Beauty has mystical quality for you, and relationships can feel divinely inspired. This placement elevates Venus's capacity for love beyond personal attachment into universal compassion, giving you exceptional ability to love without conditions and see beauty in everything.",

        "mars" to "Mars exalted in Capricorn brings disciplined, strategic action to peak effectiveness. Your drive is controlled, ambitious, and directed toward lasting achievement. You combine martial energy with saturnian discipline, making you exceptionally capable of sustained effort and strategic success. This placement elevates Mars's ability to accomplish goals through patient, methodical, powerful action.",

        "jupiter" to "Jupiter exalted in Cancer brings nurturing wisdom and emotional generosity to peak expression. Your optimism is emotionally grounded and your faith includes compassionate care for others. You expand consciousness through emotional and familial connections. This placement elevates Jupiter's benevolence, giving you exceptional ability to provide both material and emotional abundance while maintaining genuine care.",

        "saturn" to "Saturn exalted in Libra brings balanced judgment and fair authority to peak expression. Your discipline includes social grace, and your structures serve harmony and justice. You understand that true authority requires fairness and that lasting achievement includes relationship balance. This placement elevates Saturn's wisdom, giving you exceptional ability to create just, balanced, enduring structures."
    )

    /**
     * DETRIMENT Interpretations
     */
    private val detrimentInterpretations = mapOf(
        "sun" to "The Sun in Aquarius (detriment) experiences tension between individual expression and group consciousness. You may struggle between being yourself and fitting into collective ideals. Personal ego meets resistance from need for social progress and objectivity. This challenges you to develop authentic individuality that serves the collective rather than opposing it. The lesson is integrating personal will with humanitarian vision.",

        "moon" to "The Moon in Capricorn (detriment) experiences emotional restriction and difficulty with vulnerability. Feelings meet demands for control and practical achievement. You may struggle to express emotions freely or feel they're weakness rather than wisdom. This challenges you to develop emotional maturity - learning that feelings can be both acknowledged and managed, that vulnerability and strength aren't opposites. The lesson is emotional authority.",

        "mercury" to "Mercury in Sagittarius or Pisces (detriment) experiences tension between detail and vision, or logic and intuition. In Sagittarius, precise thinking meets expansive philosophy - you may struggle with details while grasping big pictures. In Pisces, rational analysis meets intuitive feeling - logic dissolves into impressions. This challenges you to integrate different ways of knowing, developing both precision and vision, both logic and intuition.",

        "venus" to "Venus in Scorpio or Aries (detriment) experiences tension in relationships and values. In Scorpio, harmony meets intensity - you may struggle between peace and psychological depth. In Aries, relationship needs meet independent action - cooperation conflicts with self-assertion. This challenges you to develop authentic relating that includes both depth and independence, learning that real love can handle intensity and autonomy.",

        "mars" to "Mars in Libra or Taurus (detriment) experiences difficulty with direct action and assertion. In Libra, drive meets need for harmony - you may struggle to act decisively without considering all perspectives. In Taurus, quick action meets slow deliberation - impatience conflicts with careful approach. This challenges you to develop strategic action that includes consideration and patience while maintaining effectiveness.",

        "jupiter" to "Jupiter in Gemini or Virgo (detriment) experiences tension between expansion and analysis. In Gemini, unified vision fragments into multiple perspectives. In Virgo, faith meets critical analysis - optimism conflicts with practical assessment. This challenges you to develop grounded wisdom - learning that real growth includes detailed understanding, that genuine faith can withstand analysis, integrating belief with discernment.",

        "saturn" to "Saturn in Cancer or Leo (detriment) experiences difficulty with emotional warmth and creative expression within structure. In Cancer, discipline meets emotional flow - control conflicts with nurturing. In Leo, restriction meets creative self-expression - responsibility limits spontaneous joy. This challenges you to develop structures that support rather than suppress emotion and creativity, learning that true authority can be both strong and warm."
    )

    /**
     * FALL Interpretations
     */
    private val fallInterpretations = mapOf(
        "sun" to "The Sun in Libra (fall) experiences diminished sense of individual will in favor of relationship harmony. Your identity may depend too much on others' approval or partnership. Self-assertion feels selfish or disruptive to balance you seek. This challenges you to develop authentic identity within relationship - learning that true partnership requires two whole individuals, that harmony doesn't mean self-erasure. The work is maintaining self while relating.",

        "moon" to "The Moon in Scorpio (fall) experiences emotional intensity that can overwhelm natural lunar receptivity. Feelings become compulsive or controlling rather than flowing. You may struggle with emotional manipulation or being manipulated. Security feels impossible without total control. This challenges you to develop emotional power without control - learning that vulnerability is strength, that deep feelings needn't be weaponized. The work is transforming emotional patterns.",

        "mercury" to "Mercury in Pisces (fall) experiences dissolution of clear thinking into intuitive impressions. Logical analysis becomes difficult when everything feels interconnected. You may struggle with practical communication or distinguishing facts from feelings. Mental boundaries dissolve. This challenges you to develop intuitive intelligence - learning that not all truth is logical, that some understanding transcends words. The work is valuing both reason and revelation.",

        "venus" to "Venus in Virgo (fall) experiences critical analysis disrupting natural appreciation and love. You may focus on flaws rather than beauty, on what's wrong rather than what's lovely. Perfectionism prevents enjoyment. Relationships feel like projects to fix. This challenges you to develop discriminating love - learning that real appreciation includes honest assessment, that genuine affection can improve without criticizing. The work is loving what is while supporting growth.",

        "mars" to "Mars in Cancer (fall) experiences action disrupted by emotional sensitivity. Drive becomes defensive rather than assertive. You may act from hurt feelings rather than clear will. Anger feels unsafe or becomes passive-aggressive. This challenges you to develop protective courage - learning that true strength includes emotional awareness, that effective action can be both powerful and caring. The work is asserting yourself without aggression or defensiveness.",

        "jupiter" to "Jupiter in Capricorn (fall) experiences faith restricted by practical limitations and conservative caution. Optimism meets harsh reality. You may struggle to believe in possibilities when facing real constraints. Expansion feels irresponsible. This challenges you to develop realistic faith - learning that genuine optimism acknowledges limits, that true growth includes patient building. The work is maintaining vision while respecting reality.",

        "saturn" to "Saturn in Aries (fall) experiences discipline disrupted by impulsive action. Patience conflicts with need for immediate results. You may struggle between restraint and bold initiative. Long-term planning feels limiting to spontaneous drive. This challenges you to develop disciplined courage - learning that real strength includes both action and restraint, that true achievement requires patient boldness. The work is combining initiative with sustained effort."
    )
}
