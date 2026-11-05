package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Fill
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignConstants.Center

/**
 * Flat center shapes using exact SVG path data from myBodyGraph.com.
 * Defined centers get a solid hue; open centers are plain white — no strokes or glows.
 */
fun DrawScope.drawCenterShape(
    centerPath: Path,
    defined: Boolean,
    center: Center
) {
    val color = if (defined) DEFINED_CENTER_COLORS[center] ?: Color.Gray else UNDEFINED_CENTER_COLOR
    drawPath(centerPath, color, style = Fill)
}
