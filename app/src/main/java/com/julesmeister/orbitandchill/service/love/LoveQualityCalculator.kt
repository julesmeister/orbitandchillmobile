package com.julesmeister.orbitandchill.service.love

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.pow

/**
 * Calculates scores for love qualities based on chart factors.
 * Uses DYNAMIC scoring with multipliers based on actual chart emphasis.
 * Creates varied rankings where some qualities clearly dominate.
 */
internal object LoveQualityCalculator {

    /**
     * Dynamic importance weights for planetary influences.
     * These multipliers change based on house placements and planetary strength.
     */
    data class DynamicWeights(
        val venusWeight: Float,
        val marsWeight: Float,
        val moonWeight: Float,
        val house5Weight: Float,
        val house7Weight: Float,
        val house8Weight: Float,
        val elementWeight: Float
    )

    /**
     * Calculate ranked love qualities based on all chart factors.
     * Uses dynamic weighting to create varied, personalized rankings.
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
        // Calculate dynamic weights based on chart emphasis
        val weights = calculateDynamicWeights(venus, mars, moon, house5, house7, house8, chartData)

        val qualityScores = mutableMapOf<String, Float>()
        val qualityFactors = mutableMapOf<String, MutableList<String>>()
        val qualityCategories = mutableMapOf<String, String>()
        val qualityDescriptions = mutableMapOf<String, String>()

        // Helper to add quality score with dynamic weighting
        fun addQuality(
            quality: String,
            baseScore: Float,
            category: String,
            factor: String,
            description: String,
            weightMultiplier: Float = 1.0f
        ) {
            val weightedScore = baseScore * weightMultiplier
            qualityScores[quality] = (qualityScores[quality] ?: 0f) + weightedScore
            qualityFactors.getOrPut(quality) { mutableListOf() }.add(factor)
            qualityCategories[quality] = category
            qualityDescriptions[quality] = description
        }

        // Apply all scoring factors with dynamic weights
        applyVenusInfluence(venus, weights, ::addQuality)
        applyMarsInfluence(mars, weights, ::addQuality)
        applyMoonInfluence(moon, weights, ::addQuality)
        applyHouse5Influence(house5, weights, ::addQuality)
        applyHouse7Influence(house7, weights, ::addQuality)
        applyHouse8Influence(house8, weights, ::addQuality)
        applyElementalInfluence(venus, mars, moon, weights, ::addQuality)
        applyPlanetaryInfluence(chartData, house5, house7, house8, ::addQuality)
        applyDignityBonus(venus, mars, moon, ::addQuality)

        // Normalize and sort results with exponential scoring for clearer separation
        return normalizeAndSortResults(qualityScores, qualityFactors, qualityCategories, qualityDescriptions)
    }

    /**
     * Calculate dynamic weights based on chart emphasis.
     * Stronger emphasis = higher weight for that factor.
     */
    private fun calculateDynamicWeights(
        venus: VenusAnalysis,
        mars: MarsAnalysis,
        moon: MoonLoveAnalysis,
        house5: House5Analysis,
        house7: House7Analysis,
        house8: House8Analysis,
        chartData: NatalChartData
    ): DynamicWeights {
        // Venus weight: Higher when Venus is strong (in 5th, 7th house, or in Taurus/Libra/Pisces)
        val venusDignity = when (venus.venusSign) {
            "Taurus", "Libra", "Pisces" -> 1.4f
            "Aries", "Scorpio", "Virgo" -> 0.8f
            else -> 1.0f
        }
        val venusHouseBoost = when (venus.venusHouse) {
            5, 7 -> 1.5f  // Love houses boost Venus power
            1, 8, 12 -> 1.3f  // Personal/intimacy houses
            else -> 1.0f
        }
        val venusWeight = venusDignity * venusHouseBoost

        // Mars weight: Higher in 1st, 5th, 8th house or in Aries/Scorpio/Capricorn
        val marsDignity = when (mars.marsSign) {
            "Aries", "Scorpio", "Capricorn" -> 1.4f
            "Taurus", "Libra", "Cancer" -> 0.8f
            else -> 1.0f
        }
        val marsHouseBoost = when (mars.marsHouse) {
            1, 5, 8 -> 1.5f  // Desire/attraction houses
            else -> 1.0f
        }
        val marsWeight = marsDignity * marsHouseBoost

        // Moon weight: Higher in 4th, 7th, 8th house or in Cancer
        val moonDignity = when (moon.moonSign) {
            "Cancer", "Taurus" -> 1.4f
            "Capricorn", "Scorpio", "Aries" -> 0.8f
            else -> 1.0f
        }
        val moonHouseBoost = when (moon.moonHouse) {
            4, 7, 8 -> 1.5f  // Home/partnership houses
            else -> 1.0f
        }
        val moonWeight = moonDignity * moonHouseBoost

        // House weights based on planet concentrations
        val house5Weight = if (house5.planetsInHouse.isNotEmpty()) 1.4f else 1.0f
        val house7Weight = if (house7.planetsInHouse.isNotEmpty()) 1.5f else 1.0f
        val house8Weight = if (house8.planetsInHouse.isNotEmpty()) 1.3f else 1.0f

        // Element weight based on concentration
        val elements = listOf(venus.venusElement, mars.marsElement, moon.moonElement)
        val maxElementCount = elements.groupingBy { it }.eachCount().maxOf { it.value }
        val elementWeight = 1.0f + (maxElementCount - 1) * 0.3f

        return DynamicWeights(
            venusWeight = venusWeight.coerceIn(0.5f, 2.0f),
            marsWeight = marsWeight.coerceIn(0.5f, 2.0f),
            moonWeight = moonWeight.coerceIn(0.5f, 2.0f),
            house5Weight = house5Weight.coerceIn(0.8f, 1.8f),
            house7Weight = house7Weight.coerceIn(0.8f, 1.8f),
            house8Weight = house8Weight.coerceIn(0.8f, 1.8f),
            elementWeight = elementWeight.coerceIn(1.0f, 1.8f)
        )
    }

