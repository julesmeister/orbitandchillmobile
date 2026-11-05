package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Accent palette + tinted containers modelled on the Solar Return tab:
 * white section cards with a colored hanging label, and inner items tinted by their own data color.
 * Give each section on a screen a different accent so cards don't all look the same.
 */
object OrbitAccent {
    val Indigo = OrbitPrimary
    val Pink = Color(0xFFEC407A)
    val Amber = OrbitInsightParental
    val Emerald = OrbitInsightHealing
    val Violet = OrbitInsightLifeDirection
    val Sky = OrbitInsightElement
    val Teal = Color(0xFF14B8A6)
    val Orange = Color(0xFFF97316)
    val Positive = Color(0xFF22C55E)
    val Negative = OrbitError
}

const val OrbitAlphaItemFill = 0.08f
const val OrbitAlphaItemFillActive = 0.16f
const val OrbitAlphaItemCircle = 0.20f

@Composable
fun AccentSectionCard(
    label: String,
    accent: Color,
    modifier: Modifier = Modifier,
    spacing: Dp = 10.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    HangingLabelCard(
        label = label,
        containerColor = OrbitWhite,
        modifier = modifier,
        labelColor = accent,
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(spacing), content = content)
    }
}

@Composable
fun TintedItem(
    tint: Color,
    modifier: Modifier = Modifier,
    active: Boolean = false,
    spacing: Dp = 6.dp,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        color = tint.copy(alpha = if (active) OrbitAlphaItemFillActive else OrbitAlphaItemFill),
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(spacing),
            content = content,
        )
    }
}

@Composable
fun TintedCircle(
    tint: Color,
    size: Dp = 32.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    Surface(
        shape = CircleShape,
        color = tint.copy(alpha = OrbitAlphaItemCircle),
        modifier = Modifier.size(size),
    ) {
        Box(contentAlignment = Alignment.Center, content = content)
    }
}

@Composable
fun TintedCircleText(text: String, tint: Color, size: Dp = 32.dp) {
    TintedCircle(tint, size) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = tint,
        )
    }
}

@Composable
fun TintedChip(text: String, tint: Color, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(6.dp),
        color = tint.copy(alpha = OrbitAlphaTint),
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = tint,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
        )
    }
}
