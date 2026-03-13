package com.julesmeister.orbitandchill.ui.components.dignity

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.service.MoonPhaseInterpretationService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble

/**
 * Birth Moon Phase Bubble
 * Shows the natal moon phase interpretation for Moon placements
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BirthMoonPhaseBubble(
    sunLongitude: Double,
    moonLongitude: Double,
    delay: Int,
    straightEdgeOnLeft: Boolean,
    dialogVisible: Boolean
) {
    val (phaseName, emoji) = MoonPhaseInterpretationService.getBirthPhaseFromLongitudes(sunLongitude, moonLongitude)
    val interpretation = MoonPhaseInterpretationService.getInterpretation(phaseName) ?: return

    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = Color(0xFFEDE9FE), // Light lavender
        delay = delay.toLong(),
        straightEdgeOnLeft = straightEdgeOnLeft,
        dialogVisible = dialogVisible
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Title
            Text(
                text = "$emoji Birth Moon Phase: ${interpretation.phaseName}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4C1D95)
            )

            // Subtitle
            Text(
                text = interpretation.title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF6D28D9),
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic
            )

            // Overview
            Text(
                text = interpretation.overview,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF5B21B6),
                lineHeight = 22.sp
            )

            // Personality
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF8B5CF6).copy(alpha = 0.12f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🪞 Personality",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6D28D9)
                    )
                    Text(
                        text = interpretation.personality,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF4C1D95),
                        lineHeight = 20.sp
                    )
                }
            }

            // Strengths
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF10B981).copy(alpha = 0.12f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "✨ Strengths",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF047857)
                    )
                    interpretation.strengths.forEach { strength ->
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "•",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF047857),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = strength,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF065F46),
                                lineHeight = 18.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Challenges
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFF59E0B).copy(alpha = 0.12f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "⚡ Challenges",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD97706)
                    )
                    interpretation.challenges.forEach { challenge ->
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "•",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFD97706),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = challenge,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF92400E),
                                lineHeight = 18.sp,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }

            // Life Theme
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFF3B82F6).copy(alpha = 0.12f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🌀 Life Theme",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1D4ED8)
                    )
                    Text(
                        text = interpretation.lifeTheme,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF1E3A8A),
                        lineHeight = 20.sp
                    )
                }
            }

            // Soul Purpose
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = Color(0xFFDDD6FE).copy(alpha = 0.5f),
                tonalElevation = 1.dp
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "🔮 Soul Purpose",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF6D28D9)
                    )
                    Text(
                        text = interpretation.soulPurpose,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF5B21B6),
                        lineHeight = 20.sp
                    )
                }
            }
        }
    }
}
