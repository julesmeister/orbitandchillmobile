package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.service.ZODIAC_COLORS

/**
 * Zodiac wedge rendering - extracted for optimization and clarity
 * Draws the zodiac ring with signs, degrees, and minutes
 */

/**
 * Draw zodiac wedges with colored backgrounds and zodiac symbols with degree/minute labels
 */
@OptIn(androidx.compose.ui.text.ExperimentalTextApi::class)
internal fun DrawScope.drawZodiacWedges(
    ascendant: Double,
    textMeasurer: TextMeasurer,
    houses: List<HousePosition>
) {
    val innerRadius = 420f
    val outerRadius = 525f

    for (index in 0 until 12) {
        val signStartLongitude = index * 30.0
        val signEndLongitude = signStartLongitude + 30

        // Draw wedge background
        drawZodiacWedgeBackground(
            signStartLongitude = signStartLongitude,
            ascendant = ascendant,
            innerRadius = innerRadius,
            outerRadius = outerRadius,
            colorIndex = index
        )

        // Draw separator line at start of wedge
        drawZodiacSeparatorLine(
            signStartLongitude = signStartLongitude,
            ascendant = ascendant,
            innerRadius = innerRadius,
            outerRadius = outerRadius
        )

        // Draw zodiac symbol with degree/minute labels
        drawZodiacSymbolWithLabels(
            signStartLongitude = signStartLongitude,
            ascendant = ascendant,
            innerRadius = innerRadius,
            outerRadius = outerRadius,
            zodiacIndex = index,
            textMeasurer = textMeasurer,
            houses = houses
        )
    }
}

/**
 * Draw the colored background of a zodiac wedge
 */
private fun DrawScope.drawZodiacWedgeBackground(
    signStartLongitude: Double,
    ascendant: Double,
    innerRadius: Float,
    outerRadius: Float,
    colorIndex: Int
) {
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

    val color = parseHexColor(ZODIAC_COLORS[colorIndex])
    drawPath(
        path = path,
        color = color.copy(alpha = 0.6f)
    )
}

/**
 * Draw separator line between zodiac wedges
 */
private fun DrawScope.drawZodiacSeparatorLine(
    signStartLongitude: Double,
    ascendant: Double,
    innerRadius: Float,
    outerRadius: Float
) {
    val separatorColor = Color(0xFF1F2937)  // Solid dark gray, no transparency
    val separatorStart = getCanvasCoordinates(signStartLongitude, ascendant, innerRadius.toDouble())
    val separatorEnd = getCanvasCoordinates(signStartLongitude, ascendant, outerRadius.toDouble())
    drawLine(
        color = separatorColor,
        start = Offset(separatorStart.first.toFloat(), separatorStart.second.toFloat()),
        end = Offset(separatorEnd.first.toFloat(), separatorEnd.second.toFloat()),
        strokeWidth = 2f
    )
}

/**
 * Draw zodiac symbol with degree on left and minute on right
 * Text is rotated to be tangent to the circle (horizontal relative to the wedge)
 */
