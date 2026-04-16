package com.julesmeister.orbitandchill.ui.components.love

/**
 * Love Cards - Re-exports for backward compatibility
 *
 * This file re-exports all the individual card components that have been split
 * into separate files for better maintainability.
 */

// Re-export all card components
internal fun LoveOverviewCard(
    venusSign: String,
    marsSign: String,
    moonSign: String,
    loveStyle: String,
    summary: String
) = com.julesmeister.orbitandchill.ui.components.love.LoveOverviewCard(
    venusSign, marsSign, moonSign, loveStyle, summary
)

internal fun VenusCard(
    venusSign: String,
    venusHouse: Int,
    loveLanguage: String,
    attractionStyle: String,
    relationshipNeeds: String,
    giftGivingStyle: String
) = com.julesmeister.orbitandchill.ui.components.love.VenusCard(
    venusSign, venusHouse, loveLanguage, attractionStyle, relationshipNeeds, giftGivingStyle
)

internal fun MarsCard(
    marsSign: String,
    marsHouse: Int,
    desireStyle: String,
    pursuitApproach: String,
    sexualNature: String,
    conflictStyle: String
) = com.julesmeister.orbitandchill.ui.components.love.MarsCard(
    marsSign, marsHouse, desireStyle, pursuitApproach, sexualNature, conflictStyle
)

internal fun MoonCard(
    moonSign: String,
    moonHouse: Int,
    emotionalNeeds: String,
    securityNeeds: String,
    comfortLanguage: String,
    intimacyTriggers: List<String>
) = com.julesmeister.orbitandchill.ui.components.love.MoonCard(
    moonSign, moonHouse, emotionalNeeds, securityNeeds, comfortLanguage, intimacyTriggers
)

internal fun House7Card(
    sign: String,
    planets: List<String>,
    partnershipStyle: String,
    idealPartnerTraits: String,
    commitmentApproach: String,
    marriageIndications: String
) = com.julesmeister.orbitandchill.ui.components.love.House7Card(
    sign, planets, partnershipStyle, idealPartnerTraits, commitmentApproach, marriageIndications
)

internal fun House5Card(
    sign: String,
    planets: List<String>,
    romanceStyle: String,
    datingApproach: String,
    funExpression: String
) = com.julesmeister.orbitandchill.ui.components.love.House5Card(
    sign, planets, romanceStyle, datingApproach, funExpression
)

internal fun House8Card(
    sign: String,
    planets: List<String>,
    intimacyDepth: String,
    transformationStyle: String,
    emotionalBonding: String,
    sharedResources: String
) = com.julesmeister.orbitandchill.ui.components.love.House8Card(
    sign, planets, intimacyDepth, transformationStyle, emotionalBonding, sharedResources
)

internal fun LoveStyleCard(
    primaryStyle: String,
    secondaryStyle: String,
    description: String,
    idealDate: String,
    flirtingStyle: String,
    relationshipPace: String
) = com.julesmeister.orbitandchill.ui.components.love.LoveStyleCard(
    primaryStyle, secondaryStyle, description, idealDate, flirtingStyle, relationshipPace
)

internal fun CompatibilityCard(
    bestMatches: List<String>,
    challengingMatches: List<String>,
    venusSign: String
) = com.julesmeister.orbitandchill.ui.components.love.CompatibilityCard(
    bestMatches, challengingMatches, venusSign
)

internal fun LoveStrengthsChallengesCard(
    strengths: List<String>,
    challenges: List<String>
) = com.julesmeister.orbitandchill.ui.components.love.LoveStrengthsChallengesCard(
    strengths, challenges
)

internal fun LoveActionStepsCard(
    actionSteps: List<String>
) = com.julesmeister.orbitandchill.ui.components.love.LoveActionStepsCard(
    actionSteps
)

internal fun LoveCategoryHeader(category: FactorCategory) =
    com.julesmeister.orbitandchill.ui.components.love.LoveCategoryHeader(category)
