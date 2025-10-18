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
import com.julesmeister.orbitandchill.ui.components.AspectShapeIcon

/**
 * Transit aspect row for list view
 * Follows the same split-button style as AspectsTable
 */
@Composable
fun TransitAspectRow(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    onClick: () -> Unit = {}
) {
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
            // Left section: Transit planet → Natal planet (70% width)
            Surface(
                modifier = Modifier
                    .weight(0.7f)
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
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Transiting planet glyph with dashed ring
                    val transitPlanetGlyph = getPlanetGlyph(transitAspect.transitingPlanet)
                    val transitPlanetColor = getPlanetColor(transitAspect.transitingPlanet)
                    if (transitPlanetGlyph.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .drawBehind {
                                    drawCircle(
                                        color = transitPlanetColor,
                                        radius = size.minDimension / 2,
                                        style = Stroke(
                                            width = 2.dp.toPx(),
                                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 2.dp.toPx()), 0f)
                                        )
                                    )
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = transitPlanetGlyph,
                                style = MaterialTheme.typography.bodyMedium,
                                color = transitPlanetColor,
                                fontSize = 14.sp
                            )
                        }
                    }

                    // Transiting planet name
                    Text(
                        text = transitAspect.transitingPlanet.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    // Aspect shape icon instead of arrow
                    val aspectShapeColor = when (transitAspect.aspectType.lowercase()) {
                        "conjunction" -> androidx.compose.ui.graphics.Color(0xFFFFD700)  // Gold
                        "opposition" -> androidx.compose.ui.graphics.Color(0xFFFF6B6B)   // Red
                        "trine" -> androidx.compose.ui.graphics.Color(0xFF4ECDC4)        // Teal
                        "square" -> androidx.compose.ui.graphics.Color(0xFFFF8C00)       // Orange
                        "sextile" -> androidx.compose.ui.graphics.Color(0xFF9B59B6)      // Purple
                        else -> androidx.compose.ui.graphics.Color(0xFF666666)
                    }
                    AspectShapeIcon(
                        aspectType = transitAspect.aspectType,
                        color = aspectShapeColor,
                        size = 18.dp
                    )

                    // Natal planet name
                    Text(
                        text = transitAspect.natalPlanet.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    // Natal planet glyph with dashed ring
                    val natalPlanetGlyph = getPlanetGlyph(transitAspect.natalPlanet)
                    val natalPlanetColor = getPlanetColor(transitAspect.natalPlanet)
                    if (natalPlanetGlyph.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .drawBehind {
                                    drawCircle(
                                        color = natalPlanetColor,
                                        radius = size.minDimension / 2,
                                        style = Stroke(
                                            width = 2.dp.toPx(),
                                            pathEffect = PathEffect.dashPathEffect(floatArrayOf(4.dp.toPx(), 2.dp.toPx()), 0f)
                                        )
                                    )
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = natalPlanetGlyph,
                                style = MaterialTheme.typography.bodyMedium,
                                color = natalPlanetColor,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            // Middle section: Aspect type (color coded with pastel colors)
            Surface(
                modifier = Modifier
                    .weight(0.4f)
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

            // Right section: Orb and status
            Surface(
                modifier = Modifier
                    .weight(0.3f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,      // Slightly sharp on connecting side
                    bottomStart = 4.dp,   // Slightly sharp on connecting side
                    topEnd = 16.dp,
                    bottomEnd = 16.dp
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
        }
    }
}
