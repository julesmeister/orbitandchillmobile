package com.julesmeister.orbitandchill.ui.components.transit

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
import com.julesmeister.orbitandchill.service.*
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

// ═════════════════════════════════════════════════════════════════════════════
// MARS TRANSIT INJURY TRACKER CARD
// From 1st House Birth Chart Readings Livestream.log
// Tracks accident/injury risk during Mars transits to 1st house
// ═════════════════════════════════════════════════════════════════════════════

@Composable
fun MarsInjuryTrackerCard(
    analysis: MarsInjuryAnalysis
) {
    // Only show if there's elevated risk or natal pattern
    if (analysis.riskLevel == InjuryRiskLevel.LOW && !analysis.hasNatalMarsInFirst) return

    val marsColor = Color(0xFFD32F2F)
    val warningColor = Color(0xFFF57C00)
    val safeColor = Color(0xFF388E3C)

    val (riskColor, riskLabel, riskIcon) = when (analysis.riskLevel) {
        InjuryRiskLevel.HIGH -> Triple(marsColor, "HIGH RISK", Icons.Default.Warning)
        InjuryRiskLevel.MODERATE_HIGH -> Triple(warningColor, "ELEVATED RISK", Icons.Default.NotificationImportant)
        InjuryRiskLevel.MODERATE -> Triple(Color(0xFFFBC02D), "MODERATE RISK", Icons.Default.Info)
        InjuryRiskLevel.LOW -> Triple(safeColor, "STANDARD", Icons.Default.CheckCircle)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = riskColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header with risk level
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = riskColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = riskIcon,
                            contentDescription = null,
                            tint = riskColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "Mars Transit Injury Alert",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = riskLabel,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold,
                        color = riskColor
                    )
                }
            }

            // Current Mars position
            analysis.currentMarsSign?.let { sign ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = OrbitCardBg
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Place,
                            contentDescription = null,
                            tint = marsColor,
                            modifier = Modifier.size(20.dp)
                        )
                        Column {
                            Text(
                                text = "Current Mars Position",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Mars is in $sign ${analysis.currentMarsDegree?.let { "at ${String.format("%.1f", it)}°" } ?: ""}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            if (analysis.isMarsTransitingFirst) {
                                Text(
                                    text = "⚠️ Transiting your 1st house - extra caution advised",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    color = marsColor
                                )
                            }
                        }
                    }
                }
            }

            // Natal pattern indicator
            if (analysis.hasNatalMarsInFirst) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFF5E35B1).copy(alpha = 0.08f)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = null,
                            tint = Color(0xFF5E35B1),
                            modifier = Modifier.size(20.dp)
                        )
                        Column {
                            Text(
                                text = "Natal Mars in 1st House Pattern",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF5E35B1)
                            )
                            analysis.natalMarsPattern?.let { pattern ->
                                Text(
                                    text = pattern.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                                )
                            }
                        }
                    }
                }
            }

            // Active windows
            analysis.activeWindows.forEach { window ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (window.severity == "High") marsColor.copy(alpha = 0.12f) else warningColor.copy(alpha = 0.08f)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = if (window.severity == "High") Icons.Default.Error else Icons.Default.Schedule,
                                contentDescription = null,
                                tint = if (window.severity == "High") marsColor else warningColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = window.windowType,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = if (window.severity == "High") marsColor else warningColor
                            )
                        }
                        Text(
                            text = window.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                        )
                        if (window.specificRisk.isNotEmpty()) {
                            Text(
                                text = "Risk factor: ${window.specificRisk}",
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = "Duration: ${window.duration}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Warnings
            if (analysis.specificWarnings.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = marsColor.copy(alpha = 0.08f)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.WarningAmber,
                                contentDescription = null,
                                tint = marsColor,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "Specific Watch Points",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = marsColor
                            )
                        }
                        analysis.specificWarnings.take(3).forEach { warning ->
                            Column(
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = warning.type.replace("_", " "),
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = warning.description,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                                )
                                warning.examples.take(2).forEach { example ->
                                    Text(
                                        text = "• $example",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Protective guidance
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = safeColor.copy(alpha = 0.08f)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Shield,
                            contentDescription = null,
                            tint = safeColor,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Protective Guidance",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = safeColor
                        )
                    }
                    analysis.protectiveGuidance.specificActions.take(3).forEach { action ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = safeColor,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = action,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                            )
                        }
                    }
                }
            }
        }
    }
}
