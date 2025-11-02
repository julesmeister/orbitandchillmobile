package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Transit Ring Drawing - Outer ring circles and labels
 * Handles the structural elements of the transit/outer ring
 */

/**
 * Draw outer transit ring circles at r=610 and r=525
 */
internal fun DrawScope.drawTransitRingCircles() {
    val lineColor = Color(0xFF333333)

    // Outer transit circle at r=610
    drawCircle(
        color = lineColor,
        radius = 610f,
        center = Offset(0f, 0f),
        style = Stroke(width = 2f)
    )

    // Transit inner circle at r=525 (shared with natal outer)
    // Already drawn by drawBackgroundCircles, but we can emphasize it
}

/**
 * Draw ring labels (Inner Ring / Outer Ring) at bottom left with subtexts
 */
@OptIn(ExperimentalTextApi::class)
internal fun DrawScope.drawRingLabels(textMeasurer: TextMeasurer) {
    val labelColor = Color(0xFF374151)
    val subTextColor = Color(0xFF6B7280)
    val titleFontSize = 8.sp
    val subTextFontSize = 7.sp

    // Position labels at bottom left
    val xPos = -620.0
    val innerRingYPos = 600.0
    val outerRingYPos = 640.0

    // Inner Ring title
    val innerRingText = textMeasurer.measure(
        text = AnnotatedString("Inner Ring"),
        style = TextStyle(fontSize = titleFontSize, color = labelColor, fontWeight = FontWeight.SemiBold)
    )
    drawText(
        textLayoutResult = innerRingText,
        topLeft = Offset(xPos.toFloat(), innerRingYPos.toFloat())
    )

    // Inner Ring subtext (position below title with proper spacing)
    val innerRingSubText = textMeasurer.measure(
        text = AnnotatedString("Birth chart positions"),
        style = TextStyle(fontSize = subTextFontSize, color = subTextColor)
    )
    drawText(
        textLayoutResult = innerRingSubText,
        topLeft = Offset(xPos.toFloat(), (innerRingYPos + innerRingText.size.height).toFloat())
    )

    // Outer Ring title
    val outerRingText = textMeasurer.measure(
        text = AnnotatedString("Outer Ring"),
        style = TextStyle(fontSize = titleFontSize, color = labelColor, fontWeight = FontWeight.SemiBold)
    )
    drawText(
        textLayoutResult = outerRingText,
        topLeft = Offset(xPos.toFloat(), outerRingYPos.toFloat() +2)
    )

    // Outer Ring subtext (position below title with proper spacing)
    val outerRingSubText = textMeasurer.measure(
        text = AnnotatedString("Current planetary transits"),
        style = TextStyle(fontSize = subTextFontSize, color = subTextColor)
    )
    drawText(
        textLayoutResult = outerRingSubText,
        topLeft = Offset(xPos.toFloat(), (outerRingYPos + outerRingText.size.height).toFloat())
    )
}
