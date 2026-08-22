package com.julesmeister.orbitandchill.ui.components.astrocartography.localspace

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.*
import kotlin.math.*
import com.julesmeister.orbitandchill.ui.components.OrbitCardBg

/**
 * Local Space Radial Map - Shows planetary directions radiating from center point
 * 
 * This is a circular/radial view where:
 * - Center = observer's location (birth or current)
 * - Lines radiate outward in the azimuth direction of each planet
 * - Circle represents horizon (planets above = outside circle, below = inside)
 * - Distance from center represents altitude (higher = farther from center)
 * - Cardinal directions marked around the perimeter
 */
@Composable
fun LocalSpaceRadialMap(
    localSpaceData: LocalSpaceResult,
    selectedPlanets: Set<String>,
    onDirectionTap: (Double) -> Unit = {},
    modifier: Modifier = Modifier,
    showLabels: Boolean = true
) {
    val textMeasurer = rememberTextMeasurer()
    
    ElevatedCard(
        modifier = modifier,
        colors = CardDefaults.elevatedCardColors(
            containerColor = OrbitCardBg
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .padding(16.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            detectTapGestures { offset ->
                                val centerX = size.width / 2f
                                val centerY = size.height / 2f
                                
                                // Calculate angle from center
                                val dx = offset.x - centerX
                                val dy = offset.y - centerY
                                var angle = Math.toDegrees(atan2(dy.toDouble(), dx.toDouble()))
                                
                                // Convert to compass azimuth (0=North, CW)
                                // Canvas: 0=East, 90=South, 180=West, 270=North (standard math)
                                // Compass: 0=North, 90=East, 180=South, 270=West
                                angle = 90.0 - angle
                                if (angle < 0) angle += 360.0
                                
                                onDirectionTap(angle)
                            }
                        }
                ) {
                    val centerX = size.width / 2f
                    val centerY = size.height / 2f
                    val radius = min(centerX, centerY) - 40f // Leave room for labels
                    
                    // Draw background circles
                    drawBackgroundCircles(centerX, centerY, radius)
                    
                    // Draw cardinal direction labels
                    if (showLabels) {
                        drawDirectionLabels(centerX, centerY, radius, textMeasurer)
                    }
                    
                    // Draw planetary lines
                    drawLocalSpaceLines(
                        localSpaceData = localSpaceData,
                        selectedPlanets = selectedPlanets,
                        centerX = centerX,
                        centerY = centerY,
                        maxRadius = radius,
                        textMeasurer = textMeasurer
                    )
                    
                    // Draw center point (observer location)
                    drawCenterPoint(centerX, centerY)
                }
            }
            
            // Legend hint
            Text(
                text = "Tap any direction to see planetary influences",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(bottom = 8.dp)
            )
        }
    }
}

private fun DrawScope.drawBackgroundCircles(
    centerX: Float,
    centerY: Float,
    radius: Float
) {
    // Outer circle (horizon)
    drawCircle(
        color = Color.Gray.copy(alpha = 0.3f),
        radius = radius,
        center = Offset(centerX, centerY),
        style = Stroke(width = 2f)
    )
    
    // Middle circles representing altitude levels
    val altitudes = listOf(30f, 60f)
    altitudes.forEach { altPercent ->
        drawCircle(
            color = Color.Gray.copy(alpha = 0.15f),
            radius = radius * (altPercent / 90f),
            center = Offset(centerX, centerY),
            style = Stroke(width = 1f)
        )
    }
    
    // Center point indicator
    drawCircle(
        color = Color.Gray.copy(alpha = 0.1f),
        radius = radius * 0.15f,
        center = Offset(centerX, centerY)
    )
    
    // Cardinal direction crosshairs
    val cardinalRadius = radius + 20f
    
    // N-S line
    drawLine(
        color = Color.Gray.copy(alpha = 0.4f),
        start = Offset(centerX, centerY - cardinalRadius),
        end = Offset(centerX, centerY + cardinalRadius),
        strokeWidth = 1f
    )
    
    // E-W line
    drawLine(
        color = Color.Gray.copy(alpha = 0.4f),
        start = Offset(centerX - cardinalRadius, centerY),
        end = Offset(centerX + cardinalRadius, centerY),
        strokeWidth = 1f
    )
}

