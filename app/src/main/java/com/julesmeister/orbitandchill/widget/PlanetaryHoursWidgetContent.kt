package com.julesmeister.orbitandchill.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceModifier
import androidx.glance.LocalContext
import androidx.glance.LocalSize
import androidx.glance.action.clickable
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.julesmeister.orbitandchill.service.PlanetaryHour
import com.julesmeister.orbitandchill.service.PlanetaryHoursData
import com.julesmeister.orbitandchill.service.PlanetaryHoursService
import com.julesmeister.orbitandchill.widget.common.EmptyState
import com.julesmeister.orbitandchill.widget.common.ErrorState
import com.julesmeister.orbitandchill.widget.common.WidgetSizeMode
import com.julesmeister.orbitandchill.widget.views.CompactView
import com.julesmeister.orbitandchill.widget.views.LargeView
import com.julesmeister.orbitandchill.widget.views.MediumView
import com.julesmeister.orbitandchill.widget.views.TinyView
import com.julesmeister.orbitandchill.widget.views.WideView
import java.time.LocalDateTime

// Size breakpoints - must match SizeMode.Responsive buckets in GlanceAppWidget
// 2 layers = 110dp, 3 layers = 165dp, 4 layers = 220dp
private val COMPACT_SIZE = DpSize(120.dp, 110.dp)
private val WIDE_SHORT_SIZE = DpSize(240.dp, 110.dp)
private val WIDE_MEDIUM_SIZE = DpSize(240.dp, 165.dp)  // 3 layers
private val WIDE_TALL_SIZE = DpSize(240.dp, 220.dp)     // 4 layers
private val EXTRA_WIDE_SIZE = DpSize(320.dp, 220.dp)

@Composable
internal fun WidgetContent(hoursData: PlanetaryHoursData?) {
    val context = LocalContext.current
    val size = LocalSize.current
    val width = size.width
    val height = size.height

    // Match exact sizes from SizeMode.Responsive
    val sizeMode = when (size) {
        COMPACT_SIZE -> WidgetSizeMode.COMPACT
        WIDE_SHORT_SIZE -> WidgetSizeMode.WIDE
        WIDE_MEDIUM_SIZE -> WidgetSizeMode.WIDE  // 3 layers
        WIDE_TALL_SIZE -> WidgetSizeMode.LARGE   // 4 layers
        EXTRA_WIDE_SIZE -> WidgetSizeMode.LARGE
        // Fallback based on dimensions - more flexible ranges
        else -> when {
            width < 140.dp && height <= 130.dp -> WidgetSizeMode.COMPACT  // 2x2-ish
            width < 220.dp && height <= 140.dp -> WidgetSizeMode.WIDE    // 3-4 columns
            width >= 220.dp && height <= 140.dp -> WidgetSizeMode.WIDE   // 4+ columns
            width >= 220.dp && height <= 200.dp -> WidgetSizeMode.WIDE   // 3-4 layers
            else -> WidgetSizeMode.LARGE
        }
    }

    // Debug: log size info
    android.util.Log.d("WidgetContent", "Size: ${width.value.toInt()}x${height.value.toInt()}, Mode: $sizeMode")

    Box(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(Color(0xFFF8FAFC))
            .clickable {
                val intent = android.content.Intent(context, com.julesmeister.orbitandchill.MainActivity::class.java).apply {
                    flags = android.content.Intent.FLAG_ACTIVITY_NEW_TASK or android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP
                    putExtra("navigate_to", "planetary_hours")
                }
                context.startActivity(intent)
            }
            .padding(
                when (sizeMode) {
                    WidgetSizeMode.TINY -> 6.dp
                    WidgetSizeMode.COMPACT -> 8.dp
                    else -> 12.dp
                }
            )
    ) {
        when {
            hoursData == null -> EmptyState(sizeMode)
            hoursData.currentHour == null -> ErrorState(sizeMode)
            else -> {
                val currentHour = hoursData.currentHour!!
                val hourColor = parseColor(currentHour.color)
                val timeRemaining = PlanetaryHoursService.getTimeUntilNextHour(
                    currentHour,
                    LocalDateTime.now()
                )

                when (sizeMode) {
                    WidgetSizeMode.TINY -> TinyView(currentHour, hourColor, timeRemaining, hoursData)
                    WidgetSizeMode.COMPACT -> CompactView(currentHour, hourColor, timeRemaining, hoursData)
                    WidgetSizeMode.WIDE -> WideView(currentHour, hourColor, timeRemaining, hoursData)
                    WidgetSizeMode.MEDIUM -> MediumView(currentHour, hourColor, timeRemaining, hoursData)
                    WidgetSizeMode.LARGE -> LargeView(currentHour, hourColor, timeRemaining, hoursData)
                }
            }
        }
    }
}

/**
 * Get surrounding hours for timeline display (previous, current, and next 2 hours)
 */
internal fun getSurroundingHours(hoursData: PlanetaryHoursData): List<PlanetaryHour> {
    val currentHour = hoursData.currentHour ?: return emptyList()
    val allHours = hoursData.hours
    val currentIndex = allHours.indexOfFirst { it.hour == currentHour.hour }

    if (currentIndex == -1) return emptyList()

    val startIndex = (currentIndex - 1).coerceAtLeast(0)
    val endIndex = (currentIndex + 2).coerceAtMost(allHours.size - 1)

    return allHours.subList(startIndex, endIndex + 1)
}

/**
 * Get extended hours for large widget (previous, current, and next 5 hours)
 */
internal fun getExtendedHours(hoursData: PlanetaryHoursData): List<PlanetaryHour> {
    val currentHour = hoursData.currentHour ?: return emptyList()
    val allHours = hoursData.hours
    val currentIndex = allHours.indexOfFirst { it.hour == currentHour.hour }

    if (currentIndex == -1) return emptyList()

    val startIndex = (currentIndex - 2).coerceAtLeast(0)
    val endIndex = (currentIndex + 4).coerceAtMost(allHours.size - 1)

    return allHours.subList(startIndex, endIndex + 1)
}

internal fun parseColor(colorString: String): Color {
    return try {
        Color(android.graphics.Color.parseColor(colorString))
    } catch (_: Exception) {
        Color.Gray
    }
}
