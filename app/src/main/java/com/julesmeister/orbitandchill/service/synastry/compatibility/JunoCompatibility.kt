package com.julesmeister.orbitandchill.service.synastry.compatibility

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Juno Compatibility Calculator
 *
 * Calculates long-term partnership compatibility (uses Venus positions as proxy for Juno asteroid).
 * Interprets through commitment/partnership lens rather than romance.
 * Provides BALANCED interpretations.
 */
object JunoCompatibility {

    fun calculateJunoCompatibility(
        chart1: NatalChartData,
        chart2: NatalChartData,
        person1Name: String = "Person 1",
        person2Name: String = "Person 2"
    ): Pair<Int, Pair<String, String>> {
        // Juno represents marriage and long-term commitment
        // Use Venus positions but interpret through partnership lens (not romance)
        val venus1 = chart1.planets.find { it.name.equals("venus", ignoreCase = true) }
        val venus2 = chart2.planets.find { it.name.equals("venus", ignoreCase = true) }

        if (venus1 == null || venus2 == null) {
            return Pair(70, Pair(
                "Partnership potential looks favorable",
                "While we can't calculate Juno (asteroid) positions, your charts show good partnership potential based on other compatibility factors."
            ))
        }

        val aspect = getAspectBetween(venus1.longitude, venus2.longitude)
        val sign1 = venus1.sign
        val sign2 = venus2.sign

        if (aspect != null) {
            return getAspectInterpretation(aspect, sign1, sign2, person1Name, person2Name)
        }

        return getElementInterpretation(sign1, sign2, person1Name, person2Name)
    }

    private fun getAspectInterpretation(
        aspect: String,
        sign1: String,
        sign2: String,
        person1Name: String,
        person2Name: String
    ): Pair<Int, Pair<String, String>> {
        return when (aspect) {
            "Conjunction" -> Pair(94, Pair(
                "Identical vision for marriage and life partnership",
                buildBalancedInterpretation(
                    score = 94,
                    positives = "Both partners approach commitment with the same mindset and values. You're aligned on fundamental partnership questions: How much independence vs togetherness? Traditional vs modern relationship roles? Financial priorities? Family planning? This makes major life decisions smoother - you're naturally on the same page about what committed partnership should look like. Less arguing over relationship structure, more building a shared life vision.",
                    negatives = "The 6% challenge: With such similar partnership styles, you might lack the perspective that comes from difference. If both avoid difficult relationship conversations, neither pushes for needed discussions. Can create an echo chamber where both partners' relationship blind spots go unaddressed. You might need outside perspective (therapy, mentors) to see what you're both missing."
                )
            ))
            "Trine" -> Pair(90, Pair(
                "Your commitment styles support and strengthen each other",
                buildBalancedInterpretation(
                    score = 90,
                    positives = "You complement each other's approach to partnership beautifully. One partner's strengths naturally fill the other's gaps - perhaps one excels at emotional support while the other handles practical matters, or one brings stability while the other adds flexibility. This creates a balanced partnership where you're genuinely better together than apart. Marriage becomes teamwork where both feel valued for their unique contributions.",
                    negatives = "The 10% challenge: This aspect is so harmonious you might avoid addressing real partnership problems, preferring to maintain peace. Can become complacent about the relationship, assuming it will always be easy. When serious challenges arise (illness, financial crisis, family conflict), you may be unprepared for how to maintain partnership through genuine difficulty."
                )
            ))
            "Sextile" -> Pair(85, Pair(
                "Build a strong partnership through mutual growth",
                buildBalancedInterpretation(
                    score = 85,
                    positives = "Your partnership styles are different but harmoniously so. You challenge each other to grow in commitment - one might teach better communication while the other models healthy boundaries. These differences spark growth rather than resentment. You help each other become better partners over time, creating a relationship that deepens and matures beautifully rather than stagnating.",
                    negatives = "The 15% challenge: This aspect requires active effort - it won't work automatically. You need to consciously learn from each other's different partnership approaches. Misunderstandings can occur if you assume your partner's commitment style should match yours. Requires ongoing communication about partnership needs and expectations."
                )
            ))
            "Opposition" -> Pair(42, Pair(
                "Fundamentally opposite partnership visions causing chronic conflict",
                buildBalancedInterpretation(
                    score = 42,
                    positives = "You can learn about partnership from completely different perspectives. What one partner lacks, the other provides. If both are willing to bridge the gap, you can create balance - combining independence and togetherness, tradition and modernity, practicality and idealism. Forces both to expand their understanding of what committed partnership can be.",
                    negatives = "The 58% challenge: You have deeply incompatible visions of what partnership should be. One needs independence and space; the other needs constant closeness. One wants traditional roles; the other needs equality. One is ready for deep commitment; the other feels suffocated. These aren't small differences - they're core incompatibilities that create constant friction over money, time, boundaries, and relationship structure. What makes one feel loved (e.g., lots of quality time together) makes the other feel trapped. What makes one feel respected (e.g., having separate bank accounts and friend groups) makes the other feel disconnected. Most find the ongoing compromise exhausting and feel they can never truly be themselves in the partnership. Both partners constantly feel like they're sacrificing fundamental needs."
                )
            ))
            "Square" -> Pair(32, Pair(
                "Severely clashing commitment styles - partnership extremely difficult",
                buildBalancedInterpretation(
                    score = 32,
                    positives = "This aspect forces MAJOR growth in partnership skills if you're both committed to the work. Successfully navigating this creates profound maturity and flexibility. You'll develop relationship skills most people never need to learn. If you make it through, you'll have an unusually resilient partnership.",
                    negatives = "The 68% challenge: Your commitment styles fundamentally clash at every turn. What one views as love feels like betrayal to the other. Different life timelines (one wants marriage now, the other needs more time), opposing financial values (one is generous and spontaneous, the other careful and planned), incompatible views on children/family, clashing needs for freedom vs togetherness create RELENTLESS conflict. You're essentially building two different relationships in your heads and then frustrated when reality doesn't match. Even daily decisions become battles because your instincts about partnership are incompatible. One's healthy boundary feels like rejection to the other. One's caring gesture feels controlling to the other. Even with counseling, many couples with this aspect eventually separate because the constant compromise feels like sacrificing who they are. This requires extraordinary emotional work most people can't sustain long-term."
                )
            ))
            else -> getElementInterpretation(sign1, sign2, person1Name, person2Name)
        }
    }

