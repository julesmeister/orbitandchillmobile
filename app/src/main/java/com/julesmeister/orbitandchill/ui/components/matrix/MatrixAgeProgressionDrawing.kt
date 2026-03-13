package com.julesmeister.orbitandchill.ui.components.matrix

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.nativeCanvas
import com.julesmeister.orbitandchill.data.MatrixCalculation
import com.julesmeister.orbitandchill.service.ArcanaInfoService

/**
 * Age progression drawing and color utility functions for the Matrix of Destiny.
 *
 * Contains:
 * - drawAgeProgression: Draws age progression dots and labels on connection lines
 * - isColorDark: Utility to determine if a color is dark for text contrast
 */

/**
 * Draw age progression dots and labels on connection lines
 */
fun DrawScope.drawAgeProgression(
    positions: Map<String, Offset>,
    matrix: MatrixCalculation,
    scale: Float
) {
    // Draw small dots with age destiny numbers on each connection line
    matrix.ageConnections.forEach { connection ->
        val fromPos = positions[connection.from]!!
        val toPos = positions[connection.to]!!

        connection.ageBrackets.forEachIndexed { index, bracket ->
            // Position dots along the line with proper spacing
            val totalSegments = connection.ageBrackets.size + 1
            val segmentLength = 1f / totalSegments
            val buffer = segmentLength * 1.5f  // Buffer from circles
            val availableLength = 1f - (2f * buffer)
            val dotSpacing = availableLength / connection.ageBrackets.size
            val progress = buffer + (index * dotSpacing) + (dotSpacing * 0.5f)

            val x = fromPos.x + (toPos.x - fromPos.x) * progress
            val y = fromPos.y + (toPos.y - fromPos.y) * progress

            // Get destiny arcana for this age bracket
            val destinyArcana = matrix.ageDestinyMap[bracket.code] ?: 0
            val arcanaInfo = ArcanaInfoService.getArcanaInfo(destinyArcana)

            // Draw small dot - React: ageDot.radius = 3.5
            drawCircle(
                color = arcanaInfo.color,
                radius = 3.5f * scale,
                center = Offset(x, y),
                alpha = 0.6f
            )

            // Draw destiny arcana number (outward)
            val centerX = size.width / 2f
            val centerY = size.height / 2f
            val isLeft = x < centerX
            val isTop = y < centerY

            // React: ageDot.labelOffset = 11
            val labelOffsetX = if (isLeft) -11f * scale else 11f * scale
            val labelOffsetY = if (isTop) -5.5f * scale else 5.5f * scale

            drawContext.canvas.nativeCanvas.apply {
                val paint = android.graphics.Paint().apply {
                    color = android.graphics.Color.BLACK
                    textSize = 9f * scale  // React: ageDot.fontSize = 9
                    textAlign = android.graphics.Paint.Align.CENTER
                    isFakeBoldText = true
                }
                drawText(
                    destinyArcana.toString(),
                    x + labelOffsetX,
                    y + labelOffsetY + paint.textSize / 3,
                    paint
                )
            }
        }
    }
}

/**
 * Utility function to determine if a color is dark
 * Uses luminance calculation to ensure text contrast
 */
fun isColorDark(color: Color): Boolean {
    // Convert Color to RGB values (0-1 range)
    val red = color.red
    val green = color.green
    val blue = color.blue

    // Calculate relative luminance using sRGB colorspace
    // Formula: 0.2126 * R + 0.7152 * G + 0.0722 * B
    val luminance = (0.2126 * red + 0.7152 * green + 0.0722 * blue)

    // If luminance is less than 0.5, the color is dark
    return luminance < 0.5
}
