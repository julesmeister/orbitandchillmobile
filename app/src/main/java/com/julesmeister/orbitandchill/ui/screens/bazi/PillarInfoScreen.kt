package com.julesmeister.orbitandchill.ui.screens.bazi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.automirrored.filled.TrendingUp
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.service.bazi.PillarDetailedInterpretations
import com.julesmeister.orbitandchill.service.bazi.PillarInterpretation
import com.julesmeister.orbitandchill.ui.components.CardSectionHeader
import com.julesmeister.orbitandchill.ui.components.OrbitBadgeRow
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.WavyDivider
import com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard
import com.julesmeister.orbitandchill.ui.components.common.InfoGuideCard
import com.julesmeister.orbitandchill.ui.components.common.InfoIntroCard
import com.julesmeister.orbitandchill.ui.components.common.InfoSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PillarInfoScreen(
    baziChart: BaziChart,
    onNavigateBack: () -> Unit
) {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Your Four Pillars",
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
                    containerColor = MaterialTheme.colorScheme.background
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
            IntroCard()

            PillarDetailCard(
                interpretation = PillarDetailedInterpretations.getYearPillarInterpretation(baziChart.yearPillar),
                positionLabel = "1",
                pillarColor = baziChart.yearPillar.stem.element.color
            )

            PillarDetailCard(
                interpretation = PillarDetailedInterpretations.getMonthPillarInterpretation(baziChart.monthPillar),
                positionLabel = "2",
                pillarColor = baziChart.monthPillar.stem.element.color
            )

            DayMasterCard(
                interpretation = PillarDetailedInterpretations.getDayPillarInterpretation(baziChart.dayPillar)
            )

            PillarDetailCard(
                interpretation = PillarDetailedInterpretations.getHourPillarInterpretation(baziChart.hourPillar),
                positionLabel = "4",
                pillarColor = baziChart.hourPillar.stem.element.color
            )

            ElementLegendCard()

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun IntroCard() {
    InfoIntroCard(
        title = "How to Read This",
        description = "Your Four Pillars are YOUR specific blueprint. Unlike generic astrology, this tells you EXACTLY how these energies operate in YOUR life."
    ) {
        OrbitBadgeRow {
            OrbitTonalBadge(text = "Stem = Hidden Energy", icon = Icons.Default.AutoAwesome, color = Color(0xFF6366F1))
            OrbitTonalBadge(text = "Branch = Expressed Energy", icon = Icons.Default.Star, color = Color(0xFFEC4899))
            OrbitTonalBadge(text = "Element = Fundamental Nature", icon = Icons.Default.Grass, color = Color(0xFF22C55E))
        }
    }
}

@Composable
private fun PillarDetailCard(
    interpretation: PillarInterpretation,
    positionLabel: String,
    pillarColor: Color
) {
    InfoDetailCard(
        title = interpretation.name,
        subtitle = interpretation.position,
        titleColor = MaterialTheme.colorScheme.primary,
        positionLabel = positionLabel,
        headerBadges = {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OrbitTonalBadge(
                    text = interpretation.branchAnimal,
                    icon = Icons.Default.Star,
                    color = pillarColor
                )
                OrbitTonalBadge(
                    text = interpretation.timeframe,
                    icon = Icons.AutoMirrored.Filled.TrendingUp,
                    color = Color(0xFF6366F1)
                )
            }
        },
        sections = {
            InfoSection(icon = Icons.Default.Psychology, title = "What This Energy Means", color = MaterialTheme.colorScheme.primary) {
                Text(text = interpretation.stemMeaning, style = MaterialTheme.typography.bodyMedium)
                Text(text = interpretation.branchMeaning, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.AutoMirrored.Filled.TrendingUp, title = "How It Affects YOUR Life", color = MaterialTheme.colorScheme.primary) {
                Text(text = interpretation.lifeApplication, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.CheckCircle, title = "Your Natural Strengths", color = Color(0xFF22C55E)) {
                Text(text = interpretation.strengths, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.Warning, title = "Potential Challenges", color = Color(0xFFEF4444)) {
                Text(text = interpretation.challenges, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.AutoAwesome, title = "How to Work With This Energy", color = Color(0xFF6366F1)) {
                Text(text = interpretation.advice, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
            }
        }
    )
}

@Composable
private fun DayMasterCard(
    interpretation: PillarInterpretation
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Day Master - This is YOU",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "THE MOST IMPORTANT PILLAR",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.Bold
                    )
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            CardSectionHeader(icon = Icons.Default.Psychology, title = "What This Energy Means", color = MaterialTheme.colorScheme.primary)
            Text(text = interpretation.stemMeaning, style = MaterialTheme.typography.bodyMedium)
            Text(text = interpretation.branchMeaning, style = MaterialTheme.typography.bodyMedium)

            CardSectionHeader(icon = Icons.AutoMirrored.Filled.TrendingUp, title = "How It Affects YOUR Life", color = MaterialTheme.colorScheme.primary)
            Text(text = interpretation.lifeApplication, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)

            CardSectionHeader(icon = Icons.Default.CheckCircle, title = "Your Natural Strengths", color = Color(0xFF22C55E))
            Text(text = interpretation.strengths, style = MaterialTheme.typography.bodyMedium)

            CardSectionHeader(icon = Icons.Default.Warning, title = "Potential Challenges", color = Color(0xFFEF4444))
            Text(text = interpretation.challenges, style = MaterialTheme.typography.bodyMedium)

            CardSectionHeader(icon = Icons.Default.AutoAwesome, title = "Your Life Path", color = MaterialTheme.colorScheme.primary)
            Text(text = interpretation.advice, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun ElementLegendCard() {
    InfoGuideCard(
        title = "Five Elements",
        icon = Icons.Default.Grass,
        bulletPoints = listOf(
            "Wood - Growth, flexibility, creativity",
            "Fire - Passion, visibility, transformation",
            "Earth - Stability, nourishment, grounding",
            "Metal - Structure, precision, refinement",
            "Water - Flow, intuition, adaptability"
        )
    )
}
