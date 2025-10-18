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
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.DignityInterpretationService
import com.julesmeister.orbitandchill.service.DignityType
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow

// Get personality traits for planet-sign combinations
fun getQualityTraits(planet: String, sign: String, dignity: DignityType?): List<String> {
    val planetLower = planet.lowercase()
    val signLower = sign.lowercase()

    // If there's a dignity, use dignity-based traits
    if (dignity != null) {
        return when (planetLower) {
            "sun" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Confident", "Radiant", "Generous", "Warm")  // Leo
                DignityType.EXALTATION -> listOf("Energetic", "Ambitious", "Dynamic", "Driven")  // Aries
                DignityType.DETRIMENT -> listOf("Reserved", "Diplomatic", "Modest", "Cooperative")  // Aquarius
                DignityType.FALL -> listOf("Balanced", "Fair", "Compromising", "Indecisive")  // Libra
            }
            "moon" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Nurturing", "Protective", "Sensitive", "Intuitive")  // Cancer
                DignityType.EXALTATION -> listOf("Compassionate", "Patient", "Reliable", "Caring")  // Taurus
                DignityType.DETRIMENT -> listOf("Ambitious", "Reserved", "Practical", "Controlled")  // Capricorn
                DignityType.FALL -> listOf("Intense", "Strategic", "Passionate", "Guarded")  // Scorpio
            }
            "mercury" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Articulate", "Clever", "Adaptable", "Quick-witted")  // Gemini/Virgo
                DignityType.EXALTATION -> listOf("Analytical", "Detail-oriented", "Methodical", "Precise")  // Virgo
                DignityType.DETRIMENT -> listOf("Philosophical", "Idealistic", "Scattered", "Restless")  // Sagittarius/Pisces
                DignityType.FALL -> listOf("Intuitive", "Imaginative", "Vague", "Dreamy")  // Pisces
            }
            "venus" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Charming", "Artistic", "Sociable", "Harmonious")  // Taurus/Libra
                DignityType.EXALTATION -> listOf("Romantic", "Compassionate", "Dreamy", "Idealistic")  // Pisces
                DignityType.DETRIMENT -> listOf("Passionate", "Intense", "Magnetic", "Possessive")  // Aries/Scorpio
                DignityType.FALL -> listOf("Practical", "Reserved", "Analytical", "Critical")  // Virgo
            }
            "mars" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Courageous", "Bold", "Energetic", "Direct")  // Aries/Scorpio
                DignityType.EXALTATION -> listOf("Ambitious", "Determined", "Disciplined", "Strategic")  // Capricorn
                DignityType.DETRIMENT -> listOf("Patient", "Gentle", "Diplomatic", "Passive")  // Taurus/Libra
                DignityType.FALL -> listOf("Sensitive", "Emotional", "Protective", "Moody")  // Cancer
            }
            "jupiter" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Optimistic", "Philosophical", "Generous", "Wise")  // Sagittarius/Pisces
                DignityType.EXALTATION -> listOf("Nurturing", "Protective", "Lucky", "Abundant")  // Cancer
                DignityType.DETRIMENT -> listOf("Analytical", "Detailed", "Critical", "Anxious")  // Gemini/Virgo
                DignityType.FALL -> listOf("Practical", "Ambitious", "Serious", "Restricted")  // Capricorn
            }
            "saturn" -> when (dignity) {
                DignityType.DOMICILE -> listOf("Disciplined", "Responsible", "Ambitious", "Patient")  // Capricorn/Aquarius
                DignityType.EXALTATION -> listOf("Balanced", "Fair", "Mature", "Structured")  // Libra
                DignityType.DETRIMENT -> listOf("Nurturing", "Emotional", "Sensitive", "Burdened")  // Cancer/Leo
                DignityType.FALL -> listOf("Impulsive", "Impatient", "Reckless", "Frustrated")  // Aries
            }
            else -> listOf("Unique", "Complex", "Evolving", "Multifaceted")
        }
    }

    // For neutral placements (no dignity), combine planet energy with sign characteristics
    return when (planetLower) {
        "sun" -> when (signLower) {
            "aries" -> listOf("Pioneering", "Bold", "Independent", "Spontaneous")
            "taurus" -> listOf("Stable", "Sensual", "Determined", "Practical")
            "gemini" -> listOf("Versatile", "Witty", "Sociable", "Curious")
            "cancer" -> listOf("Protective", "Emotional", "Intuitive", "Caring")
            "virgo" -> listOf("Analytical", "Helpful", "Modest", "Precise")
            "sagittarius" -> listOf("Adventurous", "Philosophical", "Optimistic", "Free-spirited")
            "capricorn" -> listOf("Ambitious", "Responsible", "Reserved", "Mature")
            "scorpio" -> listOf("Intense", "Magnetic", "Perceptive", "Transformative")
            "pisces" -> listOf("Compassionate", "Artistic", "Sensitive", "Dreamy")
            else -> listOf("Expressive", "Creative", "Vital", "Proud")
        }
        "moon" -> when (signLower) {
            "aries" -> listOf("Spontaneous", "Passionate", "Impulsive", "Direct")
            "gemini" -> listOf("Curious", "Changeable", "Talkative", "Restless")
            "leo" -> listOf("Warm", "Dramatic", "Generous", "Loyal")
            "virgo" -> listOf("Analytical", "Helpful", "Practical", "Worrying")
            "libra" -> listOf("Harmonious", "Diplomatic", "Social", "Indecisive")
            "sagittarius" -> listOf("Optimistic", "Adventurous", "Honest", "Restless")
            "aquarius" -> listOf("Detached", "Progressive", "Friendly", "Eccentric")
            "pisces" -> listOf("Empathetic", "Dreamy", "Artistic", "Escapist")
            else -> listOf("Emotional", "Receptive", "Gentle", "Moody")
        }
        "mercury" -> when (signLower) {
            "aries" -> listOf("Quick", "Direct", "Decisive", "Impatient")
            "taurus" -> listOf("Deliberate", "Practical", "Stubborn", "Thorough")
            "cancer" -> listOf("Intuitive", "Subjective", "Retentive", "Sensitive")
            "leo" -> listOf("Confident", "Dramatic", "Creative", "Proud")
            "libra" -> listOf("Diplomatic", "Fair", "Indecisive", "Social")
            "scorpio" -> listOf("Perceptive", "Secretive", "Investigative", "Intense")
            "capricorn" -> listOf("Serious", "Strategic", "Practical", "Cautious")
            "aquarius" -> listOf("Original", "Objective", "Inventive", "Detached")
            else -> listOf("Communicative", "Curious", "Logical", "Versatile")
        }
        "venus" -> when (signLower) {
            "gemini" -> listOf("Flirtatious", "Social", "Playful", "Fickle")
            "cancer" -> listOf("Tender", "Loyal", "Protective", "Sentimental")
            "leo" -> listOf("Generous", "Dramatic", "Warm", "Attention-seeking")
            "sagittarius" -> listOf("Adventurous", "Optimistic", "Freedom-loving", "Honest")
            "capricorn" -> listOf("Loyal", "Traditional", "Reserved", "Practical")
            "aquarius" -> listOf("Unconventional", "Friendly", "Detached", "Progressive")
            else -> listOf("Loving", "Pleasant", "Diplomatic", "Indulgent")
        }
        "mars" -> when (signLower) {
            "gemini" -> listOf("Quick", "Scattered", "Versatile", "Restless")
            "leo" -> listOf("Dramatic", "Confident", "Proud", "Creative")
            "virgo" -> listOf("Precise", "Critical", "Productive", "Anxious")
            "sagittarius" -> listOf("Adventurous", "Enthusiastic", "Direct", "Restless")
            "aquarius" -> listOf("Rebellious", "Innovative", "Detached", "Unpredictable")
            "pisces" -> listOf("Passionate", "Imaginative", "Indirect", "Compassionate")
            else -> listOf("Active", "Assertive", "Competitive", "Impulsive")
        }
        "jupiter" -> when (signLower) {
            "aries" -> listOf("Enthusiastic", "Pioneering", "Confident", "Impatient")
            "taurus" -> listOf("Generous", "Stable", "Indulgent", "Materialistic")
            "leo" -> listOf("Magnanimous", "Confident", "Dramatic", "Extravagant")
            "libra" -> listOf("Fair", "Diplomatic", "Social", "Idealistic")
            "scorpio" -> listOf("Intense", "Perceptive", "Transformative", "Obsessive")
            "aquarius" -> listOf("Progressive", "Humanitarian", "Unconventional", "Detached")
            else -> listOf("Expansive", "Joyful", "Faithful", "Extravagant")
        }
        "saturn" -> when (signLower) {
            "aries" -> listOf("Controlled", "Frustrated", "Determined", "Cautious")
            "taurus" -> listOf("Persistent", "Stubborn", "Practical", "Reliable")
            "gemini" -> listOf("Serious", "Analytical", "Anxious", "Focused")
            "leo" -> listOf("Authoritative", "Proud", "Reserved", "Dignified")
            "virgo" -> listOf("Perfectionist", "Methodical", "Critical", "Efficient")
            "scorpio" -> listOf("Intense", "Controlled", "Strategic", "Secretive")
            "sagittarius" -> listOf("Philosophical", "Disciplined", "Realistic", "Traditional")
            "pisces" -> listOf("Compassionate", "Melancholic", "Spiritual", "Self-sacrificing")
            else -> listOf("Cautious", "Reliable", "Serious", "Hardworking")
        }
        "uranus" -> when (signLower) {
            "aries" -> listOf("Revolutionary", "Impulsive", "Independent", "Original")
            "taurus" -> listOf("Stubborn", "Innovative", "Unpredictable", "Resourceful")
            "gemini" -> listOf("Inventive", "Eccentric", "Quick-minded", "Restless")
            "cancer" -> listOf("Unconventional", "Emotional", "Independent", "Unpredictable")
            "leo" -> listOf("Creative", "Dramatic", "Rebellious", "Original")
            "virgo" -> listOf("Analytical", "Unconventional", "Inventive", "Nervous")
            "libra" -> listOf("Progressive", "Unconventional", "Social", "Unpredictable")
            "scorpio" -> listOf("Intense", "Transformative", "Rebellious", "Perceptive")
            else -> listOf("Innovative", "Independent", "Eccentric", "Progressive")
        }
        "neptune" -> when (signLower) {
            "aries" -> listOf("Idealistic", "Passionate", "Confused", "Spiritual")
            "taurus" -> listOf("Sensual", "Artistic", "Practical", "Materialistic")
            "gemini" -> listOf("Imaginative", "Scattered", "Intuitive", "Dreamy")
            "cancer" -> listOf("Empathetic", "Nurturing", "Psychic", "Sensitive")
            "leo" -> listOf("Creative", "Romantic", "Dramatic", "Idealistic")
            "virgo" -> listOf("Service-oriented", "Healing", "Confused", "Perfectionist")
            "libra" -> listOf("Romantic", "Artistic", "Idealistic", "Indecisive")
            "scorpio" -> listOf("Mystical", "Intense", "Psychic", "Secretive")
            else -> listOf("Intuitive", "Spiritual", "Imaginative", "Compassionate")
        }
        "pluto" -> when (signLower) {
            "aries" -> listOf("Powerful", "Pioneering", "Intense", "Transformative")
            "taurus" -> listOf("Resourceful", "Stubborn", "Transformative", "Materialistic")
            "gemini" -> listOf("Perceptive", "Investigative", "Intense", "Communicative")
            "cancer" -> listOf("Protective", "Emotional", "Transformative", "Deep")
            "leo" -> listOf("Powerful", "Creative", "Dramatic", "Magnetic")
            "virgo" -> listOf("Analytical", "Healing", "Perfectionistic", "Transformative")
            "libra" -> listOf("Diplomatic", "Strategic", "Intense", "Transformative")
            "scorpio" -> listOf("Intense", "Powerful", "Magnetic", "Regenerative")
            else -> listOf("Intense", "Transformative", "Powerful", "Deep")
        }
        else -> listOf("Unique", "Complex", "Evolving", "Multifaceted")
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DignityInfoDialog(
    planet: PlanetPosition,
    dignity: DignityType?,
    onDismiss: () -> Unit
) {
    // Get structured interpretation - show even if no dignity for planet info
    val interpretation = if (dignity != null) {
        DignityInterpretationService.getStructuredInterpretation(
            planet.name.lowercase(),
            planet.sign.lowercase()
        )
    } else null

    // Get personality traits
    val traits = getQualityTraits(planet.name, planet.sign, dignity)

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
                                when (dignity) {
                                    DignityType.DOMICILE -> Color(0xFF15803D)
                                    DignityType.EXALTATION -> Color(0xFF1E40AF)
                                    DignityType.DETRIMENT -> Color(0xFFB45309)
                                    DignityType.FALL -> Color(0xFF991B1B)
                                    null -> Color(0xFF6B21A8)
                                }.copy(alpha = 0.4f),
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
                                    when (dignity) {
                                        DignityType.DOMICILE -> Color(0xFF15803D)
                                        DignityType.EXALTATION -> Color(0xFF1E40AF)
                                        DignityType.DETRIMENT -> Color(0xFFB45309)
                                        DignityType.FALL -> Color(0xFF991B1B)
                                        null -> Color(0xFF6B21A8)
                                    }.copy(alpha = 0.95f),
                                    when (dignity) {
                                        DignityType.DOMICILE -> Color(0xFF15803D)
                                        DignityType.EXALTATION -> Color(0xFF1E40AF)
                                        DignityType.DETRIMENT -> Color(0xFFB45309)
                                        DignityType.FALL -> Color(0xFF991B1B)
                                        null -> Color(0xFF6B21A8)
                                    }.copy(alpha = 0.85f)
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
                                text = "${planet.name.replaceFirstChar { it.uppercase() }} in ${planet.sign.replaceFirstChar { it.uppercase() }}",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            if (dignity != null) {
                                Text(
                                    text = when (dignity) {
                                        DignityType.DOMICILE -> "✨ Domicile (Ruler)"
                                        DignityType.EXALTATION -> "⭐ Exaltation"
                                        DignityType.DETRIMENT -> "⚠️ Detriment"
                                        DignityType.FALL -> "🌙 Fall"
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            } else {
                                Text(
                                    text = "Planet Information",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White.copy(alpha = 0.9f)
                                )
                            }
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
                if (interpretation != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Overview bubble
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFF8F9FA),
                            delay = 100,
                            straightEdgeOnLeft = false,
                            dialogVisible = visible
                        ) {
                            Text(
                                text = interpretation.overview,
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color(0xFF1a1a1a),
                                lineHeight = 24.sp
                            )
                        }

                        // For strong dignities (Domicile, Exaltation)
                        if (dignity == DignityType.DOMICILE || dignity == DignityType.EXALTATION) {
                            // Strengths bubble
                            if (interpretation.strengths.isNotEmpty()) {
                                AnimatedBubble(
                                    modifier = Modifier.fillMaxWidth(),
                                    color = Color(0xFFD4F4DD),
                                    delay = 200,
                                    straightEdgeOnLeft = true,
                                    dialogVisible = visible
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Text(
                                            text = "✨ Natural Strengths",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF0A5D2E)
                                        )
                                        interpretation.strengths.forEach { strength ->
                                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                Text(
                                                    text = "•",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = Color(0xFF0A5D2E),
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = strength,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = Color(0xFF0F4C2A),
                                                    modifier = Modifier.weight(1f),
                                                    lineHeight = 22.sp
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // How to use bubble
                            interpretation.howToUse?.let { howToUse ->
                                AnimatedBubble(
                                    modifier = Modifier.fillMaxWidth(),
                                    color = Color(0xFFDBEAFE),
                                    delay = 300,
                                    straightEdgeOnLeft = false,
                                    dialogVisible = visible
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Text(
                                            text = "🎯 How to Use This Advantage",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF1E3A8A)
                                        )
                                        Text(
                                            text = howToUse,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFF1E3A8A),
                                            lineHeight = 22.sp
                                        )
                                    }
                                }
                            }
                        }
                        // For weak dignities (Detriment, Fall)
                        else {
                            // Challenges bubble
                            interpretation.challenges?.let { challenges ->
                                if (challenges.isNotEmpty()) {
                                    AnimatedBubble(
                                        modifier = Modifier.fillMaxWidth(),
                                        color = Color(0xFFFFE4D6),
                                        delay = 200,
                                        straightEdgeOnLeft = true,
                                        dialogVisible = visible
                                    ) {
                                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                            Text(
                                                text = "⚡ Common Challenges",
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = Color(0xFF92400E)
                                            )
                                            challenges.forEach { challenge ->
                                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                    Text(
                                                        text = "•",
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        color = Color(0xFF92400E),
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                    Text(
                                                        text = challenge,
                                                        style = MaterialTheme.typography.bodyMedium,
                                                        color = Color(0xFF7C2D12),
                                                        modifier = Modifier.weight(1f),
                                                        lineHeight = 22.sp
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // How to work around bubble
                            interpretation.howToWorkAround?.let { howToWorkAround ->
                                AnimatedBubble(
                                    modifier = Modifier.fillMaxWidth(),
                                    color = Color(0xFFE9D5FF),
                                    delay = 300,
                                    straightEdgeOnLeft = false,
                                    dialogVisible = visible
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Text(
                                            text = "🔮 How to Work With This Placement",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF581C87)
                                        )
                                        Text(
                                            text = howToWorkAround,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = Color(0xFF6B21A8),
                                            lineHeight = 22.sp
                                        )
                                    }
                                }
                            }

                            // Potential strengths bubble
                            if (interpretation.strengths.isNotEmpty()) {
                                AnimatedBubble(
                                    modifier = Modifier.fillMaxWidth(),
                                    color = Color(0xFFCCFBF1),
                                    delay = 400,
                                    straightEdgeOnLeft = true,
                                    dialogVisible = visible
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Text(
                                            text = "💎 Potential Strengths Through Conscious Work",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF134E4A)
                                        )
                                        interpretation.strengths.forEach { strength ->
                                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                Text(
                                                    text = "•",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = Color(0xFF134E4A),
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = strength,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = Color(0xFF115E59),
                                                    modifier = Modifier.weight(1f),
                                                    lineHeight = 22.sp
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Examples bubble
                        interpretation.examples?.let { examples ->
                            if (examples.isNotEmpty()) {
                                AnimatedBubble(
                                    modifier = Modifier.fillMaxWidth(),
                                    color = Color(0xFFFEF3C7),
                                    delay = if (dignity == DignityType.DOMICILE || dignity == DignityType.EXALTATION) 400 else 500,
                                    straightEdgeOnLeft = false,
                                    dialogVisible = visible
                                ) {
                                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                        Text(
                                            text = if (dignity == DignityType.DOMICILE || dignity == DignityType.EXALTATION)
                                                "📋 Practical Examples"
                                            else
                                                "📋 Real-World Examples",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF78350F)
                                        )
                                        examples.forEach { example ->
                                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                                Text(
                                                    text = "•",
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = Color(0xFF78350F),
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = example,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = Color(0xFF92400E),
                                                    modifier = Modifier.weight(1f),
                                                    lineHeight = 22.sp
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Personality traits bubble (at the bottom)
                        if (traits.isNotEmpty()) {
                            AnimatedBubble(
                                modifier = Modifier.fillMaxWidth(),
                                color = Color(0xFFE8F5E9),
                                delay = if (dignity == DignityType.DOMICILE || dignity == DignityType.EXALTATION) 500 else 600,
                                straightEdgeOnLeft = true,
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
                                                color = when (dignity) {
                                                    DignityType.DOMICILE -> Color(0xFF15803D).copy(alpha = 0.2f)
                                                    DignityType.EXALTATION -> Color(0xFF1E40AF).copy(alpha = 0.2f)
                                                    DignityType.DETRIMENT -> Color(0xFFB45309).copy(alpha = 0.2f)
                                                    DignityType.FALL -> Color(0xFF991B1B).copy(alpha = 0.2f)
                                                    null -> Color(0xFF6B21A8).copy(alpha = 0.2f)
                                                },
                                                tonalElevation = 2.dp
                                            ) {
                                                Text(
                                                    text = trait,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = FontWeight.Medium,
                                                    color = Color(0xFF1B5E20),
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
                } else {
                    // Show planet-sign interpretation when no dignity
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Basic info bubble
                        AnimatedBubble(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFFF8F9FA),
                            delay = 100,
                            straightEdgeOnLeft = false,
                            dialogVisible = visible
                        ) {
                            Text(
                                text = "${planet.name.replaceFirstChar { it.uppercase() }} is in ${planet.sign.replaceFirstChar { it.uppercase() }} at ${String.format("%.2f", planet.longitude % 30)}° in house ${planet.house}. This is a neutral placement where ${planet.name.replaceFirstChar { it.uppercase() }}'s natural energy blends with ${planet.sign.replaceFirstChar { it.uppercase() }}'s characteristics.",
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color(0xFF1a1a1a),
                                lineHeight = 24.sp
                            )
                        }

                        // Personality traits bubble for neutral placements
                        if (traits.isNotEmpty()) {
                            AnimatedBubble(
                                modifier = Modifier.fillMaxWidth(),
                                color = Color(0xFFE8F5E9),
                                delay = 200,
                                straightEdgeOnLeft = true,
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
                                                color = Color(0xFF6B21A8).copy(alpha = 0.2f),
                                                tonalElevation = 2.dp
                                            ) {
                                                Text(
                                                    text = trait,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    fontWeight = FontWeight.Medium,
                                                    color = Color(0xFF1B5E20),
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
}
