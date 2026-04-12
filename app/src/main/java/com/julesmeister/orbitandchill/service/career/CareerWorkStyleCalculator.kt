package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import com.julesmeister.orbitandchill.service.PERSONAL_PLANETS

/**
 * Calculates work style and work environment scores.
 * Separated from CareerPathCalculator for better maintainability.
 */
internal object CareerWorkStyleCalculator {

    /**
     * Calculate work environment preferences based on chart factors.
     */
    fun calculateWorkEnvironment(
        house2: HouseCareerAnalysis,
        house6: HouseCareerAnalysis,
        house10: HouseCareerAnalysis,
        careerRuler: CareerRulerAnalysis,
        elementalProfile: CareerElementalProfile
    ): WorkEnvironmentScore {
        val leadership = when {
            elementalProfile.dominantElement == "Fire" -> 0.8f
            careerRuler.modernRuler in PERSONAL_PLANETS.take(3) + "Jupiter" -> 0.75f
            house10.planetsInHouse.any { it.name in PERSONAL_PLANETS.take(3) } -> 0.7f
            else -> 0.5f
        }

        val teamwork = when {
            elementalProfile.dominantElement == "Air" -> 0.8f
            careerRuler.modernRuler in listOf("Venus", "Jupiter", "Moon") -> 0.75f
            else -> 0.5f
        }

        val independence = when {
            careerRuler.modernRuler in listOf("Uranus", "Saturn", "Sun") -> 0.8f
            elementalProfile.dominantElement in listOf("Fire", "Air") -> 0.65f
            else -> 0.5f
        }

        val structure = when {
            elementalProfile.dominantElement == "Earth" -> 0.85f
            careerRuler.modernRuler == "Saturn" -> 0.8f
            house6.planetsInHouse.any { it.name == "Saturn" } -> 0.75f
            else -> 0.5f
        }

        val creativity = when {
            elementalProfile.dominantElement in listOf("Fire", "Water") -> 0.75f
            careerRuler.modernRuler in listOf("Venus", "Neptune", "Sun") -> 0.7f
            house10.planetsInHouse.any { it.name in listOf("Venus", "Neptune") } -> 0.7f
            else -> 0.5f
        }

        val social = when {
            elementalProfile.dominantElement in listOf("Air", "Water") -> 0.75f
            careerRuler.modernRuler in PERSONAL_PLANETS.take(4) -> 0.7f
            else -> 0.5f
        }

        return WorkEnvironmentScore(
            leadershipPotential = leadership.coerceIn(0.0f, 1.0f),
            teamworkOrientation = teamwork.coerceIn(0.0f, 1.0f),
            independenceNeed = independence.coerceIn(0.0f, 1.0f),
            structurePreference = structure.coerceIn(0.0f, 1.0f),
            creativityNeed = creativity.coerceIn(0.0f, 1.0f),
            socialInteraction = social.coerceIn(0.0f, 1.0f)
        )
    }

    /**
     * Analyze work style based on elemental profile and career ruler.
     */
    fun analyzeWorkStyle(
        elementalProfile: CareerElementalProfile,
        careerRuler: CareerRulerAnalysis,
        clusters: List<PlanetaryCluster>
    ): WorkStyleAnalysis {
        val primary = when (elementalProfile.dominantElement) {
            "Fire" -> "Initiator"
            "Earth" -> "Builder"
            "Air" -> "Thinker"
            "Water" -> "Nurturer"
            else -> "Adapter"
        }

        val secondary = when (careerRuler.rulerPlanet) {
            "Sun" -> "Leader"
            "Moon" -> "Supporter"
            "Mercury" -> "Analyst"
            "Venus" -> "Collaborator"
            "Mars" -> "Achiever"
            "Jupiter" -> "Visionary"
            "Saturn" -> "Master"
            "Uranus" -> "Innovator"
            "Neptune" -> "Dreamer"
            "Pluto" -> "Transformer"
            else -> "Specialist"
        }

        // Calculate contributing factors
        val contributingFactors = mutableListOf<String>()

        // Primary factor: Dominant element
        contributingFactors.add("${elementalProfile.dominantElement} element dominant")

        // Secondary factor: Career ruler
        contributingFactors.add("${careerRuler.modernRuler} as career ruler")

        // Additional factor: Ruler's house position
        val rulerHouseMeaning = when (careerRuler.rulerHouse) {
            1 -> "Career ruler in 1st house (self-driven)"
            2 -> "Career ruler in 2nd house (value-focused)"
            3 -> "Career ruler in 3rd house (communication)"
            4 -> "Career ruler in 4th house (nurturing)"
            5 -> "Career ruler in 5th house (creative)"
            6 -> "Career ruler in 6th house (service)"
            7 -> "Career ruler in 7th house (partnership)"
            8 -> "Career ruler in 8th house (transformation)"
            9 -> "Career ruler in 9th house (expansion)"
            10 -> "Career ruler in 10th house (career focus)"
            11 -> "Career ruler in 11th house (community)"
            12 -> "Career ruler in 12th house (behind scenes)"
            else -> "Career ruler in ${careerRuler.rulerHouse}${getOrdinalSuffix(careerRuler.rulerHouse)} house"
        }
        contributingFactors.add(rulerHouseMeaning)

        // Stellium bonus factor (if present)
        clusters.firstOrNull()?.let { cluster ->
            contributingFactors.add("${cluster.planets.size} planets in ${cluster.house}${getOrdinalSuffix(cluster.house)} house concentration")
        }

        return WorkStyleAnalysis(
            primaryStyle = primary,
            secondaryStyle = secondary,
            description = "", // Built by interpreter
            idealRoles = emptyList(), // Built by interpreter
            contributingFactors = contributingFactors.take(4)
        )
    }
}
