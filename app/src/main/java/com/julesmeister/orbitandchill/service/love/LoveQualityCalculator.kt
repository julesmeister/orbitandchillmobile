package com.julesmeister.orbitandchill.service.love

import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Calculates scores for love qualities based on chart factors.
 * Similar to CareerPathCalculator - ranks qualities by importance for the individual.
 */
internal object LoveQualityCalculator {

    /**
     * Calculate ranked love qualities based on all chart factors.
     * Returns qualities sorted by score (highest first).
     */
    fun calculateRankedQualities(
        venus: VenusAnalysis,
        mars: MarsAnalysis,
        moon: MoonLoveAnalysis,
        house5: House5Analysis,
        house7: House7Analysis,
        house8: House8Analysis,
        chartData: NatalChartData
    ): List<LoveQualityScore> {
        val qualityScores = mutableMapOf<String, Float>()
        val qualityFactors = mutableMapOf<String, MutableList<String>>()
        val qualityCategories = mutableMapOf<String, String>()
        val qualityDescriptions = mutableMapOf<String, String>()

        // Helper to add quality score
        fun addQuality(
            quality: String,
            baseScore: Float,
            category: String,
            factor: String,
            description: String
        ) {
            qualityScores[quality] = (qualityScores[quality] ?: 0f) + baseScore
            qualityFactors.getOrPut(quality) { mutableListOf() }.add(factor)
            qualityCategories[quality] = category
            qualityDescriptions[quality] = description
        }

        // Apply all scoring factors
        applyVenusInfluence(venus, ::addQuality)
        applyMarsInfluence(mars, ::addQuality)
        applyMoonInfluence(moon, ::addQuality)
        applyHouse5Influence(house5, ::addQuality)
        applyHouse7Influence(house7, ::addQuality)
        applyHouse8Influence(house8, ::addQuality)
        applyElementalInfluence(venus.venusElement, mars.marsElement, moon.moonElement, ::addQuality)
        applyPlanetaryInfluence(chartData, ::addQuality)

        // Sort and format results
        return sortAndFormatResults(qualityScores, qualityFactors, qualityCategories, qualityDescriptions)
    }

    private fun applyVenusInfluence(
        venus: VenusAnalysis,
        addQuality: (String, Float, String, String, String) -> Unit
    ) {
        // Venus-dominant qualities based on sign
        when (venus.venusSign) {
            "Aries", "Leo", "Sagittarius" -> {
                addQuality("Physical Affection", 0.25f, "Physical", "Venus in ${venus.venusSign}",
                    "You feel most loved through touch, passion, and physical presence")
                addQuality("Spontaneous Romance", 0.20f, "Emotional", "Venus in ${venus.venusSign}",
                    "Grand gestures and exciting surprises mean the world to you")
            }
            "Taurus", "Virgo", "Capricorn" -> {
                addQuality("Consistent Presence", 0.25f, "Emotional", "Venus in ${venus.venusSign}",
                    "Showing up reliably matters more than grand gestures")
                addQuality("Thoughtful Actions", 0.22f, "Physical", "Venus in ${venus.venusSign}",
                    "Practical help and tangible care speak your love language")
            }
            "Gemini", "Libra", "Aquarius" -> {
                addQuality("Intellectual Connection", 0.25f, "Intellectual", "Venus in ${venus.venusSign}",
                    "Mental chemistry and great conversations are essential")
                addQuality("Shared Interests", 0.20f, "Intellectual", "Venus in ${venus.venusSign}",
                    "Having hobbies and curiosity in common keeps you engaged")
            }
            "Cancer", "Scorpio", "Pisces" -> {
                addQuality("Emotional Depth", 0.25f, "Emotional", "Venus in ${venus.venusSign}",
                    "You need to feel emotionally safe and deeply understood")
                addQuality("Nurturing Care", 0.22f, "Emotional", "Venus in ${venus.venusSign}",
                    "Being cared for and caring for others fulfills you")
            }
        }

        // Venus house influence
        when (venus.venusHouse) {
            1, 5, 7 -> {
                addQuality("Direct Expression", 0.15f, "Communication", "Venus in ${venus.venusHouse}th house",
                    "You appreciate when love is expressed openly and clearly")
            }
            2, 6, 10 -> {
                addQuality("Stability & Security", 0.15f, "Emotional", "Venus in ${venus.venusHouse}th house",
                    "Knowing your relationship is built on solid ground matters")
            }
            3, 9, 11 -> {
                addQuality("Growth & Exploration", 0.15f, "Intellectual", "Venus in ${venus.venusHouse}th house",
                    "You thrive when relationships help you learn and expand")
            }
            4, 8, 12 -> {
                addQuality("Intimacy & Trust", 0.15f, "Emotional", "Venus in ${venus.venusHouse}th house",
                    "Deep emotional bonds and vulnerability are your priority")
            }
        }
    }

