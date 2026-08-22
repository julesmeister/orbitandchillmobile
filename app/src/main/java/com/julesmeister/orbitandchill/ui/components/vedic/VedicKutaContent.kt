@file:OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.vedic

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.data.VedicEventNature
import com.julesmeister.orbitandchill.service.VedicKutaService
import com.julesmeister.orbitandchill.service.vedic.VedicSynastryInterpretationService
import com.julesmeister.orbitandchill.service.vedic.VedicSynastryInterpretation
import com.julesmeister.orbitandchill.service.vedic.KutaInterpretationData
import com.julesmeister.orbitandchill.service.vedic.KutaInterpretation
import com.julesmeister.orbitandchill.ui.screens.synastry.CompatibilityScoreCard
import com.julesmeister.orbitandchill.ui.screens.synastry.OverallCompatibilityCard
import com.julesmeister.orbitandchill.ui.screens.synastry.parseMarkdownBold

@Composable
fun VedicKutaContent(person1: Person, person2: Person, onToggleVedic: () -> Unit = {}) {
    val name1 = remember(person1.name) { person1.name.split(" ").first() }
    val name2 = remember(person2.name) { person2.name.split(" ").first() }

    val result = remember(person1.id, person2.id) {
        VedicKutaService.calculateKutaMatch(
            person1.birthDateTime, person1.timezone, person1.latitude, person1.longitude,
            person2.birthDateTime, person2.timezone, person2.latitude, person2.longitude,
            name1, name2
        )
    }

    val vedicInterpretation = remember(person1.id, person2.id) {
        val p1Chart = VedicKutaService.computeChartForSynastry(
            person1.birthDateTime, person1.timezone, person1.latitude, person1.longitude
        )
        val p2Chart = VedicKutaService.computeChartForSynastry(
            person2.birthDateTime, person2.timezone, person2.latitude, person2.longitude
        )
        val saturnSign = run {
            val now = java.time.LocalDateTime.now()
            val utc = now.atZone(java.time.ZoneId.of("UTC"))
            val t = io.github.cosinekitty.astronomy.Time(utc.year, utc.monthValue, utc.dayOfMonth, utc.hour, utc.minute, utc.second.toDouble())
            val geo = io.github.cosinekitty.astronomy.geoVector(io.github.cosinekitty.astronomy.Body.Saturn, t, io.github.cosinekitty.astronomy.Aberration.Corrected)
            val ecl = io.github.cosinekitty.astronomy.equatorialToEcliptic(geo)
            var lon = ecl.elon - p1Chart.ayanamsa
            while (lon < 0) lon += 360; while (lon >= 360) lon -= 360
            (lon / 30.0).toInt() % 12
        }
        VedicSynastryInterpretationService.getFullSynastryInterpretation(
            p1Chart.moonSignIdx, p2Chart.moonSignIdx,
            p1Chart.nakshatraIdx, p2Chart.nakshatraIdx,
            saturnSign
        )
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            OverallCompatibilityCard(overallScore = result.totalScorePercent)
            FilterChip(
                selected = true,
                onClick = onToggleVedic,
                label = { Text("Vedic", style = MaterialTheme.typography.labelSmall) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFF5C6BC0).copy(alpha = 0.25f),
                    selectedLabelColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    containerColor = Color.Transparent,
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                ),
                border = FilterChipDefaults.filterChipBorder(true, true),
                modifier = Modifier.align(Alignment.TopEnd).padding(12.dp)
            )
        }

        VedicInsightCard(vedicInterpretation)

        NakshatraCompatibilityCard(vedicInterpretation, name1, name2)

        RahuKetuCard(vedicInterpretation)

        SadeSatiCard(vedicInterpretation)

        RelationshipYogasCard(vedicInterpretation)

        result.criteria.forEach { criterion ->
            val color = when (criterion.nature) {
                VedicEventNature.Good -> Color(0xFF4CAF50)
                VedicEventNature.Bad -> Color(0xFFE53935)
                else -> Color(0xFFFFA726)
            }

            val natureIcon = when (criterion.nature) {
                VedicEventNature.Good -> Icons.Default.Check
                VedicEventNature.Bad -> Icons.Default.Close
                else -> Icons.Default.Remove
            }

            val richData = KutaInterpretationData.getInterpretation(criterion.name)?.resolve(name1, name2)
            val cardDesc = criterion.description.replaceFirstChar { it.uppercase() }
            val interpretation = criterion.details.ifBlank { criterion.description }
            val details = buildString {
                if (criterion.person1Info.isNotBlank() && criterion.person2Info.isNotBlank())
                    append("**$name1:** ${criterion.person1Info}  |  **$name2:** ${criterion.person2Info}")
                if (isNotEmpty()) append("\n\n")
                append(interpretation.replaceFirstChar { it.uppercase() })
            }

            KutaCriterionCard(
                criterionName = criterion.name,
                cardDesc = cardDesc,
                details = details,
                color = color,
                natureIcon = natureIcon,
                maxPoints = criterion.maxPoints,
                earnedPoints = criterion.earnedPoints,
                nature = criterion.nature,
                richData = richData
            )
        }

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun ExpandChevron(
    expanded: Boolean,
    cardBgColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(28.dp)
            .background(cardBgColor.copy(alpha = 0.25f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
            contentDescription = if (expanded) "Collapse" else "Expand",
            tint = cardBgColor.copy(alpha = 1f),
            modifier = Modifier.size(18.dp)
        )
    }
}