    private fun applyVenusInfluence(
        venus: VenusAnalysis,
        weights: DynamicWeights,
        addQuality: (String, Float, String, String, String, Float) -> Unit
    ) {
        val vw = weights.venusWeight

        // Venus-dominant qualities based on sign - with dynamic weights
        when (venus.venusSign) {
            "Aries", "Leo", "Sagittarius" -> {
                addQuality("Physical Affection", 0.20f, "Physical", "Venus in ${venus.venusSign}",
                    "You feel most loved through touch, passion, and physical presence", vw)
                addQuality("Spontaneous Romance", 0.18f, "Emotional", "Venus in ${venus.venusSign}",
                    "Grand gestures and exciting surprises mean the world to you", vw)
            }
            "Taurus", "Virgo", "Capricorn" -> {
                addQuality("Consistent Presence", 0.20f, "Emotional", "Venus in ${venus.venusSign}",
                    "Showing up reliably matters more than grand gestures", vw)
                addQuality("Thoughtful Actions", 0.18f, "Physical", "Venus in ${venus.venusSign}",
                    "Practical help and tangible care speak your love language", vw)
            }
            "Gemini", "Libra", "Aquarius" -> {
                addQuality("Intellectual Connection", 0.20f, "Intellectual", "Venus in ${venus.venusSign}",
                    "Mental chemistry and great conversations are essential", vw)
                addQuality("Shared Interests", 0.17f, "Intellectual", "Venus in ${venus.venusSign}",
                    "Having hobbies and curiosity in common keeps you engaged", vw)
            }
            "Cancer", "Scorpio", "Pisces" -> {
                addQuality("Emotional Depth", 0.20f, "Emotional", "Venus in ${venus.venusSign}",
                    "You need to feel emotionally safe and deeply understood", vw)
                addQuality("Nurturing Care", 0.18f, "Emotional", "Venus in ${venus.venusSign}",
                    "Being cared for and caring for others fulfills you", vw)
            }
        }

        // Venus house influence - higher when Venus is in key houses
        val houseMultiplier = if (venus.venusHouse in listOf(5, 7)) 1.3f else 1.0f
        when (venus.venusHouse) {
            1, 5, 7 -> addQuality("Direct Expression", 0.12f, "Communication", "Venus in ${venus.venusHouse}th house",
                "You appreciate when love is expressed openly and clearly", vw * houseMultiplier)
            2, 6, 10 -> addQuality("Stability & Security", 0.12f, "Emotional", "Venus in ${venus.venusHouse}th house",
                "Knowing your relationship is built on solid ground matters", vw * houseMultiplier)
            3, 9, 11 -> addQuality("Growth & Exploration", 0.12f, "Intellectual", "Venus in ${venus.venusHouse}th house",
                "You thrive when relationships help you learn and expand", vw * houseMultiplier)
            4, 8, 12 -> addQuality("Intimacy & Trust", 0.12f, "Emotional", "Venus in ${venus.venusHouse}th house",
                "Deep emotional bonds and vulnerability are your priority", vw * houseMultiplier)
        }
    }

