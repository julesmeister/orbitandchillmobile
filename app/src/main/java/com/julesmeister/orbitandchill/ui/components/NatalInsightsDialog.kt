package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.service.NatalInsightsService
import com.julesmeister.orbitandchill.ui.components.insights.ElementChip
import com.julesmeister.orbitandchill.ui.components.insights.InsightBubble
import com.julesmeister.orbitandchill.ui.components.insights.InsightSectionHeader
import com.julesmeister.orbitandchill.ui.components.insights.InsightsHeader

/**
 * Natal Insights Dialog — "Your Life Story"
 *
 * Shows narrative-style astrological insights:
 * chart ruler, parental wounds, stelliums, element balance,
 * Chiron wound, and North Node purpose.
 */
@Composable
fun NatalInsightsDialog(
    insights: NatalInsightsService.NatalInsights,
    personName: String,
    onDismiss: () -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    fun dismissWithAnimation() { visible = false }
    LaunchedEffect(visible) {
        if (!visible) {
            kotlinx.coroutines.delay(300)
            onDismiss()
        }
    }

    Dialog(
        onDismissRequest = { dismissWithAnimation() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.9f)
        ) {
            DialogBlurredBackground(color = Color(0xFF6366F1))

            Column(modifier = Modifier.fillMaxSize()) {
                InsightsHeader(personName) { dismissWithAnimation() }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    var delay = 0L

                    // Chart Ruler
                    insights.chartRuler?.let { ruler ->
                        InsightSectionHeader("Your Life Direction", Color(0xFF8B5CF6), delay)
                        delay += 50L
                        InsightBubble(
                            title = "${ruler.rulerDisplayName} in House ${ruler.rulerHouse}",
                            subtitle = "Chart Ruler (${ruler.ascendantSign.replaceFirstChar { it.uppercase() }} Rising)",
                            body = ruler.narrative,
                            color = Color(0xFF8B5CF6), delay = delay, leftEdge = false
                        )
                        delay += 50L
                        InsightBubble(title = "Life Theme", body = ruler.lifeTheme,
                            color = Color(0xFF7C3AED), delay = delay, leftEdge = true)
                        delay += 50L
                        InsightBubble(title = "Advice", body = ruler.advice,
                            color = Color(0xFF6D28D9), delay = delay, leftEdge = false)
                        delay += 50L
                    }

                    // Chiron Wound
                    insights.chironWound?.let { chiron ->
                        InsightSectionHeader("Your Core Wound", Color(0xFFEF4444), delay)
                        delay += 50L
                        InsightBubble(
                            title = "Chiron in ${chiron.sign.replaceFirstChar { it.uppercase() }}, House ${chiron.house}",
                            subtitle = "The Wounded Healer",
                            body = chiron.woundSummary,
                            color = Color(0xFFEF4444), delay = delay, leftEdge = false
                        )
                        delay += 50L
                    }

                    // Parental Wounds
                    if (insights.parentalWounds.isNotEmpty()) {
                        InsightSectionHeader("Parental Patterns", Color(0xFFF59E0B), delay)
                        delay += 50L
                        insights.parentalWounds.forEach { wound ->
                            InsightBubble(
                                title = wound.interpretation.title,
                                subtitle = "${wound.planet1} ${wound.aspect} ${wound.planet2}",
                                body = wound.interpretation.wound,
                                color = Color(0xFFF59E0B), delay = delay, leftEdge = false
                            )
                            delay += 50L
                            InsightBubble(title = "Pattern", body = wound.interpretation.pattern,
                                color = Color(0xFFD97706), delay = delay, leftEdge = true)
                            delay += 50L
                            InsightBubble(title = "Healing Path", body = wound.interpretation.healing,
                                color = Color(0xFF10B981), delay = delay, leftEdge = false)
                            delay += 50L
                        }
                    }

                    // North Node Purpose
                    insights.nodePurpose?.let { node ->
                        InsightSectionHeader("Your Soul's Purpose", Color(0xFF6366F1), delay)
                        delay += 50L
                        InsightBubble(
                            title = "North Node in ${node.northNodeSign.replaceFirstChar { it.uppercase() }}, House ${node.northNodeHouse}",
                            subtitle = "South Node in ${node.southNodeSign.replaceFirstChar { it.uppercase() }}, House ${node.southNodeHouse}",
                            body = node.purposeSummary,
                            color = Color(0xFF6366F1), delay = delay, leftEdge = false
                        )
                        delay += 50L
                    }

                    // Stelliums
                    if (insights.stelliums.isNotEmpty()) {
                        InsightSectionHeader("Energy Concentrations", Color(0xFFEC4899), delay)
                        delay += 50L
                        insights.stelliums.forEachIndexed { index, stellium ->
                            InsightBubble(
                                title = "${stellium.location} Stellium",
                                subtitle = stellium.planets.joinToString(", "),
                                body = stellium.narrative,
                                color = Color(0xFFEC4899), delay = delay, leftEdge = index % 2 == 1
                            )
                            delay += 50L
                        }
                    }

                    // Element Balance
                    val elem = insights.elementBalance
                    InsightSectionHeader("Elemental Nature", Color(0xFF0EA5E9), delay)
                    delay += 50L
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFF0EA5E9), delay = delay, straightEdgeOnLeft = false
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                                ElementChip("Fire", elem.fire, Color(0xFFEF4444))
                                ElementChip("Earth", elem.earth, Color(0xFF10B981))
                                ElementChip("Air", elem.air, Color(0xFF0EA5E9))
                                ElementChip("Water", elem.water, Color(0xFF6366F1))
                            }
                            Text(elem.narrative, style = MaterialTheme.typography.bodyMedium, color = Color.White)
                        }
                    }
                    delay += 50L

                    // Modality Balance
                    val mod = insights.modalityBalance
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFF0891B2), delay = delay, straightEdgeOnLeft = true
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                                ElementChip("Cardinal", mod.cardinal, Color(0xFFF59E0B))
                                ElementChip("Fixed", mod.fixed, Color(0xFF8B5CF6))
                                ElementChip("Mutable", mod.mutable, Color(0xFF10B981))
                            }
                            Text(mod.narrative, style = MaterialTheme.typography.bodyMedium, color = Color.White)
                        }
                    }
                    delay += 50L

                    // Unaspected Planets
                    if (insights.unaspectedPlanets.isNotEmpty()) {
                        InsightBubble(
                            title = "Unaspected Planets",
                            subtitle = insights.unaspectedPlanets.joinToString(", "),
                            body = "These planets operate in raw, unfiltered form — their energy isn't moderated by connections to other planets. You may express them in extreme, all-or-nothing ways that surprise even yourself.",
                            color = Color(0xFF64748B), delay = delay, leftEdge = false
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}
