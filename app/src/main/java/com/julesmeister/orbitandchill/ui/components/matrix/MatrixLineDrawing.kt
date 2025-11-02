package com.julesmeister.orbitandchill.ui.components.matrix

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.nativeCanvas

/**
 * Matrix of Destiny Line Drawing Functions
 * This file contains DrawScope extension functions for rendering colored dashed lines
 * (love, money, karmic connection) and generational lines with labels.
 *
 * Dependencies:
 * - MatrixGeometry: calculatePositionAtPercent
 */

/**
 * Draw Love Line (horizontal A-C) - Pink dashed line
 * React: stroke="#ff69b4", strokeWidth="2.5", opacity="0.6", strokeDasharray="5,5"
 */
fun DrawScope.drawLoveLine(positions: Map<String, Offset>, scale: Float) {
    drawLine(
        color = Color(0xFFFF69B4),  // Hot pink #ff69b4
        start = positions["A"]!!,
        end = positions["C"]!!,
        strokeWidth = 2.5f * scale,
        alpha = 0.6f,
        pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(
            floatArrayOf(5f * scale, 5f * scale),
            0f
        )
    )
}

/**
 * Draw Money Line (vertical B-D) - Brown dashed line
 * React: stroke="#8B4513", strokeWidth="2", opacity="0.5", strokeDasharray="5,5"
 */
fun DrawScope.drawMoneyLine(positions: Map<String, Offset>, scale: Float) {
    drawLine(
        color = Color(0xFF8B4513),  // Saddle brown #8B4513
        start = positions["B"]!!,
        end = positions["D"]!!,
        strokeWidth = 2f * scale,
        alpha = 0.5f,
        pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(
            floatArrayOf(5f * scale, 5f * scale),
            0f
        )
    )
}

/**
 * Draw diagonal line from J (Past Life Mistakes) to N (Past Life Income)
 * React: stroke="#888888", strokeWidth="2", strokeDasharray="5,5", opacity="0.4"
 * This represents the karmic connection between past life patterns and income
 */
fun DrawScope.drawJtoNDiagonalLine(positions: Map<String, Offset>, scale: Float) {
    val center = positions["E"]!!

    // Calculate J and N positions (30% from outer toward center)
    val jPos = calculatePositionAtPercent(positions["D"]!!, center, 0.30f)
    val nPos = calculatePositionAtPercent(positions["C"]!!, center, 0.30f)

    drawLine(
        color = Color(0xFF888888),  // Gray #888888
        start = jPos,
        end = nPos,
        strokeWidth = 2f * scale,
        alpha = 0.4f,
        pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(
            floatArrayOf(5f * scale, 5f * scale),
            0f
        )
    )
}

/**
 * Draw generational lines - Matches React SVG exactly
 * Female line (I→G): stroke="#ff0000", strokeWidth="2", opacity="0.8"
 * Male line (F→H): stroke="#0000ff", strokeWidth="2", opacity="0.8"
 */
fun DrawScope.drawGenerationalLines(positions: Map<String, Offset>, scale: Float) {
    // Female line (I→G) - Red (bottom-left to top-right diagonal)
    drawLine(
        color = Color(0xFFFF0000),
        start = positions["I"]!!,
        end = positions["G"]!!,
        strokeWidth = 2f * scale,
        alpha = 0.8f
    )

    // Male line (F→H) - Blue (top-left to bottom-right diagonal)
    drawLine(
        color = Color(0xFF0000FF),
        start = positions["F"]!!,
        end = positions["H"]!!,
        strokeWidth = 2f * scale,
        alpha = 0.8f
    )

    // Labels on generational lines matching React positioning
    drawContext.canvas.nativeCanvas.apply {
        val paint = android.graphics.Paint().apply {
            color = android.graphics.Color.BLACK
            textSize = 10f * scale
            textAlign = android.graphics.Paint.Align.CENTER
            alpha = (0.7f * 255).toInt()
        }

        // Female label - 68% along line (closer to G), offset to the LEFT of the line
        // React: positions.I.x + (positions.G.x - positions
        val femaleX = positions["I"]!!.x + (positions["G"]!!.x - positions["I"]!!.x) * 0.68f
        val femaleY = positions["I"]!!.y + (positions["G"]!!.y - positions["I"]!!.y) * 0.68f - 12f * scale

        // Rotate text -45 degrees to match line angle
        save()
        rotate(-45f, femaleX, femaleY)
        drawText("female generational line", femaleX, femaleY, paint)
        restore()

        // Male label - 35% along line (closer to F), offset higher to match female label
        // React: positions.F.x + (positions.H.x - positions.F.x) * 0.35
        val maleX = positions["F"]!!.x + (positions["H"]!!.x - positions["F"]!!.x) * 0.35f
        val maleY = positions["F"]!!.y + (positions["H"]!!.y - positions["F"]!!.y) * 0.35f - 12f * scale

        // Rotate text +45 degrees to match line angle
        save()
        rotate(45f, maleX, maleY)
        drawText("male generational line", maleX, maleY, paint)
        restore()
    }
}
