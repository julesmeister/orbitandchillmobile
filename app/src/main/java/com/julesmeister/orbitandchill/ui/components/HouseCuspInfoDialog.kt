package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.service.HouseInterpretationService
import com.julesmeister.orbitandchill.service.HouseActivationService
import com.julesmeister.orbitandchill.ui.components.qualities.getOrdinalHouse
import com.julesmeister.orbitandchill.ui.utils.capitalizedFirst

@Composable
fun HouseCuspInfoDialog(
    house: HousePosition,
    onDismiss: () -> Unit
) {
    // Get house cusp sign interpretation
    val interpretation = HouseInterpretationService.getHouseCuspSignInterpretation(
        house.number,
        house.sign.lowercase()
    )

    // House-specific colors
    val houseColor = getHouseColor(house.number)

    BaseAnimatedDialog(
        onDismiss = onDismiss,
        backgroundColor = houseColor,
        headerContent = { onClose, closeButtonTint ->
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${getOrdinalHouse(house.number)} House in ${house.sign.capitalizedFirst()}",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = OrbitWhite
                )
                Spacer(modifier = Modifier.height(OrbitSpace4))
                Text(
                    text = getHouseArea(house.number),
                    style = MaterialTheme.typography.titleMedium,
                    color = OrbitWhite.copy(alpha = 0.9f)
                )
            }
            DialogCloseButton(onClick = onClose, tint = closeButtonTint)
        },
        content = { visible ->
            // Interpretation bubble
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = AppColors.Bubbles.LightGray,
                delay = 100,
                straightEdgeOnLeft = false,
                dialogVisible = visible
            ) {
                Text(
                    text = interpretation,
                    style = MaterialTheme.typography.bodyLarge,
                    color = AppColors.ZodiacText,
                    lineHeight = OrbitText24
                )
            }

            // Additional info bubble with house meaning
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = AppColors.Bubbles.LightBlue,
                delay = 200,
                straightEdgeOnLeft = true,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace8)) {
                    Text(
                        text = "About the ${getOrdinalHouse(house.number)} House",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = OrbitInfoDeepBlue
                    )
                    Text(
                        text = getHouseMeaning(house.number),
                        style = MaterialTheme.typography.bodyMedium,
                        color = OrbitInfoDeepBlue,
                        lineHeight = OrbitText22
                    )
                }
            }

            // How to activate this house
            AnimatedBubble(
                modifier = Modifier.fillMaxWidth(),
                color = AppColors.Bubbles.LightGreen,
                delay = 300,
                straightEdgeOnLeft = false,
                dialogVisible = visible
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(OrbitSpace10)) {
                    Text(
                        text = "How to Activate This House",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = OrbitPositiveStrong
                    )
                    Text(
                        text = HouseActivationService.getHouseActivation(house.number, house.sign.lowercase()),
                        style = MaterialTheme.typography.bodyMedium,
                        color = OrbitPositiveDeep,
                        lineHeight = OrbitText22
                    )
                }
            }
        }
    )
}

// Helper function to get house color
fun getHouseColor(houseNumber: Int): Color {
    return AppColors.Houses.fromHouseNumber(houseNumber)
}

// Helper function to get house life area
fun getHouseArea(houseNumber: Int): String {
    return when (houseNumber) {
        1 -> "Self & Identity"
        2 -> "Money & Values"
        3 -> "Communication & Learning"
        4 -> "Home & Family"
        5 -> "Creativity & Romance"
        6 -> "Health & Service"
        7 -> "Partnerships & Marriage"
        8 -> "Transformation & Shared Resources"
        9 -> "Philosophy & Travel"
        10 -> "Career & Public Image"
        11 -> "Friends & Community"
        12 -> "Spirituality & Subconscious"
        else -> "Life Area"
    }
}

// Helper function to get house meaning
fun getHouseMeaning(houseNumber: Int): String {
    return when (houseNumber) {
        1 -> "The First House represents your self-image, personality, physical appearance, and how you approach life. It's the mask you wear and the first impression you make on others."
        2 -> "The Second House governs your material possessions, personal values, money, and sense of self-worth. It shows how you earn and spend money, and what you value most in life."
        3 -> "The Third House rules communication, short trips, siblings, neighbors, and early education. It represents your thinking process, how you learn, and your everyday interactions."
        4 -> "The Fourth House represents your home, family, roots, and emotional foundation. It shows your relationship with parents (especially mother), your ancestry, and what makes you feel secure."
        5 -> "The Fifth House governs creativity, self-expression, romance, children, and pleasure. It represents your artistic talents, love affairs, hobbies, and capacity for joy."
        6 -> "The Sixth House rules daily work, health, service to others, and routines. It shows your approach to wellness, work environment, and how you serve and help others."
        7 -> "The Seventh House represents partnerships, marriage, and one-on-one relationships. It shows the qualities you seek in a partner and how you approach committed relationships."
        8 -> "The Eighth House governs transformation, shared resources, intimacy, death, and rebirth. It rules inheritance, joint finances, and deep psychological processes."
        9 -> "The Ninth House represents higher education, philosophy, long-distance travel, and spiritual beliefs. It shows your quest for meaning and expansion of consciousness."
        10 -> "The Tenth House governs career, public reputation, achievements, and life direction. It represents your professional path and how you're known in the world."
        11 -> "The Eleventh House rules friendships, groups, social networks, and humanitarian causes. It represents your hopes, wishes, and connection to the collective."
        12 -> "The Twelfth House governs spirituality, the subconscious, hidden matters, and self-undoing. It represents karma, hidden enemies, and service to those in need."
        else -> "This house represents a specific area of life experience."
    }
}
