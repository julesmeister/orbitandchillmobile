package com.julesmeister.orbitandchill.service.electional

import com.julesmeister.orbitandchill.data.PlanetPosition
import kotlin.math.abs

/**
 * Electional Astrology Criteria Checkers
 * Functions that analyze planetary transits for specific goals
 */

/**
 * Check launch/project factors
 */
fun checkLaunchFactors(
    transits: Map<String, PlanetPosition>,
    natalChart: Map<String, PlanetPosition>,
    factors: MutableList<String>
): Int {
    var score = 0

    // Sun aspects - happens every day, good for launches
    val natalSun = natalChart["sun"]
    val transitSun = transits["sun"]
    if (natalSun != null && transitSun != null) {
        val aspect = getAspectBetween(transitSun.longitude, natalSun.longitude)
        when (aspect) {
            "Trine", "Sextile" -> {
                score += 8
                factors.add("Sun $aspect - Good Day ☀️")
            }
            "Conjunction" -> {
                score += 5
                factors.add("Sun Return Energy 🌟")
            }
        }
    }

    // Moon aspects - happens daily, emotional support
    val transitMoon = transits["moon"]
    val natalMoon = natalChart["moon"]
    if (transitMoon != null && natalMoon != null) {
        val aspect = getAspectBetween(transitMoon.longitude, natalMoon.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 6
            factors.add("Moon $aspect - Good Timing 🌙")
        }
    }

    // Jupiter to MC/10th house = visibility
    val natalMC = natalChart["MC"]
    val transitJupiter = transits["jupiter"]
    if (natalMC != null && transitJupiter != null) {
        val aspect = getAspectBetween(transitJupiter.longitude, natalMC.longitude)
        if (aspect in listOf("Conjunction", "Trine", "Sextile")) {
            score += 20
            factors.add("Jupiter $aspect MC - Major Visibility ✨")
        }
    }

    // Mercury aspects for communication
    val natalMercury = natalChart["mercury"]
    val transitMercury = transits["mercury"]
    if (natalMercury != null && transitMercury != null) {
        val aspect = getAspectBetween(transitMercury.longitude, natalMercury.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 10
            factors.add("Mercury $aspect - Clear Message 💬")
        }
    }

    // Mars for energy
    val transitMars = transits["mars"]
    if (natalSun != null && transitMars != null) {
        val aspect = getAspectBetween(transitMars.longitude, natalSun.longitude)
        when (aspect) {
            "Sextile", "Trine" -> {
                score += 12
                factors.add("Mars $aspect Sun - Great Energy ⚡")
            }
            "Square" -> {
                score -= 10
                factors.add("Mars Square - Rushed Energy ⚠️")
            }
        }
    }

    // Venus for pleasant launches
    val transitVenus = transits["venus"]
    if (natalSun != null && transitVenus != null) {
        val aspect = getAspectBetween(transitVenus.longitude, natalSun.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 8
            factors.add("Venus $aspect - Pleasant Launch 💫")
        }
    }

    return score
}

/**
 * Check career-related factors
 */
