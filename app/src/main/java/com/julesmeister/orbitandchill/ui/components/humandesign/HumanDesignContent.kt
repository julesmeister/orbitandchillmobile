package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.humandesign.GateInterpretations
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignChart
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignInterpretations
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.insights.ElementChip
import com.julesmeister.orbitandchill.ui.components.insights.InsightBubble
import com.julesmeister.orbitandchill.ui.components.insights.InsightSectionHeader

/**
 * Human Design Content — tablet uses masonry two-column grid for interpretations.
 */
@Composable
fun ColumnScope.HumanDesignContent(chart: HumanDesignChart) {
    var showDesign by remember { mutableStateOf(true) }
    var showPersonality by remember { mutableStateOf(true) }
    var showBodygraph by remember { mutableStateOf(true) }
    val screenWidthDp = LocalConfiguration.current.screenWidthDp
    val isTablet = screenWidthDp >= 600

    // ── Toggle buttons ───────────────────────────────────────────────
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        FilterChip(selected = showDesign, onClick = { showDesign = !showDesign },
            label = { Text("Design", fontSize = MaterialTheme.typography.labelSmall.fontSize) },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = DESIGN_GATE_COLOR, selectedLabelColor = Color.White))
        FilterChip(selected = showBodygraph, onClick = { showBodygraph = !showBodygraph },
            label = { Text("Bodygraph", fontSize = MaterialTheme.typography.labelSmall.fontSize) },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer))
        FilterChip(selected = showPersonality, onClick = { showPersonality = !showPersonality },
            label = { Text("Personality", fontSize = MaterialTheme.typography.labelSmall.fontSize) },
            colors = FilterChipDefaults.filterChipColors(
                selectedContainerColor = Color(0xFF4A4A5A), selectedLabelColor = Color.White))
    }
    Spacer(modifier = Modifier.height(4.dp))

    // ── Bodygraph ────────────────────────────────────────────────────
    if (showBodygraph || showDesign || showPersonality) {
        BodygraphWithPlanetTables(
            designGates = chart.designGates, personalityGates = chart.personalityGates,
            showDesign = showDesign, showPersonality = showPersonality
        ) { if (showBodygraph) BodygraphCanvas(chart = chart) }
    }
    Spacer(modifier = Modifier.height(8.dp))

    // ── Interpretation bubbles — masonry on tablet, single column on phone ──
    if (isTablet) {
        TabletMasonryGrid(chart)
    } else {
        PhoneInterpretations(chart)
    }
}

/** Tablet: two-column masonry grid for interpretation cards */
@Composable
private fun ColumnScope.TabletMasonryGrid(chart: HumanDesignChart) {
    val items = remember(chart) { buildInterpretationItems(chart) }
    // Split into two columns, alternating items for balanced height
    val leftItems = items.filterIndexed { i, _ -> i % 2 == 0 }
    val rightItems = items.filterIndexed { i, _ -> i % 2 == 1 }

    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            leftItems.forEachIndexed { i, item -> InterpretationCard(item, i * 50L) }
        }
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            rightItems.forEachIndexed { i, item -> InterpretationCard(item, i * 50L + 25L) }
        }
    }
}

/** Phone: single column */
@Composable
private fun ColumnScope.PhoneInterpretations(chart: HumanDesignChart) {
    val items = remember(chart) { buildInterpretationItems(chart) }
    var delay = 0L
    items.forEachIndexed { i, item ->
        if (item.isHeader) {
            InsightSectionHeader(item.title, item.color, delay)
        } else {
            InsightBubble(title = item.title, subtitle = item.subtitle, body = item.body,
                color = item.color, delay = delay, leftEdge = i % 2 == 1)
        }
        delay += 50L
    }
}

@Composable
private fun InterpretationCard(item: InterpItem, delay: Long) {
    if (item.isHeader) {
        InsightSectionHeader(item.title, item.color, delay)
    } else {
        InsightBubble(title = item.title, subtitle = item.subtitle, body = item.body,
            color = item.color, delay = delay, leftEdge = false)
    }
}

// ── Data model for interpretation items ──────────────────────────────────

private data class InterpItem(
    val title: String,
    val subtitle: String? = null,
    val body: String = "",
    val color: Color,
    val isHeader: Boolean = false
)

