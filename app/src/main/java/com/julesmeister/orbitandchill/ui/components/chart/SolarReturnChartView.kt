package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.PLANET_COLORS
import com.julesmeister.orbitandchill.service.PLANET_SYMBOLS
import com.julesmeister.orbitandchill.service.SolarReturnService
import kotlin.math.*

private val DEFAULT_PLANETS = setOf("sun", "moon", "mercury", "venus", "mars", "jupiter", "saturn", "uranus", "neptune", "pluto")

@OptIn(ExperimentalTextApi::class)
@Composable
fun SolarReturnChartView(
    chartData: NatalChartData?,
    person: Person?,
    onPlanetClick: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    if (chartData == null || person == null) return

    val ascendant = chartData.ascendant

    val configuration = LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp.dp
    val chartSize = minOf(screenWidthDp * 0.99f, 1200.dp)

    val textMeasurer = rememberTextMeasurer()

    val srResult = remember(person.id, chartData.ascendant) {
        SolarReturnService.calculateSolarReturn(person, chartData)
    }
    val srChart = srResult.solarReturnChart

    val clickableRegions = remember { mutableListOf<ClickableRegion>() }
    val viewBoxSize = 1450.0

    var zoomScale by remember { mutableStateOf(1f) }
    var panOffset by remember { mutableStateOf(Offset.Zero) }

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentSize(Alignment.Center)
            .size(chartSize)
            .then(modifier)
            .pointerInput(Unit) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    do {
                        val event = awaitPointerEvent()
                        val pointerCount = event.changes.size
                        if (pointerCount >= 2) {
                            val zoom = event.calculateZoom()
                            zoomScale = (zoomScale * zoom).coerceIn(0.5f, 5f)
                            val pan = event.calculatePan()
                            panOffset += pan
                            event.changes.forEach { it.consume() }
                        }
                    } while (event.changes.any { it.pressed })
                }
            }
            .pointerInput(srChart.planets.size, zoomScale, panOffset) {
                detectTapGestures { offset ->
                    val centerX = size.width / 2f
                    val centerY = size.height / 2f
                    val baseScale = size.width / viewBoxSize.toFloat()
                    val adjustedX = (offset.x - centerX - panOffset.x) / zoomScale
                    val adjustedY = (offset.y - centerY - panOffset.y) / zoomScale
                    val chartX = (adjustedX / baseScale).toDouble()
                    val chartY = (adjustedY / baseScale).toDouble()
                    clickableRegions.find { it.contains(chartX, chartY) }?.let { region ->
                        if (region is ClickableRegion.Planet) onPlanetClick(region.planetName)
                    }
                }
            }
    ) {
        clickableRegions.clear()

        val scale = size.width / viewBoxSize.toFloat()
        val centerX = size.width / 2f
        val centerY = size.height / 2f

        withTransform({
            translate(left = centerX, top = centerY)
            translate(left = panOffset.x, top = panOffset.y)
            scale(scaleX = scale * zoomScale, scaleY = scale * zoomScale, pivot = Offset.Zero)
        }) {
            val chartAscendant = 0.0

            drawBackgroundCircles()
            drawSrRingCircles()
            drawSrHouseCuspLines(srChart, textMeasurer)

            drawDegreeMarkers(chartAscendant, true)
            drawDegreeMarkers(chartAscendant, false)

            drawZodiacWedges(chartAscendant, textMeasurer, chartData.houses)

            drawHouseWedges(chartAscendant, chartData, textMeasurer)

            drawAspectLines(chartAscendant, chartData, DEFAULT_PLANETS, false, clickableRegions)
            drawSrToNatalAspectLines(chartAscendant, chartData, srChart, clickableRegions)

            drawPlanetInfoStacks(chartAscendant, chartData, textMeasurer, DEFAULT_PLANETS, false)

            drawPlanetMarkers(chartAscendant, chartData, textMeasurer, clickableRegions, DEFAULT_PLANETS, false)

            drawPlanetTicks(chartAscendant, chartData, DEFAULT_PLANETS, false)

            drawSrPlanets(chartAscendant, srChart, textMeasurer, clickableRegions)
            drawSrPlanetTicks(chartAscendant, srChart)
            drawSrPlanetLabels(chartAscendant, srChart, textMeasurer)

            drawRingLabels(textMeasurer, "Natal", "Solar Return ${srResult.year}")
        }
    }
}

