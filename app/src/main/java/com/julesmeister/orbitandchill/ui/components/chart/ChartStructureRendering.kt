package com.julesmeister.orbitandchill.ui.components.chart
import com.julesmeister.orbitandchill.util.DebugLog

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.*
import kotlin.math.PI

/**
 * Chart structure rendering functions (background, degree markers, zodiac wedges, house wedges)
 */

/**
 * Draw background circles at r=525 and r=420
 */
internal fun DrawScope.drawBackgroundCircles() {
    val lineColor = Color(0xFF333333)  // Much darker for better visibility

    drawCircle(
        color = lineColor,
        radius = 525f,
        center = Offset(0f, 0f),
        style = Stroke(width = 2f)
    )

    drawCircle(
        color = lineColor,
        radius = 420f,
        center = Offset(0f, 0f),
        style = Stroke(width = 2f)
    )
}

/**
 * Draw degree markers (360 ticks with varying sizes)
 */
internal fun DrawScope.drawDegreeMarkers(ascendant: Double, isOuter: Boolean) {
    val baseRadius = if (isOuter) 525.0 else 420.0

    for (i in 0 until 360) {
        val eclipticLongitude = i.toDouble()

        // Use solid dark color instead of zodiac colors for much better visibility
        val tickColor = Color(0xFF1F2937)  // Very dark gray, nearly black

        // Determine line size based on degree interval
        val (lineLength, strokeWidth) = when {
            i % 30 == 0 -> Pair(20.0, 4f)      // Major ticks at sign boundaries
            i % 10 == 0 -> Pair(12.0, 3f)      // Medium ticks
            i % 5 == 0 -> Pair(7.0, 2.5f)      // Minor ticks
            else -> Pair(4.0, 2f)              // Smallest ticks
        }

        val outerPos = if (isOuter) {
            getCanvasCoordinates(eclipticLongitude, ascendant, baseRadius)
        } else {
            getCanvasCoordinates(eclipticLongitude, ascendant, baseRadius)
        }

        val innerPos = if (isOuter) {
            getCanvasCoordinates(eclipticLongitude, ascendant, baseRadius - lineLength)
        } else {
            getCanvasCoordinates(eclipticLongitude, ascendant, baseRadius + lineLength)
        }

        drawLine(
            color = tickColor,
            start = Offset(outerPos.first.toFloat(), outerPos.second.toFloat()),
            end = Offset(innerPos.first.toFloat(), innerPos.second.toFloat()),
            strokeWidth = strokeWidth
        )
    }
}

