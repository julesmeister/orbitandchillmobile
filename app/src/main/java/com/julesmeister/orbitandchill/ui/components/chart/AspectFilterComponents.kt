package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Helper: Simple filter chip with circle icon
 */
@Composable
private fun SimpleFilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    iconColor: androidx.compose.ui.graphics.Color
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium
            )
        },
        leadingIcon = {
            Box(
                modifier = Modifier
                    .size(14.dp)
                    .background(
                        color = iconColor,
                        shape = CircleShape
                    )
            )
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = iconColor.copy(alpha = 0.3f),
            selectedLabelColor = MaterialTheme.colorScheme.onSurface,
            containerColor = androidx.compose.ui.graphics.Color.Transparent,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = if (selected) {
            FilterChipDefaults.filterChipBorder(
                enabled = true,
                selected = true
            )
        } else null
    )
}

/**
 * Aspect filter buttons with counts displayed as badges
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AspectFilterButtons(
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    showNatalAspects: Boolean = true,
    onNatalAspectsChanged: (Boolean) -> Unit = {},
    showCelestialAspects: Boolean = false,
    onCelestialAspectsChanged: (Boolean) -> Unit = {},
    showMatrixView: Boolean = false,
    onMatrixViewChanged: (Boolean) -> Unit = {},
    isTransitView: Boolean = false,
    aspectCounts: Map<String, Int> = emptyMap(),
    hideNonMatrixFilters: Boolean = false  // NEW: Hide all filters except Matrix toggle
) {
    val aspectData = listOf(
        "conjunction" to androidx.compose.ui.graphics.Color(0xFFFFD700),  // Gold
        "opposition" to androidx.compose.ui.graphics.Color(0xFFFF6B6B),   // Red
        "trine" to androidx.compose.ui.graphics.Color(0xFF4ECDC4),        // Teal
        "square" to androidx.compose.ui.graphics.Color(0xFFFF8C00),       // Orange
        "sextile" to androidx.compose.ui.graphics.Color(0xFF9B59B6)       // Purple
    )

    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Only show non-Matrix filters when Matrix view is not active
        if (!hideNonMatrixFilters) {
            // Clear All button with pastel background
            FilterChip(
                selected = false,
                onClick = {
                    onAspectsChanged(emptySet())
                },
                label = {
                    Text(
                        text = "Clear All",
                        style = MaterialTheme.typography.labelMedium
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Clear all aspects",
                        modifier = Modifier.size(16.dp)
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f),
                    labelColor = MaterialTheme.colorScheme.onErrorContainer
                ),
                border = null
            )

            // Natal aspects filter - only show in transit view
            if (isTransitView) {
                SimpleFilterChip(
                    selected = showNatalAspects,
                    onClick = { onNatalAspectsChanged(!showNatalAspects) },
                    label = "Natal",
                    iconColor = androidx.compose.ui.graphics.Color(0xFF6B7280)
                )
            }

            // Celestial aspects filter (Lilith, Chiron, Nodes, etc.)
            FilterChip(
                selected = showCelestialAspects,
                onClick = {
                    onCelestialAspectsChanged(!showCelestialAspects)
                },
            label = {
                Text(
                    text = "Celestial",
                    style = MaterialTheme.typography.labelMedium
                )
            },
            leadingIcon = {
                // Star icon using Canvas
                androidx.compose.foundation.Canvas(modifier = Modifier.size(14.dp)) {
                    val canvasSize = size.minDimension
                    val center = androidx.compose.ui.geometry.Offset(canvasSize / 2, canvasSize / 2)
                    val outerRadius = canvasSize * 0.5f
                    val innerRadius = canvasSize * 0.2f
                    val points = 5

                    val path = androidx.compose.ui.graphics.Path()
                    for (i in 0 until points * 2) {
                        val angle = (i * Math.PI / points - Math.PI / 2).toFloat()
                        val radius = if (i % 2 == 0) outerRadius else innerRadius
                        val x = center.x + radius * kotlin.math.cos(angle)
                        val y = center.y + radius * kotlin.math.sin(angle)
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()

                    drawPath(
                        path = path,
                        color = androidx.compose.ui.graphics.Color(0xFF8B5CF6)
                    )
                }
            },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = androidx.compose.ui.graphics.Color(0xFF8B5CF6).copy(alpha = 0.3f),
                selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                containerColor = androidx.compose.ui.graphics.Color.Transparent,
                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            border = if (showCelestialAspects) {
                FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = true
                )
            } else {
                null
            }
        )
        } // End of !hideNonMatrixFilters block

        // Matrix of Destiny view toggle - always shown
        FilterChip(
            selected = showMatrixView,
            onClick = {
                onMatrixViewChanged(!showMatrixView)
            },
            label = {
                Text(
                    text = "Matrix",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (showMatrixView) FontWeight.Bold else FontWeight.Normal
                )
            },
            leadingIcon = {
                // Octagram icon using Canvas
                androidx.compose.foundation.Canvas(modifier = Modifier.size(14.dp)) {
                    val canvasSize = size.minDimension
                    val center = androidx.compose.ui.geometry.Offset(canvasSize / 2, canvasSize / 2)
                    val radius = canvasSize * 0.4f

                    // Draw simple octagram (8-pointed star)
                    val path = androidx.compose.ui.graphics.Path()
                    val points = 8
                    val outerRadius = radius
                    val innerRadius = radius * 0.4f

                    for (i in 0 until points * 2) {
                        val angle = (i * Math.PI / points - Math.PI / 2).toFloat()
                        val r = if (i % 2 == 0) outerRadius else innerRadius
                        val x = center.x + r * kotlin.math.cos(angle)
                        val y = center.y + r * kotlin.math.sin(angle)
                        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                    }
                    path.close()

                    drawPath(
                        path = path,
                        color = androidx.compose.ui.graphics.Color(0xFFFF6B9D)
                    )
                }
            },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = androidx.compose.ui.graphics.Color(0xFFFF6B9D).copy(alpha = 0.3f),
                selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                containerColor = androidx.compose.ui.graphics.Color.Transparent,
                labelColor = MaterialTheme.colorScheme.onSurfaceVariant
            ),
            border = if (showMatrixView) {
                FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = true
                )
            } else {
                null
            }
        )

        // Only show aspect filter buttons when Matrix view is not active
        if (!hideNonMatrixFilters) {
            aspectData.forEach { (aspectName, aspectColor) ->
                FilterChip(
                selected = aspectName in selectedAspects,
                onClick = {
                    val newSelection = if (aspectName in selectedAspects) {
                        selectedAspects - aspectName
                    } else {
                        selectedAspects + aspectName
                    }
                    onAspectsChanged(newSelection)
                },
                label = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = aspectName.replaceFirstChar { it.uppercase() },
                            style = MaterialTheme.typography.labelMedium
                        )
                        val count = aspectCounts[aspectName] ?: 0
                        if (count > 0) {
                            Box(
                                modifier = Modifier
                                    .size(22.dp)
                                    .background(
                                        color = if (aspectName in selectedAspects)
                                            aspectColor.copy(alpha = 0.6f)
                                        else
                                            MaterialTheme.colorScheme.surfaceVariant,
                                        shape = CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = count.toString(),
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = if (aspectName in selectedAspects)
                                        MaterialTheme.colorScheme.onSurface
                                    else
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                },
                leadingIcon = {
                    AspectShapeIcon(aspectType = aspectName, color = aspectColor)
                },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = aspectColor.copy(alpha = 0.3f),
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface,
                    containerColor = androidx.compose.ui.graphics.Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),
                border = if (aspectName in selectedAspects) {
                    FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = true
                    )
                } else {
                    null  // No border when unselected
                }
            )
            }
        } // End of !hideNonMatrixFilters block for aspects
    }
}

/**
 * Displays a geometric shape icon representing an aspect type
 */
