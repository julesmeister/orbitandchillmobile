package com.julesmeister.orbitandchill.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.julesmeister.orbitandchill.data.HousePosition
import com.julesmeister.orbitandchill.service.HouseInterpretationService
import com.julesmeister.orbitandchill.service.HouseActivationService
import com.julesmeister.orbitandchill.ui.components.qualities.getOrdinalHouse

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

    // Animation state for dialog
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        visible = true
    }

    // Handle dismissal with animation
    fun dismissWithAnimation() {
        visible = false
    }

    // Wait for animation to complete before actually dismissing
    LaunchedEffect(visible) {
        if (!visible) {
            kotlinx.coroutines.delay(300)
            onDismiss()
        }
    }

    // House-specific colors
    val houseColor = getHouseColor(house.number)

    Dialog(
        onDismissRequest = { dismissWithAnimation() },
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .fillMaxHeight(0.9f)
        ) {
            // Blurred animated background
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .blur(100.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                houseColor.copy(alpha = 0.4f),
                                Color.Transparent
                            )
                        )
                    )
            )

            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                // Floating header bubble - fully rounded
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    houseColor.copy(alpha = 0.95f),
                                    houseColor.copy(alpha = 0.85f)
                                )
                            ),
                            shape = RoundedCornerShape(32.dp)
                        )
                        .padding(24.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${getOrdinalHouse(house.number)} House in ${house.sign.replaceFirstChar { it.uppercase() }}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = getHouseArea(house.number),
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }
                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = Color.White,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }

                // Scrollable content with bubbles
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Interpretation bubble
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFF8F9FA),
                        delay = 100,
                        straightEdgeOnLeft = false,
                        dialogVisible = visible
                    ) {
                        Text(
                            text = interpretation,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFF1a1a1a),
                            lineHeight = 24.sp
                        )
                    }

                    // Additional info bubble with house meaning
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFDBEAFE),
                        delay = 200,
                        straightEdgeOnLeft = true,
                        dialogVisible = visible
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "🏠 About the ${getOrdinalHouse(house.number)} House",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF1E3A8A)
                            )
                            Text(
                                text = getHouseMeaning(house.number),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF1E3A8A),
                                lineHeight = 22.sp
                            )
                        }
                    }

                    // How to activate this house
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFD4F4DD),
                        delay = 300,
                        straightEdgeOnLeft = false,
                        dialogVisible = visible
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = "✨ How to Activate This House",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0A5D2E)
                            )
                            Text(
                                text = HouseActivationService.getHouseActivation(house.number, house.sign.lowercase()),
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF0F4C2A),
                                lineHeight = 22.sp
                            )
                        }
                    }

                    // Bottom spacing
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}

// Helper function to get house color
fun getHouseColor(houseNumber: Int): Color {
    return when ((houseNumber - 1) % 4) {
        0 -> Color(0xFF991B1B)  // Angular houses (1, 5, 9) - Red
        1 -> Color(0xFF15803D)  // Succedent houses (2, 6, 10) - Green
        2 -> Color(0xFF1E40AF)  // Cadent houses (3, 7, 11) - Blue
        3 -> Color(0xFFB45309)  // Angular houses (4, 8, 12) - Orange
        else -> Color(0xFF6B21A8)  // Default purple
    }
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