@OptIn(androidx.compose.ui.text.ExperimentalTextApi::class)
private fun DrawScope.drawZodiacSymbolWithLabels(
    signStartLongitude: Double,
    ascendant: Double,
    innerRadius: Float,
    outerRadius: Float,
    zodiacIndex: Int,
    textMeasurer: TextMeasurer,
    houses: List<HousePosition>
) {
    val textRadius = (innerRadius + outerRadius) / 2
    val wedgeCenterAngle = signStartLongitude + 15  // Center of the 30° wedge
    val centerPos = getCanvasCoordinates(wedgeCenterAngle, ascendant, textRadius.toDouble())

    // Find which house cusp falls in this zodiac sign and show its degree within the sign (0-30°)
    // signStartLongitude is the start of this zodiac sign (0° for Aries, 30° for Taurus, etc.)
    val signEndLongitude = signStartLongitude + 30

    // Find the first house cusp that falls within this zodiac sign
    val houseCuspInSign = houses.firstOrNull { house ->
        val cuspLon = house.cusp
        cuspLon >= signStartLongitude && cuspLon < signEndLongitude
    }

    val degreeInSign = if (houseCuspInSign != null) {
        // Show where the house cusp falls within this zodiac sign (0-30°)
        houseCuspInSign.cusp % 30
    } else {
        // No house cusp in this sign, show the center degree (15°)
        15.0
    }

    val degrees = degreeInSign.toInt()
    val minutes = ((degreeInSign - degrees) * 60).toInt()

    // Mathematical approach for text following circular arc:
    // For a point at angle θ on a circle, text should rotate by -θ to be tangent
    //
    // Our coordinate system:
    // - getCanvasCoordinates uses: angleRad = ((relativeAngle + 180) % 360) * PI / 180
    // - x = cos(angleRad) * radius, y = -sin(angleRad) * radius
    //
    // For text tangent to circle (perpendicular to radius), the rotation is the angle itself
    // But we need to negate it because canvas Y axis is inverted
    val relativeAngle = (wedgeCenterAngle - ascendant + 360) % 360
    val canvasAngle = (relativeAngle + 180) % 360

    // DIFFERENT rotation formulas for left vs right sides
    // The base formula alone can't work for both sides - we need separate calculations
    val rotationAngle = if (canvasAngle < 90 || canvasAngle > 270) {
        // LEFT side (0° to 90° and 270° to 360°)
        // Both sides upside down now, rotate both by 180°
        (-canvasAngle + 90 + 180 + 180).toFloat()
    } else {
        // RIGHT side (90° to 270°)
        // Add 180° to flip it back
        (-canvasAngle - 90 + 180).toFloat()
    }

    // Debug logging
    android.util.Log.d("ZODIAC_ROTATION", "Wedge $zodiacIndex: wedgeCenter=$wedgeCenterAngle°, relAngle=$relativeAngle°, canvasAngle=$canvasAngle°, rotation=$rotationAngle°")

    // Measure all text elements
    val zodiacChar = getZodiacFontChar(zodiacIndex)
    val symbolLayoutResult = textMeasurer.measure(
        text = AnnotatedString(zodiacChar),
        style = TextStyle(
            fontSize = 19.sp,
            color = Color(0xFF1F2937),
            fontFamily = com.julesmeister.orbitandchill.ui.components.zodiacFontFamily
        )
    )

    val degreeText = "$degrees°"
    val degreeLayoutResult = textMeasurer.measure(
        text = AnnotatedString(degreeText),
        style = TextStyle(
            fontSize = 9.sp,
            color = Color(0xFF1F2937)
        )
    )

    val minuteText = "$minutes'"
    val minuteLayoutResult = textMeasurer.measure(
        text = AnnotatedString(minuteText),
        style = TextStyle(
            fontSize = 9.sp,
            color = Color(0xFF1F2937)
        )
    )

    // Rotate all text to be tangent to the circle (horizontal relative to wedge)
    rotate(rotationAngle, pivot = Offset(centerPos.first.toFloat(), centerPos.second.toFloat())) {
        // Draw zodiac symbol in center
        drawText(
            textLayoutResult = symbolLayoutResult,
            topLeft = Offset(
                centerPos.first.toFloat() - symbolLayoutResult.size.width / 2,
                centerPos.second.toFloat() - symbolLayoutResult.size.height / 2
            )
        )

        // Draw degree on the left
        drawText(
            textLayoutResult = degreeLayoutResult,
            topLeft = Offset(
                centerPos.first.toFloat() - symbolLayoutResult.size.width / 2 - degreeLayoutResult.size.width - 12f,
                centerPos.second.toFloat() - degreeLayoutResult.size.height / 2
            )
        )

        // Draw minute on the right
        drawText(
            textLayoutResult = minuteLayoutResult,
            topLeft = Offset(
                centerPos.first.toFloat() + symbolLayoutResult.size.width / 2 + 12f,
                centerPos.second.toFloat() - minuteLayoutResult.size.height / 2
            )
        )
    }
}
