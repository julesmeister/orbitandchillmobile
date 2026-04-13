package com.julesmeister.orbitandchill.ui.components.career

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.career.CareerConstants
import com.julesmeister.orbitandchill.service.career.CareerResult

/**
 * Dynamically renders career cards based on calculated importance.
 * Cards are grouped by category but ordered by their importance scores.
 */
@Composable
internal fun DynamicCareerCards(
    careerResult: CareerResult,
    factors: List<CareerFactor>
) {
    var lastCategory: FactorCategory? = null

    factors.forEach { factor ->
        // Show category header when category changes
        if (factor.category != lastCategory) {
            CategoryHeader(category = factor.category)
            lastCategory = factor.category
        }

        // Render the appropriate card based on factor name
        when {
            factor.name.contains("planets in") && factor.hasStellium -> {
                // Find and render the matching stellium
                val houseNumber = factor.name.substringAfter("in ").substringBefore("th").toIntOrNull()
                    ?: factor.name.substringAfter("in ").substringBefore("st").toIntOrNull()
                    ?: factor.name.substringAfter("in ").substringBefore("nd").toIntOrNull()
                    ?: factor.name.substringAfter("in ").substringBefore("rd").toIntOrNull()
                val cluster = careerResult.planetaryClusters.find { it.house == houseNumber }
                cluster?.let {
                    // Calculate careers based on planets in this stellium
                    val careers = calculateStelliumCareers(it.planets)
                    StelliumCard(
                        planets = it.planets,
                        house = it.house,
                        description = it.description,
                        careerImpact = it.careerImpact,
                        careers = careers
                    )
                }
            }
            factor.name.contains("10th House planets") -> {
                // 10th house emphasis shown via Earth Triangle Card
                EarthTriangleCard(
                    house2Sign = careerResult.house2.sign,
                    house2Element = careerResult.house2.signElement,
                    house2Planets = careerResult.house2.planetsInHouse.size,
                    house6Sign = careerResult.house6.sign,
                    house6Element = careerResult.house6.signElement,
                    house6Planets = careerResult.house6.planetsInHouse.size,
                    house10Sign = careerResult.house10.sign,
                    house10Element = careerResult.house10.signElement,
                    house10Planets = careerResult.house10.planetsInHouse.size
                )
            }
            factor.name.contains("Career Ruler") -> {
                CareerRulerCard(
                    rulerPlanet = careerResult.careerRuler.rulerPlanet,
                    modernRuler = careerResult.careerRuler.modernRuler,
                    rulerSign = careerResult.careerRuler.rulerSign,
                    rulerHouse = careerResult.careerRuler.rulerHouse,
                    rulerElement = careerResult.careerRuler.rulerElement,
                    interpretation = careerResult.careerRuler.interpretation,
                    influenceScore = careerResult.careerRuler.influenceScore
                )
            }
            factor.name.contains("Element") -> {
                ElementalBalanceCard(
                    elementalProfile = careerResult.elementalProfile
                )
            }
            factor.name.contains("Saturn") -> {
                SaturnCareerCard(
                    saturnSign = careerResult.saturnAnalysis.saturnSign,
                    saturnHouse = careerResult.saturnAnalysis.saturnHouse,
                    saturnElement = careerResult.saturnAnalysis.saturnElement,
                    earlyObstacle = careerResult.saturnAnalysis.earlyCareerObstacle,
                    masteryZone = careerResult.saturnAnalysis.masteryZone,
                    ageOfMastery = careerResult.saturnAnalysis.ageOfMastery,
                    masteryTrajectory = careerResult.saturnAnalysis.masteryTrajectory,
                    saturnRetrograde = careerResult.saturnAnalysis.saturnRetrograde
                )
            }
            factor.name.contains("Moon") -> {
                MoonCareerCard(
                    moonSign = careerResult.moonCareer.moonSign,
                    moonHouse = careerResult.moonCareer.moonHouse,
                    moonElement = careerResult.moonCareer.moonElement,
                    emotionalNeeds = careerResult.moonCareer.emotionalNeedsAtWork,
                    burnoutRisks = careerResult.moonCareer.burnoutRiskFactors,
                    idealAtmosphere = careerResult.moonCareer.idealWorkAtmosphere
                )
            }
            factor.name.contains("11th House") -> {
                House11Card(
                    sign = careerResult.house11.sign,
                    element = careerResult.house11.element,
                    planets = careerResult.house11.planetsInHouse,
                    rulerPlanet = careerResult.house11.rulerPlanet,
                    audienceAndGoals = careerResult.house11.audienceAndGoals,
                    platformPotential = careerResult.house11.platformPotential,
                    modernRelevance = careerResult.house11.modernCareerRelevance,
                    importance = if (careerResult.house11.planetsInHouse.isNotEmpty()) ImportanceLevel.MAJOR else ImportanceLevel.SUPPORTING
                )
            }
            factor.name.contains("Jupiter") -> {
                JupiterCareerCard(
                    jupiterHouse = careerResult.jupiterCareer.jupiterHouse,
                    jupiterSign = careerResult.jupiterCareer.jupiterSign,
                    isCareerRuler = careerResult.jupiterCareer.isCareerRuler,
                    tier = careerResult.jupiterCareer.tier,
                    houseInterpretation = careerResult.jupiterCareer.houseInterpretation,
                    careerExpansionAreas = careerResult.jupiterCareer.careerExpansionAreas,
                    timingRelevance = careerResult.jupiterCareer.timingRelevance,
                    nextJupiterReturnAge = careerResult.jupiterCareer.jupiterReturnStatus.nextReturnAge,
                    yearsUntilReturn = careerResult.jupiterCareer.jupiterReturnStatus.yearsUntilNext
                )
            }
            factor.name.contains("Part of Fortune") -> {
                PartOfFortuneCareerCard(
                    house = careerResult.partOfFortuneCareer.house,
                    sign = careerResult.partOfFortuneCareer.sign,
                    interpretation = careerResult.partOfFortuneCareer.interpretation,
                    fortuneArea = careerResult.partOfFortuneCareer.fortuneArea
                )
            }
            factor.name.contains("Transits") -> {
                TimingLayerCard(
                    saturnReturn = careerResult.timingLayer.saturnReturnStatus,
                    jupiterReturn = careerResult.timingLayer.jupiterReturnStatus,
                    activeTransits = careerResult.timingLayer.activeCareerTransits,
                    nextWindow = careerResult.timingLayer.nextOpportunityWindow,
                    timingSummary = careerResult.timingLayer.timingSummary
                )
            }
            factor.name.contains("Work Style") -> {
                WorkStyleCard(
                    primaryStyle = careerResult.workStyleAnalysis.primaryStyle,
                    secondaryStyle = careerResult.workStyleAnalysis.secondaryStyle,
                    description = careerResult.workStyleAnalysis.description,
                    idealRoles = careerResult.workStyleAnalysis.idealRoles
                )
            }
            factor.name.contains("Saturn Career Houses") -> {
                SaturnCareerHousesCard(
                    hasSaturnInTenth = careerResult.saturnCareerHouses.hasSaturnInTenth,
                    hasSaturnInSixth = careerResult.saturnCareerHouses.hasSaturnInSixth,
                    saturnTenthAnalysis = careerResult.saturnCareerHouses.saturnTenthAnalysis,
                    saturnSixthAnalysis = careerResult.saturnCareerHouses.saturnSixthAnalysis,
                    isNightChart = careerResult.saturnCareerHouses.isNightChart
                )
            }
            factor.name.contains("Recovery Calling") -> {
                RecoveryCallingCard(
                    hasSaturnNeptuneContact = careerResult.recoveryCalling.hasSaturnNeptuneContact,
                    aspectType = careerResult.recoveryCalling.aspectType,
                    callingLevel = careerResult.recoveryCalling.callingLevel,
                    helpingProfessions = careerResult.recoveryCalling.helpingProfessions,
                    personalRecoveryConnection = careerResult.recoveryCalling.personalRecoveryConnection,
                    isDayChart = careerResult.recoveryCalling.isDayChart
                )
            }
        }
    }
}

