package com.julesmeister.orbitandchill.ui.components.career

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.CareerService
import com.julesmeister.orbitandchill.ui.utils.ScreenSpacing

/**
 * Main Career tab content.
 * Shows comprehensive career analysis including:
 * - Earth Triangle analysis (Houses 2, 6, 10)
 * - Career Ruler interpretation
 * - Elemental balance
 * - Career path recommendations with progress bars
 * - Work environment preferences
 * - Work style analysis
 * - Strengths, challenges, and action steps
 */
@Composable
fun CareerContent(
    person: Person,
    chartData: NatalChartData
) {
    val careerResult = remember(person.id, chartData) {
        CareerService.analyzeCareer(chartData)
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
            dominantElement = careerResult.elementalBalance.dominantElement,
            careerRuler = careerResult.careerRuler.modernRuler,
            house10Sign = careerResult.house10.sign,
            summary = careerResult.careerSummary
        )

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

        // Elemental Balance
        ElementalBalanceCard(
            elementalBalance = careerResult.elementalBalance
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
