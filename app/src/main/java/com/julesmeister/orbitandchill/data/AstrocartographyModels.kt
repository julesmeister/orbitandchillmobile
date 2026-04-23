package com.julesmeister.orbitandchill.data

import androidx.compose.ui.graphics.Color

/**
 * Astrocartography Line Point - Geographic coordinate
 */
data class AstroLinePoint(
    val lat: Double,
    val lng: Double
)

/**
 * Type of astrocartography line
 */
enum class AstroLineType {
    MC,   // Midheaven - career/public life
    IC,   // Imum Coeli - home/private life
    AC,   // Ascendant - self/identity
    DC    // Descendant - relationships
}

/**
 * Astrocartography Line - represents one planetary line on the map
 */
data class AstroLine(
    val type: AstroLineType,
    val planet: String,
    val coordinates: List<AstroLinePoint>,
    val color: Color
)

/**
 * Planetary Astrocartography Data - all 4 lines for a single planet
 */
data class PlanetaryAstroData(
    val planet: String,
    val mcLine: AstroLine?,
    val icLine: AstroLine?,
    val acLine: AstroLine?,
    val dcLine: AstroLine?
)

/**
 * Complete Astrocartography Result for a birth chart
 */
data class AstrocartographyResult(
    val birthLatitude: Double,
    val birthLongitude: Double,
    val planets: List<PlanetaryAstroData>,
    val calculatedAt: Long = System.currentTimeMillis()
)

/**
 * Planetary position with equatorial coordinates (RA/Dec)
 */
data class EquatorialPosition(
    val planet: String,
    val rightAscension: Double,  // in hours (0-24)
    val declination: Double      // in degrees (-90 to +90)
)

/**
 * Map viewport settings for rendering
 */
data class MapViewport(
    val centerLat: Double = 20.0,
    val centerLng: Double = 0.0,
    val zoom: Float = 1f
)

/**
 * Line interpretation for UI display
 */
data class LineInterpretation(
    val planet: String,
    val lineType: AstroLineType,
    val title: String,
    val description: String,
    val recommendation: String
)

/**
 * Planet colors for consistent visualization
 */
object PlanetColors {
    val SUN = Color(0xFFFFA500)
    val MOON = Color(0xFFC0C0C0)
    val MERCURY = Color(0xFF8B8B83)
    val VENUS = Color(0xFFE39FF6)
    val MARS = Color(0xFFFF4444)
    val JUPITER = Color(0xFF8B6914)
    val SATURN = Color(0xFF2F4F4F)
    val URANUS = Color(0xFF40E0D0)
    val NEPTUNE = Color(0xFF4682B4)
    val PLUTO = Color(0xFF800080)
    val CHIRON = Color(0xFF8B4513)
    val NORTH_NODE = Color(0xFF9932CC)
    val SOUTH_NODE = Color(0xFF8B0000)

    fun getColor(planet: String): Color {
        return when (planet.uppercase()) {
            "SUN" -> SUN
            "MOON" -> MOON
            "MERCURY" -> MERCURY
            "VENUS" -> VENUS
            "MARS" -> MARS
            "JUPITER" -> JUPITER
            "SATURN" -> SATURN
            "URANUS" -> URANUS
            "NEPTUNE" -> NEPTUNE
            "PLUTO" -> PLUTO
            "CHIRON" -> CHIRON
            "NORTH_NODE", "TRUE_NODE", "N NODE" -> NORTH_NODE
            "SOUTH_NODE", "S NODE" -> SOUTH_NODE
            else -> Color.Gray
        }
    }
}

/**
 * Line type display info
 */
object LineTypeInfo {
    fun getDisplayName(type: AstroLineType): String {
        return when (type) {
            AstroLineType.MC -> "MC (Midheaven)"
            AstroLineType.IC -> "IC (Home)"
            AstroLineType.AC -> "AC (Ascendant)"
            AstroLineType.DC -> "DC (Descendant)"
        }
    }

    fun getDescription(type: AstroLineType): String {
        return when (type) {
            AstroLineType.MC -> "Career, public reputation, life direction"
            AstroLineType.IC -> "Home, family roots, inner foundation"
            AstroLineType.AC -> "Personal identity, self-expression, vitality"
            AstroLineType.DC -> "Relationships, partnerships, attracting others"
        }
    }

    fun getShortName(type: AstroLineType): String {
        return when (type) {
            AstroLineType.MC -> "MC"
            AstroLineType.IC -> "IC"
            AstroLineType.AC -> "AC"
            AstroLineType.DC -> "DC"
        }
    }
}
