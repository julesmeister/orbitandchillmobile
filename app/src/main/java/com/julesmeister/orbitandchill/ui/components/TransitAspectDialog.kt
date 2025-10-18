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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import com.julesmeister.orbitandchill.ui.components.dignity.PersonalityTraitsChips
import com.julesmeister.orbitandchill.data.getAspectWeight

/**
 * Dialog showing details for a single transit aspect in bubble format
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TransitAspectDialog(
    transitAspect: com.julesmeister.orbitandchill.data.TransitAspect,
    onDismiss: () -> Unit
) {
    // Get interpretation and aspect colors
    val fullInterpretation = com.julesmeister.orbitandchill.data.getTransitAspectInterpretation(
        transitAspect.transitingPlanet,
        transitAspect.natalPlanet,
        transitAspect.aspectType
    )
    val aspectColors = getAspectColors(transitAspect.aspectType)

    // Calculate aspect score/weight
    val aspectWeight = getAspectWeight(transitAspect.aspectType, transitAspect.orb)
    val score = calculateTransitAspectScore(transitAspect.aspectType, transitAspect.orb, transitAspect.applying)

    // Get personality traits influenced by this transit
    val traits = getTransitPersonalityTraits(transitAspect.transitingPlanet, transitAspect.natalPlanet, transitAspect.aspectType)

    // Parse interpretation to separate main text from timing/phases
    val (interpretation, timing) = remember(fullInterpretation) {
        // For now, use the full interpretation as main text
        // In the future, we can split by sections if transit interpretations have them
        fullInterpretation to ""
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
                            // Transit aspect title with "T" prefix for transiting
                            Text(
                                text = "T ${transitAspect.transitingPlanet.replaceFirstChar { it.uppercase() }} ${transitAspect.aspectType.replaceFirstChar { it.uppercase() }} N ${transitAspect.natalPlanet.replaceFirstChar { it.uppercase() }}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = aspectColors.second
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                Text(
                                    text = "Orb: ${String.format("%.1f", transitAspect.orb)}°",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = aspectColors.second.copy(alpha = 0.9f)
                                )
                                Text(
                                    text = if (transitAspect.applying) "Applying" else "Separating",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = aspectColors.second.copy(alpha = 0.9f)
                                )
                            }
                            // Add exact date if available
                            transitAspect.exactDate?.let { exactDate ->
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Exact: ${exactDate.format(java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm"))}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = aspectColors.second.copy(alpha = 0.8f)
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
                    // Main interpretation bubble
                    if (interpretation.isNotEmpty()) {
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFF8F9FA),
                            delay = 100,
                            straightEdgeOnLeft = false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = "🌟 Transit Meaning",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1a1a1a)
                                )
                                Text(
                                    text = interpretation,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF1a1a1a),
                                    lineHeight = 24.sp
                                )
                            }
                        }
                    }

                    // Score explanation bubble
                    if (score != 0) {
                        val isHarmonious = score > 0
                        val scoreExplanation = buildString {
                            append("This transit scores ")
                            if (isHarmonious) {
                                append("+$score points, indicating a harmonious influence. ")
                            } else {
                                append("$score points, indicating a challenging influence. ")
                            }

                            // Explain scoring factors
                            append("The score is based on: ")

                            // 1. Aspect type
                            val aspectTypeExplanation = when (transitAspect.aspectType.lowercase()) {
                                "conjunction" -> "Conjunction is a powerful merging aspect"
                                "trine" -> "Trine is a strong harmonious aspect"
                                "sextile" -> "Sextile is a moderate harmonious aspect"
                                "square" -> "Square is a strong challenging aspect"
                                "opposition" -> "Opposition is a very strong polarizing aspect"
                                else -> "This aspect type has ${if (isHarmonious) "harmonious" else "challenging"} energy"
                            }
                            append("(1) $aspectTypeExplanation. ")

                            // 2. Orb tightness
                            val orbTightness = if (transitAspect.orb < 1.0) {
                                "The orb is very tight (${String.format("%.1f", transitAspect.orb)}°), making it especially significant"
                            } else if (transitAspect.orb < 3.0) {
                                "The orb is quite tight (${String.format("%.1f", transitAspect.orb)}°), giving it strong influence"
                            } else if (transitAspect.orb < 6.0) {
                                "The orb is moderate (${String.format("%.1f", transitAspect.orb)}°), with noticeable influence"
                            } else {
                                "The orb is wide (${String.format("%.1f", transitAspect.orb)}°), giving it gentler influence"
                            }
                            append("(2) $orbTightness. ")

                            // 3. Applying/Separating bonus
                            if (transitAspect.applying) {
                                append("(3) This aspect is applying (building toward exact), which makes it stronger and more noticeable in your life.")
                            } else {
                                append("(3) This aspect is separating (moving away from exact), so its influence is waning.")
                            }
                        }

                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = if (isHarmonious) Color(0xFFD4F4DD) else Color(0xFFFFE4D6),
                            delay = 200,
                            straightEdgeOnLeft = true,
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
                                        text = if (isHarmonious) "✨ Transit Significance Score" else "⚡ Transit Significance Score",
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

                    // Transit characteristics bubble
                    AnimatedBubble(
                        modifier = Modifier.fillMaxWidth(),
                        color = Color(0xFFE0F2FE),
                        delay = if (score != 0) 300 else 200,
                        straightEdgeOnLeft = if (score != 0) false else true,
                        dialogVisible = visible
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = "⏱️ Transit Characteristics",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0C4A6E)
                            )
                            Text(
                                text = "• Transiting Planet: ${transitAspect.transitingPlanet.replaceFirstChar { it.uppercase() }} (currently in the sky)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF075985),
                                lineHeight = 22.sp
                            )
                            Text(
                                text = "• Natal Planet: ${transitAspect.natalPlanet.replaceFirstChar { it.uppercase() }} (your birth chart)",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF075985),
                                lineHeight = 22.sp
                            )
                            Text(
                                text = "• Aspect Type: ${transitAspect.aspectType.replaceFirstChar { it.uppercase() }}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF075985),
                                lineHeight = 22.sp
                            )
                            Text(
                                text = "• Status: ${if (transitAspect.applying) "Building toward exact" else "Moving away from exact"}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF075985),
                                lineHeight = 22.sp
                            )
                            // Add transit duration info
                            Text(
                                text = "• Duration: ${com.julesmeister.orbitandchill.service.TransitInterpretationService.getTransitDuration(transitAspect.transitingPlanet)}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF075985),
                                lineHeight = 22.sp
                            )
                        }
                    }

                    // Personality traits influenced by transit bubble
                    if (traits.isNotEmpty()) {
                        val isHarmoniousAspect = score > 0 || transitAspect.aspectType.lowercase() in listOf("trine", "sextile")

                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFE8F5E9),
                            delay = if (score != 0) 400 else 300,
                            straightEdgeOnLeft = if (score != 0) true else false,
                            dialogVisible = visible
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(
                                    text = "💫 Traits Influenced by This Transit",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF1B5E20)
                                )
                                Text(
                                    text = "This transit temporarily activates or challenges these aspects of your personality:",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color(0xFF2E7D32),
                                    lineHeight = 20.sp
                                )
                                PersonalityTraitsChips(
                                    traits = traits,
                                    isDignified = isHarmoniousAspect
                                )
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

/**
 * Calculate transit aspect score based on aspect type, orb, and applying/separating status
 */
