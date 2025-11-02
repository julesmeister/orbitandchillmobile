package com.julesmeister.orbitandchill.ui.components.planetdialog

import com.julesmeister.orbitandchill.ui.utils.getPlanetInfo
import com.julesmeister.orbitandchill.ui.utils.getPlanetGradientColors

/**
 * Helper functions and data structures for Planet Info Dialogs
 * Shared utilities between PlanetInfoDialog and TransitPlanetInfoDialog
 */

/**
 * Zodiac sign names by index (0-11)
 */
internal val SIGN_NAMES = listOf(
    "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
    "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
)

/**
 * Calculate sign index from longitude
 */
internal fun getSignIndex(longitude: Double): Int {
    return ((longitude / 30).toInt() % 12).coerceIn(0, 11)
}

/**
 * Get zodiac sign name from longitude
 */
internal fun getSignName(longitude: Double): String {
    val index = getSignIndex(longitude)
    return SIGN_NAMES.getOrElse(index) { "Unknown" }
}

/**
 * Calculate degree within sign (0-29)
 */
internal fun getDegreeInSign(longitude: Double): Int {
    return (longitude % 30).toInt()
}

/**
 * Calculate minute within degree (0-59)
 */
internal fun getMinuteInSign(longitude: Double): Int {
    val degreeInSign = getDegreeInSign(longitude)
    return (((longitude % 30) - degreeInSign) * 60).toInt()
}

/**
 * Planet dialog presentation data
 */
data class PlanetDialogData(
    val planetInfo: com.julesmeister.orbitandchill.ui.utils.PlanetInfoData,
    val planetColors: List<androidx.compose.ui.graphics.Color>,
    val signName: String,
    val degreeInSign: Int,
    val minuteInSign: Int
)

/**
 * Prepare data for planet dialog display
 */
fun preparePlanetDialogData(planetName: String, longitude: Double): PlanetDialogData {
    return PlanetDialogData(
        planetInfo = getPlanetInfo(planetName),
        planetColors = getPlanetGradientColors(planetName),
        signName = getSignName(longitude),
        degreeInSign = getDegreeInSign(longitude),
        minuteInSign = getMinuteInSign(longitude)
    )
}

/**
 * Transit dialog presentation data (simpler version)
 */
data class TransitDialogData(
    val planetInfo: com.julesmeister.orbitandchill.ui.utils.PlanetInfoData,
    val planetColors: List<androidx.compose.ui.graphics.Color>
)

/**
 * Prepare data for transit dialog display
 */
fun prepareTransitDialogData(planetName: String): TransitDialogData {
    return TransitDialogData(
        planetInfo = getPlanetInfo(planetName),
        planetColors = getPlanetGradientColors(planetName)
    )
}