/**
 * Draw zodiac wedges with colors and symbols
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawZodiacWedges(ascendant: Double, textMeasurer: TextMeasurer) {
    val innerRadius = 420f
    val outerRadius = 525f

    for (index in 0 until 12) {
        val signStartLongitude = index * 30.0
        val signEndLongitude = signStartLongitude + 30

        // Use manual polygon approximation (same as house wedges) - arcToRad() bleeds
        // Zodiac signs are fixed 30° width, so no variable-width issue, but still bleeds
        val segments = 30  // Optimized: 30 segments (2x faster, still smooth)
        val path = Path().apply {
            // Calculate outer arc points from START to END
            for (seg in 0..segments) {
                val fraction = seg.toDouble() / segments
                val angle = signStartLongitude + (30.0 * fraction)
                val coords = getCanvasCoordinates(angle, ascendant, outerRadius.toDouble())
                if (seg == 0) {
                    moveTo(coords.first.toFloat(), coords.second.toFloat())
                } else {
                    lineTo(coords.first.toFloat(), coords.second.toFloat())
                }
            }

            // Calculate inner arc points from END to START (reverse)
            for (seg in segments downTo 0) {
                val fraction = seg.toDouble() / segments
                val angle = signStartLongitude + (30.0 * fraction)
                val coords = getCanvasCoordinates(angle, ascendant, innerRadius.toDouble())
                lineTo(coords.first.toFloat(), coords.second.toFloat())
            }

            close()
        }

        val color = parseHexColor(ZODIAC_COLORS[index])
        drawPath(
            path = path,
            color = color.copy(alpha = 0.6f)
        )

        // Draw separator line at start of wedge (radial line from inner to outer)
        val separatorColor = Color(0xFF1F2937)  // Solid dark gray, no transparency
        val separatorStart = getCanvasCoordinates(signStartLongitude, ascendant, innerRadius.toDouble())
        val separatorEnd = getCanvasCoordinates(signStartLongitude, ascendant, outerRadius.toDouble())
        drawLine(
            color = separatorColor,
            start = Offset(separatorStart.first.toFloat(), separatorStart.second.toFloat()),
            end = Offset(separatorEnd.first.toFloat(), separatorEnd.second.toFloat()),
            strokeWidth = 2f  // Increased from 1f for better visibility
        )

        // Draw zodiac symbol using custom font (matching Qualities list)
        val textRadius = (innerRadius + outerRadius) / 2
        val textPos = getCanvasCoordinates(signStartLongitude + 15, ascendant, textRadius.toDouble())

        val zodiacChar = getZodiacFontChar(index)
        val textLayoutResult = textMeasurer.measure(
            text = AnnotatedString(zodiacChar),
            style = TextStyle(
                fontSize = 14.sp,
                color = Color(0xFF374151),
                fontFamily = com.julesmeister.orbitandchill.ui.components.zodiacFontFamily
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

/**
 * Draw house wedges with numbers and cusp lines
 * TESTING SOLUTION 7 - Oct 24, 2025: BlendMode.Clear Masking
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawHouseWedges(
    ascendant: Double,
    chartData: NatalChartData,
    textMeasurer: TextMeasurer
) {
    val innerRadius = 210f
    val outerRadius = 255f
    val lineInnerR = 255.0
    val lineOuterR = 420.0

    val houseStrokeColor = Color(0xFF000000)  // Pure black for maximum visibility
    val houseTextColor = Color(0xFF1F2937)    // Darker text
    val cuspStrokeAngular = Color(0xFF000000) // Pure black for angular houses
    val cuspStrokeNormal = Color(0xFF374151)  // Darker for normal houses

    for (i in 0 until 12) {
        val house = chartData.houses[i]
        val nextHouse = chartData.houses[(i + 1) % 12]

        val currentHouseCusp = house.cusp
        var nextHouseCusp = nextHouse.cusp

        if (nextHouseCusp < currentHouseCusp) {
            nextHouseCusp += 360
        }

        val houseSize = nextHouseCusp - currentHouseCusp

        // CRITICAL FIX: Normalize nextHouseCusp for coordinate calculations
        val normalizedNextCusp = nextHouseCusp % 360

        // DEBUG: Log house cusp values
        com.julesmeister.orbitandchill.util.DebugLog.d("HOUSE_CANVAS", "House ${house.number}: cusp=${house.cusp}°, nextCusp=$normalizedNextCusp° (normalized from $nextHouseCusp°), size=$houseSize°")

        // SOLUTION: Manually draw polygon approximation of annular sector
        // arcToRad() is BROKEN for variable-width arcs - it bleeds beyond boundaries
        // Instead: draw 60 line segments to approximate each arc (smooth enough to look circular)
        val segments = 30  // Optimized: 30 segments (2x faster, still smooth)
        val path = Path().apply {
            // Calculate outer arc points from START to END
            for (seg in 0..segments) {
                val fraction = seg.toDouble() / segments
                val angle = currentHouseCusp + (houseSize * fraction)
                val coords = getCanvasCoordinates(angle, ascendant, outerRadius.toDouble())
                if (seg == 0) {
                    moveTo(coords.first.toFloat(), coords.second.toFloat())
                } else {
                    lineTo(coords.first.toFloat(), coords.second.toFloat())
                }
            }

            // Calculate inner arc points from END to START (reverse)
            for (seg in segments downTo 0) {
                val fraction = seg.toDouble() / segments
                val angle = currentHouseCusp + (houseSize * fraction)
                val coords = getCanvasCoordinates(angle, ascendant, innerRadius.toDouble())
                lineTo(coords.first.toFloat(), coords.second.toFloat())
            }

            close()
        }

        val color = parseHexColor(HOUSE_COLORS[i])

        // Draw the manually constructed polygon - GUARANTEED to stay within boundaries
        drawPath(path = path, color = color.copy(alpha = 0.5f))

        // Draw house number at midpoint of actual house size
        val midAngle = currentHouseCusp + (houseSize / 2)
        val textRadius = (innerRadius + outerRadius) / 2
        val textPos = getCanvasCoordinates(midAngle, ascendant, textRadius.toDouble())

        val textLayoutResult = textMeasurer.measure(
            text = AnnotatedString(house.number.toString()),
            style = TextStyle(
                fontSize = 9.sp,
                color = houseTextColor
            )
        )

        drawText(
            textLayoutResult = textLayoutResult,
            topLeft = Offset(
                textPos.first.toFloat() - textLayoutResult.size.width / 2,
                textPos.second.toFloat() - textLayoutResult.size.height / 2
            )
        )

        // Draw house cusp line - extend from house ring to inner edge of zodiac ring
        // Don't extend through zodiac ring to avoid visual bleeding
        val lineInner = getCanvasCoordinates(house.cusp, ascendant, innerRadius.toDouble())
        val lineOuter = getCanvasCoordinates(house.cusp, ascendant, 420.0)  // Stop at zodiac inner edge

        val isAngularHouse = listOf(1, 4, 7, 10).contains(house.number)
        val strokeWidth = if (isAngularHouse) 3f else 1.5f
        val opacity = if (isAngularHouse) 0.9f else 0.6f
        val strokeColor = if (isAngularHouse) cuspStrokeAngular else cuspStrokeNormal

        drawLine(
            color = strokeColor.copy(alpha = opacity),
            start = Offset(lineInner.first.toFloat(), lineInner.second.toFloat()),
            end = Offset(lineOuter.first.toFloat(), lineOuter.second.toFloat()),
            strokeWidth = strokeWidth
        )
    }

    // Draw circular borders for house ring (like zodiac ring has at r=420 and r=525)
    val borderColor = Color(0xFF374151)  // Much darker gray for better visibility

    // Inner border at r=210
    drawCircle(
        color = borderColor,
        radius = innerRadius,
        center = Offset(0f, 0f),
        style = Stroke(width = 1.5f)
    )

    // Outer border at r=255
    drawCircle(
        color = borderColor,
        radius = outerRadius,
        center = Offset(0f, 0f),
        style = Stroke(width = 1.5f)
    )
}

/**
 * Draw cardinal angle labels (ASC, DSC, IC, MC)
 * AC and DC are vertical, MC and IC are horizontal
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawCardinalLabels(
    chartData: NatalChartData,
    textMeasurer: TextMeasurer,
    chartAscendant: Double,
    isTransitView: Boolean = false
) {
    val labelColor = Color(0xFFDC2626)
    val fontSize = 8.sp
    // In transit view, position labels further out to avoid overlapping outer ring
    val labelRadius = if (isTransitView) 680.0 else 580.0

    // ASC (1st house cusp) - left side, VERTICAL
    val ascendant = chartData.ascendant
    val ascSign = (ascendant / 30).toInt()
    val ascDegree = (ascendant % 30).toInt()
    val ascSignName = if (ascSign < 12) SIGN_NAMES[ascSign] else "?"
    val ascText = "AC ${ascDegree}° ${ascSignName}"

    val ascPos = getCanvasCoordinates(ascendant, chartAscendant, labelRadius)
    val ascLayout = textMeasurer.measure(
        text = AnnotatedString(ascText),
        style = TextStyle(fontSize = fontSize, color = labelColor, fontWeight = FontWeight.Bold)
    )

    // Draw AC vertically (rotated -90 degrees)
    rotate(-90f, pivot = Offset(ascPos.first.toFloat(), ascPos.second.toFloat())) {
        drawText(
            textLayoutResult = ascLayout,
            topLeft = Offset(
                ascPos.first.toFloat() - ascLayout.size.width / 2f,
                ascPos.second.toFloat() - ascLayout.size.height / 2f
            )
        )
    }

    // DSC (7th house cusp) - right side, VERTICAL
    val dsc = chartData.houses[6].cusp
    val dscSign = (dsc / 30).toInt()
    val dscDegree = (dsc % 30).toInt()
    val dscSignName = if (dscSign < 12) SIGN_NAMES[dscSign] else "?"
    val dscText = "DC ${dscDegree}° ${dscSignName}"

    val dscPos = getCanvasCoordinates(dsc, chartAscendant, labelRadius)
    val dscLayout = textMeasurer.measure(
        text = AnnotatedString(dscText),
        style = TextStyle(fontSize = fontSize, color = labelColor, fontWeight = FontWeight.Bold)
    )

    // Draw DC vertically (rotated 90 degrees)
    rotate(90f, pivot = Offset(dscPos.first.toFloat(), dscPos.second.toFloat())) {
        drawText(
            textLayoutResult = dscLayout,
            topLeft = Offset(
                dscPos.first.toFloat() - dscLayout.size.width / 2f,
                dscPos.second.toFloat() - dscLayout.size.height / 2f
            )
        )
    }

    // MC (10th house cusp) - top, HORIZONTAL
    val mc = chartData.houses[9].cusp
    val mcSign = (mc / 30).toInt()
    val mcDegree = (mc % 30).toInt()
    val mcSignName = if (mcSign < 12) SIGN_NAMES[mcSign] else "?"
    val mcText = "MC ${mcDegree}° ${mcSignName}"

    val mcPos = getCanvasCoordinates(mc, chartAscendant, labelRadius)
    val mcLayout = textMeasurer.measure(
        text = AnnotatedString(mcText),
        style = TextStyle(fontSize = fontSize, color = labelColor, fontWeight = FontWeight.Bold)
    )
    drawText(
        textLayoutResult = mcLayout,
        topLeft = Offset(
            mcPos.first.toFloat() - mcLayout.size.width / 2f,
            mcPos.second.toFloat() - mcLayout.size.height / 2f
        )
    )

    // IC (4th house cusp) - bottom, HORIZONTAL
    val ic = chartData.houses[3].cusp
    val icSign = (ic / 30).toInt()
    val icDegree = (ic % 30).toInt()
    val icSignName = if (icSign < 12) SIGN_NAMES[icSign] else "?"
    val icText = "IC ${icDegree}° ${icSignName}"

    val icPos = getCanvasCoordinates(ic, chartAscendant, labelRadius)
    val icLayout = textMeasurer.measure(
        text = AnnotatedString(icText),
        style = TextStyle(fontSize = fontSize, color = labelColor, fontWeight = FontWeight.Bold)
    )
    drawText(
        textLayoutResult = icLayout,
        topLeft = Offset(
            icPos.first.toFloat() - icLayout.size.width / 2f,
            icPos.second.toFloat() - icLayout.size.height / 2f
        )
    )
}
