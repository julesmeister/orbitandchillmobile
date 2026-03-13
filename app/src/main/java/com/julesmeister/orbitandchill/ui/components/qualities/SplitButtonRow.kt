package com.julesmeister.orbitandchill.ui.components.qualities

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * A section definition for [SplitButtonRow].
 *
 * @param weight Flex weight of this section within the row (e.g. 0.3f, 0.35f)
 * @param color Background color of this section
 * @param tonalElevation Tonal elevation (default 1.dp)
 * @param content Composable content rendered inside the section (receives BoxScope)
 */
data class SplitSection(
    val weight: Float,
    val color: Color,
    val tonalElevation: Dp = 1.dp,
    val content: @Composable BoxScope.() -> Unit
)

/**
 * Reusable split-button row used across Qualities, Houses, Angles, and Aspects tabs.
 *
 * Handles the shared boilerplate:
 * - Outer clickable Surface with responsive height and corner radius
 * - Inner Row with 2.dp gaps between sections
 * - Per-section Surface with correct corner shapes (outer on first/last, inner on middles)
 *
 * Each call site only needs to define its [sections] and provide the [onClick] handler.
 *
 * @param sections Ordered list of sections (left to right)
 * @param dims Responsive dimensions (from [getRowDimensions])
 * @param onClick Click handler for the entire row
 */
@Composable
fun SplitButtonRow(
    sections: List<SplitSection>,
    dims: RowDimensions,
    onClick: () -> Unit = {}
) {
    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(dims.rowHeight),
        shape = RoundedCornerShape(dims.outerCorner)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            sections.forEachIndexed { index, section ->
                val isFirst = index == 0
                val isLast = index == sections.lastIndex

                val shape = when {
                    isFirst && isLast -> RoundedCornerShape(dims.outerCorner)
                    isFirst -> RoundedCornerShape(
                        topStart = dims.outerCorner,
                        bottomStart = dims.outerCorner,
                        topEnd = dims.innerCorner,
                        bottomEnd = dims.innerCorner
                    )
                    isLast -> RoundedCornerShape(
                        topStart = dims.innerCorner,
                        bottomStart = dims.innerCorner,
                        topEnd = dims.outerCorner,
                        bottomEnd = dims.outerCorner
                    )
                    else -> RoundedCornerShape(dims.innerCorner)
                }

                Surface(
                    modifier = Modifier
                        .weight(section.weight)
                        .fillMaxHeight(),
                    shape = shape,
                    color = section.color,
                    tonalElevation = section.tonalElevation
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        content = section.content
                    )
                }
            }
        }
    }
}
