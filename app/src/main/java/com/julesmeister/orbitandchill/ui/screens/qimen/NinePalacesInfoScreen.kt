package com.julesmeister.orbitandchill.ui.screens.qimen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Element
import com.julesmeister.orbitandchill.service.qimen.NinePalacesDetailedInterpretations
import com.julesmeister.orbitandchill.service.qimen.PalaceInterpretation
import com.julesmeister.orbitandchill.ui.components.CardSectionHeader
import com.julesmeister.orbitandchill.ui.components.OrbitBadgeRow
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard
import com.julesmeister.orbitandchill.ui.components.common.InfoGuideCard
import com.julesmeister.orbitandchill.ui.components.common.InfoIntroCard
import com.julesmeister.orbitandchill.ui.components.common.InfoSection

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun NinePalacesInfoScreen(
    onNavigateBack: () -> Unit
) {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Understanding the Nine Palaces",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            IntroWithBadges()

            (1..9).forEach { position ->
                PalaceCard(position, NinePalacesDetailedInterpretations.getPalaceInterpretation(position))
            }

            HowToReadCard()

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun IntroWithBadges() {
    InfoIntroCard(
        title = "How to Read This",
        description = "Each palace shows how celestial energy distributes across your life areas. The badges below show what each element means:"
    ) {
        Text(
            text = "Elements",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )
        OrbitBadgeRow {
            Element.entries.forEach { element ->
                ElementBadge(element)
            }
        }

        Text(
            text = "Key Directions",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )
        OrbitBadgeRow {
            DirectionBadge("North", Color(0xFF3B82F6))
            DirectionBadge("South", Color(0xFFEF4444))
            DirectionBadge("East", Color(0xFF22C55E))
            DirectionBadge("West", Color(0xFFA1A1AA))
            DirectionBadge("NE", Color(0xFFD97706))
            DirectionBadge("NW", Color(0xFF6366F1))
            DirectionBadge("SE", Color(0xFF10B981))
            DirectionBadge("SW", Color(0xFFC084FC))
        }
    }
}

@Composable
private fun ElementBadge(element: Element) {
    val (color, name) = when (element) {
        Element.WOOD -> Pair(Color(0xFF059669), "Wood 🌲")
        Element.FIRE -> Pair(Color(0xFFDC2626), "Fire 🔥")
        Element.EARTH -> Pair(Color(0xFFD97706), "Earth ⛰️")
        Element.METAL -> Pair(Color(0xFF64748B), "Metal ⚪")
        Element.WATER -> Pair(Color(0xFF0284C7), "Water 💧")
    }

    OrbitTonalBadge(
        text = name,
        icon = Icons.AutoMirrored.Filled.ArrowBack,
        color = color
    )
}

@Composable
private fun DirectionBadge(direction: String, color: Color) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(color.copy(alpha = 0.15f))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = direction,
            style = MaterialTheme.typography.labelMedium,
            color = color
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PalaceCard(position: Int, interpretation: PalaceInterpretation) {
    InfoDetailCard(
        title = interpretation.name,
        subtitle = interpretation.lifeDomain,
        positionLabel = "$position",
        headerBadges = {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OrbitTonalBadge(text = interpretation.direction, icon = Icons.Default.Explore, color = MaterialTheme.colorScheme.tertiary)
                OrbitTonalBadge(text = interpretation.trigram, icon = Icons.AutoMirrored.Filled.ArrowBack, color = MaterialTheme.colorScheme.secondary)
                ElementBadgeForPalace(interpretation.element)
            }
        },
        sections = {
            InfoSection(icon = Icons.Default.Psychology, title = "What This Palace Represents", color = MaterialTheme.colorScheme.primary) {
                Text(text = interpretation.whatItMeans, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.TrendingUp, title = "How It Affects YOUR Life", color = MaterialTheme.colorScheme.primary) {
                Text(text = interpretation.howItAffectsYou, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.CheckCircle, title = "Your Strengths Here", color = Color(0xFF22C55E)) {
                Text(text = interpretation.strengths, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.Warning, title = "Potential Challenges", color = Color(0xFFEF4444)) {
                Text(text = interpretation.challenges, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.AutoAwesome, title = "How to Work With This Energy", color = Color(0xFF6366F1)) {
                Text(text = interpretation.advice, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.primary)
            }
        }
    )
}

@Composable
private fun ElementBadgeForPalace(element: String) {
    val (color, name) = when (element) {
        "Water" -> Pair(Color(0xFF0284C7), "Water 💧")
        "Fire" -> Pair(Color(0xFFDC2626), "Fire 🔥")
        "Earth" -> Pair(Color(0xFFD97706), "Earth ⛰️")
        "Metal" -> Pair(Color(0xFF64748B), "Metal ⚪")
        "Wood" -> Pair(Color(0xFF059669), "Wood 🌲")
        else -> Pair(Color(0xFF64748B), element)
    }

    OrbitTonalBadge(
        text = name,
        icon = Icons.AutoMirrored.Filled.ArrowBack,
        color = color
    )
}

@Composable
private fun HowToReadCard() {
    InfoGuideCard(
        title = "How to Interpret Your Chart",
        bulletPoints = listOf(
            "Look for which palace contains your Day Master - that's your primary life focus",
            "Empty palaces show life areas with less energy - may indicate untapped potential or areas needing growth",
            "Palaces with strong, positive combinations indicate your natural strengths",
            "Palaces with conflict markers (negative stems) show areas requiring conscious attention",
            "The Eight Doors and Nine Deities add nuance - but start with the basic element and position meaning"
        )
    )
}
