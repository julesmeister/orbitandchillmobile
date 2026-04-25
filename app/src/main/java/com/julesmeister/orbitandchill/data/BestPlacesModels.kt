package com.julesmeister.orbitandchill.data

import androidx.compose.ui.graphics.Color

/**
 * Best Places Summary Data Models
 * Energy-based visualization of planetary influences
 */

/**
 * Category for filtering best places results
 */
enum class PlaceCategory {
    OVERALL,
    CAREER,
    LOVE,
    HOME,
    GROWTH
}

/**
 * Display name for PlaceCategory
 */
fun PlaceCategory.displayName(): String = when (this) {
    PlaceCategory.OVERALL -> "Overall"
    PlaceCategory.CAREER -> "Career"
    PlaceCategory.LOVE -> "Love"
    PlaceCategory.HOME -> "Home"
    PlaceCategory.GROWTH -> "Growth"
}

/**
 * Description for PlaceCategory
 */
fun PlaceCategory.description(): String = when (this) {
    PlaceCategory.OVERALL -> "Best overall astrocartography influences"
    PlaceCategory.CAREER -> "Best places for career and public success"
    PlaceCategory.LOVE -> "Best places for relationships and connection"
    PlaceCategory.HOME -> "Best places for living and personal peace"
    PlaceCategory.GROWTH -> "Best places for personal development"
}

/**
 * Active planet info with distance and line type
 */
data class ActivePlanetInfo(
    val planet: String,
    val lineType: AstroLineType,
    val distanceKm: Double
)

/**
 * Individual city energy result with planetary influences
 * Energy represents combined planetary strength (0-100)
 */
data class CityEnergy(
    val city: WorldCity,
    val energyLevel: Double,              // 0-100 energy level (replaces score)
    val bestLine: BestLineInfo?,            // Most influential planetary line
    val challengingLine: ChallengingLineInfo?, // Most challenging line to watch
    val paranCount: Int,                    // Number of parans within orb
    val distanceToBirthPlaceKm: Double,     // Distance from birth location
    val activePlanets: List<ActivePlanetInfo>  // Which planets contributed to energy with details
)

/**
 * City score with category-based scoring for UI display
 */
data class CityScore(
    val city: WorldCity,
    val overallScore: Double,               // 0-100 overall score
    val categoryScores: Map<PlaceCategory, Double>, // Score per category
    val bestLine: BestLineInfo?,            // Most influential planetary line
    val challengingLine: ChallengingLineInfo?, // Most challenging line
    val paranCount: Int,                    // Number of parans
    val distanceToBirthPlaceKm: Double      // Distance from birth location
)

/**
 * Energy level categories for visualization
 */
enum class EnergyLevel(val label: String, val color: Color) {
    HIGH("Strong Energy", Color(0xFF4CAF50)),      // 70-100
    MODERATE("Good Energy", Color(0xFF8BC34A)),   // 50-69
    BALANCED("Balanced", Color(0xFFFFC107)),      // 30-49
    LOW("Gentle", Color(0xFFFF9800)),           // 15-29
    MINIMAL("Subtle", Color(0xFFBDBDBD));        // 0-14
    
    companion object {
        fun fromEnergy(energy: Double): EnergyLevel = when {
            energy >= 70 -> HIGH
            energy >= 50 -> MODERATE
            energy >= 30 -> BALANCED
            energy >= 15 -> LOW
            else -> MINIMAL
        }
    }
}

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
 * Simple result containing filtered cities by energy level
 */
data class BestPlacesResult(
    val cities: List<CityEnergy>,  // Single unified list, sorted by energy
    val selectedPlanets: Set<String>,  // Which planets were included in calculation
    val calculatedAt: Long = System.currentTimeMillis()
)

/**
 * Mathematical weights for energy calculation
 * Simplified: No categories, just pure planetary influence
 */
object EnergyWeights {
    
    // Decay constant λ for exponential decay function: e^(-d/λ)
    const val DECAY_CONSTANT_KM = 500.0
    
    // Maximum distance to consider (km)
    const val MAX_INFLUENCE_DISTANCE_KM = 1000.0
    
    // Scale factor to convert raw energy to 0-100 range
    const val ENERGY_SCALE_FACTOR = 30.0
    
    /**
     * Planet energy weights - all positive for energy calculation
     * Even Saturn contributes "structure energy" rather than negative
     */
    val PLANET_ENERGY = mapOf(
        "Sun" to 1.50,      // Core vitality
        "Moon" to 1.40,     // Emotional flow
        "Jupiter" to 1.30,  // Expansion energy
        "Venus" to 1.20,    // Harmonious energy
        "Mars" to 1.10,     // Active energy
        "Mercury" to 1.00,  // Mental energy
        "Uranus" to 0.95,   // Electric/spark energy
        "Neptune" to 0.90,  // Flowing/dream energy
        "Pluto" to 0.85,    // Transformative power
        "Saturn" to 0.80    // Structural/grounding energy (positive!)
    )
    
    /**
     * Line type energy multipliers
     */
    val LINE_TYPE_ENERGY = mapOf(
        AstroLineType.MC to 1.20,   // Career/Public - strong visible energy
        AstroLineType.AC to 1.15,   // Identity - personal presence
        AstroLineType.DC to 1.10,   // Relationships - connecting energy
        AstroLineType.IC to 1.05    // Home/Private - foundational energy
    )
    
    /**
     * Paran energy bonuses - intersections amplify energy
     */
    val PARAN_ENERGY_BONUS = mapOf(
        ParanStrength.MAJOR to 10.0,
        ParanStrength.MINOR to 5.0
    )
    
    /**
     * Calculate exponential decay: e^(-d/λ)
     */
    fun exponentialDecay(distanceKm: Double): Double {
        return if (distanceKm > MAX_INFLUENCE_DISTANCE_KM) {
            0.0
        } else {
            kotlin.math.exp(-distanceKm / DECAY_CONSTANT_KM)
        }
    }
    
    /**
     * Get energy weight for planet-line combination
     */
    fun getEnergyWeight(planet: String, lineType: AstroLineType): Double {
        val planetWeight = PLANET_ENERGY[planet] ?: 1.0
        val lineWeight = LINE_TYPE_ENERGY[lineType] ?: 1.0
        return planetWeight * lineWeight
    }
}

/**
 * Extension to format energy for display (0-100)
 */
fun Double.toDisplayEnergy(): Int = (this.coerceIn(0.0, 100.0)).toInt()

/**
 * Get energy bar color based on energy level
 */
fun getEnergyColor(energy: Double): Color {
    return when {
        energy >= 70 -> Color(0xFF4CAF50)      // Green - vibrant
        energy >= 50 -> Color(0xFF8BC34A)      // Light green - strong
        energy >= 30 -> Color(0xFFFFC107)      // Yellow - moderate
        energy >= 15 -> Color(0xFFFF9800)      // Orange - gentle
        else -> Color(0xFFBDBDBD)             // Gray - subtle
    }
}
