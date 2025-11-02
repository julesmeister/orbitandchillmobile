package com.julesmeister.orbitandchill.ui.components.matrix

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke

/**
 * Matrix of Destiny Structural Drawing Functions
 * This file contains DrawScope extension functions for rendering structural elements
 * of the Matrix of Destiny canvas: diagonal/straight squares, axis lines, connections,
 * and the perimeter octagon.
 *
 * Dependencies:
 * - None (pure geometric drawing)
 */

/**
 * Draw diagonal square (rhombus) - Matches React SVG exactly
 * Polygon A→B→C→D, stroke="#000000", strokeWidth="1", opacity="0.3"
 */
fun DrawScope.drawDiagonalSquare(positions: Map<String, Offset>, scale: Float) {
    val path = Path().apply {
        moveTo(positions["A"]!!.x, positions["A"]!!.y)
        lineTo(positions["B"]!!.x, positions["B"]!!.y)
        lineTo(positions["C"]!!.x, positions["C"]!!.y)
        lineTo(positions["D"]!!.x, positions["D"]!!.y)
        close()
    }
    drawPath(
        path = path,
        color = Color.Black,
        style = Stroke(width = 1f * scale),
        alpha = 0.3f
    )
}

/**
 * Draw straight square - Matches React SVG exactly
 * Polygon F→G→H→I, stroke="#000000", strokeWidth="1", opacity="0.3"
 */
fun DrawScope.drawStraightSquare(positions: Map<String, Offset>, scale: Float) {
    val path = Path().apply {
        moveTo(positions["F"]!!.x, positions["F"]!!.y)
        lineTo(positions["G"]!!.x, positions["G"]!!.y)
        lineTo(positions["H"]!!.x, positions["H"]!!.y)
        lineTo(positions["I"]!!.x, positions["I"]!!.y)
        close()
    }
    drawPath(
        path = path,
        color = Color.Black,
        style = Stroke(width = 1f * scale),
        alpha = 0.3f
    )
}

/**
 * Draw Sky Line (vertical B-D) - Matches React MATRIX_LINE_STYLES.axis
 * stroke="#000000", strokeWidth="1", opacity="0.25"
 */
fun DrawScope.drawSkyLine(positions: Map<String, Offset>, scale: Float) {
    drawLine(
        color = Color.Black,
        start = positions["B"]!!,
        end = positions["D"]!!,
        strokeWidth = 1f * scale,
        alpha = 0.25f
    )
}

/**
 * Draw Earth Line (horizontal A-C) - Matches React MATRIX_LINE_STYLES.axis
 * stroke="#000000", strokeWidth="1", opacity="0.25"
 */
fun DrawScope.drawEarthLine(positions: Map<String, Offset>, scale: Float) {
    drawLine(
        color = Color.Black,
        start = positions["A"]!!,
        end = positions["C"]!!,
        strokeWidth = 1f * scale,
        alpha = 0.25f
    )
}

/**
 * Draw radial connections from center to all outer positions
 * Matches React: center-line to each position except E and J
 * stroke="#000000", strokeWidth="0.5", opacity="0.2"
 */
fun DrawScope.drawCenterConnections(positions: Map<String, Offset>, scale: Float) {
    val center = positions["E"]!!
    listOf("A", "B", "C", "D", "F", "G", "H", "I").forEach { key ->
        drawLine(
            color = Color.Black,
            start = center,
            end = positions[key]!!,
            strokeWidth = 0.5f * scale,
            alpha = 0.2f
        )
    }
}

/**
 * Draw perimeter octagon connections - CRITICAL for proper structure
 * Matches React: Lines connecting outer circle edges in sequence
 * Note: This was MISSING in original Canvas implementation!
 * stroke="#000000", strokeWidth="0.5", opacity="0.25"
 */
fun DrawScope.drawPerimeterOctagon(positions: Map<String, Offset>, scale: Float) {
    // React draws connection lines between age dots, but we'll draw the structural octagon
    // A→F→B→G→C→H→D→I→A forms the outer perimeter
    val sequence = listOf("A", "F", "B", "G", "C", "H", "D", "I", "A")
    for (i in 0 until sequence.size - 1) {
        drawLine(
            color = Color.Black,
            start = positions[sequence[i]]!!,
            end = positions[sequence[i + 1]]!!,
            strokeWidth = 0.5f * scale,
            alpha = 0.25f
        )
    }
}
