package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.julesmeister.orbitandchill.service.NatalInsightsService
import com.julesmeister.orbitandchill.ui.components.insights.ElementChip
import com.julesmeister.orbitandchill.ui.components.insights.InsightBubble
import com.julesmeister.orbitandchill.ui.components.insights.InsightSectionHeader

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
    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = OrbitPrimary,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Your Life Story",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = OrbitWhite
                )
                Text(
                    text = personName,
                    style = MaterialTheme.typography.bodyMedium,
                    color = OrbitWhite.copy(alpha = 0.9f)
                )
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        },
        content = { visible ->
            NatalInsightsContent(insights)
        }
    )
}

@Composable
fun ColumnScope.NatalInsightsContent(
    insights: NatalInsightsService.NatalInsights
) {
    var delay = 0L

    // Chart Ruler
    insights.chartRuler?.let { ruler ->
        InsightSectionHeader("Your Life Direction", OrbitInsightLifeDirection, delay)
        delay += 50L
        InsightBubble(
            title = "${ruler.rulerDisplayName} in House ${ruler.rulerHouse}",
            subtitle = "Chart Ruler (${ruler.ascendantSign.replaceFirstChar { it.uppercase() }} Rising)",
            body = ruler.narrative,
            color = OrbitInsightLifeDirection, delay = delay, leftEdge = false
        )
        delay += 50L
        InsightBubble(title = "Life Theme", body = ruler.lifeTheme,
            color = OrbitInsightLifeTheme, delay = delay, leftEdge = true)
        delay += 50L
        InsightBubble(title = "Advice", body = ruler.advice,
            color = OrbitInsightAdvice, delay = delay, leftEdge = false)
        delay += 50L
    }

    // Chiron Wound
    insights.chironWound?.let { chiron ->
        InsightSectionHeader("Your Core Wound", OrbitError, delay)
        delay += 50L
        InsightBubble(
            title = "Chiron in ${chiron.sign.replaceFirstChar { it.uppercase() }}, House ${chiron.house}",
            subtitle = "The Wounded Healer",
            body = chiron.woundSummary,
            color = OrbitError, delay = delay, leftEdge = false
        )
        delay += 50L
    }

    // Parental Wounds
    if (insights.parentalWounds.isNotEmpty()) {
        InsightSectionHeader("Parental Patterns", OrbitInsightParental, delay)
        delay += 50L
        insights.parentalWounds.forEach { wound ->
            InsightBubble(
                title = wound.interpretation.title,
                subtitle = "${wound.planet1} ${wound.aspect} ${wound.planet2}",
                body = wound.interpretation.wound,
                color = OrbitInsightParental, delay = delay, leftEdge = false
            )
            delay += 50L
            InsightBubble(title = "Pattern", body = wound.interpretation.pattern,
                color = OrbitInsightPattern, delay = delay, leftEdge = true)
            delay += 50L
            InsightBubble(title = "Healing Path", body = wound.interpretation.healing,
                color = OrbitInsightHealing, delay = delay, leftEdge = false)
            delay += 50L
        }
    }

    // North Node Purpose
    insights.nodePurpose?.let { node ->
        InsightSectionHeader("Your Soul's Purpose", OrbitPrimary, delay)
        delay += 50L
        val body = "FROM PAST LIVES: ${node.fromPastLives}\n\nSOUL'S WORK: ${node.soulWork}\n\nTHE GIFT: ${node.theGift}\n\nTHE TRAP: ${node.theTrap}\n\nYOUR PATH: ${node.yourPath}"
        InsightBubble(
            title = "North Node in ${node.northNodeSign.replaceFirstChar { it.uppercase() }}, House ${node.northNodeHouse}",
            subtitle = "South Node in ${node.southNodeSign.replaceFirstChar { it.uppercase() }}, House ${node.southNodeHouse}",
            body = body,
            color = OrbitPrimary, delay = delay, leftEdge = false
        )
        delay += 50L
    }

    // Stelliums
    if (insights.stelliums.isNotEmpty()) {
        InsightSectionHeader("Energy Concentrations", OrbitInsightStellium, delay)
        delay += 50L
        insights.stelliums.forEachIndexed { index, stellium ->
            InsightBubble(
                title = "${stellium.location} Stellium",
                subtitle = stellium.planets.joinToString(", "),
                body = stellium.narrative,
                color = OrbitInsightStellium, delay = delay, leftEdge = index % 2 == 1
            )
            delay += 50L
        }
    }

    // Element Balance
    val elem = insights.elementBalance
    InsightSectionHeader("Elemental Nature", OrbitInsightElement, delay)
    delay += 50L
    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = OrbitInsightElement, delay = delay, straightEdgeOnLeft = false
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace8)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                ElementChip("Fire", elem.fire, OrbitError)
                ElementChip("Earth", elem.earth, OrbitInsightHealing)
                ElementChip("Air", elem.air, OrbitInsightElement)
                ElementChip("Water", elem.water, OrbitPrimary)
            }
            Text(elem.narrative, style = MaterialTheme.typography.bodyMedium, color = OrbitWhite)
        }
    }
    delay += 50L

    // Modality Balance
    val mod = insights.modalityBalance
    AnimatedBubble(
        modifier = Modifier.fillMaxWidth(),
        color = OrbitInsightElementDeep, delay = delay, straightEdgeOnLeft = true
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace8)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                ElementChip("Cardinal", mod.cardinal, OrbitInsightParental)
                ElementChip("Fixed", mod.fixed, OrbitInsightLifeDirection)
                ElementChip("Mutable", mod.mutable, OrbitInsightHealing)
            }
            Text(mod.narrative, style = MaterialTheme.typography.bodyMedium, color = OrbitWhite)
        }
    }
    delay += 50L

    // Unaspected Planets
    if (insights.unaspectedPlanets.isNotEmpty()) {
        InsightBubble(
            title = "Unaspected Planets",
            subtitle = insights.unaspectedPlanets.joinToString(", "),
            body = "These planets operate in raw, unfiltered form — their energy isn't moderated by connections to other planets. You may express them in extreme, all-or-nothing ways that surprise even yourself.",
            color = OrbitInsightMuted, delay = delay, leftEdge = false
        )
    }
}
