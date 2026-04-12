package com.julesmeister.orbitandchill.service.love

// ═════════════════════════════════════════════════════════════════════════════
// DATA CLASSES FOR LOVE CONSTANT STRUCTURES
// These data classes are shared across LoveSignConstants, LoveEmotionalConstants,
// and LoveProfileConstants
// ═════════════════════════════════════════════════════════════════════════════

data class VenusSignData(
    val loveLanguage: String,
    val attractionStyle: String,
    val relationshipNeeds: String,
    val strengths: List<String>,
    val challenges: List<String>,
    val giftGiving: String,
    val aesthetics: String,
    val primaryStrength: String,
    val primaryChallenge: String,
    val summaryPhrase: String
)

data class MarsSignData(
    val desireStyle: String,
    val passionExpression: String,
    val pursuitApproach: String,
    val sexualNature: String,
    val conflictStyle: String,
    val initiativeStyle: String,
    val strength: String,
    val challenge: String,
    val summaryPhrase: String
)

data class MoonLoveData(
    val emotionalNeeds: String,
    val securityNeeds: String,
    val nurturingStyle: String,
    val comfortLanguage: String,
    val intimacyTriggers: List<String>,
    val strength: String,
    val challenge: String,
    val summaryPhrase: String
)

data class House5Data(
    val romanceStyle: String,
    val datingApproach: String,
    val funExpression: String,
    val creativityInLove: String,
    val pleasureSeeking: String
)

data class House7Data(
    val partnershipStyle: String,
    val commitmentApproach: String,
    val idealPartnerTraits: String,
    val relationshipDynamics: String,
    val marriageIndications: String
)

data class LoveStyleProfileData(
    val description: String,
    val idealDate: String,
    val flirtingStyle: String,
    val relationshipPace: String,
    val commitmentReadiness: String
)