@Composable
private fun CategoryHeader(category: FactorCategory) {
    val (title, color) = when (category) {
        FactorCategory.CRITICAL -> "CRITICAL FACTORS" to MaterialTheme.colorScheme.error
        FactorCategory.MAJOR -> "MAJOR FACTORS" to MaterialTheme.colorScheme.primary
        FactorCategory.SUPPORTING -> "SUPPORTING FACTORS" to MaterialTheme.colorScheme.secondary
        FactorCategory.CONTEXTUAL -> "CONTEXTUAL FACTORS" to MaterialTheme.colorScheme.outline
    }

    Column {
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Divider(
                modifier = Modifier.weight(1f),
                color = color.copy(alpha = 0.5f),
                thickness = 1.dp
            )
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Divider(
                modifier = Modifier.weight(1f),
                color = color.copy(alpha = 0.5f),
                thickness = 1.dp
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
    }
}

/**
 * Calculate suitable careers based on planets in a stellium.
 * Aggregates career keywords from PLANET_CAREER_KEYWORDS for all planets.
 */
internal fun calculateStelliumCareers(planets: List<String>): List<String> {
    val careerScores = mutableMapOf<String, Int>()

    planets.forEach { planet ->
        // Capitalize first letter to match keys in PLANET_CAREER_KEYWORDS
        val planetKey = planet.replaceFirstChar { it.uppercase() }
        val careers = CareerConstants.PLANET_CAREER_KEYWORDS[planetKey] ?: emptyList()

        careers.forEach { career ->
            careerScores[career] = (careerScores[career] ?: 0) + 1
        }
    }

    // Sort by frequency (most mentioned careers first), then alphabetically
    return careerScores.entries
        .sortedWith(compareByDescending<Map.Entry<String, Int>> { it.value }.thenBy { it.key })
        .map { it.key }
        .take(8) // Limit to top 8 careers
}
