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
import com.julesmeister.orbitandchill.ui.components.HangingLabelCard

/**
 * Energy Bar Component - Game-style activity indicator
 */
@Composable
fun EnergyBar(
    activity: Int,  // 0-10
    isHarmonious: Boolean = true,  // Color based on quality, not intensity
    modifier: Modifier = Modifier
) {
    val filledBars = activity.coerceIn(0, 10)
    val barColor = if (isHarmonious) {
        Color(0xFF10B981)  // Green - harmonious/beneficial
    } else {
        Color(0xFFEF4444)  // Red - challenging/difficult
    }

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        repeat(10) { index ->
            Box(
                modifier = Modifier
                    .width(12.dp)
                    .height(16.dp)
                    .padding(1.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(2.dp),
                    color = if (index < filledBars) barColor else Color(0xFFE5E7EB)
                ) {
                    Box(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}

/**
 * Theme Card Component - Game-style monthly report
 * Shows a single life theme with game-inspired UI
 */
@Composable
fun ThemeCard(
    activation: HouseThemesService.ThemeActivation,
    isCompact: Boolean,
    onClick: () -> Unit = {}
) {
    val isActive = activation.totalAspects > 0

    // Calculate activity level (0-10) based on total aspects
    val activityLevel = (activation.totalAspects.coerceAtMost(10))

    // Determine if theme is harmonious or challenging based on score
    val isHarmonious = activation.score > 0
    val isChallenging = activation.score < 0

    // Pastel color scheme based on harmonious/challenging nature (not activity)
    val cardColor = when {
        !isActive -> Color(0xFFF5F5F5)  // Very light gray for inactive
        isHarmonious -> Color(0xFFE8F5E9)  // Pastel mint - harmonious/good placement
        isChallenging -> Color(0xFFFFE4E1)  // Pastel pink - challenging/difficult placement
        else -> Color(0xFFFFF4E6)  // Pastel peach - neutral/mixed
    }

    val textColor = when {
        !isActive -> Color(0xFF4B5563)  // Darker gray for better contrast
        isHarmonious -> Color(0xFF14532D)  // Darker green for mint background
        isChallenging -> Color(0xFF7F1D1D)  // Darker red-brown for pink background
        else -> Color(0xFF78350F)  // Darker brown for peach background
    }

    val accentColor = when {
        !isActive -> Color(0xFF6B7280)
        isHarmonious -> Color(0xFF059669)  // Darker green accent
        isChallenging -> Color(0xFFDC2626)  // Darker red accent
        else -> Color(0xFFEA580C)  // Darker orange accent
    }

    HangingLabelCard(
        label = activation.theme.displayName.uppercase(),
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
                    text = activation.theme.icon,
                    style = MaterialTheme.typography.headlineSmall,
                    fontSize = 24.sp
                )
                if (isActive) {
                    val durationText = when {
                        activityLevel >= 8 -> "📍 Peak period - 1-2 weeks"
                        activityLevel >= 5 -> "📅 Active now - 2-4 weeks"
                        else -> "⏰ Gentle phase - ongoing"
                    }
                    Text(
                        text = durationText,
                        style = MaterialTheme.typography.labelMedium,
                        color = textColor.copy(alpha = 0.6f),
                        fontSize = 12.sp
                    )
                }
            }

            if (isActive) {
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    EnergyBar(
                        activity = activityLevel,
                        isHarmonious = isHarmonious,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "$activityLevel/10 ACTIVITY",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = textColor.copy(alpha = 0.8f),
                        fontSize = 13.sp,
                        letterSpacing = 1.sp
                    )
                }

                Spacer(Modifier.height(10.dp))
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "⚡ POWER-UPS ACTIVE:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD97706),
                        fontSize = 12.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (activation.harmonious > 0) {
                            PowerUpChip(
                                icon = "✨",
                                count = activation.harmonious,
                                label = "Flow",
                                color = Color(0xFF059669)
                            )
                        }
                        if (activation.challenging > 0) {
                            PowerUpChip(
                                icon = "⚔️",
                                count = activation.challenging,
                                label = "Challenge",
                                color = Color(0xFFEA580C)
                            )
                        }
                        if (activation.neutral > 0) {
                            PowerUpChip(
                                icon = "🎯",
                                count = activation.neutral,
                                label = "Focus",
                                color = Color(0xFF4B5563)
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))
                val qualityText = when {
                    isHarmonious && activityLevel >= 7 -> "✨ HIGHLY BENEFICIAL"
                    isHarmonious -> "💫 SUPPORTIVE ENERGY"
                    isChallenging && activityLevel >= 7 -> "⚠️ MAJOR CHALLENGE"
                    isChallenging -> "🔥 GROWTH OPPORTUNITY"
                    else -> "⚖️ MIXED INFLUENCES"
                }

                Text(
                    text = qualityText,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold,
                    color = when {
                        isHarmonious -> Color(0xFF059669)
                        isChallenging -> Color(0xFFDC2626)
                        else -> Color(0xFFD97706)
                    },
                    fontSize = 13.sp,
                    letterSpacing = 1.sp
                )
            } else {
                Text(
                    text = "🌙 Quiet period - no active transits",
                    style = MaterialTheme.typography.bodyMedium,
                    color = textColor.copy(alpha = 0.6f),
                    fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                    fontSize = 14.sp
                )
            }
    }
}

/**
 * Power-Up Chip - Game-style aspect indicator
 */
@Composable
fun PowerUpChip(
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