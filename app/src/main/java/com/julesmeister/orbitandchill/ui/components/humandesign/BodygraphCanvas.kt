package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center

/**
 * Human Design Bodygraph Canvas
 *
 * Faithfully ports the myBodyGraph.com SVG (viewBox 190 0 1600 2000)
 * into a Compose Canvas with body silhouette, channels, center shapes,
 * gate circles, and activation coloring matching the original palette.
 */

@Composable
fun BodygraphCanvas(
    chart: HumanDesignChart,
    modifier: Modifier = Modifier
) {
    val textMeasurer = rememberTextMeasurer()
    val density = LocalDensity.current

    // Parse the figure path once and remember it
    val figurePath = remember {
        PathParser().parsePathString(FIGURE_PATH_DATA).toPath()
    }

    // Parse all center SVG paths once and remember them
    val centerPaths = remember {
        CENTER_PATH_DATA.mapValues { (_, pathData) ->
            PathParser().parsePathString(pathData).toPath()
        }
    }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(SVG_WIDTH / SVG_HEIGHT)
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        val w = size.width
        val h = size.height

        // Transform from SVG coordinates to canvas coordinates
        val scaleX = w / SVG_WIDTH
        val scaleY = h / SVG_HEIGHT
        val sx: (Float) -> Float = { (it - SVG_ORIGIN_X) * scaleX }
        val sy: (Float) -> Float = { (it - SVG_ORIGIN_Y) * scaleY }

        // SVG-to-canvas matrix (same for figure and center shapes)
        val matrix = Matrix().apply {
            scale(x = scaleX, y = scaleY, z = 1f)
            translate(x = -SVG_ORIGIN_X, y = -SVG_ORIGIN_Y, z = 0f)
        }

        // Build lookup sets for fast checks
        val definedPairs = chart.definedChannels.map {
            minOf(it.channel.gate1, it.channel.gate2) to maxOf(it.channel.gate1, it.channel.gate2)
        }.toSet()
        val designGateSet = chart.designGates.map { it.gate }.toSet()
        val personalityGateSet = chart.personalityGates.map { it.gate }.toSet()

        // 1. Draw body silhouette figure (back-most layer)
        drawFigureSilhouette(figurePath, matrix)

        // 2. Draw channels as thick tubes between gate positions
        drawChannels(sx, sy, scaleX, definedPairs)

        // 3. Draw center shapes using exact SVG paths
        Center.entries.forEach { center ->
            val rawPath = centerPaths[center] ?: return@forEach
            val transformed = Path().apply {
                addPath(rawPath)
                transform(matrix)
            }
            drawCenterShape(transformed, center in chart.definedCenters, center)
        }

        // 4. Draw gate circles with numbers (front-most layer)
        drawAllGates(
            textMeasurer, density, sx, sy,
            chart.allActivatedGates, designGateSet, personalityGateSet
        )
    }
}

// ── Body silhouette ─────────────────────────────────────────────────────

private fun DrawScope.drawFigureSilhouette(
    figurePath: Path,
    matrix: Matrix
) {
    val scaledPath = Path().apply {
        addPath(figurePath)
        transform(matrix)
    }
    drawPath(scaledPath, FIGURE_COLOR, style = Fill)
}

// ── Channel drawing (curved tube style) ──────────────────────────────────

/** Body spine x-coordinate in SVG space — channels curve toward this line */
private const val BODY_CENTER_X = 988f

