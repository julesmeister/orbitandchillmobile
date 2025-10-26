package com.julesmeister.orbitandchill.service.synastry.compatibility

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Moon Compatibility Calculator
 *
 * Calculates emotional compatibility based on Moon positions.
 * Provides BALANCED interpretations - both what works and what doesn't.
 */
object MoonCompatibility {

    fun calculateMoonCompatibility(
        chart1: NatalChartData,
        chart2: NatalChartData,
        person1Name: String = "Person 1",
        person2Name: String = "Person 2"
    ): Pair<Int, Pair<String, String>> {
        val moon1 = chart1.planets.find { it.name.equals("moon", ignoreCase = true) }
            ?: return Pair(50, Pair("Moon data not available", "Unable to calculate Moon compatibility"))
        val moon2 = chart2.planets.find { it.name.equals("moon", ignoreCase = true) }
            ?: return Pair(50, Pair("Moon data not available", "Unable to calculate Moon compatibility"))

        val aspect = getAspectBetween(moon1.longitude, moon2.longitude)
        val moon1Sign = moon1.sign
        val moon2Sign = moon2.sign

        if (aspect != null) {
            return getAspectInterpretation(aspect, moon1Sign, moon2Sign, person1Name, person2Name)
        }

        return getElementInterpretation(moon1Sign, moon2Sign, person1Name, person2Name)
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
                "Your Moons are conjunct - deep emotional understanding",
                buildBalancedInterpretation(
                    score = 95,
                    positives = "With both $person1Name and $person2Name having Moon in $sign1, you share the same emotional language and instinctive reactions. You understand each other's moods without explanation, know how to comfort each other intuitively, and feel emotionally safe together. This creates a profound sense of 'coming home' when you're together. Your emotional needs align so naturally that supporting each other feels effortless rather than draining.",
                    negatives = "The 5% challenge: With identical emotional processing, you might amplify each other's emotional patterns - both healthy and unhealthy. If both tend toward anxiety, you create an anxious household. If both avoid difficult emotions, neither pushes for emotional growth. The sameness that feels comfortable can also mean you don't learn from difference or develop emotional flexibility."
                )
            ))
            "Trine" -> Pair(90, Pair(
                "Your Moons trine - emotional harmony and comfort",
                buildBalancedInterpretation(
                    score = 90,
                    positives = "$person1Name's Moon in $sign1 and $person2Name's Moon in $sign2 create flowing emotional harmony. You instinctively know how to nurture and support each other. There's an ease to your emotional connection - no walking on eggshells, no confusion about moods. You bring each other comfort and emotional security naturally. This aspect creates the kind of relationship where you can truly relax and be yourself emotionally.",
                    negatives = "The 10% challenge: This aspect is so comfortable you might avoid emotional growth or difficult conversations. Can become emotionally complacent, not pushing each other to develop. If problems arise, both might sweep them under the rug to maintain harmony. The emotional ease might make you less prepared to handle crisis or significant stress when it inevitably comes."
                )
            ))
            "Sextile" -> Pair(85, Pair(
                "Your Moons sextile - supportive emotional connection",
                buildBalancedInterpretation(
                    score = 85,
                    positives = "The sextile between $person1Name's Moon in $sign1 and $person2Name's Moon in $sign2 brings complementary emotional styles. While you process feelings differently, these differences support rather than conflict. You help each other grow emotionally - one might teach emotional expression while the other models emotional stability. This creates a relationship where both partners feel understood even when approaching emotions from different angles.",
                    negatives = "The 15% challenge: This aspect requires active effort to reach its potential. You need to genuinely work to understand your partner's different emotional needs and not assume they're the same as yours. Communication about feelings needs to be explicit - you can't rely on intuitive understanding like trine/conjunction. Without effort, emotional disconnection can gradually develop."
                )
            ))
            "Opposition" -> Pair(40, Pair(
                "Your Moons oppose - emotionally incompatible needs and reactions",
                buildBalancedInterpretation(
                    score = 40,
                    positives = "$person1Name's Moon in $sign1 opposing $person2Name's Moon in $sign2 can create attraction through complementary emotional qualities. What one lacks emotionally, the other provides. There's potential for balance if both partners respect the other's completely different emotional approach. This opposition forces both to develop emotional skills they wouldn't naturally cultivate.",
                    negatives = "The 60% challenge: Your emotional needs are diametrically opposed. What makes one feel secure triggers anxiety in the other. When one needs closeness, the other needs space; when one needs to talk, the other needs silence. You constantly misread each other's moods and inadvertently hurt each other while trying to help. What comforts one can upset the other. Living together often feels like emotional whiplash - both feeling unsupported and misunderstood. This is one of the hardest aspects for long-term emotional intimacy because emotional safety is missing. Even with love, you make each other emotionally uncomfortable regularly."
                )
            ))
            "Square" -> Pair(30, Pair(
                "Your Moons square - severe emotional friction and misunderstanding",
                buildBalancedInterpretation(
                    score = 30,
                    positives = "With $person1Name's Moon in $sign1 square $person2Name's Moon in $sign2, you're forced to develop emotional resilience and understanding beyond your comfort zone. If you successfully navigate this, you'll develop profound emotional intelligence and flexibility. This aspect prevents emotional stagnation through constant challenge.",
                    negatives = "The 70% challenge: Your emotional needs actively clash and create chronic relationship pain. What comforts one deeply upsets the other. You trigger each other's worst emotional wounds without trying. One's coping mechanism is the other's trauma trigger. Both feel emotionally unsafe, unsupported, and fundamentally misunderstood. Simple things become complicated - how to spend weekends, how to handle stress, how to show care - everything requires negotiation because your instincts are incompatible. Even with therapy, this aspect requires ENORMOUS emotional work. Many couples eventually feel emotionally exhausted because you're fighting against instinctive incompatibility. One partner's emotional healing might come from closeness while the other's comes from space - you can't both get what you need simultaneously. This creates chronic emotional pain where both partners feel depleted."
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
            val description = "Moon signs show ${getElementDescription(sign1, sign2)} emotional connection"
            val details = buildBalancedInterpretation(
                score = elementCompat.score,
                positives = "$person1Name's Moon in $sign1 ($element1) and $person2Name's Moon in $sign2 ($element2): ${elementCompat.strengths}",
                negatives = elementCompat.challenges,
                advice = elementCompat.advice
            )
            return Pair(elementCompat.score, Pair(description, details))
        }

        return Pair(50, Pair(
            "Moderate Moon compatibility",
            "$person1Name's Moon in $sign1 and $person2Name's Moon in $sign2 show moderate emotional compatibility. Building understanding requires patience and clear communication about emotional needs."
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
