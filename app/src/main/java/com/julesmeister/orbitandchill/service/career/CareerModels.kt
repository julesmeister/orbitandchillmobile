package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Career Analysis Result containing comprehensive career insights.
 */
data class CareerResult(
    val house2: HouseCareerAnalysis,
    val house6: HouseCareerAnalysis,
    val house10: HouseCareerAnalysis,
    val house11: House11Analysis, // NEW
    val careerRuler: CareerRulerAnalysis,
    val planetaryClusters: List<PlanetaryCluster>,
    val elementalProfile: CareerElementalProfile,
    val topCareerPaths: List<CareerPathScore>,
    val workEnvironmentScore: WorkEnvironmentScore,
    val workStyleAnalysis: WorkStyleAnalysis,
    val timingLayer: TimingLayerAnalysis, // NEW
    val moonCareer: MoonCareerAnalysis, // NEW
    val saturnAnalysis: SaturnAnalysis, // NEW
    val partOfFortuneCareer: PartOfFortuneCareer, // NEW
    val jupiterCareer: JupiterCareerAnalysis, // NEW - Tier 2 (Tier 1 if MC ruler)
    // NEW: Podcast-derived extensions
    val saturnCareerHouses: SaturnCareerHousesAnalysis,
    val recoveryCalling: RecoveryCallingAnalysis,
    val careerSummary: String,
    val strengths: List<String>,
    val challenges: List<String>,
    val actionSteps: List<String>
)

data class HouseCareerAnalysis(
    val houseNumber: Int,
    val sign: String,
    val signElement: String,
    val planetsInHouse: List<PlanetPosition>,
    val interpretation: String,
    val careerRelevance: Float
)

data class CareerRulerAnalysis(
    val rulerPlanet: String,
    val modernRuler: String,
    val rulerSign: String,
    val rulerHouse: Int,
    val rulerElement: String,
    val interpretation: String,
    val influenceScore: Float
)

data class PlanetaryCluster(
    val planets: List<String>,
    val house: Int,
    val description: String,
    val careerImpact: Float
)

data class CareerElementalProfile(
    val fire: Float,
    val earth: Float,
    val air: Float,
    val water: Float,
    val dominantElement: String,
    val careerImplication: String
)

data class CareerPathScore(
    val careerType: String,
    val score: Float,
    val description: String,
    val matchingFactors: List<String>
)

data class WorkEnvironmentScore(
    val leadershipPotential: Float,
    val teamworkOrientation: Float,
    val independenceNeed: Float,
    val structurePreference: Float,
    val creativityNeed: Float,
    val socialInteraction: Float
)

data class WorkStyleAnalysis(
    val primaryStyle: String,
    val secondaryStyle: String,
    val description: String,
    val idealRoles: List<String>,
    val contributingFactors: List<String> // What factors contributed to this work style
)

// NEW: Timing Layer Analysis - Saturn Return, Jupiter Return, and transits
data class TimingLayerAnalysis(
    val saturnReturnStatus: SaturnReturnStatus,
    val jupiterReturnStatus: JupiterReturnStatus,
    val activeCareerTransits: List<CareerTransitWindow>,
    val nextOpportunityWindow: String,
    val timingSummary: String
)

data class SaturnReturnStatus(
    val hasOccurred: Boolean,
    val ageAtFirstReturn: Int, // ~29
    val ageAtSecondReturn: Int, // ~59
    val nextReturnAge: Int,
    val yearsUntilNext: Double,
    val interpretation: String,
    val careerPhase: String // "Pre-Mastery", "Mastery Building", "Established Authority"
)

data class JupiterReturnStatus(
    val lastReturnAge: Int,
    val nextReturnAge: Int,
    val yearsUntilNext: Double,
    val interpretation: String,
    val expansionTheme: String
)

data class CareerTransitWindow(
    val planet: String,
    val targetHouse: Int,
    val windowType: String, // "90-day experiment" or "12-month expansion"
    val timing: String,
    val opportunityDescription: String,
    val actionRecommendation: String
)

// NEW: Moon Career Analysis - Emotional security at work
data class MoonCareerAnalysis(
    val moonSign: String,
    val moonHouse: Int,
    val moonElement: String,
    val emotionalNeedsAtWork: String,
    val workEnvironmentSustainability: String,
    val burnoutRiskFactors: List<String>,
    val idealWorkAtmosphere: String
)

// NEW: Saturn House Analysis - Career obstacle and mastery zone
data class SaturnAnalysis(
    val saturnSign: String,
    val saturnHouse: Int,
    val saturnElement: String,
    val earlyCareerObstacle: String,
    val masteryZone: String,
    val ageOfMastery: Int,
    val masteryTrajectory: String,
    val saturnRetrograde: Boolean
)

// NEW: 11th House Analysis - Goals, audience, dreams
data class House11Analysis(
    val sign: String,
    val element: String,
    val planetsInHouse: List<String>,
    val rulerPlanet: String,
    val audienceAndGoals: String,
    val platformPotential: String,
    val communityEngagement: String,
    val modernCareerRelevance: String // For freelancers, creators, entrepreneurs
)

// NEW: Part of Fortune Career Analysis
data class PartOfFortuneCareer(
    val house: Int,
    val sign: String,
    val interpretation: String,
    val careerImplication: String,
    val fortuneArea: String
)

// NEW: Jupiter Career Analysis - House placement (Tier 2 indicator)
data class JupiterCareerAnalysis(
    val jupiterHouse: Int,
    val jupiterSign: String,
    val isCareerRuler: Boolean, // True if MC in Sagittarius/Pisces (Tier 1)
    val tier: String, // "Tier 1" or "Tier 2"
    val houseInterpretation: String,
    val careerExpansionAreas: List<String>,
    val timingRelevance: String,
    val jupiterReturnStatus: JupiterReturnStatus
)

// ═════════════════════════════════════════════════════════════════════════════
// PODCAST-DERIVED EXTENSIONS
// ═════════════════════════════════════════════════════════════════════════════

/**
 * Saturn in Career Houses Analysis
 * Special handling for Saturn in 10th (career) or 6th (work/health)
 * Source: Charlie Sheens Birth Chart.log
 */
data class SaturnCareerHousesAnalysis(
    val saturnInTenth: SaturnInTenthAnalysis?,
    val saturnInSixth: SaturnInSixthAnalysis?,
    val hasCareerHouseSaturn: Boolean,
    val careerTrajectoryPattern: String,
    val publicReputationRisk: String,
    val redemptionArcPotential: String
)

data class SaturnInTenthAnalysis(
    val isNightChart: Boolean,
    val severity: String, // "High", "Moderate", "Mitigated"
    val pattern: String, // "PeakFall", "SteadyClimb", "DelayedSuccess"
    val careerPeakIndicator: String,
    val downfallRisk: String,
    val recoveryPotential: String,
    val guidance: String
)

data class SaturnInSixthAnalysis(
    val workHealthChallenges: String,
    val serviceOrientation: String,
    val dailyRoutineObstacles: String,
    val masteryThroughService: String
)

/**
 * Addiction/Recovery Calling Analysis
 * Saturn-Neptune aspects indicating helping profession potential
 * Source: saturn and neptune.log, Charlie Sheen chart
 */
data class RecoveryCallingAnalysis(
    val hasSaturnNeptuneAspect: Boolean,
    val aspectType: String, // "Conjunction", "Opposition", "Square", "None"
    val vulnerabilityIndicator: String,
    val helpingProfessionPotential: String,
    val treatmentCounselingCalling: String,
    val livedExperienceValue: String,
    val guidance: String
)
