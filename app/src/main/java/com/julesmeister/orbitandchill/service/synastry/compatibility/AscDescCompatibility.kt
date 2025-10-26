package com.julesmeister.orbitandchill.service.synastry.compatibility

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Ascendant-Descendant Compatibility Calculator
 *
 * Calculates personality and first impression compatibility based on Ascendant positions.
 * The Ascendant represents how you present yourself; Descendant represents what you seek in partners.
 * Provides BALANCED interpretations.
 */
object AscDescCompatibility {

    fun calculateAscDescCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        val asc1 = chart1.ascendant
        val desc1 = (asc1 + 180) % 360
        val asc2 = chart2.ascendant

        val asc1Sign = SIGNS[(asc1 / 30).toInt()].replaceFirstChar { it.uppercase() }
        val asc2Sign = SIGNS[(asc2 / 30).toInt()].replaceFirstChar { it.uppercase() }
        val desc1Sign = SIGNS[(desc1 / 30).toInt()].replaceFirstChar { it.uppercase() }

        val aspect = getAspectBetween(asc2, desc1)

        return when (aspect) {
            "Conjunction" -> Pair(95, Pair(
                "Your Ascendant conjuncts their Descendant - powerful magnetic attraction!",
                buildBalancedInterpretation(
                    score = 95,
                    positives = "With your ${asc2Sign} rising matching their ${desc1Sign} descendant, you naturally embody the qualities they're drawn to in a partner. There's instant recognition - you feel like exactly what they've been looking for. This creates powerful magnetic attraction and a sense that you 'complete' each other. You balance their personality naturally, bringing out their best self while they help you shine. First impressions are excellent - you immediately like how the other presents themselves.",
                    negatives = "The 5% challenge: This aspect can create some projection where one person sees the 'ideal partner' rather than the real person. The person whose Descendant is activated might put the other on a pedestal initially. If the Ascendant person doesn't actually embody those Descendant qualities deeply, disillusionment can occur once you get to know each other beyond surface presentation. Also, very strong initial attraction can sometimes overshadow incompatibilities in other areas."
                )
            ))
            "Opposition" -> Pair(90, Pair(
                "Your Ascendants oppose - complementary personalities",
                buildBalancedInterpretation(
                    score = 90,
                    positives = "${asc1Sign} rising and ${asc2Sign} rising are opposite signs, creating the classic 'opposites attract' dynamic. You approach life from contrasting but complementary angles. What one lacks, the other provides naturally. This creates fascination and balance - you see the world differently but this expands both your perspectives. There's strong attraction through difference. You balance each other's extremes: one might be more introverted, the other extroverted; one more cautious, the other more bold.",
                    negatives = "The 10% challenge: Opposite approaches can clash in daily life. What feels natural to one feels foreign to the other. Social situations might be tricky - you present yourselves very differently, which can be embarrassing or frustrating. One might feel the other is 'too much' or 'not enough' in social settings. The challenge is honoring these differences rather than trying to make your partner more like you. If both are rigid about their approach to life, this opposition creates friction rather than balance."
                )
            ))
            "Trine" -> Pair(85, Pair(
                "Your Ascendants trine - natural rapport and understanding",
                buildBalancedInterpretation(
                    score = 85,
                    positives = "With ${asc1Sign} rising and ${asc2Sign} rising in harmonious trine, you naturally 'get' each other's vibe. Your social styles mesh easily, you present yourselves to the world in compatible ways, and there's immediate comfort in each other's presence. You don't have to explain yourselves or adjust your personality around each other - you can just be yourselves and it works beautifully. Friends and family probably like both of you because you present as a cohesive couple.",
                    negatives = "The 15% challenge: This aspect is so comfortable you might lack the growth that comes from difference. Can become too similar, like roommates rather than dynamic partners. May avoid necessary conflicts because everything feels so smooth. The ease might lead to taking each other for granted or becoming complacent. Without some friction from other chart aspects, the relationship might lack excitement or the push to evolve."
                )
            ))
            "Sextile" -> Pair(80, Pair(
                "Your Ascendants sextile - easy communication and harmony",
                buildBalancedInterpretation(
                    score = 80,
                    positives = "${asc1Sign} rising and ${asc2Sign} rising create easy, flowing interaction. You communicate well, understand each other's perspective naturally, and bring out positive traits in each other. There's mutual respect for how each person approaches life. This aspect makes being together feel natural and enjoyable - no awkwardness, just smooth connection. You complement each other's social styles without being identical.",
                    negatives = "The 20% challenge: This aspect requires some effort to fully activate - it's not automatic like trine or conjunction. You need to actively appreciate and engage with each other's different approach to life. If you're passive about the relationship, you might not tap into this potential. Also, your presentation styles ARE different enough that some coordination is needed for couple activities or events."
                )
            ))
            "Square" -> Pair(38, Pair(
                "Your Ascendants square - clashing personalities and social styles",
                buildBalancedInterpretation(
                    score = 38,
                    positives = "With ${asc1Sign} rising square ${asc2Sign} rising, you're forced to grow beyond your comfort zone in how you present yourself and approach life. If you can appreciate these differences, you help each other develop flexibility and see the world from a completely different angle. The friction can create growth if both are willing to learn from the other's perspective.",
                    negatives = "The 62% challenge: You approach life in fundamentally incompatible ways. Your social styles actively clash - what feels authentic to one seems fake or wrong to the other. First impressions, life approach, personal style, and how you navigate the world are at odds. You often embarrass or annoy each other socially: one thinks the other is too loud/quiet, too casual/formal, too friendly/reserved. This creates constant friction in how you present as a couple and makes it hard to feel truly comfortable together in public or private. Family gatherings can be awkward because your social styles don't mesh. May require one person to suppress their natural personality around the other's social circle."
                )
            ))
            else -> {
                // No major aspect - neutral compatibility
                Pair(55, Pair(
                    "Neutral compatibility in personality expression",
                    buildBalancedInterpretation(
                        score = 55,
                        positives = "Your ${asc1Sign} rising and their ${asc2Sign} rising don't have a major aspect, meaning there's no automatic harmony or conflict. This is a blank slate - you can build rapport through conscious effort and genuine interest in each other's perspective. No predetermined chemistry, but also no predetermined friction.",
                        negatives = "The 45% challenge: There's no major clash but also no special chemistry in how you present yourselves. No instant recognition or magnetic pull from first impressions. You'll need to work to understand each other's perspective and social style. Building rapport requires genuine effort and interest in appreciating your partner's different approach to life. Without effort, you might feel like you never truly 'get' how the other operates socially."
                    )
                ))
            }
        }
    }

    private fun buildBalancedInterpretation(
        score: Int,
        positives: String,
        negatives: String
    ): String {
        return """
            **What works ($score%):**
            $positives

            **What doesn't work (${100 - score}%):**
            $negatives
        """.trimIndent()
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
