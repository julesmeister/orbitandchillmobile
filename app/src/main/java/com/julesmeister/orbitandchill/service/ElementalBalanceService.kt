package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Elemental Balance Service
 * Calculates the distribution of elements (Fire, Earth, Air, Water) in a natal chart
 */

data class ElementalBalance(
    val fire: Int,
    val earth: Int,
    val air: Int,
    val water: Int,
    val dominant: String,     // Element with most placements
    val lacking: String?      // Element with 0-1 placements (or null if balanced)
)

/**
 * Get the element associated with a zodiac sign
 */
private fun getSignElement(sign: String): String {
    return when (sign.lowercase()) {
        "aries", "leo", "sagittarius" -> "Fire"
        "taurus", "virgo", "capricorn" -> "Earth"
        "gemini", "libra", "aquarius" -> "Air"
        "cancer", "scorpio", "pisces" -> "Water"
        else -> "Unknown"
    }
}

/**
 * Calculate elemental balance from chart data
 * Counts major planets + Ascendant in each element
 */
fun calculateElementalBalance(chartData: NatalChartData): ElementalBalance {
    var fire = 0
    var earth = 0
    var air = 0
    var water = 0

    // Count planets (Sun, Moon, Mercury, Venus, Mars, Jupiter, Saturn, Uranus, Neptune, Pluto)
    val majorPlanets = listOf("sun", "moon", "mercury", "venus", "mars",
                              "jupiter", "saturn", "uranus", "neptune", "pluto")

    chartData.planets
        .filter { it.name.lowercase() in majorPlanets }
        .forEach { planet ->
            when (getSignElement(planet.sign)) {
                "Fire" -> fire++
                "Earth" -> earth++
                "Air" -> air++
                "Water" -> water++
            }
        }

    // Add Ascendant
    val ascendantSign = getZodiacSign(chartData.ascendant)
    when (getSignElement(ascendantSign)) {
        "Fire" -> fire++
        "Earth" -> earth++
        "Air" -> air++
        "Water" -> water++
    }

    // Determine dominant element (most placements)
    val elementMap = mapOf(
        "Fire" to fire,
        "Earth" to earth,
        "Air" to air,
        "Water" to water
    )
    val dominant = elementMap.maxByOrNull { it.value }?.key ?: "Fire"

    // Determine lacking element (0-1 placements, or null if all >= 2)
    val lacking = elementMap.entries
        .filter { it.value <= 1 }
        .minByOrNull { it.value }?.key

    return ElementalBalance(
        fire = fire,
        earth = earth,
        air = air,
        water = water,
        dominant = dominant,
        lacking = lacking
    )
}

/**
 * Get zodiac sign from longitude (0-360 degrees)
 */
private fun getZodiacSign(longitude: Double): String {
    val normalizedLongitude = longitude % 360
    val signIndex = (normalizedLongitude / 30).toInt()
    val signs = listOf(
        "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
        "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
    )
    return signs.getOrElse(signIndex) { "Aries" }
}

/**
 * Get emoji for element
 */
fun getElementEmoji(element: String): String {
    return when (element.lowercase()) {
        "fire" -> "🔥"
        "earth" -> "🌍"
        "air" -> "💨"
        "water" -> "💧"
        else -> "✨"
    }
}

/**
 * Get description for elemental emphasis
 */
fun getElementDescription(element: String, isDominant: Boolean): String {
    return when (element.lowercase()) {
        "fire" -> if (isDominant)
            "Passionate, enthusiastic, spontaneous"
        else
            "May lack drive, passion, or spontaneity"
        "earth" -> if (isDominant)
            "Practical, grounded, reliable"
        else
            "May lack practicality or grounding"
        "air" -> if (isDominant)
            "Intellectual, communicative, social"
        else
            "May lack objectivity or communication skills"
        "water" -> if (isDominant)
            "Emotional, intuitive, empathetic"
        else
            "May lack emotional depth or intuition"
        else -> ""
    }
}
