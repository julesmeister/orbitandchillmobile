@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.career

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
import com.julesmeister.orbitandchill.service.career.CareerResult

// ═════════════════════════════════════════════════════════════════════════════
// PODCAST-DERIVED CAREER CARDS
// New features from podcast transcripts
// ═════════════════════════════════════════════════════════════════════════════

// ── Saturn in Career Houses Card ───────────────────────────────────────────
// From Charlie Sheens Birth Chart.log - Saturn in 10th/6th house patterns

@Composable
internal fun SaturnCareerHousesCard(
    hasSaturnInTenth: Boolean,
    hasSaturnInSixth: Boolean,
    saturnTenthAnalysis: CareerResult.SaturnCareerHousesAnalysis.SaturnTenthAnalysis?,
    saturnSixthAnalysis: CareerResult.SaturnCareerHousesAnalysis.SaturnSixthAnalysis?,
    isNightChart: Boolean
) {
    // Only show if there's something to display
    if (!hasSaturnInTenth && !hasSaturnInSixth) return

    val saturnColor = Color(0xFF455A64)
    val warningColor = Color(0xFFE65100)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = saturnColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = warningColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.Warning,
                            contentDescription = null,
                            tint = warningColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "Career Pattern Alert",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Saturn in Career House${if (hasSaturnInTenth && hasSaturnInSixth) "s" else ""}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Saturn in 10th analysis
            saturnTenthAnalysis?.let { analysis ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = warningColor.copy(alpha = 0.08f)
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
                                imageVector = Icons.Default.TrendingDown,
                                contentDescription = null,
                                tint = warningColor,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "10th House Pattern: ${analysis.pattern}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = warningColor
                            )
                        }
                        Text(
                            text = analysis.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                        )
                        Text(
                            text = "Recovery: ${analysis.recoveryPotential}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Medium,
                            lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                        )
                    }
                }
            }

            // Saturn in 6th analysis
            saturnSixthAnalysis?.let { analysis ->
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = saturnColor.copy(alpha = 0.12f)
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
                                imageVector = Icons.Default.WorkOutline,
                                contentDescription = null,
                                tint = saturnColor,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = "6th House Pattern: ${analysis.pattern}",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = saturnColor
                            )
                        }
                        Text(
                            text = analysis.description,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                        )
                        Text(
                            text = "Recovery: ${analysis.recoveryPotential}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Medium,
                            lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                        )
                    }
                }
            }

            // Recovery guidance
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color(0xFF2E7D32).copy(alpha = 0.08f)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Healing,
                        contentDescription = null,
                        tint = Color(0xFF2E7D32),
                        modifier = Modifier.size(20.dp)
                    )
                    Column {
                        Text(
                            text = "Recovery Path",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF2E7D32)
                        )
                        val recoveryText = when {
                            hasSaturnInTenth -> saturnTenthAnalysis?.recoveryPotential ?: "Focus on rebuilding reputation through consistent work"
                            hasSaturnInSixth -> saturnSixthAnalysis?.recoveryPotential ?: "Health and routine improvements support career recovery"
                            else -> "Consistent effort leads to career stabilization"
                        }
                        Text(
                            text = recoveryText,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                        )
                    }
                }
            }

            if (isNightChart) {
                Text(
                    text = "Note: Night chart with Saturn in career house - this pattern is more manageable and often leads to wisdom through experience.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

// ── Recovery Calling Card ────────────────────────────────────────────────
// From saturn and neptune.log - Saturn-Neptune helping profession patterns

@Composable
internal fun RecoveryCallingCard(
    hasSaturnNeptuneContact: Boolean,
    aspectType: String,
    callingLevel: String,
    helpingProfessions: List<String>,
    personalRecoveryConnection: String,
    isDayChart: Boolean
) {
    if (!hasSaturnNeptuneContact) return

    val neptuneColor = Color(0xFF5E35B1)
    val saturnColor = Color(0xFF455A64)
    val callingColor = Color(0xFF00838F)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = callingColor.copy(alpha = 0.08f)
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = callingColor.copy(alpha = 0.18f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.VolunteerActivism,
                            contentDescription = null,
                            tint = callingColor,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = "Recovery Calling",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "$callingLevel • Saturn-Neptune $aspectType",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Your Story Becomes Your Service",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = callingColor
                    )
                    Text(
                        text = personalRecoveryConnection,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = MaterialTheme.typography.bodySmall.lineHeight
                    )
                }
            }

            if (helpingProfessions.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = callingColor.copy(alpha = 0.12f)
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
                                imageVector = Icons.Default.Work,
                                contentDescription = null,
                                tint = callingColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Aligned Career Paths",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = callingColor
                            )
                        }
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            helpingProfessions.forEach { profession ->
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = callingColor.copy(alpha = 0.15f)
                                ) {
                                    Text(
                                        text = profession,
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.Medium,
                                        color = callingColor,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (isDayChart) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = neptuneColor.copy(alpha = 0.08f)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lightbulb,
                            contentDescription = null,
                            tint = neptuneColor,
                            modifier = Modifier.size(20.dp)
                        )
                        Column {
                            Text(
                                text = "Day Chart Pattern",
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = neptuneColor
                            )
                            Text(
                                text = "Saturn-Neptune contact in a day chart creates strong drive to help others through structured, disciplined service. Your challenges become your teaching tools.",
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
