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
import com.julesmeister.orbitandchill.service.HealthAstrologyService
import com.julesmeister.orbitandchill.ui.components.HangingLabelCard

/**
 * Health Insight Card Component
 * Displays health analysis for a specific body system
 */
@Composable
fun HealthInsightCard(
    insight: HealthAstrologyService.HealthInsight,
    isCompact: Boolean,
    onClick: () -> Unit = {}
) {
    val isActive = insight.totalAspects > 0
    val isSupported = insight.score > 0
    val needsAttention = insight.score < 0

    // Color scheme based on health support level
    val cardColor = when {
        !isActive -> Color(0xFFF5F5F5)  // Light gray for inactive
        isSupported -> Color(0xFFE8F5E9)  // Mint green - supported/healthy
        needsAttention -> Color(0xFFFFF4E6)  // Peach - needs attention (not red, less alarming)
        else -> Color(0xFFFFF9E6)  // Pale yellow - neutral
    }

    val textColor = when {
        !isActive -> Color(0xFF4B5563)
        isSupported -> Color(0xFF14532D)  // Dark green
        needsAttention -> Color(0xFF78350F)  // Dark brown
        else -> Color(0xFF713F12)  // Dark amber
    }

    val accentColor = when {
        !isActive -> Color(0xFF6B7280)
        isSupported -> Color(0xFF059669)  // Green
        needsAttention -> Color(0xFFEA580C)  // Orange (not red)
        else -> Color(0xFFD97706)  // Amber
    }

    HangingLabelCard(
        label = insight.bodySystem.name.uppercase(),
        containerColor = cardColor,
        labelColor = accentColor,
        onClick = onClick
    ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = insight.bodySystem.icon,
                    style = MaterialTheme.typography.headlineSmall,
                    fontSize = 24.sp
                )
                Text(
                    text = insight.bodySystem.description,
                    style = MaterialTheme.typography.labelMedium,
                    color = textColor.copy(alpha = 0.6f),
                    fontSize = 11.sp,
                    modifier = Modifier.weight(1f)
                )
            }

            if (isActive) {
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    HealthStatusBar(
                        score = insight.score,
                        totalAspects = insight.totalAspects,
                        modifier = Modifier.weight(1f)
                    )
                }

                if (insight.harmonious > 0 || insight.challenging > 0 || insight.neutral > 0) {
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (insight.harmonious > 0) {
                            AspectChip(
                                icon = "💚",
                                count = insight.harmonious,
                                label = "Support",
                                color = Color(0xFF059669)
                            )
                        }
                        if (insight.challenging > 0) {
                            AspectChip(
                                icon = "⚠️",
                                count = insight.challenging,
                                label = "Stress",
                                color = Color(0xFFEA580C)
                            )
                        }
                        if (insight.neutral > 0) {
                            AspectChip(
                                icon = "⚡",
                                count = insight.neutral,
                                label = "Active",
                                color = Color(0xFF4B5563)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))
                val statusText = when {
                    insight.score > 2 -> "✨ Excellent vitality"
                    insight.score > 0 -> "💫 Well-supported"
                    insight.score == 0 -> "⚖️ Balanced energy"
                    insight.score > -3 -> "🔔 Needs attention"
                    else -> "⚠️ Extra care needed"
                }

                Text(
                    text = statusText,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = accentColor,
                    fontSize = 13.sp,
                    letterSpacing = 1.sp
                )

                Spacer(Modifier.height(8.dp))
                Text(
                    text = insight.interpretation,
                    style = MaterialTheme.typography.bodyMedium,
                    color = textColor.copy(alpha = 0.8f),
                    fontSize = 13.sp,
                    lineHeight = 18.sp
                )
            } else {
                Text(
                    text = "🌙 No significant transits affecting this area",
                    style = MaterialTheme.typography.bodyMedium,
                    color = textColor.copy(alpha = 0.6f),
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                    fontSize = 14.sp
                )
            }
    }
}

/**
 * Health Status Bar - Visual representation of health support
 */
@Composable
fun HealthStatusBar(
    score: Int,
    totalAspects: Int,
    modifier: Modifier = Modifier
) {
    val isPositive = score > 0
    val barColor = if (isPositive) Color(0xFF10B981) else Color(0xFFF59E0B)
    val barsFilled = kotlin.math.abs(score).coerceIn(0, 10)

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Status bars
        Row(
            modifier = Modifier.weight(1f),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            repeat(10) { index ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(16.dp)
                        .padding(1.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(2.dp),
                        color = if (index < barsFilled) barColor else Color(0xFFE5E7EB)
                    ) {
                        Box(modifier = Modifier.fillMaxSize())
                    }
                }
            }
        }

        // Score badge
        Text(
            text = if (isPositive) "+$score" else "$score",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = if (isPositive) Color(0xFF059669) else Color(0xFFEA580C),
            fontSize = 10.sp
        )
    }
}

/**
 * Aspect Chip - Shows count of specific aspect type
 */
@Composable
fun AspectChip(
    icon: String,
    count: Int,
    label: String,
    color: Color
) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = icon,
                fontSize = 12.sp
            )
            Text(
                text = "×$count",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = color,
                fontSize = 10.sp
            )
        }
    }
}
