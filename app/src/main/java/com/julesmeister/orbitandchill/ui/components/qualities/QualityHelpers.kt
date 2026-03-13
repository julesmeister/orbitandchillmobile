package com.julesmeister.orbitandchill.ui.components.qualities

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Helper functions for quality table components
 */

/**
 * Shared responsive dimensions for all split-button row components.
 * Centralizes tablet vs phone sizing so changes propagate everywhere.
 */
data class RowDimensions(
    val rowHeight: Dp,
    val outerCorner: Dp,
    val innerCorner: Dp = 4.dp,
    val horizontalPadding: Dp,
    val verticalPadding: Dp,
    val rowSpacing: Dp
)

fun getRowDimensions(isTablet: Boolean): RowDimensions {
    return if (isTablet) {
        RowDimensions(
            rowHeight = 56.dp,
            outerCorner = 16.dp,
            horizontalPadding = 12.dp,
            verticalPadding = 8.dp,
            rowSpacing = 8.dp
        )
    } else {
        RowDimensions(
            rowHeight = 44.dp,
            outerCorner = 12.dp,
            horizontalPadding = 8.dp,
            verticalPadding = 4.dp,
            rowSpacing = 6.dp
        )
    }
}

// Helper function to get zodiac sign from longitude
fun getZodiacSign(longitude: Double): String {
    val normalizedLongitude = longitude % 360
    val signIndex = (normalizedLongitude / 30).toInt()
    return listOf(
        "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
        "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
    )[signIndex]
}

// Helper function to convert house number to ordinal
fun getOrdinalHouse(house: Int): String {
    return when (house) {
        1 -> "1st"
        2 -> "2nd"
        3 -> "3rd"
        else -> "${house}th"
    }
}

// Get planet color from ChartConstants
fun getPlanetColor(planetName: String): Color {
    return when (planetName.lowercase()) {
        "sun" -> Color(0xFFFF8C00)
        "moon" -> Color(0xFFC0C0C0)
        "mercury" -> Color(0xFFFFA500)
        "venus" -> Color(0xFFFF69B4)
        "mars" -> Color(0xFFFF4500)
        "jupiter" -> Color(0xFF9932CC)
        "saturn" -> Color(0xFF8B4513)
        "uranus" -> Color(0xFF4169E1)
        "neptune" -> Color(0xFF4682B4)
        "pluto" -> Color(0xFF8B0000)
        "lilith" -> Color(0xFF800080)
        "chiron" -> Color(0xFF228B22)
        "northnode" -> Color(0xFF4682B4)
        "southnode" -> Color(0xFF708090)
        "partoffortune" -> Color(0xFFDAA520)
        "vertex" -> Color(0xFFDC143C)
        else -> Color(0xFF333333)
    }
}

// Format degree display
fun formatDegree(longitude: Double): String {
    val degreeInSign = (longitude % 30).toInt()
    val minuteInSign = (((longitude % 30) - degreeInSign) * 60).toInt()
    return "${degreeInSign}°${minuteInSign}'"
}

// Get shortened planet name for mobile view
fun getShortPlanetName(planetName: String): String {
    return when (planetName.lowercase()) {
        "ascendant" -> "ASC"
        "northnode" -> "N Node"
        "southnode" -> "S Node"
        "partoffortune" -> "Part of ☿"
        else -> planetName.capitalizedFirst()
    }
}

// Get planet glyph (from PLANET_SYMBOLS in ChartConstants)
fun getPlanetGlyph(planetName: String): String {
    return when (planetName.lowercase()) {
        "sun" -> "☉"
        "moon" -> "☽"
        "mercury" -> "☿"
        "venus" -> "♀"
        "mars" -> "♂"
        "jupiter" -> "♃"
        "saturn" -> "♄"
        "uranus" -> "♅"
        "neptune" -> "♆"
        "pluto" -> "♇"
        "lilith" -> "⚸"
        "chiron" -> "⚷"
        "northnode" -> "☊"
        "southnode" -> "☋"
        "partoffortune" -> "⊕"
        "vertex" -> "Vx"
        "ascendant" -> "Asc"  // Shorter text for better fit
        "ic" -> "IC"
        "mc" -> "MC"
        "dc" -> "DC"
        else -> ""
    }
}

// Get quality info with colors
fun getQualityInfo(
    dignity: DignityType?,
    isRetrograde: Boolean,
    isDarkMode: Boolean
): Pair<String, Pair<Color, Color>> {
    // Priority: Dignity > Retrograde
    return when {
        dignity == DignityType.DOMICILE -> Pair(
            "Domicile",
            if (isDarkMode) Pair(
                Color(0xFF15803D), // Dark green
                Color(0xFFBBF7D0)  // Light green text
            ) else Pair(
                Color(0xFF86EFAC), // Light green
                Color(0xFF14532D)  // Dark green text
            )
        )
        dignity == DignityType.EXALTATION -> Pair(
            "Exalted",
            if (isDarkMode) Pair(
                Color(0xFF1E40AF), // Dark blue
                Color(0xFFBFDBFE)  // Light blue text
            ) else Pair(
                Color(0xFF93C5FD), // Light blue
                Color(0xFF1E3A8A)  // Dark blue text
            )
        )
        dignity == DignityType.DETRIMENT -> Pair(
            "Detriment",
            if (isDarkMode) Pair(
                Color(0xFFB45309), // Dark orange
                Color(0xFFFFE4B5)  // Light orange text
            ) else Pair(
                Color(0xFFFFC966), // Light orange
                Color(0xFF78350F)  // Dark orange text
            )
        )
        dignity == DignityType.FALL -> Pair(
            "Fall",
            if (isDarkMode) Pair(
                Color(0xFF991B1B), // Dark red
                Color(0xFFFFB3BA)  // Light red text
            ) else Pair(
                Color(0xFFFF9999), // Light red
                Color(0xFF7F1D1D)  // Dark red text
            )
        )
        isRetrograde -> Pair(
            "Retrograde",
            if (isDarkMode) Pair(
                Color(0xFF6B21A8), // Dark purple
                Color(0xFFE9D5FF)  // Light purple text
            ) else Pair(
                Color(0xFFD8B4FE), // Light purple
                Color(0xFF581C87)  // Dark purple text
            )
        )
        else -> Pair(
            "—",
            if (isDarkMode) Pair(
                Color(0xFF374151), // Dark gray background
                Color(0xFF9CA3AF)  // Light gray text
            ) else Pair(
                Color(0xFFE5E7EB), // Light gray background
                Color(0xFF6B7280)  // Dark gray text
            )
        )
    }
}