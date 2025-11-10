package com.julesmeister.orbitandchill.ui.components.chart
import com.julesmeister.orbitandchill.util.DebugLog

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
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
    selectedTransitDateTime: LocalDateTime = LocalDateTime.now(),
    onPlanetClick: (String) -> Unit = {},
    onTransitPlanetClick: (GroupedTransitAspects?) -> Unit = {},
    onSynastryPlanetClick: (String) -> Unit = {},  // Added for synastry outer ring planets
    onTransitAspectClick: (String, String, String) -> Unit = { _, _, _ -> },
    onNatalAspectClick: (ChartAspect?) -> Unit = {},
    selectedAspects: Set<String> = setOf("conjunction", "opposition", "trine", "square", "sextile"),
    showNatalAspects: Boolean = true,
    showCelestialAspects: Boolean = false,
    selectedPlanets: Set<String> = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto"),
    isTransitView: Boolean = false,
    isSynastryView: Boolean = false,
    synastryChartData: NatalChartData? = null,
    person: com.julesmeister.orbitandchill.data.Person? = null,
    modifier: Modifier = Modifier
) {
    if (chartData == null) return

    val ascendant = chartData.ascendant

    // Get screen width and calculate chart size (99% of screen width, capped at 1200dp for larger display)
    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp.dp
    val chartSize = minOf(screenWidthDp * 0.99f, 1200.dp)

    // Text measurer for drawing text on canvas
    val textMeasurer = rememberTextMeasurer()

    // Pre-calculate transits and grouped transits for reuse (avoid duplicate calculations)
    val (cachedCurrentTransits, cachedGroupedTransits) = remember(
        selectedTransitDateTime.withSecond(0).withNano(0),
        chartData.planets.size,
        chartData.houses.size,
        isTransitView,
        showCelestialAspects
    ) {
        if (isTransitView) {
            val currentTransits = com.julesmeister.orbitandchill.service.TransitService.getCurrentTransits(
                selectedTransitDateTime,
                includeCelestialPoints = showCelestialAspects
            )
            val transitAspects = com.julesmeister.orbitandchill.service.TransitService.calculateTransitAspects(
                currentTransits,
                chartData.planets,
                chartData.houses
            )
            val grouped = com.julesmeister.orbitandchill.service.TransitService.groupTransitAspects(
                currentTransits,
                transitAspects
            )
            Pair(currentTransits, grouped)
        } else {
            Pair(emptyList(), emptyList())
        }
    }

    // Store clickable regions for planets and aspects
    val clickableRegions = remember { mutableListOf<ClickableRegion>() }

    // Calculate viewBox size (must match the one used in Canvas drawing)
    val viewBoxSize = if (isTransitView || isSynastryView) 1450.0 else 1250.0

    // Zoom and pan state
    var zoomScale by remember { mutableStateOf(1f) }
    var panOffset by remember { mutableStateOf(Offset.Zero) }

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentSize(Alignment.Center)
            .size(chartSize)  // Responsive size: 85% of screen width, max 600dp
            .then(modifier)
            .pointerInput(Unit) {
                // Custom gesture detector: zoom with pinch, pan ONLY with 2 fingers
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    do {
                        val event = awaitPointerEvent()
                        val pointerCount = event.changes.size

                        // Pinch-to-zoom with 2+ fingers
                        if (pointerCount >= 2) {
                            val zoom = event.calculateZoom()
                            zoomScale = (zoomScale * zoom).coerceIn(0.5f, 5f)

                            // Pan only when 2+ fingers are on screen
                            val pan = event.calculatePan()
                            panOffset += pan

                            // Consume the event to prevent scrolling
                            event.changes.forEach { it.consume() }
                        }
                        // With 1 finger, don't consume - allows page scrolling
                    } while (event.changes.any { it.pressed })
                }
            }
            .pointerInput(isTransitView, isSynastryView, cachedGroupedTransits.size, zoomScale, panOffset) {
                detectTapGestures { offset ->
                    // Convert tap coordinates to chart coordinate system (accounting for zoom and pan)
                    val centerX = size.width / 2f
                    val centerY = size.height / 2f
                    val baseScale = size.width / viewBoxSize.toFloat()

                    // Apply inverse transformations to get chart coordinates
                    val adjustedX = (offset.x - centerX - panOffset.x) / zoomScale
                    val adjustedY = (offset.y - centerY - panOffset.y) / zoomScale

                    val chartX = (adjustedX / baseScale).toDouble()
                    val chartY = (adjustedY / baseScale).toDouble()

                    // Check which region was tapped
                    clickableRegions.find { it.contains(chartX, chartY) }?.let { region ->
                        when (region) {
                            is ClickableRegion.Planet -> onPlanetClick(region.planetName)
                            is ClickableRegion.TransitPlanet -> {
                                if (isSynastryView) {
                                    // In synastry view, outer ring planets are Person 2's planets
                                    onSynastryPlanetClick(region.planetName)
                                } else {
                                    // In transit view, outer ring planets show transit aspects
                                    val groupedTransit = cachedGroupedTransits.find {
                                        it.transitingPlanet == region.planetName
                                    }
                                    onTransitPlanetClick(groupedTransit)
                                }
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

        // Calculate scale factor to map viewBox to canvas size
        // Smaller viewBox = larger chart elements (chart fills more of the canvas)
        // For transit/synastry view, use 1450 to accommodate outer labels and cardinal angles
        // For natal view, use 1250 to make chart larger
        val viewBoxSize = if (isTransitView || isSynastryView) 1450.0 else 1250.0
        // Use the actual canvas size (should be square)
        val scale = size.width / viewBoxSize.toFloat()
        val centerX = size.width / 2f
        val centerY = size.height / 2f

        // Apply transformations to center and scale the coordinate system (including zoom and pan)
        withTransform({
            translate(left = centerX, top = centerY)
            translate(left = panOffset.x, top = panOffset.y)
            scale(scaleX = scale * zoomScale, scaleY = scale * zoomScale, pivot = Offset.Zero)
        }) {
            // In transit/synastry view, use fixed zodiac (0.0) like web version
            // In natal view, rotate by ascendant so ASC is at 9 o'clock
            val chartAscendant = if (isTransitView || isSynastryView) 0.0 else ascendant

            // 1. Draw background circles
            drawBackgroundCircles()

            // 1b. If transit view, draw outer transit ring circles and house cusp lines
            if (isTransitView && person != null) {
                drawTransitRingCircles()
                drawTransitHouseCuspLines(selectedTransitDateTime, person, textMeasurer)
            }

            // 1c. If synastry view, draw outer synastry ring circles and house cusps
            if (isSynastryView && synastryChartData != null) {
                drawTransitRingCircles()  // Use same circles as transit view
                drawSynastryHouseCuspLines(synastryChartData, textMeasurer)  // Person 2's houses
            }

            // 2. Draw degree markers
            drawDegreeMarkers(chartAscendant, true) // outer
            drawDegreeMarkers(chartAscendant, false) // inner

            // 3. Draw zodiac wedges with symbols
            drawZodiacWedges(chartAscendant, textMeasurer, chartData.houses)

            // 4. Draw house wedges and cusp lines
            drawHouseWedges(chartAscendant, chartData, textMeasurer)

            // 5. Draw aspect lines (behind planets)
            if (showNatalAspects) {
                if (isSynastryView && synastryChartData != null) {
                    // Draw synastry (cross-chart) aspects
                    drawSynastryAspectLines(
                        chartAscendant,
                        chartData,
                        synastryChartData,
                        selectedAspects,
                        clickableRegions
                    )
                } else {
                    // Draw natal aspects
                    drawAspectLines(
                        chartAscendant,
                        chartData,
                        selectedAspects,
                        showCelestialAspects,
                        clickableRegions
                    )
                }
            }

            // 5b. If transit view, draw transit aspect lines (reuse cached transits)
            if (isTransitView && cachedCurrentTransits.isNotEmpty()) {
                // Draw transit-to-natal aspects
                drawTransitAspectLines(
                    chartAscendant,
                    cachedCurrentTransits,
                    chartData.planets,
                    chartData.houses,  // Pass natal houses for house determination
                    selectedAspects,
                    showCelestialAspects,
                    clickableRegions
                )
            }

            // 6. Draw planet info stacks (degrees, signs, minutes, retrograde)
            drawPlanetInfoStacks(chartAscendant, chartData, textMeasurer, selectedPlanets, showCelestialAspects)

            // 7. Draw planet markers with dashed circles
            drawPlanetMarkers(chartAscendant, chartData, textMeasurer, clickableRegions, selectedPlanets, showCelestialAspects)

            // 8. Draw planet ticks on inner circle
            drawPlanetTicks(chartAscendant, chartData, selectedPlanets, showCelestialAspects)

            // 8b. If transit view, draw transit planets and ticks (reuse cached transits)
            if (isTransitView && cachedCurrentTransits.isNotEmpty()) {
                drawTransitPlanets(chartAscendant, cachedCurrentTransits, textMeasurer, clickableRegions)
                drawTransitPlanetTicks(chartAscendant, cachedCurrentTransits)
                drawTransitPlanetLabels(chartAscendant, cachedCurrentTransits, textMeasurer)
            }

            // 8c. If synastry view, draw synastry (person 2) planets in outer ring
            if (isSynastryView && synastryChartData != null) {
                drawSynastryPlanets(chartAscendant, synastryChartData, textMeasurer, clickableRegions)
                drawSynastryPlanetTicks(chartAscendant, synastryChartData)
                drawSynastryPlanetLabels(chartAscendant, synastryChartData, textMeasurer)
            }

            // 9. Draw cardinal angle labels (ASC, DSC, IC, MC)
            // Hide in transit/synastry view to reduce clutter since chart is fixed (not rotated)
            if (!isTransitView && !isSynastryView) {
                drawCardinalLabels(chartData, textMeasurer, ascendant, false)
            }

            // 10. If transit view, draw ring labels (Inner Ring / Outer Ring)
            if (isTransitView) {
                drawRingLabels(textMeasurer)
            }
        }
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
