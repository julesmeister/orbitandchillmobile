package com.julesmeister.orbitandchill.ui.components.humandesign

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.ui.components.OrbitSurfaceBg

/** Accent used for each bodygraph view tab. */
fun BodygraphView.accent(): Color = when (this) {
    BodygraphView.FULL -> Color(0xFF0F766E)       // teal-700
    BodygraphView.DESIGN -> DESIGN_GATE_COLOR
    BodygraphView.PERSONALITY -> PERSONALITY_GATE_COLOR
    BodygraphView.LARGE -> Color(0xFFB45309)      // amber-700
}

/** Flat, borderless segmented tabs: a soft track with a solid pill for the selection. */
@Composable
fun BodygraphViewTabs(
    selected: BodygraphView,
    onSelect: (BodygraphView) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(50))
            .background(OrbitSurfaceBg)
            .padding(4.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        BodygraphView.entries.forEach { view ->
            val isSelected = view == selected
            val fill by animateColorAsState(
                if (isSelected) view.accent() else Color.Transparent, label = "tabFill"
            )
            val text by animateColorAsState(
                if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                label = "tabText"
            )
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(50))
                    .background(fill)
                    .clickable(role = Role.Tab) { onSelect(view) }
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = view.label,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                    color = text,
                    maxLines = 1
                )
            }
        }
    }
}
