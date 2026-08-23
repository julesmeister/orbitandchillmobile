package com.julesmeister.orbitandchill.ui.components.chartheader

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

private data class HexSpacing(
    val colStep: Float,
    val rowStep: Float,
    val tileW: Float,
    val tileH: Float,
)

private data class TileGeometry(
    val tileW: Float,
    val tileH: Float,
    val centers: List<Offset>,
)

private data class HexEdge(
    val a: Offset,
    val b: Offset,
)

private fun hexVertexList(cx: Float, cy: Float, r: Float, direction: HexagonDirection): List<Offset> {
    val startAngle = if (direction == HexagonDirection.Horizontal) 0f else 30f
    return List(6) { index ->
        val angle = ((startAngle + index * 60f) * PI / 180f).toFloat()
        Offset(cx + r * cos(angle), cy + r * sin(angle))
    }
}

private fun edgeLexKey(a: Offset, b: Offset): String {
    val ordered = if (a.x < b.x || (a.x == b.x && a.y <= b.y)) a to b else b to a
    val p = ordered.first
    val q = ordered.second
    return "${"%.6f".format(p.x)},${"%.6f".format(p.y)}|${"%.6f".format(q.x)},${"%.6f".format(q.y)}"
}

private fun collectUniqueHexEdges(
    centers: List<Offset>,
    r: Float,
    direction: HexagonDirection,
): List<HexEdge> {
    val seen = mutableSetOf<String>()
    val edges = mutableListOf<HexEdge>()
    centers.forEach { center ->
        val vertices = hexVertexList(center.x, center.y, r, direction)
        for (index in 0 until 6) {
            val a = vertices[index]
            val b = vertices[(index + 1) % 6]
            val key = edgeLexKey(a, b)
            if (seen.add(key)) {
                edges.add(HexEdge(a, b))
            }
        }
    }
    return edges
}

private fun isSolidStrokeDasharray(strokeDasharray: String): Boolean {
    val trimmed = strokeDasharray.trim().lowercase()
    return trimmed.isEmpty() || trimmed == "none" || trimmed == "0"
}

private fun getHexSpacing(r: Float, direction: HexagonDirection, gap: Float): HexSpacing {
    val sqrt3 = sqrt(3f)

    return if (direction == HexagonDirection.Horizontal) {
        val colStep = (3f * r) / 2f + (sqrt3 * gap) / 2f
        val rowStep = sqrt3 * r + gap
        HexSpacing(colStep, rowStep, colStep * 2f, rowStep)
    } else {
        val colStep = sqrt3 * r + gap
        val rowStep = (3f * r) / 2f + (sqrt3 * gap) / 2f
        HexSpacing(colStep, rowStep, colStep, rowStep * 2f)
    }
}

private fun dedupeCenters(points: List<Offset>): List<Offset> {
    val seen = mutableSetOf<String>()
    val result = mutableListOf<Offset>()
    points.forEach { point ->
        val key = "${"%.6f".format(point.x)},${"%.6f".format(point.y)}"
        if (seen.add(key)) result.add(point)
    }
    return result
}

private fun getTileGeometry(r: Float, direction: HexagonDirection, gap: Float): TileGeometry {
    val spacing = getHexSpacing(r, direction, gap)

    val canonical = if (direction == HexagonDirection.Horizontal) {
        listOf(
            Offset(spacing.colStep / 2f, spacing.rowStep / 2f),
            Offset((spacing.colStep * 3f) / 2f, spacing.rowStep),
        )
    } else {
        listOf(
            Offset(spacing.colStep / 2f, spacing.rowStep / 2f),
            Offset(spacing.colStep, (spacing.rowStep * 3f) / 2f),
        )
    }

    val centers = mutableListOf<Offset>()
    canonical.forEach { point ->
        val cx = point.x
        val cy = point.y
        centers.add(Offset(cx, cy))

        if (cy - r < 0f) centers.add(Offset(cx, cy + spacing.tileH))
        if (cy + r > spacing.tileH) centers.add(Offset(cx, cy - spacing.tileH))
        if (cx - r < 0f) centers.add(Offset(cx + spacing.tileW, cy))
        if (cx + r > spacing.tileW) centers.add(Offset(cx - spacing.tileW, cy))
        if (cy - r < 0f && cx - r < 0f) centers.add(Offset(cx + spacing.tileW, cy + spacing.tileH))
        if (cy - r < 0f && cx + r > spacing.tileW) centers.add(Offset(cx - spacing.tileW, cy + spacing.tileH))
        if (cy + r > spacing.tileH && cx - r < 0f) centers.add(Offset(cx + spacing.tileW, cy - spacing.tileH))
        if (cy + r > spacing.tileH && cx + r > spacing.tileW) centers.add(Offset(cx - spacing.tileW, cy - spacing.tileH))
    }

    return TileGeometry(spacing.tileW, spacing.tileH, dedupeCenters(centers))
}