fun calculateTransitAspectScore(aspectType: String, orb: Double, applying: Boolean): Int {
    // Base score by aspect type
    val baseScore = when (aspectType.lowercase()) {
        "trine" -> 8
        "sextile" -> 5
        "conjunction" -> 0  // Neutral - can be harmonious or challenging depending on planets
        "square" -> -6
        "opposition" -> -7
        "quincunx" -> -3
        "semisextile" -> 2
        "semisquare" -> -2
        "sesquisquare" -> -3
        else -> 0
    }

    // Orb multiplier: tighter orb = more significant
    val orbMultiplier = when {
        orb < 1.0 -> 1.5  // Very tight orb
        orb < 3.0 -> 1.2  // Tight orb
        orb < 6.0 -> 1.0  // Moderate orb
        else -> 0.7       // Wide orb
    }

    // Applying bonus: aspects building toward exact are stronger
    val applyingBonus = if (applying) 1.2 else 0.9

    return (baseScore * orbMultiplier * applyingBonus).toInt()
}

/**
 * Get personality traits that are temporarily influenced by a transit
 * These describe the energies being activated during the transit period
 */
fun getTransitPersonalityTraits(transitPlanet: String, natalPlanet: String, aspectType: String): List<String> {
    val tp = transitPlanet.lowercase()
    val np = natalPlanet.lowercase()
    val aspect = aspectType.lowercase()

    // Transit-specific traits describe temporary states/energies
    return when {
        // Jupiter transits - expansion and growth
        tp == "jupiter" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Optimistic", "Expansive", "Fortunate", "Growing", "Confident", "Generous")
        tp == "jupiter" && aspect in listOf("square", "opposition") ->
            listOf("Overconfident", "Excessive", "Restless", "Scattered", "Wasteful", "Overindulgent")

        // Saturn transits - discipline and lessons
        tp == "saturn" && aspect in listOf("conjunction", "square", "opposition") ->
            listOf("Restricted", "Disciplined", "Serious", "Tested", "Mature", "Responsible")
        tp == "saturn" && aspect in listOf("trine", "sextile") ->
            listOf("Structured", "Patient", "Reliable", "Grounded", "Practical", "Steady")

        // Uranus transits - change and awakening
        tp == "uranus" && aspect in listOf("conjunction", "square", "opposition") ->
            listOf("Restless", "Revolutionary", "Unpredictable", "Innovative", "Free", "Awakening")
        tp == "uranus" && aspect in listOf("trine", "sextile") ->
            listOf("Original", "Progressive", "Inventive", "Unique", "Insightful", "Creative")

        // Neptune transits - spirituality and dissolution
        tp == "neptune" && aspect in listOf("conjunction", "square", "opposition") ->
            listOf("Confused", "Idealistic", "Escapist", "Sensitive", "Dreamy", "Compassionate")
        tp == "neptune" && aspect in listOf("trine", "sextile") ->
            listOf("Inspired", "Spiritual", "Artistic", "Intuitive", "Empathic", "Transcendent")

        // Pluto transits - transformation and power
        tp == "pluto" && aspect in listOf("conjunction", "square", "opposition") ->
            listOf("Intense", "Transforming", "Obsessive", "Powerful", "Confronting", "Releasing")
        tp == "pluto" && aspect in listOf("trine", "sextile") ->
            listOf("Empowered", "Regenerating", "Insightful", "Deep", "Resilient", "Healing")

        // Mars transits - energy and action
        tp == "mars" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Energetic", "Assertive", "Motivated", "Active", "Courageous", "Dynamic")
        tp == "mars" && aspect in listOf("square", "opposition") ->
            listOf("Angry", "Impulsive", "Aggressive", "Impatient", "Frustrated", "Reckless")

        // Venus transits - love and harmony
        tp == "venus" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Loving", "Harmonious", "Attractive", "Sociable", "Pleasant", "Peaceful")
        tp == "venus" && aspect in listOf("square", "opposition") ->
            listOf("Indulgent", "Lazy", "Compromising", "Indecisive", "Vain", "Materialistic")

        // Mercury transits - communication and thinking
        tp == "mercury" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Articulate", "Quick-witted", "Curious", "Communicative", "Clear", "Clever")
        tp == "mercury" && aspect in listOf("square", "opposition") ->
            listOf("Scattered", "Nervous", "Critical", "Argumentative", "Restless", "Overthinking")

        // Sun transits - vitality and identity
        tp == "sun" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Vital", "Confident", "Radiant", "Creative", "Expressive", "Strong")
        tp == "sun" && aspect in listOf("square", "opposition") ->
            listOf("Challenged", "Proud", "Conflicted", "Driven", "Tested", "Aware")

        // Moon transits - emotions and instincts
        tp == "moon" && aspect in listOf("conjunction", "trine", "sextile") ->
            listOf("Nurturing", "Sensitive", "Emotional", "Caring", "Intuitive", "Protective")
        tp == "moon" && aspect in listOf("square", "opposition") ->
            listOf("Moody", "Reactive", "Defensive", "Insecure", "Nostalgic", "Fluctuating")

        // Default: use natal aspect traits as a fallback
        else -> getPersonalityTraits(np, tp, aspect)
    }
}
