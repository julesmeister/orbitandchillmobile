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
import com.julesmeister.orbitandchill.data.ChartAspect
import com.julesmeister.orbitandchill.service.AspectInterpretationService
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow

// Get personality trait keywords based on planet pair and aspect type
fun getPersonalityTraits(planet1: String, planet2: String, aspectType: String): List<String> {
    val p1 = planet1.lowercase()
    val p2 = planet2.lowercase()
    val aspect = aspectType.lowercase()

    // Sun aspects - identity and ego traits
    if ((p1 == "sun" || p2 == "sun")) {
        return when {
            aspect == "conjunction" -> listOf("Confident", "Intense", "Focused", "Powerful")
            aspect == "opposition" -> listOf("Conflicted", "Aware", "Balanced", "Diplomatic")
            aspect == "trine" -> listOf("Creative", "Expressive", "Natural", "Gifted")
            aspect == "square" -> listOf("Driven", "Ambitious", "Restless", "Determined")
            aspect == "sextile" -> listOf("Talented", "Versatile", "Opportunistic", "Skillful")
            else -> listOf("Proud", "Vital", "Radiant")
        }
    }

    // Moon aspects - emotional and nurturing traits
    if ((p1 == "moon" || p2 == "moon")) {
        return when {
            aspect == "conjunction" -> listOf("Emotional", "Sensitive", "Intuitive", "Nurturing")
            aspect == "opposition" -> listOf("Moody", "Reflective", "Empathetic", "Understanding")
            aspect == "trine" -> listOf("Caring", "Gentle", "Peaceful", "Harmonious")
            aspect == "square" -> listOf("Reactive", "Protective", "Defensive", "Guarded")
            aspect == "sextile" -> listOf("Supportive", "Compassionate", "Receptive", "Kind")
            else -> listOf("Feeling", "Responsive", "Tender")
        }
    }

    // Mercury aspects - mental and communication traits
    if ((p1 == "mercury" || p2 == "mercury")) {
        return when {
            aspect == "conjunction" -> listOf("Articulate", "Quick-witted", "Analytical", "Curious")
            aspect == "opposition" -> listOf("Debating", "Questioning", "Objective", "Fair-minded")
            aspect == "trine" -> listOf("Eloquent", "Intelligent", "Logical", "Clear")
            aspect == "square" -> listOf("Argumentative", "Critical", "Sharp", "Restless")
            aspect == "sextile" -> listOf("Clever", "Adaptable", "Communicative", "Resourceful")
            else -> listOf("Talkative", "Thoughtful", "Inquisitive")
        }
    }

    // Venus aspects - love and values traits
    if ((p1 == "venus" || p2 == "venus")) {
        return when {
            aspect == "conjunction" -> listOf("Affectionate", "Charming", "Loving", "Attractive")
            aspect == "opposition" -> listOf("Compromising", "Indecisive", "Romantic", "Cooperative")
            aspect == "trine" -> listOf("Graceful", "Artistic", "Pleasant", "Harmonious")
            aspect == "square" -> listOf("Indulgent", "Lazy", "Pleasure-seeking", "Materialistic")
            aspect == "sextile" -> listOf("Sociable", "Diplomatic", "Tasteful", "Friendly")
            else -> listOf("Agreeable", "Beautiful", "Peaceful")
        }
    }

    // Mars aspects - action and drive traits
    if ((p1 == "mars" || p2 == "mars")) {
        return when {
            aspect == "conjunction" -> listOf("Aggressive", "Bold", "Courageous", "Energetic")
            aspect == "opposition" -> listOf("Competitive", "Confrontational", "Assertive", "Challenging")
            aspect == "trine" -> listOf("Active", "Athletic", "Dynamic", "Motivated")
            aspect == "square" -> listOf("Impulsive", "Angry", "Impatient", "Reckless")
            aspect == "sextile" -> listOf("Productive", "Proactive", "Enterprising", "Vigorous")
            else -> listOf("Passionate", "Strong", "Direct")
        }
    }

    // Jupiter aspects - growth and wisdom traits
    if ((p1 == "jupiter" || p2 == "jupiter")) {
        return when {
            aspect == "conjunction" -> listOf("Optimistic", "Generous", "Expansive", "Lucky")
            aspect == "opposition" -> listOf("Overconfident", "Excessive", "Philosophical", "Broad-minded")
            aspect == "trine" -> listOf("Fortunate", "Wise", "Joyful", "Benevolent")
            aspect == "square" -> listOf("Extravagant", "Wasteful", "Arrogant", "Overindulgent")
            aspect == "sextile" -> listOf("Hopeful", "Enthusiastic", "Growing", "Prosperous")
            else -> listOf("Abundant", "Faithful", "Jovial")
        }
    }

    // Saturn aspects - discipline and responsibility traits
    if ((p1 == "saturn" || p2 == "saturn")) {
        return when {
            aspect == "conjunction" -> listOf("Disciplined", "Responsible", "Serious", "Mature")
            aspect == "opposition" -> listOf("Burdened", "Restricted", "Dutiful", "Committed")
            aspect == "trine" -> listOf("Reliable", "Patient", "Structured", "Steady")
            aspect == "square" -> listOf("Pessimistic", "Inhibited", "Fearful", "Limited")
            aspect == "sextile" -> listOf("Practical", "Organized", "Prudent", "Methodical")
            else -> listOf("Cautious", "Hardworking", "Enduring")
        }
    }

    // Uranus aspects - individuality and change traits
    if ((p1 == "uranus" || p2 == "uranus")) {
        return when {
            aspect == "conjunction" -> listOf("Eccentric", "Revolutionary", "Innovative", "Original")
            aspect == "opposition" -> listOf("Rebellious", "Unpredictable", "Independent", "Unconventional")
            aspect == "trine" -> listOf("Inventive", "Progressive", "Unique", "Insightful")
            aspect == "square" -> listOf("Erratic", "Unstable", "Disruptive", "Radical")
            aspect == "sextile" -> listOf("Creative", "Forward-thinking", "Experimental", "Clever")
            else -> listOf("Individualistic", "Free-spirited", "Awakened")
        }
    }

    // Neptune aspects - spirituality and dreams traits
    if ((p1 == "neptune" || p2 == "neptune")) {
        return when {
            aspect == "conjunction" -> listOf("Mystical", "Imaginative", "Idealistic", "Compassionate")
            aspect == "opposition" -> listOf("Confused", "Deceptive", "Illusory", "Escapist")
            aspect == "trine" -> listOf("Spiritual", "Artistic", "Empathic", "Transcendent")
            aspect == "square" -> listOf("Delusional", "Addictive", "Unrealistic", "Lost")
            aspect == "sextile" -> listOf("Inspired", "Intuitive", "Creative", "Gentle")
            else -> listOf("Dreamy", "Sensitive", "Visionary")
        }
    }

    // Pluto aspects - transformation and power traits
    if ((p1 == "pluto" || p2 == "pluto")) {
        return when {
            aspect == "conjunction" -> listOf("Intense", "Transformative", "Powerful", "Magnetic")
            aspect == "opposition" -> listOf("Controlling", "Obsessive", "Confronting", "Compulsive")
            aspect == "trine" -> listOf("Regenerative", "Insightful", "Resilient", "Deep")
            aspect == "square" -> listOf("Manipulative", "Destructive", "Extreme", "Ruthless")
            aspect == "sextile" -> listOf("Perceptive", "Strategic", "Healing", "Empowered")
            else -> listOf("Penetrating", "Profound", "Secretive")
        }
    }

    // Default for other combinations
    return listOf("Complex", "Unique", "Evolving", "Multifaceted")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AspectInfoDialog(
    aspect: ChartAspect,
    score: Int = 0,
    onDismiss: () -> Unit
) {
    val fullInterpretation = AspectInterpretationService.getAspectInterpretation(aspect)
    val aspectColors = getAspectColors(aspect.aspect)
    val traits = getPersonalityTraits(aspect.planet1, aspect.planet2, aspect.aspect)

    // Parse interpretation to separate main text from example
    val (interpretation, example) = remember(fullInterpretation) {
        val parts = fullInterpretation.split("\n\n", limit = 2)
        if (parts.size == 2) {
            // Remove "Example: " prefix from the scenario
            val exampleText = parts[1].removePrefix("Example: ")
            parts[0] to exampleText
        } else {
            fullInterpretation to ""
        }
    }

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
                                aspectColors.first.copy(alpha = 0.4f),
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
                                    aspectColors.first.copy(alpha = 0.95f),
                                    aspectColors.first.copy(alpha = 0.85f)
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
                                text = "${aspect.planet1.replaceFirstChar { it.uppercase() }} ${aspect.aspect.replaceFirstChar { it.uppercase() }} ${aspect.planet2.replaceFirstChar { it.uppercase() }}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = aspectColors.second
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text(
                                    text = "Orb: ${String.format("%.1f", aspect.orb)}°",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = aspectColors.second.copy(alpha = 0.9f)
                                )
                                Text(
                                    text = if (aspect.applying) "Applying" else "Separating",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = aspectColors.second.copy(alpha = 0.9f)
                                )
                            }
                        }
                        Surface(
                            onClick = { dismissWithAnimation() },
                            shape = CircleShape,
                            color = aspectColors.second.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = aspectColors.second,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }

                // Scrollable content with interpretation bubble(s)
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Main interpretation bubble (if exists)
                    if (interpretation.isNotEmpty()) {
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
                    }

                    // Score explanation bubble (if score is not zero)
                    if (score != 0) {
                        val isHarmonious = score > 0
                        val scoreExplanation = buildString {
                            append("This aspect scores ")
                            if (isHarmonious) {
                                append("+$score points, indicating a harmonious influence. ")
                            } else {
                                append("$score points, indicating a challenging influence. ")
                            }

                            // Explain scoring factors
                            append("The score is based on: ")

                            // 1. Aspect type
                            val aspectTypeExplanation = when (aspect.aspect.lowercase()) {
                                "conjunction" -> "Conjunction is a powerful merging aspect"
                                "trine" -> "Trine is a strong harmonious aspect"
                                "sextile" -> "Sextile is a moderate harmonious aspect"
                                "square" -> "Square is a strong challenging aspect"
                                "opposition" -> "Opposition is a very strong polarizing aspect"
                                "quincunx" -> "Quincunx is a mild challenging aspect"
                                else -> "This aspect type has ${if (isHarmonious) "harmonious" else "challenging"} energy"
                            }
                            append("(1) $aspectTypeExplanation. ")

                            // 2. Orb tightness
                            val orbTightness = if (aspect.orb < 1.0) {
                                "The orb is very tight (${String.format("%.1f", aspect.orb)}°), making it especially significant"
                            } else if (aspect.orb < 3.0) {
                                "The orb is quite tight (${String.format("%.1f", aspect.orb)}°), giving it strong influence"
                            } else if (aspect.orb < 6.0) {
                                "The orb is moderate (${String.format("%.1f", aspect.orb)}°), with noticeable influence"
                            } else {
                                "The orb is wide (${String.format("%.1f", aspect.orb)}°), giving it gentler influence"
                            }
                            append("(2) $orbTightness. ")

                            // 3. Planets involved
                            val isPersonalPlanet1 = aspect.planet1.lowercase() in listOf("sun", "moon", "mercury", "venus", "mars")
                            val isPersonalPlanet2 = aspect.planet2.lowercase() in listOf("sun", "moon", "mercury", "venus", "mars")
                            val planetSignificance = when {
                                isPersonalPlanet1 && isPersonalPlanet2 -> "${aspect.planet1.replaceFirstChar { it.uppercase() }} and ${aspect.planet2.replaceFirstChar { it.uppercase() }} are both personal planets, making this highly relevant to your daily life and personality"
                                isPersonalPlanet1 || isPersonalPlanet2 -> "One of these planets is a personal planet, giving this aspect personal significance"
                                else -> "These outer planets create generational themes that manifest uniquely in your life"
                            }
                            append("(3) $planetSignificance.")
                        }

                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = if (isHarmonious) Color(0xFFD4F4DD) else Color(0xFFFFE4D6),
                            delay = if (interpretation.isNotEmpty()) 200 else 100,
                            straightEdgeOnLeft = if (interpretation.isNotEmpty()) true else false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isHarmonious) "+$score" else "$score",
                                        style = MaterialTheme.typography.headlineMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isHarmonious) Color(0xFF0A5D2E) else Color(0xFF92400E)
                                    )
                                    Text(
                                        text = if (isHarmonious) "✨ Aspect Significance Score" else "⚡ Aspect Significance Score",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isHarmonious) Color(0xFF0A5D2E) else Color(0xFF92400E)
                                    )
                                }
                                Text(
                                    text = scoreExplanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (isHarmonious) Color(0xFF0F4C2A) else Color(0xFF7C2D12),
                                    lineHeight = 22.sp
                                )
                            }
                        }
                    }

                    // Example bubble (separate bubble, alternating corner)
                    if (example.isNotEmpty()) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFFEF3C7),
                            delay = if (interpretation.isNotEmpty()) 200 else 100,
                            straightEdgeOnLeft = if (interpretation.isNotEmpty()) true else false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(
                                    text = "📋 Example",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF78350F)
                                )
                                Text(
                                    text = example,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF92400E),
                                    lineHeight = 22.sp
                                )
                            }
                        }
                    }

                    // Personality traits bubble (at the bottom)
                    if (traits.isNotEmpty()) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFE8F5E9),
                            delay = if (example.isNotEmpty()) 300 else if (interpretation.isNotEmpty()) 200 else 100,
                            straightEdgeOnLeft = if (example.isNotEmpty()) false else if (interpretation.isNotEmpty()) true else false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(
                                    text = "💫 Personality Traits",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1B5E20)
                                )
                                FlowRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    traits.forEach { trait ->
                                        Surface(
                                            shape = RoundedCornerShape(16.dp),
                                            color = Color(0xFFB8E6C0), // Pastel mint green
                                            tonalElevation = 2.dp
                                        ) {
                                            Text(
                                                text = trait,
                                                style = MaterialTheme.typography.labelMedium,
                                                fontWeight = FontWeight.Medium,
                                                color = Color(0xFF1B5E20), // Deep forest green (matches bubble heading)
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Bottom spacing
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}
