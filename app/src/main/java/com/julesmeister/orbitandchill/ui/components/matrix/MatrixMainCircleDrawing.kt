package com.julesmeister.orbitandchill.ui.components.matrix

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import com.julesmeister.orbitandchill.data.MatrixCalculation
import com.julesmeister.orbitandchill.service.ArcanaInfoService

/**
 * Main position circles and inner circle element drawing functions.
 *
 * Contains:
 * - drawPositionCircles: Main A-I position circles with hover/selection states
 * - drawInnerCircleElements: Inner circle elements (talent, heart, earth purpose)
 */

/**
 * Draw inner circle elements - Matches React responsive.innerElements exactly
 * React values from getMatrixResponsiveValues():
 * - talent: { offsetX: 0, offsetY: -120, radius: 20 }
 * - guard: { offsetX: -225, offsetY: 0, radius: 16 }
 * - earthPurpose: { offsetX: -130, offsetY: 0, radius: 16 }
 * - heart: { offsetX: 50, offsetY: 0, radius: 22 }
 */
fun DrawScope.drawInnerCircleElements(
    positions: Map<String, Offset>,
    matrix: MatrixCalculation,
    selectedPosition: String?,
    hoveredPosition: String?,
    scale: Float
) {
    val centerX = positions["E"]!!.x
    val centerY = positions["E"]!!.y

    // Data class for inner element properties
    data class InnerElement(
        val label: String,
        val value: Int,
        val position: Offset,
        val baseRadius: Float,
        val fontSize: Float
    )

    // Inner elements matching React's responsive values exactly
    val innerElements = listOf(
        // Heart/Power of Ancestors - matches React HEART_POWER/POWER_OF_ANCESTORS
        InnerElement("Heart", matrix.innerCircle.heart, Offset(centerX + 50f * scale, centerY), 22f, 18f),

        // Talent/Heart's Desire - matches React TALENT position
        InnerElement("Talent", matrix.innerCircle.talent, Offset(centerX, centerY - 120f * scale), 20f, 14f),

        // Earth Purpose/Heart Wishes - matches React earthPurpose
        InnerElement("Earth Purpose", matrix.innerCircle.earthPurpose, Offset(centerX - 130f * scale, centerY), 16f, 11f)
    )

    innerElements.forEach { element ->
        val arcanaInfo = ArcanaInfoService.getArcanaInfo(element.value)
        val isHovered = element.label == hoveredPosition
        val isSelected = element.label == selectedPosition

        // Apply hover effect - 10% larger when hovered
        val circleRadius = element.baseRadius * scale * if (isHovered) 1.1f else 1f

        // Draw circle with arcana color
        drawCircle(
            color = arcanaInfo.color,
            radius = circleRadius,
            center = element.position,
            alpha = 1f  // React uses full opacity for inner circles
        )

        // Draw border (stroke="#000", strokeWidth = 3 when selected, 1 otherwise)
        val strokeWidth = if (isSelected) 3f else 1f
        drawCircle(
            color = Color.Black,
            radius = circleRadius,
            center = element.position,
            style = Stroke(width = strokeWidth * scale)
        )

        // Draw arcana number with contrast-aware text color
        val textColor = if (isColorDark(arcanaInfo.color)) {
            android.graphics.Color.WHITE
        } else {
            android.graphics.Color.BLACK
        }

        drawContext.canvas.nativeCanvas.apply {
            val paint = android.graphics.Paint().apply {
                color = textColor
                textSize = element.fontSize * scale
                textAlign = android.graphics.Paint.Align.CENTER
                isFakeBoldText = true
            }
            drawText(
                element.value.toString(),
                element.position.x,
                element.position.y + paint.textSize / 3,
                paint
            )
        }
    }
}

/**
 * Draw main position circles with hover and selection states
 * Matches React responsive values:
 * - circleRadius: { center: 36, outer: 25 }
 * - fontSize: { center: 25, outer: 21 }
 */
fun DrawScope.drawPositionCircles(
    positions: Map<String, Offset>,
    matrix: MatrixCalculation,
    selectedPosition: String?,
    hoveredPosition: String?,
    scale: Float
) {
    val values = mapOf(
        "A" to matrix.basePoints.aPoint,
        "B" to matrix.basePoints.bPoint,
        "C" to matrix.basePoints.cPoint,
        "D" to matrix.basePoints.dPoint,
        "F" to matrix.straightSquare.fPoint,
        "G" to matrix.straightSquare.gPoint,
        "H" to matrix.straightSquare.hPoint,
        "I" to matrix.straightSquare.iPoint,
        "E" to matrix.centerPoints.ePoint
    )

    values.forEach { (key, value) ->
        val position = positions[key]!!
        val arcanaInfo = ArcanaInfoService.getArcanaInfo(value)
        val isCenter = key == "E"
        val isSelected = key == selectedPosition
        val isHovered = key == hoveredPosition

        // Circle sizes matching React responsive values
        // React: circleRadius.center = 36, circleRadius.outer = 25
        val baseRadius = if (isCenter) 36f else 25f
        val circleRadius = baseRadius * scale * if (isHovered) 1.1f else 1f

        // Draw circle with arcana color
        drawCircle(
            color = arcanaInfo.color,
            radius = circleRadius,
            center = position,
            alpha = 1f  // React uses full opacity
        )

        // Draw border (strokeWidth = 3 when selected, 1 otherwise)
        val strokeWidth = if (isSelected) 3f else 1f
        drawCircle(
            color = Color.Black,  // React uses stroke="#000" for all
            radius = circleRadius,
            center = position,
            style = Stroke(width = strokeWidth * scale)
        )

        // Draw arcana number with contrast-aware text color
        // React: fontSize.center = 25, fontSize.outer = 21
        val fontSize = if (isCenter) 25f else 21f
        val textColor = if (isColorDark(arcanaInfo.color)) {
            android.graphics.Color.WHITE
        } else {
            android.graphics.Color.BLACK
        }

        drawContext.canvas.nativeCanvas.apply {
            val paint = android.graphics.Paint().apply {
                color = textColor
                textSize = fontSize * scale
                textAlign = android.graphics.Paint.Align.CENTER
                isFakeBoldText = true
            }
            drawText(
                value.toString(),
                position.x,
                position.y + paint.textSize / 3,
                paint
            )
        }
    }

    // Note: Family center (J) is NOT visibly rendered in React as a separate circle
    // It's only used for calculations and interpretations
}