    private fun applyMarsInfluence(
        mars: MarsAnalysis,
        weights: DynamicWeights,
        addQuality: (String, Float, String, String, String, Float) -> Unit
    ) {
        val mw = weights.marsWeight
        val houseMultiplier = if (mars.marsHouse in listOf(1, 5, 8)) 1.3f else 1.0f

        when (mars.marsSign) {
            "Aries", "Leo", "Sagittarius" -> {
                addQuality("Passionate Pursuit", 0.17f, "Physical", "Mars in ${mars.marsSign}",
                    "You're drawn to confident, enthusiastic partners who go after what they want", mw)
                addQuality("Playful Competition", 0.14f, "Intellectual", "Mars in ${mars.marsSign}",
                    "A bit of friendly challenge and adventure excites you", mw)
            }
            "Taurus", "Virgo", "Capricorn" -> {
                addQuality("Steady Determination", 0.17f, "Emotional", "Mars in ${mars.marsSign}",
                    "You value partners who show consistent effort over time", mw)
                addQuality("Physical Sensuality", 0.15f, "Physical", "Mars in ${mars.marsSign}",
                    "Slow, sensual experiences appeal to your desire nature", mw)
            }
            "Gemini", "Libra", "Aquarius" -> {
                addQuality("Mental Stimulation", 0.17f, "Intellectual", "Mars in ${mars.marsSign}",
                    "Clever banter and intellectual challenge attract you", mw)
                addQuality("Social Connection", 0.14f, "Communication", "Mars in ${mars.marsSign}",
                    "You want a partner who can navigate social situations well", mw)
            }
            "Cancer", "Scorpio", "Pisces" -> {
                addQuality("Emotional Intensity", 0.17f, "Emotional", "Mars in ${mars.marsSign}",
                    "You're attracted to depth, mystery, and emotional power", mw)
                addQuality("Protective Devotion", 0.15f, "Emotional", "Mars in ${mars.marsSign}",
                    "Feeling deeply cared for and protected matters to you", mw)
            }
        }

        // Mars house influence
        when (mars.marsHouse) {
            1, 5 -> addQuality("Active Initiative", 0.10f, "Physical", "Mars in ${mars.marsHouse}th house",
                "You feel alive when there's action, movement, and physical energy in the relationship", mw * houseMultiplier)
            8 -> addQuality("Intense Passion", 0.10f, "Physical", "Mars in 8th house",
                "Deep, transformative passion is essential for your satisfaction", mw * houseMultiplier)
        }
    }

