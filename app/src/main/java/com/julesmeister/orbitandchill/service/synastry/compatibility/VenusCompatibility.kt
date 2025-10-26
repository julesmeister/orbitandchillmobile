package com.julesmeister.orbitandchill.service.synastry.compatibility

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Venus Compatibility Calculator
 *
 * Calculates romantic compatibility based on Venus positions.
 * Provides BALANCED interpretations - both what works (score %) and what doesn't (100-score %).
 *
 * This file extracts Venus logic from CompatibilityService.kt for better organization.
 */
object VenusCompatibility {

    data class VenusScore(
        val score: Int,
        val description: String,
        val details: String
    )

    fun calculateVenusCompatibility(
        chart1: NatalChartData,
        chart2: NatalChartData,
        person1Name: String = "Person 1",
        person2Name: String = "Person 2"
    ): Pair<Int, Pair<String, String>> {
        val venus1 = chart1.planets.find { it.name.equals("venus", ignoreCase = true) }
            ?: return Pair(50, Pair("Venus data not available", "Unable to calculate Venus compatibility"))
        val venus2 = chart2.planets.find { it.name.equals("venus", ignoreCase = true) }
            ?: return Pair(50, Pair("Venus data not available", "Unable to calculate Venus compatibility"))

        val aspect = getAspectBetween(venus1.longitude, venus2.longitude)
        val venus1Sign = venus1.sign
        val venus2Sign = venus2.sign

        // If there's a major aspect, use aspect-based interpretation
        if (aspect != null) {
            return getAspectInterpretation(aspect, venus1Sign, venus2Sign, person1Name, person2Name)
        }

        // Otherwise, use element-based interpretation
        return getElementInterpretation(venus1Sign, venus2Sign, person1Name, person2Name)
    }

