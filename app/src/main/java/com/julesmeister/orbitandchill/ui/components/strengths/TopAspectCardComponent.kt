package com.julesmeister.orbitandchill.ui.components.strengths

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.ChartScoringService
import com.julesmeister.orbitandchill.ui.components.AppColors
import kotlin.math.abs

/**
 * Card displaying a single scored aspect with its strength and score badge.
 * Used in the top aspects list to show the most influential chart aspects.
 */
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
                    score > 0 -> AppColors.PositiveScore
                    score < 0 -> AppColors.NegativeScore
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

/**
 * Returns the Unicode symbol for an aspect type.
 */
fun getAspectSymbol(aspectType: String): String {
    return when (aspectType.lowercase()) {
        "conjunction" -> "\u260C"
        "opposition" -> "\u260D"
        "trine" -> "\u25B3"
        "square" -> "\u25A1"
        "sextile" -> "\u26B9"
        "quincunx" -> "\u26BB"
        else -> aspectType
    }
}
