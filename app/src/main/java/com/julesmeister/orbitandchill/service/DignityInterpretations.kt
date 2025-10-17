package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.service.dignity.*

/**
 * Aggregates dignity interpretations from individual planet files
 */
object DignityInterpretations {
    fun getInterpretation(planet: String, dignityType: DignityType): DignityInterpretation? {
        val dignities = when (planet.lowercase()) {
            "sun" -> SunDignities.interpretations
            "moon" -> MoonDignities.interpretations
            "mercury" -> MercuryDignities.interpretations
            "venus" -> VenusDignities.interpretations
            "mars" -> MarsDignities.interpretations
            "jupiter" -> JupiterDignities.interpretations
            "saturn" -> SaturnDignities.interpretations
            "uranus" -> UranusDignities.interpretations
            "neptune" -> NeptuneDignities.interpretations
            "pluto" -> PlutoDignities.interpretations
            else -> return null
        }
        return dignities[dignityType]
    }
}
