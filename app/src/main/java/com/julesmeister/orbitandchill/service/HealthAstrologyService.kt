package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.TransitAspect
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.data.HousePosition
import kotlin.math.abs

/**
 * Health Astrology Service
 *
 * Analyzes transits for health insights based on medical astrology traditions.
 * Maps zodiac signs to body parts, planets to organ systems, and identifies
 * areas needing attention or support.
 */
object HealthAstrologyService {

    /**
     * Body System - Major anatomical/physiological systems
     */
    data class BodySystem(
        val name: String,
        val icon: String,
        val signs: Set<String>,  // Zodiac signs ruling this system
        val houses: Set<Int>,    // Houses associated with this system
        val planets: Set<String>, // Planets influencing this system
        val description: String
    )

    /**
     * Health Insight - Analysis of current health influences
     */
    data class HealthInsight(
        val bodySystem: BodySystem,
        val score: Int,  // Positive = supportive, negative = needs attention
        val harmonious: Int,
        val challenging: Int,
        val neutral: Int,
        val totalAspects: Int,
        val affectedSigns: List<String>,  // Which signs are being transited
        val affectedPlanets: List<String>, // Which natal planets are aspected
        val sixthHouseInfluence: Boolean,  // Whether 6th house is involved
        val interpretation: String,
        val recommendations: List<String>
    )

    /**
     * 12 Major Body Systems mapped to astrological correlations
     */
    val bodySystems = listOf(
        BodySystem(
            name = "Head & Brain",
            icon = "🧠",
            signs = setOf("aries"),
            houses = setOf(1),
            planets = setOf("mars"),
            description = "Head, brain, eyes, face, upper teeth"
        ),
        BodySystem(
            name = "Throat & Neck",
            icon = "🗣️",
            signs = setOf("taurus"),
            houses = setOf(2),
            planets = setOf("venus"),
            description = "Throat, neck, thyroid, vocal cords, lower teeth"
        ),
        BodySystem(
            name = "Respiratory",
            icon = "🫁",
            signs = setOf("gemini"),
            houses = setOf(3),
            planets = setOf("mercury"),
            description = "Lungs, bronchi, arms, hands, shoulders, nervous system"
        ),
        BodySystem(
            name = "Digestive",
            icon = "🫃",
            signs = setOf("cancer", "virgo"),
            houses = setOf(4, 6),
            planets = setOf("moon", "mercury"),
            description = "Stomach, breasts, digestive system, intestines"
        ),
        BodySystem(
            name = "Cardiovascular",
            icon = "❤️",
            signs = setOf("leo"),
            houses = setOf(5),
            planets = setOf("sun"),
            description = "Heart, circulation, spine, upper back"
        ),
        BodySystem(
            name = "Metabolic",
            icon = "⚡",
            signs = setOf("virgo"),
            houses = setOf(6),
            planets = setOf("mercury", "jupiter"),
            description = "Metabolism, pancreas, spleen, enzyme production"
        ),
        BodySystem(
            name = "Urinary",
            icon = "💧",
            signs = setOf("libra", "scorpio"),
            houses = setOf(7, 8),
            planets = setOf("venus", "pluto"),
            description = "Kidneys, bladder, lower back, water balance"
        ),
        BodySystem(
            name = "Reproductive",
            icon = "🌸",
            signs = setOf("scorpio"),
            houses = setOf(8),
            planets = setOf("mars", "pluto"),
            description = "Reproductive organs, elimination, detoxification"
        ),
        BodySystem(
            name = "Liver & Detox",
            icon = "🧪",
            signs = setOf("sagittarius", "pisces"),
            houses = setOf(9, 12),
            planets = setOf("jupiter", "neptune"),
            description = "Liver, hips, thighs, detoxification, purification"
        ),
        BodySystem(
            name = "Skeletal",
            icon = "🦴",
            signs = setOf("capricorn"),
            houses = setOf(10),
            planets = setOf("saturn"),
            description = "Bones, joints, knees, teeth, skin, structure"
        ),
        BodySystem(
            name = "Circulatory & Nervous",
            icon = "⚡",
            signs = setOf("aquarius"),
            houses = setOf(11),
            planets = setOf("uranus", "saturn"),
            description = "Blood circulation, ankles, calves, electrical impulses"
        ),
        BodySystem(
            name = "Immune & Lymphatic",
            icon = "🛡️",
            signs = setOf("pisces"),
            houses = setOf(12),
            planets = setOf("neptune", "jupiter"),
            description = "Immune system, lymphatic system, feet, overall vitality"
        )
    )