    private fun applyMoonInfluence(
        moon: MoonLoveAnalysis,
        weights: DynamicWeights,
        addQuality: (String, Float, String, String, String, Float) -> Unit
    ) {
        val mow = weights.moonWeight

        when (moon.moonSign) {
            "Aries", "Leo", "Sagittarius" -> {
                addQuality("Emotional Independence", 0.16f, "Emotional", "Moon in ${moon.moonSign}",
                    "You need space to process feelings and maintain individuality", mow)
                addQuality("Enthusiastic Support", 0.13f, "Communication", "Moon in ${moon.moonSign}",
                    "Cheerleading and encouragement help you feel secure", mow)
            }
            "Taurus", "Virgo", "Capricorn" -> {
                addQuality("Physical Comfort", 0.16f, "Physical", "Moon in ${moon.moonSign}",
                    "Cozy environments and tangible comforts soothe you", mow)
                addQuality("Reliable Routines", 0.13f, "Emotional", "Moon in ${moon.moonSign}",
                    "Predictability and consistency help you feel safe", mow)
            }
            "Gemini", "Libra", "Aquarius" -> {
                addQuality("Mental Processing", 0.16f, "Intellectual", "Moon in ${moon.moonSign}",
                    "Talking through emotions helps you feel understood", mow)
                addQuality("Friendship Foundation", 0.13f, "Communication", "Moon in ${moon.moonSign}",
                    "Being friends first is essential for emotional security", mow)
            }
            "Cancer", "Scorpio", "Pisces" -> {
                addQuality("Emotional Attunement", 0.16f, "Emotional", "Moon in ${moon.moonSign}",
                    "Having your feelings deeply understood is crucial", mow)
                addQuality("Nurturing Environment", 0.13f, "Emotional", "Moon in ${moon.moonSign}",
                    "A caring, home-like atmosphere helps you open up", mow)
            }
        }

        // Moon house influence - stronger in 4th, 7th, 8th
        val houseMultiplier = if (moon.moonHouse in listOf(4, 7, 8)) 1.3f else 1.0f
        when (moon.moonHouse) {
            1, 5, 7 -> addQuality("Emotional Authenticity", 0.11f, "Communication", "Moon in ${moon.moonHouse}th house",
                "You need partners who express feelings openly and honestly", mow * houseMultiplier)
            4, 8, 12 -> addQuality("Private Intimacy", 0.11f, "Emotional", "Moon in ${moon.moonHouse}th house",
                "One-on-one deep sharing matters more than public displays", mow * houseMultiplier)
        }
    }

    private fun applyHouse5Influence(
        house5: House5Analysis,
        weights: DynamicWeights,
        addQuality: (String, Float, String, String, String, Float) -> Unit
    ) {
        val h5w = weights.house5Weight

        when (house5.sign) {
            "Aries", "Leo", "Sagittarius" -> {
                addQuality("Playful Adventure", 0.12f, "Physical", "5th House in ${house5.sign}",
                    "Fun dates, adventures, and keeping things exciting matters", h5w)
            }
            "Taurus", "Virgo", "Capricorn" -> {
                addQuality("Sensual Pleasure", 0.12f, "Physical", "5th House in ${house5.sign}",
                    "Enjoying life's pleasures together is romantic to you", h5w)
            }
            "Gemini", "Libra", "Aquarius" -> {
                addQuality("Creative Play", 0.12f, "Intellectual", "5th House in ${house5.sign}",
                    "Games, creative projects, and mental play keep romance alive", h5w)
            }
            "Cancer", "Scorpio", "Pisces" -> {
                addQuality("Romantic Fantasy", 0.12f, "Emotional", "5th House in ${house5.sign}",
                    "Dreamy, emotionally rich romantic experiences appeal to you", h5w)
            }
        }

        // Planets in house 5 add strong emphasis - scaled by count
        if (house5.planetsInHouse.isNotEmpty()) {
            val planetCountMultiplier = 1.0f + (house5.planetsInHouse.size * 0.15f)
            addQuality("Creative Expression", 0.09f, "Intellectual", "${house5.planetsInHouse.size} planet(s) in 5th House",
                "Sharing creative expression strengthens your romantic connection", h5w * planetCountMultiplier)
        }
    }

