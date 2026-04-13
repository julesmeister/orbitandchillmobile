@file:OptIn(ExperimentalLayoutApi::class)

package com.julesmeister.orbitandchill.ui.components.love

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.julesmeister.orbitandchill.service.love.LoveResult

/**
 * Dynamically renders love cards based on calculated importance.
 * Cards are ordered by their importance scores.
 */
@Composable
internal fun DynamicLoveCards(
    loveResult: LoveResult,
    factors: List<LoveFactor>
) {
    factors.forEach { factor ->
        // Render the appropriate card based on factor name
        when {
            factor.name.contains("Venus") -> {
                VenusCard(
                    venusSign = loveResult.venusAnalysis.venusSign,
                    venusHouse = loveResult.venusAnalysis.venusHouse,
                    loveLanguage = loveResult.venusAnalysis.loveLanguage,
                    attractionStyle = loveResult.venusAnalysis.attractionStyle,
                    relationshipNeeds = loveResult.venusAnalysis.relationshipNeeds,
                    giftGivingStyle = loveResult.venusAnalysis.giftGivingStyle
                )
            }
            factor.name.contains("Mars") -> {
                MarsCard(
                    marsSign = loveResult.marsAnalysis.marsSign,
                    marsHouse = loveResult.marsAnalysis.marsHouse,
                    desireStyle = loveResult.marsAnalysis.desireStyle,
                    pursuitApproach = loveResult.marsAnalysis.pursuitApproach,
                    sexualNature = loveResult.marsAnalysis.sexualNature,
                    conflictStyle = loveResult.marsAnalysis.conflictStyle
                )
            }
            factor.name.contains("Moon") -> {
                MoonCard(
                    moonSign = loveResult.moonAnalysis.moonSign,
                    moonHouse = loveResult.moonAnalysis.moonHouse,
                    emotionalNeeds = loveResult.moonAnalysis.emotionalNeeds,
                    securityNeeds = loveResult.moonAnalysis.securityNeeds,
                    comfortLanguage = loveResult.moonAnalysis.comfortLanguage,
                    intimacyTriggers = loveResult.moonAnalysis.intimacyTriggers
                )
            }
            factor.name.contains("7th House") -> {
                House7Card(
                    sign = loveResult.house7Analysis.sign,
                    planets = loveResult.house7Analysis.planetsInHouse,
                    partnershipStyle = loveResult.house7Analysis.partnershipStyle,
                    idealPartnerTraits = loveResult.house7Analysis.idealPartnerTraits,
                    commitmentApproach = loveResult.house7Analysis.commitmentApproach,
                    marriageIndications = loveResult.house7Analysis.marriageIndications
                )
            }
            factor.name.contains("5th House") -> {
                House5Card(
                    sign = loveResult.house5Analysis.sign,
                    planets = loveResult.house5Analysis.planetsInHouse,
                    romanceStyle = loveResult.house5Analysis.romanceStyle,
                    datingApproach = loveResult.house5Analysis.datingApproach,
                    funExpression = loveResult.house5Analysis.funExpression
                )
                // NEW: Deep 5th house analysis (children, sexuality, fortune, Venus joy)
                loveResult.house5Analysis.deepAnalysis?.let { deepAnalysis ->
                    Spacer(modifier = Modifier.height(8.dp))
                    House5DeepAnalysisCard(deepAnalysis = deepAnalysis)
                }
            }
            factor.name.contains("8th House") -> {
                House8Card(
                    sign = loveResult.house8Analysis.sign,
                    planets = loveResult.house8Analysis.planetsInHouse,
                    intimacyDepth = loveResult.house8Analysis.intimacyDepth,
                    transformationStyle = loveResult.house8Analysis.transformationStyle,
                    emotionalBonding = loveResult.house8Analysis.emotionalBonding,
                    sharedResources = loveResult.house8Analysis.sharedResources
                )
            }
            factor.name.contains("Love Style") -> {
                LoveStyleCard(
                    primaryStyle = loveResult.loveStyleProfile.primaryStyle,
                    secondaryStyle = loveResult.loveStyleProfile.secondaryStyle,
                    description = loveResult.loveStyleProfile.description,
                    idealDate = loveResult.loveStyleProfile.idealDate,
                    flirtingStyle = loveResult.loveStyleProfile.flirtingStyle,
                    relationshipPace = loveResult.loveStyleProfile.relationshipPace
                )
            }
            factor.name.contains("Best Matches") -> {
                CompatibilityCard(
                    bestMatches = loveResult.compatibilityIndicators.bestMatches,
                    challengingMatches = loveResult.compatibilityIndicators.challengingMatches,
                    venusSign = loveResult.venusAnalysis.venusSign
                )
            }
        }
    }
}
