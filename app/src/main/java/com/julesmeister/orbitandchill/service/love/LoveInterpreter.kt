package com.julesmeister.orbitandchill.service.love

import com.julesmeister.orbitandchill.service.getOrdinalSuffix

/**
 * Love Interpreter - Generates text interpretations for love analysis
 */
internal object LoveInterpreter {

    // ═════════════════════════════════════════════════════════════════════════════
    // SUMMARY BUILDERS
    // ═════════════════════════════════════════════════════════════════════════════

    fun buildLoveSummary(
        venus: VenusAnalysis,
        mars: MarsAnalysis,
        moon: MoonLoveAnalysis,
        house7: House7Analysis,
        loveStyle: LoveStyleProfile
    ): String {
        return "Your love style is ${loveStyle.primaryStyle} with a ${loveStyle.secondaryStyle} approach. " +
               "With Venus in ${venus.venusSign}, you express love ${getVenusSummaryPhrase(venus.venusSign)}. " +
               "Mars in ${mars.marsSign} means you pursue desires ${getMarsSummaryPhrase(mars.marsSign)}. " +
               "Your Moon in ${moon.moonSign} needs ${getMoonSummaryPhrase(moon.moonSign)} for emotional security. " +
               "In partnerships (7th house in ${house7.sign}), you seek ${getHouse7SummaryPhrase(house7.sign)}."
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // STRENGTHS AND CHALLENGES
    // ═════════════════════════════════════════════════════════════════════════════

    fun buildLoveStrengths(
        venus: VenusAnalysis,
        mars: MarsAnalysis,
        moon: MoonLoveAnalysis,
        house5: House5Analysis
    ): List<String> {
        val strengths = mutableListOf<String>()

        // Add Venus strengths
        strengths.addAll(venus.romanticStrengths.take(2))

        // Add Mars-based strengths
        strengths.add(getMarsStrength(mars.marsSign))

        // Add Moon-based strengths
        strengths.add(getMoonStrength(moon.moonSign))

        // Add house 5 strengths if planets present
        if (house5.planetsInHouse.isNotEmpty()) {
            strengths.add("Natural creativity and playfulness in romance")
        }

        return strengths.take(5)
    }

    fun buildLoveChallenges(
        venus: VenusAnalysis,
        mars: MarsAnalysis,
        moon: MoonLoveAnalysis
    ): List<String> {
        val challenges = mutableListOf<String>()

        // Add Venus challenges
        challenges.addAll(venus.romanticChallenges.take(2))

        // Add Mars-based challenges
        challenges.add(getMarsChallenge(mars.marsSign))

        // Add Moon-based challenges
        challenges.add(getMoonChallenge(moon.moonSign))

        return challenges.take(4)
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // ACTION STEPS
    // ═════════════════════════════════════════════════════════════════════════════

    fun buildLoveActionSteps(venusSign: String): List<String> {
        return LoveProfileConstants.LOVE_ACTION_STEPS[venusSign.replaceFirstChar { it.uppercase() }]
            ?: listOf(
                "Practice self-awareness about your relationship patterns",
                "Communicate your needs clearly to partners",
                "Balance independence with intimacy",
                "Choose partners who respect your authentic self"
            )
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // INTERPRETATION BUILDERS
    // ═════════════════════════════════════════════════════════════════════════════

    fun buildVenusInterpretation(venus: VenusAnalysis): String {
        return "Your Venus in ${venus.venusSign} in the ${venus.venusHouse}${getOrdinalSuffix(venus.venusHouse)} house shapes your love expression: ${venus.loveLanguage}"
    }

    fun buildMarsInterpretation(mars: MarsAnalysis): String {
        return "Your Mars in ${mars.marsSign} in the ${mars.marsHouse}${getOrdinalSuffix(mars.marsHouse)} house shows how you pursue: ${mars.pursuitApproach}"
    }

    fun buildMoonInterpretation(moon: MoonLoveAnalysis): String {
        return "Your Moon in ${moon.moonSign} in the ${moon.moonHouse}${getOrdinalSuffix(moon.moonHouse)} house reveals emotional needs: ${moon.emotionalNeeds}"
    }

    fun buildHouse7Interpretation(house7: House7Analysis): String {
        val planetsText = if (house7.planetsInHouse.isNotEmpty()) {
            " With ${house7.planetsInHouse.joinToString(", ")} in your 7th house, partnerships are a major life focus."
        } else ""
        return "Your 7th house in ${house7.sign} shows your partnership style: ${house7.partnershipStyle}$planetsText"
    }

    fun buildHouse5Interpretation(house5: House5Analysis): String {
        val planetsText = if (house5.planetsInHouse.isNotEmpty()) {
            " With ${house5.planetsInHouse.joinToString(", ")} here, romance and creativity are emphasized in your life."
        } else ""
        return "Your 5th house in ${house5.sign} shapes your dating style: ${house5.datingApproach}$planetsText"
    }

    fun buildCompatibilitySummary(compatibility: CompatibilityIndicators): String {
        val bestMatchesText = compatibility.bestMatches.take(3).joinToString(", ")
        val challengingText = compatibility.challengingMatches.take(2).joinToString(", ")

        return "Your best matches tend to be with $bestMatchesText signs. " +
               "Challenging but growth-oriented matches include $challengingText. " +
               "Remember, complete compatibility requires comparing full charts, not just Sun signs."
    }

    fun buildTimingInterpretation(timing: RelationshipTiming): String {
        return "Current phase: ${timing.currentPhase}. ${timing.bestTimingForLove}. " +
               "Look for these opportunity windows: ${timing.opportunityWindows.joinToString("; ") { "${it.planet} ${it.aspect} - ${it.opportunity}" }}"
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // HELPER FUNCTIONS
    // ═════════════════════════════════════════════════════════════════════════════

    private fun getVenusSummaryPhrase(sign: String): String {
        return LoveSignConstants.VENUS_SIGN_INTERPRETATIONS[sign.replaceFirstChar { it.uppercase() }]?.summaryPhrase
            ?: "in your own unique way"
    }

    private fun getMarsSummaryPhrase(sign: String): String {
        return LoveSignConstants.MARS_SIGN_INTERPRETATIONS[sign.replaceFirstChar { it.uppercase() }]?.summaryPhrase
            ?: "in your characteristic way"
    }

    private fun getMoonSummaryPhrase(sign: String): String {
        return LoveEmotionalConstants.MOON_LOVE_INTERPRETATIONS[sign.replaceFirstChar { it.uppercase() }]?.summaryPhrase
            ?: "balanced emotional support"
    }

    private fun getHouse7SummaryPhrase(sign: String): String {
        return LoveEmotionalConstants.HOUSE7_INTERPRETATIONS[sign.replaceFirstChar { it.uppercase() }]?.idealPartnerTraits
            ?: "someone who complements your nature"
    }

    private fun getMarsStrength(sign: String): String {
        return LoveSignConstants.MARS_SIGN_INTERPRETATIONS[sign.replaceFirstChar { it.uppercase() }]?.strength
            ?: "Authentic self-expression in love"
    }

    private fun getMarsChallenge(sign: String): String {
        return LoveSignConstants.MARS_SIGN_INTERPRETATIONS[sign.replaceFirstChar { it.uppercase() }]?.challenge
            ?: "Watch for unconscious patterns"
    }

    private fun getMoonStrength(sign: String): String {
        return LoveEmotionalConstants.MOON_LOVE_INTERPRETATIONS[sign.replaceFirstChar { it.uppercase() }]?.strength
            ?: "Balanced emotional awareness"
    }

    private fun getMoonChallenge(sign: String): String {
        return LoveEmotionalConstants.MOON_LOVE_INTERPRETATIONS[sign.replaceFirstChar { it.uppercase() }]?.challenge
            ?: "Watch for emotional extremes"
    }
}