private fun DrawScope.drawChannels(
    sx: (Float) -> Float,
    sy: (Float) -> Float,
    scale: Float,
    definedPairs: Set<Pair<Int, Int>>
) {
    val tubeWidth = 18f * scale

    HumanDesignConstants.CHANNELS.forEach { channel ->
        val pos1 = ALL_GATE_POSITIONS[channel.gate1] ?: return@forEach
        val pos2 = ALL_GATE_POSITIONS[channel.gate2] ?: return@forEach

        val x1 = sx(pos1.x); val y1 = sy(pos1.y)
        val x2 = sx(pos2.x); val y2 = sy(pos2.y)

        val key = minOf(channel.gate1, channel.gate2) to maxOf(channel.gate1, channel.gate2)
        val isDefined = key in definedPairs

        // Compute a curved control point: bias midpoint toward the body center-line
        val midX = (x1 + x2) / 2f
        val midY = (y1 + y2) / 2f
        val centerX = sx(BODY_CENTER_X)
        // Horizontal distance determines how much to curve inward
        val dx = kotlin.math.abs(pos1.x - pos2.x)
        val curveBias = if (dx > 150f) 0.35f else if (dx > 50f) 0.15f else 0f
        val cpX = midX + (centerX - midX) * curveBias
        val cpY = midY

        val path = Path().apply {
            moveTo(x1, y1)
            if (curveBias > 0f) {
                quadraticBezierTo(cpX, cpY, x2, y2)
            } else {
                lineTo(x2, y2)
            }
        }

        if (isDefined) {
            // Bright glow
            drawPath(path, CHANNEL_DEFINED_COLOR.copy(alpha = 0.25f),
                style = Stroke(width = tubeWidth + 10f * scale, cap = StrokeCap.Round))
            // Solid bright tube
            drawPath(path, CHANNEL_DEFINED_COLOR.copy(alpha = 0.9f),
                style = Stroke(width = tubeWidth, cap = StrokeCap.Round))
        } else {
            // Undefined: light gray tube, clearly visible
            drawPath(path, Color(0xFF8A8A94),
                style = Stroke(width = tubeWidth * 0.5f, cap = StrokeCap.Round))
        }
    }
}

// ── Gate circles and numbers ─────────────────────────────────────────────

private fun DrawScope.drawAllGates(
    measurer: TextMeasurer,
    density: Density,
    sx: (Float) -> Float,
    sy: (Float) -> Float,
    activatedGates: Set<Int>,
    designGates: Set<Int>,
    personalityGates: Set<Int>
) {
    val scale = size.width / SVG_WIDTH
    val radius = GATE_CIRCLE_RADIUS * scale
    // Convert desired pixel size to sp so TextMeasurer renders at correct canvas scale
    val desiredPx = radius * 1.1f
    val fontSizeSp = with(density) { desiredPx.toSp() }

    ALL_GATE_POSITIONS.values.forEach { gp ->
        val cx = sx(gp.x)
        val cy = sy(gp.y)
        val center = Offset(cx, cy)
        val inDesign = gp.gate in designGates
        val inPersonality = gp.gate in personalityGates
        val isActivated = gp.gate in activatedGates

        // Determine gate circle colors
        val (bgColor, textColor) = when {
            inDesign && inPersonality -> BOTH_GATE_COLOR_BASE to Color.Black
            inDesign -> DESIGN_GATE_COLOR to Color.White
            inPersonality -> PERSONALITY_GATE_COLOR to Color.Black
            else -> Color(0xFF9090A0) to Color.White  // light gray bg, white text
        }

        // Draw circle background
        drawCircle(bgColor, radius, center, style = Fill)

        // For both-activated gates, draw a red stripe through the middle
        if (inDesign && inPersonality) {
            drawLine(
                BOTH_GATE_STRIPE,
                Offset(cx - radius * 0.8f, cy),
                Offset(cx + radius * 0.8f, cy),
                strokeWidth = radius * 0.4f
            )
        }

        // Circle outline
        val outlineColor = when {
            inDesign && inPersonality -> DESIGN_GATE_COLOR
            inDesign -> DESIGN_GATE_COLOR.copy(alpha = 0.8f)
            inPersonality -> Color.White.copy(alpha = 0.8f)
            else -> Color(0xFFB0B0BA)  // visible light outline
        }
        drawCircle(outlineColor, radius, center, style = Stroke(width = 1.2f))

        // Draw gate number
        val style = TextStyle(
            fontSize = fontSizeSp,
            fontWeight = if (isActivated) FontWeight.Bold else FontWeight.Normal,
            color = textColor
        )
        val result = measurer.measure("${gp.gate}", style)
        drawText(
            result,
            topLeft = Offset(cx - result.size.width / 2f, cy - result.size.height / 2f)
        )
    }
}
