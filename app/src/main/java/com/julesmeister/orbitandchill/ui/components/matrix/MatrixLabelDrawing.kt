package com.julesmeister.orbitandchill.ui.components.matrix

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import com.julesmeister.orbitandchill.data.KarmicTail

/**
 * Matrix of Destiny Label Drawing Functions
 * This file contains DrawScope extension functions for rendering text labels and the karmic tail:
 * - Age labels at outer positions (0, 10, 20, 30, 40, 50, 60, 70)
 * - Karmic tail circles and labels
 *
 * Dependencies:
 * - ArcanaInfoService: Color mapping for arcana numbers (karmic tail)
 */

/**
 * Draw age labels at outer positions - Matches React getAgeLabelProps
 * Ages: A=0, F=10, B=20, G=30, C=40, H=50, D=60, I=70
 */
fun DrawScope.drawAgeLabels(positions: Map<String, Offset>, scale: Float) {
    val ageLabels = mapOf(
        "A" to "0",
        "F" to "10",
        "B" to "20",
        "G" to "30",
        "C" to "40",
        "H" to "50",
        "D" to "60",
        "I" to "70"
    )

    ageLabels.forEach { (key, age) ->
        val position = positions[key]!!

        // Circle radius matches outer positions (25 in React)
        val circleRadius = 25f * scale
        val labelOffset = 20f * scale

        // Calculate offsets matching React's getAgeLabelProps logic
        val (offsetX, offsetY, textAnchor) = when (key) {
            "A" -> Triple(-circleRadius - labelOffset, 0f, android.graphics.Paint.Align.RIGHT)
            "C" -> Triple(circleRadius + labelOffset, 0f, android.graphics.Paint.Align.LEFT)
            "B" -> Triple(0f, -circleRadius - labelOffset * 0.75f, android.graphics.Paint.Align.CENTER)
            "D" -> Triple(0f, circleRadius + labelOffset, android.graphics.Paint.Align.CENTER)
            "F" -> Triple(-circleRadius * 0.7f - labelOffset, -circleRadius * 0.7f - labelOffset * 0.5f, android.graphics.Paint.Align.RIGHT)
            "G" -> Triple(circleRadius * 0.7f + labelOffset, -circleRadius * 0.7f - labelOffset * 0.5f, android.graphics.Paint.Align.LEFT)
            "H" -> Triple(circleRadius * 0.7f + labelOffset, circleRadius * 0.7f + labelOffset * 0.5f, android.graphics.Paint.Align.LEFT)
            "I" -> Triple(-circleRadius * 0.7f - labelOffset, circleRadius * 0.7f + labelOffset * 0.5f, android.graphics.Paint.Align.RIGHT)
            else -> Triple(0f, 0f, android.graphics.Paint.Align.CENTER)
        }

        drawContext.canvas.nativeCanvas.apply {
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.BLACK
                textSize = 11f * scale
                textAlign = textAnchor
                isFakeBoldText = true
                alpha = (0.8f * 255).toInt()  // React uses opacity="0.8"
            }
            drawText(
                age,
                position.x + offsetX,
                position.y + offsetY + paint.textSize / 3,
                paint
            )
        }
    }
}

/**
 * Draw karmic tail below the octagram
 * Matches React responsive.innerElements.karmicTail:
 * { leftOffsetX: -60, centerOffsetX: 0, rightOffsetX: 60, offsetY: 380, radius: 16 }
 */
fun DrawScope.drawKarmicTail(
    centerX: Float,
    centerY: Float,
    radius: Float,
    karmicTail: KarmicTail,
    scale: Float
) {
    // React uses offsetY: 380 from center for karmic tail position
    val tailY = centerY + 380f * scale
    val spacing = 60f * scale  // React: leftOffsetX: -60, rightOffsetX: 60

    // Three karmic tail circles: left (d1), center (d2), right (d)
    val tails = listOf(
        Triple(centerX - spacing, tailY, karmicTail.d1),  // Left
        Triple(centerX, tailY, karmicTail.d2),            // Center
        Triple(centerX + spacing, tailY, karmicTail.d)    // Right
    )

    tails.forEach { (x, y, value) ->
        val arcanaInfo = com.julesmeister.orbitandchill.service.ArcanaInfoService.getArcanaInfo(value)
        val circleRadius = 16f * scale  // React: karmicTail.radius = 16

        // Draw circle with arcana color
        drawCircle(
            color = arcanaInfo.color,
            radius = circleRadius,
            center = Offset(x, y),
            alpha = 1f  // React uses full opacity
        )

        // Draw border (stroke="#000", strokeWidth="1")
        drawCircle(
            color = Color.Black,
            radius = circleRadius,
            center = Offset(x, y),
            style = Stroke(width = 1f * scale)
        )

        // Draw arcana number
        drawContext.canvas.nativeCanvas.apply {
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.BLACK
                textSize = 14f * scale
                textAlign = android.graphics.Paint.Align.CENTER
                isFakeBoldText = true
            }
            drawText(
                value.toString(),
                x,
                y + paint.textSize / 3,
                paint
            )
        }
    }

    // Karmic tail label below circles
    drawContext.canvas.nativeCanvas.apply {
        val paint = android.graphics.Paint().apply {
            color = android.graphics.Color.GRAY
            textSize = 10f * scale
            textAlign = android.graphics.Paint.Align.CENTER
        }
        drawText(
            "Karmic Tail",
            centerX,
            tailY + 35f * scale,
            paint
        )
    }
}
