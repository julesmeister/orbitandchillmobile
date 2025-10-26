package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.service.suitability.SunInAriesAttributes
import com.julesmeister.orbitandchill.service.suitability.SunInAquariusAttributes
import com.julesmeister.orbitandchill.service.suitability.SunInCancerAttributes
import com.julesmeister.orbitandchill.service.suitability.SunInCapricornAttributes
import com.julesmeister.orbitandchill.service.suitability.SunInGeminiAttributes
import com.julesmeister.orbitandchill.service.suitability.SunInLeoAttributes
import com.julesmeister.orbitandchill.service.suitability.SunInLibraAttributes
import com.julesmeister.orbitandchill.service.suitability.SunInPiscesAttributes
import com.julesmeister.orbitandchill.service.suitability.SunInTaurusAttributes
import com.julesmeister.orbitandchill.service.suitability.SunInVirgoAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInAriesAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInTaurusAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInGeminiAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInCancerAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInLeoAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInVirgoAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInLibraAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInScorpioAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInSagittariusAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInCapricornAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInAquariusAttributes
import com.julesmeister.orbitandchill.service.suitability.MoonInPiscesAttributes

/**
 * Combined Interpretation Service
 *
 * Provides synthesized Planet + Sign + House interpretations with actionable attributes
 * across multiple life areas (career, love, money, health, etc.)
 *
 * This service goes beyond traditional astrology by extracting practical, real-world
 * applications from astrological placements.
 *
 * MODULAR ARCHITECTURE:
 * - Placement data split by planet and sign in placements/ directory
 * - Each file contains all 12 house variations for that planet-sign combo
 * - Keeps files under 300 lines for maintainability
 */
object CombinedInterpretationService {

    /**
     * Get combined attributes for a specific planet placement
     *
     * @param planet Planet name (lowercase: sun, moon, mercury, etc.)
     * @param sign Sign name (lowercase: aries, taurus, etc.)
     * @param house House number (1-12)
     * @return PlacementAttributes with all life area applications, or null if not found
     */
    fun getPlacementAttributes(planet: String, sign: String, house: Int): PlacementAttributes? {
        if (house < 1 || house > 12) return null

        return when (planet.lowercase()) {
            "sun" -> getSunAttributes(sign.lowercase(), house)
            "moon" -> getMoonAttributes(sign.lowercase(), house)
            // Future: "mercury" -> getMercuryAttributes(sign, house)
            else -> null
        }
    }

    /**
     * Get Sun placement attributes - delegates to modular sign-specific files
     * Sun represents: Core identity, ego, life force, father, authority, creativity
     */
    private fun getSunAttributes(sign: String, house: Int): PlacementAttributes? {
        return when (sign) {
            "aries" -> SunInAriesAttributes.getAttributes(house)
            "aquarius" -> SunInAquariusAttributes.getAttributes(house)
            "cancer" -> SunInCancerAttributes.getAttributes(house)
            "capricorn" -> SunInCapricornAttributes.getAttributes(house)
            "gemini" -> SunInGeminiAttributes.getAttributes(house)
            "leo" -> SunInLeoAttributes.getAttributes(house)
            "libra" -> SunInLibraAttributes.getAttributes(house)
            "pisces" -> SunInPiscesAttributes.getAttributes(house)
            "taurus" -> SunInTaurusAttributes.getAttributes(house)
            "virgo" -> SunInVirgoAttributes.getAttributes(house)
            // TODO: Add remaining signs (Scorpio, Sagittarius)
            else -> null
        }
    }

    /**
     * Get Moon placement attributes - delegates to modular sign-specific files
     * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
     */
    private fun getMoonAttributes(sign: String, house: Int): PlacementAttributes? {
        return when (sign) {
            "aries" -> MoonInAriesAttributes.getAttributes(house)
            "taurus" -> MoonInTaurusAttributes.getAttributes(house)
            "gemini" -> MoonInGeminiAttributes.getAttributes(house)
            "cancer" -> MoonInCancerAttributes.getAttributes(house)
            "leo" -> MoonInLeoAttributes.getAttributes(house)
            "virgo" -> MoonInVirgoAttributes.getAttributes(house)
            "libra" -> MoonInLibraAttributes.getAttributes(house)
            "scorpio" -> MoonInScorpioAttributes.getAttributes(house)
            "sagittarius" -> MoonInSagittariusAttributes.getAttributes(house)
            "capricorn" -> MoonInCapricornAttributes.getAttributes(house)
            "aquarius" -> MoonInAquariusAttributes.getAttributes(house)
            "pisces" -> MoonInPiscesAttributes.getAttributes(house)
            else -> null
        }
    }

    /**
     * Get a synthesized summary combining sign and house interpretations
     */
    fun getCombinedSummary(planet: String, sign: String, house: Int): String? {
        val attrs = getPlacementAttributes(planet, sign, house) ?: return null

        return buildString {
            appendLine("🌟 ${attrs.planetName} in ${attrs.signName} in the ${getOrdinal(house)} House")
            appendLine()
            appendLine("${attrs.expressionStyle}")
            appendLine()
            if (attrs.strengths.isNotEmpty()) {
                appendLine("💪 Key Strengths: ${attrs.strengths.take(3).joinToString(", ")}")
            }
            if (attrs.careerFields.isNotEmpty()) {
                appendLine("💼 Career Fit: ${attrs.careerFields.take(3).joinToString(", ")}")
            }
            if (attrs.businessIdeas.isNotEmpty()) {
                appendLine("🚀 Business Ideas: ${attrs.businessIdeas.take(2).joinToString(", ")}")
            }
        }
    }

    private fun getOrdinal(house: Int): String {
        return when (house) {
            1 -> "1st"
            2 -> "2nd"
            3 -> "3rd"
            else -> "${house}th"
        }
    }
}