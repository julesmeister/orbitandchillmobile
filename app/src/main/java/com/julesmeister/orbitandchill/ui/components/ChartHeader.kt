package com.julesmeister.orbitandchill.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.ui.components.chartheader.TabletChartHeader
import com.julesmeister.orbitandchill.ui.components.chartheader.PhoneChartHeader

/**
 * Main chart header component - responsive layout for tablet and phone
 * Split into modular components in chartheader/ subdirectory
 */
@Composable
fun ChartHeader(person: Person, chartData: NatalChartData?) {
    // Detect tablet vs phone layout
    // Use both WindowSizeClass AND screen width to properly detect tablets in portrait mode
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val configuration = androidx.compose.ui.platform.LocalConfiguration.current
    val screenWidthDp = configuration.screenWidthDp
    val isLandscape = configuration.screenWidthDp > configuration.screenHeightDp

    // Tablet if EXPANDED class OR screen width >= 600dp (standard tablet breakpoint)
    val isTablet = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass == WindowWidthSizeClass.EXPANDED ||
            screenWidthDp >= 600

    // Use compact mode for portrait tablets
    val isCompact = isTablet && !isLandscape

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(if (isTablet) 16.dp else 12.dp)
    ) {
        // Gradient card with rounded corners
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(if (isTablet) 16.dp else 12.dp))
                .background(
                    brush = androidx.compose.ui.graphics.Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF5936B4),
                            Color(0xFF362A84)
                        )
                    )
                )
                .padding(if (isTablet) 20.dp else 16.dp)
        ) {
            if (isTablet) {
                // Tablet: Full detailed layout (compact for portrait)
                TabletChartHeader(person, chartData, isCompact)
            } else {
                // Phone: Minimalist compact layout
                PhoneChartHeader(person, chartData)
            }
        }

        // Animated sun icon (top right, inside frame) - only on tablets
        if (isTablet) {
            val infiniteTransition = rememberInfiniteTransition(label = "sun rotation")
            val rotation by infiniteTransition.animateFloat(
                initialValue = 0f,
                targetValue = 360f,
                animationSpec = infiniteRepeatable(
                    animation = tween(20000, easing = LinearEasing),
                    repeatMode = RepeatMode.Restart
                ),
                label = "rotation"
            )

            Icon(
                imageVector = Icons.Default.WbSunny,
                contentDescription = null,
                tint = Color(0xFFFFD700).copy(alpha = 0.3f),
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.TopEnd)
                    .padding(top = 8.dp, end = 8.dp)
                    .rotate(rotation)
            )
        }
    }
}