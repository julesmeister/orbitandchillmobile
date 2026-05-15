@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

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
import com.julesmeister.orbitandchill.service.lifestory.EnhancedEclipseInfo
import com.julesmeister.orbitandchill.ui.components.WavyDivider

/**
 * Enhanced Eclipse Card
 * Displays eclipse birth information and guidance
 * Shows connection between birth and eclipse cycles
 */

@Composable
internal fun EnhancedEclipseBirthCard(eclipse: EnhancedEclipseInfo) {
    if (!eclipse.isEclipseBirth && eclipse.eclipseType == "None") return

    val eclipseColor = when (eclipse.eclipseType) {
        "Solar" -> Color(0xFFF59E0B)
        "Lunar" -> Color(0xFF6366F1)
        else -> Color(0xFF8B5CF6)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = eclipseColor.copy(alpha = 0.06f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = eclipseColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(44.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = when (eclipse.eclipseType) {
                                "Solar" -> Icons.Default.BrightnessHigh
                                "Lunar" -> Icons.Default.Brightness2
                                else -> Icons.Default.AutoAwesome
                            },
                            contentDescription = null,
                            tint = eclipseColor,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Column {
                    Text(
                        text = when {
                            eclipse.isEclipseBirth -> "${eclipse.eclipseType} Eclipse Birth"
                            else -> "Born Near ${eclipse.eclipseType}"
                        },
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Your life and eclipses are connected",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            WavyDivider(
                color = eclipseColor.copy(alpha = 0.15f),
                amplitude = 2.dp,
                wavelength = 15.dp
            )

            // Base interpretation
            Text(
                text = eclipse.interpretation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Enhanced guidance for eclipse-born
            eclipse.eclipseGuidance?.let { guidance ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = eclipseColor.copy(alpha = 0.08f)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Life Event Pattern
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Your Eclipse Pattern",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = eclipseColor
                            )
                            Text(
                                text = guidance.lifeEventPattern,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        WavyDivider(
                            color = eclipseColor.copy(alpha = 0.1f),
                            amplitude = 1.5.dp,
                            wavelength = 12.dp
                        )

                        // Significant Transits
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "What to Watch For",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = eclipseColor
                            )
                            guidance.significantTransits.forEach { transit ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = "•",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = eclipseColor
                                    )
                                    Text(
                                        text = transit,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        WavyDivider(
                            color = eclipseColor.copy(alpha = 0.1f),
                            amplitude = 1.5.dp,
                            wavelength = 12.dp
                        )

                        // Advice
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Eclipse Season Guidance",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = eclipseColor
                            )
                            Text(
                                text = guidance.eclipseSeasonAdvice,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}
