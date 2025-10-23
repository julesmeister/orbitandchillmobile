package com.julesmeister.orbitandchill.ui.components.chart

import android.view.ViewGroup
import android.webkit.JavascriptInterface
import android.webkit.WebView
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.NatalChartData
import java.time.LocalDateTime

/**
 * WebView-based chart display with JavaScript click handlers
 */
@Composable
fun ChartWebView(
    displayedChartSvg: String,
    chartData: NatalChartData?,
    selectedTransitDateTime: LocalDateTime,
    onPlanetClick: (String) -> Unit,
    onTransitPlanetClick: (GroupedTransitAspects?) -> Unit,
    onTransitAspectClick: (String, String, String) -> Unit,
    onNatalAspectClick: (ChartAspect?) -> Unit
) {
    val context = LocalContext.current

    // Pre-calculate grouped transits ONCE outside JavaScript interface to avoid blocking UI
    // Use stable keys: timestamp rounded to minute + planet/house counts (not entire objects)
    val cachedGroupedTransits = remember(
        selectedTransitDateTime.withSecond(0).withNano(0),
        chartData?.planets?.size,
        chartData?.houses?.size
    ) {
        if (chartData != null) {
            val currentTransits = com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(selectedTransitDateTime)
            val transitAspects = com.julesmeister.orbitandchill.service.TransitService.calculateTransitAspects(
                currentTransits,
                chartData.planets,
                chartData.houses
            )
            com.julesmeister.orbitandchill.service.TransitService.groupTransitAspects(
                currentTransits,
                transitAspects
            )
        } else {
            emptyList()
        }
    }

    // Remember the WebView instance to avoid recreation
    val webViewInstance = remember {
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

            // Add JavaScript interface to handle planet and aspect clicks
            addJavascriptInterface(object {
                @JavascriptInterface
                fun onPlanetClick(planetName: String) {
                    onPlanetClick(planetName)
                }

                @JavascriptInterface
                fun onTransitPlanetClick(planetName: String, sign: String, degree: Double, retrograde: Boolean) {
                    // Look up pre-calculated grouped transit - no heavy calculations in UI thread!
                    val selectedGroupedTransit = cachedGroupedTransits.find { it.transitingPlanet == planetName }
                    onTransitPlanetClick(selectedGroupedTransit)
                }

                @JavascriptInterface
                fun onTransitAspectClick(transitPlanet: String, natalPlanet: String, aspectType: String, orb: Double) {
                    // Store the aspect info to show in a dialog
                    onTransitAspectClick(transitPlanet, natalPlanet, aspectType)
                }

                @JavascriptInterface
                fun onNatalAspectClick(planet1: String, planet2: String, aspectType: String, orb: Double) {
                    // Find the aspect in chartData
                    val aspect = chartData?.aspects?.find {
                        (it.planet1 == planet1 && it.planet2 == planet2 && it.aspect == aspectType) ||
                        (it.planet1 == planet2 && it.planet2 == planet1 && it.aspect == aspectType)
                    }
                    onNatalAspectClick(aspect)
                }
            }, "Android")
        }
    }

    // Properly dispose WebView when composable leaves composition
    DisposableEffect(webViewInstance) {
        onDispose {
            webViewInstance.destroy()
        }
    }

    AndroidView(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f), // Makes it square to match the SVG viewBox
        factory = { webViewInstance },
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
}
