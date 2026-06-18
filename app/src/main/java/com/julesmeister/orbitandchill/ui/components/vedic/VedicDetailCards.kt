@file:OptIn(ExperimentalMaterial3Api::class)

package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.*
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun FocusedSummaryCard(
    allPeriods: List<DasaPeriod>, active: DasaPeriod?, focusedDate: LocalDateTime, visibleL1: List<DasaPeriod>
) {
    val dateFmt = DateTimeFormatter.ofPattern("dd MMM yyyy")
    val focusedDasa = visibleL1.firstOrNull { !focusedDate.isBefore(it.startTime) && focusedDate.isBefore(it.endTime) }
    val focusedBhukti = allPeriods.filter { it.level == 2 }.firstOrNull {
        !focusedDate.isBefore(it.startTime) && focusedDate.isBefore(it.endTime) && it.parentLord == focusedDasa?.lord
    }
    val focusedAntaram = allPeriods.filter { it.level == 3 }.firstOrNull {
        !focusedDate.isBefore(it.startTime) && focusedDate.isBefore(it.endTime) && it.parentLord == focusedBhukti?.lord
    }

    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f))) {
        Column(Modifier.padding(12.dp)) {
            Text("Summary", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            Text(focusedDate.format(dateFmt), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            if (focusedDasa != null) {
                val c = natureColor(focusedDasa.nature)
                Text("${focusedDasa.lord.name} Dasa \u2014 ${focusedDasa.nature.label}", style = MaterialTheme.typography.bodySmall, color = c, fontWeight = FontWeight.Medium)
                if (focusedDasa.description.isNotBlank())
                    Text(focusedDasa.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f), maxLines = 4)
            }
            if (focusedBhukti != null) {
                Spacer(Modifier.height(4.dp))
                val c = natureColor(focusedBhukti.nature)
                Text("${focusedBhukti.lord.name} Bhukti \u2014 ${focusedBhukti.nature.label}", style = MaterialTheme.typography.bodySmall, color = c)
                if (focusedBhukti.description.isNotBlank())
                    Text(focusedBhukti.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f), maxLines = 3)
            }
            if (focusedAntaram != null) {
                Spacer(Modifier.height(4.dp))
                Text("${focusedAntaram.lord.name} Antaram \u2014 ${focusedAntaram.nature.label}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
            }
            if (active != null) {
                Spacer(Modifier.height(4.dp))
                WavyDivider(color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f), strokeWidth = 1.dp)
                Spacer(Modifier.height(4.dp))
                val ac = natureColor(active.nature)
                Text("Now: ${active.lord.name} Dasa \u2014 ${active.nature.label}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium, color = ac)
                if (active.description.isNotBlank())
                    Text(active.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f), maxLines = 3)
            }
        }
    }
}

@Composable
fun DasaPeriodDetailCard(allPeriods: List<DasaPeriod>, focusedDate: LocalDateTime) {
    val visibleL1 = allPeriods.filter { it.level == 1 }
    val focusedDasa = visibleL1.firstOrNull { !focusedDate.isBefore(it.startTime) && focusedDate.isBefore(it.endTime) }
    val focusedBhukti = allPeriods.filter { it.level == 2 }.firstOrNull {
        !focusedDate.isBefore(it.startTime) && focusedDate.isBefore(it.endTime) && it.parentLord == focusedDasa?.lord
    }
    val focusedAntaram = allPeriods.filter { it.level == 3 }.firstOrNull {
        !focusedDate.isBefore(it.startTime) && focusedDate.isBefore(it.endTime) && it.parentLord == focusedBhukti?.lord
    }
    if (focusedDasa == null && focusedBhukti == null && focusedAntaram == null) return

    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.2f))) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Current Dasa Periods", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            focusedDasa?.let { dasa -> DasaRow(dasa.lord.name + " Dasa", "${dasa.startTime.year} - ${dasa.endTime.year}", dasa.nature, dasa.description, true) }
            focusedBhukti?.let { DasaRow(it.lord.name + " Bhukti", "${it.startTime.year} - ${it.endTime.year}", it.nature, it.description, false) }
            focusedAntaram?.let { DasaRow(it.lord.name + " Antaram", "${it.startTime.year} - ${it.endTime.year}", it.nature, it.description, false) }
        }
    }
}

