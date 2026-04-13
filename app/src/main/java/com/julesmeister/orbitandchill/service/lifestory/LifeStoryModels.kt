package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.service.NatalInsightsService

/**
 * Life Story Data Models
 * Contains all data classes for LifeStory analysis
 */

// ═════════════════════════════════════════════════════════════════════════════
// MAIN RESULT
// ═════════════════════════════════════════════════════════════════════════════

data class LifeStoryResult(
    val natalInsights: NatalInsightsService.NatalInsights,
    val eclipseBirth: EnhancedEclipseInfo?,
    val chartSect: ChartSectInfo,
    val lifeChapters: List<LifeChapter>,
    val narrativeSummary: String,
    val lifeRole: LifeRoleSynthesis.LifeRole,
    val synthesizedThemes: List<LifeRoleSynthesis.SynthesizedTheme>,
    val angularPlanets: AngularPlanetsAnalysis,
    val houseRulerDerivations: List<HouseRulerDerivation>,
    val fateFortuneHouses: FateFortuneAnalysis,
    val uniquePlacements: UniquePlacementsAnalysis,
    val philosophyOrientation: PhilosophyOrientation,
    val enhancedChapters: EnhancedChaptersAnalysis,
    // NEW: Traditional Predictive Techniques
    val essentialDignities: EssentialDignitiesAnalysis,
    val houseRulerPredictions: HouseRulerPredictions,
    val rulerTimelineEvents: List<RulerTimelineEvent>
)

// ═════════════════════════════════════════════════════════════════════════════
// CHART SECT
// ═════════════════════════════════════════════════════════════════════════════

data class ChartSectInfo(
    val isDayChart: Boolean,
    val mostPositivePlanet: String,
    val mostChallengingPlanet: String,
    val sectLight: String, // "Sun" or "Moon"
    val interpretation: String
)

// ═════════════════════════════════════════════════════════════════════════════
// LIFE CHAPTERS
// ═════════════════════════════════════════════════════════════════════════════

data class LifeChapter(
    val age: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val theme: String,
    val planet: String,
    val isPast: Boolean,
    val isCurrent: Boolean,
    val isUpcoming: Boolean
)

// ═════════════════════════════════════════════════════════════════════════════
// ECLIPSE ANALYSIS
// ═════════════════════════════════════════════════════════════════════════════

data class EnhancedEclipseInfo(
    val isEclipseBirth: Boolean,
    val eclipseType: String,
    val daysFromEclipse: Double,
    val interpretation: String,
    val eclipseGuidance: EclipseGuidance? = null
)

data class EclipseGuidance(
    val significantTransits: List<String>,
    val lifeEventPattern: String,
    val eclipseSeasonAdvice: String
)

// ═════════════════════════════════════════════════════════════════════════════
// ANGULAR PLANETS ANALYSIS
// ═════════════════════════════════════════════════════════════════════════════

data class AngularPlanetsAnalysis(
    val angularPlanets: List<AngularPlanetInfo>,
    val mostAngularPlanet: AngularPlanetInfo?,
    val angularHouseSummary: String,
    val lifeVisibility: String
)

data class AngularPlanetInfo(
    val planet: String,
    val house: Int,
    val houseName: String,
    val angularType: String, // "Ascendant", "IC", "Descendant", "Midheaven"
    val interpretation: String,
    val visibilityScore: Int // 1-10, higher = more prominent
)

// ═════════════════════════════════════════════════════════════════════════════
// HOUSE RULER DERIVATIONS
// ═════════════════════════════════════════════════════════════════════════════

data class HouseRulerDerivation(
    val ruledHouse: Int,
    val ruledHouseName: String,
    val rulerPlanet: String,
    val rulerPlacementHouse: Int,
    val rulerPlacementName: String,
    val connectionMeaning: String,
    val lifeManifestation: String
)

// ═════════════════════════════════════════════════════════════════════════════
// FATE VS FORTUNE ANALYSIS
// ═════════════════════════════════════════════════════════════════════════════

data class FateFortuneAnalysis(
    val fortunateHouses: List<FortuneHouseInfo>,
    val challengingHouses: List<FateHouseInfo>,
    val neutralHouses: List<Int>,
    val overallFortunePattern: String,
    val fateAdvice: String
)

data class FortuneHouseInfo(
    val house: Int,
    val houseName: String,
    val planets: List<String>,
    val fortuneType: String,
    val blessingDescription: String
)

data class FateHouseInfo(
    val house: Int,
    val houseName: String,
    val planets: List<String>,
    val challengeType: String,
    val growthDescription: String
)

// ═════════════════════════════════════════════════════════════════════════════
// UNIQUE PLACEMENTS ANALYSIS
// ═════════════════════════════════════════════════════════════════════════════

