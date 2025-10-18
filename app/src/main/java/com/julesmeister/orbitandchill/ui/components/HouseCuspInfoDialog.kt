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
                                text = getHouseActivation(house.number),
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

// Helper function to get house activation tips
fun getHouseActivation(houseNumber: Int): String {
    return when (houseNumber) {
        1 -> "Even without planets here, activate this house by: updating your appearance or style, starting new projects with personal initiative, developing physical fitness, practicing self-awareness through journaling, or working with a life coach on identity development."
        2 -> "Activate this house by: creating a budget and tracking expenses, developing a skill that can generate income, collecting items you truly value, practicing gratitude for what you have, investing in quality possessions, or taking a financial literacy course."
        3 -> "Activate this house by: starting a blog or journal, learning a new language, taking short trips or exploring your neighborhood, connecting regularly with siblings or neighbors, reading diverse books, or enrolling in online courses that interest you."
        4 -> "Activate this house by: redecorating your living space, researching your family history or ancestry, cooking traditional family recipes, creating emotional safety through therapy or inner child work, gardening or connecting with nature, or hosting family gatherings."
        5 -> "Activate this house by: engaging in creative hobbies (painting, music, writing), pursuing romantic connections, playing games or sports, spending time with children, performing or entertaining others, or simply allowing yourself to have fun and express joy."
        6 -> "Activate this house by: establishing healthy daily routines, volunteering or serving your community, improving your diet and exercise habits, organizing your workspace, learning about holistic health, adopting a pet, or developing practical skills."
        7 -> "Activate this house by: working on existing relationships through couples counseling or heart-to-heart talks, seeking business partnerships, practicing compromise and diplomacy, exploring what you seek in others, or working with a relationship coach."
        8 -> "Activate this house by: practicing deep meditation or shadow work, researching investments or joint financial planning, exploring psychology or occult studies, facing your fears consciously, discussing taboo topics, or working through trauma with a therapist."
        9 -> "Activate this house by: traveling to foreign countries, studying philosophy or religion, taking college courses, reading wisdom literature, connecting with people from different cultures, publishing your ideas, or exploring your beliefs through spiritual practices."
        10 -> "Activate this house by: setting clear career goals, building your professional network, developing leadership skills, working on your public image or personal brand, seeking mentorship, or taking on more responsibility at work."
        11 -> "Activate this house by: joining groups aligned with your values, making new friends through shared interests, volunteering for humanitarian causes, networking in your field, setting long-term goals and vision boards, or engaging with social media communities."
        12 -> "Activate this house by: practicing meditation or yoga, doing charity work anonymously, keeping a dream journal, spending time in solitude for reflection, exploring your subconscious through therapy, visiting spiritual retreats, or working in hospitals or institutions."
        else -> "Activate this house by consciously engaging with the life areas it represents."
    }
}
