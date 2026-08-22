package com.julesmeister.orbitandchill.ui.components.aspectdialog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.julesmeister.orbitandchill.data.AspectPattern
import com.julesmeister.orbitandchill.service.AspectPatternInterpretationService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.BaseAnimatedDialog
import com.julesmeister.orbitandchill.ui.components.DialogCloseButton
import com.julesmeister.orbitandchill.ui.components.OrbitAlphaTint
import com.julesmeister.orbitandchill.ui.components.OrbitInsightLifeTheme
import com.julesmeister.orbitandchill.ui.components.OrbitPanelNeutral
import com.julesmeister.orbitandchill.ui.components.OrbitPositiveDeep
import com.julesmeister.orbitandchill.ui.components.OrbitPositiveStrong
import com.julesmeister.orbitandchill.ui.components.OrbitScoreHarmoniousBg
import com.julesmeister.orbitandchill.ui.components.OrbitSpace10
import com.julesmeister.orbitandchill.ui.components.OrbitSpace16
import com.julesmeister.orbitandchill.ui.components.OrbitSpace4
import com.julesmeister.orbitandchill.ui.components.OrbitSpace8
import com.julesmeister.orbitandchill.ui.components.OrbitText22
import com.julesmeister.orbitandchill.ui.components.OrbitText24
import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import com.julesmeister.orbitandchill.ui.components.OrbitWhite80
import com.julesmeister.orbitandchill.ui.components.OrbitRadius6

/**
 * Dialog for aspect pattern details with bubble style matching AspectInfoDialog.
 */
@Composable
fun AspectPatternInfoDialog(
    pattern: AspectPattern,
    onDismiss: () -> Unit
) {
    val interpretation = AspectPatternInterpretationService.getPatternInterpretation(pattern)

    // Get badge color
    val badgeColor = AppColors.getElementOrQualityColor(pattern.element ?: pattern.quality)
        ?: OrbitInsightLifeTheme

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = badgeColor,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(OrbitSpace8)
                ) {
                    Text(
                        text = pattern.name,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = OrbitWhite
                    )

                    // Element/Quality badge
                    val badgeText = pattern.element ?: pattern.quality
                    if (badgeText != null) {
                        Surface(
                            shape = RoundedCornerShape(OrbitRadius6),
                            color = OrbitWhite.copy(alpha = OrbitAlphaTint)
                        ) {
                            Text(
                                text = badgeText,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold,
                                color = OrbitWhite,
                                modifier = Modifier.padding(horizontal = OrbitSpace8, vertical = OrbitSpace4)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(OrbitSpace4))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(OrbitSpace16)
                ) {
                    Text(
                        text = "Planets: ${pattern.planets.joinToString(", ")}",
                        style = MaterialTheme.typography.titleMedium,
                        color = OrbitWhite80
                    )
                }

                // Apex planet for T-Square
                if (pattern.apexPlanet != null) {
                    Spacer(modifier = Modifier.height(OrbitSpace4))
                    Text(
                        text = "Focal Point: ${pattern.apexPlanet}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = OrbitWhite
                    )
                }
            }

            DialogCloseButton(
                onClick = onClose,
                tint = closeButtonTint,
                backgroundColor = badgeColor
            )
        },
        content = { visible ->
            // Main interpretation bubble
            if (interpretation.isNotEmpty()) {
                AnimatedBubble(
                    modifier = Modifier.fillMaxWidth(),
                    color = OrbitPanelNeutral,
                    delay = 100,
                    straightEdgeOnLeft = false,
                    dialogVisible = visible
                ) {
                    Text(
                        text = interpretation,
                        style = MaterialTheme.typography.bodyLarge,
                        color = AppColors.ZodiacText,
                        lineHeight = OrbitText24
                    )
                }
            }

            // Strength explanation bubble
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = OrbitScoreHarmoniousBg,
                delay = if (interpretation.isNotEmpty()) 200 else 100,
                straightEdgeOnLeft = if (interpretation.isNotEmpty()) true else false,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace10)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(OrbitSpace8),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${(pattern.strength * 100).toInt()}%",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = OrbitPositiveStrong
                        )
                        Text(
                            text = "\u2B50 Pattern Strength",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = OrbitPositiveStrong
                        )
                    }
                    Text(
                        text = buildString {
                            append("This ${pattern.name} has a strength of ${(pattern.strength * 100).toInt()}%. ")
                            when {
                                pattern.strength >= 0.8 -> append("This is a very strong pattern, indicating a dominant theme in your chart that significantly shapes your life experiences and personality.")
                                pattern.strength >= 0.6 -> append("This is a moderately strong pattern with notable influence on your chart dynamics and life path.")
                                else -> append("This pattern has a subtle but meaningful influence on your overall chart interpretation.")
                            }
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = OrbitPositiveDeep,
                        lineHeight = OrbitText22
                    )
                }
            }

            // Bottom spacing
            Spacer(modifier = Modifier.height(OrbitSpace16))
        }
    )
}
