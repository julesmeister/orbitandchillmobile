package com.julesmeister.orbitandchill.data

import androidx.compose.ui.graphics.Color

/**
 * Local Space Astrology Models
 * 
 * Local Space Astrology shows directional lines radiating from a center point.
 * Unlike global astrocartography (which shows planetary lines wrapping Earth),
 * Local Space uses azimuth (bearing) from a center location.
 * 
 * Each planet has an azimuth direction where its energy radiates outward.
 * Useful for:
 * - Finding optimal home direction within a city
 * - Choosing which suburb/direction to visit for specific energies
 * - Positioning within a home or office
 * - Daily navigation (e.g., "go east for Sun energy")
 */

/**
 * A Local Space line - radiates outward from center point at specific azimuth
 */
data class LocalSpaceLine(
    val planet: String,
    val azimuthDegrees: Double,  // 0-360, 0=North, 90=East, 180=South, 270=West
    val altitudeDegrees: Double,   // Height above/below horizon (-90 to +90)
    val color: Color,
    val isAboveHorizon: Boolean,  // True if planet is visible (altitude > 0)
    val distanceKm: Double = 100.0  // How far the line extends from center
)

/**
 * Complete Local Space chart from a center point
 */
data class LocalSpaceResult(
    val centerLatitude: Double,
    val centerLongitude: Double,
    val centerLocationName: String?,
    val lines: List<LocalSpaceLine>,
    val centerInfo: LocalSpaceCenterInfo,
    val calculatedAt: Long = System.currentTimeMillis()
)

/**
 * Information about the center point
 */
data class LocalSpaceCenterInfo(
    val zenithPlanet: String?,   // Planet at highest point (MC)
    val nadirPlanet: String?,    // Planet at lowest point (IC)
    val risingPlanet: String?,   // Planet rising (AC)
    val settingPlanet: String?   // Planet setting (DC)
)

/**
 * Direction with planetary influence - for showing "what's in each direction"
 */
data class DirectionalInfluence(
    val direction: CardinalDirection,
    val degrees: Double,
    val primaryPlanet: String,
    val orbDegrees: Double,  // How close to exact direction (0-10 typically)
    val influence: LocalInfluenceLevel,
    val interpretation: String
)

/**
 * Cardinal directions for Local Space
 */
enum class CardinalDirection(val degrees: Double, val displayName: String, val abbreviation: String) {
    NORTH(0.0, "North", "N"),
    NORTHEAST(45.0, "Northeast", "NE"),
    EAST(90.0, "East", "E"),
    SOUTHEAST(135.0, "Southeast", "SE"),
    SOUTH(180.0, "South", "S"),
    SOUTHWEST(225.0, "Southwest", "SW"),
    WEST(270.0, "West", "W"),
    NORTHWEST(315.0, "Northwest", "NW");

    companion object {
        fun fromAzimuth(azimuth: Double): CardinalDirection {
            val normalized = (azimuth % 360.0 + 360.0) % 360.0
            return when {
                normalized < 22.5 || normalized >= 337.5 -> NORTH
                normalized < 67.5 -> NORTHEAST
                normalized < 112.5 -> EAST
                normalized < 157.5 -> SOUTHEAST
                normalized < 202.5 -> SOUTH
                normalized < 247.5 -> SOUTHWEST
                normalized < 292.5 -> WEST
                normalized < 337.5 -> NORTHWEST
                else -> NORTH
            }
        }
    }
}

/**
 * Local influence levels - much tighter orb than global astrocartography
 */
enum class LocalInfluenceLevel {
    EXACT,      // Within 2.5° - very strong
    STRONG,     // Within 5° - noticeable
    MODERATE,   // Within 10° - mild
    WEAK        // Beyond 10° - minimal
}

/**
 * Local Space Analysis - what's in a specific direction from center
 */
data class LocalSpaceDirectionAnalysis(
    val targetAzimuth: Double,
    val targetDirection: CardinalDirection,
    val nearbyLines: List<LocalSpaceProximity>,
    val strongestPlanet: String?,
    val summary: String
)

/**
 * How close a direction is to a Local Space line
 */
data class LocalSpaceProximity(
    val line: LocalSpaceLine,
    val angularDistance: Double,  // Degrees from target direction
    val influenceLevel: LocalInfluenceLevel,
    val isWithinOrb: Boolean
)

/**
 * Helper for Local Space calculations
 */
object LocalSpaceCalculator {
    private const val EXACT_ORB = 2.5   // degrees
    private const val STRONG_ORB = 5.0  // degrees
    private const val MODERATE_ORB = 10.0 // degrees

