package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BirthNakshatraResult
import com.julesmeister.orbitandchill.data.DasaPeriod
import com.julesmeister.orbitandchill.ui.components.AccentSectionCard
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.TintedCircleText
import com.julesmeister.orbitandchill.ui.components.TintedItem
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/** The nested periods (major → mini) running on [date]. */
fun periodsAt(all: List<DasaPeriod>, date: LocalDateTime, maxLevel: Int = 3): List<DasaPeriod> {
    val result = mutableListOf<DasaPeriod>()
    var parent: DasaPeriod? = null
    for (level in 1..maxLevel) {
        val match = all.firstOrNull {
            it.level == level && !date.isBefore(it.startTime) && date.isBefore(it.endTime) &&
                (parent == null || it.parentLord == parent.lord)
        } ?: break
        result += match
        parent = match
    }
    return result
}

/** What's running on the focused date, one tile per period layer. */
@Composable
fun FocusedPeriodsCard(allPeriods: List<DasaPeriod>, focusedDate: LocalDateTime) {
    val periods = periodsAt(allPeriods, focusedDate)
    if (periods.isEmpty()) return
    AccentSectionCard(label = "On ${focusedDate.format(DateTimeFormatter.ofPattern("d MMM yyyy"))}", accent = VedicStyle.Focus) {
        Text(
            "The planets in charge of this time, from the long background chapter down to the shorter phases inside it.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        periods.forEach { PeriodTile(it) }
    }
}

@Composable
private fun PeriodTile(p: DasaPeriod) {
    val tint = VedicStyle.planetColor(p.lord)
    val level = VedicStyle.level(p.level)
    val fmt = DateTimeFormatter.ofPattern("MMM yyyy")
    TintedItem(tint = tint, active = p.level == 1) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            TintedCircleText(VedicStyle.planetShort(p.lord), tint, size = 36.dp)
            Column(Modifier.weight(1f)) {
                Text(
                    "${p.lord.name} ${level.plain.lowercase()}",
                    style = if (p.level == 1) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = tint
                )
                Text(
                    "${level.term} · ${p.startTime.format(fmt)} – ${p.endTime.format(fmt)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            NaturePill(p.nature)
        }
        if (p.description.isNotBlank()) {
            Text(
                p.description.replaceFirstChar { it.uppercase() },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

/** Birth star facts as a grid of small stat tiles. */
@Composable
fun BirthStarCard(n: BirthNakshatraResult, moonLon: Double, ayanamsa: Double) {
    val accent = OrbitAccent.Sky
    AccentSectionCard(label = "Your Birth Star", accent = accent) {
        Text(
            "The star group (nakshatra) the Moon was in when you were born. It decides which planet's period your life started in.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatTile("Birth star", n.nakshatra.name, accent, Modifier.weight(1f))
            StatTile("Ruled by", n.nakshatra.lord.name, VedicStyle.planetColor(n.nakshatra.lord), Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatTile("Star number", "${(moonLon / (360.0 / 27.0)).toInt() + 1} of 27", accent, Modifier.weight(1f))
            StatTile("Moon position", "${"%.1f".format(moonLon)}°", accent, Modifier.weight(1f))
        }
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                "Moon was ${"%.0f".format(n.elapsedFraction * 100)}% of the way through this star",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            ScoreBar(n.elapsedFraction.toFloat(), accent)
        }
        Text(
            "Sidereal zodiac, Lahiri ayanamsa ${"%.2f".format(ayanamsa)}°",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
internal fun StatTile(label: String, value: String, tint: androidx.compose.ui.graphics.Color, modifier: Modifier = Modifier) {
    TintedItem(tint = tint, modifier = modifier, spacing = 2.dp) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = tint)
    }
}

/** Rounded progress bar, 0..1. */
@Composable
internal fun ScoreBar(fraction: Float, color: androidx.compose.ui.graphics.Color, modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxWidth()
            .height(8.dp)
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.14f))
    ) {
        Box(
            Modifier
                .fillMaxWidth(fraction.coerceIn(0f, 1f))
                .fillMaxHeight()
                .clip(RoundedCornerShape(50))
                .background(color)
        )
    }
}
