package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.calculatePan
import androidx.compose.foundation.gestures.calculateZoom
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.MatrixCalculationService
import com.julesmeister.orbitandchill.ui.components.matrix.*
import java.time.LocalDate

/**
 * Matrix of Destiny Canvas - Main orchestrator
 * Exact port from React implementation
 * React SVG viewBox: "0 -100 700 850"
 * Center at (300, 300) in the viewBox
 * Radius: 300 units (to match React's responsive.radius)
 *
 * Now modularized into:
 * - MatrixGeometry.kt: Position calculations and geometry helpers
 * - MatrixDrawing.kt: All canvas drawing functions
 * - MatrixComponents.kt: Reusable UI components
 */
@Composable
fun MatrixOfDestinyCanvas(
    birthDate: LocalDate,
    modifier: Modifier = Modifier,
    onPositionClick: (String) -> Unit = {}
) {
    val matrix = remember(birthDate) {
        MatrixCalculationService.calculateMatrix(birthDate)
    }

    var selectedPosition by remember { mutableStateOf<String?>(null) }
    var hoveredPosition by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Main matrix canvas
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f) // Square aspect ratio for better centering
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            MatrixOctagram(
                matrix = matrix,
                selectedPosition = selectedPosition,
                hoveredPosition = hoveredPosition,
                onPositionClick = { position ->
                    selectedPosition = position
                    onPositionClick(position)  // Trigger scroll to interpretation
                },
                onPositionHover = { hoveredPosition = it }
            )
        }
    }
}

/**
 * Matrix Octagram - The main canvas drawing component
 * Draws all layers of the Matrix of Destiny chart with pinch-to-zoom support
 */
@Composable
private fun MatrixOctagram(
    matrix: com.julesmeister.orbitandchill.data.MatrixCalculation,
    selectedPosition: String?,
    hoveredPosition: String?,
    onPositionClick: (String) -> Unit,
    onPositionHover: (String?) -> Unit
) {
    val density = LocalDensity.current

    // Zoom and pan state
    var zoomScale by remember { mutableStateOf(1f) }
    var panOffset by remember { mutableStateOf(Offset.Zero) }

    Canvas(
        modifier = Modifier
            .fillMaxSize()
            .pointerInput(zoomScale, panOffset) {
                // Combined gesture detector: tap for selection, pinch-zoom, and 2-finger pan
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    var isTap = true
                    var totalDrag = 0f
                    val touchSlop = 20f  // Allow small movement for tap (about 20 pixels)

                    do {
                        val event = awaitPointerEvent()
                        val pointerCount = event.changes.size

                        // Pinch-to-zoom with 2+ fingers
                        if (pointerCount >= 2) {
                            isTap = false
                            val zoom = event.calculateZoom()
                            zoomScale = (zoomScale * zoom).coerceIn(0.5f, 5f)

                            // Pan only when 2+ fingers are on screen
                            val pan = event.calculatePan()
                            panOffset += pan

                            // Consume the event to prevent scrolling
                            event.changes.forEach { it.consume() }
                        } else if (pointerCount == 1) {
                            // Track total drag distance for single finger
                            val change = event.changes.first()
                            val dx = change.position.x - change.previousPosition.x
                            val dy = change.position.y - change.previousPosition.y
                            totalDrag += kotlin.math.sqrt(dx * dx + dy * dy)

                            // Only mark as moved if drag exceeds touch slop
                            if (totalDrag > touchSlop) {
                                isTap = false
                            }
                        }
                    } while (event.changes.any { it.pressed })

                    // If it was a single-finger tap (minimal movement), detect position click
                    if (isTap) {
                        val offset = down.position
                        val centerX = size.width / 2f
                        val centerY = size.height / 2f

                        // Apply inverse transformations to get chart coordinates
                        val adjustedX = (offset.x - centerX - panOffset.x) / zoomScale + centerX
                        val adjustedY = (offset.y - centerY - panOffset.y) / zoomScale + centerY

                        val tappedPos = detectTappedPosition(
                            Offset(adjustedX, adjustedY),
                            size.width.toFloat(),
                            size.height.toFloat(),
                            matrix
                        )
                        tappedPos?.let { onPositionClick(it) }
                    }
                }
            }
    ) {
        // Apply zoom and pan transformations
        translate(left = panOffset.x, top = panOffset.y) {
            scale(scale = zoomScale, pivot = center) {
                // Simplified coordinate system for proper centering
                // Use canvas center directly and scale from there
                val canvasSize = minOf(size.width, size.height)
                val baseScale = canvasSize / 800f  // Scale factor to fit octagram in canvas

                val centerX = size.width / 2f
                val centerY = size.height / 2f
                val radius = 280f * baseScale  // Radius sized to leave room for age labels and karmic tail

                // Calculate positions matching React coordinates exactly
                val positions = calculatePositions(centerX, centerY, radius, baseScale)

                // Layer 1: Background shapes
                drawDiagonalSquare(positions, baseScale)
                drawStraightSquare(positions, baseScale)

                // Layer 2: Axis lines (emphasized)
                drawSkyLine(positions, baseScale)
                drawEarthLine(positions, baseScale)

                // Layer 2b: Love and Money lines (colored, dashed)
                drawLoveLine(positions, baseScale)
                drawMoneyLine(positions, baseScale)

                // Layer 2c: Diagonal line from J to N (Past Life Mistakes to Past Life Income)
                drawJtoNDiagonalLine(positions, baseScale)

                // Layer 3: Connection lines
                drawCenterConnections(positions, baseScale)
                drawPerimeterOctagon(positions, baseScale)

                // Layer 4: Generational lines
                drawGenerationalLines(positions, baseScale)

                // Layer 5: Age progression (if needed - dots and labels on lines)
                drawAgeProgression(positions, matrix, baseScale)

                // Layer 6: Inner circle elements (basic 4)
                drawInnerCircleElements(positions, matrix, selectedPosition, hoveredPosition, baseScale)

                // Layer 6b: Additional inner circles (O, P, Q, R, J, T, N, K, L, M, V)
                drawAdditionalInnerCircles(positions, matrix, selectedPosition, hoveredPosition, baseScale)

                // Layer 6c: Generational line inner circles (F1, F2, G1, G2, H1, H2, I1, I2)
                drawGenerationalInnerCircles(positions, matrix, selectedPosition, hoveredPosition, baseScale)

                // Layer 7: Main position circles
                drawPositionCircles(positions, matrix, selectedPosition, hoveredPosition, baseScale)

                // Layer 8: Age labels at outer positions
                drawAgeLabels(positions, baseScale)

                // Layer 9: Karmic tail - REMOVED (not needed)
            }
        }
    }
}
