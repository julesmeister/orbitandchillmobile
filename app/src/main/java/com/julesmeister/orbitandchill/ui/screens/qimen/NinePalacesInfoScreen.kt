package com.julesmeister.orbitandchill.ui.screens.qimen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Star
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
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.QimenChart
import com.julesmeister.orbitandchill.service.qimen.QimenInterpretations
import com.julesmeister.orbitandchill.service.qimen.QimenPalacePersonalizationService
import com.julesmeister.orbitandchill.ui.components.OrbitAccent
import com.julesmeister.orbitandchill.ui.components.OrbitTonalBadge
import com.julesmeister.orbitandchill.ui.components.common.InfoDetailCard
import com.julesmeister.orbitandchill.ui.components.common.InfoGuideCard
import com.julesmeister.orbitandchill.ui.components.common.InfoIntroCard
import com.julesmeister.orbitandchill.ui.components.common.InfoSection

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun NinePalacesInfoScreen(
    qimenChart: QimenChart,
    showChinese: Boolean = false,
    onNavigateBack: () -> Unit
) {
    val scrollState = rememberScrollState()
    val signature = remember(qimenChart) {
        QimenPalacePersonalizationService.getChartSignature(qimenChart)
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Your Nine Palaces Reading",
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
            ChartSignatureCard(signature, qimenChart, showChinese)

            (1..9).forEach { position ->
                val reading = QimenPalacePersonalizationService.getPersonalizedReading(qimenChart, position)
                PersonalizedPalaceCard(reading, showChinese)
            }

            HowToReadCard()

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ChartSignatureCard(
    signature: QimenPalacePersonalizationService.ChartSignature,
    qimenChart: QimenChart,
    showChinese: Boolean
) {
    InfoIntroCard(
        title = "Your Chart Signature",
        description = signature.overallTheme
    ) {
        InfoSection(icon = Icons.Default.Star, title = "Your Life Theme", color = OrbitAccent.Indigo) {
            Text(text = signature.overallTheme, style = MaterialTheme.typography.bodyMedium)
        }

        InfoSection(icon = Icons.Default.AutoAwesome, title = "Key Strength", color = OrbitAccent.Positive) {
            Text(text = signature.keyStrength, style = MaterialTheme.typography.bodyMedium)
        }

        InfoSection(icon = Icons.Default.Warning, title = "Blind Spot", color = OrbitAccent.Negative) {
            Text(text = signature.blindSpot, style = MaterialTheme.typography.bodyMedium)
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Dominant Element",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = signature.dominantElement,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = OrbitAccent.Indigo
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "Chart Type",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${if (qimenChart.isYangDun) "Yang" else "Yin"} Dun, Ju ${qimenChart.juNumber}",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = OrbitAccent.Indigo
                )
            }
        }

        Text(
            text = signature.dominantElementDescription,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Text(
            text = signature.lifeAdvice,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = OrbitAccent.Indigo
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PersonalizedPalaceCard(
    reading: QimenPalacePersonalizationService.PersonalizedPalaceReading,
    showChinese: Boolean
) {
    val directionText = QimenInterpretations.Translations.getDirection(
        when (reading.position) {
            1 -> "北"
            2 -> "西南"
            3 -> "东"
            4 -> "东南"
            5 -> "中"
            6 -> "西北"
            7 -> "西"
            8 -> "东北"
            9 -> "南"
            else -> ""
        },
        showChinese
    )

    val starText = QimenInterpretations.Translations.getStar(reading.star, showChinese)
    val doorText = QimenInterpretations.Translations.getDoor(reading.door, showChinese)
    val godText = QimenInterpretations.Translations.getGod(reading.god, showChinese)
    val heavenStemText = QimenInterpretations.Translations.getStem(reading.heavenStem, showChinese)
    val earthStemText = QimenInterpretations.Translations.getStem(reading.earthStem, showChinese)

    val favorabilityLabel = if (reading.isFavorable) "Favorable" else "Challenging"
    val favorabilityColor = if (reading.isFavorable) OrbitAccent.Positive else OrbitAccent.Negative

    InfoDetailCard(
        title = "Palace ${reading.position}: ${reading.palaceName} ($directionText)",
        subtitle = "${reading.lifeDomain} • Score: ${String.format("%.1f", reading.palaceScore)}/10 • $favorabilityLabel",
        titleColor = favorabilityColor,
        positionLabel = "${reading.position}",
        headerBadges = {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OrbitTonalBadge(text = starText, icon = Icons.Default.AutoAwesome, color = OrbitAccent.Indigo)
                OrbitTonalBadge(text = doorText, icon = Icons.AutoMirrored.Filled.TrendingUp, color = OrbitAccent.Teal)
                OrbitTonalBadge(text = godText, icon = Icons.Default.Psychology, color = OrbitAccent.Violet)
                OrbitTonalBadge(text = "$heavenStemText / $earthStemText", icon = Icons.Default.Star, color = OrbitAccent.Amber)
            }
        },
        sections = {
            InfoSection(icon = Icons.Default.Psychology, title = "Your Energy Configuration", color = OrbitAccent.Indigo) {
                Text(text = reading.energySummary, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.AutoMirrored.Filled.TrendingUp, title = "How This Shows Up in Your Life", color = OrbitAccent.Sky) {
                Text(text = reading.realLifeImpact, style = MaterialTheme.typography.bodyMedium)
            }
            InfoSection(icon = Icons.Default.CheckCircle, title = "What to Do About It", color = OrbitAccent.Positive) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    reading.actionableAdvice.forEach { advice ->
                        Text(text = "• $advice", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            InfoSection(icon = Icons.Default.Warning, title = "Watch Out For", color = OrbitAccent.Negative) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    reading.cautionAreas.forEach { caution ->
                        Text(text = "• $caution", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            InfoSection(icon = Icons.Default.AutoAwesome, title = "Best Timing", color = OrbitAccent.Violet) {
                Text(text = reading.timingGuidance, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            }
        }
    )
}

@Composable
private fun HowToReadCard() {
    InfoGuideCard(
        accent = OrbitAccent.Sky,
        title = "How to Use This Reading",
        bulletPoints = listOf(
            "Your Chart Signature at the top synthesizes your entire chart into one theme",
            "Each palace shows the exact star, door, god, and stem combination in YOUR chart",
            "Favorable palaces (green) support your efforts - act with confidence there",
            "Challenging palaces (red) need strategy over force - plan before acting",
            "The stem pair (Heaven / Earth) shows the specific interaction in each palace",
            "Action steps reference your actual configuration, not generic advice",
            "Revisit monthly as transits shift palace energies over time"
        )
    )
}
