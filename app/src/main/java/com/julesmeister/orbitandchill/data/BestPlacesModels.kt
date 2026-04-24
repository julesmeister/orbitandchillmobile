package com.julesmeister.orbitandchill.data

import androidx.compose.ui.graphics.Color

/**
 * Best Places Summary Data Models
 * Mathematical scoring system using exponential decay and weighted vector calculations
 */

/**
 * Category types for best places ranking
 */
enum class PlaceCategory {
    CAREER,      // Professional success, public recognition
    LOVE,        // Relationships, partnerships, romance
    HOME,        // Home life, family, emotional security
    GROWTH,      // Personal development, self-expression
    OVERALL      // Composite score across all categories
}

/**
 * Individual city score result with breakdown
 */
data class CityScore(
    val city: WorldCity,
    val overallScore: Double,           // 0-100 composite score
    val categoryScores: Map<PlaceCategory, Double>,
    val bestLine: BestLineInfo?,          // Most influential planetary line
    val challengingLine: ChallengingLineInfo?, // Most challenging line to watch
    val paranCount: Int,                  // Number of parans within orb
    val distanceToBirthPlaceKm: Double    // Distance from birth location
)

/**
 * Information about the best planetary line for this location
 */
data class BestLineInfo(
    val planet: String,
    val lineType: AstroLineType,
    val distanceKm: Double,
    val contribution: Double,             // How much this line contributes to score
    val interpretation: String
)

/**
 * Information about challenging planetary line (Saturn, Mars, etc.)
 */
data class ChallengingLineInfo(
    val planet: String,
    val lineType: AstroLineType,
    val distanceKm: Double,
    val warning: String
)

/**
 * Complete best places result for all categories
 */
data class BestPlacesResult(
    val career: List<CityScore>,
    val love: List<CityScore>,
    val home: List<CityScore>,
    val growth: List<CityScore>,
    val overall: List<CityScore>,
    val calculatedAt: Long = System.currentTimeMillis()
)

/**
 * Mathematical weights for scoring algorithm
 * Uses exponential decay: Score = Σ(weight × e^(-distance/decayConstant))
 */
object ScoringWeights {
    
    // Decay constant λ for exponential decay function: e^(-d/λ)
    // At 300km: score multiplier ≈ 0.37, at 600km ≈ 0.13
    const val DECAY_CONSTANT_KM = 300.0
    
    // Maximum distance to consider (km) - beyond this, influence is negligible
    const val MAX_INFLUENCE_DISTANCE_KM = 1000.0
    
    // Scale factor to convert raw score to 0-100 range
    const val SCORE_SCALE_FACTOR = 25.0
    
    /**
     * Planet weights based on astrological significance
     * Saturn is negative (challenging), others are positive
     */
    val PLANET_WEIGHTS = mapOf(
        "Sun" to 1.50,      // Core identity, vitality
        "Moon" to 1.40,     // Emotional security
        "Jupiter" to 1.30,  // Expansion, luck, growth
        "Venus" to 1.20,    // Love, beauty, abundance
        "Mercury" to 1.10,   // Communication, intellect
        "Mars" to 1.00,     // Action, drive, energy
        "Uranus" to 0.90,   // Innovation, freedom
        "Neptune" to 0.90,  // Spirituality, creativity
        "Pluto" to 0.80,    // Transformation, power
        "Saturn" to -0.50   // Challenges, restrictions (negative!)
    )
    
    /**
     * Line type weights by life area significance
     */
    val LINE_TYPE_WEIGHTS = mapOf(
        AstroLineType.MC to 1.30,   // Career/Public - highest for professional
        AstroLineType.AC to 1.20,   // Identity/Self - personal expression
        AstroLineType.DC to 1.10,   // Relationships/partnerships
        AstroLineType.IC to 1.00    // Home/Private - foundational
    )
    
