package com.julesmeister.orbitandchill.ui.screens.synastry

import android.webkit.WebView
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.CompatibilityService

/**
 * Compatibility view - displays all compatibility scores (chart moved to Aspects tab)
 */
@Composable
fun CompatibilityView(
    person1: Person,
    person2: Person,
    chart1: NatalChartData,
    chart2: NatalChartData,
    compatibility: CompatibilityService.CompatibilityScore,
    chartSvg: String,
    selectedAspects: Set<String>,
    onAspectsChanged: (Set<String>) -> Unit,
    showChart: Boolean,
    showOverallScore: Boolean,
    showVenus: Boolean,
    showMoon: Boolean,
    showJuno: Boolean,
    showAscDesc: Boolean,
    showFifthHouse: Boolean,
    showBusiness: Boolean,
    showTrust: Boolean,
    showRedFlags: Boolean
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        // Overall compatibility score with progressive loading - ELEGANT NEW DESIGN
        AnimatedVisibility(
            visible = showOverallScore,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            OverallCompatibilityCard(
                overallScore = compatibility.overallScore
            )
        }

        // Detailed scores with progressive loading
        AnimatedVisibility(
            visible = showVenus,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "💕 Venus (Romance)",
                score = compatibility.venusScore,
                description = compatibility.venusDescription,
                details = compatibility.venusDetails,
                color = Color(0xFFE91E63)
            )
        }

        AnimatedVisibility(
            visible = showMoon,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "🌙 Moon (Emotions)",
                score = compatibility.moonScore,
                description = compatibility.moonDescription,
                details = compatibility.moonDetails,
                color = Color(0xFF9C27B0)
            )
        }

        AnimatedVisibility(
            visible = showJuno,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "💍 Juno (Partnership)",
                score = compatibility.junoScore,
                description = compatibility.junoDescription,
                details = compatibility.junoDetails,
                color = Color(0xFF3F51B5)
            )
        }

        AnimatedVisibility(
            visible = showAscDesc,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "✨ Ascendant-Descendant",
                score = compatibility.ascDescScore,
                description = compatibility.ascDescDescription,
                details = compatibility.ascDescDetails,
                color = Color(0xFF00BCD4)
            )
        }

        AnimatedVisibility(
            visible = showFifthHouse,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "🎉 5th House (Fun)",
                score = compatibility.fifthHouseScore,
                description = compatibility.fifthHouseDescription,
                details = compatibility.fifthHouseDetails,
                color = Color(0xFFFF9800)
            )
        }

        // Business compatibility
        AnimatedVisibility(
            visible = showBusiness,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "💼 Business Potential",
                score = compatibility.businessScore,
                description = compatibility.businessDescription,
                details = compatibility.businessDetails,
                color = Color(0xFF607D8B)
            )
        }

        // Trust & loyalty
        AnimatedVisibility(
            visible = showTrust,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            CompatibilityScoreCard(
                title = "🔒 Trust & Loyalty",
                score = compatibility.trustScore,
                description = compatibility.trustDescription,
                details = compatibility.trustDetails,
                color = Color(0xFF4CAF50)
            )
        }

        // Red flags
        AnimatedVisibility(
            visible = showRedFlags,
            enter = fadeIn(animationSpec = tween(durationMillis = 500)) +
                    slideInVertically(
                        initialOffsetY = { it / 3 },
                        animationSpec = tween(durationMillis = 500)
                    )
        ) {
            RedFlagsCard(redFlags = compatibility.redFlags)
        }
    }
}
