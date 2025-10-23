package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.*
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.data.GroupedTransitAspects
import com.julesmeister.orbitandchill.data.NatalChartData
import java.time.LocalDateTime
import kotlin.math.*

/**
 * Native Compose Canvas chart renderer - replaces WebView for better performance
 * Eliminates 300-500ms WebView HTML/SVG parsing overhead
 */
@OptIn(ExperimentalTextApi::class)
@Composable
fun ChartCanvasView(
    chartData: NatalChartData?,
    selectedTransitDateTime: LocalDateTime,
    onPlanetClick: (String) -> Unit,
    onTransitPlanetClick: (GroupedTransitAspects?) -> Unit,
    onTransitAspectClick: (String, String, String) -> Unit,
    onNatalAspectClick: (ChartAspect?) -> Unit,
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile"),
    showNatalAspects: Boolean = true,
    showCelestialAspects: Boolean = false,
    isTransitView: Boolean = false,
    modifier: Modifier = Modifier
) {
    if (chartData == null) return

    val perfStart = System.currentTimeMillis()
    android.util.Log.d("PERF_CANVAS", "🎨 ChartCanvasView START rendering")

    val ascendant = chartData.ascendant

    // Get screen width and calculate chart size (95% of screen width, capped at 650dp)
    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp.dp
    val chartSize = minOf(screenWidthDp * 0.95f, 650.dp)

    // Text measurer for drawing text on canvas
    val textMeasurer = rememberTextMeasurer()

    // Pre-calculate grouped transits for click handling
    val cachedGroupedTransits = remember(
        selectedTransitDateTime.withSecond(0).withNano(0),
        chartData.planets.size,
        chartData.houses.size
    ) {
        if (isTransitView) {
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

    // Store clickable regions for planets and aspects
    val clickableRegions = remember { mutableListOf<ClickableRegion>() }

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentSize(Alignment.Center)
            .size(chartSize)  // Responsive size: 85% of screen width, max 600dp
            .then(modifier)
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    // Convert tap coordinates to chart coordinate system
                    val centerX = size.width / 2f
                    val centerY = size.height / 2f
                    val scale = size.width / 1200f // 1200 is our viewBox width

                    val chartX = ((offset.x - centerX) / scale).toDouble()
                    val chartY = ((offset.y - centerY) / scale).toDouble()

                    // Check which region was tapped
                    clickableRegions.find { it.contains(chartX, chartY) }?.let { region ->
                        when (region) {
                            is ClickableRegion.Planet -> onPlanetClick(region.planetName)
                            is ClickableRegion.TransitPlanet -> {
                                val groupedTransit = cachedGroupedTransits.find {
                                    it.transitingPlanet == region.planetName
                                }
                                onTransitPlanetClick(groupedTransit)
                            }
                            is ClickableRegion.Aspect -> onNatalAspectClick(region.aspect)
                            is ClickableRegion.TransitAspect -> onTransitAspectClick(
                                region.transitPlanet,
                                region.natalPlanet,
                                region.aspectType
                            )
                        }
                    }
                }
            }
    ) {
        // Clear clickable regions for this frame
        clickableRegions.clear()

        // Calculate scale factor to map -600 to 600 viewBox to canvas size
        val viewBoxSize = 1200.0
        // Use the actual canvas size (should be square)
        val scale = size.width / viewBoxSize.toFloat()
        val centerX = size.width / 2f
        val centerY = size.height / 2f

        // Apply transformations to center and scale the coordinate system
        withTransform({
            translate(left = centerX, top = centerY)
            scale(scaleX = scale, scaleY = scale, pivot = Offset.Zero)
        }) {
            // 1. Draw background circles
            drawBackgroundCircles()

            // 2. Draw degree markers
            drawDegreeMarkers(ascendant, true) // outer
            drawDegreeMarkers(ascendant, false) // inner

            // 3. Draw zodiac wedges with symbols
            drawZodiacWedges(ascendant, textMeasurer)

            // 4. Draw house wedges and cusp lines
            drawHouseWedges(ascendant, chartData, textMeasurer)

            // 5. Draw aspect lines (behind planets)
            drawAspectLines(
                ascendant,
                chartData,
                selectedAspects,
                showCelestialAspects,
                clickableRegions
            )

            // 6. Draw planet info stacks (degrees, signs, minutes, retrograde)
            drawPlanetInfoStacks(ascendant, chartData, textMeasurer)

            // 7. Draw planet markers with dashed circles
            drawPlanetMarkers(ascendant, chartData, textMeasurer, clickableRegions)

            // 8. Draw planet ticks on inner circle
            drawPlanetTicks(ascendant, chartData)

            // 9. Draw cardinal angle labels (ASC, DSC, IC, MC)
            // Temporarily commented out - rotate() might be corrupting transformation
            // drawCardinalLabels(chartData, textMeasurer)
        }

        android.util.Log.d("PERF_CANVAS", "⏱️ ChartCanvasView rendering took ${System.currentTimeMillis() - perfStart}ms")
    }
}

/**
 * Sealed class for clickable regions
 */
sealed class ClickableRegion {
    abstract fun contains(x: Double, y: Double): Boolean

    data class Planet(
        val planetName: String,
        val center: Pair<Double, Double>,
        val radius: Double = 20.0
    ) : ClickableRegion() {
        override fun contains(x: Double, y: Double): Boolean {
            val dx = x - center.first
            val dy = y - center.second
            return sqrt(dx * dx + dy * dy) <= radius
        }
    }

    data class TransitPlanet(
        val planetName: String,
        val center: Pair<Double, Double>,
        val radius: Double = 20.0
    ) : ClickableRegion() {
        override fun contains(x: Double, y: Double): Boolean {
            val dx = x - center.first
            val dy = y - center.second
            return sqrt(dx * dx + dy * dy) <= radius
        }
    }

    data class Aspect(
        val aspect: ChartAspect,
        val start: Pair<Double, Double>,
        val end: Pair<Double, Double>,
        val hitRadius: Double = 10.0
    ) : ClickableRegion() {
        override fun contains(x: Double, y: Double): Boolean {
            // Check if point is near the line segment
            val dx = end.first - start.first
            val dy = end.second - start.second
            val length = sqrt(dx * dx + dy * dy)

            if (length == 0.0) return false

            // Project point onto line
            val t = ((x - start.first) * dx + (y - start.second) * dy) / (length * length)
            val clampedT = t.coerceIn(0.0, 1.0)

            val projX = start.first + clampedT * dx
            val projY = start.second + clampedT * dy

            val distX = x - projX
            val distY = y - projY
            val distance = sqrt(distX * distX + distY * distY)

            return distance <= hitRadius
        }
    }

    data class TransitAspect(
        val transitPlanet: String,
        val natalPlanet: String,
        val aspectType: String,
        val start: Pair<Double, Double>,
        val end: Pair<Double, Double>,
        val hitRadius: Double = 10.0
    ) : ClickableRegion() {
        override fun contains(x: Double, y: Double): Boolean {
            val dx = end.first - start.first
            val dy = end.second - start.second
            val length = sqrt(dx * dx + dy * dy)

            if (length == 0.0) return false

            val t = ((x - start.first) * dx + (y - start.second) * dy) / (length * length)
            val clampedT = t.coerceIn(0.0, 1.0)

            val projX = start.first + clampedT * dx
            val projY = start.second + clampedT * dy

            val distX = x - projX
            val distY = y - projY
            val distance = sqrt(distX * distX + distY * distY)

            return distance <= hitRadius
        }
    }
}