    /**
     * Category-specific multipliers for fine-tuning
     * Format: (LineType, Planet) -> Multiplier
     */
    val CATEGORY_MULTIPLIERS = mapOf(
        PlaceCategory.CAREER to mapOf(
            AstroLineType.MC to mapOf(
                "Sun" to 1.50,
                "Jupiter" to 1.40,
                "Mars" to 1.20,
                "Mercury" to 1.15,
                "Saturn" to -0.80,  // Saturn MC is especially challenging for career
                "Venus" to 1.10,
                "Moon" to 1.05,
                "Uranus" to 1.20,   // Innovation in career
                "Neptune" to 0.90,
                "Pluto" to 1.15
            ),
            AstroLineType.AC to mapOf(
                "Sun" to 1.20,
                "Jupiter" to 1.15,
                "Mars" to 1.10,
                "Saturn" to -0.60
            ),
            AstroLineType.DC to mapOf(
                "Jupiter" to 1.10,  // Career partnerships
                "Saturn" to -0.50
            ),
            AstroLineType.IC to mapOf(
                "Saturn" to -0.40
            )
        ),
        PlaceCategory.LOVE to mapOf(
            AstroLineType.DC to mapOf(
                "Venus" to 1.50,    // Venus DC is excellent for love
                "Moon" to 1.30,    // Emotional connection
                "Jupiter" to 1.25,  // Abundant relationships
                "Sun" to 1.15,
                "Mars" to 1.10,    // Passion
                "Saturn" to -0.70, // Restrictions in relationships
                "Neptune" to 1.20, // Romantic idealism
                "Uranus" to 0.90,  // Unpredictable
                "Mercury" to 1.05,
                "Pluto" to 1.05    // Intense transformations
            ),
            AstroLineType.AC to mapOf(
                "Venus" to 1.20,    // Attractive presence
                "Jupiter" to 1.15,
                "Moon" to 1.10
            ),
            AstroLineType.MC to mapOf(
                "Venus" to 1.10,    // Public charm
                "Saturn" to -0.50
            ),
            AstroLineType.IC to mapOf(
                "Venus" to 1.20,    // Home harmony
                "Moon" to 1.25     // Emotional home
            )
        ),
        PlaceCategory.HOME to mapOf(
            AstroLineType.IC to mapOf(
                "Moon" to 1.50,    // Moon IC is ideal for home
                "Venus" to 1.35,   // Beautiful home
                "Jupiter" to 1.25, // Generous, spacious home
                "Sun" to 1.15,     // Identity rooted in home
                "Saturn" to -0.80, // Restrictions at home
                "Mars" to 0.90,    // Activity/conflict at home
                "Mercury" to 1.10, // Communication at home
                "Neptune" to 1.20, // Spiritual home
                "Uranus" to 0.85,  // Unconventional home
                "Pluto" to 0.95    // Transformative home environment
            ),
            AstroLineType.AC to mapOf(
                "Moon" to 1.15,
                "Venus" to 1.10
            ),
            AstroLineType.MC to mapOf(
                "Saturn" to -0.40
            ),
            AstroLineType.DC to mapOf(
                "Moon" to 1.10     // Family connections
            )
        ),
        PlaceCategory.GROWTH to mapOf(
            AstroLineType.AC to mapOf(
                "Sun" to 1.50,     // Sun AC - shine as yourself
                "Jupiter" to 1.35, // Personal expansion
                "Uranus" to 1.30,  // Liberation, authenticity
                "Mercury" to 1.20, // Learning, communication
                "Mars" to 1.15,    // Personal drive
                "Venus" to 1.10,   // Self-love
                "Moon" to 1.10,    // Emotional authenticity
                "Saturn" to -0.60, // Self-doubt
                "Neptune" to 1.25, // Spiritual growth
                "Pluto" to 1.30    // Deep transformation
            ),
            AstroLineType.MC to mapOf(
                "Sun" to 1.25,
                "Jupiter" to 1.20,
                "Uranus" to 1.15
            ),
            AstroLineType.DC to mapOf(
                "Jupiter" to 1.10,
                "Sun" to 1.10
            ),
            AstroLineType.IC to mapOf(
                "Sun" to 1.10,
                "Neptune" to 1.20
            )
        ),
        PlaceCategory.OVERALL to mapOf(
            // Overall uses base weights without category multipliers
            AstroLineType.MC to emptyMap(),
            AstroLineType.AC to emptyMap(),
            AstroLineType.DC to emptyMap(),
            AstroLineType.IC to emptyMap()
        )
    )
    
    /**
     * Paran bonus scoring - adds extra points for paran proximity
     */
    val PARAN_BONUS = mapOf(
        ParanStrength.MAJOR to 8.0,    // Significant bonus for major parans
        ParanStrength.MINOR to 3.0     // Smaller bonus for minor parans
    )
    
    /**
     * Calculate exponential decay factor: e^(-distance/λ)
     * This gives us smooth, mathematically elegant falloff
     */
    fun exponentialDecay(distanceKm: Double): Double {
        return if (distanceKm > MAX_INFLUENCE_DISTANCE_KM) {
            0.0
        } else {
            kotlin.math.exp(-distanceKm / DECAY_CONSTANT_KM)
        }
    }
    
    /**
     * Get effective weight for a planet-line combination in a category
     */
    fun getEffectiveWeight(
        planet: String,
        lineType: AstroLineType,
        category: PlaceCategory
    ): Double {
        val basePlanetWeight = PLANET_WEIGHTS[planet] ?: 1.0
        val baseLineWeight = LINE_TYPE_WEIGHTS[lineType] ?: 1.0
        
        // Get category-specific multiplier if exists
        val categoryMultipliers = CATEGORY_MULTIPLIERS[category]
        val lineMultipliers = categoryMultipliers?.get(lineType)
        val planetMultiplier = lineMultipliers?.get(planet) ?: 1.0
        
        return basePlanetWeight * baseLineWeight * planetMultiplier
    }
}

/**
 * Extension to format scores for display
 */
fun Double.toDisplayScore(): Int = (this.coerceIn(0.0, 100.0)).toInt()

/**
 * Get color based on score value
 */
fun getScoreColor(score: Double): Color {
    return when {
        score >= 80 -> Color(0xFF4CAF50)      // Green - excellent
        score >= 60 -> Color(0xFF8BC34A)      // Light green - good
        score >= 40 -> Color(0xFFFFC107)      // Yellow - moderate
        score >= 20 -> Color(0xFFFF9800)      // Orange - challenging
        else -> Color(0xFFF44336)             // Red - difficult
    }
}

/**
 * Get category display name
 */
fun PlaceCategory.displayName(): String {
    return when (this) {
        PlaceCategory.CAREER -> "Career"
        PlaceCategory.LOVE -> "Love"
        PlaceCategory.HOME -> "Home"
        PlaceCategory.GROWTH -> "Growth"
        PlaceCategory.OVERALL -> "Overall"
    }
}

/**
 * Get category icon/description
 */
fun PlaceCategory.description(): String {
    return when (this) {
        PlaceCategory.CAREER -> "Best for professional success & recognition"
        PlaceCategory.LOVE -> "Best for relationships & partnerships"
        PlaceCategory.HOME -> "Best for home life & emotional security"
        PlaceCategory.GROWTH -> "Best for personal development & self-expression"
        PlaceCategory.OVERALL -> "Best overall planetary alignment"
    }
}