    private fun getAspectInterpretation(
        aspect: String,
        sign1: String,
        sign2: String,
        person1Name: String,
        person2Name: String
    ): Pair<Int, Pair<String, String>> {
        return when (aspect) {
            "Conjunction" -> Pair(95, Pair(
                "Your Venuses are conjunct - strong romantic attraction and shared values!",
                buildBalancedInterpretation(
                    score = 95,
                    positives = "With both $person1Name and $person2Name having Venus in $sign1, you share identical love languages and romantic desires. You naturally understand how to please each other, appreciate the same expressions of affection, and find beauty in the same things. This creates an effortless romantic flow where you both give and receive love in ways that deeply resonate. The attraction is magnetic and your values align beautifully.",
                    negatives = "The 5% challenge: With such similar romantic styles, you might lack the growth that comes from difference. Can become predictable or routine without variety. If both have the shadow side of this Venus sign, you might enable each other's less healthy patterns rather than balancing them. For example, if both are possessive, you might become a jealous couple together."
                )
            ))
            "Trine" -> Pair(90, Pair(
                "Your Venuses trine - natural harmony in love and affection",
                buildBalancedInterpretation(
                    score = 90,
                    positives = "$person1Name's Venus in $sign1 and $person2Name's Venus in $sign2 form a harmonious trine, creating easy, flowing romantic energy. You intuitively understand each other's needs for affection and pleasure. There's a natural grace to your interactions - no awkwardness, just smooth connection. You bring out each other's romantic side effortlessly, making dating feel natural and enjoyable rather than forced or anxiety-inducing.",
                    negatives = "The 10% challenge: This aspect is SO harmonious you might avoid necessary relationship conflicts. Can become complacent - so comfortable you stop putting in effort. The ease might lead to taking each other for granted. Without friction, you may not develop skills for handling disagreements, making any conflict feel jarring when it inevitably arises."
                )
            ))
            "Sextile" -> Pair(85, Pair(
                "Your Venuses sextile - easy flow of romantic energy",
                buildBalancedInterpretation(
                    score = 85,
                    positives = "The sextile between $person1Name's Venus in $sign1 and $person2Name's Venus in $sign2 brings complementary romantic styles that enhance each other. While different, your approaches to love and pleasure support rather than clash. You each bring something the other appreciates, creating variety without conflict. This aspect encourages growth in how you both experience and express love, keeping the romance fresh and interesting.",
                    negatives = "The 15% challenge: This aspect requires some effort to activate fully - it won't work magically on its own. You need to actively appreciate and learn from your differences. If you're passive about the relationship, you might miss the potential here. Also, your love languages ARE different, so you still need to communicate needs clearly rather than assuming your partner just knows."
                )
            ))
            "Opposition" -> Pair(45, Pair(
                "Your Venuses oppose - magnetic attraction but fundamentally different love styles",
                buildBalancedInterpretation(
                    score = 45,
                    positives = "$person1Name's Venus in $sign1 opposing $person2Name's Venus in $sign2 creates intense magnetic attraction. You're fascinated by each other because you're so different. There's a 'completing each other' dynamic where you offer what the other lacks. Initial chemistry is STRONG. This aspect can teach you both about love through experiencing a completely different approach.",
                    negatives = "The 55% challenge: You speak completely different love languages. What makes one feel loved might leave the other cold. Values about money, pleasure, and romance are diametrically opposed. Ongoing work is required to constantly translate between different romantic needs. One needs closeness, the other needs space; one is traditional, the other is unconventional; one is practical about love, the other is idealistic. Many find this exhausting long-term. Without maturity and commitment to understanding each other, you'll constantly feel unloved despite your partner's best efforts."
                )
            ))
            "Square" -> Pair(35, Pair(
                "Your Venuses square - seriously challenging romantic compatibility",
                buildBalancedInterpretation(
                    score = 35,
                    positives = "With $person1Name's Venus in $sign1 square $person2Name's Venus in $sign2, you're forced to grow and expand your understanding of love. This aspect prevents complacency and creates passionate (if difficult) intensity. Successfully navigating this creates relationship skills and emotional maturity. If you work through the challenges, you'll have profound understanding of different love styles.",
                    negatives = "The 65% challenge: Your approaches to love actively clash. What one finds romantic, the other finds irritating or meaningless. Different spending habits cause conflict, social preferences clash, and you rarely agree on how to show affection. One's love language is the other's annoyance. This creates ongoing frustration where both feel unloved despite trying. Dates that would delight one person might be torture for the other. Financial values conflict - one is generous, the other is frugal; one spends on experiences, the other on security. While some overcome this with therapy and constant communication, most find it creates chronic dissatisfaction. This is not a 'different but complementary' situation - it's 'different and conflicting.'"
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

        // Get detailed element compatibility
        val elementCompat = ElementCompatibility.getElementCompatibility(element1, element2)

        if (elementCompat != null) {
            val description = "Venus signs show ${getElementDescription(sign1, sign2)} romantic compatibility"
            val details = buildBalancedInterpretation(
                score = elementCompat.score,
                positives = "$person1Name's Venus in $sign1 ($element1) and $person2Name's Venus in $sign2 ($element2): ${elementCompat.strengths}",
                negatives = elementCompat.challenges,
                advice = elementCompat.advice
            )
            return Pair(elementCompat.score, Pair(description, details))
        }

        // Fallback if element lookup fails
        return Pair(50, Pair(
            "Moderate Venus compatibility",
            "$person1Name's Venus in $sign1 and $person2Name's Venus in $sign2 show moderate compatibility. Success requires understanding and appreciating your different approaches to love and romance."
        ))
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

    private fun getElementDescription(sign1: String, sign2: String): String {
        val element1 = getElement(sign1)
        val element2 = getElement(sign2)

        return when {
            element1 == element2 -> "strong"
            (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") -> "excellent"
            (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") -> "excellent"
            (element1 == "Fire" && element2 == "Earth") || (element1 == "Earth" && element2 == "Fire") -> "challenging"
            (element1 == "Air" && element2 == "Water") || (element1 == "Water" && element2 == "Air") -> "challenging"
            else -> "moderate"
        }
    }
}
