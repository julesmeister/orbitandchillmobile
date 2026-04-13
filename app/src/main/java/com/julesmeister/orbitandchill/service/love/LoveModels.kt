package com.julesmeister.orbitandchill.service.love

import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Love Analysis Result containing comprehensive love and relationship insights.
 */
data class LoveResult(
    val venusAnalysis: VenusAnalysis,
    val marsAnalysis: MarsAnalysis,
    val moonAnalysis: MoonLoveAnalysis,
    val house5Analysis: House5Analysis,
    val house7Analysis: House7Analysis,
    val house8Analysis: House8Analysis,
    val junoAnalysis: JunoAnalysis,
    val erosAnalysis: ErosAnalysis,
    val descendantAnalysis: DescendantAnalysis,
    val venusReturnStatus: VenusReturnStatus,
    val marsReturnStatus: MarsReturnStatus,
    val relationshipTiming: RelationshipTiming,
    val loveStyleProfile: LoveStyleProfile,
    val compatibilityIndicators: CompatibilityIndicators,
    val topLoveMatches: List<LoveMatchScore>,
    val rankedQualities: List<LoveQualityScore>, // NEW: Ranked love qualities with scores
    val loveSummary: String,
    val strengths: List<String>,
    val challenges: List<String>,
    val actionSteps: List<String>
)

// ═════════════════════════════════════════════════════════════════════════════
// PLANETARY ANALYSES - Core planets for love
// ═════════════════════════════════════════════════════════════════════════════

data class VenusAnalysis(
    val venusSign: String,
    val venusHouse: Int,
    val venusElement: String,
    val venusMode: String,
    val interpretation: String,
    val loveLanguage: String,
    val attractionStyle: String,
    val relationshipNeeds: String,
    val romanticStrengths: List<String>,
    val romanticChallenges: List<String>,
    val giftGivingStyle: String,
    val aestheticPreferences: String
)

data class MarsAnalysis(
    val marsSign: String,
    val marsHouse: Int,
    val marsElement: String,
    val interpretation: String,
    val desireStyle: String,
    val passionExpression: String,
    val pursuitApproach: String,
    val sexualNature: String,
    val conflictStyle: String,
    val initiativeStyle: String
)

data class MoonLoveAnalysis(
    val moonSign: String,
    val moonHouse: Int,
    val moonElement: String,
    val interpretation: String,
    val emotionalNeeds: String,
    val securityNeeds: String,
    val nurturingStyle: String,
    val comfortLanguage: String,
    val intimacyTriggers: List<String>
)

// ═════════════════════════════════════════════════════════════════════════════
// HOUSE ANALYSES - Relationship houses
// ═════════════════════════════════════════════════════════════════════════════

data class House5Analysis(
    val sign: String,
    val element: String,
    val planetsInHouse: List<String>,
    val rulerPlanet: String,
    val interpretation: String,
    val romanceStyle: String,
    val datingApproach: String,
    val funExpression: String,
    val creativityInLove: String,
    val pleasureSeeking: String,
    // NEW: Deep 5th House Analysis (from podcast)
    val deepAnalysis: House5DeepAnalysis
)

/**
 * Extended 5th House Analysis
 * Source: The Fifth House in Astrology Significations.log
 * Covers: Children, sexuality, creativity, good fortune, joy
 */
data class House5DeepAnalysis(
    // Children & Fertility
    val childrenIndicator: ChildrenIndicator,
    val parentingStyle: String,
    val fertilityBlessings: String,

    // Sexuality & Intimacy
    val sexualNature: String,
    val intimacyApproach: String,
    val pleasureCapacity: String,

    // Creativity & Arts
    val creativeTalents: List<String>,
    val artisticExpression: String,
    val hobbyInterests: String,

    // Good Fortune & Blessings
    val goodFortuneAreas: List<String>,
    val blessingsIndicator: String,
    val auspiciousTiming: String,

    // Social & Friendship
    val friendshipStyle: String,
    val socialEnjoyment: String,

    // Venus Joy significations
    val venusJoyManifestations: List<String>,
    val beautyAppreciation: String,
    val joyCapacity: String
)

