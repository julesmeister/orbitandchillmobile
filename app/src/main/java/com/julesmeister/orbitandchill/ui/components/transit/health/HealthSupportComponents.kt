package com.julesmeister.orbitandchill.ui.components.transit.health

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Vitality Badge - Shows overall energy level
 * Supports compact mode for phones and full mode for tablets
 * Uses warm peach/orange color palette
 */
@Composable
internal fun VitalityBadge(score: Int, isCompact: Boolean = false) {
    data class BadgeStyle(val icon: String, val text: String, val bgColor: Color, val textColor: Color)

    val style = when {
        score > 4 -> BadgeStyle("⭐", "Excellent", Color(0xFFFFECB3), Color(0xFF6D4C00))
        score > 0 -> BadgeStyle("✨", "Good", Color(0xFFFFE0B2), Color(0xFF8B4513))
        score == 0 -> BadgeStyle("⚖️", "Balanced", Color(0xFFFFD4A3), Color(0xFF8B5A00))
        score > -4 -> BadgeStyle("🔔", "Careful", Color(0xFFFFCC80), Color(0xFF994D00))
        else -> BadgeStyle("⚠️", "Low", Color(0xFFFFB74D), Color(0xFF663300))
    }

    Surface(
        modifier = if (isCompact) Modifier.fillMaxWidth() else Modifier,
        shape = RoundedCornerShape(8.dp),
        color = style.bgColor
    ) {
        if (isCompact) {
            // PHONE: Horizontal full-width layout
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = style.icon,
                        fontSize = 18.sp
                    )
                    Text(
                        text = "Vitality",
                        style = MaterialTheme.typography.labelMedium,
                        color = style.textColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = style.text,
                    style = MaterialTheme.typography.titleSmall,
                    color = style.textColor,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black
                )
            }
        } else {
            // TABLET: Compact vertical badge
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = style.icon,
                    fontSize = 16.sp
                )
                Column {
                    Text(
                        text = "Vitality",
                        style = MaterialTheme.typography.labelSmall,
                        color = style.textColor,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = style.text,
                        style = MaterialTheme.typography.labelMedium,
                        color = style.textColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black
                    )
                }
            }
        }
    }
}

/**
 * 6th House Health Quality Bar
 * Single row of 10 segments - green for harmonious, red for challenging
 */
@Composable
internal fun SixthHouseHealthBar(
    sixthHouseHealth: SixthHouseHealth,
    isTablet: Boolean
) {
    Column(
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        // Label
        Text(
            text = "⚕️ 6th",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            fontSize = if (isTablet) 9.sp else 8.sp,
            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
        )

        // Single bar with 10 segments
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            val totalAspects = sixthHouseHealth.harmonious + sixthHouseHealth.challenging

            // Scale to fit within 10 segments if needed
            val harmoniousCount = if (totalAspects > 10) {
                ((sixthHouseHealth.harmonious.toFloat() / totalAspects) * 10).toInt()
            } else {
                sixthHouseHealth.harmonious
            }

            val challengingCount = if (totalAspects > 10) {
                10 - harmoniousCount
            } else {
                sixthHouseHealth.challenging
            }

            repeat(10) { index ->
                Box(
                    modifier = Modifier
                        .width(if (isTablet) 8.dp else 6.dp)
                        .height(if (isTablet) 10.dp else 8.dp)
                        .padding(1.dp)
                ) {
                    val color = when {
                        index < harmoniousCount -> Color(0xFF10B981)
                        index < harmoniousCount + challengingCount -> Color(0xFFEF4444)
                        else -> Color(0xFFE5E7EB)
                    }

                    Surface(
                        shape = RoundedCornerShape(2.dp),
                        color = color
                    ) {
                        Box(modifier = Modifier.fillMaxSize())
                    }
                }
            }
        }
    }
}

/**
 * Empty state when no health transits are active
 */
@Composable
internal fun EmptyHealthState() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "🌿",
                style = MaterialTheme.typography.displayMedium
            )
            Text(
                text = "Peaceful health period",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )
            Text(
                text = "No significant planetary influences on health right now",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                textAlign = TextAlign.Center
            )
        }
    }
}