// ── SR Outer Ring Drawing ──────────────────────────────────────────────

private fun DrawScope.drawSrRingCircles() {
    val lineColor = Color(0xFF333333)
    drawCircle(color = lineColor, radius = 610f, center = Offset(0f, 0f), style = Stroke(width = 2f))
}

private fun DrawScope.drawSrHouseCuspLines(srChart: NatalChartData, textMeasurer: TextMeasurer) {
    val innerRadius = 525.0
    val outerRadius = 610.0

    val cuspStrokeAngular = Color(0xFF000000)
    val cuspStrokeNormal = Color(0xFF374151)
    val houseTextColor = Color(0xFF1F2937)

    for (i in 0 until 12) {
        val currentHouse = srChart.houses[i]
        val nextHouse = srChart.houses[(i + 1) % 12]

        val currentHouseCusp = currentHouse.cusp
        var nextHouseCusp = nextHouse.cusp

        if (nextHouseCusp < currentHouseCusp) {
            nextHouseCusp += 360.0
        }

        val lineInner = getCanvasCoordinates(currentHouseCusp, 0.0, innerRadius)
        val lineOuter = getCanvasCoordinates(currentHouseCusp, 0.0, outerRadius)

        val isAngularHouse = listOf(1, 4, 7, 10).contains(currentHouse.number)
        val strokeWidth = if (isAngularHouse) 2.5f else 1f
        val opacity = if (isAngularHouse) 0.8f else 0.5f
        val strokeColor = if (isAngularHouse) cuspStrokeAngular else cuspStrokeNormal

        drawLine(
            color = strokeColor.copy(alpha = opacity),
            start = Offset(lineInner.first.toFloat(), lineInner.second.toFloat()),
            end = Offset(lineOuter.first.toFloat(), lineOuter.second.toFloat()),
            strokeWidth = strokeWidth
        )

        val midAngle = (currentHouseCusp + nextHouseCusp) / 2.0
        val textRadius = 567.5
        val textPos = getCanvasCoordinates(midAngle, 0.0, textRadius)

        val textLayoutResult = textMeasurer.measure(
            text = AnnotatedString(currentHouse.number.toString()),
            style = TextStyle(
                fontSize = 12.sp,
                color = houseTextColor,
                fontWeight = FontWeight.Normal
            )
        )

        drawText(
            textLayoutResult = textLayoutResult,
            topLeft = Offset(
                textPos.first.toFloat() - textLayoutResult.size.width / 2,
                textPos.second.toFloat() - textLayoutResult.size.height / 2
            )
        )
    }
}

private fun DrawScope.drawSrPlanets(
    ascendant: Double,
    srChart: NatalChartData,
    textMeasurer: TextMeasurer,
    clickableRegions: MutableList<ClickableRegion>
) {
    val transitRadius = 575.0
    val circleRadius = 20f
    val pointerStartRadius = 525.0
    val pointerEndRadius = 555.0
    val pointerColor = Color(0xFF475569)
    val retrogradeColor = Color(0xFFDC2626)

    srChart.planets.filter { it.isPlanet }.forEach { planet ->
        val pos = getCanvasCoordinates(planet.longitude, ascendant, transitRadius)
        val pointerStart = getCanvasCoordinates(planet.longitude, ascendant, pointerStartRadius)
        val pointerEnd = getCanvasCoordinates(planet.longitude, ascendant, pointerEndRadius)
        val normalizedName = planet.name.lowercase()
        val color = PLANET_COLORS[normalizedName]?.let { parseHexColor(it) } ?: Color(0xFF6B7280)
        val symbol = PLANET_SYMBOLS[normalizedName] ?: planet.name.first().uppercase()

        drawLine(
            color = pointerColor.copy(alpha = 0.8f),
            start = Offset(pointerStart.first.toFloat(), pointerStart.second.toFloat()),
            end = Offset(pointerEnd.first.toFloat(), pointerEnd.second.toFloat()),
            strokeWidth = 1.5f
        )

        drawCircle(
            color = color.copy(alpha = 0.8f),
            radius = circleRadius,
            center = Offset(pos.first.toFloat(), pos.second.toFloat()),
            style = Stroke(width = 2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f))
        )

        val fontSize = 11.sp
        val planetText = textMeasurer.measure(
            text = AnnotatedString(symbol),
            style = TextStyle(fontSize = fontSize, color = color)
        )
        drawText(
            textLayoutResult = planetText,
            topLeft = Offset(
                pos.first.toFloat() - planetText.size.width / 2,
                pos.second.toFloat() - planetText.size.height / 2
            )
        )

        if (planet.retrograde) {
            val retrogradePos = getCanvasCoordinates(planet.longitude - 3.0, ascendant, transitRadius)
            val retrogradeText = textMeasurer.measure(
                text = AnnotatedString("℞"),
                style = TextStyle(fontSize = 7.sp, color = retrogradeColor, fontWeight = FontWeight.Bold)
            )
            drawText(
                textLayoutResult = retrogradeText,
                topLeft = Offset(
                    retrogradePos.first.toFloat() - retrogradeText.size.width / 2,
                    retrogradePos.second.toFloat() - retrogradeText.size.height / 2
                )
            )
        }

        clickableRegions.add(
            ClickableRegion.Planet(
                planetName = planet.name.replaceFirstChar { it.uppercase() },
                center = Pair(pos.first, pos.second),
                radius = circleRadius.toDouble() * 1.5
            )
        )
    }
}

