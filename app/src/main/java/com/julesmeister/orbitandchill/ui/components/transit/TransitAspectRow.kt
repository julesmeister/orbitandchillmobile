package com.julesmeister.orbitandchill.ui.components.transit

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.components.getAspectColors
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetGlyph
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetColor
import com.julesmeister.orbitandchill.ui.components.chart.AspectShapeIcon
import com.julesmeister.orbitandchill.ui.components.AspectGlyphDisplay
import com.julesmeister.orbitandchill.ui.components.CenteredAspectShapeIcon
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

/**
 * Transit aspect row for list view
 * Follows the same split-button style as AspectsTable
 */
@Composable
fun TransitAspectRow(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    isTablet: Boolean = false,  // Passed from parent to avoid recalculation
    onClick: () -> Unit = {}
) {

    // Calculate transit aspect score
    val score = com.julesmeister.orbitandchill.ui.components.calculateTransitAspectScore(
        transitAspect.aspectType,
        transitAspect.orb,
        transitAspect.applying
    )

    // Get colors for aspect type
    val aspectColors = getAspectColors(transitAspect.aspectType)

    // M3 Split Button style with soft outer edges, sharper connecting edges
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            // Left section: Transit planet → Natal planet (60% width to make room for score)
            Surface(
                modifier = Modifier
                    .weight(0.6f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    bottomStart = 16.dp,
                    topEnd = 4.dp,      // Slightly sharp on connecting side
                    bottomEnd = 4.dp    // Slightly sharp on connecting side
                ),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = if (isTablet) 16.dp else 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = if (isTablet) {
                        Arrangement.spacedBy(8.dp)
                    } else {
                        Arrangement.SpaceEvenly  // Center glyphs on phone
                    }
                ) {
                    // Transiting planet - use reusable component
                    AspectGlyphDisplay(
                        planetName = transitAspect.transitingPlanet,
                        size = if (isTablet) 28.dp else 24.dp,
                        showLabel = false
                    )

                    // Transiting planet name - ONLY on tablet
                    if (isTablet) {
                        Text(
                            text = transitAspect.transitingPlanet.replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Aspect shape icon - centered
                    CenteredAspectShapeIcon(
                        aspectType = transitAspect.aspectType,
                        size = if (isTablet) 18.dp else 16.dp
                    )

                    // Natal planet name - ONLY on tablet
                    if (isTablet) {
                        Text(
                            text = transitAspect.natalPlanet.replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Natal planet - use reusable component
                    AspectGlyphDisplay(
                        planetName = transitAspect.natalPlanet,
                        size = if (isTablet) 28.dp else 24.dp,
                        showLabel = false
                    )
                }
            }

            // Middle section: Aspect type (color coded with pastel colors)
            Surface(
                modifier = Modifier
                    .weight(0.3f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,    // Slightly sharp on connecting sides
                    bottomStart = 4.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = aspectColors.first
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = transitAspect.aspectType.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = aspectColors.second
                    )
                }
            }

            // Third section: Orb and status
            Surface(
                modifier = Modifier
                    .weight(0.25f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 1.dp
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
            }

            // Fourth section: Score
            Surface(
                modifier = Modifier
                    .weight(0.15f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 16.dp,
                    bottomEnd = 16.dp
                ),
                color = when {
                    score > 0 -> androidx.compose.ui.graphics.Color(0xFF15803D).copy(alpha = 0.15f)  // Green
                    score < 0 -> androidx.compose.ui.graphics.Color(0xFF991B1B).copy(alpha = 0.15f)  // Red
                    else -> MaterialTheme.colorScheme.surfaceContainerHigh
                },
                tonalElevation = 1.dp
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
                            score > 0 -> androidx.compose.ui.graphics.Color(0xFF15803D)  // Green
                            score < 0 -> androidx.compose.ui.graphics.Color(0xFF991B1B)  // Red
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
            }
        }
    }
}