    /**
     * Analyze current transits for health insights
     */
    fun analyzeHealthTransits(
        transitAspects: List<TransitAspect>,
        natalPlanets: List<PlanetPosition>,
        transitPlanets: List<PlanetPosition>,
        natalHouses: List<HousePosition>? = null
    ): List<HealthInsight> {
        return bodySystems.mapNotNull { system ->
            analyzeBodySystem(system, transitAspects, natalPlanets, transitPlanets, natalHouses)
        }.sortedByDescending { it.totalAspects }
    }

    /**
     * Analyze a specific body system for current influences
     */
    private fun analyzeBodySystem(
        system: BodySystem,
        transitAspects: List<TransitAspect>,
        natalPlanets: List<PlanetPosition>,
        transitPlanets: List<PlanetPosition>,
        natalHouses: List<HousePosition>? = null
    ): HealthInsight? {
        var harmonious = 0
        var challenging = 0
        var neutral = 0
        val affectedSigns = mutableSetOf<String>()
        val affectedPlanets = mutableSetOf<String>()
        var sixthHouseInfluence = false

        // Check transits in signs ruling this system
        transitPlanets.forEach { transit ->
            if (system.signs.contains(transit.sign.lowercase())) {
                affectedSigns.add(transit.sign)
            }
        }

        // Check aspects to planets ruling this system
        transitAspects.forEach { aspect ->
            val natalPlanetName = aspect.natalPlanet.lowercase()
            val transitPlanetName = aspect.transitingPlanet.lowercase()

            // If natal planet rules this system
            if (system.planets.contains(natalPlanetName)) {
                affectedPlanets.add(natalPlanetName)

                when (aspect.aspectType.lowercase()) {
                    "conjunction", "trine", "sextile" -> harmonious++
                    "opposition", "square" -> challenging++
                    else -> neutral++
                }
            }

            // If transit planet rules this system and is in aspect
            if (system.planets.contains(transitPlanetName)) {
                when (aspect.aspectType.lowercase()) {
                    "conjunction", "trine", "sextile" -> harmonious++
                    "opposition", "square" -> challenging++
                    else -> neutral++
                }
            }
        }

        // Check natal planets in signs ruling this system
        natalPlanets.forEach { natal ->
            if (system.signs.contains(natal.sign.lowercase())) {
                // Check if this natal planet is being aspected
                val isAspected = transitAspects.any { it.natalPlanet.lowercase() == natal.name.lowercase() }
                if (isAspected) {
                    affectedSigns.add(natal.sign)
                }
            }
        }

        // NEW: Check 6th house factors (traditional house of health)
        if (natalHouses != null && natalHouses.size >= 6) {
            val sixthHouse = natalHouses[5] // Index 5 = 6th house

            // 1. Check transits aspecting the 6th house cusp
            transitPlanets.forEach { transit ->
                if (isAspecting(transit.longitude, sixthHouse.cusp)) {
                    sixthHouseInfluence = true
                    val aspectType = getAspectType(transit.longitude, sixthHouse.cusp)
                    when (aspectType) {
                        "conjunction", "trine", "sextile" -> harmonious++
                        "opposition", "square" -> challenging++
                        else -> neutral++
                    }
                }
            }

            // 2. Check natal planets in 6th house that are being aspected
            val planetsIn6thHouse = natalPlanets.filter { it.house == 6 }
            planetsIn6thHouse.forEach { planet6th ->
                val isAspected = transitAspects.any {
                    it.natalPlanet.lowercase() == planet6th.name.lowercase()
                }
                if (isAspected) {
                    sixthHouseInfluence = true
                    affectedPlanets.add("${planet6th.name} (6th house)")

                    // Count the aspects to 6th house planets
                    transitAspects.filter {
                        it.natalPlanet.lowercase() == planet6th.name.lowercase()
                    }.forEach { aspect ->
                        when (aspect.aspectType.lowercase()) {
                            "conjunction", "trine", "sextile" -> harmonious++
                            "opposition", "square" -> challenging++
                            else -> neutral++
                        }
                    }
                }
            }
        }

        val totalAspects = harmonious + challenging + neutral
        if (totalAspects == 0 && affectedSigns.isEmpty()) return null

        // Apply weight multiplier for 6th house influence (traditional health house)
        val baseScore = harmonious - challenging
        val score = if (sixthHouseInfluence) {
            // 6th house factors get 1.5x weight
            ((harmonious * 1.5) - (challenging * 1.5)).toInt()
        } else {
            baseScore
        }

        val interpretation = generateHealthInterpretation(system, score, totalAspects, affectedSigns, sixthHouseInfluence)
        val recommendations = generateHealthRecommendations(system, score, totalAspects, sixthHouseInfluence)

        return HealthInsight(
            bodySystem = system,
            score = score,
            harmonious = harmonious,
            challenging = challenging,
            neutral = neutral,
            totalAspects = totalAspects,
            affectedSigns = affectedSigns.toList(),
            affectedPlanets = affectedPlanets.toList(),
            sixthHouseInfluence = sixthHouseInfluence,
            interpretation = interpretation,
            recommendations = recommendations
        )
    }

