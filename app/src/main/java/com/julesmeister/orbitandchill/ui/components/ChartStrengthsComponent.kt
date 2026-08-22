package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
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
                    color = OrbitScoreHarmonious,
                    backgroundColor = OrbitScoreHarmoniousBg,
                    icon = "\u2713"
                )
                ScoreCard(
                    modifier = Modifier.weight(1f),
                    label = "Challenging",
                    score = "${chartScore.totalNegative}",
                    count = "${chartScore.challengingCount} aspects",
                    color = OrbitScoreChallenging,
                    backgroundColor = OrbitScoreChallengingBg,
                    icon = "\u2715"
                )
                ScoreCard(
                    modifier = Modifier.weight(1f),
                    label = "Net Score",
                    score = if (chartScore.netScore >= 0) "+${chartScore.netScore}" else "${chartScore.netScore}",
                    count = "Overall balance",
                    color = if (chartScore.netScore >= 0) OrbitScoreNetPositive else OrbitScoreNetNegative,
                    backgroundColor = if (chartScore.netScore >= 0) OrbitScoreNetPositiveBg else OrbitScoreNetNegativeBg,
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
                    lineHeight = OrbitText22,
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
                    color = OrbitScoreHarmonious,
                    backgroundColor = OrbitScoreHarmoniousBg
                )
                ScoreMiniCard(
                    modifier = Modifier.weight(1f),
                    score = "${chartScore.totalNegative}",
                    label = "Challenging",
                    count = "${chartScore.challengingCount}",
                    color = OrbitScoreChallenging,
                    backgroundColor = OrbitScoreChallengingBg
                )
                ScoreMiniCard(
                    modifier = Modifier.weight(1f),
                    score = if (chartScore.netScore >= 0) "+${chartScore.netScore}" else "${chartScore.netScore}",
                    label = "Net",
                    count = "",
                    color = if (chartScore.netScore >= 0) OrbitScoreNetPositive else OrbitScoreNetNegative,
                    backgroundColor = if (chartScore.netScore >= 0) OrbitScoreNetPositiveBg else OrbitScoreNetNegativeBg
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
                lineHeight = OrbitText20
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
    color: androidx.compose.ui.graphics.Color,
    backgroundColor: androidx.compose.ui.graphics.Color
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
                color = color.copy(alpha = OrbitAlphaHelper)
            )
            if (count.isNotEmpty()) {
                Text(
                    text = count,
                    style = MaterialTheme.typography.labelSmall,
                    color = color.copy(alpha = OrbitAlphaOverlay)
                )
            }
        }
    }
}
