package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetGlyph
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetColor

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
    // Get color for aspect type
    val aspectColors = com.julesmeister.orbitandchill.ui.components.getAspectColors(aspect.aspect)

    // Get aspect shape color
    val aspectShapeColor = when (aspect.aspect.lowercase()) {
        "conjunction" -> Color(0xFFFFD700)  // Gold
        "opposition" -> Color(0xFFFF6B6B)   // Red
        "trine" -> Color(0xFF4ECDC4)        // Teal
        "square" -> Color(0xFFFF8C00)       // Orange
        "sextile" -> Color(0xFF9B59B6)      // Purple
        else -> Color(0xFF666666)
    }

    // M3 Split Button style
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
            // Left section: Planet pair with person names (reduced to make room for score)
            Surface(
                modifier = Modifier
                    .weight(0.55f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    bottomStart = 16.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Person 1 planet with glyph
                    val planet1Glyph = getPlanetGlyph(aspect.person1Planet)
                    val planet1Color = getPlanetColor(aspect.person1Planet)
                    if (planet1Glyph.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .drawBehind {
                                    drawCircle(
                                        color = planet1Color,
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
                                text = planet1Glyph,
                                style = MaterialTheme.typography.bodySmall,
                                color = planet1Color,
                                fontSize = 12.sp
                            )
                        }
                    }

                    // Planet 1 name with person label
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

                    // Aspect shape icon
                    com.julesmeister.orbitandchill.ui.components.AspectShapeIcon(
                        aspectType = aspect.aspect,
                        color = aspectShapeColor,
                        size = 16.dp
                    )

                    // Planet 2 name with person label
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

                    // Person 2 planet glyph
                    val planet2Glyph = getPlanetGlyph(aspect.person2Planet)
                    val planet2Color = getPlanetColor(aspect.person2Planet)
                    if (planet2Glyph.isNotEmpty()) {
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .drawBehind {
                                    drawCircle(
                                        color = planet2Color,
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
                                text = planet2Glyph,
                                style = MaterialTheme.typography.bodySmall,
                                color = planet2Color,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            // Middle section: Aspect type
            Surface(
                modifier = Modifier
                    .weight(0.4f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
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
                        text = aspect.aspect.replaceFirstChar { it.uppercase() },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = aspectColors.second
                    )
                }
            }

            // Third section: Orb
            Surface(
                modifier = Modifier
                    .weight(0.2f)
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
            }

            // Fourth section: Score
            Surface(
                modifier = Modifier
                    .weight(0.2f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 16.dp,
                    bottomEnd = 16.dp
                ),
                color = when {
                    score > 0 -> Color(0xFF15803D).copy(alpha = 0.15f)
                    score < 0 -> Color(0xFF991B1B).copy(alpha = 0.15f)
                    else -> MaterialTheme.colorScheme.surfaceContainerHigh
                },
                tonalElevation = 1.dp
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
                            score > 0 -> Color(0xFF15803D)
                            score < 0 -> Color(0xFF991B1B)
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                    )
                }
            }
        }
    }
}