    /**
     * Check if a planet position is aspecting a house cusp
     */
    private fun isAspecting(planetLongitude: Double, cuspLongitude: Double): Boolean {
        val aspectOrbs = mapOf(
            "conjunction" to 8.0,
            "opposition" to 8.0,
            "trine" to 8.0,
            "square" to 7.0,
            "sextile" to 6.0
        )

        val diff = normalizeAngle(planetLongitude - cuspLongitude)

        return aspectOrbs.any { (_, orb) ->
            when {
                abs(diff) <= orb -> true  // Conjunction
                abs(diff - 60) <= orb -> true  // Sextile
                abs(diff - 90) <= orb -> true  // Square
                abs(diff - 120) <= orb -> true  // Trine
                abs(diff - 180) <= orb -> true  // Opposition
                else -> false
            }
        }
    }

    /**
     * Get the aspect type between two positions
     */
    private fun getAspectType(pos1: Double, pos2: Double): String {
        val diff = normalizeAngle(pos1 - pos2)

        return when {
            abs(diff) <= 8.0 -> "conjunction"
            abs(diff - 60) <= 6.0 -> "sextile"
            abs(diff - 90) <= 7.0 -> "square"
            abs(diff - 120) <= 8.0 -> "trine"
            abs(diff - 180) <= 8.0 -> "opposition"
            else -> "other"
        }
    }

    /**
     * Normalize angle to 0-360 range
     */
    private fun normalizeAngle(angle: Double): Double {
        var normalized = angle % 360
        if (normalized < 0) normalized += 360
        return normalized
    }

    /**
     * Generate health interpretation based on aspects
     */
    private fun generateHealthInterpretation(
        system: BodySystem,
        score: Int,
        totalAspects: Int,
        affectedSigns: Set<String>,
        sixthHouseInfluence: Boolean = false
    ): String {
        val baseInterpretation = when {
            score > 2 -> "Strong supportive energy for ${system.name.lowercase()}. Excellent time for healing and strengthening this area."
            score > 0 -> "Gentle support for ${system.name.lowercase()}. Good conditions for maintenance and care."
            score == 0 -> "Mixed influences on ${system.name.lowercase()}. Pay attention to balance and moderation."
            score > -3 -> "Some stress on ${system.name.lowercase()}. Extra care and preventive measures recommended."
            else -> "Significant pressure on ${system.name.lowercase()}. Important to prioritize rest, care, and professional guidance if needed."
        }

        return if (sixthHouseInfluence) {
            "$baseInterpretation The 6th house (traditional house of health) is directly involved, making these influences particularly significant for your physical wellbeing."
        } else {
            baseInterpretation
        }
    }