    private fun applyMarsInfluence(
        mars: MarsAnalysis,
        addQuality: (String, Float, String, String, String) -> Unit
    ) {
        // Mars influences desire and pursuit style
        when (mars.marsSign) {
            "Aries", "Leo", "Sagittarius" -> {
                addQuality("Passionate Pursuit", 0.18f, "Physical", "Mars in ${mars.marsSign}",
                    "You're drawn to confident, enthusiastic partners who go after what they want")
                addQuality("Playful Competition", 0.15f, "Intellectual", "Mars in ${mars.marsSign}",
                    "A bit of friendly challenge and adventure excites you")
            }
            "Taurus", "Virgo", "Capricorn" -> {
                addQuality("Steady Determination", 0.18f, "Emotional", "Mars in ${mars.marsSign}",
                    "You value partners who show consistent effort over time")
                addQuality("Physical Sensuality", 0.16f, "Physical", "Mars in ${mars.marsSign}",
                    "Slow, sensual experiences appeal to your desire nature")
            }
            "Gemini", "Libra", "Aquarius" -> {
                addQuality("Mental Stimulation", 0.18f, "Intellectual", "Mars in ${mars.marsSign}",
                    "Clever banter and intellectual challenge attract you")
                addQuality("Social Connection", 0.15f, "Communication", "Mars in ${mars.marsSign}",
                    "You want a partner who can navigate social situations well")
            }
            "Cancer", "Scorpio", "Pisces" -> {
                addQuality("Emotional Intensity", 0.18f, "Emotional", "Mars in ${mars.marsSign}",
                    "You're attracted to depth, mystery, and emotional power")
                addQuality("Protective Devotion", 0.16f, "Emotional", "Mars in ${mars.marsSign}",
                    "Feeling deeply cared for and protected matters to you")
            }
        }
    }

    private fun applyMoonInfluence(
        moon: MoonLoveAnalysis,
        addQuality: (String, Float, String, String, String) -> Unit
    ) {
        // Moon influences emotional needs
        when (moon.moonSign) {
            "Aries", "Leo", "Sagittarius" -> {
                addQuality("Emotional Independence", 0.17f, "Emotional", "Moon in ${moon.moonSign}",
                    "You need space to process feelings and maintain individuality")
                addQuality("Enthusiastic Support", 0.14f, "Communication", "Moon in ${moon.moonSign}",
                    "Cheerleading and encouragement help you feel secure")
            }
            "Taurus", "Virgo", "Capricorn" -> {
                addQuality("Physical Comfort", 0.17f, "Physical", "Moon in ${moon.moonSign}",
                    "Cozy environments and tangible comforts soothe you")
                addQuality("Reliable Routines", 0.14f, "Emotional", "Moon in ${moon.moonSign}",
                    "Predictability and consistency help you feel safe")
            }
            "Gemini", "Libra", "Aquarius" -> {
                addQuality("Mental Processing", 0.17f, "Intellectual", "Moon in ${moon.moonSign}",
                    "Talking through emotions helps you feel understood")
                addQuality("Friendship Foundation", 0.14f, "Communication", "Moon in ${moon.moonSign}",
                    "Being friends first is essential for emotional security")
            }
            "Cancer", "Scorpio", "Pisces" -> {
                addQuality("Emotional Attunement", 0.17f, "Emotional", "Moon in ${moon.moonSign}",
                    "Having your feelings deeply understood is crucial")
                addQuality("Nurturing Environment", 0.14f, "Emotional", "Moon in ${moon.moonSign}",
                    "A caring, home-like atmosphere helps you open up")
            }
        }

        // Moon house influence
        when (moon.moonHouse) {
            1, 5, 7 -> addQuality("Emotional Authenticity", 0.12f, "Communication", "Moon in ${moon.moonHouse}th house",
                "You need partners who express feelings openly and honestly")
            4, 8, 12 -> addQuality("Private Intimacy", 0.12f, "Emotional", "Moon in ${moon.moonHouse}th house",
                "One-on-one deep sharing matters more than public displays")
        }
    }

