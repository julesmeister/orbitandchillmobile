package com.julesmeister.orbitandchill.ui.components.matrix

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import com.julesmeister.orbitandchill.data.MatrixCalculation
import com.julesmeister.orbitandchill.data.KarmicTail
import com.julesmeister.orbitandchill.service.ArcanaInfoService
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

/**
 * Matrix of Destiny Drawing Functions
 * This file contains all DrawScope extension functions for rendering the Matrix of Destiny canvas.
 * These functions handle the visual rendering of all geometric shapes, lines, circles, and labels
 * that make up the complete Matrix of Destiny octagram chart.
 *
 * Key functions:
 * - Drawing structural shapes (diagonal/straight squares, axis lines)
 * - Drawing colored dashed lines (love, money, karmic connection)
 * - Drawing connections and perimeter octagon
 * - Drawing inner circle elements and generational circles
 * - Drawing position circles with interaction states
 * - Drawing age labels and karmic tail
 *
 * Dependencies:
 * - MatrixGeometry: calculatePositionAtPercent, calculateMidpoint, calculateLineIntersection
 * - ArcanaInfoService: Color mapping for arcana numbers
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

    // Calculate L as intersection of male generational line (F→H) and diagonal line (J→N)
    val lPos = calculateLineIntersection(
        positions["F"]!!, positions["H"]!!,
        jPos30, nPos30
    ) ?: calculatePositionAtPercent(positions["D"]!!, center, 0.45f) // fallback

    // Calculate K and M as midpoints
    val kPos = calculateMidpoint(lPos, nPos30) // K: Income Streams (midpoint L to N)
    val mPos = calculateMidpoint(jPos30, lPos) // M: Ingredients for Love (midpoint J to L)

    // Calculate V as 33% from center toward C
    val vPos = calculatePositionAtPercent(center, positions["C"]!!, 0.33f) // V: Sexuality

    // Helper to draw a circle at absolute position
    fun drawInnerCircleAt(position: Offset, value: Int, baseRadius: Float, fontSize: Float, positionKey: String) {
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

    // Calculate Future Children position (30% from A toward center) - this was missing!
    val futureChildrenPos = futureChildrenPos30

    // Draw all circles using calculated positions
    // Medium circles (radius 18, fontSize 16) - O, P, Q, R
    drawInnerCircleAt(oPos, additional.oPoint, 18f, 16f, "O")  // O: As a Parent
    drawInnerCircleAt(pPos, additional.pPoint, 18f, 16f, "P")  // P: Higher Self
    drawInnerCircleAt(qPos, additional.qPoint, 18f, 16f, "Q")  // Q: Past Life Money Mindset
    drawInnerCircleAt(rPos, additional.rPoint, 18f, 16f, "R")  // R: Foundation

    // J Point - Past Life Mistakes (radius 16, fontSize 14)
    drawInnerCircleAt(jPos30, matrix.centerPoints.jPoint, 16f, 14f, "J")

    // Future Children - Guard/Blockage (radius 16, fontSize 14) - on A axis toward center
    drawInnerCircleAt(futureChildrenPos30, matrix.innerCircle.guard, 16f, 14f, "Guard")

    // Small circles (radius 14, fontSize 12) - T, N, K, L, M, V
    drawInnerCircleAt(tPos30, additional.tPoint, 14f, 12f, "T")  // T: Self Expression
    drawInnerCircleAt(nPos30, additional.nPoint, 14f, 12f, "N")  // N: Past Life Income
    drawInnerCircleAt(kPos, additional.kPoint, 14f, 12f, "K")    // K: Income Streams (at intersection!)
    drawInnerCircleAt(lPos, additional.lPoint, 14f, 12f, "L")    // L: Work Life Balance (at intersection!)
    drawInnerCircleAt(mPos, additional.mPoint, 14f, 12f, "M")    // M: Ingredients for Love
    drawInnerCircleAt(vPos, additional.vPoint, 14f, 12f, "V")    // V: Sexuality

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

    // Helper to draw a circle at absolute position
    fun drawGenCircleAt(position: Offset, value: Int, baseRadius: Float, fontSize: Float, positionKey: String) {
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

    // Draw all generational line circles at calculated positions
    // F1, F2 - Along F to center line (top-left) - Dad's Talents
    drawGenCircleAt(f1Position, additional.f1Point, 18f, 10f, "F1")  // F1: midpoint
    drawGenCircleAt(f2Position, additional.f2Point, 14f, 10f, "F2")  // F2: 30% toward center

    // G1, G2 - Along G to center line (top-right) - Mom's Talents
    drawGenCircleAt(g1Position, additional.g1Point, 18f, 10f, "G1")  // G1: midpoint
    drawGenCircleAt(g2Position, additional.g2Point, 14f, 10f, "G2")  // G2: 30% toward center

    // H1, H2 - Along H to center line (bottom-right)
    // H VALUES positioned on H's diagonal (right side)
    drawGenCircleAt(h1Position, additional.h1Point, 18f, 10f, "H1")  // H1: midpoint from H
    drawGenCircleAt(h2Position, additional.h2Point, 14f, 10f, "H2")  // H2: 30% from H toward center

    // I1, I2 - Along I to center line (bottom-left)
    // I VALUES positioned on I's diagonal (left side)
    drawGenCircleAt(i1Position, additional.i1Point, 18f, 10f, "I1")  // I1: midpoint from I
    drawGenCircleAt(i2Position, additional.i2Point, 14f, 10f, "I2")  // I2: 30% from I toward center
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
        val arcanaInfo = ArcanaInfoService.getArcanaInfo(value)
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
