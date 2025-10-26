package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.synastry.compatibility.VenusCompatibility
import com.julesmeister.orbitandchill.service.synastry.compatibility.MoonCompatibility
import com.julesmeister.orbitandchill.service.synastry.compatibility.JunoCompatibility
import com.julesmeister.orbitandchill.service.synastry.compatibility.RedFlagsInterpretation
import com.julesmeister.orbitandchill.service.synastry.compatibility.AscDescCompatibility
import com.julesmeister.orbitandchill.service.synastry.compatibility.FifthHouseCompatibility
import com.julesmeister.orbitandchill.service.synastry.compatibility.BusinessCompatibility
import com.julesmeister.orbitandchill.service.synastry.compatibility.TrustCompatibility
import kotlin.math.abs

/**
 * Service for calculating synastry compatibility scores
 *
 * Based on traditional astrological compatibility factors:
 * - Venus compatibility (romantic attraction)
 * - Moon compatibility (emotional connection)
 * - Juno compatibility (long-term partnership)
 * - Ascendant-Descendant axis (magnetic attraction)
 * - 5th House compatibility (fun and creativity)
 */
object CompatibilityService {

    data class CompatibilityScore(
        val venusScore: Int,
        val moonScore: Int,
        val junoScore: Int,
        val ascDescScore: Int,
        val fifthHouseScore: Int,
        val businessScore: Int,
        val trustScore: Int,
        val overallScore: Int,
        val venusDescription: String,
        val moonDescription: String,
        val junoDescription: String,
        val ascDescDescription: String,
        val fifthHouseDescription: String,
        val businessDescription: String,
        val trustDescription: String,
        val venusDetails: String,
        val moonDetails: String,
        val junoDetails: String,
        val ascDescDetails: String,
        val fifthHouseDetails: String,
        val businessDetails: String,
        val trustDetails: String,
        val redFlags: List<String>,
        val compositeInsights: String? = null
    )

    fun calculateCompatibility(
        chart1: NatalChartData,
        chart2: NatalChartData,
        person1Name: String = "Person 1",
        person2Name: String = "Person 2"
    ): CompatibilityScore {
        return calculateCompatibilityWithComposite(chart1, chart2, null, person1Name, person2Name)
    }

    fun calculateCompatibilityWithComposite(
        chart1: NatalChartData,
        chart2: NatalChartData,
        compositeChart: CompositeChartService.CompositeChartData?,
        person1Name: String = "Person 1",
        person2Name: String = "Person 2"
    ): CompatibilityScore {
        val venusScore = calculateVenusCompatibility(chart1, chart2, person1Name, person2Name)
        val moonScore = calculateMoonCompatibility(chart1, chart2, person1Name, person2Name)
        val junoScore = calculateJunoCompatibility(chart1, chart2, person1Name, person2Name)
        val ascDescScore = calculateAscDescCompatibility(chart1, chart2)
        val fifthHouseScore = calculateFifthHouseCompatibility(chart1, chart2)
        val businessScore = calculateBusinessCompatibility(chart1, chart2)
        val trustScore = calculateTrustCompatibility(chart1, chart2)
        val redFlags = calculateRedFlags(chart1, chart2)
        val compositeInsights = compositeChart?.let { generateCompositeInsights(it) }

        val overall = (venusScore.first + moonScore.first + junoScore.first +
                      ascDescScore.first + fifthHouseScore.first) / 5

        return CompatibilityScore(
            venusScore = venusScore.first,
            moonScore = moonScore.first,
            junoScore = junoScore.first,
            ascDescScore = ascDescScore.first,
            fifthHouseScore = fifthHouseScore.first,
            businessScore = businessScore.first,
            trustScore = trustScore.first,
            overallScore = overall,
            venusDescription = venusScore.second.first,
            moonDescription = moonScore.second.first,
            junoDescription = junoScore.second.first,
            ascDescDescription = ascDescScore.second.first,
            fifthHouseDescription = fifthHouseScore.second.first,
            businessDescription = businessScore.second.first,
            trustDescription = trustScore.second.first,
            venusDetails = venusScore.second.second,
            moonDetails = moonScore.second.second,
            junoDetails = junoScore.second.second,
            ascDescDetails = ascDescScore.second.second,
            fifthHouseDetails = fifthHouseScore.second.second,
            businessDetails = businessScore.second.second,
            trustDetails = trustScore.second.second,
            redFlags = redFlags,
            compositeInsights = compositeInsights
        )
    }

