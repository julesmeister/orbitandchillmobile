package com.julesmeister.orbitandchill.ui.components.dignity

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.CelestialPointSignInterpretationService
import com.julesmeister.orbitandchill.service.DignityInterpretation
import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.SignInterpretationService
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Unified content function for all planet placements.
 * Handles both dignified (with dignity interpretations) and neutral placements.
 */
@Composable
fun PlacementContent(
    planet: PlanetPosition,
    dignity: DignityType?,
    interpretation: DignityInterpretation?,
    traits: List<String>,
    rulesHouses: List<Int>,
    houses: List<HousePosition>,
    sunLongitude: Double? = null,
    visible: Boolean
) {
    var currentDelay = 0

    // SECTION 1: Main Interpretation (Dignity or Sign)
    if (interpretation != null) {
        // Has dignity interpretation (Domicile, Exaltation, Detriment, Fall)
        val isStrongDignity = dignity == DignityType.DOMICILE || dignity == DignityType.EXALTATION

        OverviewBubble(interpretation.overview, visible)
        currentDelay = 100

        if (isStrongDignity) {
            StrengthsBubble(interpretation.strengths, visible)
            currentDelay = 200
            interpretation.howToUse?.let {
                HowToUseBubble(it, visible)
                currentDelay = 300
            }
        } else {
            ChallengesBubble(interpretation.challenges ?: emptyList(), visible)
            currentDelay = 200
            interpretation.howToWorkAround?.let {
                HowToWorkAroundBubble(it, visible)
                currentDelay = 300
            }
            PotentialStrengthsBubble(interpretation.strengths, visible)
            currentDelay = 400
        }

        ExamplesBubble(interpretation.examples ?: emptyList(), delay = currentDelay, visible)
        currentDelay += 100
    } else {
        // No dignity - show sign interpretation
        val isAscendant = planet.name.uppercase() == "ASCENDANT" || planet.name.uppercase() == "AC"
        val isCelestialPoint = CelestialPointSignInterpretationService.isCelestialPoint(planet.name)

        val signInterpretation = when {
            isAscendant -> {
                com.julesmeister.orbitandchill.service.RisingSignInterpretationService.getRisingSignInterpretation(planet.sign.lowercase())
            }
            isCelestialPoint -> {
                CelestialPointSignInterpretationService.getInterpretation(
                    planet.name.lowercase(),
                    planet.sign.lowercase()
                )
            }
            else -> {
                SignInterpretationService.getInterpretation(
                    planet.name.lowercase(),
                    planet.sign.lowercase()
                )
            }
        }
        val hasInterpretation = !signInterpretation.startsWith("Interpretation not available") &&
                               !signInterpretation.contains("coming soon")

        SignInterpretationBubble(
            planet.name.capitalizedFirst(),
            planet.sign.capitalizedFirst(),
            planet.longitude,
            planet.house,
            signInterpretation,
            hasInterpretation,
            visible
        )
        currentDelay = 100
    }

    // SECTION 2: Degree Position (universal)
    DegreePositionBubble(
        degreeInSign = (planet.longitude % 30).toInt(),
        sign = planet.sign,
        delay = currentDelay,
        straightEdgeOnLeft = true,
        visible
    )
    currentDelay += 100

    // SECTION 3: House Placement (universal)
    HousePlacementBubble(
        planet.name,
        planet.house,
        delay = currentDelay,
        straightEdgeOnLeft = false,
        visible
    )
    currentDelay += 100

    // SECTION 4: Personality Traits (universal)
    PersonalityTraitsBubble(
        traits,
        delay = currentDelay,
        straightEdgeOnLeft = true,
        visible,
        isDignified = interpretation != null
    )
    currentDelay += 100

    // SECTION 4.5: Vedic Moon Health (Moon only)
    if (planet.name.lowercase() == "moon" && planet.house in 1..12) {
        VedicMoonHealthBubble(
            house = planet.house,
            delay = currentDelay,
            straightEdgeOnLeft = false,
            dialogVisible = visible
        )
        currentDelay += 100
    }

    // SECTION 4.6: Birth Moon Phase (Moon only)
    if (planet.name.lowercase() == "moon" && sunLongitude != null) {
        BirthMoonPhaseBubble(
            sunLongitude = sunLongitude,
            moonLongitude = planet.longitude,
            delay = currentDelay,
            straightEdgeOnLeft = true,
            dialogVisible = visible
        )
        currentDelay += 100
    }

    // SECTION 5: House Rulership (universal)
    HouseRulershipBubble(
        planet.name,
        rulesHouses,
        houses,
        delay = currentDelay,
        straightEdgeOnLeft = false,
        visible
    )

    Spacer(modifier = Modifier.height(16.dp))
}