@Composable
private fun VedicInsightCard(vedic: VedicSynastryInterpretation) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF5C6BC0).copy(alpha = 0.12f)),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Vedic Synastry Insight", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color(0xFF5C6BC0))
            Text(vedic.overallVedicInsight, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f))
        }
    }
}

@Composable
private fun NakshatraCompatibilityCard(vedic: VedicSynastryInterpretation, name1: String, name2: String) {
    val n = vedic.nakshatraCompatibility
    val color = when {
        n.compatibilityScore >= 3 -> Color(0xFF4CAF50)
        n.compatibilityScore >= 1 -> Color(0xFFFFA726)
        else -> Color(0xFFE53935)
    }
    val cardBg = color.copy(alpha = 0.12f)

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            FlowRow(
                modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.Center
            ) {
                Column(Modifier.weight(1f, fill = false)) {
                    Text("Yoni Compatibility", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
                    Text("${n.yoniAnimal1} ($name1) + ${n.yoniAnimal2} ($name2)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("${n.compatibilityScore}/4", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = color)
                    Spacer(Modifier.width(4.dp))
                    ExpandChevron(expanded = expanded, cardBgColor = cardBg)
                }
            }

            Text(n.interpretation, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f))

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (n.strengths.isNotBlank()) {
                        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF4CAF50).copy(alpha = 0.08f)), shape = RoundedCornerShape(12.dp)) {
                            Column(Modifier.padding(12.dp)) {
                                Text("Strengths", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Color(0xFF4CAF50))
                                Text(n.strengths, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                            }
                        }
                    }
                    if (n.challenges.isNotBlank()) {
                        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFE53935).copy(alpha = 0.08f)), shape = RoundedCornerShape(12.dp)) {
                            Column(Modifier.padding(12.dp)) {
                                Text("Challenges", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Color(0xFFE53935))
                                Text(n.challenges, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RahuKetuCard(vedic: VedicSynastryInterpretation) {
    val r = vedic.rahuKetuSynastry
    val hasAxisConnection = r.karmicConnection.contains("RAHU-KETU AXIS")
    val color = if (hasAxisConnection) Color(0xFF9C27B0) else Color(0xFF5C6BC0)
    val cardBg = color.copy(alpha = 0.12f)

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            FlowRow(
                modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.Center
            ) {
                Column(Modifier.weight(1f, fill = false)) {
                    Text("Rahu-Ketu Karmic Connection", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
                    Text("Soul-level karmic bonds", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
                ExpandChevron(expanded = expanded, cardBgColor = cardBg)
            }

            Text(r.karmicConnection, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f))

            AnimatedVisibility(visible = expanded) {
                Text(r.interpretation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
            }
        }
    }
}

@Composable
private fun SadeSatiCard(vedic: VedicSynastryInterpretation) {
    val s = vedic.sadeSatiImpact
    if (!s.person1InSadeSati && !s.person2InSadeSati) return

    val color = Color(0xFFE53935)
    val cardBg = color.copy(alpha = 0.12f)

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            FlowRow(
                modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.Center
            ) {
                Column(Modifier.weight(1f, fill = false)) {
                    Text("Saturn Sade Sati Impact", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
                    val who = buildString {
                        if (s.person1InSadeSati) append("Person 1: ${s.person1Phase}")
                        if (s.person1InSadeSati && s.person2InSadeSati) append(" | ")
                        if (s.person2InSadeSati) append("Person 2: ${s.person2Phase}")
                    }
                    Text(who, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
                ExpandChevron(expanded = expanded, cardBgColor = cardBg)
            }

            Text(s.relationshipImpact, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f))

            AnimatedVisibility(visible = expanded) {
                Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFA726).copy(alpha = 0.1f)), shape = RoundedCornerShape(12.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Advice", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Color(0xFFFFA726))
                        Text(s.advice, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                    }
                }
            }
        }
    }
}

@Composable
private fun RelationshipYogasCard(vedic: VedicSynastryInterpretation) {
    val yogas = vedic.relationshipYogas
    if (yogas.isEmpty()) return

    val color = Color(0xFF10B981)
    val cardBg = color.copy(alpha = 0.12f)

    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            FlowRow(
                modifier = Modifier.fillMaxWidth().clickable { expanded = !expanded },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.Center
            ) {
                Column(Modifier.weight(1f, fill = false)) {
                    Text("Relationship Yogas", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
                    Text("${yogas.size} yoga${if (yogas.size > 1) "s" else ""} detected", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                }
                ExpandChevron(expanded = expanded, cardBgColor = cardBg)
            }

            yogas.take(1).forEach { yoga ->
                YogaItem(yoga)
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    yogas.drop(1).forEach { yoga ->
                        YogaItem(yoga)
                    }
                }
            }
        }
    }
}

@Composable
private fun YogaItem(yoga: com.julesmeister.orbitandchill.service.vedic.VedicRelationshipYogaResult) {
    val strengthColor = when (yoga.strength) {
        "Strong" -> Color(0xFF4CAF50)
        "Moderate" -> Color(0xFFFFA726)
        "Neutral" -> Color(0xFF9E9E9E)
        else -> Color(0xFF9E9E9E)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = strengthColor.copy(alpha = 0.08f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(yoga.yogaName, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = strengthColor, modifier = Modifier.weight(1f))
                Text(yoga.strength, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = strengthColor)
            }
            Text(yoga.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
            Text(yoga.effect, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f))
        }
    }
}