    private fun applyHouse7Influence(
        house7: House7Analysis,
        weights: DynamicWeights,
        addQuality: (String, Float, String, String, String, Float) -> Unit
    ) {
        val h7w = weights.house7Weight

        when (house7.sign) {
            "Aries", "Leo", "Sagittarius" -> {
                addQuality("Partner Independence", 0.11f, "Emotional", "7th House in ${house7.sign}",
                    "You need a partner with their own goals and strong identity", h7w)
            }
            "Taurus", "Virgo", "Capricorn" -> {
                addQuality("Practical Partnership", 0.11f, "Physical", "7th House in ${house7.sign}",
                    "Building something tangible together matters most", h7w)
            }
            "Gemini", "Libra", "Aquarius" -> {
                addQuality("Intellectual Equality", 0.11f, "Intellectual", "7th House in ${house7.sign}",
                    "A meeting of minds is essential for partnership", h7w)
            }
            "Cancer", "Scorpio", "Pisces" -> {
                addQuality("Soul-Level Bond", 0.11f, "Emotional", "7th House in ${house7.sign}",
                    "You seek a profound, transformative partnership", h7w)
            }
        }

        // Planets in house 7 add strong emphasis - scaled by count
        if (house7.planetsInHouse.isNotEmpty()) {
            val planetCountMultiplier = 1.0f + (house7.planetsInHouse.size * 0.2f)
            addQuality("Committed Partnership", 0.14f, "Emotional", "${house7.planetsInHouse.size} planet(s) in 7th House",
                "Having a dedicated partner is especially important in your life", h7w * planetCountMultiplier)
        }
    }

    private fun applyHouse8Influence(
        house8: House8Analysis,
        weights: DynamicWeights,
        addQuality: (String, Float, String, String, String, Float) -> Unit
    ) {
        val h8w = weights.house8Weight

        // Planets in house 8 - scaled by count
        if (house8.planetsInHouse.isNotEmpty()) {
            val planetCountMultiplier = 1.0f + (house8.planetsInHouse.size * 0.15f)
            addQuality("Deep Transformation", 0.10f, "Emotional", "${house8.planetsInHouse.size} planet(s) in 8th House",
                "Relationships that transform you at a deep level are important", h8w * planetCountMultiplier)
        }

        when (house8.sign) {
            "Scorpio", "Cancer", "Pisces" -> {
                addQuality("Emotional Vulnerability", 0.10f, "Emotional", "8th House in ${house8.sign}",
                    "Being able to be completely vulnerable builds trust for you", h8w)
            }
            "Taurus", "Leo", "Aquarius" -> {
                addQuality("Resource Sharing", 0.10f, "Physical", "8th House in ${house8.sign}",
                    "Sharing resources and building security together matters", h8w)
            }
        }
    }

