package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center
import kotlin.math.hypot

/** Which activation layers the bodygraph shows. */
enum class BodygraphView(val label: String) {
    FULL("Full Chart"),
    DESIGN("Design"),
    PERSONALITY("Personality")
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

/**
 * Draws every channel as a flat tube split at its half-length: each half takes the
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
        val (half1, half2) = splitPolylineAtMidpoint(points)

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

/** Splits a polyline into two paths of equal length. */
private fun splitPolylineAtMidpoint(points: List<Offset>): Pair<Path, Path> {
    val lengths = points.zipWithNext { a, b -> hypot(b.x - a.x, b.y - a.y) }
    var remaining = lengths.sum() / 2f

    val first = Path().apply { moveTo(points[0].x, points[0].y) }
    val second = Path()
    var splitDone = false

    for (i in lengths.indices) {
        val a = points[i]
        val b = points[i + 1]
        if (!splitDone && remaining <= lengths[i]) {
            val t = if (lengths[i] == 0f) 0f else remaining / lengths[i]
            val mid = Offset(a.x + (b.x - a.x) * t, a.y + (b.y - a.y) * t)
            first.lineTo(mid.x, mid.y)
            second.moveTo(mid.x, mid.y)
            second.lineTo(b.x, b.y)
            splitDone = true
        } else if (!splitDone) {
            first.lineTo(b.x, b.y)
            remaining -= lengths[i]
        } else {
            second.lineTo(b.x, b.y)
        }
    }
    return first to second
}
