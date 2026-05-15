package com.julesmeister.orbitandchill.ui.screens.synastry

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.*
import com.julesmeister.orbitandchill.service.bazi.BaziCompatibilityInterpretations
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.window.core.layout.WindowWidthSizeClass
import com.julesmeister.orbitandchill.data.BaziChart
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.BaziCompatibilityService

/**
 * Synastry Bazi View - Side by side comparison of two people's Bazi Four Pillars
 * with comprehensive energetic compatibility analysis.
 */
@Composable
fun SynastryBaziView(
    person1: Person,
    person2: Person,
    modifier: Modifier = Modifier
) {
    val windowAdaptiveInfo = currentWindowAdaptiveInfo()
    val isTabletOrWide = windowAdaptiveInfo.windowSizeClass.windowWidthSizeClass != WindowWidthSizeClass.COMPACT

    val chart1 = androidx.compose.runtime.remember(person1) {
        com.julesmeister.orbitandchill.service.BaziCalculationService.calculateChart(person1.birthDateTime, person1.timezone)
    }
    val chart2 = androidx.compose.runtime.remember(person2) {
        com.julesmeister.orbitandchill.service.BaziCalculationService.calculateChart(person2.birthDateTime, person2.timezone)
    }
    val compatibility = androidx.compose.runtime.remember(chart1, chart2) {
        BaziCompatibilityService.calculateCompatibility(chart1, chart2, person1.name, person2.name)
    }

    Column(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Main Overall Harmony Card
        OverallBaziCompatibilityCard(
            score = compatibility.overallScore
        )
        
        // Priority Guide
        BaziPriorityGuideCard()
        
        // Charts display
        if (isTabletOrWide) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                BaziPersonCard(person1, chart1, Modifier.weight(1f))
                BaziPersonCard(person2, chart2, Modifier.weight(1f))
            }
        } else {
            BaziPersonCard(person1, chart1, Modifier.fillMaxWidth())
            BaziPersonCard(person2, chart2, Modifier.fillMaxWidth())
        }
        
        // Detailed breakdown cards
        BaziScoreCard(compatibility.elementHarmony, Icons.Default.Balance, Color(0xFF9C27B0))
        BaziScoreCard(compatibility.spousePalaceCompatibility, Icons.Default.Home, Color(0xFF4338CA))
        BaziScoreCard(compatibility.dayMasterCompatibility, Icons.Default.Person, Color(0xFFE91E63))
        BaziScoreCard(compatibility.attractionFactor, Icons.Default.Favorite, Color(0xFFFF6B9D))
        BaziScoreCard(compatibility.destinyAlignment, Icons.Default.Map, Color(0xFF00BCD4))
        BaziScoreCard(compatibility.growthPotential, Icons.AutoMirrored.Filled.TrendingUp, Color(0xFF4CAF50))
        
        // Strengths and Challenges
        BaziInsightsCard(
            title = "Key Strengths",
            items = compatibility.keyStrengths,
            icon = Icons.Default.CheckCircle,
            color = Color(0xFF00897B)
        )
        
        BaziInsightsCard(
            title = "Potential Challenges",
            items = compatibility.potentialChallenges,
            icon = Icons.Default.Warning,
            color = Color(0xFFE53935)
        )
        
        // Relationship Advice
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Relationship Advice",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = compatibility.advice,
                    style = MaterialTheme.typography.bodyLarge,
                    lineHeight = 24.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}
