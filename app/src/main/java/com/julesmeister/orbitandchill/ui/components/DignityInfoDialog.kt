package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.DignityInterpretations
import com.julesmeister.orbitandchill.service.HouseRulershipService
import com.julesmeister.orbitandchill.service.DignityType
import com.julesmeister.orbitandchill.service.ZodiacRulerService
import com.julesmeister.orbitandchill.ui.components.dignity.*
import com.julesmeister.orbitandchill.ui.components.planetdialog.getDegreeInSign
import com.julesmeister.orbitandchill.ui.components.planetdialog.getMinuteInSign
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Dignity Info Dialog - Modular version
 * Shows detailed information about a planet's dignity, sign placement, and house rulerships
 * Now split into smaller components for better maintainability
 */
@Composable
fun DignityInfoDialog(
    planet: PlanetPosition,
    dignity: DignityType?,
    houses: List<HousePosition> = emptyList(),
    sunLongitude: Double? = null,
    onDismiss: () -> Unit
) {
    // Get data
    val rulesHouses = HouseRulershipService.getHousesRuled(planet.name, houses)
    val interpretation = if (dignity != null) {
        DignityInterpretations.getInterpretation(planet.name.lowercase(), dignity)
    } else null

    // Get traits - combine sign traits with house-based celestial point traits
    val signTraits = getQualityTraits(planet.name, planet.sign, dignity)
    val houseTraits = getCelestialPointHouseTraits(planet.name, planet.house)
    val traits = if (houseTraits.isNotEmpty()) {
        // For celestial points, combine both sign and house traits (unique traits only)
        (signTraits + houseTraits).distinct()
    } else {
        // For traditional planets, just use sign traits
        signTraits
    }

    val dignityColor = when (dignity) {
        DignityType.DOMICILE -> AppColors.Dignities.Domicile
        DignityType.EXALTATION -> AppColors.Dignities.Exaltation
        DignityType.DETRIMENT -> AppColors.Dignities.Detriment
        DignityType.FALL -> AppColors.Dignities.Fall
        null -> AppColors.Dignities.NoDignity
    }

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = dignityColor,
        headerColor = dignityColor,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                // Calculate degree and minute
                val degreeInSign = getDegreeInSign(planet.longitude)
                val minuteInSign = getMinuteInSign(planet.longitude)

                // Get zodiac ruler info
                val rulerInfo = ZodiacRulerService.getRulerInfo(planet.sign)

                // Get decan info
                val decanNumber = when (degreeInSign) {
                    in 0..9 -> "1st"
                    in 10..19 -> "2nd"
                    else -> "3rd"
                }

                Text(
                    text = "${planet.name.capitalizedFirst()} in ${planet.sign.capitalizedFirst()}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = closeButtonTint
                )
                Spacer(modifier = Modifier.height(2.dp))

                // Degree position with decan
                Row(
                    horizontalArrangement = Arrangement.spacedBy(OrbitSpace8),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${degreeInSign}° ${minuteInSign}'",
                        style = MaterialTheme.typography.bodyMedium,
                        color = closeButtonTint.copy(alpha = 0.85f),
                        fontWeight = FontWeight.Medium
                    )
                    Surface(
                        shape = RoundedCornerShape(OrbitRadius8),
                        color = closeButtonTint.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = "$decanNumber Decan",
                            style = MaterialTheme.typography.labelSmall,
                            color = closeButtonTint,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = OrbitSpace6, vertical = OrbitSpace2)
                        )
                    }
                }

                // Zodiac ruler info (short)
                if (rulerInfo != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${rulerInfo.symbol} • Ruled by ${rulerInfo.modernRuler ?: rulerInfo.traditionalRuler} • ${rulerInfo.element} • ${rulerInfo.modality}",
                        style = MaterialTheme.typography.bodySmall,
                        color = closeButtonTint.copy(alpha = 0.75f),
                        fontSize = OrbitText11
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))
                if (dignity != null) {
                    Text(
                        text = when (dignity) {
                            DignityType.DOMICILE -> "Domicile (Ruler)"
                            DignityType.EXALTATION -> "Exaltation"
                            DignityType.DETRIMENT -> "Detriment"
                            DignityType.FALL -> "Fall"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = closeButtonTint.copy(alpha = 0.9f)
                    )
                } else {
                    Text(
                        text = "Planet Information",
                        style = MaterialTheme.typography.titleMedium,
                        color = closeButtonTint.copy(alpha = 0.9f)
                    )
                }
            }
            DialogCloseButton(onClose, closeButtonTint)
        },
        content = { visible ->
            // Unified content for all placements
            PlacementContent(
                planet = planet,
                dignity = dignity,
                interpretation = interpretation,
                traits = traits,
                rulesHouses = rulesHouses,
                houses = houses,
                sunLongitude = sunLongitude,
                visible = visible
            )
        }
    )
}