@Composable
fun AspectShapeIcon(
    aspectType: String,
    color: androidx.compose.ui.graphics.Color,
    size: Dp = 14.dp
) {
    androidx.compose.foundation.Canvas(
        modifier = Modifier.size(size)
    ) {
        val canvasSize = size.toPx()
        val center = androidx.compose.ui.geometry.Offset(canvasSize / 2, canvasSize / 2)
        val shapeSize = canvasSize * 0.7f

        when (aspectType.lowercase()) {
            "square" -> {
                // Draw square
                val halfSize = shapeSize / 2
                drawRect(
                    color = color,
                    topLeft = androidx.compose.ui.geometry.Offset(center.x - halfSize, center.y - halfSize),
                    size = androidx.compose.ui.geometry.Size(shapeSize, shapeSize)
                )
            }
            "trine" -> {
                // Draw triangle (pointing up)
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(center.x, center.y - shapeSize * 0.577f)  // top
                    lineTo(center.x - shapeSize * 0.5f, center.y + shapeSize * 0.289f)  // bottom left
                    lineTo(center.x + shapeSize * 0.5f, center.y + shapeSize * 0.289f)  // bottom right
                    close()
                }
                drawPath(
                    path = path,
                    color = color
                )
            }
            "sextile" -> {
                // Draw hexagon
                val path = androidx.compose.ui.graphics.Path()
                for (i in 0 until 6) {
                    val angle = (i * 60f - 90f) * Math.PI.toFloat() / 180f
                    val x = center.x + shapeSize * kotlin.math.cos(angle) * 0.5f
                    val y = center.y + shapeSize * kotlin.math.sin(angle) * 0.5f
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                path.close()
                drawPath(
                    path = path,
                    color = color
                )
            }
            "conjunction", "opposition" -> {
                // Draw circle
                drawCircle(
                    color = color,
                    radius = shapeSize * 0.4f,
                    center = center
                )
            }
            else -> {
                // Draw diamond for other aspects
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(center.x, center.y - shapeSize * 0.5f)  // top
                    lineTo(center.x + shapeSize * 0.5f, center.y)  // right
                    lineTo(center.x, center.y + shapeSize * 0.5f)  // bottom
                    lineTo(center.x - shapeSize * 0.5f, center.y)  // left
                    close()
                }
                drawPath(
                    path = path,
                    color = color
                )
            }
        }
    }
}