    /**
     * Generate insights from composite chart
     */
    private fun generateCompositeInsights(composite: CompositeChartService.CompositeChartData): String {
        val insights = mutableListOf<String>()

        // Composite Sun insights
        val compositeSun = composite.compositePlanets.find { it.name.equals("sun", ignoreCase = true) }
        if (compositeSun != null) {
            insights.add("**Composite Sun in ${compositeSun.sign}**: The relationship's core identity is ${getCompositeSunDescription(compositeSun.sign)}. This is what gives the relationship meaning and purpose.")
        }

        // Composite Moon insights
        val compositeMoon = composite.compositePlanets.find { it.name.equals("moon", ignoreCase = true) }
        if (compositeMoon != null) {
            insights.add("**Composite Moon in ${compositeMoon.sign}**: Emotionally, you create ${getCompositeMoonDescription(compositeMoon.sign)} together. This is how you nurture the relationship.")
        }

        // Composite Venus insights
        val compositeVenus = composite.compositePlanets.find { it.name.equals("venus", ignoreCase = true) }
        if (compositeVenus != null) {
            insights.add("**Composite Venus in ${compositeVenus.sign}**: You express affection ${getCompositeVenusDescription(compositeVenus.sign)}. This is what brings harmony and pleasure to the relationship.")
        }

        // Meeting info if available
        if (composite.meetingDateTime != null && composite.meetingPlace != null) {
            insights.add("**Meeting Chart**: You met on ${composite.meetingDateTime} at ${composite.meetingPlace}. This moment in time colors the relationship's energy and potential.")
        }

        return insights.joinToString("\n\n")
    }

    private fun getCompositeSunDescription(sign: String): String {
        return when (sign.lowercase()) {
            "aries" -> "bold, pioneering, and action-oriented. You're here to be courageous together"
            "taurus" -> "grounded, stable, and pleasure-seeking. You're here to build something lasting"
            "gemini" -> "communicative, curious, and adaptable. You're here to learn and explore together"
            "cancer" -> "nurturing, protective, and emotionally deep. You're here to create emotional security"
            "leo" -> "creative, expressive, and generous. You're here to shine and celebrate life together"
            "virgo" -> "practical, helpful, and perfecting. You're here to serve and improve together"
            "libra" -> "balanced, harmonious, and partnership-focused. You're here to create beauty and fairness"
            "scorpio" -> "intense, transformative, and deeply bonding. You're here to transform each other"
            "sagittarius" -> "adventurous, philosophical, and growth-oriented. You're here to expand horizons"
            "capricorn" -> "ambitious, responsible, and goal-driven. You're here to achieve and build legacy"
            "aquarius" -> "innovative, independent, and humanitarian. You're here to break new ground"
            "pisces" -> "compassionate, spiritual, and transcendent. You're here to merge and heal"
            else -> "seeking its unique expression"
        }
    }

    private fun getCompositeMoonDescription(sign: String): String {
        return when (sign.lowercase()) {
            "aries" -> "an energetic, spontaneous emotional atmosphere. You need excitement and independence"
            "taurus" -> "a stable, comfortable emotional foundation. You need consistency and physical affection"
            "gemini" -> "a light, communicative emotional connection. You need mental stimulation and variety"
            "cancer" -> "a deeply nurturing, protective emotional bond. You need emotional security and care"
            "leo" -> "a warm, generous emotional climate. You need appreciation and creative expression"
            "virgo" -> "a practical, supportive emotional environment. You need to be useful to each other"
            "libra" -> "a harmonious, balanced emotional space. You need fairness and aesthetic beauty"
            "scorpio" -> "an intense, deeply intimate emotional connection. You need complete emotional honesty"
            "sagittarius" -> "an optimistic, freedom-loving emotional bond. You need space and shared adventures"
            "capricorn" -> "a mature, responsible emotional foundation. You need respect and shared goals"
            "aquarius" -> "a friendly, independent emotional connection. You need freedom and intellectual bond"
            "pisces" -> "a compassionate, boundaryless emotional merging. You need spiritual connection"
            else -> "a unique emotional atmosphere"
        }
    }

