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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.data.QimenPosition
import com.julesmeister.orbitandchill.service.qimen.NinePalacesDetailedInterpretations
import com.julesmeister.orbitandchill.service.qimen.PalaceInterpretation
import com.julesmeister.orbitandchill.ui.components.OrbitInfoButton
import com.julesmeister.orbitandchill.ui.components.OrbitStatusBadge
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge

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
            // Introduction with badges
            IntroWithBadges()

            // Each palace with detailed info
            PalaceCard(1, NinePalacesDetailedInterpretations.getPalaceInterpretation(1))
            PalaceCard(2, NinePalacesDetailedInterpretations.getPalaceInterpretation(2))
            PalaceCard(3, NinePalacesDetailedInterpretations.getPalaceInterpretation(3))
            PalaceCard(4, NinePalacesDetailedInterpretations.getPalaceInterpretation(4))
            PalaceCard(5, NinePalacesDetailedInterpretations.getPalaceInterpretation(5))
            PalaceCard(6, NinePalacesDetailedInterpretations.getPalaceInterpretation(6))
            PalaceCard(7, NinePalacesDetailedInterpretations.getPalaceInterpretation(7))
            PalaceCard(8, NinePalacesDetailedInterpretations.getPalaceInterpretation(8))
            PalaceCard(9, NinePalacesDetailedInterpretations.getPalaceInterpretation(9))

            // How to read guide
            HowToReadCard()

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun IntroWithBadges() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Your Personal Qimen Map",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            
            Text(
                text = "Each palace shows how celestial energy distributes across your life areas. The badges below show what each element means:",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            // Element badges
            Text(
                text = "Elements",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Element.entries.forEach { element ->
                    ElementBadge(element)
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Direction badges
            Text(
                text = "Key Directions",
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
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
}

@Composable
private fun ElementBadge(element: Element) {
    val (color, bgColor, name) = when (element) {
        Element.WOOD -> Triple(Color(0xFF059669), Color(0xFF065F46), "Wood 🌲")
        Element.FIRE -> Triple(Color(0xFFDC2626), Color(0xFFB91C1C), "Fire 🔥")
        Element.EARTH -> Triple(Color(0xFFD97706), Color(0xFF92400E), "Earth ⛰️")
        Element.METAL -> Triple(Color(0xFF64748B), Color(0xFF475569), "Metal ⚪")
        Element.WATER -> Triple(Color(0xFF0284C7), Color(0xFF0369A1), "Water 💧")
    }
    
    OrbitStatusBadge(
        text = name,
        color = color,
        containerColor = bgColor.copy(alpha = 0.8f)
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
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header with position and badges
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = interpretation.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = interpretation.lifeDomain,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                // Position number badge
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "$position",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            
            // Key information badges
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OrbitTonalBadge(
                    text = interpretation.direction,
                    icon = Icons.AutoMirrored.Filled.ArrowBack, // Placeholder - would need navigation icon
                    color = MaterialTheme.colorScheme.tertiary
                )
                OrbitTonalBadge(
                    text = interpretation.trigram,
                    icon = Icons.AutoMirrored.Filled.ArrowBack,
                    color = MaterialTheme.colorScheme.secondary
                )
                ElementBadgeForPalace(interpretation.element)
            }
            
            // What it means
            SectionTitle("What This Palace Represents")
            Text(
                text = interpretation.whatItMeans,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            
            // How it affects you
            SectionTitle("How It Affects YOUR Life")
            Text(
                text = interpretation.howItAffectsYou,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            
            // Strengths
            SectionTitle("Your Strengths Here")
            Text(
                text = interpretation.strengths,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            
            // Challenges
            SectionTitle("Potential Challenges")
            Text(
                text = interpretation.challenges,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            
            // Practical advice
            SectionTitle("How to Work With This Energy")
            Text(
                text = interpretation.advice,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun ElementBadgeForPalace(element: String) {
    val (color, bgColor, name) = when (element) {
        "Water" -> Triple(Color(0xFF0284C7), Color(0xFF0369A1), "Water 💧")
        "Fire" -> Triple(Color(0xFFDC2626), Color(0xFFB91C1C), "Fire 🔥")
        "Earth" -> Triple(Color(0xFFD97706), Color(0xFF92400E), "Earth ⛰️")
        "Metal" -> Triple(Color(0xFF64748B), Color(0xFF475569), "Metal ⚪")
        "Wood" -> Triple(Color(0xFF059669), Color(0xFF065F46), "Wood 🌲")
        else -> Triple(Color(0xFF64748B), Color(0xFF475569), element)
    }
    
    OrbitStatusBadge(
        text = name,
        color = color,
        containerColor = bgColor.copy(alpha = 0.8f)
    )
}

@Composable
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.tertiary
    )
}

@Composable
private fun HowToReadCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "How to Interpret Your Chart",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            
            BulletPoint("Look for which palace contains your Day Master - that's your primary life focus")
            BulletPoint("Empty palaces show life areas with less energy - may indicate untapped potential or areas needing growth")
            BulletPoint("Palaces with strong, positive combinations indicate your natural strengths")
            BulletPoint("Palaces with conflict markers (negative stems) show areas requiring conscious attention")
            BulletPoint("The Eight Doors and Nine Deities add nuance - but start with the basic element and position meaning")
        }
    }
}

@Composable
private fun BulletPoint(text: String) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}