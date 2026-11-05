package com.julesmeister.orbitandchill.ui.screens.bazi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.automirrored.filled.TrendingUp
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
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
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
        containerColor = MaterialTheme.colorScheme.background,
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
            OrbitTonalBadge(text = "10-Year Cycles", icon = Icons.AutoMirrored.Filled.TrendingUp, color = Color(0xFF6366F1))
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
        sections = {
            InfoSection(icon = Icons.Default.Psychology, title = "What This Decade Feels Like", color = OrbitAccent.Indigo) {
                Text(text = interpretation.stemMeaning, style = MaterialTheme.typography.bodyMedium)
                Text(text = interpretation.branchMeaning, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.CheckCircle, title = "What Comes Naturally", color = OrbitAccent.Positive) {
                Text(text = interpretation.strengths, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.Warning, title = "Watch Out For", color = OrbitAccent.Negative) {
                Text(text = interpretation.challenges, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.AutoAwesome, title = "How to Play This Decade", color = OrbitAccent.Violet) {
                Text(text = interpretation.advice, style = MaterialTheme.typography.bodyMedium)
            }
        }
    )
}

@Composable
private fun GuideCard() {
    InfoGuideCard(
        accent = OrbitAccent.Amber,
        title = "How Luck Pillars Work",
        icon = Icons.AutoMirrored.Filled.TrendingUp,
        bulletPoints = listOf(
            "Your first pillar kicks in around age 10 \u2014 exact timing depends on your birth chart",
            "Pillars flow in order (forward or backward) based on your birth year polarity",
            "When a pillar\u2019s element supports your Day Master, things tend to flow easier",
            "When it clashes, you\u2019re in resistance training \u2014 harder, but you come out stronger",
            "If a stem or branch matches your natal chart, that energy gets amplified",
            "Transition years between pillars often shake things up \u2014 expect shift, not stability"
        )
    )
}