fun checkCareerFactors(
    transits: Map<String, PlanetPosition>,
    natalChart: Map<String, PlanetPosition>,
    factors: MutableList<String>
): Int {
    var score = 0

    // Sun to MC - daily opportunities
    val natalMC = natalChart["MC"]
    val transitSun = transits["sun"]
    if (natalMC != null && transitSun != null) {
        val aspect = getAspectBetween(transitSun.longitude, natalMC.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 10
            factors.add("Sun $aspect MC - Career Focus ⭐")
        }
    }

    // Venus to MC = being valued (happens every ~12 months)
    val transitVenus = transits["venus"]
    if (natalMC != null && transitVenus != null) {
        val aspect = getAspectBetween(transitVenus.longitude, natalMC.longitude)
        if (aspect in listOf("Conjunction", "Trine", "Sextile")) {
            score += 15
            factors.add("Venus $aspect MC - You're Valued 💎")
        }
    }

    // Mercury for interviews/communication
    val natalSun = natalChart["sun"]
    val transitMercury = transits["mercury"]
    if (natalSun != null && transitMercury != null) {
        val aspect = getAspectBetween(transitMercury.longitude, natalSun.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 8
            factors.add("Mercury $aspect - Clear Communication 💼")
        }
    }

    // Jupiter to Sun = expansion/luck (rare but powerful)
    val transitJupiter = transits["jupiter"]
    if (natalSun != null && transitJupiter != null) {
        val aspect = getAspectBetween(transitJupiter.longitude, natalSun.longitude)
        if (aspect in listOf("Trine", "Sextile")) {
            score += 25
            factors.add("Jupiter $aspect Sun - Major Luck 🍀")
        }
    }

    // Mars for action/initiative
    val transitMars = transits["mars"]
    if (natalMC != null && transitMars != null) {
        val aspect = getAspectBetween(transitMars.longitude, natalMC.longitude)
        when (aspect) {
            "Trine", "Sextile" -> {
                score += 12
                factors.add("Mars $aspect MC - Take Action ⚡")
            }
            "Square" -> {
                score -= 8
                factors.add("Mars Square MC - Too Pushy ⚠️")
            }
        }
    }

    return score
}

/**
 * Check romance factors
 */
fun checkRomanceFactors(
    transits: Map<String, PlanetPosition>,
    natalChart: Map<String, PlanetPosition>,
    factors: MutableList<String>
): Int {
    var score = 0

    // Moon to Venus for emotional connection (happens monthly!)
    val natalVenus = natalChart["venus"]
    val transitMoon = transits["moon"]
    if (natalVenus != null && transitMoon != null) {
        val aspect = getAspectBetween(transitMoon.longitude, natalVenus.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 12
            factors.add("Moon $aspect Venus - Sweet Feelings 💗")
        }
    }

    // Venus to Sun - warmth and attraction
    val natalSun = natalChart["sun"]
    val transitVenus = transits["venus"]
    if (natalSun != null && transitVenus != null) {
        val aspect = getAspectBetween(transitVenus.longitude, natalSun.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 15
            factors.add("Venus $aspect Sun - Attraction 💕")
        }
    }

    // Venus return aspects
    if (natalVenus != null && transitVenus != null) {
        val aspect = getAspectBetween(transitVenus.longitude, natalVenus.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 18
            factors.add("Venus $aspect - Romance Flows 💖")
        }
    }

    // Mars for passion (but not squares!)
    val transitMars = transits["mars"]
    if (transitMars != null && natalVenus != null) {
        val aspect = getAspectBetween(transitMars.longitude, natalVenus.longitude)
        when (aspect) {
            "Trine", "Sextile" -> {
                score += 10
                factors.add("Mars $aspect - Passion ❤️‍🔥")
            }
            "Square" -> {
                score -= 12
                factors.add("Mars Square - Tension ⚠️")
            }
        }
    }

    // Jupiter for fun/expansion
    val transitJupiter = transits["jupiter"]
    if (transitJupiter != null && natalVenus != null) {
        val aspect = getAspectBetween(transitJupiter.longitude, natalVenus.longitude)
        if (aspect in listOf("Sextile", "Trine")) {
            score += 15
            factors.add("Jupiter $aspect - Fun & Joy ✨")
        }
    }

    return score
}

/**
 * Check contract/agreement factors
 */
