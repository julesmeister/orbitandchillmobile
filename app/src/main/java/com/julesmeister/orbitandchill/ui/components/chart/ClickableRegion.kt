package com.julesmeister.orbitandchill.ui.components.chart

import com.julesmeister.orbitandchill.data.ChartAspect
import kotlin.math.sqrt

/**
 * Sealed class for clickable regions on the chart canvas.
 * Used to detect taps on planets, transit planets, aspects, and transit aspects.
 */
sealed class ClickableRegion {
    abstract fun contains(x: Double, y: Double): Boolean

    data class Planet(
        val planetName: String,
        val center: Pair<Double, Double>,
        val radius: Double = 20.0
    ) : ClickableRegion() {
        override fun contains(x: Double, y: Double): Boolean {
            val dx = x - center.first
            val dy = y - center.second
            return sqrt(dx * dx + dy * dy) <= radius
        }
    }

    data class TransitPlanet(
        val planetName: String,
        val center: Pair<Double, Double>,
        val radius: Double = 20.0
    ) : ClickableRegion() {
        override fun contains(x: Double, y: Double): Boolean {
            val dx = x - center.first
            val dy = y - center.second
            return sqrt(dx * dx + dy * dy) <= radius
        }
    }

    data class Aspect(
        val aspect: ChartAspect,
        val start: Pair<Double, Double>,
        val end: Pair<Double, Double>,
        val hitRadius: Double = 10.0
    ) : ClickableRegion() {
        override fun contains(x: Double, y: Double): Boolean {
            // Check if point is near the line segment
            val dx = end.first - start.first
            val dy = end.second - start.second
            val length = sqrt(dx * dx + dy * dy)

            if (length == 0.0) return false

            // Project point onto line
            val t = ((x - start.first) * dx + (y - start.second) * dy) / (length * length)
            val clampedT = t.coerceIn(0.0, 1.0)

            val projX = start.first + clampedT * dx
            val projY = start.second + clampedT * dy

            val distX = x - projX
            val distY = y - projY
            val distance = sqrt(distX * distX + distY * distY)

            return distance <= hitRadius
        }
    }

    data class TransitAspect(
        val transitPlanet: String,
        val natalPlanet: String,
        val aspectType: String,
        val start: Pair<Double, Double>,
        val end: Pair<Double, Double>,
        val hitRadius: Double = 10.0
    ) : ClickableRegion() {
        override fun contains(x: Double, y: Double): Boolean {
            val dx = end.first - start.first
            val dy = end.second - start.second
            val length = sqrt(dx * dx + dy * dy)

            if (length == 0.0) return false

            val t = ((x - start.first) * dx + (y - start.second) * dy) / (length * length)
            val clampedT = t.coerceIn(0.0, 1.0)

            val projX = start.first + clampedT * dx
            val projY = start.second + clampedT * dy

            val distX = x - projX
            val distY = y - projY
            val distance = sqrt(distX * distX + distY * distY)

            return distance <= hitRadius
        }
    }
}
