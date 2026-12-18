package com.julesmeister.orbitandchill.ui.components.chart

import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.selection.selectable
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val TAB_LABELS = listOf("Qualities", "Houses", "Aspects", "Transits", "Profections", "Solar Return", "Life Story", "Career", "Love", "Matrix", "Human Design", "Astrocartography", "Bazi", "Qimen", "Vedic Life")

private val TabUnselectedBg = Color(0xFF5C6BC0).copy(alpha = 0.12f)

/**
 * Pill-shaped scrollable tab selector for chart tabs.
 * Animated color transitions on selection, horizontally scrollable for overflow.
 */
@Composable
fun ChartTabSelector(
    selectedTabIndex: Int,
    onTabSelected: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TAB_LABELS.forEachIndexed { index, label ->
            val selected = selectedTabIndex == index
            val bgColor by animateColorAsState(
                targetValue = if (selected)
                    MaterialTheme.colorScheme.primaryContainer
                else
                    TabUnselectedBg,
                animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                label = "tabBg"
            )
            val textColor by animateColorAsState(
                targetValue = if (selected)
                    MaterialTheme.colorScheme.onPrimaryContainer
                else
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                label = "tabText"
            )

            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(bgColor)
                    .selectable(
                        selected = selected,
                        onClick = { onTabSelected(index) },
                        role = Role.Tab,
                        indication = null,
                        interactionSource = remember { MutableInteractionSource() }
                    )
                    .padding(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = textColor
                )
            }
        }
    }
}
