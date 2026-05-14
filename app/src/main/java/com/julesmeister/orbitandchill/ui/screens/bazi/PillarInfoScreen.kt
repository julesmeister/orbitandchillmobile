package com.julesmeister.orbitandchill.ui.screens.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Branch
import com.julesmeister.orbitandchill.data.Element
import com.julesmeister.orbitandchill.data.Pillar
import com.julesmeister.orbitandchill.data.Stem
import com.julesmeister.orbitandchill.service.bazi.PillarDetailedInterpretations
import com.julesmeister.orbitandchill.service.bazi.PillarInterpretation
import com.julesmeister.orbitandchill.ui.components.OrbitBadgeRow
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.SectionHeader
import com.julesmeister.orbitandchill.ui.components.WavyDivider

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PillarInfoScreen(
    onNavigateBack: () -> Unit
) {
    val scrollState = rememberScrollState()

    val demoYearPillar = remember { Pillar(Stem.JIA_YANG, Branch.CHEN) }
    val demoMonthPillar = remember { Pillar(Stem.DING_YIN, Branch.WU) }
    val demoDayPillar = remember { Pillar(Stem.WU_YANG, Branch.XU) }
    val demoHourPillar = remember { Pillar(Stem.REN_YANG, Branch.HAI) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "The Four Pillars Explained",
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
            IntroCard()

            PillarDetailedCard(
                interpretation = PillarDetailedInterpretations.getYearPillarInterpretation(demoYearPillar),
                position = 1,
                pillarColor = Color(0xFF6366F1)
            )

            PillarDetailedCard(
                interpretation = PillarDetailedInterpretations.getMonthPillarInterpretation(demoMonthPillar),
                position = 2,
                pillarColor = Color(0xFF8B5CF6)
            )

            DayMasterCard(
                interpretation = PillarDetailedInterpretations.getDayPillarInterpretation(demoDayPillar)
            )

            PillarDetailedCard(
                interpretation = PillarDetailedInterpretations.getHourPillarInterpretation(demoHourPillar),
                position = 4,
                pillarColor = Color(0xFFF59E0B)
            )

            ElementLegendCard()

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun IntroCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OrbitTonalBadge(
                text = "How to Read This",
                icon = Icons.Default.Psychology,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Your Four Pillars are YOUR specific blueprint. Unlike generic astrology, this tells you EXACTLY how these energies operate in YOUR life.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            WavyDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)
            OrbitBadgeRow {
                OrbitTonalBadge(
                    text = "Stem = Hidden Energy",
                    icon = Icons.Default.AutoAwesome,
                    color = Color(0xFF6366F1)
                )
                OrbitTonalBadge(
                    text = "Branch = Expressed Energy",
                    icon = Icons.Default.Star,
                    color = Color(0xFFEC4899)
                )
                OrbitTonalBadge(
                    text = "Element = Fundamental Nature",
                    icon = Icons.Default.Grass,
                    color = Color(0xFF22C55E)
                )
            }
        }
    }
}

@Composable
private fun PillarDetailedCard(
    interpretation: PillarInterpretation,
    position: Int,
    pillarColor: Color
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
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
                    OrbitTonalBadge(
                        text = interpretation.name,
                        icon = Icons.Default.Star,
                        color = pillarColor
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = interpretation.position,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                OrbitTonalBadge(
                    text = interpretation.timeframe,
                    icon = Icons.Default.AutoAwesome,
                    color = Color(0xFF6366F1)
                )
            }

            SectionHeader(icon = Icons.Default.Psychology, title = "What This Energy Means")
            Text(text = interpretation.stemMeaning, style = MaterialTheme.typography.bodyMedium)
            Text(text = interpretation.branchMeaning, style = MaterialTheme.typography.bodyMedium)

            SectionHeader(icon = Icons.Default.TrendingUp, title = "How It Affects YOUR Life")
            Text(text = interpretation.lifeApplication, style = MaterialTheme.typography.bodyMedium)

            SectionHeader(icon = Icons.Default.CheckCircle, title = "Your Natural Strengths")
            Text(text = interpretation.strengths, style = MaterialTheme.typography.bodyMedium)

            SectionHeader(icon = Icons.Default.Warning, title = "Potential Challenges")
            Text(text = interpretation.challenges, style = MaterialTheme.typography.bodyMedium)

            SectionHeader(icon = Icons.Default.AutoAwesome, title = "How to Work With This Energy")
            Text(
                text = interpretation.advice,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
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
            OrbitTonalBadge(
                text = "⭐ Day Master - This is YOU",
                icon = Icons.Default.Star,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "THE MOST IMPORTANT PILLAR",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.error,
                fontWeight = FontWeight.Bold
            )

            SectionHeader(icon = Icons.Default.Psychology, title = "What This Energy Means")
            Text(text = interpretation.stemMeaning, style = MaterialTheme.typography.bodyMedium)
            Text(text = interpretation.branchMeaning, style = MaterialTheme.typography.bodyMedium)

            SectionHeader(icon = Icons.Default.TrendingUp, title = "How It Affects YOUR Life")
            Text(
                text = interpretation.lifeApplication,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )

            SectionHeader(icon = Icons.Default.CheckCircle, title = "Your Natural Strengths")
            Text(text = interpretation.strengths, style = MaterialTheme.typography.bodyMedium)

            SectionHeader(icon = Icons.Default.Warning, title = "Potential Challenges")
            Text(text = interpretation.challenges, style = MaterialTheme.typography.bodyMedium)

            SectionHeader(icon = Icons.Default.AutoAwesome, title = "Your Life Path")
            Text(
                text = interpretation.advice,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
private fun ElementLegendCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ),
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OrbitTonalBadge(
                text = "Five Elements",
                icon = Icons.Default.Grass,
                color = Color(0xFF22C55E)
            )
            OrbitBadgeRow {
                OrbitTonalBadge(text = "Wood", icon = Icons.Default.Grass, color = Color(0xFF22C55E))
                OrbitTonalBadge(text = "Fire", icon = Icons.Default.LocalFireDepartment, color = Color(0xFFEF4444))
                OrbitTonalBadge(text = "Earth", icon = Icons.Default.Landscape, color = Color(0xFFEAB308))
                OrbitTonalBadge(text = "Metal", icon = Icons.Default.Memory, color = Color(0xFF9CA3AF))
                OrbitTonalBadge(text = "Water", icon = Icons.Default.AcUnit, color = Color(0xFF3B82F6))
            }
            WavyDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)
            Text(
                text = "Each element represents a fundamental energy type. Your chart shows how these energies interact to shape your personality, strengths, and life path.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


