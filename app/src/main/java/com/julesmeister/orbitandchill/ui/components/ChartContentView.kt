package com.julesmeister.orbitandchill.ui.components

import android.view.ViewGroup
import android.webkit.JavascriptInterface
import android.webkit.WebView
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person

@Composable
fun ChartContentView(
    person: Person,
    chartSvg: String,
    paddingValues: PaddingValues,
    chartData: NatalChartData? = null
) {
    var selectedPlanetName by remember { mutableStateOf<String?>(null) }
    val selectedPlanet = chartData?.planets?.find { it.name == selectedPlanetName }
    var selectedTabIndex by remember { mutableStateOf(0) }

    // Generate bi-wheel chart when transits tab is selected
    val displayedChartSvg = remember(selectedTabIndex, chartData) {
        if (selectedTabIndex == 1 && chartData != null) {
            // Get current transits
            val currentTransits = com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits()
            // Generate bi-wheel chart
            com.julesmeister.orbitandchill.service.generateBiWheelChartSVG(chartData, currentTransits)
        } else {
            // Use natal chart
            chartSvg
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(paddingValues)
    ) {
        // Use the ChartHeader component
        ChartHeader(person = person, chartData = chartData)

        // Chart visualization using WebView with transparent background
        AndroidView(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f), // Makes it square to match the SVG viewBox
            factory = { context ->
                WebView(context).apply {
                    layoutParams = ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                    setBackgroundColor(android.graphics.Color.TRANSPARENT)
                    settings.javaScriptEnabled = true
                    settings.loadWithOverviewMode = true
                    settings.useWideViewPort = true
                    settings.builtInZoomControls = true
                    settings.displayZoomControls = false

                    // Add JavaScript interface to handle planet clicks
                    addJavascriptInterface(object {
                        @JavascriptInterface
                        fun onPlanetClick(planetName: String) {
                            selectedPlanetName = planetName
                        }
                    }, "Android")
                }
            },
            update = { webView ->
                val html = """
                    <!DOCTYPE html>
                    <html>
                    <head>
                        <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=3.0, user-scalable=yes">
                        <style>
                            body {
                                margin: 0;
                                padding: 16px;
                                display: flex;
                                justify-content: center;
                                align-items: center;
                                background: transparent;
                            }
                            svg {
                                max-width: 100%;
                                height: auto;
                            }
                            .planet-clickable {
                                cursor: pointer;
                            }
                        </style>
                    </head>
                    <body>
                        $displayedChartSvg
                    </body>
                    </html>
                """.trimIndent()

                webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null)
            }
        )

        // Split button style tabs for Aspects and Transits
        if (chartData != null) {
            Spacer(modifier = Modifier.height(16.dp))

            // Split button tab selector
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(48.dp),
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                // Aspects tab
                Surface(
                    onClick = { selectedTabIndex = 0 },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(
                        topStart = 16.dp,
                        bottomStart = 16.dp,
                        topEnd = 4.dp,
                        bottomEnd = 4.dp
                    ),
                    color = if (selectedTabIndex == 0)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceContainerHigh,
                    tonalElevation = if (selectedTabIndex == 0) 3.dp else 1.dp
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text(
                            text = "Aspects",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                            color = if (selectedTabIndex == 0)
                                MaterialTheme.colorScheme.onPrimaryContainer
                            else
                                MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // Transits tab
                Surface(
                    onClick = { selectedTabIndex = 1 },
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(
                        topStart = 4.dp,
                        bottomStart = 4.dp,
                        topEnd = 16.dp,
                        bottomEnd = 16.dp
                    ),
                    color = if (selectedTabIndex == 1)
                        MaterialTheme.colorScheme.primaryContainer
                    else
                        MaterialTheme.colorScheme.surfaceContainerHigh,
                    tonalElevation = if (selectedTabIndex == 1) 3.dp else 1.dp
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = androidx.compose.ui.Alignment.Center
                    ) {
                        Text(
                            text = "Transits",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                            color = if (selectedTabIndex == 1)
                                MaterialTheme.colorScheme.onPrimaryContainer
                            else
                                MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            // Tab content
            when (selectedTabIndex) {
                0 -> AspectsTable(chartData = chartData)
                1 -> TransitsContent(person = person, chartData = chartData)
            }
        }
    }

    // Planet info dialog
    if (selectedPlanet != null) {
        PlanetInfoDialog(
            planet = selectedPlanet,
            onDismiss = { selectedPlanetName = null }
        )
    }
}
