package com.julesmeister.orbitandchill.ui.components.chart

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
    val lineColor = Color(0xFF666666)  // Darker for better visibility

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
        val signIndex = (eclipticLongitude / 30).toInt() % 12

        val baseColor = parseHexColor(ZODIAC_COLORS[signIndex])
        val darkerColor = baseColor.copy(alpha = 0.7f)

        // Determine line size based on degree interval
        val (lineLength, strokeWidth, opacity) = when {
            i % 30 == 0 -> Triple(20.0, 3.5f, 1.0f)
            i % 10 == 0 -> Triple(12.0, 2.5f, 0.9f)
            i % 5 == 0 -> Triple(7.0, 2f, 0.75f)
            else -> Triple(4.0, 1.5f, 0.5f)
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
            color = darkerColor.copy(alpha = opacity),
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

        // Draw wedge path - only draw the fill, not stroke to avoid visible connecting lines
        val path = Path().apply {
            // Outer arc
            arcToRad(
                rect = androidx.compose.ui.geometry.Rect(
                    left = -outerRadius,
                    top = -outerRadius,
                    right = outerRadius,
                    bottom = outerRadius
                ),
                startAngleRadians = calculateAngleRad(signStartLongitude, ascendant).toFloat(),
                sweepAngleRadians = (30.0 * PI / 180.0).toFloat(),
                forceMoveTo = true
            )

            // Inner arc (reverse direction)
            arcToRad(
                rect = androidx.compose.ui.geometry.Rect(
                    left = -innerRadius,
                    top = -innerRadius,
                    right = innerRadius,
                    bottom = innerRadius
                ),
                startAngleRadians = calculateAngleRad(signEndLongitude, ascendant).toFloat(),
                sweepAngleRadians = -(30.0 * PI / 180.0).toFloat(),
                forceMoveTo = false
            )

            close()
        }

        val color = parseHexColor(ZODIAC_COLORS[index])
        drawPath(
            path = path,
            color = color.copy(alpha = 0.6f)
        )

        // Draw separator line at start of wedge (radial line from inner to outer)
        val separatorColor = Color(0xFF19181A).copy(alpha = 0.3f)
        val separatorStart = getCanvasCoordinates(signStartLongitude, ascendant, innerRadius.toDouble())
        val separatorEnd = getCanvasCoordinates(signStartLongitude, ascendant, outerRadius.toDouble())
        drawLine(
            color = separatorColor,
            start = Offset(separatorStart.first.toFloat(), separatorStart.second.toFloat()),
            end = Offset(separatorEnd.first.toFloat(), separatorEnd.second.toFloat()),
            strokeWidth = 1f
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

    val houseStrokeColor = Color(0xFF19181A)
    val houseTextColor = Color(0xFF374151)
    val cuspStrokeAngular = Color(0xFF374151)
    val cuspStrokeNormal = Color(0xFF94A3B8)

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
        android.util.Log.d("HOUSE_CANVAS", "House ${house.number}: cusp=${house.cusp}°, nextCusp=$normalizedNextCusp° (normalized from $nextHouseCusp°), size=$houseSize°")

        // SOLUTION: Manually draw polygon approximation of annular sector
        // arcToRad() is BROKEN for variable-width arcs - it bleeds beyond boundaries
        // Instead: draw 60 line segments to approximate each arc (smooth enough to look circular)
        val segments = 60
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

        // Draw house cusp line - extend from house ring inner edge through to outer planet ring
        val lineInner = getCanvasCoordinates(house.cusp, ascendant, innerRadius.toDouble())
        val lineOuter = getCanvasCoordinates(house.cusp, ascendant, lineOuterR)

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
    val borderColor = Color(0xFF9CA3AF)  // Medium gray

    // Inner border at r=210
    drawCircle(
        color = borderColor,
        radius = innerRadius,
        center = Offset(0f, 0f),
        style = Stroke(width = 2f)
    )

    // Outer border at r=255
    drawCircle(
        color = borderColor,
        radius = outerRadius,
        center = Offset(0f, 0f),
        style = Stroke(width = 2f)
    )
}

/**
 * Draw cardinal angle labels (ASC, DSC, IC, MC)
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawCardinalLabels(chartData: NatalChartData, textMeasurer: TextMeasurer) {
    val labelColor = Color(0xFFDC2626)
    val fontSize = 7.sp

    // ASC (1st house cusp) - left side, vertical
    val ascendant = chartData.ascendant
    val ascSign = (ascendant / 30).toInt()
    val ascDegree = (ascendant % 30).toInt()
    val ascSignName = if (ascSign < 12) SIGN_NAMES[ascSign] else "?"
    val ascText = "ASC: ${ascDegree}° ${ascSignName} (${String.format("%.2f", ascendant)}°)"

    val ascLayout = textMeasurer.measure(
        text = AnnotatedString(ascText),
        style = TextStyle(fontSize = fontSize, color = labelColor, fontWeight = FontWeight.Bold)
    )

    rotate(-90f, pivot = Offset(-570f, 0f)) {
        drawText(
            textLayoutResult = ascLayout,
            topLeft = Offset(-570f - ascLayout.size.width / 2f, -ascLayout.size.height / 2f)
        )
    }

    // DSC (7th house cusp) - right side, vertical
    val dsc = chartData.houses[6].cusp
    val dscSign = (dsc / 30).toInt()
    val dscDegree = (dsc % 30).toInt()
    val dscSignName = if (dscSign < 12) SIGN_NAMES[dscSign] else "?"
    val dscText = "DSC: ${dscDegree}° ${dscSignName} (${String.format("%.2f", dsc)}°)"

    val dscLayout = textMeasurer.measure(
        text = AnnotatedString(dscText),
        style = TextStyle(fontSize = fontSize, color = labelColor, fontWeight = FontWeight.Bold)
    )

    rotate(90f, pivot = Offset(570f, 0f)) {
        drawText(
            textLayoutResult = dscLayout,
            topLeft = Offset(570f - dscLayout.size.width / 2f, -dscLayout.size.height / 2f)
        )
    }

    // MC (10th house cusp) - top, horizontal
    val mc = chartData.houses[9].cusp
    val mcSign = (mc / 30).toInt()
    val mcDegree = (mc % 30).toInt()
    val mcSignName = if (mcSign < 12) SIGN_NAMES[mcSign] else "?"
    val mcText = "MC: ${mcDegree}° ${mcSignName} (${String.format("%.2f", mc)}°)"

    val mcLayout = textMeasurer.measure(
        text = AnnotatedString(mcText),
        style = TextStyle(fontSize = fontSize, color = labelColor, fontWeight = FontWeight.Bold)
    )

    drawText(
        textLayoutResult = mcLayout,
        topLeft = Offset(-mcLayout.size.width / 2f, -570f - mcLayout.size.height / 2f)
    )

    // IC (4th house cusp) - bottom, horizontal
    val ic = chartData.houses[3].cusp
    val icSign = (ic / 30).toInt()
    val icDegree = (ic % 30).toInt()
    val icSignName = if (icSign < 12) SIGN_NAMES[icSign] else "?"
    val icText = "IC: ${icDegree}° ${icSignName} (${String.format("%.2f", ic)}°)"

    val icLayout = textMeasurer.measure(
        text = AnnotatedString(icText),
        style = TextStyle(fontSize = fontSize, color = labelColor, fontWeight = FontWeight.Bold)
    )

    drawText(
        textLayoutResult = icLayout,
        topLeft = Offset(-icLayout.size.width / 2f, 570f - icLayout.size.height / 2f)
    )
}
