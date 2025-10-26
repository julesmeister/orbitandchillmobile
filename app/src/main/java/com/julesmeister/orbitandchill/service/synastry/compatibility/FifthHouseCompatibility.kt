package com.julesmeister.orbitandchill.service.synastry.compatibility

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * 5th House Compatibility Calculator
 *
 * Calculates compatibility in fun, romance, creativity, and dating based on 5th house positions.
 * The 5th house represents how you experience joy, pleasure, romance, and self-expression.
 * Provides BALANCED interpretations.
 */
object FifthHouseCompatibility {

    fun calculateFifthHouseCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        val fifthHouse1 = chart1.houses[4].cusp
        val fifthHouse2 = chart2.houses[4].cusp

        val house1Sign = SIGNS[(fifthHouse1 / 30).toInt()].replaceFirstChar { it.uppercase() }
        val house2Sign = SIGNS[(fifthHouse2 / 30).toInt()].replaceFirstChar { it.uppercase() }

        val aspect = getAspectBetween(fifthHouse1, fifthHouse2)

        return when (aspect) {
            "Conjunction" -> Pair(95, Pair(
                "5th houses conjunct - shared interests in fun, creativity, and romance!",
                buildBalancedInterpretation(
                    score = 95,
                    positives = "With both 5th house cusps in ${house1Sign}, you share nearly identical ideas about fun, pleasure, and romance. You enjoy the same activities, have similar creative outlets, and find joy in the same experiences. Dating feels natural because you both light up doing similar things. This creates effortless enjoyment of each other's company - you don't have to compromise on how to spend fun time together because you naturally want the same things. Vacations, hobbies, entertainment preferences align beautifully.",
                    negatives = "The 5% challenge: With such similar pleasure styles, you might lack variety and become routine. Can get stuck in a rut doing the same activities because you both like them. If one of you wants to try something new, the other might resist because you've found your comfort zone. Also, if both have the same creative expression, you might compete rather than complement. For example, if both are performers, who gets the spotlight?"
                )
            ))
            "Trine" -> Pair(90, Pair(
                "5th houses trine - natural joy and playfulness together",
                buildBalancedInterpretation(
                    score = 90,
                    positives = "Your 5th houses in ${house1Sign} and ${house2Sign} create flowing playful energy. You enhance each other's capacity for fun and creativity. Activities that bring joy to one also delight the other, even if expressed differently. There's a natural lightness to your connection - laughter comes easily, adventures feel exciting, and you bring out each other's playful side effortlessly. Time together feels energizing rather than draining. You support each other's creative pursuits enthusiastically.",
                    negatives = "The 10% challenge: This aspect is so fun and easy you might avoid serious topics or responsibilities when together. Can become 'all play, no work' where you neglect practical matters. If life gets stressful, you might struggle to support each other through hard times because the relationship is built on fun. Also, the ease might lead to taking the fun for granted - forgetting to plan special dates because 'we always have fun anyway.'"
                )
            ))
            "Sextile" -> Pair(85, Pair(
                "5th houses sextile - easy flow of creative and romantic energy",
                buildBalancedInterpretation(
                    score = 85,
                    positives = "The sextile between 5th houses in ${house1Sign} and ${house2Sign} brings complementary approaches to fun and romance. You introduce each other to new enjoyments - one might love active adventures while the other enjoys creative pursuits, and you both appreciate trying each other's favorite activities. This variety keeps the relationship fresh and exciting without causing conflict over how to spend time together. You expand each other's idea of what's fun.",
                    negatives = "The 15% challenge: This aspect requires active participation - you need to actually TRY each other's preferred activities, not just tolerate them. If one person dominates planning fun activities or the other is passive, the potential here is wasted. Also, your fun styles ARE different, so some activities one loves might bore the other. Requires compromise: 'Your turn to pick the activity this weekend, mine next weekend.'"
                )
            ))
            "Opposition" -> Pair(43, Pair(
                "5th houses oppose - incompatible ideas about fun and pleasure",
                buildBalancedInterpretation(
                    score = 43,
                    positives = "With 5th houses in opposite signs (${house1Sign} and ${house2Sign}), you can potentially balance each other IF both are willing. One might introduce adventure where the other brings relaxation, or one adds social fun while the other offers quiet creativity. If you respect the differences, you create a more well-rounded life together than either would have alone.",
                    negatives = "The 57% challenge: You seek fun and pleasure in fundamentally incompatible ways. What excites one bores or exhausts the other. One's ideal date is the other's nightmare: maybe one loves loud concerts and bars while the other prefers quiet dinners and museums. You rarely enjoy the same activities, making dating feel like constant compromise where neither is truly happy. Over time, couples often stop doing fun things together and pursue separate social lives, creating emotional distance. Vacations become negotiations where both feel they're sacrificing. Even parenting styles clash (5th house rules children) - one is playful, the other more serious."
                )
            ))
            "Square" -> Pair(35, Pair(
                "5th houses square - severely clashing approaches to pleasure and romance",
                buildBalancedInterpretation(
                    score = 35,
                    positives = "5th houses in square aspect (${house1Sign} and ${house2Sign}) force you to expand your definition of fun beyond your comfort zone. If you work at it, you develop flexibility and learn to enjoy things you wouldn't have tried alone. The friction can prevent complacency and keep the relationship dynamic.",
                    negatives = "The 65% challenge: Your ideas about pleasure actively clash - one's joy is the other's torture. Dating feels like work rather than fun. What's romantic to one feels awkward or annoying to the other. Creative expression styles conflict - one might be loud and showy, the other subtle and private. Even parenting styles (5th house rules children) create ongoing conflict: one wants strict rules, the other wants creative freedom. Many couples with this aspect eventually feel they can't truly relax and have fun together. Sex life can suffer too - the 5th house influences romantic/sexual expression, so clashing 5th houses can mean clashing desires for how sex should feel (playful vs serious, frequent vs occasional, adventurous vs traditional)."
                )
            ))
            else -> {
                // No major aspect - neutral compatibility
                Pair(58, Pair(
                    "Moderate potential for fun together - requires effort",
                    buildBalancedInterpretation(
                        score = 58,
                        positives = "Your 5th houses in ${house1Sign} and ${house2Sign} don't have a major aspect, meaning there's no automatic harmony or conflict in how you seek pleasure. This is workable - you can find common ground through active effort and genuine curiosity about what brings your partner joy.",
                        negatives = "The 42% challenge: No natural alignment in fun and romance. You'll need to actively work to find common ground in activities, dating, and creative pursuits. Success requires genuine curiosity about what brings your partner joy and regular willingness to try their preferred activities, not just your own. Without this effort, you may drift into separate recreational lives. Dating might feel effortful rather than natural - you have to think about what will work for both rather than just doing what naturally sounds fun."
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