fun checkContractFactors(
    transits: Map<String, PlanetPosition>,
    natalChart: Map<String, PlanetPosition>,
    factors: MutableList<String>
): Int {
    var score = 0

    // Mercury strong aspects for clear communication
    val natalMercury = natalChart["mercury"]
    val transitSaturn = transits["saturn"]
    if (natalMercury != null && transitSaturn != null) {
        val aspect = getAspectBetween(transitSaturn.longitude, natalMercury.longitude)
        if (aspect == "Trine") {
            score += 25
            factors.add("Saturn Trine Mercury - Solid Agreement 📋")
        }
    }

    // Jupiter for favorable terms
    val transitJupiter = transits["jupiter"]
    if (transitJupiter != null && natalMercury != null) {
        val aspect = getAspectBetween(transitJupiter.longitude, natalMercury.longitude)
        if (aspect in listOf("Trine", "Sextile")) {
            score += 15
            factors.add("Jupiter $aspect - Favorable Terms 🍀")
        }
    }

    return score
}

/**
 * Check real estate factors
 */
fun checkRealEstateFactors(
    transits: Map<String, PlanetPosition>,
    natalChart: Map<String, PlanetPosition>,
    factors: MutableList<String>
): Int {
    var score = 0

    // Saturn/Jupiter to IC (4th house) for stability
    val natalIC = natalChart["IC"]
    val transitSaturn = transits["saturn"]
    val transitJupiter = transits["jupiter"]

    if (natalIC != null && transitSaturn != null) {
        val aspect = getAspectBetween(transitSaturn.longitude, natalIC.longitude)
        if (aspect in listOf("Trine", "Sextile")) {
            score += 20
            factors.add("Saturn $aspect IC - Stable Foundation 🏛️")
        }
    }

    if (natalIC != null && transitJupiter != null) {
        val aspect = getAspectBetween(transitJupiter.longitude, natalIC.longitude)
        if (aspect == "Trine") {
            score += 15
            factors.add("Jupiter Trine IC - Home Blessing 🏡")
        }
    }

    return score
}

/**
 * Check financial/investment factors
 */
fun checkFinancialFactors(
    transits: Map<String, PlanetPosition>,
    natalChart: Map<String, PlanetPosition>,
    factors: MutableList<String>
): Int {
    var score = 0

    // Jupiter aspects - expansion, prosperity, abundance
    val natalSun = natalChart["sun"]
    val transitJupiter = transits["jupiter"]
    if (natalSun != null && transitJupiter != null) {
        val aspect = getAspectBetween(transitJupiter.longitude, natalSun.longitude)
        if (aspect in listOf("Trine", "Sextile")) {
            score += 25
            factors.add("Jupiter $aspect Sun - Expansion & Prosperity 💰")
        } else if (aspect == "Conjunction") {
            score += 20
            factors.add("Jupiter Conjunct Sun - New Opportunities 🌟")
        }
    }

    // Venus to natal Venus - value alignment, good for purchases/investments
    val natalVenus = natalChart["venus"]
    val transitVenus = transits["venus"]
    if (natalVenus != null && transitVenus != null) {
        val aspect = getAspectBetween(transitVenus.longitude, natalVenus.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 15
            factors.add("Venus $aspect Venus - Strong Value Sense 💎")
        }
    }

    // Sun aspects to natal Venus - favorable for financial dealings
    val transitSun = transits["sun"]
    if (natalVenus != null && transitSun != null) {
        val aspect = getAspectBetween(transitSun.longitude, natalVenus.longitude)
        if (aspect in listOf("Trine", "Sextile")) {
            score += 12
            factors.add("Sun $aspect Venus - Financial Harmony 🌞")
        }
    }

    // Mercury aspects - clarity for financial decisions
    val transitMercury = transits["mercury"]
    if (natalSun != null && transitMercury != null) {
        val aspect = getAspectBetween(transitMercury.longitude, natalSun.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 10
            factors.add("Mercury $aspect Sun - Clear Financial Thinking 🧠")
        }
    }

    // Saturn aspects for long-term stability (but not too harsh)
    val transitSaturn = transits["saturn"]
    if (natalSun != null && transitSaturn != null) {
        val aspect = getAspectBetween(transitSaturn.longitude, natalSun.longitude)
        if (aspect in listOf("Trine", "Sextile")) {
            score += 15
            factors.add("Saturn $aspect Sun - Solid Foundations 🏛️")
        } else if (aspect == "Square") {
            score -= 10
            factors.add("Saturn Square Sun - Financial Caution ⚠️")
        }
    }

    // Mars to Venus - action on values/money
    val transitMars = transits["mars"]
    if (natalVenus != null && transitMars != null) {
        val aspect = getAspectBetween(transitMars.longitude, natalVenus.longitude)
        when (aspect) {
            "Trine", "Sextile" -> {
                score += 12
                factors.add("Mars $aspect Venus - Bold Financial Moves 🎯")
            }
            "Square" -> {
                score -= 8
                factors.add("Mars Square Venus - Impulsive Spending ⚠️")
            }
        }
    }

    // Moon aspects for timing intuition
    val natalMoon = natalChart["moon"]
    val transitMoon = transits["moon"]
    if (natalMoon != null && transitMoon != null) {
        val aspect = getAspectBetween(transitMoon.longitude, natalMoon.longitude)
        if (aspect in listOf("Trine", "Sextile")) {
            score += 8
            factors.add("Moon $aspect Moon - Good Financial Instincts 🌙")
        }
    }

    return score
}

