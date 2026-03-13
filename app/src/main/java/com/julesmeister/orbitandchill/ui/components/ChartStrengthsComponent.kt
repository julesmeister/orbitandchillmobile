package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.ChartScoringService
import com.julesmeister.orbitandchill.ui.components.strengths.ChartBalanceBar
import com.julesmeister.orbitandchill.ui.components.strengths.ScoreCard
import kotlin.math.abs

@Composable
fun ChartStrengthsComponent(chartData: NatalChartData) {
    // Detect tablet mode for adaptive layout
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    // Calculate chart score
    val chartScore = ChartScoringService.scoreChart(chartData)
    val balanceInterpretation = ChartScoringService.getChartBalanceInterpretation(chartScore)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Overall Balance Card with adaptive layout (header removed to save space)
        if (isTablet) {
            TabletBalanceLayout(chartScore, balanceInterpretation)
        } else {
            PhoneBalanceLayout(chartScore, balanceInterpretation)
        }
    }
}

/**
 * Tablet layout: Modern card grid with individual metric cards
 */
@Composable
private fun TabletBalanceLayout(
    chartScore: ChartScoringService.ChartScore,
    balanceInterpretation: String
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Score metrics in a 3-column grid
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ScoreCard(
                modifier = Modifier.weight(1f),
                label = "Harmonious",
                score = "+${chartScore.totalPositive}",
                count = "${chartScore.harmoniousCount} aspects",
                color = Color(0xFF66BB6A),
                backgroundColor = Color(0xFFE8F5E9),
                icon = "\u2713"
            )
            ScoreCard(
                modifier = Modifier.weight(1f),
                label = "Challenging",
                score = "${chartScore.totalNegative}",
                count = "${chartScore.challengingCount} aspects",
                color = Color(0xFFEF5350),
                backgroundColor = Color(0xFFFFEBEE),
                icon = "\u2715"
            )
            ScoreCard(
                modifier = Modifier.weight(1f),
                label = "Net Score",
                score = if (chartScore.netScore >= 0) "+${chartScore.netScore}" else "${chartScore.netScore}",
                count = "Overall balance",
                color = if (chartScore.netScore >= 0) Color(0xFF42A5F5) else Color(0xFFFF9800),
                backgroundColor = if (chartScore.netScore >= 0) Color(0xFFE3F2FD) else Color(0xFFFFF3E0),
                icon = "\u2605"
            )
        }

        // Balance bar card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFFFFFBF5),
            tonalElevation = 0.dp,
            shadowElevation = 0.dp
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "Balance Overview",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.ZodiacText
                )
                Spacer(modifier = Modifier.height(12.dp))

                ChartBalanceBar(
                    positiveScore = chartScore.totalPositive,
                    negativeScore = abs(chartScore.totalNegative)
                )
            }
        }

        // Interpretation card
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = Color(0xFFF3E5F5),
            tonalElevation = 0.dp,
            shadowElevation = 0.dp
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "\uD83D\uDCA1",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = balanceInterpretation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF424242),
                    lineHeight = 22.sp,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

/**
 * Phone layout: Original vertical card layout
 */
@Composable
private fun PhoneBalanceLayout(
    chartScore: ChartScoringService.ChartScore,
    balanceInterpretation: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Overall Chart Balance",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Score breakdown
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Harmonious
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "+${chartScore.totalPositive}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF66BB6A)
                    )
                    Text(
                        text = "Harmonious",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "(${chartScore.harmoniousCount} aspects)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Challenging
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${chartScore.totalNegative}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFEF5350)
                    )
                    Text(
                        text = "Challenging",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "(${chartScore.challengingCount} aspects)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Net
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (chartScore.netScore >= 0) "+${chartScore.netScore}" else "${chartScore.netScore}",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (chartScore.netScore >= 0) Color(0xFF42A5F5) else Color(0xFFFF9800)
                    )
                    Text(
                        text = "Net Score",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Balance bar
            ChartBalanceBar(
                positiveScore = chartScore.totalPositive,
                negativeScore = abs(chartScore.totalNegative)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Interpretation
            Text(
                text = balanceInterpretation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 20.sp
            )
        }
    }
}
