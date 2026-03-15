package com.julesmeister.orbitandchill.ui.screens.synastry.composite

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.CompositeInterpretationService
import com.julesmeister.orbitandchill.ui.components.AnimatedBubble
import com.julesmeister.orbitandchill.ui.components.AppColors
import com.julesmeister.orbitandchill.ui.components.BaseAnimatedDialog
import com.julesmeister.orbitandchill.ui.components.DialogCloseButton
import com.julesmeister.orbitandchill.ui.components.qualities.formatDegree
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

/**
 * Dialog showing composite planet quality interpretation with bubble format
 * Focuses on what this placement means for the relationship itself
 */
@Composable
fun CompositePlanetQualityDialog(
    planet: PlanetPosition,
    person1Name: String,
    person2Name: String,
    houses: List<HousePosition>,
    onDismiss: () -> Unit
) {
    val signInterpretation = CompositeInterpretationService.getCompositePlanetSignInterpretation(
        planet = planet.name,
        sign = planet.sign
    )

    val houseInterpretation = CompositeInterpretationService.getCompositeSignHouseInterpretation(
        sign = planet.sign,
        house = planet.house
    )

    val compositeColor = Color(0xFF9333EA)

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = compositeColor,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Composite ${planet.name.capitalizedFirst()}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${planet.sign.capitalizedFirst()} • House ${planet.house}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "$person1Name + $person2Name",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.75f),
                    fontSize = 11.sp
                )
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        },
        content = { visible ->
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = AppColors.Bubbles.PalePurple,
                delay = 100,
                straightEdgeOnLeft = false,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "💜 In the Relationship",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = compositeColor.copy(alpha = 0.7f)
                    )
                    Text(
                        text = signInterpretation,
                        style = MaterialTheme.typography.bodyLarge,
                        color = AppColors.ZodiacText,
                        lineHeight = 24.sp
                    )
                }
            }

            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = AppColors.Bubbles.LightYellow,
                delay = 150,
                straightEdgeOnLeft = true,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "🏠 Life Area Focus",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = compositeColor.copy(alpha = 0.7f)
                    )
                    Text(
                        text = houseInterpretation,
                        style = MaterialTheme.typography.bodyLarge,
                        color = AppColors.ZodiacText,
                        lineHeight = 24.sp
                    )
                }
            }
        }
    )
}

/**
 * Dialog for composite house cusp with bubble format
 */
@Composable
fun CompositeHouseCuspDialog(
    house: HousePosition,
    person1Name: String,
    person2Name: String,
    onDismiss: () -> Unit
) {
    val interpretation = CompositeInterpretationService.getCompositeSignHouseInterpretation(
        sign = house.sign,
        house = house.number
    )

    val houseColor = Color(0xFFEC4899)

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = houseColor,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Composite House ${house.number}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${house.sign.capitalizedFirst()} ${formatDegree(house.cusp)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "$person1Name + $person2Name",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.75f),
                    fontSize = 11.sp
                )
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        },
        content = { visible ->
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = AppColors.Bubbles.LightPink,
                delay = 100,
                straightEdgeOnLeft = false,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "🌟 Relationship Focus",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = houseColor.copy(alpha = 0.7f)
                    )
                    Text(
                        text = interpretation,
                        style = MaterialTheme.typography.bodyLarge,
                        color = AppColors.ZodiacText,
                        lineHeight = 24.sp
                    )
                }
            }
        }
    )
}

/**
 * Dialog for composite angular points (ASC, IC, DSC, MC) with bubble format
 */
@Composable
fun CompositeAnglePointDialog(
    point: PlanetPosition,
    person1Name: String,
    person2Name: String,
    onDismiss: () -> Unit
) {
    val angleColor = when (point.name.uppercase()) {
        "AC", "ASCENDANT" -> Color(0xFF1565C0)
        "IC" -> Color(0xFFE65100)
        "MC" -> Color(0xFF2E7D32)
        "DC" -> Color(0xFFC2185B)
        else -> Color(0xFF6B21A8)
    }

    val title = when (point.name.uppercase()) {
        "AC", "ASCENDANT" -> "Composite Ascendant"
        "IC" -> "Composite IC"
        "MC" -> "Composite MC"
        "DC" -> "Composite DC"
        else -> "Composite ${point.name}"
    }

    val interpretationTitle = when (point.name.uppercase()) {
        "AC", "ASCENDANT" -> "✨ How the Relationship Appears"
        "IC" -> "🏠 The Relationship's Foundation"
        "DC" -> "💑 How the Relationship Relates"
        "MC" -> "🎯 The Relationship's Purpose"
        else -> "Relationship Angle"
    }

    val interpretation = when (point.name.uppercase()) {
        "AC", "ASCENDANT" -> "The composite Ascendant in ${point.sign} describes how others perceive this relationship and how you present yourselves as a couple. This is the mask or persona the relationship wears in the world. It represents the initial impression your partnership makes and the energy you project together."
        "IC" -> "The composite IC in ${point.sign} represents the emotional foundation and private life of this relationship. This is where you feel most at home together, away from the world. It describes the roots of your connection and what makes you feel emotionally secure as a couple."
        "DC" -> "The composite Descendant in ${point.sign} shows how this relationship relates to others and what qualities you project onto partners or the world. This represents what the relationship seeks in its external connections and how you engage with others as a unit."
        "MC" -> "The composite Midheaven in ${point.sign} reveals the relationship's purpose, goals, and public image. This is what you're building together and how the world sees your achievements as a couple. It represents your shared aspirations and the legacy you create together."
        else -> "This angular point in ${point.sign} colors an important dimension of the relationship."
    }

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = angleColor,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${point.sign.capitalizedFirst()} ${formatDegree(point.longitude)}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.9f)
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "$person1Name + $person2Name",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.75f),
                    fontSize = 11.sp
                )
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        },
        content = { visible ->
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = AppColors.Bubbles.LightGray,
                delay = 100,
                straightEdgeOnLeft = false,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = interpretationTitle,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = angleColor.copy(alpha = 0.7f)
                    )
                    Text(
                        text = interpretation,
                        style = MaterialTheme.typography.bodyLarge,
                        color = AppColors.ZodiacText,
                        lineHeight = 24.sp
                    )
                }
            }
        }
    )
}
