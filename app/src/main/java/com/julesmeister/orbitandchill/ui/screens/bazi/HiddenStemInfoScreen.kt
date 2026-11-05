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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.Psychology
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Branch
import com.julesmeister.orbitandchill.data.HiddenStem
import com.julesmeister.orbitandchill.service.bazi.HiddenStemInterpretations
import com.julesmeister.orbitandchill.ui.components.OrbitBadgeRow
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.TintedChip
import com.julesmeister.orbitandchill.ui.components.TintedCircleText
import com.julesmeister.orbitandchill.ui.components.TintedItem
import com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard
import com.julesmeister.orbitandchill.ui.components.common.InfoGuideCard
import com.julesmeister.orbitandchill.ui.components.common.InfoIntroCard
import com.julesmeister.orbitandchill.ui.components.common.InfoSection

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HiddenStemInfoScreen(
    hiddenStems: List<HiddenStem>,
    onNavigateBack: () -> Unit
) {
    val scrollState = rememberScrollState()

    val positions = listOf("Year", "Month", "Day", "Hour")

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Your Hidden Stems",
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

            hiddenStems.forEachIndexed { index, hiddenStem ->
                val position = positions.getOrElse(index) { "" }
                HiddenStemDetailCard(
                    hiddenStem = hiddenStem,
                    position = position
                )
            }

            GuideCard()

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun IntroCard() {
    val overview = HiddenStemInterpretations.getHiddenStemOverview()
    InfoIntroCard(
        title = overview.title,
        description = overview.description
    ) {
        OrbitBadgeRow {
            OrbitTonalBadge(text = "Latent Talents", icon = Icons.Default.AutoAwesome, color = Color(0xFF6366F1))
            OrbitTonalBadge(text = "Hidden Drives", icon = Icons.Default.Psychology, color = Color(0xFF8B5CF6))
            OrbitTonalBadge(text = "Untapped Potential", icon = Icons.Default.Grass, color = Color(0xFF22C55E))
        }
    }
}

@Composable
private fun HiddenStemDetailCard(
    hiddenStem: HiddenStem,
    position: String
) {
    val detail = HiddenStemInterpretations.getHiddenStemInterpretation(
        hiddenStem.branch,
        position
    )
    val elementColor = hiddenStem.element.color

    InfoDetailCard(
        title = "${hiddenStem.branch.chinese} ${detail.name.substringAfter(" ")}",
        subtitle = detail.positionMeaning,
        titleColor = elementColor,
        positionLabel = hiddenStem.branch.chinese,
        headerBadges = {
            if (position.isNotEmpty()) {
                OrbitBadgeRow {
                    OrbitTonalBadge(text = "$position Pillar", icon = Icons.Default.Grass, color = elementColor)
                }
            }
        },
        sections = {
            InfoSection(icon = Icons.Default.Psychology, title = "What This Means for You", color = OrbitAccent.Indigo) {
                Text(text = detail.meaning, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.CheckCircle, title = "What Comes Naturally", color = OrbitAccent.Positive) {
                Text(text = detail.talents, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.Warning, title = "Watch Out For", color = OrbitAccent.Negative) {
                Text(text = detail.challenges, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.AutoAwesome, title = "How to Unlock It", color = OrbitAccent.Violet) {
                Text(text = detail.activation, style = MaterialTheme.typography.bodyMedium)
            }

            if (detail.hiddenStems.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    detail.hiddenStems.forEach { stem ->
                        val stemColor = stem.stem.element.color
                        TintedItem(tint = stemColor) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TintedCircleText(text = stem.stem.chinese, tint = stemColor)
                                Text(
                                    text = stem.stem.element.englishName,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = stemColor,
                                    modifier = Modifier.weight(1f)
                                )
                                TintedChip(text = stem.strength, tint = stemColor)
                            }
                        }
                    }
                }
            }
        }
    )
}

@Composable
private fun GuideCard() {
    InfoGuideCard(
        accent = OrbitAccent.Violet,
        title = "How Hidden Stems Work",
        icon = Icons.Default.Psychology,
        bulletPoints = listOf(
            "Each branch hides 1\u20133 heavenly stems beneath the surface",
            "Main stems are dominant; secondary and residual add nuance",
            "Year Pillar: shapes how the world sees you and your ancestry",
            "Month Pillar: drives your career style and social ambitions",
            "Day Pillar: wired into your closest relationships and true self",
            "Hour Pillar: governs your dreams, later life, and your kids",
            "When a hidden stem matches a luck pillar, that talent wakes up"
        )
    )
}