    /**
     * Generate health recommendations based on transits
     */
    private fun generateHealthRecommendations(
        system: BodySystem,
        score: Int,
        totalAspects: Int,
        sixthHouseInfluence: Boolean = false
    ): List<String> {
        val recommendations = mutableListOf<String>()

        when {
            score > 2 -> {
                recommendations.add("Excellent time for strengthening exercises specific to this area")
                recommendations.add("Consider starting new health routines related to ${system.name.lowercase()}")
                recommendations.add("Natural healing abilities are enhanced")
            }
            score > 0 -> {
                recommendations.add("Continue regular maintenance and healthy habits")
                recommendations.add("Good time for preventive care")
            }
            score == 0 -> {
                recommendations.add("Maintain balance and avoid extremes")
                recommendations.add("Listen to your body's signals")
                recommendations.add("Focus on moderation in all areas")
            }
            score > -3 -> {
                recommendations.add("Increase rest and self-care for this area")
                recommendations.add("Avoid overexertion or stress on ${system.name.lowercase()}")
                recommendations.add("Consider gentle supportive therapies")
            }
            else -> {
                recommendations.add("Prioritize rest and recovery")
                recommendations.add("Seek professional guidance if experiencing issues")
                recommendations.add("Avoid activities that strain this system")
                recommendations.add("Extra attention to sleep, nutrition, and stress management")
            }
        }

        // Add 6th house specific recommendations
        if (sixthHouseInfluence) {
            if (score < 0) {
                recommendations.add("Consider scheduling a health check-up or preventive screening")
                recommendations.add("Pay extra attention to daily health routines and habits")
            } else {
                recommendations.add("Excellent time to establish new healthy daily routines")
                recommendations.add("Your body is responsive to positive health interventions")
            }
        }

        // System-specific recommendations
        when (system.name) {
            "Head & Brain" -> {
                if (score < 0) recommendations.add("Watch for headaches, eye strain, mental fatigue")
                else recommendations.add("Good time for mental exercises and learning")
            }
            "Cardiovascular" -> {
                if (score < 0) recommendations.add("Monitor heart health, avoid overexertion")
                else recommendations.add("Excellent for cardiovascular exercise")
            }
            "Digestive" -> {
                if (score < 0) recommendations.add("Eat light, avoid foods that upset your stomach")
                else recommendations.add("Digestion is strong, good time to optimize diet")
            }
            "Skeletal" -> {
                if (score < 0) recommendations.add("Protect joints, ensure adequate calcium and vitamin D")
                else recommendations.add("Good time for bone-strengthening activities")
            }
            "Immune & Lymphatic" -> {
                if (score < 0) recommendations.add("Boost immunity with rest, nutrition, hydration")
                else recommendations.add("Immune system is resilient, maintain good habits")
            }
        }

        return recommendations
    }

    /**
     * Get vitality score based on Sun, Moon, and Ascendant transits
     */
    fun getVitalityScore(transitAspects: List<TransitAspect>): Int {
        val vitalPlanets = setOf("sun", "moon", "mars", "jupiter")
        var score = 0

        transitAspects.forEach { aspect ->
            if (vitalPlanets.contains(aspect.natalPlanet.lowercase())) {
                when (aspect.aspectType.lowercase()) {
                    "conjunction", "trine", "sextile" -> score += 2
                    "opposition", "square" -> score -= 2
                    else -> score += 0
                }
            }
        }

        return score
    }

    /**
     * Get overall health outlook
     */
    fun getHealthOutlook(healthInsights: List<HealthInsight>): String {
        val totalScore = healthInsights.sumOf { it.score }
        val averageScore = if (healthInsights.isNotEmpty()) totalScore / healthInsights.size else 0

        return when {
            averageScore > 2 -> "⭐ Excellent - Strong vitality and healing energy"
            averageScore > 0 -> "✨ Good - Supportive conditions for health"
            averageScore == 0 -> "⚖️ Balanced - Mixed influences, stay mindful"
            averageScore > -2 -> "⚠️ Careful - Some areas need extra attention"
            else -> "🛑 Caution - Prioritize rest and self-care"
        }
    }
}