private fun DrawScope.drawSrPlanetTicks(ascendant: Double, srChart: NatalChartData) {
    srChart.planets.filter { it.isPlanet }.forEach { planet ->
        val normalizedName = planet.name.lowercase()
        val color = PLANET_COLORS[normalizedName]?.let { parseHexColor(it) } ?: Color(0xFF6B7280)

        // Outer tick on SR ring (r=610) — matching transit style
        val outerRadius = 610.0
        val outerInnerRadius = 610.0 - 8.0
        val outerPos = getCanvasCoordinates(planet.longitude, ascendant, outerRadius)
        val outerInnerPos = getCanvasCoordinates(planet.longitude, ascendant, outerInnerRadius)

        drawLine(
            color = color,
            start = Offset(outerPos.first.toFloat(), outerPos.second.toFloat()),
            end = Offset(outerInnerPos.first.toFloat(), outerInnerPos.second.toFloat()),
            strokeWidth = 2.5f
        )

        // Inner tick on innermost house ring edge (r=210) — matching natal/transit planet style
        val houseRingRadius = 210.0
        val tickInnerRadius = 200.0
        val houseRingPos = getCanvasCoordinates(planet.longitude, ascendant, houseRingRadius)
        val tickInnerPos = getCanvasCoordinates(planet.longitude, ascendant, tickInnerRadius)

        drawLine(
            color = color.copy(alpha = 0.9f),
            start = Offset(houseRingPos.first.toFloat(), houseRingPos.second.toFloat()),
            end = Offset(tickInnerPos.first.toFloat(), tickInnerPos.second.toFloat()),
            strokeWidth = 2.5f
        )

        drawCircle(
            color = color.copy(alpha = 0.9f),
            radius = 2.5f,
            center = Offset(tickInnerPos.first.toFloat(), tickInnerPos.second.toFloat())
        )
    }
}

private fun DrawScope.drawSrPlanetLabels(
    ascendant: Double,
    srChart: NatalChartData,
    textMeasurer: TextMeasurer
) {
    val labelRadius = 638.0
    val labelColor = Color(0xFF1F2937)
    val degreeColor = Color(0xFF6B7280)

    srChart.planets.filter { it.isPlanet }.forEach { planet ->
        val pos = getCanvasCoordinates(planet.longitude, ascendant, labelRadius)
        val degree = ((planet.longitude % 30.0) * 60.0).toInt() / 60.0
        val degreeStr = "${degree.toInt()}°"
        val label = "${planet.name.replaceFirstChar { it.uppercase() }} ${planet.sign.take(3)} $degreeStr"
        val planetText = textMeasurer.measure(
            text = AnnotatedString(label),
            style = TextStyle(fontSize = 7.sp, color = labelColor)
        )
        drawText(
            textLayoutResult = planetText,
            topLeft = Offset(
                pos.first.toFloat() - planetText.size.width / 2,
                pos.second.toFloat() - planetText.size.height / 2
            )
        )
    }
}

