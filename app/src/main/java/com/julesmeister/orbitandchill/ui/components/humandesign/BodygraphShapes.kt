package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.lerp
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center

/**
 * Center shapes using exact SVG path data from myBodyGraph.com.
 * Defined centers get a soft top-light gradient of their own hue; open centers are plain white.
 */
fun DrawScope.drawCenterShape(
    centerPath: Path,
    defined: Boolean,
    center: Center
) {
    if (!defined) {
        drawPath(centerPath, UNDEFINED_CENTER_COLOR, style = Fill)
        return
    }
    val base = DEFINED_CENTER_COLORS[center] ?: Color.Gray
    val bounds = centerPath.getBounds()
    val brush = Brush.verticalGradient(
        colors = listOf(lerp(base, Color.White, 0.16f), base),
        startY = bounds.top,
        endY = bounds.bottom
    )
    drawPath(centerPath, brush, style = Fill)
}
