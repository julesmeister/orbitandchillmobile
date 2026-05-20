package com.julesmeister.orbitandchill.ui.components.love

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.love.LoveService
import com.julesmeister.orbitandchill.ui.components.common.ImportanceLevel
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg
import com.julesmeister.orbitandchill.ui.utils.ScreenSpacing

/**
 * Main Love tab content.
 * Orchestrates the love analysis display by delegating to:
 * - LoveImportanceLogic: Importance calculation and ranker
 * - LoveDynamicContent: Dynamic card rendering based on importance
 *
 * Shows comprehensive love analysis ordered by importance:
 * - CORE: Venus (love style), Mars (desire), Moon (emotional needs)
 * - PARTNERSHIP: 7th House, Descendant
 * - ROMANCE: 5th House
 * - COMPATIBILITY: Love Style, Best Matches
 * - Summary: Strengths, Challenges, Action Steps
 */
@Composable
fun LoveContent(
    person: Person,
    chartData: NatalChartData
) {
    val loveResult = remember(person.id, chartData) {
        LoveService.analyzeLove(chartData, person)
    }

    // Calculate importance to determine display order
    val factors = remember(loveResult) {
        calculateLoveFactorImportance(loveResult)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = ScreenSpacing.horizontal()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))

        // Love Overview Card (always first - summary)
        LoveOverviewCard(
            venusSign = loveResult.venusAnalysis.venusSign,
            marsSign = loveResult.marsAnalysis.marsSign,
            moonSign = loveResult.moonAnalysis.moonSign,
            loveStyle = loveResult.loveStyleProfile.primaryStyle,
            summary = loveResult.loveSummary
        )

        // Ranked Love Qualities - what matters most (like career paths)
        if (loveResult.rankedQualities.isNotEmpty()) {
            RankedLoveQualitiesCard(qualities = loveResult.rankedQualities)
        }

        // Love Factor Importance Summary
        LoveImportanceSummary(factors = factors)

        // Dynamically render cards based on calculated importance
        DynamicLoveCards(loveResult = loveResult, factors = factors)

        // Strengths & Challenges (always near end)
        LoveStrengthsChallengesCard(
            strengths = loveResult.strengths,
            challenges = loveResult.challenges
        )

        // Action Steps (always last)
        LoveActionStepsCard(
            actionSteps = loveResult.actionSteps
        )

        Spacer(modifier = Modifier.height(8.dp))
    }
}

/**
 * Shows a summary of the most important factors
 */
@Composable
private fun LoveImportanceSummary(
    factors: List<LoveFactor>
) {
    val loveColor = getLoveColor()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = OrbitCardBg
        ),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "Key Factors in Your Love Life",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = loveColor
            )

            factors.take(4).forEach { factor ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val importanceColor = when (factor.importance) {
                        ImportanceLevel.CRITICAL -> Color(0xFFE53935)
                        ImportanceLevel.MAJOR -> Color(0xFFFB8C00)
                        ImportanceLevel.SUPPORTING -> Color(0xFF43A047)
                        ImportanceLevel.CONTEXTUAL -> Color(0xFF757575)
                    }

                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .background(importanceColor, CircleShape)
                    )

                    Column {
                        Text(
                            text = factor.name,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = factor.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
