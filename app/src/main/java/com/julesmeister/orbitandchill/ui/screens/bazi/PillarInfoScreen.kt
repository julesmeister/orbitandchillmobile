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
import androidx.compose.foundation.rememberScrollState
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.Element
import com.julesmeister.orbitandchill.data.Pillar
import com.julesmeister.orbitandchill.data.Stem
import com.julesmeister.orbitandchill.data.Branch
import com.julesmeister.orbitandchill.service.bazi.PillarDetailedInterpretations
import com.julesmeister.orbitandchill.service.bazi.PillarInterpretation

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PillarInfoScreen(
    onNavigateBack: () -> Unit
) {
    val scrollState = rememberScrollState()

    // Demo pillars for illustration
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
            // Understanding the Four Pillars
            IntroCard()

            // Year Pillar
            PillarDetailedCard(
                interpretation = PillarDetailedInterpretations.getYearPillarInterpretation(demoYearPillar),
                position = 1
            )

            // Month Pillar
            PillarDetailedCard(
                interpretation = PillarDetailedInterpretations.getMonthPillarInterpretation(demoMonthPillar),
                position = 2
            )

            // Day Pillar (emphasized)
            DayMasterCard(
                interpretation = PillarDetailedInterpretations.getDayPillarInterpretation(demoDayPillar)
            )

            // Hour Pillar
            PillarDetailedCard(
                interpretation = PillarDetailedInterpretations.getHourPillarInterpretation(demoHourPillar),
                position = 4
            )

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
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "How to Read This",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = """
                    Your Four Pillars are YOUR specific blueprint. Unlike generic astrology, 
                    this tells you EXACTLY how these energies operate in YOUR life.

                    Each pillar contains:
                    • Stem (Heavenly Stem) - The hidden, subtle energy
                    • Branch (Earthly Branch) - The visible, expressed energy
                    • Element - The fundamental nature (Wood, Fire, Earth, Metal, Water)

                    These work together to show how energy moves through your life.
                """.trimIndent(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun PillarDetailedCard(
    interpretation: PillarInterpretation,
    position: Int
) {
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
            // Header with position
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = interpretation.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = interpretation.position,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colorScheme.tertiaryContainer)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = interpretation.timeframe,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }

            // What it means
            SectionTitle("What This Energy Means")
            Text(
                text = interpretation.stemMeaning,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = interpretation.branchMeaning,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // How it affects your life
            SectionTitle("How It Affects YOUR Life")
            Text(
                text = interpretation.lifeApplication,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Your strengths
            SectionTitle("Your Natural Strengths")
            Text(
                text = interpretation.strengths,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Potential challenges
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
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header - Emphasized
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "⭐ ",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = interpretation.name,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        text = "THE MOST IMPORTANT PILLAR - This is YOU",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            // What it means
            SectionTitle("What This Energy Means")
            Text(
                text = interpretation.stemMeaning,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = interpretation.branchMeaning,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // How it affects your life - Emphasized
            SectionTitle("How It Affects YOUR Life")
            Text(
                text = interpretation.lifeApplication,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Your strengths
            SectionTitle("Your Natural Strengths")
            Text(
                text = interpretation.strengths,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Potential challenges
            SectionTitle("Potential Challenges")
            Text(
                text = interpretation.challenges,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // Practical advice - Emphasized
            SectionTitle("Your Life Path")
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
private fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelLarge,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.tertiary
    )
}