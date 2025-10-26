package com.julesmeister.orbitandchill.service.synastry.compatibility

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Business Compatibility Calculator
 *
 * Calculates professional collaboration potential based on Mercury, Jupiter, Saturn, and Midheaven.
 * Key aspects:
 * - Mercury-Jupiter: Idea exchange and strategic thinking
 * - Mercury-Saturn: Disciplined communication and planning
 * - Jupiter-Saturn: Vision balanced with structure (gold standard)
 * - Midheaven: Career goal alignment
 */
object BusinessCompatibility {

    fun calculateBusinessCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        val mercury1 = chart1.planets.find { it.name.equals("mercury", ignoreCase = true) }
        val mercury2 = chart2.planets.find { it.name.equals("mercury", ignoreCase = true) }
        val jupiter1 = chart1.planets.find { it.name.equals("jupiter", ignoreCase = true) }
        val jupiter2 = chart2.planets.find { it.name.equals("jupiter", ignoreCase = true) }
        val saturn1 = chart1.planets.find { it.name.equals("saturn", ignoreCase = true) }
        val saturn2 = chart2.planets.find { it.name.equals("saturn", ignoreCase = true) }

        if (mercury1 == null || mercury2 == null || jupiter1 == null || jupiter2 == null || saturn1 == null || saturn2 == null) {
            return Pair(70, Pair("Business potential looks promising", "Based on available chart data, you show good potential for professional collaboration."))
        }

        var score = 60
        val positives = mutableListOf<String>()
        val challenges = mutableListOf<String>()

        // Mercury-Jupiter aspects
        val mercJupAspect1 = getAspectBetween(mercury1.longitude, jupiter2.longitude)
        val mercJupAspect2 = getAspectBetween(mercury2.longitude, jupiter1.longitude)

        when {
            mercJupAspect1 == "Trine" || mercJupAspect2 == "Trine" -> {
                score += 18
                positives.add("**Excellent intellectual synergy (Mercury-Jupiter trine):** Outstanding business collaboration. The Jupiter person is genuinely enthusiastic about Mercury's ideas and brings expansive vision to practical thinking. Communication flows naturally—you think things through together and make realistic plans that are both ambitious and achievable. This aspect favors business partnerships, especially in fields requiring strategic planning, marketing, education, or consulting. Your combined intellectual and philosophical strengths boost productivity significantly.")
            }
            mercJupAspect1 == "Sextile" || mercJupAspect2 == "Sextile" -> {
                score += 15
                positives.add("**Supportive idea exchange (Mercury-Jupiter sextile):** Positive, flowing communication for business ventures. Conversations are lively and optimistic—you inspire each other's thinking. The Jupiter partner helps Mercury see bigger possibilities, while Mercury grounds Jupiter's vision with practical details. This combination works well for business partnerships where one handles operations while the other focuses on growth and expansion.")
            }
            mercJupAspect1 == "Square" || mercJupAspect2 == "Square" -> {
                score -= 5
                challenges.add("**Mercury-Jupiter square:** Can create business challenges. There may be problems following through on too-grand plans or promising more than can be delivered. Frequent interruptions and arguments about strategy can frustrate both partners. To succeed professionally, establish clear communication protocols and realistic project timelines. Don't let enthusiasm override practical limitations.")
            }
            mercJupAspect1 == "Opposition" || mercJupAspect2 == "Opposition" -> {
                score -= 3
                challenges.add("**Mercury-Jupiter opposition:** Creates dynamic tension in business decisions. One sees details, the other sees possibilities—this can either balance or clash. Success requires respecting both perspectives: the vision AND the logistics. Use this tension constructively by assigning complementary roles rather than competing approaches.")
            }
        }

        // Mercury-Saturn aspects
        val mercSatAspect1 = getAspectBetween(mercury1.longitude, saturn2.longitude)
        val mercSatAspect2 = getAspectBetween(mercury2.longitude, saturn1.longitude)

