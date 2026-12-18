package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.PlanetName
import com.julesmeister.orbitandchill.data.VedicEventNature
import com.julesmeister.orbitandchill.service.GocharaResult
import com.julesmeister.orbitandchill.service.VedicAshtakavargaBinduData
import com.julesmeister.orbitandchill.service.VedicGocharaData
import androidx.compose.ui.text.withStyle
import com.julesmeister.orbitandchill.service.VedicMuhurthaData
import com.julesmeister.orbitandchill.ui.components.AccentSectionCard
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.TintedCircleText
import com.julesmeister.orbitandchill.ui.components.TintedItem

private val PLANETS_7 = listOf("Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn")
private val SLOW_FIRST = listOf("Saturn", "Jupiter", "Mars", "Sun", "Venus", "Mercury", "Moon")

private fun ordinal(n: Int) = "$n" + when {
    n % 100 in 11..13 -> "th"
    n % 10 == 1 -> "st"
    n % 10 == 2 -> "nd"
    n % 10 == 3 -> "rd"
    else -> "th"
}

/** Where the planets are moving relative to your birth Moon on the focused date. */
@Composable
fun GocharaCard(results: List<GocharaResult>) {
    AccentSectionCard(label = "Planets Moving Through Your Chart", accent = OrbitAccent.Amber) {
        Text(
            "Where each planet sits on the focused date, counted from your birth Moon sign (gochara). Slow planets come first because their effects last longest.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        results.sortedBy { SLOW_FIRST.indexOf(it.planet.name).let { i -> if (i < 0) 99 else i } }.forEach { r ->
            val tint = VedicStyle.planetColor(r.planet)
            TintedItem(tint = VedicStyle.natureColor(r.nature)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    TintedCircleText(VedicStyle.planetShort(r.planet), tint)
                    Text(
                        "${r.planet.name} in your ${ordinal(r.house)} house",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = tint,
                        modifier = Modifier.weight(1f)
                    )
                    NaturePill(r.nature)
                }
                val area = VedicGocharaData.HOUSE_AREAS[r.house]
                val stay = VedicGocharaData.STAY[r.planet.name]
                Text(
                    listOfNotNull(area?.let { "Area: $it" }, stay?.let { "stays $it" }).joinToString(" · "),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(r.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    }
}

/** Quality of the focused day, as three side-by-side checks. */
@Composable
fun DayQualityCard(m: VedicMuhurthaData) {
    AccentSectionCard(label = "Day Quality", accent = OrbitAccent.Emerald) {
        Text(
            "Three traditional checks of how supportive the focused day is for you (muhurtha).",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Row(Modifier.height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CheckTile("Star strength", "Tarabala", m.tarabala.name, m.tarabala.nature, Modifier.weight(1f))
            val moon = if (m.chandrabala.isGood) VedicEventNature.Good else VedicEventNature.Bad
            CheckTile("Moon strength", "Chandrabala", if (m.chandrabala.isGood) "Good" else "Weak", moon, Modifier.weight(1f))
            val five = if (m.panchaka.isGood) VedicEventNature.Good else VedicEventNature.Bad
            CheckTile("Five-fold check", "Panchaka", m.panchaka.name.substringBefore(" ("), five, Modifier.weight(1f))
        }
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            CheckNote("Star strength", m.tarabala.description)
            CheckNote("Moon strength", m.chandrabala.description)
            CheckNote("Five-fold check", m.panchaka.description)
        }
        if (m.ghataka.isActive) {
            m.ghataka.types.forEach { type ->
                TintedItem(tint = VedicStyle.Challenging, spacing = 2.dp) {
                    Text("Caution day: ${type.label}", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = VedicStyle.Challenging)
                    Text("Traditionally linked to ${type.effect}.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }
    }
}

@Composable
private fun CheckNote(label: String, text: String) {
    Text(
        androidx.compose.ui.text.buildAnnotatedString {
            withStyle(androidx.compose.ui.text.SpanStyle(fontWeight = FontWeight.Bold)) { append("$label: ") }
            append(text)
        },
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurface
    )
}

@Composable
private fun CheckTile(label: String, term: String, value: String, nature: VedicEventNature, modifier: Modifier) {
    val c = VedicStyle.natureColor(nature)
    TintedItem(tint = c, modifier = modifier.fillMaxHeight(), spacing = 2.dp) {
        Text(label, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
        Text(term, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(4.dp))
        Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = c, maxLines = 2)
    }
}

/** Planet strength scores (ashtakavarga) as horizontal bars out of 8. */
@Composable
fun StrengthScoresCard(scores: Map<String, Int>) {
    AccentSectionCard(label = "Planet Strength Scores", accent = OrbitAccent.Pink) {
        Text(
            "How supportive each planet is for you, scored out of 8 (ashtakavarga). 5 or more is strong, 2 or less is weak.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        PLANETS_7.forEach { p ->
            val s = scores[p] ?: return@forEach
            val nature = when { s >= 5 -> VedicEventNature.Good; s <= 2 -> VedicEventNature.Bad; else -> VedicEventNature.Neutral }
            val c = VedicStyle.natureColor(nature)
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(p, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold,
                        color = VedicStyle.planetColor(PlanetName(p)), modifier = Modifier.width(76.dp))
                    ScoreBar(s / 8f, c, Modifier.weight(1f))
                    Text("$s/8", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = c,
                        modifier = Modifier.padding(start = 10.dp).width(32.dp))
                }
                Text(
                    listOfNotNull(
                        VedicAshtakavargaBinduData.PLANET_AREAS[p]?.let { "${it.replaceFirstChar { c -> c.uppercase() }}." },
                        VedicAshtakavargaBinduData.getDescription(p, s)
                    ).joinToString(" "),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 76.dp)
                )
            }
        }
        val total = scores["Total"] ?: 0
        TintedItem(tint = OrbitAccent.Pink, spacing = 4.dp) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Overall", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                Text("$total / 56", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = OrbitAccent.Pink)
            }
            ScoreBar(total / 56f, OrbitAccent.Pink)
        }
    }
}
