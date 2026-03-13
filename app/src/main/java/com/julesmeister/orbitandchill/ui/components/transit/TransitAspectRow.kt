package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.getAspectColors
import com.julesmeister.orbitandchill.ui.components.AspectGlyphDisplay
import com.julesmeister.orbitandchill.ui.components.CenteredAspectShapeIcon
import com.julesmeister.orbitandchill.ui.components.qualities.SplitButtonRow
import com.julesmeister.orbitandchill.ui.components.qualities.SplitSection
import com.julesmeister.orbitandchill.ui.components.qualities.getRowDimensions
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Transit aspect row for list view
 * Follows the same split-button style as AspectsTable
 */
@Composable
fun TransitAspectRow(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    isTablet: Boolean = false,
    onClick: () -> Unit = {}
) {
    val score = com.julesmeister.orbitandchill.ui.components.calculateTransitAspectScore(
        transitAspect.aspectType,
        transitAspect.orb,
        transitAspect.applying
    )

    val aspectColors = getAspectColors(transitAspect.aspectType)
    val dims = getRowDimensions(isTablet)

    SplitButtonRow(
        dims = dims,
        onClick = onClick,
        sections = listOf(
            // Left section: Transit planet → Natal planet (60%)
            SplitSection(
                weight = 0.6f,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = if (isTablet) 16.dp else 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = if (isTablet) Arrangement.spacedBy(8.dp) else Arrangement.SpaceEvenly
                ) {
                    AspectGlyphDisplay(
                        planetName = transitAspect.transitingPlanet,
                        size = if (isTablet) 28.dp else 24.dp,
                        showLabel = false
                    )
                    if (isTablet) {
                        Text(
                            text = transitAspect.transitingPlanet.capitalizedFirst(),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    CenteredAspectShapeIcon(
                        aspectType = transitAspect.aspectType,
                        size = if (isTablet) 18.dp else 16.dp
                    )
                    if (isTablet) {
                        Text(
                            text = transitAspect.natalPlanet.capitalizedFirst(),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    AspectGlyphDisplay(
                        planetName = transitAspect.natalPlanet,
                        size = if (isTablet) 28.dp else 24.dp,
                        showLabel = false
                    )
                }
            },

            // Middle section: Aspect type (color coded)
            SplitSection(
                weight = 0.3f,
                color = aspectColors.first,
                tonalElevation = 0.dp
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = transitAspect.aspectType.capitalizedFirst(),
                        style = if (isTablet) MaterialTheme.typography.labelMedium else MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = aspectColors.second
                    )
                }
            },

            // Third section: Orb and status
            SplitSection(
                weight = 0.25f,
                color = MaterialTheme.colorScheme.surfaceContainerHigh
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${String.format("%.1f", transitAspect.orb)}°",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (transitAspect.applying) "Applying" else "Separating",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },

            // Fourth section: Score
            SplitSection(
                weight = 0.15f,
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
                        text = if (score > 0) "+$score" else score.toString(),
                        style = MaterialTheme.typography.labelMedium,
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