private fun hexCenter(
    col: Int,
    row: Int,
    r: Float,
    direction: HexagonDirection,
    gap: Float,
): Offset {
    val spacing = getHexSpacing(r, direction, gap)
    return if (direction == HexagonDirection.Horizontal) {
        val x = col * spacing.colStep + spacing.colStep / 2f
        val y = row * spacing.rowStep + spacing.rowStep / 2f + if (col % 2 != 0) spacing.rowStep / 2f else 0f
        Offset(x, y)
    } else {
        val x = col * spacing.colStep + spacing.colStep / 2f + if (row % 2 != 0) spacing.colStep / 2f else 0f
        val y = row * spacing.rowStep + spacing.rowStep / 2f
        Offset(x, y)
    }
}

private fun parseDashPattern(dasharray: String, densityScale: Float): FloatArray? {
    val cleaned = dasharray.trim().replace(",", " ")
    if (cleaned.isEmpty()) return null
    val values = cleaned
        .split(" ")
        .mapNotNull { token -> token.toFloatOrNull() }
        .filter { it > 0f }
    if (values.isEmpty()) return null

    val dashValues = values.map { it * densityScale }.toMutableList()
    if (dashValues.size % 2 != 0) dashValues.addAll(dashValues)
    return dashValues.toFloatArray()
}

private fun withAlphaFactor(color: Color, alphaFactor: Float): Color {
    return color.copy(alpha = (color.alpha * alphaFactor).coerceIn(0f, 1f))
}

private fun maskAlphaAt(point: Offset, canvasSize: Size, mask: HexagonMask): Float {
    return when (mask) {
        HexagonMask.None -> 1f
        HexagonMask.RadialCenter -> {
            val center = Offset(canvasSize.width / 2f, canvasSize.height / 2f)
            val radius = (420f).coerceAtMost(maxOf(canvasSize.width, canvasSize.height))
            val dx = point.x - center.x
            val dy = point.y - center.y
            val distance = sqrt(dx * dx + dy * dy)
            val t = (distance / radius).coerceIn(0f, 1f)
            (1f - t * t).coerceIn(0f, 1f)
        }

        HexagonMask.LinearBottomRight -> {
            val normalizedX = if (canvasSize.width > 0f) (point.x / canvasSize.width).coerceIn(0f, 1f) else 0f
            val normalizedY = if (canvasSize.height > 0f) (point.y / canvasSize.height).coerceIn(0f, 1f) else 0f
            val diag = ((normalizedX + normalizedY) / 2f).coerceIn(0f, 1f)
            (1f - diag * 1.6f).coerceIn(0f, 1f)
        }
    }
}

private fun applySkewY(point: Offset, skewYDegrees: Float): Offset {
    if (abs(skewYDegrees) < 0.001f) return point
    val k = tan((skewYDegrees * PI / 180f).toFloat())
    return Offset(point.x, point.y + point.x * k)
}

