package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.HousePosition

/**
 * House Rulership Service
 *
 * Determines which houses each planet rules based on the signs on house cusps.
 * This adds another dimension to dignities - a planet can be dignified by sign placement
 * AND by ruling important houses.
 *
 * Example: Jupiter in Scorpio (8th house) - no sign dignity, but if Sagittarius is on
 * the 1st house cusp, Jupiter rules the Ascendant (very important).
 */
object HouseRulershipService {

    /**
     * Map of signs to their planetary rulers
     * Using traditional + modern rulers
     */
    private val signRulers = mapOf(
        "aries" to listOf("mars"),
        "taurus" to listOf("venus"),
        "gemini" to listOf("mercury"),
        "cancer" to listOf("moon"),
        "leo" to listOf("sun"),
        "virgo" to listOf("mercury"),
        "libra" to listOf("venus"),
        "scorpio" to listOf("mars", "pluto"),  // Co-rulers
        "sagittarius" to listOf("jupiter"),
        "capricorn" to listOf("saturn"),
        "aquarius" to listOf("saturn", "uranus"),  // Co-rulers
        "pisces" to listOf("jupiter", "neptune")  // Co-rulers
    )

    /**
     * Get which houses a planet rules
     * @param planetName The planet to check
     * @param houses List of house positions with their signs
     * @return List of house numbers this planet rules (e.g., [1, 8] means rules 1st and 8th houses)
     */
    fun getHousesRuled(planetName: String, houses: List<HousePosition>): List<Int> {
        val normalizedPlanet = planetName.lowercase().replace(" ", "")

        return houses.filter { house ->
            val houseSign = house.sign.lowercase()
            val rulers = signRulers[houseSign] ?: emptyList()
            rulers.contains(normalizedPlanet)
        }.map { it.number }
    }

    /**
     * Check if a planet rules the Ascendant (1st house)
     */
    fun rulesAscendant(planetName: String, houses: List<HousePosition>): Boolean {
        return getHousesRuled(planetName, houses).contains(1)
    }

    /**
     * Check if a planet rules the Midheaven (10th house)
     */
    fun rulesMidheaven(planetName: String, houses: List<HousePosition>): Boolean {
        return getHousesRuled(planetName, houses).contains(10)
    }

    /**
     * Get a formatted string of houses ruled
     * @return String like "Rules 1st, 8th" or "Rules Ascendant (1st)" or null if rules no houses
     */
    fun getRulershipDescription(planetName: String, houses: List<HousePosition>): String? {
        val housesRuled = getHousesRuled(planetName, houses)
        if (housesRuled.isEmpty()) return null

        val descriptions = housesRuled.map { houseNum ->
            when (houseNum) {
                1 -> "Ascendant (1st)"
                10 -> "Midheaven (10th)"
                else -> "${houseNum}${getOrdinalSuffix(houseNum)}"
            }
        }

        return "Rules ${descriptions.joinToString(", ")}"
    }

    /**
     * Get ordinal suffix for house number (1st, 2nd, 3rd, etc.)
     */
    private fun getOrdinalSuffix(num: Int): String {
        return when {
            num % 100 in 11..13 -> "th"
            num % 10 == 1 -> "st"
            num % 10 == 2 -> "nd"
            num % 10 == 3 -> "rd"
            else -> "th"
        }
    }

    /**
     * Get house significance for interpretation
     */
    fun getHouseSignificance(houseNumber: Int): String {
        return when (houseNumber) {
            1 -> "identity, self-expression, physical body, and how you approach life"
            2 -> "personal resources, values, self-worth, and material security"
            3 -> "communication, siblings, short journeys, and daily learning"
            4 -> "home, family, roots, emotional foundation, and private life"
            5 -> "creativity, romance, children, pleasure, and self-expression"
            6 -> "health, work, daily routines, and service to others"
            7 -> "partnerships, marriage, contracts, and one-on-one relationships"
            8 -> "transformation, shared resources, intimacy, death, and rebirth"
            9 -> "higher learning, philosophy, long journeys, and spiritual expansion"
            10 -> "career, public reputation, life direction, and achievements"
            11 -> "friendships, groups, hopes, wishes, and collective causes"
            12 -> "spirituality, hidden matters, subconscious, and self-undoing"
            else -> "an unknown area"
        }
    }

    /**
     * Get interpretation for ruling a specific house
     */
    fun getRulershipInterpretation(planetName: String, houseNumber: Int): String {
        val planet = planetName.replaceFirstChar { it.uppercase() }
        val significance = getHouseSignificance(houseNumber)
        val houseLabel = when (houseNumber) {
            1 -> "Ascendant"
            10 -> "Midheaven"
            else -> "${houseNumber}${getOrdinalSuffix(houseNumber)} house"
        }

        return when {
            houseNumber == 1 -> "$planet rules your $houseLabel, making it a key player in your $significance. This planet's condition, placement, and aspects significantly shape your overall life path and personality expression."
            houseNumber == 10 -> "$planet rules your $houseLabel, making it a key player in your $significance. This planet's condition strongly influences your life direction, vocation, and public standing."
            else -> "$planet rules your $houseLabel, which governs $significance. This planet's condition influences how these areas of life develop and express."
        }
    }
}
