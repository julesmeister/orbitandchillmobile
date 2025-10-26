package com.julesmeister.orbitandchill.service.synastry.compatibility

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Trust & Loyalty Compatibility Calculator
 *
 * Calculates trust and commitment potential based on Saturn aspects.
 * Saturn represents responsibility, commitment, and proven reliability over time.
 * Key aspects:
 * - Saturn-Venus: Loyal devotion in love
 * - Saturn-Sun: Reliable respect and dedication
 * - Saturn-Moon: Emotional security and stability
 * - Saturn-Saturn: Shared values about commitment
 */
object TrustCompatibility {

    fun calculateTrustCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        val saturn1 = chart1.planets.find { it.name.equals("saturn", ignoreCase = true) }
        val saturn2 = chart2.planets.find { it.name.equals("saturn", ignoreCase = true) }
        val venus1 = chart1.planets.find { it.name.equals("venus", ignoreCase = true) }
        val venus2 = chart2.planets.find { it.name.equals("venus", ignoreCase = true) }
        val sun1 = chart1.planets.find { it.name.equals("sun", ignoreCase = true) }
        val sun2 = chart2.planets.find { it.name.equals("sun", ignoreCase = true) }
        val moon1 = chart1.planets.find { it.name.equals("moon", ignoreCase = true) }
        val moon2 = chart2.planets.find { it.name.equals("moon", ignoreCase = true) }

        if (saturn1 == null || saturn2 == null) {
            return Pair(70, Pair("Trust potential looks good", "Based on available chart data, you show potential for building trust and loyalty over time."))
        }

        var score = 65
        val positives = mutableListOf<String>()
        val challenges = mutableListOf<String>()

        // Saturn-Venus aspects
        if (venus1 != null && venus2 != null) {
            val satVenAspect1 = getAspectBetween(saturn1.longitude, venus2.longitude)
            val satVenAspect2 = getAspectBetween(saturn2.longitude, venus1.longitude)

            when {
                satVenAspect1 == "Trine" || satVenAspect1 == "Sextile" || satVenAspect2 == "Trine" || satVenAspect2 == "Sextile" -> {
                    score += 22
                    positives.add("**Timeless loyalty and devotion (Saturn-Venus harmony):** Creates the foundation for lasting commitment where LOYALTY becomes the central operative principle. There's an immediate, quiet agreement: 'We are serious about this, and we are here for the long term.' This bond feels like a commitment for the long haul, with both partners growing more supportive, reliable, understanding, and worthy of trust over time. You become increasingly dependable to each other, building material reliability and emotional steadfastness. This aspect brings genuine seriousness to love—not heaviness, but depth and permanence. Both partners feel a profound sense of responsibility toward each other's well-being and happiness.")
                }
                satVenAspect1 == "Conjunction" || satVenAspect2 == "Conjunction" -> {
                    score += 18
                    positives.add("**Serious commitment and loyalty (Saturn-Venus conjunction):** Brings gravity and permanence to affection. The relationship feels significant from the start—this isn't casual or temporary. Trust develops through Saturn's patient, consistent devotion to Venus. There's willingness to make sacrifices when necessary and genuine interest in being responsible to each other. Over time, this aspect creates unshakeable loyalty and the kind of trust that comes from years of proven reliability.")
                }
                satVenAspect1 == "Square" || satVenAspect1 == "Opposition" || satVenAspect2 == "Square" || satVenAspect2 == "Opposition" -> {
                    score -= 5
                    challenges.add("**Saturn-Venus tension:** Can create trust challenges. The Saturn person may seem critical, withholding, or overly serious about the relationship, while Venus feels restricted or unappreciated. Building trust requires the Saturn person to express appreciation and affection, not just duty, and the Venus person to understand that Saturn's caution comes from caring deeply, not lack of feeling. Trust develops slowly but can become very strong if both partners work through initial resistance.")
                }
            }
        }

        // Saturn-Sun aspects
        if (sun1 != null && sun2 != null) {
            val satSunAspect1 = getAspectBetween(saturn1.longitude, sun2.longitude)
            val satSunAspect2 = getAspectBetween(saturn2.longitude, sun1.longitude)

            when {
                satSunAspect1 == "Trine" || satSunAspect1 == "Sextile" || satSunAspect2 == "Trine" || satSunAspect2 == "Sextile" -> {
                    score += 18
                    positives.add("**Rock-solid reliability (Saturn-Sun harmony):** Creates exceptional trust through consistent, reliable actions. Saturn is very dedicated and loyal to Sun, sincerely interested in being responsible and willing to make sacrifices when necessary. You prove your trustworthiness through time—not with grand gestures but through showing up repeatedly, following through on commitments, and maintaining integrity even when it's difficult. This builds profound mutual respect. You admire each other's character, honor each other's word, and can count on each other completely. This is the aspect of partners who become each other's rock.")
                }
                satSunAspect1 == "Conjunction" || satSunAspect2 == "Conjunction" -> {
                    score += 15
                    positives.add("**Serious mutual commitment (Saturn-Sun conjunction):** Creates a relationship based on respect, responsibility, and shared goals. Trust builds through demonstrated competence and reliability. You take each other seriously and hold each other to high standards—which paradoxically creates safety because you know neither will let the other down easily. This aspect favors long-term commitment built on mutual respect rather than just emotion.")
                }
                satSunAspect1 == "Square" || satSunAspect1 == "Opposition" || satSunAspect2 == "Square" || satSunAspect2 == "Opposition" -> {
                    score -= 8
                    challenges.add("**Saturn-Sun tension:** Can undermine trust if not handled maturely. Saturn may feel threatened by Sun's confidence or inadvertently undermine Sun's self-expression, while Sun feels criticized or limited by Saturn's caution. Building trust requires Saturn to support rather than diminish Sun's light, and Sun to appreciate Saturn's wisdom rather than seeing it as limitation. When both partners grow into these roles, this aspect can create powerful mutual respect.")
                }
            }
        }

