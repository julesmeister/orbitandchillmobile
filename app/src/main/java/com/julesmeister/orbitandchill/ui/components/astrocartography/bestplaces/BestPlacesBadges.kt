package com.julesmeister.orbitandchill.ui.components.astrocartography.bestplaces

import com.julesmeister.orbitandchill.ui.components.OrbitAlphaSubtle
import com.julesmeister.orbitandchill.ui.components.OrbitPrimarySoftBg
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
    val paranAccent = Color(0xFF9A6A16)
    val paranContainer = Color(0xFFF1E3C2)

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(paranContainer)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            modifier = Modifier.size(10.dp),
            tint = paranAccent
        )
        Text(
            text = "$count crossing${if (count == 1) "" else "s"}",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = paranAccent,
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
        1 -> Color(0xFFD8A83E)
        2 -> Color(0xFFC0C0C0) // Silver
        3 -> Color(0xFFCD7F32) // Bronze
        else -> OrbitPrimarySoftBg
    }
    
    val textColor = when (rank) {
        1 -> Color(0xFF3D2A0C)
        2 -> Color(0xFF2B2B2B) // near-black on silver (7.8:1; was 2.7:1)
        3 -> Color(0xFF3B1E08) // dark brown on bronze (4.9:1; was 2.3:1)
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
 * Planet Badge with line type and distance
 * Shows: Planet + LineType at Distance
 */
@Composable
internal fun PlanetBadge(
    planet: String,
    lineType: AstroLineType,
    distanceKm: Double,
    isCompact: Boolean = false
) {
    val planetColor = PlanetColors.getColor(planet)
    val distanceText = when {
        distanceKm < 100 -> "${distanceKm.toInt()}km"
        distanceKm < 1000 -> "${(distanceKm / 10).toInt() * 10}km"
        else -> "${(distanceKm / 100).toInt() * 100}km"
    }
    
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(if (isCompact) 4.dp else 6.dp))
            .background(planetColor.copy(alpha = 0.15f))
            .padding(horizontal = if (isCompact) 4.dp else 6.dp, vertical = if (isCompact) 2.dp else 3.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        // Small color dot
        Box(
            modifier = Modifier
                .size(if (isCompact) 4.dp else 5.dp)
                .clip(CircleShape)
                .background(planetColor)
        )
        Text(
            text = if (isCompact) "${lineType.name}·$distanceText" else "$planet ${lineType.name}·$distanceText",
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Medium,
            color = planetColor,
            fontSize = if (isCompact) 8.sp else 9.sp
        )
    }
}

/**
 * Energy Bar - Minimal segmented bar for top-right placement
 * Shows energy level as 10 colored segments
 */
@Composable
internal fun EnergyBar(
    energy: Double,
    modifier: Modifier = Modifier,
    isCompact: Boolean = true
) {
    val energyLevel = EnergyLevel.fromEnergy(energy)
    val filledSegments = ((energy / 100.0) * 10).toInt().coerceIn(0, 10)
    
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        // Label
        Text(
            text = energyLevel.label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            fontSize = if (isCompact) 8.sp else 9.sp,
            color = energyLevel.color
        )
        
        // Segmented bar - 10 segments
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            repeat(10) { index ->
                Surface(
                    shape = RoundedCornerShape(2.dp),
                    color = if (index < filledSegments) energyLevel.color else energyLevel.color.copy(alpha = OrbitAlphaSubtle),
                    modifier = Modifier
                        .width(if (isCompact) 5.dp else 6.dp)
                        .height(if (isCompact) 8.dp else 10.dp)
                ) {
                    Box(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}