data class UniquePlacementsAnalysis(
    val hasDistinctiveMarkers: Boolean,
    val uniqueMarkers: List<UniqueMarker>,
    val summary: String,
    val rarityScore: Int // 0-100, higher = more unique
)

data class UniqueMarker(
    val type: String, // "SurrogacySignature", "SurgeryIndicator", "RarePattern", etc.
    val description: String,
    val planetsInvolved: List<String>,
    val house: Int,
    val interpretation: String
)

// ═════════════════════════════════════════════════════════════════════════════
// PHILOSOPHY ORIENTATION
// ═════════════════════════════════════════════════════════════════════════════

data class PhilosophyOrientation(
    val determinismLevel: DeterminismLevel,
    val orientationType: OrientationType,
    val philosophySummary: String,
    val lifeApproach: String,
    val stoicQuote: String,
    val interpretation: String
)

enum class DeterminismLevel {
    COMPLETE, PARTIAL, BALANCED
}

enum class OrientationType {
    SIGNS, CAUSES, MIXED
}

// ═════════════════════════════════════════════════════════════════════════════
// ENHANCED CHAPTERS ANALYSIS
// ═════════════════════════════════════════════════════════════════════════════

data class EnhancedChaptersAnalysis(
    val secondSaturnReturn: SecondSaturnReturnInfo?,
    val lifeReviewPotential: LifeReviewPotential,
    val memoirIndications: MemoirIndications?
)

data class SecondSaturnReturnInfo(
    val age: Int,
    val title: String,
    val themes: List<String>,
    val lifeReviewPrompts: List<String>,
    val publicRevelationPotential: Boolean,
    val guidance: String
)

data class LifeReviewPotential(
    val hasStrongIndicator: Boolean,
    val indicators: List<String>,
    val optimalTiming: String,
    val description: String
)

data class MemoirIndications(
    val hasMemoirPotential: Boolean,
    val mercurySaturnConnection: Boolean,
    val publicStorytellingPotential: String,
    val suggestedApproach: String
)

// ═════════════════════════════════════════════════════════════════════════════
// ESSENTIAL DIGNITIES ANALYSIS
// Traditional Hellenistic/Medieval dignity scoring system
// ═════════════════════════════════════════════════════════════════════════════

data class EssentialDignitiesAnalysis(
    val planetDignities: List<PlanetDignityInfo>,
    val mostDignifiedPlanet: PlanetDignityInfo?,
    val mostChallengedPlanet: PlanetDignityInfo?,
    val dignitySummary: String,
    val predictiveAdvice: String,
    val scoringExplanation: String
)

data class PlanetDignityInfo(
    val planet: String,
    val sign: String,
    val degree: Double,
    val totalScore: Int,
    val dignities: List<DignityEntry>,
    val debilities: List<DignityEntry>,
    val strengthInterpretation: String
)

data class DignityEntry(
    val type: DignityType,
    val score: Int,
    val description: String
)

// ═════════════════════════════════════════════════════════════════════════════
// HOUSE RULER PREDICTIONS
// Traditional predictive techniques from house ruler analysis
// Note: DignityType, AngularType, and RulerCondition are defined in:
// - EssentialDignityModels.kt (DignityType)
// - HouseRulerModels.kt (AngularType, RulerCondition)
// ═════════════════════════════════════════════════════════════════════════════

data class HouseRulerPredictions(
    val thirdHousePrediction: HouseRulerPredictionInfo,
    val seventhHousePrediction: HouseRulerPredictionInfo,
    val ninthHousePrediction: HouseRulerPredictionInfo,
    val eighthHousePrediction: HouseRulerPredictionInfo,
    val otherSignificantRulers: List<HouseRulerPredictionInfo>,
    val summaryPrediction: String,
    val traditionalAdvice: String
)

data class HouseRulerPredictionInfo(
    val ruledHouse: Int,
    val ruledHouseName: String,
    val rulerPlanet: String,
    val rulerPlacement: RulerPlacementInfo,
    val condition: RulerCondition,
    val predictions: List<String>,
    val timingNotes: String,
    val traditionalQuote: String? = null
)

data class RulerPlacementInfo(
    val house: Int,
    val houseName: String,
    val sign: String,
    val dignityScore: Int,
    val angularType: AngularType
)

/**
 * Timeline event for house ruler activation
 */
data class RulerTimelineEvent(
    val age: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val theme: String,
    val significance: Int, // 1-5, higher = more important
    val isPast: Boolean,
    val isCurrent: Boolean,
    val isUpcoming: Boolean,
    val condition: RulerCondition,
    val prediction: String
)

// AngularType and RulerCondition are defined in HouseRulerModels.kt
