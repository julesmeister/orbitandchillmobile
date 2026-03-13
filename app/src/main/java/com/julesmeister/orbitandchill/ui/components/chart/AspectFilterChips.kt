package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/** Aspect type definitions with associated colors. */
val ASPECT_DATA = listOf(
    "conjunction" to androidx.compose.ui.graphics.Color(0xFFFFD700),  // Gold
    "opposition" to androidx.compose.ui.graphics.Color(0xFFFF6B6B),   // Red
    "trine" to androidx.compose.ui.graphics.Color(0xFF4ECDC4),        // Teal
    "square" to androidx.compose.ui.graphics.Color(0xFFFF8C00),       // Orange
    "sextile" to androidx.compose.ui.graphics.Color(0xFF9B59B6)       // Purple
)

/** Planet key-label pairs for filter chips. */
val PLANET_DATA = listOf(
    "sun" to "Sun",
    "moon" to "Moon",
    "mercury" to "Mercury",
    "venus" to "Venus",
    "mars" to "Mars",
    "jupiter" to "Jupiter",
    "saturn" to "Saturn",
    "uranus" to "Uranus",
    "neptune" to "Neptune",
    "pluto" to "Pluto"
)

/**
 * Helper: Simple filter chip with a circle icon.
 */
@Composable
internal fun SimpleFilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    iconColor: androidx.compose.ui.graphics.Color
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        modifier = Modifier.height(28.dp),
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
 * Get planet color from ChartConstants.
 */
internal fun getPlanetColorFromConstants(planetKey: String): androidx.compose.ui.graphics.Color {
    val hexColor = com.julesmeister.orbitandchill.service.PLANET_COLORS[planetKey] ?: "#808080"
    return androidx.compose.ui.graphics.Color(android.graphics.Color.parseColor(hexColor))
}

/**
 * Clear All aspects chip.
 */
@Composable
internal fun ClearAllAspectsChip(onClear: () -> Unit) {
    FilterChip(
        selected = false,
        onClick = onClear,
        modifier = Modifier.height(28.dp),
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
}

/**
 * Celestial aspects filter chip (Lilith, Chiron, Nodes, etc.).
 */
@Composable
internal fun CelestialFilterChip(
    showCelestialAspects: Boolean,
    onCelestialAspectsChanged: (Boolean) -> Unit
) {
    FilterChip(
        selected = showCelestialAspects,
        onClick = { onCelestialAspectsChanged(!showCelestialAspects) },
        modifier = Modifier.height(28.dp),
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
}

/**
 * Matrix of Destiny view toggle chip.
 */
@Composable
internal fun MatrixViewChip(
    showMatrixView: Boolean,
    onMatrixViewChanged: (Boolean) -> Unit
) {
    FilterChip(
        selected = showMatrixView,
        onClick = { onMatrixViewChanged(!showMatrixView) },
        modifier = Modifier.height(28.dp),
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
                val points = 8
                val outerRadius = radius
                val innerRadius = radius * 0.4f

                val path = androidx.compose.ui.graphics.Path()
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
}

/**
 * All Planets / Clear Planets toggle chip.
 */
@Composable
internal fun AllPlanetsToggleChip(
    selectedPlanets: Set<String>,
    onPlanetsChanged: (Set<String>) -> Unit
) {
    val allSelected = selectedPlanets.size == PLANET_DATA.size

    FilterChip(
        selected = allSelected,
        onClick = {
            if (allSelected) {
                onPlanetsChanged(emptySet())
            } else {
                onPlanetsChanged(PLANET_DATA.map { it.first }.toSet())
            }
        },
        modifier = Modifier.height(28.dp),
        label = {
            Text(
                text = if (allSelected) "Clear Planets" else "All Planets",
                style = MaterialTheme.typography.labelMedium
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                modifier = Modifier.size(16.dp)
            )
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
            selectedLabelColor = MaterialTheme.colorScheme.onSurface,
            containerColor = androidx.compose.ui.graphics.Color.Transparent,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = if (allSelected) {
            FilterChipDefaults.filterChipBorder(
                enabled = true,
                selected = true
            )
        } else null
    )
}