private fun DrawScope.drawDirectionLabels(
    centerX: Float,
    centerY: Float,
    radius: Float,
    textMeasurer: TextMeasurer
) {
    val directions = listOf(
        Triple("N", 0.0, Offset(centerX, centerY - radius - 25f)),
        Triple("E", 90.0, Offset(centerX + radius + 25f, centerY)),
        Triple("S", 180.0, Offset(centerX, centerY + radius + 25f)),
        Triple("W", 270.0, Offset(centerX - radius - 25f, centerY))
    )
    
    val textStyle = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Gray
    )
    
    directions.forEach { (label, _, position) ->
        val textLayout = textMeasurer.measure(label, textStyle)
        val textX = position.x - textLayout.size.width / 2f
        val textY = position.y - textLayout.size.height / 2f
        
        drawText(
            textMeasurer = textMeasurer,
            text = label,
            style = textStyle,
            topLeft = Offset(textX, textY)
        )
    }
}

private fun DrawScope.drawLocalSpaceLines(
    localSpaceData: LocalSpaceResult,
    selectedPlanets: Set<String>,
    centerX: Float,
    centerY: Float,
    maxRadius: Float,
    textMeasurer: TextMeasurer
) {
    localSpaceData.lines.forEach { line ->
        if (line.planet in selectedPlanets) {
            drawSingleLine(line, centerX, centerY, maxRadius, textMeasurer)
        }
    }
}

private fun DrawScope.drawSingleLine(
    line: LocalSpaceLine,
    centerX: Float,
    centerY: Float,
    maxRadius: Float,
    textMeasurer: TextMeasurer
) {
    // Convert azimuth to radians
    // Compass: 0=North (up), 90=East (right), 180=South (down), 270=West (left)
    // Canvas: 0=right, 90=down, 180=left, 270=up
    // Convert: canvasAngle = 90 - azimuth
    val canvasAngleRad = Math.toRadians(90.0 - line.azimuthDegrees)
    
    // Line length based on absolute altitude
    // Higher absolute altitude = longer line (more prominent planet)
    // Use absolute value so even planets below horizon show prominently
    val absoluteAltitude = kotlin.math.abs(line.altitudeDegrees)
    val altitudeFactor = (absoluteAltitude / 90.0).toFloat().coerceIn(0.15f, 1f)
    val lineLength = maxRadius * (0.2f + 0.8f * altitudeFactor)
    
    // Calculate end point
    val endX = centerX + (cos(canvasAngleRad) * lineLength).toFloat()
    val endY = centerY - (sin(canvasAngleRad) * lineLength).toFloat()
    
    // Draw the line - always visible with minimum opacity
    val lineColor = line.color.copy(alpha = if (line.isAboveHorizon) 0.95f else 0.7f)
    
    drawLine(
        color = lineColor,
        start = Offset(centerX, centerY),
        end = Offset(endX, endY),
        strokeWidth = if (line.isAboveHorizon) 4f else 3f
    )
    
    // Draw planet marker at end of line - always visible
    val markerRadius = if (line.isAboveHorizon) 8f else 6f
    drawCircle(
        color = line.color,
        radius = markerRadius,
        center = Offset(endX, endY)
    )
    // White outline for better visibility
    drawCircle(
        color = Color.White,
        radius = markerRadius + 1f,
        center = Offset(endX, endY),
        style = Stroke(width = 1.5f)
    )
    
    // Draw planet name label - always visible
    val textStyle = TextStyle(
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White
    )
    
    val textLayout = textMeasurer.measure(line.planet, textStyle)
    
    // Position label slightly beyond the marker
    val labelOffset = 14f
    val labelX = endX + (cos(canvasAngleRad) * labelOffset).toFloat()
    val labelY = endY - (sin(canvasAngleRad) * labelOffset).toFloat()
    
    // Background for text readability
    drawCircle(
        color = Color.Black.copy(alpha = 0.7f),
        radius = textLayout.size.width / 2f + 6f,
        center = Offset(
            labelX + textLayout.size.width / 2f,
            labelY + textLayout.size.height / 2f
        )
    )
    
    drawText(
        textMeasurer = textMeasurer,
        text = line.planet,
        style = textStyle,
        topLeft = Offset(
            labelX,
            labelY
        )
    )
    
    // Draw small tick mark on horizon if planet is above horizon
    if (line.isAboveHorizon) {
        val horizonX = centerX + (cos(canvasAngleRad) * maxRadius).toFloat()
        val horizonY = centerY - (sin(canvasAngleRad) * maxRadius).toFloat()
        
        drawCircle(
            color = line.color.copy(alpha = 0.6f),
            radius = 3f,
            center = Offset(horizonX, horizonY)
        )
    }
}

private fun DrawScope.drawCenterPoint(
    centerX: Float,
    centerY: Float
) {
    // You are here marker
    drawCircle(
        color = Color(0xFFD8A83E),
        radius = 8f,
        center = Offset(centerX, centerY)
    )
    drawCircle(
        color = Color.Black,
        radius = 4f,
        center = Offset(centerX, centerY)
    )
}
