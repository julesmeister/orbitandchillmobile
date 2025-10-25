package com.julesmeister.orbitandchill.service

/**
 * Degree Interpretation Service
 *
 * Provides interpretations based on specific degree positions within zodiac signs.
 * Uses a simplified system based on degree ranges with thematic meanings.
 * For more detailed work, Sabian Symbols can be added for each individual degree.
 */

object DegreeInterpretationService {

    data class DegreeInfo(
        val degree: Int,
        val theme: String,
        val interpretation: String,
        val isCritical: Boolean = false
    )

    /**
     * Get degree interpretation for a specific degree within a sign
     * @param degreeInSign Degree position within the sign (0-29)
     * @return DegreeInfo object with thematic interpretation
     */
    fun getDegreeInterpretation(degreeInSign: Int): DegreeInfo {
        val normalizedDegree = degreeInSign.coerceIn(0, 29)

        return when (normalizedDegree) {
            // Critical degrees (0-1 and 29 are especially potent)
            0 -> DegreeInfo(
                degree = 0,
                theme = "Pure Beginning",
                interpretation = "This is a power degree of pure potential and new beginnings. There's an urgency to express this planet's energy in its rawest, most pioneering form. You're learning to initiate this energy from scratch.",
                isCritical = true
            )
            29 -> DegreeInfo(
                degree = 29,
                theme = "Completion & Mastery",
                interpretation = "This is an anaretic degree - the final degree of karmic completion. There's wisdom here, but also urgency. You're finishing something important with this planet's energy, preparing for transition. Old soul vibes.",
                isCritical = true
            )

            // First decan (0-9 degrees) - Pure sign energy
            in 1..9 -> DegreeInfo(
                degree = normalizedDegree,
                theme = "Pure Expression",
                interpretation = "Early degrees carry the pure, unfiltered essence of this sign. You're learning to express this planet's energy in its most authentic form. Fresh, enthusiastic, sometimes naive, but always genuine."
            )

            // Second decan (10-19 degrees) - Sign energy developing complexity
            in 10..19 -> DegreeInfo(
                degree = normalizedDegree,
                theme = "Developing Mastery",
                interpretation = "Middle degrees show this planet maturing in expression. You've moved past the basics and are developing nuance, skill, and deeper understanding. You're building real competence here."
            )

            // Third decan (20-28 degrees) - Sign energy reaching wisdom
            in 20..28 -> DegreeInfo(
                degree = normalizedDegree,
                theme = "Wisdom & Integration",
                interpretation = "Later degrees carry maturity and wisdom. You're integrating this planet's lessons at a deeper level. There's experience here, the ability to teach others, and refined expression."
            )

            else -> DegreeInfo(
                degree = normalizedDegree,
                theme = "Unknown",
                interpretation = "Degree interpretation not available."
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
            29 -> "Anaretic Degree - Karmic Completion"
            in 1..9 -> "Early Degree - Pure Expression"
            in 10..19 -> "Middle Degree - Developing Mastery"
            in 20..28 -> "Late Degree - Wisdom"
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