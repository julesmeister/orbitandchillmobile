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
            horizontalPadding = 16.dp,
            verticalPadding = 8.dp,
            rowSpacing = 8.dp
        )
    } else {
        RowDimensions(
            rowHeight = 44.dp,
            outerCorner = 12.dp,
            horizontalPadding = 12.dp,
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

// Shared readable planet colours (AppColors.Planets had pastels such as Moon #C0C0C0 at 1.8:1).
fun getPlanetColor(planetName: String): Color =
    com.julesmeister.orbitandchill.ui.components.OrbitPalette.planet(planetName)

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
    val colors = com.julesmeister.orbitandchill.ui.components.AppColors.Dignities
    // Priority: Dignity > Retrograde
    return when {
        dignity == DignityType.DOMICILE -> Pair(
            "Domicile",
            if (isDarkMode) Pair(colors.DomicileDark, colors.DomicileDarkText)
            else Pair(colors.DomicileBg, colors.DomicileText)
        )
        dignity == DignityType.EXALTATION -> Pair(
            "Exalted",
            if (isDarkMode) Pair(colors.ExaltationDark, colors.ExaltationDarkText)
            else Pair(colors.ExaltationBg, colors.ExaltationText)
        )
        dignity == DignityType.DETRIMENT -> Pair(
            "Detriment",
            if (isDarkMode) Pair(colors.DetrimentDark, colors.DetrimentDarkText)
            else Pair(colors.DetrimentBg, colors.DetrimentText)
        )
        dignity == DignityType.FALL -> Pair(
            "Fall",
            if (isDarkMode) Pair(colors.FallDark, colors.FallDarkText)
            else Pair(colors.FallBg, colors.FallText)
        )
        isRetrograde -> Pair(
            "Retrograde",
            if (isDarkMode) Pair(colors.RetrogradeDark, colors.RetrogradeDarkText)
            else Pair(colors.RetrogradeBg, colors.RetrogradeText)
        )
        else -> Pair(
            "—",
            if (isDarkMode) Pair(colors.NeutralDark, colors.NeutralDarkText)
            else Pair(colors.NeutralBg, colors.NeutralText)
        )
    }
}