    private fun applyElementalInfluence(
        venus: VenusAnalysis,
        mars: MarsAnalysis,
        moon: MoonLoveAnalysis,
        weights: DynamicWeights,
        addQuality: (String, Float, String, String, String, Float) -> Unit
    ) {
        val ew = weights.elementWeight
        val elements = listOf(venus.venusElement, mars.marsElement, moon.moonElement)
        val fireCount = elements.count { it == "Fire" }
        val earthCount = elements.count { it == "Earth" }
        val airCount = elements.count { it == "Air" }
        val waterCount = elements.count { it == "Water" }

        // Primary element gets higher boost when dominant (3 of same element)
        val primaryElementMultiplier = when {
            fireCount == 3 || earthCount == 3 || airCount == 3 || waterCount == 3 -> 1.4f
            fireCount == 2 || earthCount == 2 || airCount == 2 || waterCount == 2 -> 1.2f
            else -> 1.0f
        }

        when {
            fireCount >= 2 -> {
                addQuality("Passion & Excitement", 0.13f, "Physical", "Fire element dominant (${fireCount}/3)",
                    "Keeping the spark alive and having fun together is essential", ew * primaryElementMultiplier)
            }
            earthCount >= 2 -> {
                addQuality("Security & Stability", 0.13f, "Emotional", "Earth element dominant (${earthCount}/3)",
                    "Knowing you can count on each other provides peace of mind", ew * primaryElementMultiplier)
            }
            airCount >= 2 -> {
                addQuality("Communication & Ideas", 0.13f, "Intellectual", "Air element dominant (${airCount}/3)",
                    "Good conversation and shared ideas are relationship foundations", ew * primaryElementMultiplier)
            }
            waterCount >= 2 -> {
                addQuality("Emotional Connection", 0.13f, "Emotional", "Water element dominant (${waterCount}/3)",
                    "Deep feeling and intuitive understanding matter most", ew * primaryElementMultiplier)
            }
        }

        // Secondary single elements
        if (fireCount == 1) {
            addQuality("Spontaneity", 0.07f, "Physical", "Fire element present",
                "Unexpected fun and adventure keeps things fresh", ew)
        }
        if (earthCount == 1) {
            addQuality("Loyalty", 0.07f, "Emotional", "Earth element present",
                "Knowing someone has your back means everything", ew)
        }
        if (airCount == 1) {
            addQuality("Curiosity", 0.07f, "Intellectual", "Air element present",
                "Learning and exploring ideas together keeps you engaged", ew)
        }
        if (waterCount == 1) {
            addQuality("Empathy", 0.07f, "Emotional", "Water element present",
                "Feeling truly seen and understood nourishes you", ew)
        }
    }

    private fun applyPlanetaryInfluence(
        chartData: NatalChartData,
        house5: House5Analysis,
        house7: House7Analysis,
        house8: House8Analysis,
        addQuality: (String, Float, String, String, String, Float) -> Unit
    ) {
        // Check for love-relevant planets in key houses - give extra weight to personal planets
        val loveHouses = listOf(5, 7, 8)
        chartData.planets.filter { it.house in loveHouses }.forEach { planet ->
            // Personal planets (Sun, Moon, Mercury, Venus, Mars) get higher weight than outer planets
            val isPersonalPlanet = planet.name.lowercase() in listOf("sun", "moon", "mercury", "venus", "mars")
            val planetMultiplier = if (isPersonalPlanet) 1.2f else 1.0f

            // Additional boost if multiple planets in that house
            val houseMultiplier = when (planet.house) {
                5 -> if (house5.planetsInHouse.size > 1) 1.15f else 1.0f
                7 -> if (house7.planetsInHouse.size > 1) 1.15f else 1.0f
                8 -> if (house8.planetsInHouse.size > 1) 1.15f else 1.0f
                else -> 1.0f
            }

            when (planet.name.lowercase()) {
                "sun" -> addQuality("Mutual Recognition", 0.09f, "Communication", "Sun in ${planet.house}th house",
                    "Appreciating each other's individuality strengthens your bond", planetMultiplier * houseMultiplier)
                "moon" -> addQuality("Emotional Nurturing", 0.09f, "Emotional", "Moon in ${planet.house}th house",
                    "Creating a nurturing home life together is important", planetMultiplier * houseMultiplier)
                "mercury" -> addQuality("Open Dialogue", 0.09f, "Communication", "Mercury in ${planet.house}th house",
                    "Talking things through openly helps you feel connected", planetMultiplier * houseMultiplier)
                "venus" -> addQuality("Harmonious Beauty", 0.09f, "Physical", "Venus in ${planet.house}th house",
                    "Creating beauty and harmony together fulfills you", planetMultiplier * houseMultiplier)
                "mars" -> addQuality("Active Partnership", 0.09f, "Physical", "Mars in ${planet.house}th house",
                    "Doing things together and staying active keeps passion alive", planetMultiplier * houseMultiplier)
                "jupiter" -> addQuality("Shared Growth", 0.09f, "Intellectual", "Jupiter in ${planet.house}th house",
                    "Growing and learning together expands your relationship", houseMultiplier)
                "saturn" -> addQuality("Commitment Strength", 0.09f, "Emotional", "Saturn in ${planet.house}th house",
                    "Taking commitment seriously and building for the long term", houseMultiplier)
            }
        }
    }