    private fun getElementInterpretation(
        sign1: String,
        sign2: String,
        person1Name: String,
        person2Name: String
    ): Pair<Int, Pair<String, String>> {
        val element1 = getElement(sign1)
        val element2 = getElement(sign2)

        val elementCompat = ElementCompatibility.getElementCompatibility(element1, element2)

        if (elementCompat != null) {
            // Adjust score slightly for Juno (partnership needs are stricter than romance)
            val adjustedScore = elementCompat.score - 3
            val description = getJunoElementDescription(element1, element2)
            val details = buildBalancedInterpretation(
                score = adjustedScore,
                positives = "$person1Name's approach to partnership ($element1) and $person2Name's approach ($element2): ${elementCompat.strengths}",
                negatives = elementCompat.challenges,
                advice = elementCompat.advice
            )
            return Pair(adjustedScore, Pair(description, details))
        }

        return Pair(50, Pair(
            "Moderate partnership compatibility",
            "Your partnership styles show moderate compatibility. Building a lasting commitment requires patience, clear communication about expectations, and willingness to compromise on fundamental needs."
        ))
    }

    private fun getJunoElementDescription(element1: String, element2: String): String {
        return when {
            element1 == element2 -> "Strong alignment in marriage and commitment values"
            (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") -> "Dynamic, growth-oriented partnership potential"
            (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") -> "Stable, nurturing long-term partnership"
            (element1 == "Fire" && element2 == "Water") || (element1 == "Water" && element2 == "Fire") -> "Requires balancing passion and emotional needs"
            (element1 == "Earth" && element2 == "Air") || (element1 == "Air" && element2 == "Earth") -> "Balancing stability needs with freedom needs"
            (element1 == "Fire" && element2 == "Earth") || (element1 == "Earth" && element2 == "Fire") -> "Adventure and security - different but potentially balanced"
            else -> "Different partnership styles requiring communication"
        }
    }

    private fun buildBalancedInterpretation(
        score: Int,
        positives: String,
        negatives: String,
        advice: String? = null
    ): String {
        val parts = mutableListOf<String>()

        parts.add("**What works ($score%):**\n$positives")
        parts.add("\n\n**What doesn't work (${100 - score}%):**\n$negatives")

        if (advice != null) {
            parts.add("\n\n**How to work with this:**\n$advice")
        }

        return parts.joinToString("")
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

    private fun getElement(sign: String): String {
        return when (sign.lowercase()) {
            "aries", "leo", "sagittarius" -> "Fire"
            "taurus", "virgo", "capricorn" -> "Earth"
            "gemini", "libra", "aquarius" -> "Air"
            "cancer", "scorpio", "pisces" -> "Water"
            else -> "Unknown"
        }
    }
}
