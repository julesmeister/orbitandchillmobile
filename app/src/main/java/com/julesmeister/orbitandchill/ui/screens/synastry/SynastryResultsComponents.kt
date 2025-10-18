package com.julesmeister.orbitandchill.ui.screens.synastry

import android.webkit.WebView
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.CompatibilityService
import kotlinx.coroutines.delay

@Composable
fun SynastryResultsView(
    person1: Person,
    person2: Person,
    chart1: NatalChartData,
    chart2: NatalChartData,
    compatibility: CompatibilityService.CompatibilityScore
) {
    // Tab selection state
    var selectedTabIndex by remember { mutableStateOf(0) }

    // Aspect filter state - all aspects enabled by default
    var selectedAspects by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }

    // Progressive loading state - sections appear one by one
    var showChart by remember { mutableStateOf(false) }
    var showOverallScore by remember { mutableStateOf(false) }
    var showVenus by remember { mutableStateOf(false) }
    var showMoon by remember { mutableStateOf(false) }
    var showJuno by remember { mutableStateOf(false) }
    var showAscDesc by remember { mutableStateOf(false) }
    var showFifthHouse by remember { mutableStateOf(false) }

    // Trigger progressive loading with longer delays for smoother appearance
    LaunchedEffect(Unit) {
        showChart = true
        delay(400)
        showOverallScore = true
        delay(350)
        showVenus = true
        delay(350)
        showMoon = true
        delay(350)
        showJuno = true
        delay(350)
        showAscDesc = true
        delay(350)
        showFifthHouse = true
    }

    // Generate chart dynamically when aspects change
    val chartSvg = remember(selectedAspects) {
        com.julesmeister.orbitandchill.service.generateSynastryChartSVG(
            chart1 = chart1,
            chart2 = chart2,
            person1Name = person1.name,
            person2Name = person2.name,
            isDarkMode = false,
            selectedAspects = selectedAspects
        )
    }

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Tab selector - split-button style like Chart tab
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            // Compatibility tab
            Surface(
                onClick = { selectedTabIndex = 0 },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(
                    topStart = 16.dp,
                    bottomStart = 16.dp,
                    topEnd = 4.dp,
                    bottomEnd = 4.dp
                ),
                color = if (selectedTabIndex == 0)
                    MaterialTheme.colorScheme.primaryContainer
                else
                    MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = if (selectedTabIndex == 0) 2.dp else 0.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Compatibility",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = if (selectedTabIndex == 0) FontWeight.Bold else FontWeight.Medium,
                        color = if (selectedTabIndex == 0)
                            MaterialTheme.colorScheme.onPrimaryContainer
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Aspects tab
            Surface(
                onClick = { selectedTabIndex = 1 },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
                    topEnd = 16.dp,
                    bottomEnd = 16.dp
                ),
                color = if (selectedTabIndex == 1)
                    MaterialTheme.colorScheme.primaryContainer
                else
                    MaterialTheme.colorScheme.surfaceContainerHigh,
                tonalElevation = if (selectedTabIndex == 1) 2.dp else 0.dp
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Aspects",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = if (selectedTabIndex == 1) FontWeight.Bold else FontWeight.Medium,
                        color = if (selectedTabIndex == 1)
                            MaterialTheme.colorScheme.onPrimaryContainer
                        else
                            MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Tab content
        when (selectedTabIndex) {
            0 -> {
                // Compatibility view (existing content)
                CompatibilityView(
                    person1 = person1,
                    person2 = person2,
                    chart1 = chart1,
                    chart2 = chart2,
                    compatibility = compatibility,
                    chartSvg = chartSvg,
                    selectedAspects = selectedAspects,
                    onAspectsChanged = { selectedAspects = it },
                    showChart = showChart,
                    showOverallScore = showOverallScore,
                    showVenus = showVenus,
                    showMoon = showMoon,
                    showJuno = showJuno,
                    showAscDesc = showAscDesc,
                    showFifthHouse = showFifthHouse
                )
            }
            1 -> {
                // Aspects view (new)
                SynastryAspectsView(
                    person1 = person1,
                    person2 = person2,
                    chart1 = chart1,
                    chart2 = chart2
                )
            }
        }
    }
}

