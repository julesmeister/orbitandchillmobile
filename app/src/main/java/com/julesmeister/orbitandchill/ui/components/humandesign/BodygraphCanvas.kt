package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center

/**
 * Human Design Bodygraph Canvas — flat style.
 *
 * Geometry is ported from the myBodyGraph.com SVG (viewBox 190 0 1600 2000).
 * Layers: silhouette → channels (split per gate) → centers → gates.
 */
@Composable
fun BodygraphCanvas(
    chart: HumanDesignChart,
    view: BodygraphView,
    modifier: Modifier = Modifier
) {
    val textMeasurer = rememberTextMeasurer()
    val density = LocalDensity.current

    val figurePath = remember { PathParser().parsePathString(FIGURE_PATH_DATA).toPath() }
    val centerPaths = remember {
        CENTER_PATH_DATA.mapValues { (_, data) -> PathParser().parsePathString(data).toPath() }
    }
    val state = remember(chart, view) { buildBodygraphState(chart, view) }

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(SVG_WIDTH / SVG_HEIGHT)
            .padding(horizontal = 4.dp, vertical = 8.dp)
    ) {
        val scale = minOf(size.width / SVG_WIDTH, size.height / SVG_HEIGHT)
        // Center the drawing when padding makes the aspect ratio slightly uneven
        val offsetX = (size.width - SVG_WIDTH * scale) / 2f
        val offsetY = (size.height - SVG_HEIGHT * scale) / 2f

        val toCanvas: (Offset) -> Offset = {
            Offset((it.x - SVG_ORIGIN_X) * scale + offsetX, (it.y - SVG_ORIGIN_Y) * scale + offsetY)
        }
        val matrix = Matrix().apply {
            translate(x = offsetX, y = offsetY, z = 0f)
            scale(x = scale, y = scale, z = 1f)
            translate(x = -SVG_ORIGIN_X, y = -SVG_ORIGIN_Y, z = 0f)
        }
        fun Path.transformed() = Path().also { it.addPath(this); it.transform(matrix) }

        drawPath(figurePath.transformed(), FIGURE_COLOR)

        drawChannels(toCanvas, scale, state)

        Center.entries.forEach { center ->
            val raw = centerPaths[center] ?: return@forEach
            drawCenterShape(raw.transformed(), center in state.definedCenters, center)
        }

        drawAllGates(textMeasurer, density, toCanvas, scale, state)
    }
}

// ── Gate circles and numbers ─────────────────────────────────────────────

private fun DrawScope.drawAllGates(
    measurer: TextMeasurer,
    density: Density,
    toCanvas: (Offset) -> Offset,
    scale: Float,
    state: BodygraphState
) {
    val radius = GATE_CIRCLE_RADIUS * scale
    val fontSizeSp = with(density) { (radius * 1.05f).toSp() }

    ALL_GATE_POSITIONS.values.forEach { gp ->
        val c = toCanvas(Offset(gp.x, gp.y))
        val kind = state.kindOf(gp.gate)

        // White ring keeps a rose gate readable on a red/pink center.
        if (kind != GateActivationKind.NONE) drawCircle(Color.White, radius + 4f * scale, c)
        when (kind) {
            GateActivationKind.DESIGN -> drawCircle(DESIGN_GATE_COLOR, radius, c)
            GateActivationKind.PERSONALITY -> drawCircle(PERSONALITY_GATE_COLOR, radius, c)
            GateActivationKind.BOTH -> drawSplitGate(c, radius)
            GateActivationKind.NONE -> Unit
        }

        val textColor = if (kind != GateActivationKind.NONE) Color.White else inactiveGateText(gp.gate, state)
        val style = TextStyle(
            fontSize = fontSizeSp,
            fontWeight = if (kind != GateActivationKind.NONE) FontWeight.Bold else FontWeight.Medium,
            color = textColor
        )
        val result = measurer.measure("${gp.gate}", style)
        drawText(result, topLeft = Offset(c.x - result.size.width / 2f, c.y - result.size.height / 2f))
    }
}

/** Both design and personality: left half rose, right half ink. */
private fun DrawScope.drawSplitGate(c: Offset, radius: Float) {
    val topLeft = Offset(c.x - radius, c.y - radius)
    val size = Size(radius * 2, radius * 2)
    drawArc(DESIGN_GATE_COLOR, 90f, 180f, useCenter = true, topLeft = topLeft, size = size)
    drawArc(PERSONALITY_GATE_COLOR, 270f, 180f, useCenter = true, topLeft = topLeft, size = size)
}

private fun inactiveGateText(gate: Int, state: BodygraphState): Color {
    val center = HumanDesignConstants.GATE_TO_CENTER[gate]
    return when {
        center == null || center !in state.definedCenters -> GATE_INACTIVE_TEXT
        else -> centerTextColor(center)
    }
}
