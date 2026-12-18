package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center
import kotlin.math.hypot
import kotlin.math.min

/**
 * Which activation layers the bodygraph shows.
 * [LARGE] shows the same activations as [FULL] but hides the planet tables so the chart fills the width.
 */
enum class BodygraphView(val label: String) {
    FULL("Full"),
    DESIGN("Design"),
    PERSONALITY("Personality"),
    LARGE("Large")
}

/** How a single gate is activated within the current view. */
enum class GateActivationKind { NONE, DESIGN, PERSONALITY, BOTH }

/**
 * Activation state for the selected view. Channels and centers are re-derived from
 * the visible gates, so the Design / Personality views show their own definition.
 */
data class BodygraphState(
    val gateKinds: Map<Int, GateActivationKind>,
    val definedChannels: Set<HumanDesignConstants.Channel>,
    val definedCenters: Set<Center>
) {
    fun kindOf(gate: Int) = gateKinds[gate] ?: GateActivationKind.NONE
}

fun buildBodygraphState(chart: HumanDesignChart, view: BodygraphView): BodygraphState {
    val design = if (view != BodygraphView.PERSONALITY) chart.designGates.map { it.gate }.toSet() else emptySet()
    val personality = if (view != BodygraphView.DESIGN) chart.personalityGates.map { it.gate }.toSet() else emptySet()

    val kinds = (design + personality).associateWith { gate ->
        val d = gate in design
        val p = gate in personality
        when {
            d && p -> GateActivationKind.BOTH
            d -> GateActivationKind.DESIGN
            else -> GateActivationKind.PERSONALITY
        }
    }
    val channels = HumanDesignConstants.CHANNELS
        .filter { it.gate1 in kinds && it.gate2 in kinds }
        .toSet()
    val centers = channels.flatMap { listOf(it.center1, it.center2) }.toSet()
    return BodygraphState(kinds, channels, centers)
}

/**
 * Extra routing points (SVG space) for channels that would otherwise cut through a center.
 * Charisma (20–34) bends around the left tip of the G center like a classic bodygraph.
 */
private val CHANNEL_WAYPOINTS: Map<Pair<Int, Int>, List<Offset>> = mapOf(
    (20 to 34) to listOf(Offset(814f, 1072f))
)

private fun channelKey(a: Int, b: Int) = minOf(a, b) to maxOf(a, b)

/** Gentle S-curve: bows one way near the start and the other way near the end. */
private fun sCurve(from: Offset, to: Offset, scale: Float, direction: Float): Path {
    val dx = to.x - from.x
    val dy = to.y - from.y
    val length = hypot(dx, dy)
    val path = Path().apply { moveTo(from.x, from.y) }
    if (length < 1f) return path
    val bow = min(length * 0.10f, 46f * scale) * direction
    val nx = -dy / length
    val ny = dx / length
    path.cubicTo(
        from.x + dx * 0.30f + nx * bow, from.y + dy * 0.30f + ny * bow,
        from.x + dx * 0.70f - nx * bow, from.y + dy * 0.70f - ny * bow,
        to.x, to.y
    )
    return path
}

/** Polyline with every interior corner rounded by a quadratic curve. */
private fun roundedPolyline(points: List<Offset>, radius: Float): Path {
    val path = Path().apply { moveTo(points.first().x, points.first().y) }
    for (i in 1 until points.size - 1) {
        val prev = points[i - 1]
        val corner = points[i]
        val next = points[i + 1]
        val before = towards(corner, prev, radius)
        val after = towards(corner, next, radius)
        path.lineTo(before.x, before.y)
        path.quadraticTo(corner.x, corner.y, after.x, after.y)
    }
    path.lineTo(points.last().x, points.last().y)
    return path
}

/** The point [distance] away from [origin] on the way to [target] (clamped to half the gap). */
private fun towards(origin: Offset, target: Offset, distance: Float): Offset {
    val dx = target.x - origin.x
    val dy = target.y - origin.y
    val length = hypot(dx, dy)
    if (length < 1f) return origin
    val d = min(distance, length / 2f)
    return Offset(origin.x + dx / length * d, origin.y + dy / length * d)
}

/**
 * Draws every channel as a curved flat tube split at its half-length: each half takes the
 * color of the gate it leaves from. Inactive halves stay white on the silhouette.
 */
fun DrawScope.drawChannels(
    toCanvas: (Offset) -> Offset,
    scale: Float,
    state: BodygraphState
) {
    val tube = 18f * scale
    val inactive = mutableListOf<Path>()
    val active = mutableListOf<Pair<Path, GateActivationKind>>()

    HumanDesignConstants.CHANNELS.forEach { channel ->
        val p1 = ALL_GATE_POSITIONS[channel.gate1] ?: return@forEach
        val p2 = ALL_GATE_POSITIONS[channel.gate2] ?: return@forEach
        val key = channelKey(channel.gate1, channel.gate2)
        val waypoints = CHANNEL_WAYPOINTS[key].orEmpty()
            .let { if (channel.gate1 == key.first) it else it.reversed() }

        val points = (listOf(Offset(p1.x, p1.y)) + waypoints + Offset(p2.x, p2.y)).map(toCanvas)
        val full = if (points.size > 2) {
            roundedPolyline(points, radius = 90f * scale)
        } else {
            sCurve(points[0], points[1], scale, direction = if ((key.first + key.second) % 2 == 0) 1f else -1f)
        }

        val measure = PathMeasure().apply { setPath(full, false) }
        val half = measure.length / 2f
        val half1 = Path().also { measure.getSegment(0f, half, it, true) }
        val half2 = Path().also { measure.getSegment(half, measure.length, it, true) }

        listOf(half1 to state.kindOf(channel.gate1), half2 to state.kindOf(channel.gate2))
            .forEach { (path, kind) ->
                if (kind == GateActivationKind.NONE) inactive += path else active += path to kind
            }
    }

    // Butt caps keep the half-split crisp; gate ends are hidden under the center shapes.
    val round = { w: Float, effect: PathEffect? ->
        Stroke(width = w, cap = StrokeCap.Butt, join = StrokeJoin.Round, pathEffect = effect)
    }
    inactive.forEach { drawPath(it, CHANNEL_INACTIVE_COLOR, style = round(tube, null)) }

    val stripe = PathEffect.dashPathEffect(floatArrayOf(tube * 0.9f, tube * 0.9f))
    active.forEach { (path, kind) ->
        when (kind) {
            GateActivationKind.DESIGN -> drawPath(path, DESIGN_GATE_COLOR, style = round(tube, null))
            GateActivationKind.PERSONALITY -> drawPath(path, PERSONALITY_GATE_COLOR, style = round(tube, null))
            GateActivationKind.BOTH -> {
                drawPath(path, PERSONALITY_GATE_COLOR, style = round(tube, null))
                drawPath(path, DESIGN_GATE_COLOR, style = round(tube, stripe))
            }
            GateActivationKind.NONE -> Unit
        }
    }
}