@Composable
fun CompatibilityView(
    person1: Person,
    person2: Person,
    chart1: NatalChartData,
    chart2: NatalChartData,
    compatibility: CompatibilityService.CompatibilityScore,
    chartSvg: String,
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    showChart: Boolean,
    showOverallScore: Boolean,
    showVenus: Boolean,
    showMoon: Boolean,
    showJuno: Boolean,
    showAscDesc: Boolean,
    showFifthHouse: Boolean
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Bi-wheel chart with progressive loading
        AnimatedVisibility(
            visible = showChart,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Synastry Chart",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(16.dp)
                    )

                    // Aspect filter buttons
                    com.julesmeister.orbitandchill.ui.components.AspectFilterButtons(
                        selectedAspects = selectedAspects,
                        onAspectsChanged = { selectedAspects = it }
                    )

                    androidx.compose.ui.viewinterop.AndroidView(
                        factory = { context ->
                            WebView(context).apply {
                                settings.javaScriptEnabled = false
                                settings.setSupportZoom(true)
                                settings.builtInZoomControls = true
                                settings.displayZoomControls = false
                                setBackgroundColor(android.graphics.Color.TRANSPARENT)
                            }
                        },
                        update = { webView ->
                            webView.loadDataWithBaseURL(null, chartSvg, "text/html", "UTF-8", null)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1f)
                    )
                }
            }
        }

        // Overall compatibility score with progressive loading
        AnimatedVisibility(
            visible = showOverallScore,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Overall Compatibility",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${compatibility.overallScore}%",
                        style = MaterialTheme.typography.displayLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = getCompatibilityLabel(compatibility.overallScore),
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }

        // Detailed scores with progressive loading
        AnimatedVisibility(
            visible = showVenus,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "💕 Venus (Romance)",
                score = compatibility.venusScore,
                description = compatibility.venusDescription,
                details = compatibility.venusDetails,
                color = Color(0xFFE91E63)
            )
        }

        AnimatedVisibility(
            visible = showMoon,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "🌙 Moon (Emotions)",
                score = compatibility.moonScore,
                description = compatibility.moonDescription,
                details = compatibility.moonDetails,
                color = Color(0xFF9C27B0)
            )
        }

        AnimatedVisibility(
            visible = showJuno,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "💍 Juno (Partnership)",
                score = compatibility.junoScore,
                description = compatibility.junoDescription,
                details = compatibility.junoDetails,
                color = Color(0xFF3F51B5)
            )
        }

        AnimatedVisibility(
            visible = showAscDesc,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "✨ Ascendant-Descendant",
                score = compatibility.ascDescScore,
                description = compatibility.ascDescDescription,
                details = compatibility.ascDescDetails,
                color = Color(0xFF00BCD4)
            )
        }

        AnimatedVisibility(
            visible = showFifthHouse,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "🎉 5th House (Fun)",
                score = compatibility.fifthHouseScore,
                description = compatibility.fifthHouseDescription,
                details = compatibility.fifthHouseDetails,
                color = Color(0xFFFF9800)
            )
        }
    }
}

/**
 * Data class to represent a synastry aspect (cross-chart aspect between two people)
 */
data class SynastryAspect(
    val person1Planet: String,
    val person2Planet: String,
    val aspect: String,
    val angle: Double,
    val orb: Double,
    val color: String,
    val applying: Boolean
)

/**
 * Calculate synastry aspects between two charts
 * Cross-chart aspects: Person A's planets aspecting Person B's planets
 */
fun calculateSynastryAspects(chart1: NatalChartData, chart2: NatalChartData): List<SynastryAspect> {
    val synastryAspects = mutableListOf<SynastryAspect>()

    // Major planets for synastry (excluding angles and minor asteroids)
    val majorPlanets = listOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")

    val chart1Planets = chart1.planets.filter { it.name in majorPlanets }
    val chart2Planets = chart2.planets.filter { it.name in majorPlanets }

    // Aspect definitions with orbs
    val aspects = mapOf(
        "conjunction" to Pair(0.0, 8.0),
        "opposition" to Pair(180.0, 8.0),
        "trine" to Pair(120.0, 8.0),
        "square" to Pair(90.0, 7.0),
        "sextile" to Pair(60.0, 6.0)
    )

    // Colors for aspects
    val aspectColors = mapOf(
        "conjunction" to "#FFD700",
        "opposition" to "#FF6B6B",
        "trine" to "#4ECDC4",
        "square" to "#FF8C00",
        "sextile" to "#9B59B6"
    )

    // Check all combinations of Person A's planets with Person B's planets
    for (p1 in chart1Planets) {
        for (p2 in chart2Planets) {
            for ((aspectName, aspectData) in aspects) {
                val (exactAngle, maxOrb) = aspectData
                val angle = Math.abs(p1.longitude - p2.longitude)
                val normalizedAngle = if (angle > 180) 360 - angle else angle
                val diff = Math.abs(normalizedAngle - exactAngle)

                if (diff <= maxOrb) {
                    // Determine if aspect is applying or separating
                    val isApplying = p1.longitude < p2.longitude

                    synastryAspects.add(
                        SynastryAspect(
                            person1Planet = p1.name,
                            person2Planet = p2.name,
                            aspect = aspectName,
                            angle = normalizedAngle,
                            orb = diff,
                            color = aspectColors[aspectName] ?: "#666666",
                            applying = isApplying
                        )
                    )
                }
            }
        }
    }

    // Sort by orb (tightest orbs first)
    return synastryAspects.sortedBy { it.orb }
}

