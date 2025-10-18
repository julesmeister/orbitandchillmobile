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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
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
