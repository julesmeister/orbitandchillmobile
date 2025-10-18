package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.ChartScoringService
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
        // Header
        Text(
            text = "Chart Strengths",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Overall Balance Card with adaptive layout
        if (isTablet) {
            // Tablet: Modern card grid layout with individual metric cards
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Score metrics in a 3-column grid
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Harmonious card
                    ScoreCard(
                        modifier = Modifier.weight(1f),
                        label = "Harmonious",
                        score = "+${chartScore.totalPositive}",
                        count = "${chartScore.harmoniousCount} aspects",
                        color = Color(0xFF66BB6A),
                        backgroundColor = Color(0xFFE8F5E9),
                        icon = "✓"
                    )

                    // Challenging card
                    ScoreCard(
                        modifier = Modifier.weight(1f),
                        label = "Challenging",
                        score = "${chartScore.totalNegative}",
                        count = "${chartScore.challengingCount} aspects",
                        color = Color(0xFFEF5350),
                        backgroundColor = Color(0xFFFFEBEE),
                        icon = "✕"
                    )

                    // Net score card
                    ScoreCard(
                        modifier = Modifier.weight(1f),
                        label = "Net Score",
                        score = if (chartScore.netScore >= 0) "+${chartScore.netScore}" else "${chartScore.netScore}",
                        count = "Overall balance",
                        color = if (chartScore.netScore >= 0) Color(0xFF42A5F5) else Color(0xFFFF9800),
                        backgroundColor = if (chartScore.netScore >= 0) Color(0xFFE3F2FD) else Color(0xFFFFF3E0),
                        icon = "★"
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
                            color = Color(0xFF1a1a1a)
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
                            text = "💡",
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
        } else {
            // Phone: Original vertical layout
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
                                color = Color(0xFF66BB6A) // Updated to soft green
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
                                color = Color(0xFFEF5350) // Updated to soft red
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
                                color = if (chartScore.netScore >= 0) Color(0xFF42A5F5) else Color(0xFFFF9800) // Updated to soft blue/orange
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
    }
}

/**
 * Individual score card component for tablet layout
 * Displays metric with icon, score, and count
 */
@Composable
fun ScoreCard(
    modifier: Modifier = Modifier,
    label: String,
    score: String,
    count: String,
    color: Color,
    backgroundColor: Color,
    icon: String
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = backgroundColor,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.Start
        ) {
            // Icon and label
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = icon,
                    style = MaterialTheme.typography.titleLarge,
                    color = color
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF616161)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Score
            Text(
                text = score,
                style = MaterialTheme.typography.displaySmall,
                fontWeight = FontWeight.Bold,
                color = color
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Count
            Text(
                text = count,
                style = MaterialTheme.typography.bodySmall,
                color = Color(0xFF9E9E9E)
            )
        }
    }
}

@Composable
fun ChartBalanceBar(positiveScore: Int, negativeScore: Int) {
    val total = positiveScore + negativeScore
    val positivePercentage = if (total > 0) (positiveScore.toFloat() / total.toFloat()) else 0.5f

    Column {
        // Adaptive two-segment bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp),
            horizontalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            // Harmonious section (green) - width based on percentage
            if (positivePercentage > 0f) {
                Box(
                    modifier = Modifier
                        .weight(positivePercentage)
                        .fillMaxHeight()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFF43A047),  // Soft medium green
                                    Color(0xFF81C784)   // Pastel light green
                                )
                            ),
                            shape = RoundedCornerShape(
                                topStart = 12.dp,
                                bottomStart = 12.dp,
                                topEnd = if (positivePercentage >= 1f) 12.dp else 0.dp,
                                bottomEnd = if (positivePercentage >= 1f) 12.dp else 0.dp
                            )
                        )
                )
            }

            // Challenging section (red) - width based on percentage
            if (positivePercentage < 1f) {
                Box(
                    modifier = Modifier
                        .weight(1f - positivePercentage)
                        .fillMaxHeight()
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color(0xFFFFAB91),  // Pastel coral
                                    Color(0xFFE57373)   // Soft red
                                )
                            ),
                            shape = RoundedCornerShape(
                                topStart = if (positivePercentage <= 0f) 12.dp else 0.dp,
                                bottomStart = if (positivePercentage <= 0f) 12.dp else 0.dp,
                                topEnd = 12.dp,
                                bottomEnd = 12.dp
                            )
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        // Percentage labels
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "${(positivePercentage * 100).toInt()}% Harmonious",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF43A047) // Soft green
            )
            Text(
                text = "${((1 - positivePercentage) * 100).toInt()}% Challenging",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFE57373) // Soft red
            )
        }
    }
}

@Composable
fun TopAspectCard(scoredAspect: ChartScoringService.ScoredAspect) {
    val aspect = scoredAspect.aspect
    val score = scoredAspect.score
    val absScore = abs(score)
    val strengthLabel = ChartScoringService.getAspectStrengthLabel(score)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = when {
                score > 0 -> Color(0xFFD4F4DD).copy(alpha = 0.3f)
                score < 0 -> Color(0xFFFFE4D6).copy(alpha = 0.3f)
                else -> MaterialTheme.colorScheme.surfaceContainerHigh
            }
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Aspect info
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "${aspect.planet1} ${getAspectSymbol(aspect.aspect)} ${aspect.planet2}",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    // Exact badge if orb is very tight
                    if (abs(aspect.orb) < 0.5) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = Color(0xFFFFD700)
                        ) {
                            Text(
                                text = "EXACT",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Text(
                    text = "Orb: ${String.format("%.2f", abs(aspect.orb))}° • $strengthLabel",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Score badge
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = when {
                    score > 0 -> Color(0xFF15803D)
                    score < 0 -> Color(0xFF991B1B)
                    else -> MaterialTheme.colorScheme.surfaceContainerHigh
                }
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = if (score > 0) Icons.Default.Check else Icons.Default.Close,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (score >= 0) "+$absScore" else "-$absScore",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
            }
        }
    }
}

fun getAspectSymbol(aspectType: String): String {
    return when (aspectType.lowercase()) {
        "conjunction" -> "☌"
        "opposition" -> "☍"
        "trine" -> "△"
        "square" -> "□"
        "sextile" -> "⚹"
        "quincunx" -> "⚻"
        else -> aspectType
    }
}
