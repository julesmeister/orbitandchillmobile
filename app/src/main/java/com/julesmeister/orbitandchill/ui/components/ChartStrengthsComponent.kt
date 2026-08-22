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
        modifier = Modifier.fillMaxWidth()
    ) {
        // Overall Balance Card with adaptive layout (header removed to save space)
        if (isTablet) {
            TabletBalanceLayout(chartScore, balanceInterpretation)
        } else {
            PhoneBalanceLayout(chartScore, balanceInterpretation)
        }
    }
}

@Composable
private fun TabletBalanceLayout(
    chartScore: ChartScoringService.ChartScore,
    balanceInterpretation: String
) {
    OrbitDashboardCard(
        label = "Chart Balance",
        labelColor = OrbitPrimaryLabel,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = OrbitSpace20, vertical = OrbitSpace12),
            verticalArrangement = Arrangement.spacedBy(OrbitSpace12)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(OrbitSpace12)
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

            Text(
                text = "Balance Overview",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = OrbitOnSurface
            )
            ChartBalanceBar(
                positiveScore = chartScore.totalPositive,
                negativeScore = abs(chartScore.totalNegative)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(OrbitSpace12)
            ) {
                Text(
                    text = "\uD83D\uDCA1",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = balanceInterpretation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = OrbitOnSurface,
                    lineHeight = 22.sp,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun PhoneBalanceLayout(
    chartScore: ChartScoringService.ChartScore,
    balanceInterpretation: String
) {
    OrbitDashboardCard(
        label = "Chart Balance",
        labelColor = OrbitPrimaryLabel,
        modifier = Modifier.padding(bottom = OrbitSpace12),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = OrbitSpace20, vertical = OrbitSpace12),
            verticalArrangement = Arrangement.spacedBy(OrbitSpace8)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(OrbitSpace8)
            ) {
                ScoreMiniCard(
                    modifier = Modifier.weight(1f),
                    score = "+${chartScore.totalPositive}",
                    label = "Harmonious",
                    count = "${chartScore.harmoniousCount}",
                    color = Color(0xFF66BB6A),
                    backgroundColor = Color(0xFFE8F5E9)
                )
                ScoreMiniCard(
                    modifier = Modifier.weight(1f),
                    score = "${chartScore.totalNegative}",
                    label = "Challenging",
                    count = "${chartScore.challengingCount}",
                    color = Color(0xFFEF5350),
                    backgroundColor = Color(0xFFFFEBEE)
                )
                ScoreMiniCard(
                    modifier = Modifier.weight(1f),
                    score = if (chartScore.netScore >= 0) "+${chartScore.netScore}" else "${chartScore.netScore}",
                    label = "Net",
                    count = "",
                    color = if (chartScore.netScore >= 0) Color(0xFF42A5F5) else Color(0xFFFF9800),
                    backgroundColor = if (chartScore.netScore >= 0) Color(0xFFE3F2FD) else Color(0xFFFFF3E0)
                )
            }

            ChartBalanceBar(
                positiveScore = chartScore.totalPositive,
                negativeScore = abs(chartScore.totalNegative)
            )

            Text(
                text = balanceInterpretation,
                style = MaterialTheme.typography.bodyMedium,
                color = OrbitOnSurfaceVariant,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
private fun ScoreMiniCard(
    modifier: Modifier = Modifier,
    score: String,
    label: String,
    count: String,
    color: Color,
    backgroundColor: Color
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(OrbitRadius12),
        color = backgroundColor,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = OrbitSpace10),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(OrbitSpace2)
        ) {
            Text(
                text = score,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = color.copy(alpha = 0.8f)
            )
            if (count.isNotEmpty()) {
                Text(
                    text = count,
                    style = MaterialTheme.typography.labelSmall,
                    color = color.copy(alpha = 0.6f)
                )
            }
        }
    }
}
