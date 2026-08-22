package com.julesmeister.orbitandchill.ui.components.aspectdialog

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.ArchetypeCategory
import com.julesmeister.orbitandchill.service.AspectArchetypeService
import com.julesmeister.orbitandchill.service.DetectedArchetype
import com.julesmeister.orbitandchill.ui.components.OrbitAlphaSoft
import com.julesmeister.orbitandchill.ui.components.OrbitInsightLifeDirection
import com.julesmeister.orbitandchill.ui.components.OrbitLineHeight16
import com.julesmeister.orbitandchill.ui.components.OrbitLineHeight18
import com.julesmeister.orbitandchill.ui.components.OrbitRadius16
import com.julesmeister.orbitandchill.ui.components.OrbitSpace12
import com.julesmeister.orbitandchill.ui.components.OrbitSpace16
import com.julesmeister.orbitandchill.ui.components.OrbitSpace2
import com.julesmeister.orbitandchill.ui.components.OrbitSpace20
import com.julesmeister.orbitandchill.ui.components.OrbitSpace4
import com.julesmeister.orbitandchill.ui.components.OrbitSpace8
import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import com.julesmeister.orbitandchill.ui.components.OrbitDashboardCard

@Composable
fun AspectArchetypeCard(
    archetypes: List<DetectedArchetype>,
    onArchetypeClick: (DetectedArchetype) -> Unit = {}
) {
    if (archetypes.isEmpty()) return

    OrbitDashboardCard(
        label = "Aspect Archetypes",
        labelColor = OrbitInsightLifeDirection,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = OrbitSpace20, vertical = OrbitSpace12),
            verticalArrangement = Arrangement.spacedBy(OrbitSpace8)
        ) {
            archetypes.forEach { archetype ->
                ArchetypeItem(
                    archetype = archetype,
                    onClick = { onArchetypeClick(archetype) }
                )
            }
        }
    }
}

/**
 * Individual archetype item - minimal row design like Planetary Joys
 */
@Composable
private fun ArchetypeItem(
    archetype: DetectedArchetype,
    onClick: () -> Unit
) {
    val categoryColor = getCategoryColor(archetype.category)
    val maxScore = 20f // Maximum possible score for normalization
    val strength = (archetype.score.toFloat() / maxScore).coerceIn(0f, 1f)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = OrbitSpace8),
        horizontalArrangement = Arrangement.spacedBy(OrbitSpace12),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(OrbitSpace2)
        ) {
            Text(
                text = archetype.name,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = categoryColor
            )
            Text(
                text = archetype.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Strength bar
        LinearProgressIndicator(
            progress = { strength },
            modifier = Modifier.width(60.dp).height(6.dp),
            color = categoryColor,
            trackColor = categoryColor.copy(alpha = OrbitAlphaSoft),
            strokeCap = StrokeCap.Round
        )
    }
}

/**
 * Dialog showing archetype details with contributing aspects
 */
