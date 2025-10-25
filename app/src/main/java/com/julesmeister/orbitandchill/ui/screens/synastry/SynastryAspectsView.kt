package com.julesmeister.orbitandchill.ui.screens.synastry

import android.webkit.WebView
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.biwheel.generateSynastryChartSVG

/**
 * Synastry Aspects View - displays synastry chart and cross-chart aspects with filters
 */
@Composable
fun SynastryAspectsView(
    person1: Person,
    person2: Person,
    chart1: NatalChartData,
    chart2: NatalChartData
) {
    // Aspect filter state for chart - all aspects enabled by default
    var selectedAspects by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }

    // Generate chart dynamically when aspects change - use derivedStateOf for expensive SVG generation
    val chartSvg = remember {
        derivedStateOf {
            generateSynastryChartSVG(
                chart1 = chart1,
                chart2 = chart2,
                person1Name = person1.name,
                person2Name = person2.name,
                isDarkMode = false,
                selectedAspects = selectedAspects
            )
        }
    }.value

    // Calculate synastry aspects - use derivedStateOf for expensive calculation
    val synastryAspects = remember {
        derivedStateOf {
            calculateSynastryAspects(chart1, chart2)
        }
    }.value

    // Planet filter state - all major planets selected by default
    var selectedPlanets by remember { mutableStateOf(setOf("Sun", "Moon", "Mercury", "Venus", "Mars", "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")) }

    // Aspect type filter state - all major aspects selected by default
    var selectedAspectTypes by remember { mutableStateOf(setOf("conjunction", "opposition", "trine", "square", "sextile")) }

    // Tone filter state - "all" by default
    var selectedTone by remember { mutableStateOf("all") }

    // First, get aspects without tone filter to calculate counts - use derivedStateOf for expensive filtering
    val aspectsForCounting = remember {
        derivedStateOf {
            synastryAspects.filter { aspect ->
                val matchesPlanetFilter = selectedPlanets.any {
                    it.equals(aspect.person1Planet, ignoreCase = true) || it.equals(aspect.person2Planet, ignoreCase = true)
                }
                val matchesAspectType = aspect.aspect.lowercase() in selectedAspectTypes

                matchesPlanetFilter && matchesAspectType
            }
        }
    }.value

    // Calculate tone counts - use derivedStateOf
    val toneCounts = remember {
        derivedStateOf {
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
    }.value

    // Now apply tone filter for display - use derivedStateOf
    val filteredAspects = remember {
        derivedStateOf {
            aspectsForCounting.filter { aspect ->
                selectedTone == "all" || com.julesmeister.orbitandchill.ui.components.getAspectTone(aspect.aspect) == selectedTone
            }
        }
    }.value

    // Score and sort all filtered aspects by importance - use derivedStateOf for expensive scoring
    val scoredAspects = remember {
        derivedStateOf {
            filteredAspects.map { aspect ->
                // Convert SynastryAspect to ChartAspect for scoring
                val chartAspect = com.julesmeister.orbitandchill.data.ChartAspect(
                    planet1 = aspect.person1Planet,
                    planet2 = aspect.person2Planet,
                    aspect = aspect.aspect,
                    angle = aspect.angle,
                    orb = aspect.orb,
                    color = aspect.color,
                    applying = aspect.applying
                )
                val scored = com.julesmeister.orbitandchill.service.ChartScoringService.calculateAspectScore(chartAspect)
                aspect to scored.score
            }.sortedByDescending { kotlin.math.abs(it.second) }
        }
    }.value

    // Dialog state for selected aspect
    var selectedAspect by remember { mutableStateOf<SynastryAspect?>(null) }

    // Dialog state for clicked planets
    var selectedPlanetPerson1 by remember { mutableStateOf<com.julesmeister.orbitandchill.data.PlanetPosition?>(null) }
    var selectedPlanetPerson2 by remember { mutableStateOf<com.julesmeister.orbitandchill.data.PlanetPosition?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Synastry Chart Card at the top
        SynastryChartCard(
            chartSvg = chartSvg,
            selectedAspects = selectedAspects,
            onAspectsChanged = { selectedAspects = it },
            chart1 = chart1,
            chart2 = chart2,
            onPlanet1Click = { planetName ->
                selectedPlanetPerson1 = chart1.planets.find { it.name.equals(planetName, ignoreCase = true) }
            },
            onPlanet2Click = { planetName ->
                selectedPlanetPerson2 = chart2.planets.find { it.name.equals(planetName, ignoreCase = true) }
            }
        )

        Spacer(modifier = Modifier.height(24.dp))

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

        // Display scored aspects ordered by importance
        if (scoredAspects.isEmpty()) {
            Text(
                text = "No synastry aspects found",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        } else {
            scoredAspects.forEach { (aspect, score) ->
                SynastryAspectRow(
                    person1Name = person1.name,
                    person2Name = person2.name,
                    aspect = aspect,
                    score = score,
                    onClick = { selectedAspect = aspect }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    // Show dialog when an aspect is selected
    selectedAspect?.let { aspect ->
        SynastryAspectInfoDialog(
            person1Name = person1.name,
            person2Name = person2.name,
            aspect = aspect,
            onDismiss = { selectedAspect = null }
        )
    }

    // Show planet info dialog for Person 1's planets
    selectedPlanetPerson1?.let { planet ->
        com.julesmeister.orbitandchill.ui.components.PlanetInfoDialog(
            planet = planet,
            onDismiss = { selectedPlanetPerson1 = null }
        )
    }

    // Show planet info dialog for Person 2's planets
    selectedPlanetPerson2?.let { planet ->
        com.julesmeister.orbitandchill.ui.components.PlanetInfoDialog(
            planet = planet,
            onDismiss = { selectedPlanetPerson2 = null }
        )
    }
}

/**
 * Synastry chart card with aspect filter buttons
 */
@Composable
private fun SynastryChartCard(
    chartSvg: String,
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    chart1: NatalChartData,
    chart2: NatalChartData,
    onPlanet1Click: (String) -> Unit,
    onPlanet2Click: (String) -> Unit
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
            com.julesmeister.orbitandchill.ui.components.chart.AspectFilterButtons(
                selectedAspects = selectedAspects,
                onAspectsChanged = onAspectsChanged
            )

            // Get context first (outside remember block since it's a @Composable)
            val context = androidx.compose.ui.platform.LocalContext.current

            // Remember WebView instance to avoid recreation on recomposition
            val webViewInstance = androidx.compose.runtime.remember {
                WebView(context).apply {
                    settings.javaScriptEnabled = true
                    settings.setSupportZoom(true)
                    settings.builtInZoomControls = true
                    settings.displayZoomControls = false
                    setBackgroundColor(android.graphics.Color.TRANSPARENT)

                    // Add JavaScript interface for synastry planet clicks
                    addJavascriptInterface(object {
                        @android.webkit.JavascriptInterface
                        fun onSynastryOuterPlanetClick(planetName: String) {
                            // Post to main thread to trigger Compose state update
                            android.os.Handler(android.os.Looper.getMainLooper()).post {
                                onPlanet2Click(planetName)
                            }
                        }

                        @android.webkit.JavascriptInterface
                        fun onPlanetClick(planetName: String) {
                            // Post to main thread to trigger Compose state update
                            android.os.Handler(android.os.Looper.getMainLooper()).post {
                                onPlanet1Click(planetName)
                            }
                        }
                    }, "Android")
                }
            }

            androidx.compose.ui.viewinterop.AndroidView(
                factory = { webViewInstance },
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
