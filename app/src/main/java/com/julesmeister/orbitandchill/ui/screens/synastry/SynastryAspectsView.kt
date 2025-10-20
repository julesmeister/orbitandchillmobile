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

    // Generate chart dynamically when aspects change
    val chartSvg = remember(chart1, chart2, selectedAspects) {
        generateSynastryChartSVG(
            chart1 = chart1,
            chart2 = chart2,
            person1Name = person1.name,
            person2Name = person2.name,
            isDarkMode = false,
            selectedAspects = selectedAspects
        )
    }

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
        val matchesPlanetFilter = selectedPlanets.any {
            it.equals(aspect.person1Planet, ignoreCase = true) || it.equals(aspect.person2Planet, ignoreCase = true)
        }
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

    // Score and sort all filtered aspects by importance
    val scoredAspects = remember(filteredAspects) {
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

    // Dialog state for selected aspect
    var selectedAspect by remember { mutableStateOf<SynastryAspect?>(null) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Synastry Chart Card at the top
        SynastryChartCard(
            chartSvg = chartSvg,
            selectedAspects = selectedAspects,
            onAspectsChanged = { selectedAspects = it }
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
}

/**
 * Synastry chart card with aspect filter buttons
 */
@Composable
private fun SynastryChartCard(
    chartSvg: String,
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit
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
                onAspectsChanged = onAspectsChanged
            )

            androidx.compose.ui.viewinterop.AndroidView(
                factory = { context ->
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
                                // Show planet info for Person 2's planet
                                // TODO: Implement dialog showing planet details
                                android.util.Log.d("SynastryChart", "Clicked Person 2's planet: $planetName")
                            }

                            @android.webkit.JavascriptInterface
                            fun onPlanetClick(planetName: String) {
                                // Show planet info for Person 1's planet
                                android.util.Log.d("SynastryChart", "Clicked Person 1's planet: $planetName")
                            }
                        }, "Android")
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
