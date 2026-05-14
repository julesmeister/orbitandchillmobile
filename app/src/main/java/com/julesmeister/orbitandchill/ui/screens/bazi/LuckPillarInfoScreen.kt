package com.julesmeister.orbitandchill.ui.screens.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.LuckPillar
import com.julesmeister.orbitandchill.service.bazi.LuckPillarInterpretations
import com.julesmeister.orbitandchill.ui.components.OrbitBadgeRow
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard
import com.julesmeister.orbitandchill.ui.components.common.InfoGuideCard
import com.julesmeister.orbitandchill.ui.components.common.InfoIntroCard
import com.julesmeister.orbitandchill.ui.components.common.InfoSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LuckPillarInfoScreen(
    luckPillars: List<LuckPillar>,
    onNavigateBack: () -> Unit
) {
    val scrollState = rememberScrollState()

    Scaffold(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Your Luck Pillars",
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

            luckPillars.forEachIndexed { index, luckPillar ->
                LuckPillarDetailCard(
                    index = index + 1,
                    interpretation = LuckPillarInterpretations.getLuckPillarInterpretation(luckPillar.ageStart, luckPillar.pillar),
                    pillarColor = luckPillar.pillar.stem.element.color
                )
            }

            GuideCard()

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun IntroCard() {
    val overview = LuckPillarInterpretations.getLuckPillarOverview()
    InfoIntroCard(
        title = overview.title,
        description = overview.description
    ) {
        OrbitBadgeRow {
            OrbitTonalBadge(text = "10-Year Cycles", icon = Icons.Default.TrendingUp, color = Color(0xFF6366F1))
            OrbitTonalBadge(text = "Life Phases", icon = Icons.Default.Psychology, color = Color(0xFF8B5CF6))
            OrbitTonalBadge(text = "Energy Shifts", icon = Icons.Default.AutoAwesome, color = Color(0xFFEC4899))
        }
    }
}

@Composable
private fun LuckPillarDetailCard(
    index: Int,
    interpretation: com.julesmeister.orbitandchill.service.bazi.LuckPillarDetail,
    pillarColor: Color
) {
    InfoDetailCard(
        title = interpretation.name,
        subtitle = interpretation.position,
        titleColor = pillarColor,
        positionLabel = "$index",
        headerBadges = {
            OrbitTonalBadge(text = interpretation.timeframe, icon = Icons.Default.AutoAwesome, color = MaterialTheme.colorScheme.tertiary)
        },
        sections = {
            InfoSection(icon = Icons.Default.Psychology, title = "What This Energy Means", color = MaterialTheme.colorScheme.primary) {
                Text(text = interpretation.stemMeaning, style = MaterialTheme.typography.bodyMedium)
                Text(text = interpretation.branchMeaning, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.TrendingUp, title = "How It Affects YOUR Life", color = MaterialTheme.colorScheme.primary) {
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
private fun GuideCard() {
    InfoGuideCard(
        title = "How Luck Pillars Work",
        icon = Icons.Default.TrendingUp,
        bulletPoints = listOf(
            "Your first luck pillar starts at age 10 (or earlier/later based on birth chart)",
            "Each pillar flows in sequence - forward or backward based on your birth year polarity",
            "Supportive elements (producing your Day Master) bring ease and opportunities",
            "Challenging elements (controlling your Day Master) require conscious effort and growth",
            "When a luck pillar's stem or branch matches your natal chart, that energy is amplified",
            "The transition between luck pillars often brings significant life changes"
        )
    )
}
