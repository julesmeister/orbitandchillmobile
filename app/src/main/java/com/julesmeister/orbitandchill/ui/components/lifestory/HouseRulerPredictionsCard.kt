@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.lifestory

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.lifestory.*

/**
 * House Ruler Predictions Card
 * 
 * Displays traditional predictive techniques from house ruler analysis
 * including death timing, marriage, travel, and transformation predictions.
 */
@Composable
internal fun HouseRulerPredictionsCard(
    predictions: HouseRulerPredictions
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFF8E1)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Traditional Predictions",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "House ruler techniques from ancient astrology",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = Color(0xFFFFA000).copy(alpha = 0.15f),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFFFFA000),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            HorizontalDivider(
                thickness = 1.dp,
                color = Color(0xFFF5EAC1) // Faint divider matching container
            )

            // All 12 house ruler predictions (Ruler of X in Y)
            val allRulers = listOf(
                predictions.thirdHousePrediction,
                predictions.seventhHousePrediction,
                predictions.ninthHousePrediction,
                predictions.eighthHousePrediction
            ) + predictions.otherSignificantRulers
            
            allRulers.sortedBy { it.ruledHouse }.forEach { prediction ->
                PredictionSection(
                    prediction = prediction,
                    icon = getHouseIcon(prediction.ruledHouse),
                    iconColor = getHouseColor(prediction.ruledHouse)
                )
            }

            // Traditional advice
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFFFA000).copy(alpha = 0.1f)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MenuBook,
                        contentDescription = null,
                        tint = Color(0xFFFFA000)
                    )
                    Text(
                        text = predictions.traditionalAdvice,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF7C2D12)
                    )
                }
            }
        }
    }
}

@Composable
private fun PredictionSection(
    prediction: HouseRulerPredictionInfo,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color
) {
    val conditionColor = when (prediction.condition) {
        RulerCondition.VERY_STRONG -> Color(0xFF10B981)
        RulerCondition.STRONG -> Color(0xFF22C55E)
        RulerCondition.MODERATE -> Color(0xFF6B7280)
        RulerCondition.WEAK -> Color(0xFFF59E0B)
        RulerCondition.AFFLICTED -> Color(0xFFEF4444)
    }

    val conditionLabel = when (prediction.condition) {
        RulerCondition.VERY_STRONG -> "Very Strong"
        RulerCondition.STRONG -> "Strong"
        RulerCondition.MODERATE -> "Moderate"
        RulerCondition.WEAK -> "Weak"
        RulerCondition.AFFLICTED -> "Afflicted"
    }

    // Compact inline layout - no container, minimal spacing
    Column(
        modifier = Modifier.padding(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Header row with icon, house name, and condition badge
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = "Ruler of ${toRoman(prediction.ruledHouse)} in ${toRoman(prediction.rulerPlacement.house)}",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold
                )
            }

            // Compact condition badge
            Surface(
                shape = RoundedCornerShape(4.dp),
                color = conditionColor.copy(alpha = 0.12f)
            ) {
                Text(
                    text = conditionLabel,
                    style = MaterialTheme.typography.labelSmall,
                    color = conditionColor,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                )
            }
        }

        // Ruler info inline
        Text(
            text = "${prediction.rulerPlanet} in ${prediction.rulerPlacement.sign} • ${prediction.rulerPlacement.houseName}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Prediction text - inline, no container
        prediction.predictions.firstOrNull()?.let { predText ->
            Text(
                text = predText,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 2.dp)
            )
        }

        HorizontalDivider(
            modifier = Modifier.padding(top = 8.dp),
            thickness = 1.dp,
            color = Color(0xFFF5EAC1) // Same as container (0xFFFFF8E1) but darker
        )
    }
}

private fun toRoman(num: Int): String {
    return when (num) {
        1 -> "I"
        2 -> "II"
        3 -> "III"
        4 -> "IV"
        5 -> "V"
        6 -> "VI"
        7 -> "VII"
        8 -> "VIII"
        9 -> "IX"
        10 -> "X"
        11 -> "XI"
        12 -> "XII"
        else -> num.toString()
    }
}

private fun getHouseIcon(houseNum: Int): androidx.compose.ui.graphics.vector.ImageVector {
    return when (houseNum) {
        1 -> Icons.Default.Person
        2 -> Icons.Default.AttachMoney
        3 -> Icons.Default.Chat
        4 -> Icons.Default.Home
        5 -> Icons.Default.Favorite
        6 -> Icons.Default.Work
        7 -> Icons.Default.People
        8 -> Icons.Default.Transform
        9 -> Icons.Default.Public
        10 -> Icons.Default.Star
        11 -> Icons.Default.Groups
        12 -> Icons.Default.VisibilityOff
        else -> Icons.Default.AutoAwesome
    }
}

private fun getHouseColor(houseNum: Int): Color {
    return when (houseNum) {
        1 -> Color(0xFFE53935) // Red - Self
        2 -> Color(0xFF43A047) // Green - Money
        3 -> Color(0xFFFB8C00) // Orange - Communication
        4 -> Color(0xFF7E57C2) // Purple - Home
        5 -> Color(0xFFF06292) // Pink - Pleasure
        6 -> Color(0xFF26A69A) // Teal - Health
        7 -> Color(0xFFAB47BC) // Violet - Partnership
        8 -> Color(0xFF78909C) // Blue Grey - Death
        9 -> Color(0xFF5C6BC0) // Indigo - Travel
        10 -> Color(0xFFFFB300) // Amber - Career
        11 -> Color(0xFF42A5F5) // Blue - Friends
        12 -> Color(0xFF546E7A) // Dark Blue - Hidden
        else -> Color(0xFF9E9E9E)
    }
}
