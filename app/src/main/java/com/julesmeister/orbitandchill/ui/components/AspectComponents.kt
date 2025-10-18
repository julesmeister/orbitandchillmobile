package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.NatalChartData

@Composable
fun AspectsTable(chartData: NatalChartData) {
    var selectedAspect by remember { mutableStateOf<ChartAspect?>(null) }

    // Planet filter state - all major planets selected by default
    var selectedPlanets by remember { mutableStateOf(setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")) }

    // Aspect type filter state - all major aspects selected by default
    var selectedAspectTypes by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }

    // Tone filter state - "all" by default
    var selectedTone by remember { mutableStateOf("all") }

    // Filter out celestial points - only show major planet aspects
    val celestialPoints = setOf(
        "vertex", "chiron", "partoffortune", "southnode", "northnode", "lilith"
    )

    // First, get aspects without tone filter to calculate counts
    val aspectsForCounting = chartData.aspects.filter { aspect ->
        val planet1Lower = aspect.planet1.lowercase()
        val planet2Lower = aspect.planet2.lowercase()
        val planet1Capitalized = aspect.planet1.replaceFirstChar { it.uppercase() }
        val planet2Capitalized = aspect.planet2.replaceFirstChar { it.uppercase() }

        val notCelestialPoint = !celestialPoints.contains(planet1Lower) && !celestialPoints.contains(planet2Lower)
        val matchesPlanetFilter = (planet1Capitalized in selectedPlanets || planet2Capitalized in selectedPlanets)
        val matchesAspectType = aspect.aspect.lowercase() in selectedAspectTypes

        notCelestialPoint && matchesPlanetFilter && matchesAspectType
    }

    // Calculate tone counts
    val toneCounts = remember(aspectsForCounting) {
        val counts = mutableMapOf(
            "all" to aspectsForCounting.size,
            "harmonious" to 0,
            "challenging" to 0,
            "neutral" to 0
        )
        aspectsForCounting.forEach { aspect ->
            val tone = getAspectTone(aspect.aspect)
            counts[tone] = (counts[tone] ?: 0) + 1
        }
        counts
    }

    // Now apply tone filter for display
    val filteredAspects = aspectsForCounting.filter { aspect ->
        selectedTone == "all" || getAspectTone(aspect.aspect) == selectedTone
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Planetary Aspects",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        // Planet filter
        Text(
            text = "Filter by Planet",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        PlanetFilterButtons(
            selectedPlanets = selectedPlanets,
            onPlanetsChanged = { selectedPlanets = it },
            showGlyphs = false
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Aspect type filter
        Text(
            text = "Filter by Aspect Type",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        AspectTypeFilterButtons(
            selectedAspects = selectedAspectTypes,
            onAspectsChanged = { selectedAspectTypes = it }
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Tone filter
        Text(
            text = "Filter by Tone",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        ToneFilterButtons(
            selectedTone = selectedTone,
            onToneChanged = { selectedTone = it },
            toneCounts = toneCounts
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Display filtered aspects in adaptive split-button style
        if (filteredAspects.isEmpty()) {
            Text(
                text = "No planetary aspects found",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            filteredAspects.forEach { aspect ->
                AspectRow(
                    aspect = aspect,
                    onClick = { selectedAspect = aspect }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    // Show dialog when an aspect is selected
    selectedAspect?.let { aspect ->
        AspectInfoDialog(
            aspect = aspect,
            onDismiss = { selectedAspect = null }
        )
    }
}

@Composable
fun AspectRow(
    aspect: ChartAspect,
    onClick: () -> Unit = {}
) {
    // Get color for aspect type
    val aspectColors = getAspectColors(aspect.aspect)

    // Get aspect shape color from ChartContentView mapping
    val aspectShapeColor = when (aspect.aspect.lowercase()) {
        "conjunction" -> androidx.compose.ui.graphics.Color(0xFFFFD700)  // Gold
        "opposition" -> androidx.compose.ui.graphics.Color(0xFFFF6B6B)   // Red
        "trine" -> androidx.compose.ui.graphics.Color(0xFF4ECDC4)        // Teal
        "square" -> androidx.compose.ui.graphics.Color(0xFFFF8C00)       // Orange
        "sextile" -> androidx.compose.ui.graphics.Color(0xFF9B59B6)      // Purple
        else -> androidx.compose.ui.graphics.Color(0xFF666666)
    }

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
        // Left section: Planet pair (70% width)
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
                // Planet 1 glyph with dashed ring
                val planet1Glyph = getPlanetGlyph(aspect.planet1)
                val planet1Color = getPlanetColor(aspect.planet1)
                if (planet1Glyph.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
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
                            style = MaterialTheme.typography.bodyMedium,
                            color = planet1Color,
                            fontSize = 14.sp
                        )
                    }
                }

                // Planet 1 name
                Text(
                    text = aspect.planet1.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Aspect shape icon instead of arrow
                AspectShapeIcon(
                    aspectType = aspect.aspect,
                    color = aspectShapeColor,
                    size = 18.dp
                )

                // Planet 2 name
                Text(
                    text = aspect.planet2.replaceFirstChar { it.uppercase() },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Planet 2 glyph with dashed ring
                val planet2Glyph = getPlanetGlyph(aspect.planet2)
                val planet2Color = getPlanetColor(aspect.planet2)
                if (planet2Glyph.isNotEmpty()) {
                    Box(
                        modifier = Modifier
                            .size(28.dp)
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
                            style = MaterialTheme.typography.bodyMedium,
                            color = planet2Color,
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
                    text = aspect.aspect.replaceFirstChar { it.uppercase() },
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
                    text = "${String.format("%.1f", aspect.orb)}°",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = if (aspect.applying) "Applying" else "Separating",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        }
    }
}

// Get colors for different aspect types with improved contrast in both modes
@Composable
fun getAspectColors(aspectType: String): Pair<androidx.compose.ui.graphics.Color, androidx.compose.ui.graphics.Color> {
    val isDarkMode = androidx.compose.foundation.isSystemInDarkTheme()

    return when (aspectType.lowercase()) {
        "conjunction" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF8B4513), // Dark brown
            androidx.compose.ui.graphics.Color(0xFFFFD4B8)  // Light peach text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFFAB6B), // Stronger peach/orange
            androidx.compose.ui.graphics.Color(0xFF5C2E0A)  // Very dark brown text
        )
        "opposition" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF991B1B), // Dark red
            androidx.compose.ui.graphics.Color(0xFFFFB3BA)  // Light pink text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFF8A95), // Stronger pink/red
            androidx.compose.ui.graphics.Color(0xFF7F1D1D)  // Very dark red text
        )
        "trine" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF166534), // Dark green
            androidx.compose.ui.graphics.Color(0xFFBBF7D0)  // Light green text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFF86EFAC), // Stronger green
            androidx.compose.ui.graphics.Color(0xFF14532D)  // Very dark green text
        )
        "square" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFFB91C1C), // Dark red
            androidx.compose.ui.graphics.Color(0xFFFFC9C9)  // Light red text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFF9999), // Stronger light red
            androidx.compose.ui.graphics.Color(0xFF991B1B)  // Dark red text
        )
        "sextile" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF1E3A8A), // Dark blue
            androidx.compose.ui.graphics.Color(0xFFBFDBFE)  // Light blue text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFF93C5FD), // Stronger blue
            androidx.compose.ui.graphics.Color(0xFF1E3A8A)  // Dark blue text
        )
        "quincunx" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF6B21A8), // Dark purple
            androidx.compose.ui.graphics.Color(0xFFE9D5FF)  // Light purple text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFD8B4FE), // Stronger purple
            androidx.compose.ui.graphics.Color(0xFF581C87)  // Very dark purple text
        )
        "semisextile" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF155E75), // Dark cyan
            androidx.compose.ui.graphics.Color(0xFFCFFAFE)  // Light cyan text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFF67E8F9), // Stronger cyan
            androidx.compose.ui.graphics.Color(0xFF164E63)  // Very dark cyan text
        )
        "semisquare" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF92400E), // Dark amber
            androidx.compose.ui.graphics.Color(0xFFFFE4B5)  // Light amber text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFFC966), // Stronger amber
            androidx.compose.ui.graphics.Color(0xFF78350F)  // Very dark amber text
        )
        "sesquisquare" -> if (isDarkMode) Pair(
            androidx.compose.ui.graphics.Color(0xFF854D0E), // Dark yellow/brown
            androidx.compose.ui.graphics.Color(0xFFFEF3C7)  // Light yellow text
        ) else Pair(
            androidx.compose.ui.graphics.Color(0xFFFDE68A), // Stronger yellow
            androidx.compose.ui.graphics.Color(0xFF713F12)  // Very dark yellow/brown text
        )
        else -> Pair(
            MaterialTheme.colorScheme.secondaryContainer,
            MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}