@Composable
private fun KutaCriterionCard(
    criterionName: String,
    cardDesc: String,
    details: String,
    color: Color,
    natureIcon: androidx.compose.ui.graphics.vector.ImageVector,
    maxPoints: Int,
    earnedPoints: Int,
    nature: VedicEventNature,
    richData: KutaInterpretation?
) {
    var expanded by remember { mutableStateOf(false) }
    val cardBg = color.copy(alpha = 0.15f)

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { if (richData != null) expanded = !expanded }
            ) {
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalArrangement = Arrangement.Center
                ) {
                    FlowRow(
                        modifier = Modifier.weight(1f, fill = false),
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(criterionName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = color)
                        if (richData != null) {
                            Spacer(Modifier.width(6.dp))
                            Text(richData.vedicName, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f))
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (maxPoints > 0) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = natureIcon,
                                    contentDescription = nature.label,
                                    tint = color,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(Modifier.width(4.dp))
                                Text("$earnedPoints/$maxPoints", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = color)
                                Spacer(Modifier.width(8.dp))
                            }
                        } else {
                            Icon(
                                imageVector = natureIcon,
                                contentDescription = nature.label,
                                tint = color,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                        }
                        if (richData != null) {
                            ExpandChevron(expanded = expanded, cardBgColor = cardBg)
                        }
                    }
                }

                Spacer(Modifier.height(8.dp))
                Text(cardDesc, style = MaterialTheme.typography.bodyMedium)
            }

            if (details.isNotBlank()) {
                Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.08f)),
                    shape = RoundedCornerShape(12.dp)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(parseMarkdownBold(details), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.9f))
                    }
                }
            }

            if (richData != null) {
                val natureDesc = when (nature) {
                    VedicEventNature.Good -> richData.goodDescription
                    VedicEventNature.Bad -> richData.badDescription
                    else -> richData.neutralDescription
                }
                if (natureDesc.isNotBlank()) {
                    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.06f)),
                        shape = RoundedCornerShape(12.dp)) {
                        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("What this means for you", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = color)
                            Text(natureDesc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f))
                        }
                    }
                }

                if (expanded) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        ExpandableDetailSection(
                            title = "Deep Dive",
                            color = Color(0xFF5C6BC0),
                            content = richData.detailedAnalysis
                        )

                        if (richData.remedies.isNotBlank()) {
                            ExpandableDetailSection(
                                title = "Remedies",
                                color = Color(0xFF10B981),
                                content = richData.remedies
                            )
                        }

                        if (richData.modernRelevance.isNotBlank()) {
                            ExpandableDetailSection(
                                title = "Modern Perspective",
                                color = Color(0xFF9C27B0),
                                content = richData.modernRelevance
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExpandableDetailSection(
    title: String,
    color: Color,
    content: String
) {
    var sectionExpanded by remember { mutableStateOf(false) }
    val cardBg = color.copy(alpha = 0.06f)

    Card(
        Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = cardBg),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(Modifier.fillMaxWidth()) {
            FlowRow(
                Modifier
                    .fillMaxWidth()
                    .clickable { sectionExpanded = !sectionExpanded }
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.Center
            ) {
                Text(title, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = color, modifier = Modifier.weight(1f, fill = false))
                ExpandChevron(expanded = sectionExpanded, cardBgColor = cardBg)
            }

            AnimatedVisibility(visible = sectionExpanded) {
                Column(Modifier.padding(start = 16.dp, end = 16.dp, bottom = 16.dp)) {
                    Text(content, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                }
            }
        }
    }
}