    /**
     * Bonus for planets in their dignity/exaltation - strengthens their influence
     */
    private fun applyDignityBonus(
        venus: VenusAnalysis,
        mars: MarsAnalysis,
        moon: MoonLoveAnalysis,
        addQuality: (String, Float, String, String, String, Float) -> Unit
    ) {
        // Venus in Taurus or Libra (domicile) or Pisces (exaltation) - extra romantic boost
        if (venus.venusSign in listOf("Taurus", "Libra")) {
            addQuality("Romantic Harmony", 0.08f, "Emotional", "Venus in domicile",
                "You naturally create beauty and balance in relationships", 1.3f)
        }
        if (venus.venusSign == "Pisces") {
            addQuality("Spiritual Love", 0.08f, "Emotional", "Venus exalted",
                "You seek transcendent, soul-level romantic connections", 1.3f)
        }

        // Mars in Aries or Scorpio (domicile) or Capricorn (exaltation) - extra passion
        if (mars.marsSign in listOf("Aries", "Scorpio")) {
            addQuality("Bold Passion", 0.08f, "Physical", "Mars in domicile",
                "Your desire nature is strong and naturally expressed", 1.3f)
        }

        // Moon in Cancer (domicile) or Taurus (exaltation) - extra emotional depth
        if (moon.moonSign == "Cancer") {
            addQuality("Deep Nurturing", 0.08f, "Emotional", "Moon in domicile",
                "Your emotional capacity for care is exceptionally strong", 1.3f)
        }
        if (moon.moonSign == "Taurus") {
            addQuality("Steady Devotion", 0.08f, "Emotional", "Moon exalted",
                "You offer unwavering emotional loyalty and presence", 1.3f)
        }
    }

    /**
     * Normalize scores using exponential curve to create clear separation between ranks.
     * Top qualities will have significantly higher scores than lower ones.
     */
    private fun normalizeAndSortResults(
        qualityScores: MutableMap<String, Float>,
        qualityFactors: MutableMap<String, MutableList<String>>,
        qualityCategories: MutableMap<String, String>,
        qualityDescriptions: MutableMap<String, String>
    ): List<LoveQualityScore> {
        if (qualityScores.isEmpty()) return emptyList()

        val maxScore = qualityScores.maxOf { it.value }
        val minScore = qualityScores.minOf { it.value }
        val scoreRange = maxScore - minScore

        // Apply exponential normalization to create clear separation
        val normalizedScores = qualityScores.mapValues { (_, score) ->
            if (scoreRange > 0) {
                // Normalize to 0-1 first
                val normalized = (score - minScore) / scoreRange
                // Apply exponential curve: higher scores get extra boost
                // This creates separation between top qualities
                val exponentiated = normalized.pow(0.7f) // Power < 1 stretches top scores
                // Scale to 60-100% range for meaningful percentages
                0.60f + (exponentiated * 0.40f)
            } else {
                0.75f // Default if all scores equal
            }
        }

        return normalizedScores
            .map { (quality, score) ->
                LoveQualityScore(
                    qualityType = quality,
                    category = qualityCategories[quality] ?: "General",
                    score = score.coerceIn(0.55f, 0.98f), // Keep within realistic bounds
                    description = qualityDescriptions[quality] ?: "Important quality for your relationships",
                    matchingFactors = qualityFactors[quality]?.distinct()?.take(3) ?: emptyList(),
                    importanceRank = 0
                )
            }
            .sortedByDescending { it.score }
            .mapIndexed { index, quality ->
                quality.copy(importanceRank = index + 1)
            }
            .take(8)
    }
}
