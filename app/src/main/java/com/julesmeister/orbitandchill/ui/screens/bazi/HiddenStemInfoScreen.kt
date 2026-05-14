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
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Branch
import com.julesmeister.orbitandchill.data.HiddenStem
import com.julesmeister.orbitandchill.service.bazi.HiddenStemInterpretations
import com.julesmeister.orbitandchill.ui.components.OrbitBadgeRow
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.WavyDivider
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
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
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
        Branch.entries.find { it.chinese == hiddenStem.branch } ?: Branch.ZI,
        position
    )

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
            Text(
                text = "${hiddenStem.branch} ${detail.name.substringAfter(" ")}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "$position Pillar - Hidden Stem: ${hiddenStem.hiddenStem}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            WavyDivider(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f), amplitude = 2.dp, wavelength = 15.dp)

            InfoSection(icon = Icons.Default.Psychology, title = "What This Energy Means", color = MaterialTheme.colorScheme.primary) {
                Text(text = hiddenStem.trait, style = MaterialTheme.typography.bodyMedium)
                Text(text = detail.meaning, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.CheckCircle, title = "Hidden Talents", color = Color(0xFF22C55E)) {
                Text(text = detail.talents, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.Warning, title = "Potential Challenges", color = Color(0xFFEF4444)) {
                Text(text = detail.challenges, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.AutoAwesome, title = "How to Activate This Energy", color = Color(0xFF6366F1)) {
                Text(text = detail.activation, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

@Composable
private fun GuideCard() {
    InfoGuideCard(
        title = "How Hidden Stems Work",
        icon = Icons.Default.Psychology,
        bulletPoints = listOf(
            "Each earthly branch contains 1-3 hidden heavenly stems",
            "The main hidden stem (本气) represents the branch's dominant energy",
            "Secondary stems (中气) add complementary qualities",
            "Residual stems (余气) represent fading energy from the previous season",
            "When a hidden stem appears in your luck pillars or annual pillars, that talent activates",
            "Hidden stems explain why people with the same Day Master can behave very differently"
        )
    )
}
