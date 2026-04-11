package com.julesmeister.orbitandchill.ui.components.career

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.career.CareerResult
import com.julesmeister.orbitandchill.service.career.CareerService
import com.julesmeister.orbitandchill.ui.components.career.ImportanceLevel
import com.julesmeister.orbitandchill.ui.utils.ScreenSpacing

/**
 * Career factor importance ranking - determines visual priority
 */
private data class CareerFactor(
    val name: String,
    val importance: Float, // 0.0 to 1.0
    val hasStellium: Boolean = false,
    val category: FactorCategory
)

private enum class FactorCategory {
    CRITICAL, MAJOR, SUPPORTING, CONTEXTUAL
}

@Composable
private fun CareerImportanceRanker(careerResult: CareerResult) {
    val factors = remember(careerResult) {
        calculateFactorImportance(careerResult)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Career Factor Importance",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "What matters most in your chart",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Critical factors (stelliums, 10th house emphasis)
            factors.filter { it.category == FactorCategory.CRITICAL }.forEach { factor ->
                ImportanceBar(factor, MaterialTheme.colorScheme.error)
            }

            // Major factors (career ruler, dominant element)
            factors.filter { it.category == FactorCategory.MAJOR }.forEach { factor ->
                ImportanceBar(factor, MaterialTheme.colorScheme.primary)
            }

            // Supporting factors
            factors.filter { it.category == FactorCategory.SUPPORTING }.forEach { factor ->
                ImportanceBar(factor, MaterialTheme.colorScheme.secondary)
            }

            // Contextual factors
            if (factors.any { it.category == FactorCategory.CONTEXTUAL }) {
                Text(
                    text = "Also consider: ${factors.filter { it.category == FactorCategory.CONTEXTUAL }.joinToString(", ") { it.name }}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        }
    }
}

@Composable
private fun ImportanceBar(factor: CareerFactor, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Factor name with stellium indicator
        Text(
            text = if (factor.hasStellium) "★ ${factor.name}" else factor.name,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (factor.hasStellium) FontWeight.Bold else FontWeight.Normal,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.width(140.dp)
        )

        // Progress bar
        LinearProgressIndicator(
            progress = { factor.importance },
            modifier = Modifier
                .weight(1f)
                .height(8.dp),
            color = color,
            trackColor = color.copy(alpha = 0.2f),
            drawStopIndicator = {}
        )

        // Percentage
        Text(
            text = "${(factor.importance * 100).toInt()}%",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium,
            color = color,
            modifier = Modifier.width(40.dp)
        )
    }
}

private fun calculateFactorImportance(careerResult: CareerResult): List<CareerFactor> {
    val factors = mutableListOf<CareerFactor>()

    // CRITICAL: Stelliums in career houses
    careerResult.planetaryClusters.forEach { cluster ->
        val houseImportance = when (cluster.house) {
            10 -> 0.95f
            2, 6, 11 -> 0.85f
            else -> 0.6f
        }
        factors.add(CareerFactor(
            name = "${cluster.planets.size} planets in ${cluster.house}${getOrdinalSuffix(cluster.house)} house",
            importance = houseImportance * (1 + cluster.planets.size * 0.1f),
            hasStellium = true,
            category = FactorCategory.CRITICAL
        ))
    }

    // CRITICAL: 10th house strength
    val house10PlanetCount = careerResult.house10.planetsInHouse.size
    if (house10PlanetCount > 0) {
        factors.add(CareerFactor(
            name = "10th House planets (${house10PlanetCount})",
            importance = 0.9f,
            hasStellium = house10PlanetCount >= 3,
            category = FactorCategory.CRITICAL
        ))
    }

    // MAJOR: Career Ruler
    factors.add(CareerFactor(
        name = "Career Ruler (${careerResult.careerRuler.modernRuler})",
        importance = 0.75f + (careerResult.careerRuler.influenceScore * 0.2f),
        category = FactorCategory.MAJOR
    ))

    // MAJOR: Dominant Element
    val maxElement = maxOf(
        careerResult.elementalProfile.fire,
        careerResult.elementalProfile.earth,
        careerResult.elementalProfile.air,
        careerResult.elementalProfile.water
    )
    factors.add(CareerFactor(
        name = "${careerResult.elementalProfile.dominantElement} Element",
        importance = 0.6f + (maxElement * 0.3f),
        category = FactorCategory.MAJOR
    ))

    // SUPPORTING: Saturn Mastery
    factors.add(CareerFactor(
        name = "Saturn Mastery Pattern",
        importance = 0.55f,
        category = FactorCategory.SUPPORTING
    ))

    // SUPPORTING: Moon Career Needs
    factors.add(CareerFactor(
        name = "Moon Career Needs",
        importance = 0.5f,
        category = FactorCategory.SUPPORTING
    ))

    // SUPPORTING: 11th House Network
    factors.add(CareerFactor(
        name = "11th House Network",
        importance = 0.45f + (careerResult.house11.planetsInHouse.size * 0.05f),
        category = FactorCategory.SUPPORTING
    ))

    // SUPPORTING: Jupiter Career Expansion
    val jupiterImportance = if (careerResult.jupiterCareer.isCareerRuler) 0.7f else 0.45f
    factors.add(CareerFactor(
        name = if (careerResult.jupiterCareer.isCareerRuler) "Jupiter (Career Ruler)" else "Jupiter Expansion",
        importance = jupiterImportance,
        category = if (careerResult.jupiterCareer.isCareerRuler) FactorCategory.MAJOR else FactorCategory.SUPPORTING
    ))

    // SUPPORTING: Part of Fortune
    factors.add(CareerFactor(
        name = "Part of Fortune",
        importance = 0.4f,
        category = FactorCategory.SUPPORTING
    ))

    // CONTEXTUAL: Timing
    if (careerResult.timingLayer.activeCareerTransits.isNotEmpty()) {
        factors.add(CareerFactor(
            name = "Current Transits",
            importance = 0.35f,
            category = FactorCategory.CONTEXTUAL
        ))
    }

    // CONTEXTUAL: Work Style
    factors.add(CareerFactor(
        name = "Work Style",
        importance = 0.3f,
        category = FactorCategory.CONTEXTUAL
    ))

    return factors.sortedByDescending { it.importance }
}

private fun getOrdinalSuffix(number: Int): String {
    return when (number) {
        1 -> "st"
        2 -> "nd"
        3 -> "rd"
        else -> "th"
    }
}

/**
 * Main Career tab content.
 * Shows comprehensive career analysis including:
 * - Earth Triangle analysis (Houses 2, 6, 10)
 * - 11th House: Goals, audience, and platform potential
 * - Career Ruler interpretation
 * - Elemental balance
 * - Career path recommendations with progress bars
 * - Work environment preferences
 * - Work style analysis
 * - Timing Layer: Saturn Return, Jupiter Return, transit windows
 * - Moon Career: Emotional security at work
 * - Saturn Analysis: Career obstacle and mastery zone
 * - Part of Fortune: Fortune area in career
 * - Strengths, challenges, and action steps
 */
@Composable
fun CareerContent(
    person: Person,
    chartData: NatalChartData
) {
    val careerResult = remember(person.id, chartData) {
        CareerService.analyzeCareer(chartData, person)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenSpacing.horizontal()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        // Career Overview Card
        CareerOverviewCard(
            dominantElement = careerResult.elementalProfile.dominantElement,
            careerRuler = careerResult.careerRuler.modernRuler,
            house10Sign = careerResult.house10.sign,
            summary = careerResult.careerSummary
        )

        // Career Factor Importance Ranker
        CareerImportanceRanker(careerResult = careerResult)

        // Earth Triangle - The Power Trio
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

        // NEW: 11th House - Goals, Audience, Platform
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

        // Career Ruler
        CareerRulerCard(
            rulerPlanet = careerResult.careerRuler.rulerPlanet,
            modernRuler = careerResult.careerRuler.modernRuler,
            rulerSign = careerResult.careerRuler.rulerSign,
            rulerHouse = careerResult.careerRuler.rulerHouse,
            rulerElement = careerResult.careerRuler.rulerElement,
            interpretation = careerResult.careerRuler.interpretation,
            influenceScore = careerResult.careerRuler.influenceScore
        )

        // NEW: Timing Layer - Saturn Return, Jupiter Return, Transit Windows
        TimingLayerCard(
            saturnReturn = careerResult.timingLayer.saturnReturnStatus,
            jupiterReturn = careerResult.timingLayer.jupiterReturnStatus,
            activeTransits = careerResult.timingLayer.activeCareerTransits,
            nextWindow = careerResult.timingLayer.nextOpportunityWindow,
            timingSummary = careerResult.timingLayer.timingSummary
        )

        // NEW: Moon Career - Emotional Security at Work
        MoonCareerCard(
            moonSign = careerResult.moonCareer.moonSign,
            moonHouse = careerResult.moonCareer.moonHouse,
            moonElement = careerResult.moonCareer.moonElement,
            emotionalNeeds = careerResult.moonCareer.emotionalNeedsAtWork,
            burnoutRisks = careerResult.moonCareer.burnoutRiskFactors,
            idealAtmosphere = careerResult.moonCareer.idealWorkAtmosphere
        )

        // NEW: Saturn Analysis - Career Obstacle and Mastery Zone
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

        // NEW: Jupiter Career Expansion (Tier 2 or Tier 1 if MC ruler)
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

        // NEW: Part of Fortune Career
        PartOfFortuneCareerCard(
            house = careerResult.partOfFortuneCareer.house,
            sign = careerResult.partOfFortuneCareer.sign,
            interpretation = careerResult.partOfFortuneCareer.interpretation,
            fortuneArea = careerResult.partOfFortuneCareer.fortuneArea
        )

        // Elemental Balance
        ElementalBalanceCard(
            elementalProfile = careerResult.elementalProfile
        )

        // Stellium cards (if any)
        careerResult.planetaryClusters.forEach { cluster ->
            StelliumCard(
                planets = cluster.planets,
                house = cluster.house,
                description = cluster.description,
                careerImpact = cluster.careerImpact
            )
        }

        // Work Style Analysis
        WorkStyleCard(
            primaryStyle = careerResult.workStyleAnalysis.primaryStyle,
            secondaryStyle = careerResult.workStyleAnalysis.secondaryStyle,
            description = careerResult.workStyleAnalysis.description,
            idealRoles = careerResult.workStyleAnalysis.idealRoles
        )

        // Work Environment Preferences
        WorkEnvironmentCard(
            environment = careerResult.workEnvironmentScore
        )

        // Career Paths
        CareerPathsCard(
            careerPaths = careerResult.topCareerPaths
        )

        // Strengths & Challenges
        StrengthsAndChallengesCard(
            strengths = careerResult.strengths,
            challenges = careerResult.challenges
        )

        // Action Steps
        ActionStepsCard(
            actionSteps = careerResult.actionSteps
        )

        Spacer(modifier = Modifier.height(8.dp))
    }
}