private fun DrawScope.drawRingLabels(textMeasurer: TextMeasurer, innerLabel: String, outerLabel: String) {
    val labelColor = Color(0xFF374151)
    val subTextColor = Color(0xFF6B7280)
    val titleFontSize = 8.sp
    val subTextFontSize = 7.sp
    val xPos = -620.0

    val innerText = textMeasurer.measure(
        text = AnnotatedString(innerLabel),
        style = TextStyle(fontSize = titleFontSize, color = labelColor, fontWeight = FontWeight.SemiBold)
    )
    drawText(textLayoutResult = innerText, topLeft = Offset(xPos.toFloat(), 600f))

    val innerSub = textMeasurer.measure(
        text = AnnotatedString("Birth chart"),
        style = TextStyle(fontSize = subTextFontSize, color = subTextColor)
    )
    drawText(textLayoutResult = innerSub, topLeft = Offset(xPos.toFloat(), (600 + innerText.size.height).toFloat()))

    val outerText = textMeasurer.measure(
        text = AnnotatedString(outerLabel),
        style = TextStyle(fontSize = titleFontSize, color = labelColor, fontWeight = FontWeight.SemiBold)
    )
    drawText(textLayoutResult = outerText, topLeft = Offset(xPos.toFloat(), 642f))

    val outerSub = textMeasurer.measure(
        text = AnnotatedString("Solar Return positions"),
        style = TextStyle(fontSize = subTextFontSize, color = subTextColor)
    )
    drawText(textLayoutResult = outerSub, topLeft = Offset(xPos.toFloat(), (642 + outerText.size.height).toFloat()))
}

private fun DrawScope.drawSrToNatalAspectLines(
    ascendant: Double,
    natalChart: NatalChartData,
    srChart: NatalChartData,
    clickableRegions: MutableList<ClickableRegion>
) {
    val natalPlanets = natalChart.planets.filter { it.isPlanet && it.name in DEFAULT_PLANETS }
    val srPlanets = srChart.planets.filter { it.isPlanet && it.name in DEFAULT_PLANETS }

    val aspectRadius = 200.0

    data class AspectMatch(val type: String, val color: Color)

    srPlanets.forEach { srPlanet ->
        natalPlanets.forEach { natalPlanet ->
            var angle = abs(srPlanet.longitude - natalPlanet.longitude)
            if (angle > 180.0) angle = 360.0 - angle

            val match = when {
                angle <= 8.0 -> AspectMatch("conjunction", Color(0xFFEF4444))
                angle in 54.0..66.0 -> AspectMatch("sextile", Color(0xFF8B5CF6))
                angle in 83.0..97.0 -> AspectMatch("square", Color(0xFFF59E0B))
                angle in 112.0..128.0 -> AspectMatch("trine", Color(0xFF10B981))
                angle >= 172.0 -> AspectMatch("opposition", Color(0xFF3B82F6))
                else -> null
            }
            if (match == null) return@forEach

            val srPos = getCanvasCoordinates(srPlanet.longitude, ascendant, aspectRadius)
            val natalPos = getCanvasCoordinates(natalPlanet.longitude, ascendant, aspectRadius)

            val pathEffect = when (match.type) {
                "conjunction", "opposition" -> null
                "trine", "sextile" -> PathEffect.dashPathEffect(floatArrayOf(4f, 2f), 0f)
                "square" -> PathEffect.dashPathEffect(floatArrayOf(8f, 4f), 0f)
                else -> null
            }

            val opacity = 0.5f
            drawLine(
                color = match.color.copy(alpha = opacity),
                start = Offset(srPos.first.toFloat(), srPos.second.toFloat()),
                end = Offset(natalPos.first.toFloat(), natalPos.second.toFloat()),
                strokeWidth = 1.5f,
                pathEffect = pathEffect
            )

            val midX = (srPos.first + natalPos.first) / 2.0
            val midY = (srPos.second + natalPos.second) / 2.0
            drawAspectShape(
                center = Offset(midX.toFloat(), midY.toFloat()),
                aspectType = match.type,
                color = match.color.copy(alpha = opacity),
                size = 12f
            )

            clickableRegions.add(
                ClickableRegion.TransitAspect(
                    transitPlanet = srPlanet.name.replaceFirstChar { it.uppercase() },
                    natalPlanet = natalPlanet.name.replaceFirstChar { it.uppercase() },
                    aspectType = match.type,
                    start = srPos,
                    end = natalPos
                )
            )
        }
    }
}
