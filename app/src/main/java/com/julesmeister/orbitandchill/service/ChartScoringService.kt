package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Chart Scoring Service
 *
 * Implements the Cafe Astrology aspect weighting system to calculate
 * aspect importance scores based on:
 * 1. Aspect type (conjunction, trine, square, etc.)
 * 2. Orb tightness (exact aspects score higher)
 * 3. Planets involved (personal planets weighted higher)
 *
 * Based on analysis of Cafe Astrology natal chart reports.
 */
object ChartScoringService {

    /**
     * Scored aspect with its calculated importance value
     */
    data class ScoredAspect(
        val aspect: ChartAspect,
        val score: Int,
        val isHarmonious: Boolean
    )

    /**
     * Chart scoring summary
     */
    data class ChartScore(
        val totalPositive: Int,
        val totalNegative: Int,
        val netScore: Int,
        val topAspects: List<ScoredAspect>,
        val allScoredAspects: List<ScoredAspect>,
        val harmoniousCount: Int,
        val challengingCount: Int,
        val neutralCount: Int
    )

    /**
     * Planet importance weights (based on Cafe Astrology)
     * Higher values = more personally significant
     */
    private val planetWeights = mapOf(
        // Luminaries - Highest importance
        "sun" to 10,
        "moon" to 10,

        // Personal planets - High importance
        "mercury" to 8,
        "venus" to 8,
        "mars" to 7,

        // Social planets - Moderate importance
        "jupiter" to 6,
        "saturn" to 6,

        // Outer planets - Lower personal importance (more generational)
        "uranus" to 4,
        "neptune" to 4,
        "pluto" to 4,

        // Angles & Points - High contextual importance
        "ascendant" to 9,
        "i asc" to 9,
        "midheaven" to 8,
        "x mc" to 8,
        "descendant" to 7,
        "vii" to 7,
        "ic" to 7,
        "iv" to 7,

        // Lunar Nodes - Moderate karmic importance
        "northnode" to 5,
        "n node" to 5,
        "southnode" to 5,
        "s node" to 5,

        // Other points - Lower importance
        "lilith" to 3,
        "chiron" to 3,
        "partoffortune" to 2,
        "vertex" to 2
    )

    /**
     * Base aspect type scores
     * Positive = harmonious, Negative = challenging
     */
    private val aspectBaseScores = mapOf(
        "conjunction" to 100,    // Strongest - neutral to positive depending on planets
        "opposition" to -80,     // Very strong challenging
        "trine" to 80,           // Strong harmonious
        "square" to -70,         // Strong challenging
        "sextile" to 50,         // Moderate harmonious
        "quincunx" to -20,       // Mild challenging
        "semisextile" to 10,     // Weak harmonious
        "semisquare" to -15,     // Weak challenging
        "sesquiquadrate" to -15  // Weak challenging
    )

    /**
     * Calculate orb multiplier
     * Exact aspects (0°) get full weight, wider orbs get progressively less
     */
    private fun calculateOrbMultiplier(orb: Double): Double {
        return when {
            orb <= 0.5 -> 1.0    // 0-0.5° = 100%
            orb <= 1.0 -> 0.95   // 0.5-1° = 95%
            orb <= 2.0 -> 0.85   // 1-2° = 85%
            orb <= 3.0 -> 0.70   // 2-3° = 70%
            orb <= 4.0 -> 0.55   // 3-4° = 55%
            orb <= 5.0 -> 0.40   // 4-5° = 40%
            orb <= 6.0 -> 0.30   // 5-6° = 30%
            orb <= 7.0 -> 0.20   // 6-7° = 20%
            else -> 0.10         // 7°+ = 10%
        }
    }

    /**
     * Get planet weight, defaulting to low value if unknown
     */
    private fun getPlanetWeight(planet: String): Int {
        val normalized = planet.lowercase().trim()
        return planetWeights[normalized] ?: 1
    }