private fun buildInterpretationItems(chart: HumanDesignChart): List<InterpItem> {
    val items = mutableListOf<InterpItem>()
    val typeInterp = HumanDesignInterpretations.getTypeInterpretation(chart.type)

    // Type
    items += InterpItem("Your Type: ${chart.type.displayName}", color = Color(0xFF8B5CF6), isHeader = true)
    items += InterpItem(chart.type.displayName, "Strategy: ${chart.strategy}", typeInterp.description, Color(0xFF8B5CF6))
    items += InterpItem("Strengths", body = typeInterp.strengths, color = Color(0xFF7C3AED))
    items += InterpItem("Challenges", body = typeInterp.challenges, color = Color(0xFF6D28D9))
    items += InterpItem("Living Your Design", body = typeInterp.lifeAdvice, color = Color(0xFF5B21B6))
    items += InterpItem("Signature & Not-Self", body = "When aligned: ${chart.signature}. When misaligned: ${chart.notSelfTheme}.", color = Color(0xFF0EA5E9))

    // Authority
    items += InterpItem("Your Authority", color = Color(0xFFEC4899), isHeader = true)
    items += InterpItem(chart.authority.displayName, "How you make correct decisions",
        HumanDesignInterpretations.getAuthorityInterpretation(chart.authority), Color(0xFFEC4899))

    // Profile
    items += InterpItem("Profile ${chart.profile}", color = Color(0xFFF59E0B), isHeader = true)
    items += InterpItem("Profile ${chart.profile}", "Your life theme",
        HumanDesignInterpretations.getProfileInterpretation(chart.profile), Color(0xFFF59E0B))

    // Definition
    items += InterpItem(chart.definition, "${chart.definedCenters.size} of 9 centers defined",
        definitionBody(chart.definition), Color(0xFF0891B2))

    // Channels
    if (chart.definedChannels.isNotEmpty()) {
        items += InterpItem("Defined Channels (${chart.definedChannels.size})", color = Color(0xFF10B981), isHeader = true)
        chart.definedChannels.forEach { dc ->
            items += InterpItem("Channel of ${dc.channel.name}",
                "Gate ${dc.channel.gate1} — Gate ${dc.channel.gate2}",
                getChannelDescription(dc.channel), Color(0xFF10B981))
        }
    }

    // Centers
    items += InterpItem("Defined Centers", color = Color(0xFF6366F1), isHeader = true)
    chart.definedCenters.forEach { center ->
        val interp = HumanDesignInterpretations.getCenterInterpretation(center)
        items += InterpItem(center.displayName, "Defined — consistent energy", interp.defined, Color(0xFF6366F1))
    }
    if (chart.undefinedCenters.isNotEmpty()) {
        items += InterpItem("Open Centers", color = Color(0xFF64748B), isHeader = true)
        chart.undefinedCenters.forEach { center ->
            val interp = HumanDesignInterpretations.getCenterInterpretation(center)
            items += InterpItem(center.displayName, "Open — wisdom potential", interp.undefined, Color(0xFF64748B))
        }
    }

    // Planetary Imprint
    items += InterpItem("Your Planetary Imprint", color = Color(0xFF8B5CF6), isHeader = true)
    items += InterpItem("How to read this",
        subtitle = "Each planet activates a Gate — a specific theme in your life",
        body = "Personality gates (conscious) come from your birth moment — traits you recognize in yourself. " +
            "Design gates (unconscious) come from ~88 days before birth — what others see in you. " +
            "When two gates complete a Channel, that energy is always active in your life.",
        color = Color(0xFF64748B))

    data class PlanetMeta(val name: String, val meaning: String, val color: Color)
    val planetLabels = linkedMapOf(
        "sun" to PlanetMeta("Sun", "Your core identity and life force", Color(0xFFD97706)),
        "earth" to PlanetMeta("Earth", "Your grounding and physical purpose", Color(0xFF059669)),
        "northnode" to PlanetMeta("North Node", "Your life direction and destiny", Color(0xFF7C3AED)),
        "southnode" to PlanetMeta("South Node", "Your past patterns and comfort zone", Color(0xFF6D28D9)),
        "moon" to PlanetMeta("Moon", "What drives you emotionally", Color(0xFF6366F1)),
        "mercury" to PlanetMeta("Mercury", "How you think and communicate", Color(0xFF0891B2)),
        "venus" to PlanetMeta("Venus", "Your values and what you love", Color(0xFFDB2777)),
        "mars" to PlanetMeta("Mars", "Your energy and how you take action", Color(0xFFDC2626)),
        "jupiter" to PlanetMeta("Jupiter", "Where you grow and find abundance", Color(0xFF2563EB)),
        "saturn" to PlanetMeta("Saturn", "Your discipline and life lessons", Color(0xFF4B5563)),
        "uranus" to PlanetMeta("Uranus", "Where you break from convention", Color(0xFF0EA5E9)),
        "neptune" to PlanetMeta("Neptune", "Your spiritual and imaginative gifts", Color(0xFF8B5CF6)),
        "pluto" to PlanetMeta("Pluto", "Where you transform deeply", Color(0xFF991B1B)))
    val pMap = chart.personalityGates.associateBy { it.planet }
    val dMap = chart.designGates.associateBy { it.planet }
    planetLabels.forEach { (key, meta) ->
        val p = pMap[key]; val d = dMap[key]
        if (p != null || d != null) {
            val body = buildString {
                if (p != null) {
                    val gi = GateInterpretations.getGateInfo(p.gate)
                    append("Conscious: Gate ${p.gate} — ${gi.name}\n")
                    append(gi.theme)
                    append("\n\n${gi.advice}")
                }
                if (p != null && d != null) append("\n\n---\n\n")
                if (d != null) {
                    val gi = GateInterpretations.getGateInfo(d.gate)
                    append("Unconscious: Gate ${d.gate} — ${gi.name}\n")
                    append(gi.theme)
                    append("\n\n${gi.advice}")
                }
            }
            items += InterpItem(meta.name, meta.meaning, body, meta.color)
        }
    }
    return items
}

private fun definitionBody(def: String) = when (def) {
    "Single Definition" -> "All your defined centers are connected in one continuous flow. You process information and energy quickly within yourself."
    "Split Definition" -> "Your defined centers form two separate groups. You naturally seek out people who bridge the gap between your two areas of definition."
    "Triple Split Definition" -> "Your definition forms three separate areas. You need time and multiple connections to bring all parts of yourself together."
    "Quadruple Split Definition" -> "Your four areas of definition make you complex. Major decisions require patience as each part of you weighs in separately."
    else -> "With no definition, you are a pure mirror of your environment. Every center is open, making you extraordinarily sensitive."
}