/**
 * General positive factors - for all other goal types
 */
fun checkGeneralFactors(
    transits: Map<String, PlanetPosition>,
    natalChart: Map<String, PlanetPosition>,
    factors: MutableList<String>
): Int {
    var score = 0

    // Sun aspects - good for any activity
    val natalSun = natalChart["sun"]
    val transitSun = transits["sun"]
    if (natalSun != null && transitSun != null) {
        val aspect = getAspectBetween(transitSun.longitude, natalSun.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 10
            factors.add("Sun $aspect - Favorable Day ☀️")
        }
    }

    // Moon aspects - emotional support
    val natalMoon = natalChart["moon"]
    val transitMoon = transits["moon"]
    if (natalMoon != null && transitMoon != null) {
        val aspect = getAspectBetween(transitMoon.longitude, natalMoon.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 8
            factors.add("Moon $aspect - Good Feelings 🌙")
        }
    }

    // Venus for pleasant experiences
    val transitVenus = transits["venus"]
    if (natalSun != null && transitVenus != null) {
        val aspect = getAspectBetween(transitVenus.longitude, natalSun.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 10
            factors.add("Venus $aspect - Pleasant Energy 💫")
        }
    }

    // Jupiter for luck
    val transitJupiter = transits["jupiter"]
    if (natalSun != null && transitJupiter != null) {
        val aspect = getAspectBetween(transitJupiter.longitude, natalSun.longitude)
        if (aspect in listOf("Trine", "Sextile")) {
            score += 20
            factors.add("Jupiter $aspect - Luck 🍀")
        }
    }

    // Mercury for clarity
    val natalMercury = natalChart["mercury"]
    val transitMercury = transits["mercury"]
    if (natalMercury != null && transitMercury != null) {
        val aspect = getAspectBetween(transitMercury.longitude, natalMercury.longitude)
        if (aspect in listOf("Trine", "Sextile", "Conjunction")) {
            score += 8
            factors.add("Mercury $aspect - Mental Clarity 💭")
        }
    }

    return score
}

/**
 * Calculate aspect between two longitudes
 * Using wider orbs for electional astrology to find more opportunities
 */
private fun getAspectBetween(long1: Double, long2: Double): String? {
    val diff = abs((long1 - long2 + 360) % 360)
    val normalizedDiff = if (diff > 180) 360 - diff else diff

    return when {
        normalizedDiff <= 10 -> "Conjunction"      // Widened from 8
        abs(normalizedDiff - 60) <= 8 -> "Sextile"  // Widened from 6
        abs(normalizedDiff - 90) <= 8 -> "Square"   // Widened from 7
        abs(normalizedDiff - 120) <= 10 -> "Trine"  // Widened from 8
        abs(normalizedDiff - 180) <= 10 -> "Opposition"  // Widened from 8
        else -> null
    }
}
