package com.julesmeister.orbitandchill.service.love

/**
 * Style and Compatibility Calculations
 */
internal object LoveStyleCalculator {

    fun calculateLoveStyleProfile(
        venus: VenusAnalysis,
        mars: MarsAnalysis,
        moon: MoonLoveAnalysis
    ): LoveStyleProfile {
        val primaryStyle = determinePrimaryLoveStyle(venus, mars, moon)
        val secondaryStyle = determineSecondaryLoveStyle(venus, mars, moon)
        val profileData = LoveProfileConstants.LOVE_STYLE_PROFILES[primaryStyle]
            ?: LoveCalculatorUtils.getDefaultLoveStyleProfile()

        return LoveStyleProfile(
            primaryStyle = primaryStyle,
            secondaryStyle = secondaryStyle,
            description = profileData.description,
            idealDate = profileData.idealDate,
            flirtingStyle = profileData.flirtingStyle,
            relationshipPace = profileData.relationshipPace,
            commitmentReadiness = profileData.commitmentReadiness
        )
    }

    fun calculateCompatibilityIndicators(
        venus: VenusAnalysis,
        house7: House7Analysis
    ): CompatibilityIndicators {
        val bestMatches = LoveProfileConstants.BEST_COMPATIBILITY_MATCHES[venus.venusSign.replaceFirstChar { it.uppercase() }] ?: emptyList()
        val challengingMatches = LoveProfileConstants.CHALLENGING_COMPATIBILITY_MATCHES[venus.venusSign.replaceFirstChar { it.uppercase() }] ?: emptyList()

        return CompatibilityIndicators(
            bestMatches = bestMatches,
            challengingMatches = challengingMatches,
            elementCompatibility = calculateElementCompatibility(venus.venusElement),
            modalityCompatibility = calculateModalityCompatibility(venus.venusMode)
        )
    }

    fun calculateLoveMatches(venusSign: String): List<LoveMatchScore> {
        val bestMatches = LoveProfileConstants.BEST_COMPATIBILITY_MATCHES[venusSign.replaceFirstChar { it.uppercase() }] ?: emptyList()
        val challengingMatches = LoveProfileConstants.CHALLENGING_COMPATIBILITY_MATCHES[venusSign.replaceFirstChar { it.uppercase() }] ?: emptyList()

        val matches = mutableListOf<LoveMatchScore>()

        // Add best matches with high scores
        bestMatches.forEach { sign ->
            matches.add(LoveMatchScore(
                sign = sign,
                score = 85f + (0..10).random(), // 85-95 range
                description = "Highly compatible with your Venus in $venusSign. Natural attraction and understanding.",
                matchingFactors = listOf("Element harmony", "Complementary values", "Similar love language")
            ))
        }

        // Add challenging matches with lower scores
        challengingMatches.forEach { sign ->
            matches.add(LoveMatchScore(
                sign = sign,
                score = 60f + (0..15).random(), // 60-75 range
                description = "Challenging but growth-oriented match. Requires understanding and compromise.",
                matchingFactors = listOf("Different approaches", "Growth potential", "Complementary lessons")
            ))
        }

        // Add neutral matches
        val allSigns = listOf("Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
            "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces")
        val neutralSigns = allSigns.filter { it !in bestMatches && it !in challengingMatches && it != venusSign }

        neutralSigns.take(3).forEach { sign ->
            matches.add(LoveMatchScore(
                sign = sign,
                score = 70f + (0..10).random(), // 70-80 range
                description = "Moderate compatibility. Success depends on other chart factors.",
                matchingFactors = listOf("Neutral baseline", "Individual variation")
            ))
        }

        return matches.sortedByDescending { it.score }.take(5)
    }

    private fun determinePrimaryLoveStyle(venus: VenusAnalysis, mars: MarsAnalysis, moon: MoonLoveAnalysis): String {
        return when {
            venus.venusSign in listOf("Pisces", "Cancer", "Neptune") -> "Romantic Dreamer"
            mars.marsSign in listOf("Aries", "Leo", "Scorpio") -> "Passionate Pursuer"
            venus.venusSign in listOf("Taurus", "Capricorn", "Virgo") -> "Steady Builder"
            venus.venusSign in listOf("Gemini", "Libra", "Aquarius") -> "Playful Connector"
            mars.marsSign in listOf("Scorpio", "Pluto") -> "Intense Transformer"
            moon.moonSign in listOf("Sagittarius", "Aquarius") -> "Free Spirit"
            else -> "Balanced Lover"
        }
    }

    private fun determineSecondaryLoveStyle(venus: VenusAnalysis, mars: MarsAnalysis, moon: MoonLoveAnalysis): String {
        return when {
            moon.moonSign in listOf("Cancer", "Pisces") -> "Nurturing"
            mars.marsSign in listOf("Gemini", "Aquarius") -> "Intellectual"
            venus.venusSign in listOf("Leo", "Sagittarius") -> "Adventurous"
            else -> "Supportive"
        }
    }

    private fun calculateElementCompatibility(element: String): Map<String, Float> {
        return when (element) {
            "Fire" -> mapOf("Fire" to 0.9f, "Air" to 0.85f, "Earth" to 0.6f, "Water" to 0.5f)
            "Earth" -> mapOf("Earth" to 0.9f, "Water" to 0.85f, "Fire" to 0.6f, "Air" to 0.5f)
            "Air" -> mapOf("Air" to 0.9f, "Fire" to 0.85f, "Water" to 0.6f, "Earth" to 0.5f)
            "Water" -> mapOf("Water" to 0.9f, "Earth" to 0.85f, "Air" to 0.6f, "Fire" to 0.5f)
            else -> mapOf("Fire" to 0.7f, "Earth" to 0.7f, "Air" to 0.7f, "Water" to 0.7f)
        }
    }

    private fun calculateModalityCompatibility(mode: String): Map<String, Float> {
        return when (mode) {
            "Cardinal" -> mapOf("Cardinal" to 0.7f, "Fixed" to 0.8f, "Mutable" to 0.6f)
            "Fixed" -> mapOf("Fixed" to 0.7f, "Cardinal" to 0.8f, "Mutable" to 0.6f)
            "Mutable" -> mapOf("Mutable" to 0.7f, "Cardinal" to 0.6f, "Fixed" to 0.6f)
            else -> mapOf("Cardinal" to 0.7f, "Fixed" to 0.7f, "Mutable" to 0.7f)
        }
    }
}