// Generated by GitHub Copilot - Aug-22-2026
@Composable
internal fun Modifier.chartHeaderSurface(
    shape: Shape,
    patternStyle: HexagonPatternStyle = HexagonPatternStyle(),
): Modifier {
    val gradient = rememberChartHeaderGradient()
    return this
        .clip(shape)
        .background(gradient)
        .drawWithCache {
            val radius = patternStyle.radius.toPx().coerceAtLeast(1f)
            val gap = patternStyle.gap.toPx().coerceAtLeast(0f)
            val xOffset = patternStyle.x.toPx()
            val yOffset = patternStyle.y.toPx()
            val geometry = getTileGeometry(radius, patternStyle.direction, gap)
            val solidStroke = isSolidStrokeDasharray(patternStyle.strokeDasharray)
            val edges = if (solidStroke) emptyList() else collectUniqueHexEdges(geometry.centers, radius, patternStyle.direction)
            val strokePathEffect = if (solidStroke) null else parseDashPattern(patternStyle.strokeDasharray, density)?.let {
                PathEffect.dashPathEffect(it, 0f)
            }
            val strokeWidthPx = patternStyle.strokeWidth.toPx().coerceAtLeast(0.5f)
            val stroke = Stroke(width = strokeWidthPx, pathEffect = strokePathEffect)
            val tileW = geometry.tileW
            val tileH = geometry.tileH
            val polygonPath = Path()

            fun DrawScope.drawHexagonAt(center: Offset, radiusValue: Float, color: Color, style: Stroke?) {
                polygonPath.reset()
                val vertices = hexVertexList(center.x, center.y, radiusValue, patternStyle.direction)
                vertices.forEachIndexed { index, vertex ->
                    val transformed = applySkewY(vertex, patternStyle.skewYDegrees)
                    if (index == 0) polygonPath.moveTo(transformed.x, transformed.y)
                    else polygonPath.lineTo(transformed.x, transformed.y)
                }
                polygonPath.close()
                if (style == null) drawPath(path = polygonPath, color = color)
                else drawPath(path = polygonPath, color = color, style = style)
            }

            onDrawWithContent {
                drawContent()

                var tileOriginX = xOffset - tileW
                while (tileOriginX <= size.width + tileW) {
                    var tileOriginY = yOffset - tileH
                    while (tileOriginY <= size.height + tileH) {
                        if (solidStroke) {
                            geometry.centers.forEach { center ->
                                val drawCenter = Offset(center.x + tileOriginX, center.y + tileOriginY)
                                val alphaFactor = maskAlphaAt(drawCenter, size, patternStyle.mask)
                                drawHexagonAt(
                                    center = drawCenter,
                                    radiusValue = radius,
                                    color = withAlphaFactor(patternStyle.strokeColor, alphaFactor),
                                    style = stroke,
                                )
                            }
                        } else {
                            edges.forEach { edge ->
                                val start = Offset(edge.a.x + tileOriginX, edge.a.y + tileOriginY)
                                val end = Offset(edge.b.x + tileOriginX, edge.b.y + tileOriginY)
                                val skewedStart = applySkewY(start, patternStyle.skewYDegrees)
                                val skewedEnd = applySkewY(end, patternStyle.skewYDegrees)
                                val midpoint = Offset(
                                    (skewedStart.x + skewedEnd.x) / 2f,
                                    (skewedStart.y + skewedEnd.y) / 2f,
                                )
                                val alphaFactor = maskAlphaAt(midpoint, size, patternStyle.mask)
                                drawLine(
                                    color = withAlphaFactor(patternStyle.strokeColor, alphaFactor),
                                    start = skewedStart,
                                    end = skewedEnd,
                                    strokeWidth = strokeWidthPx,
                                    pathEffect = strokePathEffect,
                                )
                            }
                        }
                        tileOriginY += tileH
                    }
                    tileOriginX += tileW
                }

                if (patternStyle.hexagons.isNotEmpty()) {
                    patternStyle.hexagons.forEach { (col, row) ->
                        val center = hexCenter(col, row, radius, patternStyle.direction, gap)
                        val drawCenter = Offset(center.x + xOffset, center.y + yOffset)
                        drawHexagonAt(
                            center = drawCenter,
                            radiusValue = (radius - 1f).coerceAtLeast(1f),
                            color = withAlphaFactor(
                                patternStyle.fillColor,
                                maskAlphaAt(drawCenter, size, patternStyle.mask),
                            ),
                            style = null,
                        )
                    }
                }
            }
        }
}