data class ChildrenIndicator(
    val hasStrongIndicator: Boolean,
    val likelihood: String, // "High", "Moderate", "Low", "Delayed"
    val numberTendency: String,
    val timingIndicator: String,
    val description: String
)

data class House7Analysis(
    val sign: String,
    val element: String,
    val planetsInHouse: List<String>,
    val rulerPlanet: String,
    val interpretation: String,
    val partnershipStyle: String,
    val commitmentApproach: String,
    val idealPartnerTraits: String,
    val relationshipDynamics: String,
    val marriageIndications: String
)

data class House8Analysis(
    val sign: String,
    val element: String,
    val planetsInHouse: List<String>,
    val rulerPlanet: String,
    val interpretation: String,
    val intimacyDepth: String,
    val transformationStyle: String,
    val sharedResources: String,
    val emotionalBonding: String,
    val crisisHandling: String
)

// ═════════════════════════════════════════════════════════════════════════════
// ASTEROID AND POINT ANALYSES
// ═════════════════════════════════════════════════════════════════════════════

data class JunoAnalysis(
    val junoSign: String,
    val junoHouse: Int,
    val interpretation: String,
    val soulMateIndicators: String,
    val commitmentNeeds: String,
    val marriagePotential: String,
    val partnerCharacteristics: String
)

data class ErosAnalysis(
    val erosSign: String,
    val erosHouse: Int,
    val interpretation: String,
    val eroticNature: String,
    val turnOns: String,
    val seductionStyle: String,
    val passionTriggers: String
)

data class DescendantAnalysis(
    val sign: String,
    val element: String,
    val rulerPlanet: String,
    val interpretation: String,
    val partnerProjection: String,
    val relationshipApproach: String,
    val shadowIntegration: String,
    val othersFirstImpression: String
)

// ═════════════════════════════════════════════════════════════════════════════
// TIMING ANALYSES
// ═════════════════════════════════════════════════════════════════════════════

data class VenusReturnStatus(
    val lastReturnAge: Int,
    val nextReturnAge: Int,
    val yearsUntilNext: Double,
    val interpretation: String,
    val loveTheme: String
)

data class MarsReturnStatus(
    val lastReturnAge: Int,
    val nextReturnAge: Int,
    val yearsUntilNext: Double,
    val interpretation: String,
    val actionTheme: String
)

data class RelationshipTiming(
    val bestTimingForLove: String,
    val currentPhase: String,
    val opportunityWindows: List<LoveTransitWindow>,
    val longTermForecast: String
)

data class LoveTransitWindow(
    val planet: String,
    val aspect: String,
    val timing: String,
    val opportunity: String,
    val action: String
)

// ═════════════════════════════════════════════════════════════════════════════
// STYLE AND COMPATIBILITY
// ═════════════════════════════════════════════════════════════════════════════

data class LoveStyleProfile(
    val primaryStyle: String, // e.g., "Romantic", "Passionate", "Cerebral", "Nurturing"
    val secondaryStyle: String,
    val description: String,
    val idealDate: String,
    val flirtingStyle: String,
    val relationshipPace: String, // "Slow Burn", "Fast and Furious", "Steady"
    val commitmentReadiness: String
)

data class CompatibilityIndicators(
    val bestMatches: List<String>,
    val challengingMatches: List<String>,
    val elementCompatibility: Map<String, Float>,
    val modalityCompatibility: Map<String, Float>
)

data class LoveMatchScore(
    val sign: String,
    val score: Float,
    val description: String,
    val matchingFactors: List<String>
)

/**
 * Ranked love quality with scoring - similar to CareerPathScore
 * Helps users understand which qualities matter most in their love life
 */
data class LoveQualityScore(
    val qualityType: String,        // e.g., "Physical Affection", "Deep Conversations", "Shared Adventures"
    val category: String,           // e.g., "Communication", "Emotional", "Physical", "Intellectual"
    val score: Float,               // 0.0 - 1.0
    val description: String,        // Why this matters for them
    val matchingFactors: List<String>, // Which chart factors contributed to this score
    val importanceRank: Int         // 1 = highest priority for this person
)