        // Saturn-Moon aspects
        if (moon1 != null && moon2 != null) {
            val satMoonAspect1 = getAspectBetween(saturn1.longitude, moon2.longitude)
            val satMoonAspect2 = getAspectBetween(saturn2.longitude, moon1.longitude)

            when {
                satMoonAspect1 == "Sextile" || satMoonAspect1 == "Trine" || satMoonAspect2 == "Sextile" || satMoonAspect2 == "Trine" -> {
                    score += 20
                    positives.add("**Deep emotional security (Saturn-Moon harmony):** Brings profound emotional security and stability to the relationship. Both partners feel a deep sense of trust and can rely on each other through thick and thin. You create a safe space for vulnerability, knowing your partner won't betray your trust, use emotional information against you, or abandon you when things get difficult. This builds the rare kind of trust where you can be completely yourself—messy emotions, fears, insecurities—without fear of judgment or rejection. Over time, you become each other's emotional anchor, the person you turn to when life gets hard because you KNOW they'll be there.")
                }
                satMoonAspect1 == "Conjunction" || satMoonAspect2 == "Conjunction" -> {
                    score += 12
                    positives.add("**Emotional reliability (Saturn-Moon conjunction):** Creates emotional steadiness and commitment to nurturing each other. The relationship may start with some emotional reserve, but over time develops into deep, dependable care. Trust builds as both partners prove they won't abandon each other emotionally, even during difficult periods. This aspect favors lasting emotional bonds built on proven reliability rather than just chemistry.")
                }
                satMoonAspect1 == "Square" || satMoonAspect1 == "Opposition" || satMoonAspect2 == "Square" || satMoonAspect2 == "Opposition" -> {
                    score -= 10
                    challenges.add("**Saturn-Moon tension:** Can create emotional trust issues. Moon may feel emotionally unsafe, criticized, or that their feelings don't matter to Saturn. Saturn may feel overwhelmed by Moon's emotional needs or become emotionally distant as a defense. Building trust requires Saturn to validate Moon's feelings even when they seem irrational, and Moon to understand that Saturn's emotional reserve doesn't mean lack of caring. Trust develops slowly and requires conscious emotional work from both partners.")
                }
            }
        }

        // Saturn-Saturn aspects
        val satSatAspect = getAspectBetween(saturn1.longitude, saturn2.longitude)
        if (satSatAspect == "Trine" || satSatAspect == "Sextile" || satSatAspect == "Conjunction") {
            score += 8
            positives.add("**Shared maturity and values (Saturn-Saturn harmony):** Your Saturns harmonize, indicating similar approaches to responsibility, commitment, and long-term planning. You share fundamental values about loyalty and trustworthiness. What each partner considers 'keeping your word' aligns, making it easier to trust each other because you're playing by the same rules.")
        }

        // Build balanced interpretation
        val positivesText = if (positives.isNotEmpty()) {
            positives.joinToString("\n\n")
        } else {
            "While you don't have strong Saturn contacts for instant trust, loyalty can still develop beautifully through time and consistent behavior."
        }

        val challengesText = if (challenges.isNotEmpty()) {
            challenges.joinToString("\n\n")
        } else {
            "No major trust challenges detected. The main work is typical relationship maintenance: keeping promises, being consistent, and showing up for each other."
        }

        val description = if (positives.isEmpty()) {
            "Trust builds gradually through consistent actions"
        } else {
            "Excellent trust foundation"
        }

        val details = buildBalancedInterpretation(score, positivesText, challengesText)

        return Pair(score, Pair(description, details))
    }

    private fun buildBalancedInterpretation(
        score: Int,
        positives: String,
        challenges: String
    ): String {
        return """
            **What works ($score%):**
            $positives

            **What to work on (${100 - score}%):**
            $challenges

            **How to build trust:** ${getTrustAdvice(score)}
        """.trimIndent()
    }

    private fun getTrustAdvice(score: Int): String {
        return when {
            score >= 90 -> "Your chart shows exceptional trust-building potential. The strongest trust isn't given quickly—it's EARNED through repeated reliability. Focus on keeping promises (even small ones), being there for each other consistently, showing up during difficult times, and demonstrating integrity through actions rather than just words."
            score >= 75 -> "You have strong trust-building aspects. Continue developing this through consistent behavior: follow through on commitments, maintain emotional honesty, support each other during challenges, and build a track record of reliability. Trust deepens with time."
            score >= 60 -> "Trust requires conscious effort in your relationship. Establish clear expectations, communicate openly about needs, keep your word on both big and small matters, and be patient—Saturn teaches that the strongest trust develops slowly through proven track record rather than assumption."
            else -> "Building trust may be challenging and requires significant work from both partners. Consider couples therapy to develop healthy communication patterns. Focus on small, consistent actions that build reliability over time. Don't expect instant trust—earn it through demonstrated behavior over months and years."
        }
    }

    private fun getAspectBetween(lon1: Double, lon2: Double): String? {
        val diff = abs((lon1 - lon2 + 180) % 360 - 180)

        return when {
            diff <= 6 -> "Conjunction"
            abs(diff - 60) <= 4 -> "Sextile"
            abs(diff - 90) <= 5 -> "Square"
            abs(diff - 120) <= 6 -> "Trine"
            abs(diff - 180) <= 6 -> "Opposition"
            else -> null
        }
    }
}
