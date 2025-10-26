package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.service.composite.*

/**
 * Interpretation service for composite chart placements
 *
 * Composite charts represent the relationship itself as a third entity.
 * These interpretations focus on how the relationship manifests, not individual traits.
 *
 * Modular structure: Each zodiac sign has its own file with planet and house interpretations.
 */
object CompositeInterpretationService {

    /**
     * Get interpretation for a composite planet in a sign
     */
    fun getCompositePlanetSignInterpretation(planet: String, sign: String): String {
        val planetLower = planet.lowercase()
        val signLower = sign.lowercase()

        val interpretation = when (signLower) {
            "aries" -> AriesComposite.planetInAriesInterpretations[planetLower]
            "taurus" -> TaurusComposite.planetInTaurusInterpretations[planetLower]
            "gemini" -> GeminiComposite.planetInGeminiInterpretations[planetLower]
            "cancer" -> CancerComposite.planetInCancerInterpretations[planetLower]
            "leo" -> LeoComposite.planetInLeoInterpretations[planetLower]
            "virgo" -> VirgoComposite.planetInVirgoInterpretations[planetLower]
            "libra" -> LibraComposite.planetInLibraInterpretations[planetLower]
            "scorpio" -> ScorpioComposite.planetInScorpioInterpretations[planetLower]
            "sagittarius" -> SagittariusComposite.planetInSagittariusInterpretations[planetLower]
            "capricorn" -> CapricornComposite.planetInCapricornInterpretations[planetLower]
            "aquarius" -> AquariusComposite.planetInAquariusInterpretations[planetLower]
            "pisces" -> PiscesComposite.planetInPiscesInterpretations[planetLower]
            else -> null
        }

        return interpretation ?: "The composite $planet in $sign describes a unique quality of this relationship."
    }

    /**
     * Get interpretation for a composite sign in a house
     */
    fun getCompositeSignHouseInterpretation(sign: String, house: Int): String {
        val signLower = sign.lowercase()

        val interpretation = when (signLower) {
            "aries" -> AriesComposite.ariesInHouseInterpretations[house]
            "taurus" -> TaurusComposite.taurusInHouseInterpretations[house]
            "gemini" -> GeminiComposite.geminiInHouseInterpretations[house]
            "cancer" -> CancerComposite.cancerInHouseInterpretations[house]
            "leo" -> LeoComposite.leoInHouseInterpretations[house]
            "virgo" -> VirgoComposite.virgoInHouseInterpretations[house]
            "libra" -> LibraComposite.libraInHouseInterpretations[house]
            "scorpio" -> ScorpioComposite.scorpioInHouseInterpretations[house]
            "sagittarius" -> SagittariusComposite.sagittariusInHouseInterpretations[house]
            "capricorn" -> CapricornComposite.capricornInHouseInterpretations[house]
            "aquarius" -> AquariusComposite.aquariusInHouseInterpretations[house]
            "pisces" -> PiscesComposite.piscesInHouseInterpretations[house]
            else -> null
        }

        return interpretation ?: "The composite $sign energy in house $house colors how this relationship experiences this life area."
    }

    /**
     * Get combined interpretation for planet in sign and house
     */
    fun getFullCompositeInterpretation(planet: String, sign: String, house: Int): String {
        val signInterpretation = getCompositePlanetSignInterpretation(planet, sign)
        val houseInterpretation = getCompositeSignHouseInterpretation(sign, house)

        return buildString {
            append(signInterpretation)
            append("\n\n")
            append(houseInterpretation)
        }
    }
}
