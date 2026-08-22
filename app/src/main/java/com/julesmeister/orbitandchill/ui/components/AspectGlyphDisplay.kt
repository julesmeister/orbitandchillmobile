package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetGlyph
import com.julesmeister.orbitandchill.ui.components.qualities.getPlanetColor
import com.julesmeister.orbitandchill.ui.components.chart.AspectShapeIcon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Reusable planet glyph display with dashed circle border
 * Used across aspect rows (natal, transit, synastry)
 *
 * @param planetName Name of the planet (e.g., "Sun", "Moon")
 * @param size Size of the glyph container
 * @param showLabel Whether to show the planet name label (only on tablet)
 * @param modifier Optional modifier for the container
 */
@Composable
fun AspectGlyphDisplay(
    planetName: String,
    size: Dp,
    showLabel: Boolean = false,
    modifier: Modifier = Modifier
) {
    val planetGlyph = getPlanetGlyph(planetName)
    val planetColor = getPlanetColor(planetName)

    if (planetGlyph.isEmpty()) return

    if (showLabel) {
        // Tablet: Show label + glyph in column (centered)
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = modifier
        ) {
            Box(
                modifier = Modifier
                    .size(size)
                    .drawBehind {
                        drawCircle(
                            color = planetColor,
                            radius = this.size.minDimension / 2,
                            style = Stroke(
                                width = OrbitSpace2.toPx(),
                                pathEffect = PathEffect.dashPathEffect(
                                    floatArrayOf(OrbitSpace4.toPx(), OrbitSpace2.toPx()),
                                    0f
                                )
                            )
                        )
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = planetGlyph,
                    style = MaterialTheme.typography.bodyMedium,
                    color = planetColor,
                    fontSize = (size.value * 0.5f).sp
                )
            }

            Spacer(modifier = Modifier.height(OrbitSpace2))

            Text(
                text = planetName.capitalizedFirst(),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = OrbitText9
            )
        }
    } else {
        // Phone: Show only centered glyph
        Box(
            modifier = modifier
                .size(size)
                .drawBehind {
                    drawCircle(
                        color = planetColor,
                        radius = this.size.minDimension / 2,
                        style = Stroke(
                            width = OrbitSpace2.toPx(),
                            pathEffect = PathEffect.dashPathEffect(
                                floatArrayOf(OrbitSpace4.toPx(), OrbitSpace2.toPx()),
                                0f
                            )
                        )
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = planetGlyph,
                style = MaterialTheme.typography.bodyMedium,
                color = planetColor,
                fontSize = (size.value * 0.5f).sp
            )
        }
    }
}

/**
 * Centered aspect shape icon with responsive sizing
 *
 * @param aspectType Type of aspect (e.g., "conjunction", "trine")
 * @param size Size of the icon
 * @param modifier Optional modifier
 */
@Composable
fun CenteredAspectShapeIcon(
    aspectType: String,
    size: Dp,
    modifier: Modifier = Modifier
) {
    val aspectShapeColor = AppColors.Aspects.fromType(aspectType, AppColors.FORCE_LIGHT_MODE)?.first
        ?: OrbitOnSurfaceVariant

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center
    ) {
        AspectShapeIcon(
            aspectType = aspectType,
            color = aspectShapeColor,
            size = size
        )
    }
}