@Composable
fun ArchetypeDetailDialog(
    archetype: DetectedArchetype,
    chartData: com.julesmeister.orbitandchill.data.NatalChartData? = null,
    onDismiss: () -> Unit
) {
    val categoryColor = getCategoryColor(archetype.category)
    val planetPositions = chartData?.planets?.associateBy { it.name.lowercase() }

    androidx.compose.ui.window.Dialog(
        onDismissRequest = onDismiss
    ) {
        Surface(
            shape = RoundedCornerShape(OrbitRadius16),
            color = OrbitWhite,
            tonalElevation = 0.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(OrbitSpace16)
        ) {
            Column(
                modifier = Modifier.padding(OrbitSpace20),
                verticalArrangement = Arrangement.spacedBy(OrbitSpace12)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = archetype.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = categoryColor
                        )
                        Text(
                            text = getCategoryLabel(archetype.category),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                MaterialTheme.colorScheme.onSurface.copy(alpha = OrbitAlphaSoft),
                                CircleShape
                            )
                    ) {
                        Icon(Icons.Default.Close, contentDescription = "Close")
                    }
                }

                // Description
                Text(
                    text = archetype.description,
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = OrbitLineHeight16
                )

                // Strength bar
                Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace4)) {
                    Text(
                        text = "Strength:",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold
                    )
                    val maxScore = 20f
                    val strength = (archetype.score.toFloat() / maxScore).coerceIn(0f, 1f)
                    LinearProgressIndicator(
                        progress = { strength },
                        modifier = Modifier.fillMaxWidth().height(8.dp),
                        color = categoryColor,
                        trackColor = categoryColor.copy(alpha = OrbitAlphaSoft),
                        strokeCap = StrokeCap.Round
                    )
                    Text(
                        text = "Based on ${archetype.matchingAspects.size} matching aspect${if (archetype.matchingAspects.size != 1) "s" else ""} in your chart. Score weighted by: pattern importance, orb tightness (tighter = higher), applying vs separating, aspect type (conjunction/square/opposition > trine/sextile), planet dignity (ruling/exaltation boost, detriment/fall reduce), and house placement (certain houses amplify/diminish). Higher strength = stronger, more precise aspect support.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = OrbitLineHeight18
                    )
                }

                WavyLine(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = OrbitSpace8),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = OrbitAlphaSoft),
                    amplitude = 3.dp,
                    wavelength = 20.dp,
                    strokeWidth = 1.5.dp
                )

                // Matching aspects
                Text(
                    text = "Aspects in Your Chart (${archetype.matchingAspects.size}):",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )

                LazyColumn(
                    modifier = Modifier.heightIn(max = 200.dp),
                    verticalArrangement = Arrangement.spacedBy(OrbitSpace4)
                ) {
                    items(archetype.matchingAspects) { aspect ->
                        val planet1Pos = planetPositions?.get(aspect.planet1.lowercase())
                        val planet2Pos = planetPositions?.get(aspect.planet2.lowercase())
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = "${aspect.planet1} ${aspect.aspect} ${aspect.planet2}",
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    color = categoryColor
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(OrbitSpace8)) {
                                    if (planet1Pos != null) {
                                        Text(
                                            text = "${planet1Pos.sign} H${planet1Pos.house}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    if (planet2Pos != null) {
                                        Text(
                                            text = "• ${planet2Pos.sign} H${planet2Pos.house}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                            Text(
                                text = "Orb: ${String.format("%.1f", aspect.orb)}°",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Get color for archetype category
 */
private fun getCategoryColor(category: ArchetypeCategory): Color {
    return when (category) {
        ArchetypeCategory.CREATIVE -> Color(0xFFEC4899) // Pink
        ArchetypeCategory.INTELLECTUAL -> Color(0xFF3B82F6) // Blue
        ArchetypeCategory.LEADERSHIP -> Color(0xFFEF4444) // Red
        ArchetypeCategory.HEALING -> Color(0xFF10B981) // Green
        ArchetypeCategory.CHALLENGING -> Color(0xFFF59E0B) // Amber
        ArchetypeCategory.SPIRITUAL -> Color(0xFF8B5CF6) // Purple
        ArchetypeCategory.TECHNICAL -> Color(0xFF6366F1) // Indigo
        ArchetypeCategory.SOCIAL -> Color(0xFF14B8A6) // Teal
        ArchetypeCategory.ATHLETIC -> Color(0xFFDC2626) // Dark Red
        ArchetypeCategory.BUSINESS -> Color(0xFF059669) // Emerald
    }
}

/**
 * Get readable label for category
 */
private fun getCategoryLabel(category: ArchetypeCategory): String {
    return when (category) {
        ArchetypeCategory.CREATIVE -> "Creative"
        ArchetypeCategory.INTELLECTUAL -> "Intellectual"
        ArchetypeCategory.LEADERSHIP -> "Leadership"
        ArchetypeCategory.HEALING -> "Healing"
        ArchetypeCategory.CHALLENGING -> "Challenging"
        ArchetypeCategory.SPIRITUAL -> "Spiritual"
        ArchetypeCategory.TECHNICAL -> "Technical"
        ArchetypeCategory.SOCIAL -> "Social"
        ArchetypeCategory.ATHLETIC -> "Athletic"
        ArchetypeCategory.BUSINESS -> "Business"
    }
}

/**
 * Wavy line separator - decorative curvy line
 * Used in dialog to match life story styling
 */
@Composable
private fun WavyLine(
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = OrbitAlphaSoft),
    amplitude: androidx.compose.ui.unit.Dp = 3.dp,
    wavelength: androidx.compose.ui.unit.Dp = 20.dp,
    strokeWidth: androidx.compose.ui.unit.Dp = 1.5.dp
) {
    val amplitudePx = with(androidx.compose.ui.platform.LocalDensity.current) { amplitude.toPx() }
    val wavelengthPx = with(androidx.compose.ui.platform.LocalDensity.current) { wavelength.toPx() }
    val strokeWidthPx = with(androidx.compose.ui.platform.LocalDensity.current) { strokeWidth.toPx() }
    
    androidx.compose.foundation.Canvas(modifier = modifier.height((amplitude * 2) + 4.dp)) {
        val width = size.width
        val height = size.height
        val centerY = height / 2
        
        val path = Path().apply {
            moveTo(0f, centerY)
            
            var x = 0f
            while (x < width) {
                val y = centerY + kotlin.math.sin((x / wavelengthPx) * 2 * kotlin.math.PI).toFloat() * amplitudePx
                lineTo(x, y)
                x += 5f // Step size for smooth curve
            }
        }
        
        drawPath(
            path = path,
            color = color,
            style = Stroke(width = strokeWidthPx)
        )
    }
}
