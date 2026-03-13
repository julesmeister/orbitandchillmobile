package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Displays a geometric shape icon representing an aspect type.
 *
 * - Conjunction/Opposition: circle
 * - Square: square
 * - Trine: triangle
 * - Sextile: hexagon
 * - Other: diamond
 */
@Composable
fun AspectShapeIcon(
    aspectType: String,
    color: androidx.compose.ui.graphics.Color,
    size: Dp = 14.dp
) {
    androidx.compose.foundation.Canvas(
        modifier = Modifier.size(size)
    ) {
        val canvasSize = size.toPx()
        val center = androidx.compose.ui.geometry.Offset(canvasSize / 2, canvasSize / 2)
        val shapeSize = canvasSize * 0.7f

        when (aspectType.lowercase()) {
            "square" -> {
                val halfSize = shapeSize / 2
                drawRect(
                    color = color,
                    topLeft = androidx.compose.ui.geometry.Offset(center.x - halfSize, center.y - halfSize),
                    size = androidx.compose.ui.geometry.Size(shapeSize, shapeSize)
                )
            }
            "trine" -> {
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(center.x, center.y - shapeSize * 0.577f)
                    lineTo(center.x - shapeSize * 0.5f, center.y + shapeSize * 0.289f)
                    lineTo(center.x + shapeSize * 0.5f, center.y + shapeSize * 0.289f)
                    close()
                }
                drawPath(path = path, color = color)
            }
            "sextile" -> {
                val path = androidx.compose.ui.graphics.Path()
                for (i in 0 until 6) {
                    val angle = (i * 60f - 90f) * Math.PI.toFloat() / 180f
                    val x = center.x + shapeSize * kotlin.math.cos(angle) * 0.5f
                    val y = center.y + shapeSize * kotlin.math.sin(angle) * 0.5f
                    if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
                }
                path.close()
                drawPath(path = path, color = color)
            }
            "conjunction", "opposition" -> {
                drawCircle(
                    color = color,
                    radius = shapeSize * 0.4f,
                    center = center
                )
            }
            else -> {
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(center.x, center.y - shapeSize * 0.5f)
                    lineTo(center.x + shapeSize * 0.5f, center.y)
                    lineTo(center.x, center.y + shapeSize * 0.5f)
                    lineTo(center.x - shapeSize * 0.5f, center.y)
                    close()
                }
                drawPath(path = path, color = color)
            }
        }
    }
}
