package com.julesmeister.orbitandchill.service

/**
 * Centralized zodiac and astrological constants.
 * Consolidates shared data used across multiple services to avoid duplication.
 */

/** The 12 zodiac signs in order */
val ZODIAC_SIGNS = listOf(
    "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
    "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
)

/** Traditional (Hellenistic) planetary rulers for each sign */
val TRADITIONAL_RULERS = mapOf(
    "Aries" to "Mars",
    "Taurus" to "Venus",
    "Gemini" to "Mercury",
    "Cancer" to "Moon",
    "Leo" to "Sun",
    "Virgo" to "Mercury",
    "Libra" to "Venus",
    "Scorpio" to "Mars",
    "Sagittarius" to "Jupiter",
    "Capricorn" to "Saturn",
    "Aquarius" to "Saturn",
    "Pisces" to "Jupiter"
)

/** Modern planetary rulers (differs for Scorpio, Aquarius, Pisces) */
val MODERN_RULERS = mapOf(
    "Aries" to "Mars",
    "Taurus" to "Venus",
    "Gemini" to "Mercury",
    "Cancer" to "Moon",
    "Leo" to "Sun",
    "Virgo" to "Mercury",
    "Libra" to "Venus",
    "Scorpio" to "Pluto",
    "Sagittarius" to "Jupiter",
    "Capricorn" to "Saturn",
    "Aquarius" to "Uranus",
    "Pisces" to "Neptune"
)

/** Classical elements associated with each sign */
val SIGN_ELEMENTS = mapOf(
    "Aries" to "Fire", "Taurus" to "Earth", "Gemini" to "Air", "Cancer" to "Water",
    "Leo" to "Fire", "Virgo" to "Earth", "Libra" to "Air", "Scorpio" to "Water",
    "Sagittarius" to "Fire", "Capricorn" to "Earth", "Aquarius" to "Air", "Pisces" to "Water"
)

/** Modalities (qualities) for each sign */
val SIGN_MODALITIES = mapOf(
    "Aries" to "Cardinal", "Taurus" to "Fixed", "Gemini" to "Mutable", "Cancer" to "Cardinal",
    "Leo" to "Fixed", "Virgo" to "Mutable", "Libra" to "Cardinal", "Scorpio" to "Fixed",
    "Sagittarius" to "Mutable", "Capricorn" to "Cardinal", "Aquarius" to "Fixed", "Pisces" to "Mutable"
)

/** Themes for each of the 12 astrological houses */
val HOUSE_THEMES = listOf(
    "Self, identity, appearance, new beginnings",
    "Finances, values, self-worth, possessions",
    "Communication, siblings, short trips, learning",
    "Home, family, roots, emotional foundations",
    "Creativity, romance, children, self-expression",
    "Health, daily routines, service, work",
    "Partnerships, marriage, contracts, open enemies",
    "Transformation, shared resources, intimacy, death & rebirth",
    "Higher education, travel, philosophy, beliefs",
    "Career, public reputation, authority, ambitions",
    "Friends, groups, hopes, wishes, community",
    "Spirituality, solitude, hidden matters, endings"
)

/** Career-related house themes (subset for focused career analysis) */
val CAREER_HOUSE_THEMES = mapOf(
    2 to "Finances, values, earned income, personal resources, self-worth, material security",
    6 to "Daily work, routines, service, health, coworkers, work environment, skill mastery",
    10 to "Career, public reputation, authority, ambitions, professional achievements, vocation"
)

/** Planet-to-day associations (Chaldean order) */
val PLANET_DAYS = mapOf(
    "Sun" to "Sunday", "Moon" to "Monday", "Mars" to "Tuesday",
    "Mercury" to "Wednesday", "Jupiter" to "Thursday",
    "Venus" to "Friday", "Saturn" to "Saturday",
    "Uranus" to "Wednesday", "Neptune" to "Thursday", "Pluto" to "Tuesday"
)

/** Colors associated with each sign */
val SIGN_COLORS = mapOf(
    "Aries" to "Red", "Taurus" to "Green", "Gemini" to "Yellow", "Cancer" to "Silver",
    "Leo" to "Gold", "Virgo" to "Earth tones", "Libra" to "Pink", "Scorpio" to "Deep purple",
    "Sagittarius" to "Royal blue", "Capricorn" to "Dark brown", "Aquarius" to "Electric blue", "Pisces" to "Sea green"
)

/** Lucky numbers associated with each sign */
val SIGN_LUCKY_NUMBERS = mapOf(
    "Aries" to "9", "Taurus" to "6", "Gemini" to "5", "Cancer" to "2",
    "Leo" to "1", "Virgo" to "5", "Libra" to "6", "Scorpio" to "8",
    "Sagittarius" to "3", "Capricorn" to "8", "Aquarius" to "4", "Pisces" to "7"
)

/** Personal planets used in astrological calculations */
val PERSONAL_PLANETS = listOf("Sun", "Moon", "Mercury", "Venus", "Mars")

/** Career-related houses */
val CAREER_HOUSES = listOf(2, 6, 10)

/** Get zodiac sign from longitude (0-360 degrees) */
fun getZodiacSignFromLongitude(longitude: Double): String {
    val normalizedLongitude = longitude % 360
    val signIndex = (normalizedLongitude / 30).toInt().coerceIn(0, 11)
    return ZODIAC_SIGNS[signIndex]
}

/** Get element for a sign */
fun getElementForSign(sign: String): String {
    return SIGN_ELEMENTS[sign] ?: when (sign.lowercase()) {
        "aries", "leo", "sagittarius" -> "Fire"
        "taurus", "virgo", "capricorn" -> "Earth"
        "gemini", "libra", "aquarius" -> "Air"
        "cancer", "scorpio", "pisces" -> "Water"
        else -> "Unknown"
    }
}

/** Get ordinal suffix for a number (1st, 2nd, 3rd, etc.) */
fun getOrdinalSuffix(number: Int): String {
    return when {
        number % 100 in 11..13 -> "th"
        number % 10 == 1 -> "st"
        number % 10 == 2 -> "nd"
        number % 10 == 3 -> "rd"
        else -> "th"
    }
}