    /**
     * Calculate aspect score based on Cafe Astrology formula
     */
    fun calculateAspectScore(aspect: ChartAspect): ScoredAspect {
        // Get base score for aspect type
        val baseScore = aspectBaseScores[aspect.aspect.lowercase()] ?: 0

        // Get planet weights
        val planet1Weight = getPlanetWeight(aspect.planet1)
        val planet2Weight = getPlanetWeight(aspect.planet2)
        val avgPlanetWeight = (planet1Weight + planet2Weight) / 2.0

        // Calculate orb multiplier
        val orbMultiplier = calculateOrbMultiplier(abs(aspect.orb))

        // Final score = baseScore * orbMultiplier * (avgPlanetWeight / 10)
        // Divide by 10 to normalize planet weights to ~1.0 scale
        val rawScore = baseScore * orbMultiplier * (avgPlanetWeight / 10.0)
        val finalScore = rawScore.toInt()

        return ScoredAspect(
            aspect = aspect,
            score = finalScore,
            isHarmonious = finalScore >= 0
        )
    }

    /**
     * Score all aspects in a chart and return comprehensive analysis
     */
    fun scoreChart(chartData: NatalChartData): ChartScore {
        // Score all aspects
        val scoredAspects = chartData.aspects.map { calculateAspectScore(it) }

        // Calculate totals
        val positive = scoredAspects.filter { it.score > 0 }.sumOf { it.score }
        val negative = scoredAspects.filter { it.score < 0 }.sumOf { it.score }
        val net = positive + negative

        // Count by type
        val harmonious = scoredAspects.count { it.score > 0 }
        val challenging = scoredAspects.count { it.score < 0 }
        val neutral = scoredAspects.count { it.score == 0 }

        // Get top 5 most important aspects (by absolute value)
        val topAspects = scoredAspects
            .sortedByDescending { abs(it.score) }
            .take(5)

        return ChartScore(
            totalPositive = positive,
            totalNegative = negative,
            netScore = net,
            topAspects = topAspects,
            allScoredAspects = scoredAspects.sortedByDescending { abs(it.score) },
            harmoniousCount = harmonious,
            challengingCount = challenging,
            neutralCount = neutral
        )
    }

    /**
     * Get a human-readable interpretation of the chart balance
     */
    fun getChartBalanceInterpretation(chartScore: ChartScore): String {
        val ratio = if (chartScore.totalNegative != 0) {
            abs(chartScore.totalPositive.toDouble() / chartScore.totalNegative.toDouble())
        } else {
            Double.POSITIVE_INFINITY
        }

        return when {
            chartScore.netScore > 500 && ratio > 2.0 -> "Highly Harmonious - Your chart shows predominantly flowing, easy energy with strong support from beneficial aspects."
            chartScore.netScore > 300 -> "Moderately Harmonious - More supportive aspects than challenging ones create generally positive energy flow."
            chartScore.netScore > 100 -> "Slightly Harmonious - A good balance with a gentle lean toward harmonious energy."
            chartScore.netScore > -100 -> "Balanced - Your chart has a healthy mix of harmonious and challenging aspects, offering both support and growth opportunities."
            chartScore.netScore > -300 -> "Slightly Challenging - More tension than ease, providing motivation for growth and achievement."
            chartScore.netScore > -500 -> "Moderately Challenging - Significant challenges that build strength and resilience through conscious work."
            else -> "Highly Dynamic - Intense challenging aspects create powerful drive for transformation and accomplishment."
        }
    }

    /**
     * Get aspect strength description based on score
     */
    fun getAspectStrengthLabel(score: Int): String {
        val absScore = abs(score)
        return when {
            absScore >= 300 -> "Extremely Strong"
            absScore >= 200 -> "Very Strong"
            absScore >= 100 -> "Strong"
            absScore >= 50 -> "Moderate"
            absScore >= 20 -> "Mild"
            else -> "Weak"
        }
    }
}
