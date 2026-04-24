package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.AstroLineType
import com.julesmeister.orbitandchill.data.EnergyLevel
import com.julesmeister.orbitandchill.data.PlanetColors

/**
 * Planetary Influence Badge - M3 Tonal Style
 * Shows which planetary line influences this location
 */
@Composable
internal fun PlanetaryBadge(
    planet: String,
    lineType: AstroLineType,
    isPositive: Boolean
) {
    val planetColor = PlanetColors.getColor(planet)
    val backgroundColor = if (isPositive) {
        planetColor.copy(alpha = 0.12f)
    } else {
        MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.6f)
    }
    val textColor = if (isPositive) planetColor else MaterialTheme.colorScheme.error
    
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Small color dot
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(planetColor)
        )
        Text(
            text = "$planet ${lineType.name}",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = textColor,
            fontSize = 10.sp
        )
    }
}

/**
 * Paran Badge - M3 Tonal Style
 * Shows number of planetary crossings at this location
 */
@Composable
internal fun ParanBadge(count: Int) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(Color(0xFFFFD700).copy(alpha = 0.15f))
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            modifier = Modifier.size(10.dp),
            tint = Color(0xFFB8860B)
        )
        Text(
            text = "$count crossing${if (count == 1) "" else "s"}",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = Color(0xFFB8860B),
            fontSize = 10.sp
        )
    }
}

/**
 * Rank Badge - Gold/Silver/Bronze medals for top 3
 */
@Composable
internal fun RankBadge(rank: Int) {
    val backgroundColor = when (rank) {
        1 -> Color(0xFFFFD700) // Gold
        2 -> Color(0xFFC0C0C0) // Silver
        3 -> Color(0xFFCD7F32) // Bronze
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    
    val textColor = when (rank) {
        1, 2, 3 -> Color.Black
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(CircleShape)
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "#$rank",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = textColor
        )
    }
}

/**
 * Energy Bar - Visual representation of planetary energy level
 */
@Composable
internal fun EnergyBar(
    energy: Double,
    modifier: Modifier = Modifier
) {
    val energyLevel = EnergyLevel.fromEnergy(energy)
    val animatedProgress by animateFloatAsState(
        targetValue = (energy / 100.0).toFloat().coerceIn(0f, 1f),
        animationSpec = tween(800),
        label = "energy"
    )
    
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Label row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = energyLevel.label,
                style = MaterialTheme.typography.labelSmall,
                color = energyLevel.color,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = "${energy.toInt()}/100",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        
        // Bar background
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
        ) {
            // Animated fill
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(animatedProgress)
                    .clip(RoundedCornerShape(4.dp))
                    .background(energyLevel.color)
            )
        }
    }
}
