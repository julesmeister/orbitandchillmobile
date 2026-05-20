@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.love

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.love.LoveQualityScore
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.common.AnalysisChip
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Card displaying ranked love qualities with scores.
 * Similar to CareerPathsExpandedScreen - shows what matters most in love.
 */
@Composable
internal fun RankedLoveQualitiesCard(
    qualities: List<LoveQualityScore>
) {
    val loveColor = getLoveColor()

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = OrbitCardBg
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = loveColor.copy(alpha = 0.15f),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Psychology,
                            contentDescription = null,
                            tint = loveColor,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "What Matters Most in Love",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Ranked by importance for your relationships",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Top 3 qualities - featured
            qualities.take(3).forEach { quality ->
                FeaturedQualityItem(
                    quality = quality,
                    loveColor = loveColor
                )
            }

            // More qualities - compact list
            if (qualities.size > 3) {
                WavyDivider(
                    modifier = Modifier.padding(vertical = 8.dp),
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f),
                    amplitude = 2.dp,
                    wavelength = 15.dp
                )

                Text(
                    text = "Also Important",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium
                )

                qualities.drop(3).take(4).forEach { quality ->
                    CompactQualityItem(quality = quality, loveColor = loveColor)
                }
            }
        }
    }
}

@Composable
private fun FeaturedQualityItem(
    quality: LoveQualityScore,
    loveColor: Color
) {
    val categoryColor = getCategoryColor(quality.category)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = when (quality.importanceRank) {
                1 -> Color(0xFFFFD700).copy(alpha = 0.08f)
                2 -> Color(0xFFC0C0C0).copy(alpha = 0.08f)
                3 -> Color(0xFFCD7F32).copy(alpha = 0.08f)
                else -> MaterialTheme.colorScheme.surface
            }
        ),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Rank badge
                Surface(
                    shape = CircleShape,
                    color = when (quality.importanceRank) {
                        1 -> Color(0xFFFFD700).copy(alpha = 0.2f)
                        2 -> Color(0xFFC0C0C0).copy(alpha = 0.2f)
                        3 -> Color(0xFFCD7F32).copy(alpha = 0.2f)
                        else -> loveColor.copy(alpha = 0.12f)
                    },
                    modifier = Modifier.size(32.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "#${quality.importanceRank}",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = when (quality.importanceRank) {
                                1 -> Color(0xFFB8860B)
                                2 -> Color(0xFF808080)
                                3 -> Color(0xFF8B4513)
                                else -> loveColor
                            }
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = quality.qualityType,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = categoryColor.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = quality.category,
                                style = MaterialTheme.typography.labelSmall,
                                color = categoryColor,
                                fontWeight = FontWeight.Medium,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                // Score percentage
                Text(
                    text = "${(quality.score * 100).toInt()}%",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold,
                    color = when (quality.importanceRank) {
                        1 -> Color(0xFFB8860B)
                        2 -> Color(0xFF808080)
                        3 -> Color(0xFF8B4513)
                        else -> loveColor
                    }
                )
            }

            // Description
            Text(
                text = quality.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = MaterialTheme.typography.bodySmall.lineHeight
            )

            // Score bar
            LinearProgressIndicator(
                progress = { quality.score },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                color = when (quality.importanceRank) {
                    1 -> Color(0xFFFFD700)
                    2 -> Color(0xFFC0C0C0)
                    3 -> Color(0xFFCD7F32)
                    else -> loveColor
                }
            )

            // Matching factors - top 2 only to save space
            if (quality.matchingFactors.isNotEmpty()) {
                val topFactors = quality.matchingFactors.take(2)
                Text(
                    text = "Why: ${topFactors.joinToString(", ")}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                )
            }
        }
    }
}

@Composable
private fun CompactQualityItem(
    quality: LoveQualityScore,
    loveColor: Color
) {
    val categoryColor = getCategoryColor(quality.category)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Small rank number
        Text(
            text = "${quality.importanceRank}",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.width(20.dp)
        )

        // Quality name and category
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = quality.qualityType,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = quality.category,
                style = MaterialTheme.typography.labelSmall,
                color = categoryColor
            )
        }

        // Mini progress bar
        LinearProgressIndicator(
            progress = { quality.score },
            modifier = Modifier
                .width(50.dp)
                .height(4.dp)
                .clip(RoundedCornerShape(2.dp)),
            trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
            color = loveColor
        )

        // Score
        Text(
            text = "${(quality.score * 100).toInt()}%",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Medium,
            color = loveColor
        )
    }
}

@Composable
private fun getCategoryColor(category: String): Color {
    return when (category) {
        "Emotional" -> Color(0xFFE91E63) // Pink
        "Physical" -> Color(0xFFFF5722) // Orange/Red
        "Intellectual" -> Color(0xFF2196F3) // Blue
        "Communication" -> Color(0xFF9C27B0) // Purple
        else -> Color(0xFF607D8B) // Blue grey
    }
}