    private fun getCompositeVenusDescription(sign: String): String {
        return when (sign.lowercase()) {
            "aries" -> "with passion, directness, and spontaneity. Love is exciting and bold"
            "taurus" -> "with sensuality, loyalty, and tangible gestures. Love is stable and physical"
            "gemini" -> "with words, wit, and mental connection. Love is playful and communicative"
            "cancer" -> "with nurturing, care, and emotional depth. Love is protective and tender"
            "leo" -> "with warmth, generosity, and grand gestures. Love is dramatic and heartfelt"
            "virgo" -> "with practical acts of service and attention to detail. Love is helpful and devoted"
            "libra" -> "with grace, balance, and romantic idealism. Love is harmonious and beautiful"
            "scorpio" -> "with intensity, depth, and passionate commitment. Love is all-consuming and transformative"
            "sagittarius" -> "with adventure, honesty, and philosophical connection. Love is free and inspiring"
            "capricorn" -> "with commitment, respect, and building together. Love is serious and enduring"
            "aquarius" -> "with friendship, uniqueness, and independence. Love is unconventional and liberating"
            "pisces" -> "with compassion, romance, and spiritual union. Love is boundless and dreamy"
            else -> "in your own unique way"
        }
    }

    private fun calculateVenusCompatibility(
        chart1: NatalChartData,
        chart2: NatalChartData,
        person1Name: String,
        person2Name: String
    ): Pair<Int, Pair<String, String>> {
        // Use new modular VenusCompatibility service with balanced interpretations
        return VenusCompatibility.calculateVenusCompatibility(chart1, chart2, person1Name, person2Name)
    }

    private fun calculateMoonCompatibility(
        chart1: NatalChartData,
        chart2: NatalChartData,
        person1Name: String,
        person2Name: String
    ): Pair<Int, Pair<String, String>> {
        // Use new modular MoonCompatibility service with balanced interpretations
        return MoonCompatibility.calculateMoonCompatibility(chart1, chart2, person1Name, person2Name)
    }

    private fun calculateJunoCompatibility(
        chart1: NatalChartData,
        chart2: NatalChartData,
        person1Name: String,
        person2Name: String
    ): Pair<Int, Pair<String, String>> {
        // Use new modular JunoCompatibility service with balanced interpretations
        return JunoCompatibility.calculateJunoCompatibility(chart1, chart2, person1Name, person2Name)
    }

    private fun getMarriageValue(element: String): String {
        return when (element) {
            "Fire" -> "passion, adventure, and maintaining excitement and independence within commitment"
            "Earth" -> "stability, security, building wealth together, and creating tangible life structures"
            "Air" -> "intellectual partnership, personal freedom, communication, and maintaining individual identity"
            "Water" -> "deep emotional bonding, family, intuitive connection, and emotional security"
            else -> "balance and understanding"
        }
    }

    private fun getJunoElementDescription(element1: String, element2: String): String {
        return when {
            element1 == element2 -> "Strong alignment in marriage and commitment values"
            (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") -> "Dynamic, growth-oriented partnership potential"
            (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") -> "Stable, nurturing long-term partnership"
            (element1 == "Fire" && element2 == "Water") || (element1 == "Water" && element2 == "Fire") -> "Requires balancing passion and emotional needs"
            (element1 == "Earth" && element2 == "Air") || (element1 == "Air" && element2 == "Earth") -> "Balancing stability needs with freedom needs"
            (element1 == "Fire" && element2 == "Earth") || (element1 == "Earth" && element2 == "Fire") -> "Adventure and security - different but potentially balanced"
            else -> "Different partnership styles requiring communication"
        }
    }

    private fun calculateAscDescCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        // Use new modular AscDescCompatibility service with balanced interpretations
        return AscDescCompatibility.calculateAscDescCompatibility(chart1, chart2)
    }

    private fun calculateFifthHouseCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        // Use new modular FifthHouseCompatibility service with balanced interpretations
        return FifthHouseCompatibility.calculateFifthHouseCompatibility(chart1, chart2)
    }