    private fun applyHouse5Influence(
        house5: House5Analysis,
        addQuality: (String, Float, String, String, String) -> Unit
    ) {
        // House 5 influences romance and fun
        when (house5.sign) {
            "Aries", "Leo", "Sagittarius" -> {
                addQuality("Playful Adventure", 0.14f, "Physical", "5th House in ${house5.sign}",
                    "Fun dates, adventures, and keeping things exciting matters")
            }
            "Taurus", "Virgo", "Capricorn" -> {
                addQuality("Sensual Pleasure", 0.14f, "Physical", "5th House in ${house5.sign}",
                    "Enjoying life's pleasures together is romantic to you")
            }
            "Gemini", "Libra", "Aquarius" -> {
                addQuality("Creative Play", 0.14f, "Intellectual", "5th House in ${house5.sign}",
                    "Games, creative projects, and mental play keep romance alive")
            }
            "Cancer", "Scorpio", "Pisces" -> {
                addQuality("Romantic Fantasy", 0.14f, "Emotional", "5th House in ${house5.sign}",
                    "Dreamy, emotionally rich romantic experiences appeal to you")
            }
        }

        // Planets in house 5 add emphasis
        if (house5.planetsInHouse.isNotEmpty()) {
            addQuality("Creative Expression", 0.10f, "Intellectual", "Planets in 5th House",
                "Sharing creative expression strengthens your romantic connection")
        }
    }

    private fun applyHouse7Influence(
        house7: House7Analysis,
        addQuality: (String, Float, String, String, String) -> Unit
    ) {
        // House 7 influences partnership needs
        when (house7.sign) {
            "Aries", "Leo", "Sagittarius" -> {
                addQuality("Partner Independence", 0.13f, "Emotional", "7th House in ${house7.sign}",
                    "You need a partner with their own goals and strong identity")
            }
            "Taurus", "Virgo", "Capricorn" -> {
                addQuality("Practical Partnership", 0.13f, "Physical", "7th House in ${house7.sign}",
                    "Building something tangible together matters most")
            }
            "Gemini", "Libra", "Aquarius" -> {
                addQuality("Intellectual Equality", 0.13f, "Intellectual", "7th House in ${house7.sign}",
                    "A meeting of minds is essential for partnership")
            }
            "Cancer", "Scorpio", "Pisces" -> {
                addQuality("Soul-Level Bond", 0.13f, "Emotional", "7th House in ${house7.sign}",
                    "You seek a profound, transformative partnership")
            }
        }

        // Planets in house 7 add strong emphasis
        if (house7.planetsInHouse.isNotEmpty()) {
            addQuality("Committed Partnership", 0.15f, "Emotional", "Planets in 7th House",
                "Having a dedicated partner is especially important in your life")
        }
    }

    private fun applyHouse8Influence(
        house8: House8Analysis,
        addQuality: (String, Float, String, String, String) -> Unit
    ) {
        // House 8 influences intimacy and depth
        if (house8.planetsInHouse.isNotEmpty()) {
            addQuality("Deep Transformation", 0.12f, "Emotional", "Planets in 8th House",
                "Relationships that transform you at a deep level are important")
        }

        when (house8.sign) {
            "Scorpio", "Cancer", "Pisces" -> {
                addQuality("Emotional Vulnerability", 0.11f, "Emotional", "8th House in ${house8.sign}",
                    "Being able to be completely vulnerable builds trust for you")
            }
            "Taurus", "Leo", "Aquarius" -> {
                addQuality("Resource Sharing", 0.11f, "Physical", "8th House in ${house8.sign}",
                    "Sharing resources and building security together matters")
            }
        }
    }