@Composable
private fun DasaRow(title: String, years: String, nature: VedicEventNature, description: String, isMain: Boolean) {
    val c = natureColor(nature)
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(title, style = if (isMain) MaterialTheme.typography.bodyLarge else MaterialTheme.typography.bodyMedium,
                fontWeight = if (isMain) FontWeight.Bold else FontWeight.SemiBold, color = c)
            Text(years, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
        Text(nature.label, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = c)
    }
    if (description.isNotBlank())
        Text(description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
}

@Composable
fun NakshatraCompactCard(n: BirthNakshatraResult, moonLon: Double, ayanamsa: Double, active: DasaPeriod?) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))) {
        Column(Modifier.padding(12.dp)) {
            Text("Birth Data", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold); Spacer(Modifier.height(4.dp))
            Text("Nakshatra: ${n.nakshatra.name} (Lord: ${n.nakshatra.lord.name})", style = MaterialTheme.typography.bodySmall)
            Text("Moon: ${"%.2f".format(moonLon)}° Sidereal  |  Ayanamsa: ${"%.4f".format(ayanamsa)}°", style = MaterialTheme.typography.bodySmall)
            Text("Nakshatra #: ${(moonLon / (360.0/27.0)).toInt()+1}/27  |  ${"%.1f".format(n.elapsedFraction * 100)}% elapsed", style = MaterialTheme.typography.bodySmall)
            if (active != null) Text("Active: ${active.lord.name} Dasa (${active.nature.label})", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun GocharaCompactCard(g: List<GocharaResult>) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.15f))) {
        Column(Modifier.padding(12.dp)) {
            Text("Current Gochara Transits", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold); Spacer(Modifier.height(4.dp))
            g.sortedByDescending { it.nature.ordinal }.take(5).forEach { result ->
                val c = natureColor(result.nature)
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 1.dp)) {
                    Box(Modifier.size(6.dp).clip(RoundedCornerShape(50)).background(c)); Spacer(Modifier.width(6.dp))
                    Text("${result.planet.name} in H${result.house}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium, color = c)
                }
                Text(result.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f), maxLines = 3, modifier = Modifier.padding(start = 12.dp))
            }
        }
    }
}

@Composable
fun MuhurthaCompactCard(m: VedicMuhurthaData) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.15f))) {
        Column(Modifier.padding(12.dp)) {
            Text("Personal Muhurtha", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold); Spacer(Modifier.height(4.dp))
            MR("Tarabala", m.tarabala.name, m.tarabala.nature)
            MR("Chandrabala", if (m.chandrabala.isGood) "Good" else "Bad", if (m.chandrabala.isGood) VedicEventNature.Good else VedicEventNature.Bad)
            MR("Panchaka", m.panchaka.name, if (m.panchaka.isGood) VedicEventNature.Good else VedicEventNature.Bad)
            if (m.ghataka.isActive) {
                m.ghataka.types.forEach { type ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 1.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Ghataka ${type.label}", style = MaterialTheme.typography.bodySmall)
                        Text(type.effect, style = MaterialTheme.typography.bodySmall, color = Color(0xFFE53935), fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    }
}

@Composable
private fun MR(l: String, v: String, n: VedicEventNature) {
    val c = natureColor(n)
    Row(Modifier.fillMaxWidth().padding(vertical = 1.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(l, style = MaterialTheme.typography.bodySmall)
        Text(v, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium, color = c)
    }
}

@Composable
fun AshtakavargaDetailCard(scores: Map<String, Int>, showBindu: Boolean, onToggle: (Boolean) -> Unit) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.15f))) {
        Column(Modifier.padding(12.dp)) {
            Text("Ashtakavarga", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold); Spacer(Modifier.height(4.dp))
            listOf("Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn").forEach { p ->
                val s = scores[p] ?: return@forEach
                val c = when { s >= 5 -> Color(0xFF4CAF50); s <= 2 -> Color(0xFFE53935); else -> Color(0xFFFFA726) }
                Row(Modifier.fillMaxWidth().padding(vertical = 1.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(p, style = MaterialTheme.typography.bodySmall)
                    Text("$s/8", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = c)
                }
            }
            WavyDivider(modifier = Modifier.padding(vertical = 4.dp), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f), strokeWidth = 1.dp)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Total", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                Text("${scores["Total"] ?: 0}/56", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
            }
            TextButton(onClick = { onToggle(!showBindu) }) { Text(if (showBindu) "Hide" else "Show Bindu Meanings", style = MaterialTheme.typography.labelSmall) }
            if (showBindu) {
                listOf("Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn").forEach { p ->
                    val s = scores[p] ?: return@forEach
                    Text("$p ($s): ${VedicAshtakavargaBinduData.getDescription(p, s)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                }
            }
        }
    }
}

private fun natureColor(nature: VedicEventNature) = when (nature) {
    VedicEventNature.Good -> Color(0xFF4CAF50)
    VedicEventNature.Bad -> Color(0xFFE53935)
    else -> Color(0xFFFFA726)
}
