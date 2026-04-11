package com.julesmeister.orbitandchill.ui.components.career

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.career.CareerResult
import com.julesmeister.orbitandchill.service.career.CareerService
import com.julesmeister.orbitandchill.ui.utils.ScreenSpacing

/**
 * Main Career tab content.
 * Orchestrates the career analysis display by delegating to:
 * - CareerImportanceLogic: Importance calculation and ranker
 * - CareerDynamicContent: Dynamic card rendering based on importance
 *
 * Shows comprehensive career analysis ordered by importance:
 * - CRITICAL: Stelliums (planetary concentrations)
 * - MAJOR: Career Ruler, Elemental Balance, Earth Triangle
 * - SUPPORTING: 11th House, Saturn, Moon, Jupiter, Part of Fortune
 * - CONTEXTUAL: Timing, Work Style, Environment, Career Paths
 * - Summary: Strengths, Challenges, Action Steps
 */
@Composable
fun CareerContent(
    person: Person,
    chartData: NatalChartData
) {
    val careerResult = remember(person.id, chartData) {
        CareerService.analyzeCareer(chartData, person)
    }

    // State for expanded career paths screen
    var showExpandedCareerPaths by remember { mutableStateOf(false) }

    // Calculate importance to determine display order
    val factors = remember(careerResult) {
        calculateFactorImportance(careerResult)
    }

    if (showExpandedCareerPaths) {
        // Full screen career paths list
        Box(modifier = Modifier.fillMaxSize()) {
            CareerPathsExpandedScreen(
                careerPaths = careerResult.topCareerPaths,
                onNavigateBack = { showExpandedCareerPaths = false }
            )
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = ScreenSpacing.horizontal()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            // Career Overview Card (always first - summary)
            CareerOverviewCard(
                dominantElement = careerResult.elementalProfile.dominantElement,
                careerRuler = careerResult.careerRuler.modernRuler,
                house10Sign = careerResult.house10.sign,
                summary = careerResult.careerSummary
            )

            // Career Factor Importance Ranker
            CareerImportanceRanker(careerResult = careerResult)

            // Dynamically render cards based on calculated importance
            DynamicCareerCards(careerResult = careerResult, factors = factors)

            // Top Career Paths - ranked with matching factors
            CareerPathsCard(
                careerPaths = careerResult.topCareerPaths,
                onViewAllClick = { showExpandedCareerPaths = true }
            )

            // Strengths & Challenges (always near end)
            StrengthsAndChallengesCard(
                strengths = careerResult.strengths,
                challenges = careerResult.challenges
            )

            // Action Steps (always last)
            ActionStepsCard(
                actionSteps = careerResult.actionSteps
            )

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
