package com.julesmeister.orbitandchill.ui.components.transit.themes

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
import com.julesmeister.orbitandchill.service.HouseThemesService

/**
 * Theme Card Component
 * Shows a single life theme with its activation score and details
 */
@Composable
fun ThemeCard(
    activation: HouseThemesService.ThemeActivation,
    isCompact: Boolean,
    onClick: () -> Unit = {}
) {
    val isActive = activation.totalAspects > 0
    val isPositive = activation.score > 0
    val isNegative = activation.score < 0

    // Pastel color scheme based on score
    val cardColor = when {
        !isActive -> Color(0xFFF5F5F5) // Very light gray
        isPositive -> Color(0xFFE8F5E9) // Pastel mint green
        isNegative -> Color(0xFFFFE0B2) // Pastel peach
        else -> Color(0xFFE1F5FE) // Pastel sky blue (neutral)
    }

    val accentColor = when {
        !isActive -> Color(0xFF9E9E9E) // Medium gray
        isPositive -> Color(0xFF4CAF50) // Soft green
        isNegative -> Color(0xFFFF9800) // Soft orange
        else -> Color(0xFF03A9F4) // Soft blue
    }

    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(if (isCompact) 140.dp else 180.dp),
        shape = RoundedCornerShape(16.dp),
        color = cardColor,
        tonalElevation = if (isActive) 4.dp else 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Header with icon and title
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = activation.theme.icon,
                        style = MaterialTheme.typography.headlineMedium,
                        fontSize = if (isCompact) 28.sp else 32.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = activation.theme.displayName,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = accentColor,
                        lineHeight = 20.sp
                    )
                }

                // Score badge
                if (isActive) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = accentColor.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = if (activation.score >= 0) "+${activation.score}" else "${activation.score}",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = accentColor,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }

            // Summary and stats
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                if (isActive) {
                    // Summary text
                    Text(
                        text = HouseThemesService.getThemeSummary(activation),
                        style = MaterialTheme.typography.bodySmall,
                        color = accentColor.copy(alpha = 0.8f),
                        lineHeight = 16.sp
                    )

                    // Aspect breakdown
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (activation.harmonious > 0) {
                            AspectCountChip(
                                count = activation.harmonious,
                                label = "Harmonious",
                                color = Color(0xFF10B981),
                                isCompact = isCompact
                            )
                        }
                        if (activation.challenging > 0) {
                            AspectCountChip(
                                count = activation.challenging,
                                label = "Challenging",
                                color = Color(0xFFF59E0B),
                                isCompact = isCompact
                            )
                        }
                        if (activation.neutral > 0) {
                            AspectCountChip(
                                count = activation.neutral,
                                label = "Neutral",
                                color = Color(0xFF6B7280),
                                isCompact = isCompact
                            )
                        }
                    }
                } else {
                    Text(
                        text = "No current transits",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                        fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
                    )
                }
            }
        }
    }
}

/**
 * Aspect Count Chip
 * Shows count of a specific aspect type
 */
@Composable
private fun AspectCountChip(
    count: Int,
    label: String,
    color: Color,
    isCompact: Boolean
) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = if (isCompact) 6.dp else 8.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$count",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = color,
                fontSize = if (isCompact) 11.sp else 12.sp
            )
            if (!isCompact) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = color,
                    fontSize = 10.sp
                )
            }
        }
    }
}