    private fun getAspectBetween(lon1: Double, lon2: Double): String? {
        val diff = abs((lon1 - lon2 + 180) % 360 - 180)

        return when {
            diff <= 6 -> "Conjunction"  // Tightened from 8°
            abs(diff - 60) <= 4 -> "Sextile"  // Tightened from 6°
            abs(diff - 90) <= 5 -> "Square"  // Tightened from 7°
            abs(diff - 120) <= 6 -> "Trine"  // Tightened from 8°
            abs(diff - 180) <= 6 -> "Opposition"  // Tightened from 8°
            else -> null
        }
    }

    private fun calculateElementCompatibility(sign1: String, sign2: String): Int {
        val element1 = getElement(sign1)
        val element2 = getElement(sign2)

        return when {
            element1 == element2 -> 70 // Same element - good but not amazing
            (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") -> 65 // Compatible elements
            (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") -> 65 // Compatible elements
            (element1 == "Fire" && element2 == "Water") || (element1 == "Water" && element2 == "Fire") -> 38 // Incompatible - steam/evaporation
            (element1 == "Earth" && element2 == "Air") || (element1 == "Air" && element2 == "Earth") -> 42 // Incompatible - air vs grounded
            (element1 == "Fire" && element2 == "Earth") || (element1 == "Earth" && element2 == "Fire") -> 45 // Challenging - reckless vs cautious
            else -> 50
        }
    }

    private fun getElement(sign: String): String {
        return when (sign.lowercase()) {
            "aries", "leo", "sagittarius" -> "Fire"
            "taurus", "virgo", "capricorn" -> "Earth"
            "gemini", "libra", "aquarius" -> "Air"
            "cancer", "scorpio", "pisces" -> "Water"
            else -> "Unknown"
        }
    }

    private fun getElementDescription(sign1: String, sign2: String): String {
        val element1 = getElement(sign1)
        val element2 = getElement(sign2)

        return when {
            element1 == element2 -> "strong"
            (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") -> "excellent"
            (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") -> "excellent"
            (element1 == "Fire" && element2 == "Earth") || (element1 == "Earth" && element2 == "Fire") -> "challenging"
            (element1 == "Air" && element2 == "Water") || (element1 == "Water" && element2 == "Air") -> "challenging"
            else -> "moderate"
        }
    }

    private fun getElementNeed(element: String): String {
        return when (element) {
            "Fire" -> "passion, excitement, and spontaneous adventure in love"
            "Earth" -> "stability, sensuality, and tangible expressions of affection"
            "Air" -> "intellectual connection, communication, and social engagement"
            "Water" -> "emotional depth, intuitive understanding, and nurturing care"
            else -> "connection"
        }
    }

    private fun getElementEmotionalNeed(element: String): String {
        return when (element) {
            "Fire" -> "enthusiasm, independence, and space to process emotions through action"
            "Earth" -> "stability, practical support, and time to process feelings slowly"
            "Air" -> "mental space, verbal processing, and logical understanding of emotions"
            "Water" -> "deep emotional intimacy, intuitive connection, and safe space for vulnerability"
            else -> "understanding"
        }
    }

    private fun getPartnershipNeed(element: String): String {
        return when (element) {
            "Fire" -> "freedom, passion, and an adventurous partner who keeps things exciting"
            "Earth" -> "stability, loyalty, and a reliable partner who builds security together"
            "Air" -> "mental stimulation, communication, and a partner who gives space and independence"
            "Water" -> "emotional intimacy, deep bonding, and a partner who prioritizes the relationship"
            else -> "balance"
        }
    }

    private fun calculateBusinessCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        // Use new modular BusinessCompatibility service with balanced interpretations
        return BusinessCompatibility.calculateBusinessCompatibility(chart1, chart2)
    }

    private fun calculateTrustCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        // Use new modular TrustCompatibility service with balanced interpretations
        return TrustCompatibility.calculateTrustCompatibility(chart1, chart2)
    }

    private fun calculateRedFlags(chart1: NatalChartData, chart2: NatalChartData): List<String> {
        // Use new comprehensive RedFlagsInterpretation service
        return RedFlagsInterpretation.calculateRedFlags(chart1, chart2)
    }
}