/**
 * Synastry Aspects View - displays cross-chart aspects between two people
 */
@Composable
fun SynastryAspectsView(
    person1: Person,
    person2: Person,
    chart1: NatalChartData,
    chart2: NatalChartData
) {
    // Calculate synastry aspects
    val synastryAspects = remember(chart1, chart2) {
        calculateSynastryAspects(chart1, chart2)
    }

    // Planet filter state - all major planets selected by default
    var selectedPlanets by remember { mutableStateOf(setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")) }

    // Aspect type filter state - all major aspects selected by default
    var selectedAspectTypes by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }

    // Tone filter state - "all" by default
    var selectedTone by remember { mutableStateOf("all") }

    // First, get aspects without tone filter to calculate counts
    val aspectsForCounting = synastryAspects.filter { aspect ->
        val matchesPlanetFilter = (aspect.person1Planet in selectedPlanets || aspect.person2Planet in selectedPlanets)
        val matchesAspectType = aspect.aspect.lowercase() in selectedAspectTypes

        matchesPlanetFilter && matchesAspectType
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
            val tone = com.julesmeister.orbitandchill.ui.components.getAspectTone(aspect.aspect)
            counts[tone] = (counts[tone] ?: 0) + 1
        }
        counts
    }

    // Now apply tone filter for display
    val filteredAspects = aspectsForCounting.filter { aspect ->
        selectedTone == "all" || com.julesmeister.orbitandchill.ui.components.getAspectTone(aspect.aspect) == selectedTone
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Synastry Aspects",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            text = "${person1.name} ↔ ${person2.name}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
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
        com.julesmeister.orbitandchill.ui.components.PlanetFilterButtons(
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
        com.julesmeister.orbitandchill.ui.components.AspectTypeFilterButtons(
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
        com.julesmeister.orbitandchill.ui.components.ToneFilterButtons(
            selectedTone = selectedTone,
            onToneChanged = { selectedTone = it },
            toneCounts = toneCounts
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Display filtered aspects
        if (filteredAspects.isEmpty()) {
            Text(
                text = "No synastry aspects found",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            filteredAspects.forEach { aspect ->
                SynastryAspectRow(
                    person1Name = person1.name,
                    person2Name = person2.name,
                    aspect = aspect
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

/**
 * Row displaying a single synastry aspect
 */
@Composable
fun SynastryAspectRow(
    person1Name: String,
    person2Name: String,
    aspect: SynastryAspect
) {
    // Get color for aspect type
    val aspectColors = com.julesmeister.orbitandchill.ui.components.getAspectColors(aspect.aspect)

    // Get aspect shape color
    val aspectShapeColor = when (aspect.aspect.lowercase()) {
        "conjunction" -> androidx.compose.ui.graphics.Color(0xFFFFD700)  // Gold
        "opposition" -> androidx.compose.ui.graphics.Color(0xFFFF6B6B)   // Red
        "trine" -> androidx.compose.ui.graphics.Color(0xFF4ECDC4)        // Teal
        "square" -> androidx.compose.ui.graphics.Color(0xFFFF8C00)       // Orange
        "sextile" -> androidx.compose.ui.graphics.Color(0xFF9B59B6)      // Purple
        else -> androidx.compose.ui.graphics.Color(0xFF666666)
    }

    // M3 Split Button style
    Surface(
        onClick = { /* Could add dialog here */ },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            // Left section: Planet pair with person names
            Surface(
                modifier = Modifier
                    .weight(0.7f)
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
                    val planet1Glyph = com.julesmeister.orbitandchill.ui.components.getPlanetGlyph(aspect.person1Planet)
                    val planet1Color = com.julesmeister.orbitandchill.ui.components.getPlanetColor(aspect.person1Planet)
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
                    val planet2Glyph = com.julesmeister.orbitandchill.ui.components.getPlanetGlyph(aspect.person2Planet)
                    val planet2Color = com.julesmeister.orbitandchill.ui.components.getPlanetColor(aspect.person2Planet)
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

            // Right section: Orb
            Surface(
                modifier = Modifier
                    .weight(0.3f)
                    .fillMaxHeight(),
                shape = RoundedCornerShape(
                    topStart = 4.dp,
                    bottomStart = 4.dp,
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
