package com.julesmeister.orbitandchill.ui.components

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
import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.service.AspectPatternInterpretationService

/**
 * Card component for displaying major aspect patterns
 */
@Composable
fun AspectPatternsCard(patterns: List<AspectPattern>) {
    if (patterns.isEmpty()) return

    var selectedPattern by remember { mutableStateOf<AspectPattern?>(null) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Major Aspect Patterns",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(start = 8.dp)
                ) {
                    Text(
                        text = "${patterns.size}",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondary,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Display each pattern
            patterns.forEach { pattern ->
                AspectPatternRow(
                    pattern = pattern,
                    onClick = { selectedPattern = pattern }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    // Show dialog when pattern is clicked
    selectedPattern?.let { pattern ->
        AspectPatternDialog(
            pattern = pattern,
            onDismiss = { selectedPattern = null }
        )
    }
}

/**
 * Row component for individual aspect pattern
 */
@Composable
fun AspectPatternRow(
    pattern: AspectPattern,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                // Pattern name with element/quality badge
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = pattern.name,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    // Element or Quality badge
                    val badgeText = pattern.element ?: pattern.quality
                    if (badgeText != null) {
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = getBadgeColor(pattern),
                            modifier = Modifier
                        ) {
                            Text(
                                text = badgeText,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Planets involved
                Text(
                    text = pattern.planets.joinToString(" • "),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Apex planet for T-Square
                if (pattern.apexPlanet != null) {
                    Text(
                        text = "Apex: ${pattern.apexPlanet}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Strength indicator
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = "Strength",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${(pattern.strength * 100).toInt()}%",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

/**
 * Get badge color based on element or quality
 */
@Composable
fun getBadgeColor(pattern: AspectPattern): androidx.compose.ui.graphics.Color {
    return AppColors.getElementOrQualityColor(pattern.element ?: pattern.quality)
        ?: MaterialTheme.colorScheme.primary
}

/**
 * Dialog for aspect pattern interpretation
 */
@Composable
fun AspectPatternDialog(
    pattern: AspectPattern,
    onDismiss: () -> Unit
) {
    val patternColor = getBadgeColor(pattern)

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = patternColor,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = pattern.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )

                    val badgeText = pattern.element ?: pattern.quality
                    if (badgeText != null) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = Color.White.copy(alpha = 0.2f)
                        ) {
                            Text(
                                text = badgeText,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Planets involved
                Text(
                    text = pattern.planets.joinToString(" • "),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.9f)
                )

                // Apex planet for T-Square
                if (pattern.apexPlanet != null) {
                    Text(
                        text = "Focal Point: ${pattern.apexPlanet}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        },
        content = { visible ->
            AnimatedBubble(
                color = Color(0xFFF8F9FA),
                delay = 100,
                straightEdgeOnLeft = false,
                dialogVisible = visible
            ) {
                Text(
                    text = AspectPatternInterpretationService.getPatternInterpretation(pattern),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF1A1A2E)
                )
            }

            AnimatedBubble(
                color = Color(0xFFDBEAFE),
                delay = 200,
                straightEdgeOnLeft = true,
                dialogVisible = visible
            ) {
                Text(
                    text = "Pattern Strength: ${(pattern.strength * 100).toInt()}%",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF1A1A2E)
                )
            }
        }
    )
}
