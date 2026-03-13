package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * A shared blurred radial gradient background used across dialog composables.
 *
 * @param color The primary color for the radial gradient.
 * @param alpha The alpha value applied to the color. Defaults to 0.4f.
 * @param blurRadius The blur radius applied to the background. Defaults to 100.dp.
 * @param secondColor Optional second color in the gradient. Defaults to Color.Transparent.
 * @param modifier Optional modifier override. Defaults to fillMaxSize().
 */
@Composable
fun DialogBlurredBackground(
    color: Color,
    alpha: Float = 0.4f,
    blurRadius: Dp = 100.dp,
    secondColor: Color = Color.Transparent,
    modifier: Modifier = Modifier.fillMaxSize()
) {
    Box(
        modifier = modifier
            .blur(blurRadius)
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        color.copy(alpha = alpha),
                        secondColor
                    )
                )
            )
    )
}
