package com.julesmeister.orbitandchill.ui.components.transit.health

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.components.HangingLabelCard

/**
 * Health Overview Header
 * Shows overall vitality and health status
 * Optimized for both phone and tablet layouts
 */
@Composable
internal fun HealthOverviewHeader(
    healthOutlook: String,
    vitalityScore: Int,
    activeSystemsCount: Int,
    sixthHouseHealth: SixthHouseHealth,
    onForecastClick: () -> Unit
) {
    HangingLabelCard(
        label = "Health Astrology",
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        labelColor = Color(0xFF0891B2)
    ) {
            // Vitality bar with score — bars reflect score magnitude (0–10)
            val isPositive = vitalityScore > 0
            val barColor = if (isPositive) Color(0xFF10B981) else Color(0xFFF59E0B)
            val barCount = kotlin.math.abs(vitalityScore).coerceIn(0, 10)

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = "Vitality",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontSize = 12.sp
                    )
                    Spacer(Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                        repeat(10) { index ->
                            Box(Modifier.weight(1f).height(14.dp).padding(1.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(2.dp),
                                    color = if (index < barCount) barColor else Color(0xFFD1D5DB)
                                ) { Box(Modifier.fillMaxSize()) }
                            }
                        }
                    }
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = if (isPositive) "+$vitalityScore" else "$vitalityScore",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isPositive) Color(0xFF059669) else Color(0xFFEA580C),
                        fontSize = 14.sp
                    )
                    Text(
                        text = "score",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.5f),
                        fontSize = 10.sp
                    )
                }
            }

            // 6th House indicator
            if (sixthHouseHealth.isActive) {
                Spacer(Modifier.height(10.dp))
                val sixthTotal = sixthHouseHealth.harmonious + sixthHouseHealth.challenging
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "6th House",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontSize = 11.sp
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(2.dp), modifier = Modifier.weight(1f)) {
                        val greenCount = if (sixthTotal > 0) (10 * sixthHouseHealth.harmonious / sixthTotal).coerceIn(0, 10) else 0
                        val redCount = 10 - greenCount
                        repeat(greenCount) {
                            Box(Modifier.weight(1f).height(10.dp).padding(1.dp)) {
                                Surface(shape = RoundedCornerShape(2.dp), color = Color(0xFF10B981)) { Box(Modifier.fillMaxSize()) }
                            }
                        }
                        repeat(redCount) {
                            Box(Modifier.weight(1f).height(10.dp).padding(1.dp)) {
                                Surface(shape = RoundedCornerShape(2.dp), color = Color(0xFFEF4444)) { Box(Modifier.fillMaxSize()) }
                            }
                        }
                        repeat((10 - greenCount - redCount).coerceAtLeast(0)) {
                            Box(Modifier.weight(1f).height(10.dp).padding(1.dp)) {
                                Surface(shape = RoundedCornerShape(2.dp), color = Color(0xFFD1D5DB)) { Box(Modifier.fillMaxSize()) }
                            }
                        }
                    }
                    Text(
                        text = if (sixthHouseHealth.score > 0) "+${sixthHouseHealth.score}" else "${sixthHouseHealth.score}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (sixthHouseHealth.score > 0) Color(0xFF059669) else Color(0xFFEA580C),
                        fontSize = 11.sp
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            // Subtitle
            Text(
                text = "Medical astrology insights based on current transits",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f),
                fontSize = 12.sp,
                lineHeight = 16.sp
            )

            Spacer(Modifier.height(10.dp))

            // Overall outlook with forecast button
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Overall Outlook",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = healthOutlook,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 18.sp
                    )
                }
            }

            // Active systems count
            if (activeSystemsCount > 0) {
                Spacer(Modifier.height(10.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "🔍",
                        fontSize = 14.sp
                    )
                    Text(
                        text = "$activeSystemsCount body systems affected",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontSize = 12.sp
                    )
                }
            }
    }
}
