package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.AspectGlyphDisplay
import com.julesmeister.orbitandchill.ui.components.CenteredAspectShapeIcon
import com.julesmeister.orbitandchill.ui.components.qualities.SplitButtonRow
import com.julesmeister.orbitandchill.ui.components.qualities.SplitSection
import com.julesmeister.orbitandchill.ui.components.qualities.getRowDimensions
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Row displaying a single synastry aspect with planet glyphs and aspect info
 */
@Composable
fun SynastryAspectRow(
    person1Name: String,
    person2Name: String,
    aspect: SynastryAspect,
    score: Int = 0,
    onClick: () -> Unit = {}
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED

    val aspectColors = com.julesmeister.orbitandchill.ui.components.getAspectColors(aspect.aspect)
    val dims = getRowDimensions(isTablet)

    SplitButtonRow(
        dims = dims,
        onClick = onClick,
        sections = listOf(
            // Left section: Planet pair with person names (55%)
            SplitSection(
                weight = 0.55f,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = if (isTablet) 12.dp else 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = if (isTablet) Arrangement.spacedBy(6.dp) else Arrangement.SpaceEvenly
                ) {
                    AspectGlyphDisplay(
                        planetName = aspect.person1Planet,
                        size = if (isTablet) 24.dp else 20.dp,
                        showLabel = false
                    )
                    if (isTablet) {
                        Column(horizontalAlignment = Alignment.Start) {
                            Text(
                                text = aspect.person1Planet,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = person1Name.take(10),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 9.sp
                            )
                        }
                    }
                    CenteredAspectShapeIcon(
                        aspectType = aspect.aspect,
                        size = if (isTablet) 16.dp else 14.dp
                    )
                    if (isTablet) {
                        Column(horizontalAlignment = Alignment.Start) {
                            Text(
                                text = aspect.person2Planet,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = person2Name.take(10),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                fontSize = 9.sp
                            )
                        }
                    }
                    AspectGlyphDisplay(
                        planetName = aspect.person2Planet,
                        size = if (isTablet) 24.dp else 20.dp,
                        showLabel = false
                    )
                }
            },

            // Middle section: Aspect type
            SplitSection(
                weight = 0.4f,
                color = aspectColors.first,
                tonalElevation = 0.dp
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = aspect.aspect.capitalizedFirst(),
                        style = if (isTablet) MaterialTheme.typography.labelMedium else MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = aspectColors.second
                    )
                }
            },

            // Third section: Orb
            SplitSection(
                weight = 0.2f,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${String.format("%.1f", aspect.orb)}°",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            },

            // Fourth section: Score
            SplitSection(
                weight = 0.2f,
                color = when {
                    score > 0 -> AppColors.PositiveScore.copy(alpha = 0.15f)
                    score < 0 -> AppColors.NegativeScore.copy(alpha = 0.15f)
                    else -> MaterialTheme.colorScheme.surfaceContainerHigh
                }
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (score >= 0) "+$score" else "$score",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = when {
                            score > 0 -> AppColors.PositiveScore
                            score < 0 -> AppColors.NegativeScore
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
            }
        )
    )
}