        when {
            mercSatAspect1 == "Conjunction" || mercSatAspect2 == "Conjunction" -> {
                score += 18
                positives.add("**Productive collaboration (Mercury-Saturn conjunction):** Strong potential for productive professional collaboration. You work together effectively on practical matters and problem-solving. There's deep respect for each other's intelligence and ability to think strategically. This aspect is excellent for business partnerships requiring careful analysis, contracts, legal work, or long-term planning. Communication is serious, focused, and results-oriented.")
            }
            mercSatAspect1 == "Trine" || mercSatAspect1 == "Sextile" || mercSatAspect2 == "Trine" || mercSatAspect2 == "Sextile" -> {
                score += 16
                positives.add("**Disciplined professional communication (Mercury-Saturn harmony):** Adds clarity, structure, and professionalism to business communication. You can work together with excellent focus and mutual respect. This aspect is highly favorable for business relationships—you help each other think realistically, maintain clear professional boundaries, and follow through on commitments. Excellent for partnerships involving finance, engineering, project management, or any field requiring precision and accountability.")
            }
            mercSatAspect1 == "Square" || mercSatAspect2 == "Square" -> {
                score -= 8
                challenges.add("**Mercury-Saturn square:** Can create communication barriers in professional settings. The Saturn person may come across as critical or dismissive of Mercury's ideas, while Mercury feels constrained or underestimated. Over time, subtle mental competitiveness can develop. To work together successfully, establish clear roles, avoid criticism in favor of constructive feedback, and recognize each partner's expertise in their domain.")
            }
        }

        // Jupiter-Saturn aspects: The gold standard
        val jupSatAspect = getAspectBetween(jupiter1.longitude, saturn2.longitude)
        val jupSatAspect2 = getAspectBetween(jupiter2.longitude, saturn1.longitude)

        when {
            jupSatAspect == "Trine" || jupSatAspect == "Sextile" || jupSatAspect2 == "Trine" || jupSatAspect2 == "Sextile" -> {
                score += 22
                positives.add("**Perfect vision-stability balance (Jupiter-Saturn harmony):** THE gold standard for successful business partnerships. This aspect combines optimism and generosity with realism and structure—a perfect fusion of qualities that boosts productivity exponentially. You stabilize and moderate each other beautifully: Jupiter brings growth opportunities and expansive vision, while Saturn provides discipline, risk management, and long-term planning. Together you make realistic yet ambitious plans. Business goals and ventures are naturally compatible. This is highly favorable for professional collaboration, helping both partners reach a balanced perspective that's hopeful yet grounded.")
            }
            jupSatAspect == "Conjunction" || jupSatAspect2 == "Conjunction" -> {
                score += 18
                positives.add("**Unified business philosophy (Jupiter-Saturn conjunction):** Creates a unified approach to business growth and structure. You share similar philosophies about expansion versus consolidation, risk versus security. This alignment makes strategic decisions easier and helps you build sustainable ventures together. Excellent for partnerships where long-term success matters more than quick wins.")
            }
        }

        // Midheaven aspects
        val mc1 = chart1.midheaven
        val mc2 = chart2.midheaven
        val mcAspect = getAspectBetween(mc1, mc2)

        if (mcAspect == "Trine" || mcAspect == "Sextile") {
            score += 8
            positives.add("**Aligned career goals (Midheaven harmony):** Your Midheavens harmonize, indicating similar professional objectives and aspirations. You support each other's ambitions and work well together in professional settings. This relationship can enhance both partners' public image and career success—you help each other rise to greater heights through mutual support and collaboration.")
        }

        // Build balanced interpretation
        val positivesText = if (positives.isNotEmpty()) {
            positives.joinToString("\n\n")
        } else {
            "While you don't have the classic 'business partnership' aspects, you can still work together successfully with clear roles, contracts, and regular communication."
        }

        val challengesText = if (challenges.isNotEmpty()) {
            challenges.joinToString("\n\n")
        } else {
            "No major business challenges detected. The main challenge will be typical professional matters: clear communication, defined roles, and managing expectations."
        }

        val description = if (positives.isEmpty()) {
            "Moderate business potential - requires clear communication"
        } else {
            "Strong business compatibility"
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

            **What to watch for (${100 - score}%):**
            $challenges

            **Recommendation:** ${getRecommendation(score)}
        """.trimIndent()
    }

    private fun getRecommendation(score: Int): String {
        return when {
            score >= 90 -> "Excellent business partnership potential. Your professional collaboration aspects are highly favorable. Consider formalizing business ventures with clear agreements that leverage each person's strengths."
            score >= 75 -> "Strong business compatibility. You can work together successfully in professional settings. Establish clear roles and regular communication protocols to maximize your natural synergy."
            score >= 60 -> "Moderate business potential. You can collaborate professionally with conscious effort. Define clear boundaries between personal and professional, put agreements in writing, and establish decision-making authority for each domain."
            else -> "Business partnership may be challenging. Consider keeping professional and personal relationships separate. If you do work together, hire a mediator for conflicts and maintain very clear contractual agreements."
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
