package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.OrbitWhite
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/** Zoom presets: label to how many years the timeline shows. */
val VEDIC_ZOOM_PRESETS = listOf("1Y" to 1.0, "2Y" to 2.0, "5Y" to 5.0, "10Y" to 10.0, "20Y" to 20.0, "40Y" to 40.0, "All" to 0.0)

@Composable
fun VedicTimelineHeader(
    focusedDate: LocalDateTime,
    rangeStart: LocalDateTime,
    rangeEnd: LocalDateTime,
    onEarlier: () -> Unit,
    onToday: () -> Unit,
    onLater: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Column {
            Text(
                "Life Timeline",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.semantics { heading() }
            )
            Text(
                "Your life split into planetary periods. Each row zooms in on the one above it. " +
                    "Drag to move through time, pinch to zoom, or tap a spot to focus on it.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(VedicStyle.Focus.copy(alpha = 0.08f))
                .padding(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavCircle(Icons.AutoMirrored.Filled.KeyboardArrowLeft, "Earlier", onEarlier)
            Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    focusedDate.format(DateTimeFormatter.ofPattern("d MMMM yyyy")),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = VedicStyle.Focus
                )
                val fmt = DateTimeFormatter.ofPattern("MMM yyyy")
                Text(
                    "Showing ${rangeStart.format(fmt)} – ${rangeEnd.format(fmt)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            TextButton(onClick = onToday, colors = ButtonDefaults.textButtonColors(contentColor = VedicStyle.Focus)) {
                Text("Today", fontWeight = FontWeight.Bold)
            }
            NavCircle(Icons.AutoMirrored.Filled.KeyboardArrowRight, "Later", onLater)
        }
    }
}

@Composable
private fun NavCircle(icon: androidx.compose.ui.graphics.vector.ImageVector, label: String, onClick: () -> Unit) {
    FilledIconButton(
        onClick = onClick,
        shape = CircleShape,
        colors = IconButtonDefaults.filledIconButtonColors(containerColor = OrbitWhite, contentColor = VedicStyle.Focus)
    ) {
        Icon(icon, contentDescription = label)
    }
}

@Composable
fun VedicZoomAndDetailPickers(
    selectedZoomLabel: String?,
    onZoom: (Double) -> Unit,
    selectedLevel: Int,
    onLevel: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        PickerRow("Show") {
            VEDIC_ZOOM_PRESETS.forEach { (label, years) ->
                VedicPill(label, selected = label == selectedZoomLabel, accent = VedicStyle.Focus, onClick = { onZoom(years) })
            }
        }
        PickerRow("Detail") {
            VedicStyle.LEVELS.forEach { level ->
                val label = if (level.number == 1) "Major" else "+ ${level.plain.substringBefore("-period").substringBefore(" ")}"
                VedicPill(label, selected = level.number == selectedLevel, accent = Color(0xFF0F766E), onClick = { onLevel(level.number) })
            }
        }
    }
}

@Composable
private fun PickerRow(title: String, content: @Composable RowScope.() -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            title,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.width(52.dp)
        )
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            content = content
        )
    }
}

/** Small key explaining the bar colors. */
@Composable
fun VedicTimelineLegend() {
    Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Bottom strip:", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        LegendSwatch(VedicStyle.Favorable, "Favorable")
        LegendSwatch(VedicStyle.Mixed, "Mixed")
        LegendSwatch(VedicStyle.Challenging, "Challenging")
        LegendSwatch(VedicStyle.Focus, "Focused date")
        LegendSwatch(VedicStyle.Today, "Today (dashed)")
    }
}

@Composable
private fun LegendSwatch(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
        Box(Modifier.size(width = 14.dp, height = 6.dp).clip(RoundedCornerShape(3.dp)).background(color))
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
