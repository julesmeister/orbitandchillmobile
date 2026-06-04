package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.*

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
    hideNonMatrixFilters: Boolean = false,
    hideMatrixView: Boolean = false,
    clearAllLabel: String = "Clear Aspects",
    clearAllIcon: ImageVector = Icons.Default.Clear,
    restoreAspects: Set<String>? = null,
    selectedPlanets: Set<String> = setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto"),
    onPlanetsChanged: (Set<String>) -> Unit = {},
    horizontalPadding: androidx.compose.ui.unit.Dp = 16.dp,
    filtersVisible: Boolean = true,
    onFiltersVisibilityChanged: (() -> Unit)? = null
) {
    FlowRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = horizontalPadding, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(FilterSpacing.chipHorizontalGap),
        verticalArrangement = Arrangement.spacedBy(FilterSpacing.chipVerticalGap)
    ) {
        if (onFiltersVisibilityChanged != null) {
            EyeToggleChip(filtersVisible = filtersVisible, onClick = onFiltersVisibilityChanged)
        }

        if (!hideNonMatrixFilters) {
            // When restoreAspects is set and current selection is empty, chip acts as Restore
            val canRestore = restoreAspects != null && selectedAspects.isEmpty()
            ClearAllChip(
                onClear = {
                    if (canRestore) {
                        onAspectsChanged(restoreAspects!!)
                    } else {
                        onAspectsChanged(emptySet())
                    }
                },
                label = if (canRestore) "Restore" else clearAllLabel,
                icon = if (canRestore) Icons.Default.Restore else clearAllIcon
            )

            if (isTransitView) {
                SimpleFilterChip(
                    selected = showNatalAspects,
                    onClick = { onNatalAspectsChanged(!showNatalAspects) },
                    label = "Natal",
                    iconColor = Color(0xFF6B7280)
                )
            }

            CelestialFilterChip(
                showCelestialAspects = showCelestialAspects,
                onCelestialAspectsChanged = onCelestialAspectsChanged
            )
        }

        if (!hideMatrixView) {
            MatrixViewChip(
                showMatrixView = showMatrixView,
                onMatrixViewChanged = onMatrixViewChanged
            )
        }

        if (!hideNonMatrixFilters && filtersVisible) {
            AspectTypeFilterChips(
                selectedAspects = selectedAspects,
                onAspectsChanged = onAspectsChanged,
                aspectCounts = aspectCounts
            )

            AllPlanetsToggleChip(
                selectedPlanets = selectedPlanets,
                onPlanetsChanged = onPlanetsChanged
            )

            PlanetFilterChips(
                selectedPlanets = selectedPlanets,
                onPlanetsChanged = onPlanetsChanged,
                showGlyphs = false
            )
        }
    }
}

@Composable
internal fun SimpleFilterChip(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    iconColor: Color
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        modifier = Modifier.height(FilterSpacing.chipHeight),
        label = { Text(text = label, style = MaterialTheme.typography.labelMedium) },
        leadingIcon = {
            Box(modifier = Modifier.size(14.dp).background(color = iconColor, shape = CircleShape))
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = iconColor.copy(alpha = 0.3f),
            selectedLabelColor = MaterialTheme.colorScheme.onSurface,
            containerColor = Color.Transparent,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = if (selected) FilterChipDefaults.filterChipBorder(enabled = true, selected = true) else null
    )
}

@Composable
internal fun CelestialFilterChip(
    showCelestialAspects: Boolean,
    onCelestialAspectsChanged: (Boolean) -> Unit
) {
    FilterChip(
        selected = showCelestialAspects,
        onClick = { onCelestialAspectsChanged(!showCelestialAspects) },
        modifier = Modifier.height(FilterSpacing.chipHeight),
        label = { Text(text = "Celestial", style = MaterialTheme.typography.labelMedium) },
        leadingIcon = {
            Canvas(modifier = Modifier.size(14.dp)) {
                val canvasSize = size.minDimension
                val center = Offset(canvasSize / 2, canvasSize / 2)
                val outerRadius = canvasSize * 0.5f
                val innerRadius = canvasSize * 0.2f
                val path = Path()
                for (i in 0 until 10) {
                    val angle = (i * Math.PI / 5 - Math.PI / 2).toFloat()
                    val radius = if (i % 2 == 0) outerRadius else innerRadius
                    val x = center.x + radius * kotlin.math.cos(angle)
                    val y = center.y + radius * kotlin.math.sin(angle)
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                path.close()
                drawPath(path = path, color = Color(0xFF8B5CF6))
            }
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Color(0xFF8B5CF6).copy(alpha = 0.3f),
            selectedLabelColor = MaterialTheme.colorScheme.onSurface,
            containerColor = Color.Transparent,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = if (showCelestialAspects) FilterChipDefaults.filterChipBorder(enabled = true, selected = true) else null
    )
}

@Composable
internal fun MatrixViewChip(
    showMatrixView: Boolean,
    onMatrixViewChanged: (Boolean) -> Unit
) {
    FilterChip(
        selected = showMatrixView,
        onClick = { onMatrixViewChanged(!showMatrixView) },
        modifier = Modifier.height(FilterSpacing.chipHeight),
        label = {
            Text(
                text = "Matrix",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = if (showMatrixView) FontWeight.Bold else FontWeight.Normal
            )
        },
        leadingIcon = {
            Canvas(modifier = Modifier.size(14.dp)) {
                val canvasSize = size.minDimension
                val center = Offset(canvasSize / 2, canvasSize / 2)
                val outerRadius = canvasSize * 0.4f
                val innerRadius = outerRadius * 0.4f
                val path = Path()
                for (i in 0 until 16) {
                    val angle = (i * Math.PI / 8 - Math.PI / 2).toFloat()
                    val r = if (i % 2 == 0) outerRadius else innerRadius
                    val x = center.x + r * kotlin.math.cos(angle)
                    val y = center.y + r * kotlin.math.sin(angle)
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                path.close()
                drawPath(path = path, color = Color(0xFFFF6B9D))
            }
        },
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Color(0xFFFF6B9D).copy(alpha = 0.3f),
            selectedLabelColor = MaterialTheme.colorScheme.onSurface,
            containerColor = Color.Transparent,
            labelColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        border = if (showMatrixView) FilterChipDefaults.filterChipBorder(enabled = true, selected = true) else null
    )
}