    private fun applyElementalInfluence(
        venusElement: String,
        marsElement: String,
        moonElement: String,
        addQuality: (String, Float, String, String, String) -> Unit
    ) {
        // Dominant elements influence what matters most
        val elements = listOf(venusElement, marsElement, moonElement)
        val fireCount = elements.count { it == "Fire" }
        val earthCount = elements.count { it == "Earth" }
        val airCount = elements.count { it == "Air" }
        val waterCount = elements.count { it == "Water" }

        // Primary element influence
        when {
            fireCount >= 2 -> {
                addQuality("Passion & Excitement", 0.16f, "Physical", "Fire element dominant",
                    "Keeping the spark alive and having fun together is essential")
            }
            earthCount >= 2 -> {
                addQuality("Security & Stability", 0.16f, "Emotional", "Earth element dominant",
                    "Knowing you can count on each other provides peace of mind")
            }
            airCount >= 2 -> {
                addQuality("Communication & Ideas", 0.16f, "Intellectual", "Air element dominant",
                    "Good conversation and shared ideas are relationship foundations")
            }
            waterCount >= 2 -> {
                addQuality("Emotional Connection", 0.16f, "Emotional", "Water element dominant",
                    "Deep feeling and intuitive understanding matter most")
            }
        }

        // Secondary influences
        if (fireCount == 1) {
            addQuality("Spontaneity", 0.08f, "Physical", "Fire element present",
                "Unexpected fun and adventure keeps things fresh")
        }
        if (earthCount == 1) {
            addQuality("Loyalty", 0.08f, "Emotional", "Earth element present",
                "Knowing someone has your back means everything")
        }
        if (airCount == 1) {
            addQuality("Curiosity", 0.08f, "Intellectual", "Air element present",
                "Learning and exploring ideas together keeps you engaged")
        }
        if (waterCount == 1) {
            addQuality("Empathy", 0.08f, "Emotional", "Water element present",
                "Feeling truly seen and understood nourishes you")
        }
    }

    private fun applyPlanetaryInfluence(
        chartData: NatalChartData,
        addQuality: (String, Float, String, String, String) -> Unit
    ) {
        // Check for love-relevant planets in key houses
        val loveHouses = listOf(5, 7, 8)
        chartData.planets.filter { it.house in loveHouses }.forEach { planet ->
            when (planet.name.lowercase()) {
                "sun" -> addQuality("Mutual Recognition", 0.10f, "Communication", "Sun in ${planet.house}th house",
                    "Appreciating each other's individuality strengthens your bond")
                "moon" -> addQuality("Emotional Nurturing", 0.10f, "Emotional", "Moon in ${planet.house}th house",
                    "Creating a nurturing home life together is important")
                "mercury" -> addQuality("Open Dialogue", 0.10f, "Communication", "Mercury in ${planet.house}th house",
                    "Talking things through openly helps you feel connected")
                "venus" -> addQuality("Harmonious Beauty", 0.10f, "Physical", "Venus in ${planet.house}th house",
                    "Creating beauty and harmony together fulfills you")
                "mars" -> addQuality("Active Partnership", 0.10f, "Physical", "Mars in ${planet.house}th house",
                    "Doing things together and staying active keeps passion alive")
                "jupiter" -> addQuality("Shared Growth", 0.10f, "Intellectual", "Jupiter in ${planet.house}th house",
                    "Growing and learning together expands your relationship")
                "saturn" -> addQuality("Commitment Strength", 0.10f, "Emotional", "Saturn in ${planet.house}th house",
                    "Taking commitment seriously and building for the long term")
            }
        }
    }

    private fun sortAndFormatResults(
        qualityScores: MutableMap<String, Float>,
        qualityFactors: MutableMap<String, MutableList<String>>,
        qualityCategories: MutableMap<String, String>,
        qualityDescriptions: MutableMap<String, String>
    ): List<LoveQualityScore> {
        return qualityScores
            .map { (quality, score) ->
                LoveQualityScore(
                    qualityType = quality,
                    category = qualityCategories[quality] ?: "General",
                    score = score.coerceIn(0.0f, 1.0f),
                    description = qualityDescriptions[quality] ?: "Important quality for your relationships",
                    matchingFactors = qualityFactors[quality]?.distinct() ?: emptyList(),
                    importanceRank = 0 // Will be set after sorting
                )
            }
            .sortedByDescending { it.score }
            .mapIndexed { index, quality ->
                quality.copy(importanceRank = index + 1)
            }
            .take(8) // Top 8 qualities
    }
}
