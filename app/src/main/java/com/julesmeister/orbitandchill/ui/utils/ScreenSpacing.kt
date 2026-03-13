package com.julesmeister.orbitandchill.ui.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.window.core.layout.WindowWidthSizeClass

/**
 * Standard screen-level horizontal margin for consistent edge spacing.
 * Phone: 12.dp, Tablet: 16.dp
 */
object ScreenSpacing {
    val phoneHorizontal: Dp = 12.dp
    val tabletHorizontal: Dp = 16.dp

    @Composable
    fun horizontal(): Dp {
        val windowAdaptiveInfo = currentWindowAdaptiveInfo()
        val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED
        return if (isTablet) tabletHorizontal else phoneHorizontal
    }
}
