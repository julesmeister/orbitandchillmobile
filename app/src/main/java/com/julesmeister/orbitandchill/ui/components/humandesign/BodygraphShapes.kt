package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center

/**
 * Center shape drawing using exact SVG path data from myBodyGraph.com.
 */

/** Undefined centers: light gray so they clearly stand out on the dark body */
private val UNDEFINED_FILL = Color(0xFFB0B0BA)
private val UNDEFINED_STROKE = Color(0xFFCCCCD4)

fun DrawScope.drawCenterShape(
    centerPath: Path,
    defined: Boolean,
    center: Center
) {
    if (defined) {
        val color = DEFINED_CENTER_COLORS[center] ?: Color.Gray
        // Glow halo
        drawPath(centerPath, color.copy(alpha = 0.5f), style = Stroke(width = 10f))
        // Solid fill
        drawPath(centerPath, color, style = Fill)
        // Bright outline
        drawPath(centerPath, Color.White.copy(alpha = 0.6f), style = Stroke(width = 2f))
    } else {
        // Light solid fill — very visible against dark body
        drawPath(centerPath, UNDEFINED_FILL, style = Fill)
        drawPath(centerPath, UNDEFINED_STROKE, style = Stroke(width = 1.5f))
    }
}
