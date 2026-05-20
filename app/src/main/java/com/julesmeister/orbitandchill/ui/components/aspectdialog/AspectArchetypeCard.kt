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
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.ArchetypeCategory
import com.julesmeister.orbitandchill.service.AspectArchetypeService
import com.julesmeister.orbitandchill.service.DetectedArchetype
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Card displaying detected aspect archetypes
 * Shows personality/career signatures derived from aspect patterns
 * Minimal design inspired by Planetary Joys card
 */
@Composable
fun AspectArchetypeCard(
    archetypes: List<DetectedArchetype>,
    onArchetypeClick: (DetectedArchetype) -> Unit = {}
) {
    if (archetypes.isEmpty()) return

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = OrbitCardBg
        ),
        shape = RoundedCornerShape(14.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "🎭",
                    style = MaterialTheme.typography.titleMedium
                )
                Column {
                    Text(
                        text = "Aspect Archetypes",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "${archetypes.size} dominant patterns detected",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Archetype items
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
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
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
            trackColor = categoryColor.copy(alpha = 0.2f),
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
            shape = RoundedCornerShape(16.dp),
            color = Color.White,
            tonalElevation = 0.dp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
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
                                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f),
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
                    lineHeight = 20.sp
                )

                // Strength bar
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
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
                        trackColor = categoryColor.copy(alpha = 0.2f),
                        strokeCap = StrokeCap.Round
                    )
                    Text(
                        text = "Based on ${archetype.matchingAspects.size} matching aspect${if (archetype.matchingAspects.size != 1) "s" else ""} in your chart. Score weighted by: pattern importance, orb tightness (tighter = higher), applying vs separating, aspect type (conjunction/square/opposition > trine/sextile), planet dignity (ruling/exaltation boost, detriment/fall reduce), and house placement (certain houses amplify/diminish). Higher strength = stronger, more precise aspect support.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 14.sp
                    )
                }

                WavyLine(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f),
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
                    verticalArrangement = Arrangement.spacedBy(4.dp)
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
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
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
    color: Color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f),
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
