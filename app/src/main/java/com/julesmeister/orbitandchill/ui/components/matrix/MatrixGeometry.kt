package com.julesmeister.orbitandchill.ui.components.matrix

import androidx.compose.ui.geometry.Offset
import com.julesmeister.orbitandchill.data.MatrixCalculation
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.PI
import kotlin.math.sqrt

/**
 * Matrix of Destiny Geometry Calculations
 * All position and geometric calculation functions
 */

/**
 * Calculate all 29 position coordinates for the Matrix of Destiny chart
 * Returns a map of position names to their Offset coordinates
 */
fun calculatePositions(centerX: Float, centerY: Float, radius: Float, scale: Float = 1f): Map<String, Offset> {
    val cos45 = cos(PI / 4).toFloat()  // ~0.707106781
    val sin45 = sin(PI / 4).toFloat()  // ~0.707106781

    // Main corner positions
    val posA = Offset(centerX - radius, centerY)           // West
    val posB = Offset(centerX, centerY - radius)           // North
    val posC = Offset(centerX + radius, centerY)           // East
    val posD = Offset(centerX, centerY + radius)           // South
    val posF = Offset(centerX - radius * cos45, centerY - radius * sin45)  // NW
    val posG = Offset(centerX + radius * cos45, centerY - radius * sin45)  // NE
    val posH = Offset(centerX + radius * cos45, centerY + radius * sin45)  // SE
    val posI = Offset(centerX - radius * cos45, centerY + radius * sin45)  // SW
    val center = Offset(centerX, centerY)

    // Calculate intermediate positions along main axes (toward center)
    val oPos = calculatePositionAtPercent(posA, center, 0.17f)  // A axis at 17%
    val guardPos = calculatePositionAtPercent(posA, center, 0.30f)  // A axis at 30%
    val pPos = calculatePositionAtPercent(posB, center, 0.17f)  // B axis at 17%
    val tPos = calculatePositionAtPercent(posB, center, 0.30f)  // B axis at 30%
    val qPos = calculatePositionAtPercent(posC, center, 0.17f)  // C axis at 17%
    val nPos = calculatePositionAtPercent(posC, center, 0.30f)  // C axis at 30%
    val rPos = calculatePositionAtPercent(posD, center, 0.17f)  // D axis at 17%
    val jPos = calculatePositionAtPercent(posD, center, 0.30f)  // D axis at 30%

    // Calculate L, K, M, V positions
    val lPos = calculateLineIntersection(posF, posH, jPos, nPos)
        ?: calculatePositionAtPercent(posD, center, 0.45f)
    val kPos = calculateMidpoint(lPos, nPos)
    val mPos = calculateMidpoint(jPos, lPos)
    val vPos = calculatePositionAtPercent(center, posC, 0.33f)

    // Calculate generational line positions along diagonals
    val f1Pos = calculatePositionAtPercent(posF, center, 0.17f)
    val f2Pos = calculatePositionAtPercent(posF, center, 0.30f)
    val g1Pos = calculatePositionAtPercent(posG, center, 0.17f)
    val g2Pos = calculatePositionAtPercent(posG, center, 0.30f)
    val h1Pos = calculatePositionAtPercent(posH, center, 0.17f)
    val h2Pos = calculatePositionAtPercent(posH, center, 0.30f)
    val i1Pos = calculatePositionAtPercent(posI, center, 0.17f)
    val i2Pos = calculatePositionAtPercent(posI, center, 0.30f)

    // Inner circle positions (Heart, Talent, Earth Purpose, Sky Purpose)
    val heartPos = Offset(centerX + 50f * scale, centerY)
    val talentPos = Offset(centerX, centerY - 120f * scale)
    val earthPos = Offset(centerX - 130f * scale, centerY)
    val skyPos = Offset(centerX, centerY + 90f * scale)  // Sky purpose below center

    return mapOf(
        // Diagonal square (rhombus) corners - Personal energies
        "A" to posA, "B" to posB, "C" to posC, "D" to posD,

        // Straight square corners - Ancestral energies
        "F" to posF, "G" to posG, "H" to posH, "I" to posI,

        // Center points
        "E" to center,
        "J" to jPos,

        // Inner Circle - Key Life Areas
        "Heart" to heartPos,
        "Talent" to talentPos,
        "Guard" to guardPos,
        "Earth Purpose" to earthPos,
        "Sky Purpose" to skyPos,

        // Money & Career
        "N" to nPos,
        "L" to lPos,
        "K" to kPos,
        "Q" to qPos,

        // Love & Relationships
        "M" to mPos,
        "V" to vPos,

        // Self Expression & Growth
        "T" to tPos,
        "O" to oPos,
        "P" to pPos,
        "R" to rPos,

        // Generational Lines
        "F1" to f1Pos,
        "F2" to f2Pos,
        "G1" to g1Pos,
        "G2" to g2Pos,
        "H1" to h1Pos,
        "H2" to h2Pos,
        "I1" to i1Pos,
        "I2" to i2Pos
    )
}

/**
 * Calculate a position at a percentage along a line from one point to another
 */
fun calculatePositionAtPercent(
    from: Offset,
    to: Offset,
    percent: Float
): Offset {
    return Offset(
        from.x + (to.x - from.x) * percent,
        from.y + (to.y - from.y) * percent
    )
}

/**
 * Helper function to calculate midpoint between two positions
 */
fun calculateMidpoint(a: Offset, b: Offset): Offset {
    return Offset((a.x + b.x) / 2f, (a.y + b.y) / 2f)
}

/**
 * Helper function to calculate intersection of two lines
 */
fun calculateLineIntersection(
    line1Start: Offset,
    line1End: Offset,
    line2Start: Offset,
    line2End: Offset
): Offset? {
    val x1 = line1Start.x
    val y1 = line1Start.y
    val x2 = line1End.x
    val y2 = line1End.y
    val x3 = line2Start.x
    val y3 = line2Start.y
    val x4 = line2End.x
    val y4 = line2End.y

    val denominator = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4)

    if (kotlin.math.abs(denominator) < 0.0001f) {
        return null // Lines are parallel
    }

    val t = ((x1 - x3) * (y3 - y4) - (y1 - y3) * (x3 - x4)) / denominator

    return Offset(
        x1 + t * (x2 - x1),
        y1 + t * (y2 - y1)
    )
}

/**
 * Detect which position was tapped based on tap coordinates
 * Returns the position key (e.g., "A", "Heart", "F1") or null if no position was hit
 */
fun detectTappedPosition(
    tapOffset: Offset,
    canvasWidth: Float,
    canvasHeight: Float,
    matrix: MatrixCalculation
): String? {
    val canvasSize = minOf(canvasWidth, canvasHeight)
    val scale = canvasSize / 800f

    val centerX = canvasWidth / 2f
    val centerY = canvasHeight / 2f
    val radius = 280f * scale

    val positions = calculatePositions(centerX, centerY, radius, scale)

    // Hit radius matches outer circle size (25 in React)
    val hitRadius = 25f * scale

    // Check all positions
    return positions.entries.firstOrNull { (_, pos) ->
        val dx = tapOffset.x - pos.x
        val dy = tapOffset.y - pos.y
        sqrt(dx * dx + dy * dy) <= hitRadius
    }?.key
}
