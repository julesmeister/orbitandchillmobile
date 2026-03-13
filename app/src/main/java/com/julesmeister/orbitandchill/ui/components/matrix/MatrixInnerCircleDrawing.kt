package com.julesmeister.orbitandchill.ui.components.matrix

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import com.julesmeister.orbitandchill.data.MatrixCalculation
import com.julesmeister.orbitandchill.service.ArcanaInfoService

/**
 * Additional inner circle and generational line circle drawing functions.
 *
 * Contains:
 * - drawAdditionalInnerCircles: O, P, Q, R, J, T, N, K, L, M, V, Guard circles
 * - drawGenerationalInnerCircles: F1, F2, G1, G2, H1, H2, I1, I2 circles
 *
 * Dependencies:
 * - MatrixGeometry: calculatePositionAtPercent, calculateMidpoint, calculateLineIntersection
 * - MatrixMainCircleDrawing: isColorDark (same package, no import needed)
 */

/**
 * Helper to draw a labeled arcana circle at an absolute position.
 * Shared by drawAdditionalInnerCircles and drawGenerationalInnerCircles.
 */
internal fun DrawScope.drawArcanaCircleAt(
    position: Offset,
    value: Int,
    baseRadius: Float,
    fontSize: Float,
    positionKey: String,
    selectedPosition: String?,
    hoveredPosition: String?,
    scale: Float
) {
    val arcanaInfo = ArcanaInfoService.getArcanaInfo(value)
    val isHovered = positionKey == hoveredPosition
    val isSelected = positionKey == selectedPosition

    // Apply hover effect - 10% larger when hovered
    val circleRadius = baseRadius * scale * if (isHovered) 1.1f else 1f

    drawCircle(
        color = arcanaInfo.color,
        radius = circleRadius,
        center = position,
        alpha = 1f
    )

    // Draw border (stroke="#000", strokeWidth = 3 when selected, 1 otherwise)
    val strokeWidth = if (isSelected) 3f else 1f
    drawCircle(
        color = Color.Black,
        radius = circleRadius,
        center = position,
        style = Stroke(width = strokeWidth * scale)
    )

    // Determine text color based on background brightness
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

/**
 * Draw all additional inner circle positions
 * Matches React's useMatrixPositionCalculations logic exactly
 */
fun DrawScope.drawAdditionalInnerCircles(
    positions: Map<String, Offset>,
    matrix: MatrixCalculation,
    selectedPosition: String?,
    hoveredPosition: String?,
    scale: Float
) {
    val center = positions["E"]!!
    val additional = matrix.additionalPositions

    // Calculate positions along main axes (A, B, C, D) toward center
    // Small circles at 30%, medium circles at 17% (optimized to avoid redundancy)
    val axisPositions = listOf("A", "B", "C", "D").map { key ->
        Triple(
            key,
            calculatePositionAtPercent(positions[key]!!, center, 0.17f), // Medium at 17%
            calculatePositionAtPercent(positions[key]!!, center, 0.30f)  // Small at 30%
        )
    }

    // Extract positions by axis
    val (oPos, futureChildrenPos30) = axisPositions[0].let { it.second to it.third } // A axis
    val (pPos, tPos30) = axisPositions[1].let { it.second to it.third }              // B axis
    val (qPos, nPos30) = axisPositions[2].let { it.second to it.third }              // C axis
    val (rPos, jPos30) = axisPositions[3].let { it.second to it.third }              // D axis

    // Calculate L as intersection of male generational line (F->H) and diagonal line (J->N)
    val lPos = calculateLineIntersection(
        positions["F"]!!, positions["H"]!!,
        jPos30, nPos30
    ) ?: calculatePositionAtPercent(positions["D"]!!, center, 0.45f) // fallback

    // Calculate K and M as midpoints
    val kPos = calculateMidpoint(lPos, nPos30) // K: Income Streams (midpoint L to N)
    val mPos = calculateMidpoint(jPos30, lPos) // M: Ingredients for Love (midpoint J to L)

    // Calculate V as 33% from center toward C
    val vPos = calculatePositionAtPercent(center, positions["C"]!!, 0.33f) // V: Sexuality

    // Draw all circles using calculated positions
    // Medium circles (radius 18, fontSize 16) - O, P, Q, R
    drawArcanaCircleAt(oPos, additional.oPoint, 18f, 16f, "O", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(pPos, additional.pPoint, 18f, 16f, "P", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(qPos, additional.qPoint, 18f, 16f, "Q", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(rPos, additional.rPoint, 18f, 16f, "R", selectedPosition, hoveredPosition, scale)

    // J Point - Past Life Mistakes (radius 16, fontSize 14)
    drawArcanaCircleAt(jPos30, matrix.centerPoints.jPoint, 16f, 14f, "J", selectedPosition, hoveredPosition, scale)

    // Future Children - Guard/Blockage (radius 16, fontSize 14) - on A axis toward center
    drawArcanaCircleAt(futureChildrenPos30, matrix.innerCircle.guard, 16f, 14f, "Guard", selectedPosition, hoveredPosition, scale)

    // Small circles (radius 14, fontSize 12) - T, N, K, L, M, V
    drawArcanaCircleAt(tPos30, additional.tPoint, 14f, 12f, "T", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(nPos30, additional.nPoint, 14f, 12f, "N", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(kPos, additional.kPoint, 14f, 12f, "K", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(lPos, additional.lPoint, 14f, 12f, "L", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(mPos, additional.mPoint, 14f, 12f, "M", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(vPos, additional.vPoint, 14f, 12f, "V", selectedPosition, hoveredPosition, scale)

    // Special icons
    // Dollar sign above K (Income Streams)
    drawContext.canvas.nativeCanvas.apply {
        val paint = android.graphics.Paint().apply {
            color = android.graphics.Color.rgb(34, 197, 94)  // #22c55e green
            textSize = 16f * scale
            textAlign = android.graphics.Paint.Align.CENTER
            isFakeBoldText = true
        }
        drawText("$", kPos.x, kPos.y - 25f * scale, paint)
    }

    // Heart icon above M (Ingredients for Love)
    val heartPath = Path().apply {
        val hx = mPos.x
        val hy = mPos.y - 30f * scale
        val size = 8f * scale

        // Heart shape path
        moveTo(hx, hy - 4f * scale)
        cubicTo(hx - 3f * scale, hy - 7f * scale, hx - 8f * scale, hy - 7f * scale, hx - 8f * scale, hy - 2f * scale)
        cubicTo(hx - 8f * scale, hy + 2f * scale, hx, hy + 8f * scale, hx, hy + 8f * scale)
        cubicTo(hx, hy + 8f * scale, hx + 8f * scale, hy + 2f * scale, hx + 8f * scale, hy - 2f * scale)
        cubicTo(hx + 8f * scale, hy - 7f * scale, hx + 3f * scale, hy - 7f * scale, hx, hy - 4f * scale)
        close()
    }
    drawPath(
        path = heartPath,
        color = Color(0xFFE91E63),  // Pink
        alpha = 0.8f
    )
}

/**
 * Draw generational line inner circles (F1, F2, G1, G2, H1, H2, I1, I2)
 * These appear along the male/female generational lines, calculated at intersections
 */
fun DrawScope.drawGenerationalInnerCircles(
    positions: Map<String, Offset>,
    matrix: MatrixCalculation,
    selectedPosition: String?,
    hoveredPosition: String?,
    scale: Float
) {
    val center = positions["E"]!!
    val additional = matrix.additionalPositions

    // Calculate positions along diagonal axes (F, G, H, I) toward center
    // Outer circles (F1, G1, H1, I1) at 17%, inner circles (F2, G2, H2, I2) at 30%
    val diagonalPositions = listOf("F", "G", "H", "I").map { key ->
        Triple(
            key,
            calculatePositionAtPercent(positions[key]!!, center, 0.17f), // Outer at 17%
            calculatePositionAtPercent(positions[key]!!, center, 0.30f)  // Inner at 30%
        )
    }

    // Extract positions by diagonal axis
    val (f1Position, f2Position) = diagonalPositions[0].let { it.second to it.third } // F axis
    val (g1Position, g2Position) = diagonalPositions[1].let { it.second to it.third } // G axis
    val (h1Position, h2Position) = diagonalPositions[2].let { it.second to it.third } // H axis (right)
    val (i1Position, i2Position) = diagonalPositions[3].let { it.second to it.third } // I axis (left)

    // Draw all generational line circles at calculated positions
    // F1, F2 - Along F to center line (top-left) - Dad's Talents
    drawArcanaCircleAt(f1Position, additional.f1Point, 18f, 10f, "F1", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(f2Position, additional.f2Point, 14f, 10f, "F2", selectedPosition, hoveredPosition, scale)

    // G1, G2 - Along G to center line (top-right) - Mom's Talents
    drawArcanaCircleAt(g1Position, additional.g1Point, 18f, 10f, "G1", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(g2Position, additional.g2Point, 14f, 10f, "G2", selectedPosition, hoveredPosition, scale)

    // H1, H2 - Along H to center line (bottom-right)
    // H VALUES positioned on H's diagonal (right side)
    drawArcanaCircleAt(h1Position, additional.h1Point, 18f, 10f, "H1", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(h2Position, additional.h2Point, 14f, 10f, "H2", selectedPosition, hoveredPosition, scale)

    // I1, I2 - Along I to center line (bottom-left)
    // I VALUES positioned on I's diagonal (left side)
    drawArcanaCircleAt(i1Position, additional.i1Point, 18f, 10f, "I1", selectedPosition, hoveredPosition, scale)
    drawArcanaCircleAt(i2Position, additional.i2Point, 14f, 10f, "I2", selectedPosition, hoveredPosition, scale)
}
