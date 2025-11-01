package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.ArcanaInfoService
import com.julesmeister.orbitandchill.service.MatrixCalculationService
import java.time.LocalDate
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.PI
import kotlin.math.sqrt

/**
 * Matrix of Destiny Canvas - Exact port from React implementation
 * SVG viewBox equivalent: "-50 -80 700 830"
 * Center: (300, 300) in 600x600 coordinate system
 * Radius: 140 units
 */
@Composable
fun MatrixOfDestinyCanvas(
    birthDate: LocalDate,
    modifier: Modifier = Modifier
) {
    val matrix = remember(birthDate) {
        MatrixCalculationService.calculateMatrix(birthDate)
    }

    var selectedPosition by remember { mutableStateOf<String?>(null) }
    var hoveredPosition by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Title
        Text(
            text = "Matrix of Destiny",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Birth date
        Text(
            text = "Birth: ${birthDate.dayOfMonth}.${String.format("%02d", birthDate.monthValue)}.${birthDate.year}",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Calculation details
        CalculationDetails(matrix = matrix)

        Spacer(modifier = Modifier.height(16.dp))

        // Main matrix canvas
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            MatrixOctagram(
                matrix = matrix,
                selectedPosition = selectedPosition,
                hoveredPosition = hoveredPosition,
                onPositionClick = { selectedPosition = it },
                onPositionHover = { hoveredPosition = it }
            )
        }

        // Position info
        selectedPosition?.let { position ->
            Spacer(modifier = Modifier.height(16.dp))
            PositionInfoPanel(matrix = matrix, position = position)
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Legend
        MatrixLegend()
    }
}

@Composable
private fun CalculationDetails(matrix: MatrixCalculation) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(12.dp)
    ) {
        Text(
            text = "Calculation Breakdown",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("Day: ${matrix.day} → ${matrix.basePoints.aPoint}", style = MaterialTheme.typography.bodySmall)
                Text("Month: ${matrix.month} → ${matrix.basePoints.bPoint}", style = MaterialTheme.typography.bodySmall)
            }
            Column {
                Text("Year: ${matrix.year} → ${matrix.basePoints.cPoint}", style = MaterialTheme.typography.bodySmall)
                Text("Karma: ${matrix.basePoints.dPoint}", style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
private fun MatrixOctagram(
    matrix: MatrixCalculation,
    selectedPosition: String?,
    hoveredPosition: String?,
    onPositionClick: (String) -> Unit,
    onPositionHover: (String?) -> Unit
) {
    val density = LocalDensity.current

    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectTapGestures { offset ->
                    val tappedPos = detectTappedPosition(
                        offset,
                        size.width.toFloat(),
                        size.height.toFloat(),
                        matrix
                    )
                    tappedPos?.let { onPositionClick(it) }
                }
            }
    ) {
        // Match React viewBox: "-50 -80 700 830"
        // Canvas center at (300, 300) in 600x600 space
        val canvasSize = size.minDimension
        val scale = canvasSize / 600f

        val centerX = canvasSize / 2f
        val centerY = canvasSize / 2f
        val radius = 140f * scale  // Exact radius from React

        // Calculate positions matching React coordinates exactly
        val positions = calculatePositions(centerX, centerY, radius)

        // Layer 1: Background shapes
        drawDiagonalSquare(positions, scale)
        drawStraightSquare(positions, scale)

        // Layer 2: Axis lines (emphasized)
        drawSkyLine(positions, scale)
        drawEarthLine(positions, scale)

        // Layer 3: Connection lines
        drawCenterConnections(positions, scale)
        drawPerimeterOctagon(positions, scale)

        // Layer 4: Generational lines
        drawGenerationalLines(positions, scale)

        // Layer 5: Age progression (if needed - dots and labels on lines)
        drawAgeProgression(positions, matrix, scale)

        // Layer 6: Inner circle elements
        drawInnerCircleElements(positions, matrix, scale)

        // Layer 7: Main position circles
        drawPositionCircles(positions, matrix, selectedPosition, hoveredPosition, scale)

        // Layer 8: Age labels at outer positions
        drawAgeLabels(positions, scale)

        // Layer 9: Karmic tail
        drawKarmicTail(centerX, centerY, radius, matrix.karmicTail, scale)
    }
}

/**
 * Calculate exact positions matching React implementation
 * Center: (centerX, centerY)
 * Radius: 140 units from center
 */
private fun calculatePositions(centerX: Float, centerY: Float, radius: Float): Map<String, Offset> {
    val cos45 = cos(PI / 4).toFloat()  // ~0.707
    val sin45 = sin(PI / 4).toFloat()  // ~0.707

    return mapOf(
        // Diagonal square (cardinal directions) - Personal energies
        "A" to Offset(centerX - radius, centerY),           // West - Day energy
        "B" to Offset(centerX, centerY - radius),           // North - Month energy
        "C" to Offset(centerX + radius, centerY),           // East - Year energy
        "D" to Offset(centerX, centerY + radius),           // South - Karmic number

        // Straight square (45° rotated) - Ancestral energies
        "F" to Offset(centerX - radius * cos45, centerY - radius * sin45),  // NW - Past heritage
        "G" to Offset(centerX + radius * cos45, centerY - radius * sin45),  // NE - Talents
        "H" to Offset(centerX + radius * cos45, centerY + radius * sin45),  // SE - Material karma
        "I" to Offset(centerX - radius * cos45, centerY - radius * sin45),  // SW - Spiritual task

        // Center points
        "E" to Offset(centerX, centerY),  // Personal center
        "J" to Offset(centerX, centerY)   // Family center (overlaps E)
    )
}

/**
 * Draw diagonal square (rhombus) - 1px stroke, 30% opacity
 */
private fun DrawScope.drawDiagonalSquare(positions: Map<String, Offset>, scale: Float) {
    val path = androidx.compose.ui.graphics.Path().apply {
        moveTo(positions["A"]!!.x, positions["A"]!!.y)
        lineTo(positions["B"]!!.x, positions["B"]!!.y)
        lineTo(positions["C"]!!.x, positions["C"]!!.y)
        lineTo(positions["D"]!!.x, positions["D"]!!.y)
        close()
    }
    drawPath(
        path = path,
        color = Color.Black,
        style = Stroke(width = 1.dp.toPx() * scale),
        alpha = 0.3f
    )
}

/**
 * Draw straight square - 1px stroke, 30% opacity
 */
private fun DrawScope.drawStraightSquare(positions: Map<String, Offset>, scale: Float) {
    val path = androidx.compose.ui.graphics.Path().apply {
        moveTo(positions["F"]!!.x, positions["F"]!!.y)
        lineTo(positions["G"]!!.x, positions["G"]!!.y)
        lineTo(positions["H"]!!.x, positions["H"]!!.y)
        lineTo(positions["I"]!!.x, positions["I"]!!.y)
        close()
    }
    drawPath(
        path = path,
        color = Color.Black,
        style = Stroke(width = 1.dp.toPx() * scale),
        alpha = 0.3f
    )
}

/**
 * Draw Sky Line (vertical B-D) - 1.5px stroke, 40% opacity
 */
private fun DrawScope.drawSkyLine(positions: Map<String, Offset>, scale: Float) {
    drawLine(
        color = Color.Black,
        start = positions["B"]!!,
        end = positions["D"]!!,
        strokeWidth = 1.5.dp.toPx() * scale,
        alpha = 0.4f
    )
}

/**
 * Draw Earth Line (horizontal A-C) - 1.5px stroke, 40% opacity
 */
private fun DrawScope.drawEarthLine(positions: Map<String, Offset>, scale: Float) {
    drawLine(
        color = Color.Black,
        start = positions["A"]!!,
        end = positions["C"]!!,
        strokeWidth = 1.5.dp.toPx() * scale,
        alpha = 0.4f
    )
}

/**
 * Draw radial connections from center to all outer positions - 0.5px, 20% opacity
 */
private fun DrawScope.drawCenterConnections(positions: Map<String, Offset>, scale: Float) {
    val center = positions["E"]!!
    listOf("A", "B", "C", "D", "F", "G", "H", "I").forEach { key ->
        drawLine(
            color = Color.Black,
            start = center,
            end = positions[key]!!,
            strokeWidth = 0.5.dp.toPx() * scale,
            alpha = 0.2f
        )
    }
}

/**
 * Draw perimeter octagon A→F→B→G→C→H→D→I→A - 0.5px, 25% opacity
 */
private fun DrawScope.drawPerimeterOctagon(positions: Map<String, Offset>, scale: Float) {
    val sequence = listOf("A", "F", "B", "G", "C", "H", "D", "I", "A")
    for (i in 0 until sequence.size - 1) {
        drawLine(
            color = Color.Black,
            start = positions[sequence[i]]!!,
            end = positions[sequence[i + 1]]!!,
            strokeWidth = 0.5.dp.toPx() * scale,
            alpha = 0.25f
        )
    }
}

/**
 * Draw generational lines - 2px, 80% opacity
 */
private fun DrawScope.drawGenerationalLines(positions: Map<String, Offset>, scale: Float) {
    // Female line (I→G) - Red
    drawLine(
        color = Color(0xFFFF0000),
        start = positions["I"]!!,
        end = positions["G"]!!,
        strokeWidth = 2.dp.toPx() * scale,
        alpha = 0.8f
    )

    // Male line (F→H) - Blue
    drawLine(
        color = Color(0xFF0000FF),
        start = positions["F"]!!,
        end = positions["H"]!!,
        strokeWidth = 2.dp.toPx() * scale,
        alpha = 0.8f
    )

    // Labels on generational lines
    drawContext.canvas.nativeCanvas.apply {
        val paint = android.graphics.Paint().apply {
            color = android.graphics.Color.BLACK
            textSize = 10.sp.toPx() * scale
            textAlign = android.graphics.Paint.Align.CENTER
            alpha = (0.7f * 255).toInt()
        }

        // Female label (higher end - closer to G, 75% along line)
        val femaleX = positions["I"]!!.x + (positions["G"]!!.x - positions["I"]!!.x) * 0.75f
        val femaleY = positions["I"]!!.y + (positions["G"]!!.y - positions["I"]!!.y) * 0.75f + 12.dp.toPx() * scale
        drawText("female generational line", femaleX, femaleY, paint)

        // Male label (higher end - closer to F, 25% along line)
        val maleX = positions["F"]!!.x + (positions["H"]!!.x - positions["F"]!!.x) * 0.25f
        val maleY = positions["F"]!!.y + (positions["H"]!!.y - positions["F"]!!.y) * 0.25f - 12.dp.toPx() * scale
        drawText("male generational line", maleX, maleY, paint)
    }
}

/**
 * Draw age progression dots and labels on connection lines
 */
private fun DrawScope.drawAgeProgression(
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

            // Draw small dot
            drawCircle(
                color = arcanaInfo.color,
                radius = 1.5.dp.toPx() * scale,
                center = Offset(x, y),
                alpha = 0.6f
            )

            // Draw destiny arcana number (outward)
            val centerX = size.width / 2f
            val centerY = size.height / 2f
            val isLeft = x < centerX
            val isTop = y < centerY

            val labelOffsetX = if (isLeft) -10.dp.toPx() * scale else 10.dp.toPx() * scale
            val labelOffsetY = if (isTop) -5.dp.toPx() * scale else 5.dp.toPx() * scale

            drawContext.canvas.nativeCanvas.apply {
                val paint = android.graphics.Paint().apply {
                    color = android.graphics.Color.BLACK
                    textSize = 8.sp.toPx() * scale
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
 * Draw inner circle elements
 */
private fun DrawScope.drawInnerCircleElements(
    positions: Map<String, Offset>,
    matrix: MatrixCalculation,
    scale: Float
) {
    val centerX = size.width / 2f
    val centerY = size.height / 2f
    val radius = 140f * scale

    val innerElements = listOf(
        Triple("Heart", matrix.innerCircle.heart, Offset(centerX + 50.dp.toPx() * scale, centerY)),
        Triple("Talent", matrix.innerCircle.talent, Offset(centerX, centerY - 120.dp.toPx() * scale)),
        Triple("Guard", matrix.innerCircle.guard, Offset(centerX - 225.dp.toPx() * scale, centerY)),
        Triple("Earth", matrix.innerCircle.earthPurpose, Offset(centerX - 130.dp.toPx() * scale, centerY)),
        Triple("Sky", matrix.innerCircle.skyPurpose, Offset(centerX - 35.dp.toPx() * scale, centerY - 35.dp.toPx() * scale))
    )

    innerElements.forEach { (label, value, position) ->
        val arcanaInfo = ArcanaInfoService.getArcanaInfo(value)
        val circleRadius = when(label) {
            "Heart" -> 22.dp.toPx() * scale
            "Talent" -> 20.dp.toPx() * scale
            else -> 16.dp.toPx() * scale
        }

        // Draw circle
        drawCircle(
            color = arcanaInfo.color,
            radius = circleRadius,
            center = position,
            alpha = 0.7f
        )

        // Draw border
        drawCircle(
            color = Color.Gray,
            radius = circleRadius,
            center = position,
            style = Stroke(width = 1.dp.toPx() * scale),
            alpha = 0.5f
        )

        // Draw number
        drawContext.canvas.nativeCanvas.apply {
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.BLACK
                textSize = 12.sp.toPx() * scale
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
}

/**
 * Draw main position circles with hover and selection states
 */
private fun DrawScope.drawPositionCircles(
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

        // Circle sizes matching React (outer: 16px, center: 20px)
        val baseRadius = if (isCenter) 20.dp.toPx() else 16.dp.toPx()
        val circleRadius = baseRadius * scale * if (isHovered) 1.1f else 1f

        // Draw circle with subtle color
        drawCircle(
            color = arcanaInfo.color,
            radius = circleRadius,
            center = position,
            alpha = 0.8f
        )

        // Draw border (3px when selected, 1px otherwise)
        val strokeWidth = if (isSelected) 3.dp.toPx() else 1.dp.toPx()
        drawCircle(
            color = if (isSelected) Color.Black else Color.Gray,
            radius = circleRadius,
            center = position,
            style = Stroke(width = strokeWidth * scale)
        )

        // Draw arcana number
        drawContext.canvas.nativeCanvas.apply {
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.BLACK
                textSize = (if (isCenter) 16.sp else 14.sp).toPx() * scale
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

    // Draw family center ring (J) overlapping E with 30% opacity
    val centerPos = positions["E"]!!
    drawCircle(
        color = ArcanaInfoService.getArcanaInfo(matrix.centerPoints.jPoint).color,
        radius = 25.dp.toPx() * scale,
        center = centerPos,
        alpha = 0.3f
    )
}

/**
 * Draw age labels at outer positions (0, 10, 20, 30, 40, 50, 60, 70)
 */
private fun DrawScope.drawAgeLabels(positions: Map<String, Offset>, scale: Float) {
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
        val circleRadius = 20.dp.toPx() * scale
        val labelOffset = 20.dp.toPx() * scale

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
                color = android.graphics.Color.DKGRAY
                textSize = 11.sp.toPx() * scale
                textAlign = textAnchor
                isFakeBoldText = true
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
 */
private fun DrawScope.drawKarmicTail(
    centerX: Float,
    centerY: Float,
    radius: Float,
    karmicTail: KarmicTail,
    scale: Float
) {
    val tailY = centerY + radius + 60.dp.toPx() * scale
    val spacing = 60.dp.toPx() * scale

    val tails = listOf(
        Triple(centerX - spacing, tailY, karmicTail.d1),
        Triple(centerX, tailY, karmicTail.d2),
        Triple(centerX + spacing, tailY, karmicTail.d)
    )

    tails.forEach { (x, y, value) ->
        val arcanaInfo = ArcanaInfoService.getArcanaInfo(value)
        val circleRadius = 16.dp.toPx() * scale

        // Draw circle
        drawCircle(
            color = arcanaInfo.color,
            radius = circleRadius,
            center = Offset(x, y),
            alpha = 0.8f
        )

        // Draw border
        drawCircle(
            color = Color.Gray,
            radius = circleRadius,
            center = Offset(x, y),
            style = Stroke(width = 1.dp.toPx() * scale)
        )

        // Draw number
        drawContext.canvas.nativeCanvas.apply {
            val paint = android.graphics.Paint().apply {
                color = android.graphics.Color.BLACK
                textSize = 14.sp.toPx() * scale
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

    // Karmic tail label
    drawContext.canvas.nativeCanvas.apply {
        val paint = android.graphics.Paint().apply {
            color = android.graphics.Color.GRAY
            textSize = 10.sp.toPx() * scale
            textAlign = android.graphics.Paint.Align.CENTER
        }
        drawText(
            "Karmic Tail",
            centerX,
            tailY + 35.dp.toPx() * scale,
            paint
        )
    }
}

/**
 * Detect which position was tapped based on coordinates
 */
private fun detectTappedPosition(
    tapOffset: Offset,
    canvasWidth: Float,
    canvasHeight: Float,
    matrix: MatrixCalculation
): String? {
    val canvasSize = minOf(canvasWidth, canvasHeight)
    val scale = canvasSize / 600f
    val centerX = canvasWidth / 2f
    val centerY = canvasHeight / 2f
    val radius = 140f * scale

    val positions = calculatePositions(centerX, centerY, radius)
    val hitRadius = 25.dp.value * scale  // Tap target size

    // Check all positions
    return positions.entries.firstOrNull { (_, pos) ->
        val dx = tapOffset.x - pos.x
        val dy = tapOffset.y - pos.y
        sqrt(dx * dx + dy * dy) <= hitRadius
    }?.key
}

@Composable
private fun PositionInfoPanel(matrix: MatrixCalculation, position: String) {
    val (value, label, description) = when (position) {
        "A" -> Triple(matrix.basePoints.aPoint, "Day Energy (A)", "Natural character and talents")
        "B" -> Triple(matrix.basePoints.bPoint, "Month Energy (B)", "Emotional nature and inner world")
        "C" -> Triple(matrix.basePoints.cPoint, "Year Energy (C)", "Life purpose and destiny path")
        "D" -> Triple(matrix.basePoints.dPoint, "Karmic Number (D)", "Lessons to learn in this lifetime")
        "F" -> Triple(matrix.straightSquare.fPoint, "Past Heritage (F)", "Ancestral influences from family")
        "G" -> Triple(matrix.straightSquare.gPoint, "Talents (G)", "Natural gifts and abilities")
        "H" -> Triple(matrix.straightSquare.hPoint, "Material Karma (H)", "Lessons around material world")
        "I" -> Triple(matrix.straightSquare.iPoint, "Spiritual Task (I)", "Soul purpose and spiritual growth")
        "E" -> Triple(matrix.centerPoints.ePoint, "Personal Center (E)", "Core essence and life direction")
        else -> return
    }

    val arcanaInfo = ArcanaInfoService.getArcanaInfo(value)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = description,
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(arcanaInfo.color.copy(alpha = 0.3f))
                .padding(12.dp)
        ) {
            Text(
                text = "${arcanaInfo.number}",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(end = 12.dp)
            )
            Column {
                Text(
                    text = arcanaInfo.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = arcanaInfo.description,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun MatrixLegend() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {
        Text(
            text = "Matrix Structure Guide",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            LegendSection("Personal Energies (Diagonal Square)", listOf(
                "A (West)" to "Day Energy - Your natural character",
                "B (North)" to "Month Energy - Emotional nature",
                "C (East)" to "Year Energy - Life purpose",
                "D (South)" to "Karmic Number - Life lessons"
            ))

            LegendSection("Ancestral Energies (Straight Square)", listOf(
                "F (NW)" to "Past Heritage (A+B)",
                "G (NE)" to "Talents (B+C)",
                "H (SE)" to "Material Karma (C+D)",
                "I (SW)" to "Spiritual Task (D+A)"
            ))

            LegendSection("Center Points", listOf(
                "E" to "Personal Center (A+B+C+D)",
                "J" to "Family Center (F+G+H+I)"
            ))
        }
    }
}

@Composable
private fun LegendSection(title: String, items: List<Pair<String, String>>) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        items.forEach { (key, description) ->
            Row(modifier = Modifier.padding(start = 8.dp, top = 2.dp)) {
                Text(
                    text = key,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.width(80.dp)
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}