    fun getInfluenceLevel(angularDistance: Double): LocalInfluenceLevel {
        return when {
            angularDistance <= EXACT_ORB -> LocalInfluenceLevel.EXACT
            angularDistance <= STRONG_ORB -> LocalInfluenceLevel.STRONG
            angularDistance <= MODERATE_ORB -> LocalInfluenceLevel.MODERATE
            else -> LocalInfluenceLevel.WEAK
        }
    }

    fun isWithinOrb(angularDistance: Double): Boolean = angularDistance <= MODERATE_ORB

    /**
     * Calculate angular distance between two azimuths (shortest path)
     */
    fun azimuthDistance(azimuth1: Double, azimuth2: Double): Double {
        val diff = kotlin.math.abs(azimuth1 - azimuth2)
        return kotlin.math.min(diff, 360.0 - diff)
    }

    /**
     * Convert azimuth to compass direction text
     */
    fun azimuthToCompass(azimuth: Double): String {
        val direction = CardinalDirection.fromAzimuth(azimuth)
        val deviation = azimuth - direction.degrees
        val rounded = kotlin.math.round(deviation).toInt()
        return if (rounded == 0) {
            direction.displayName
        } else {
            "${direction.displayName} ${kotlin.math.abs(rounded)}°"
        }
    }
}

/**
 * Local Space interpretations for each planet's direction
 */
object LocalSpaceInterpretations {
    fun getDirectionalMeaning(planet: String, direction: CardinalDirection): String {
        return when (planet) {
            "Sun" -> when (direction) {
                CardinalDirection.NORTH -> "Leadership and recognition from the north"
                CardinalDirection.EAST -> "New beginnings and vitality to the east"
                CardinalDirection.SOUTH -> "Fame and success lies southward"
                CardinalDirection.WEST -> "Creative expression flows west"
                else -> "Personal power radiates ${direction.displayName.lowercase()}"
            }
            "Moon" -> when (direction) {
                CardinalDirection.NORTH -> "Emotional security and comfort to the north"
                CardinalDirection.EAST -> "Fresh emotional starts await east"
                CardinalDirection.SOUTH -> "Nurturing connections lie south"
                CardinalDirection.WEST -> "Inner peace and intuition to the west"
                else -> "Emotional well-being lies ${direction.displayName.lowercase()}"
            }
            "Mercury" -> when (direction) {
                CardinalDirection.NORTH -> "Mental clarity and communication north"
                CardinalDirection.EAST -> "Learning and new ideas to the east"
                CardinalDirection.SOUTH -> "Teaching and sharing knowledge south"
                CardinalDirection.WEST -> "Writing and reflection westward"
                else -> "Mental activity flows ${direction.displayName.lowercase()}"
            }
            "Venus" -> when (direction) {
                CardinalDirection.NORTH -> "Love and beauty to the north"
                CardinalDirection.EAST -> "New relationships await eastward"
                CardinalDirection.SOUTH -> "Harmony and pleasure lies south"
                CardinalDirection.WEST -> "Artistic inspiration to the west"
                else -> "Love and beauty radiates ${direction.displayName.lowercase()}"
            }
            "Mars" -> when (direction) {
                CardinalDirection.NORTH -> "Drive and ambition northward"
                CardinalDirection.EAST -> "Physical energy and action to the east"
                CardinalDirection.SOUTH -> "Courage and determination south"
                CardinalDirection.WEST -> "Competitive energy flows west"
                else -> "Action and drive lies ${direction.displayName.lowercase()}"
            }
            "Jupiter" -> when (direction) {
                CardinalDirection.NORTH -> "Luck and expansion northward"
                CardinalDirection.EAST -> "Growth and opportunity to the east"
                CardinalDirection.SOUTH -> "Abundance and success lies south"
                CardinalDirection.WEST -> "Wisdom and philosophy west"
                else -> "Good fortune radiates ${direction.displayName.lowercase()}"
            }
            "Saturn" -> when (direction) {
                CardinalDirection.NORTH -> "Structure and discipline north"
                CardinalDirection.EAST -> "New responsibilities to the east"
                CardinalDirection.SOUTH -> "Achievement and mastery southward"
                CardinalDirection.WEST -> "Reflection and wisdom to the west"
                else -> "Responsibility lies ${direction.displayName.lowercase()}"
            }
            else -> "$planet energy radiates ${direction.displayName.lowercase()}"
        }
    }

    fun getShortMeaning(planet: String): String {
        return when (planet) {
            "Sun" -> "Vitality & Identity"
            "Moon" -> "Emotions & Comfort"
            "Mercury" -> "Communication & Mind"
            "Venus" -> "Love & Beauty"
            "Mars" -> "Action & Drive"
            "Jupiter" -> "Luck & Growth"
            "Saturn" -> "Structure & Discipline"
            "Uranus" -> "Change & Innovation"
            "Neptune" -> "Inspiration & Dreams"
            "Pluto" -> "Transformation & Power"
            else -> "$planet Energy"
        }
    }
}
