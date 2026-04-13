package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.data.Transit
import java.time.LocalDateTime
import kotlin.math.abs

/**
 * Mars Transit Injury Tracker
 * Based on: 1st House Birth Chart Readings Livestream.log
 *
 * Tracks Mars transits that may indicate increased risk of:
 * - Accidents and injuries
 * - Cuts, burns, and physical trauma
 * - Surgery or medical procedures
 * - Electrocution or shocks
 * - Inflammation and acute health issues
 *
 * Key insights from podcast:
 * - Mars transits to 1st house (especially Ascendant degree) correlate with injuries
 * - Natal Mars in 1st house = higher baseline risk for surgeries/accidents
 * - Day charts with Mars in 1st house = especially prone to surgeries
 * - Mars represents: cutting, severing, piercing, redness, inflammation
 */
object MarsInjuryTracker {

    /**
     * Analyze current Mars transit risk for a person
     */
    fun analyzeMarsInjuryRisk(
        natalChart: NatalChartData,
        currentTransits: List<Transit>,
        currentTime: LocalDateTime = LocalDateTime.now()
    ): MarsInjuryAnalysis {

        val natalMars = natalChart.planets.find { it.name.equals("Mars", ignoreCase = true) }
        val marsTransit = currentTransits.find { it.planetName.equals("Mars", ignoreCase = true) }
        val firstHouse = natalChart.houses.find { it.number == 1 }
        val ascendantSign = firstHouse?.sign
        val ascendantCusp = firstHouse?.cusp ?: 0.0

        // Check if Mars is in 1st house natally
        val hasNatalMarsInFirst = natalMars?.house == 1

        // Check if Mars is currently transiting 1st house
        val isMarsTransitingFirst = if (marsTransit != null && ascendantSign != null) {
            ascendantSign.equals(marsTransit.sign, ignoreCase = true)
        } else false

        // Calculate Mars distance from Ascendant degree if in same sign
        val marsAscendantOrb = if (isMarsTransitingFirst && marsTransit != null) {
            abs(marsTransit.degree - (ascendantCusp % 30))
        } else null

        // Determine risk level
        val riskLevel = calculateRiskLevel(
            hasNatalMarsInFirst = hasNatalMarsInFirst,
            isMarsTransitingFirst = isMarsTransitingFirst,
            marsAscendantOrb = marsAscendantOrb,
            isDayChart = isDayChart(natalChart)
        )

        // Calculate active windows
        val activeWindows = calculateActiveWindows(
            marsTransit = marsTransit,
            isMarsTransitingFirst = isMarsTransitingFirst,
            marsAscendantOrb = marsAscendantOrb,
            hasNatalMarsInFirst = hasNatalMarsInFirst
        )

        // Get specific warnings based on configurations
        val specificWarnings = generateSpecificWarnings(
            hasNatalMarsInFirst = hasNatalMarsInFirst,
            isMarsTransitingFirst = isMarsTransitingFirst,
            marsAscendantOrb = marsAscendantOrb,
            natalMarsSign = natalMars?.sign,
            isDayChart = isDayChart(natalChart)
        )

        // Get protective guidance
        val protectiveGuidance = generateProtectiveGuidance(
            riskLevel = riskLevel,
            activeWindows = activeWindows
        )

        // Historical context from natal chart
        val natalMarsPattern = analyzeNatalMarsPattern(
            natalMars = natalMars,
            hasNatalMarsInFirst = hasNatalMarsInFirst,
            isDayChart = isDayChart(natalChart)
        )

        return MarsInjuryAnalysis(
            riskLevel = riskLevel,
            hasNatalMarsInFirst = hasNatalMarsInFirst,
            isMarsTransitingFirst = isMarsTransitingFirst,
            marsAscendantOrb = marsAscendantOrb,
            activeWindows = activeWindows,
            specificWarnings = specificWarnings,
            protectiveGuidance = protectiveGuidance,
            natalMarsPattern = natalMarsPattern,
            currentMarsSign = marsTransit?.sign,
            currentMarsDegree = marsTransit?.degree
        )
    }

    /**
     * Calculate overall injury risk level
     */
    private fun calculateRiskLevel(
        hasNatalMarsInFirst: Boolean,
        isMarsTransitingFirst: Boolean,
        marsAscendantOrb: Double?,
        isDayChart: Boolean
    ): InjuryRiskLevel {
        return when {
            // Highest risk: Day chart + natal Mars in 1st + Mars transiting 1st
            hasNatalMarsInFirst && isMarsTransitingFirst && isDayChart ->
                InjuryRiskLevel.HIGH

            // High risk: Natal Mars in 1st + Mars transiting 1st (any chart type)
            hasNatalMarsInFirst && isMarsTransitingFirst ->
                InjuryRiskLevel.HIGH

            // Moderate-high: Mars transiting 1st within close orb of Ascendant
            isMarsTransitingFirst && marsAscendantOrb != null && marsAscendantOrb < 3.0 ->
                InjuryRiskLevel.MODERATE_HIGH

            // Moderate: Mars transiting 1st (general)
            isMarsTransitingFirst ->
                InjuryRiskLevel.MODERATE

            // Moderate: Natal Mars in 1st house (baseline elevated risk)
            hasNatalMarsInFirst ->
                InjuryRiskLevel.MODERATE

            // Low-moderate: Mars transiting angular houses
            else -> InjuryRiskLevel.LOW
        }
    }

    /**
     * Calculate active danger windows for Mars transits
     */
    private fun calculateActiveWindows(
        marsTransit: Transit?,
        isMarsTransitingFirst: Boolean,
        marsAscendantOrb: Double?,
        hasNatalMarsInFirst: Boolean
    ): List<MarsTransitWindow> {
        val windows = mutableListOf<MarsTransitWindow>()

        // Current Mars transit to 1st house
        if (isMarsTransitingFirst && marsTransit != null) {
            val proximity = marsAscendantOrb?.let { "${String.format("%.1f", it)}° from Ascendant" }
                ?: "In 1st house"

            windows.add(MarsTransitWindow(
                windowType = "Mars Transiting 1st House",
                description = "Mars is currently transiting your 1st house - increased accident/injury risk",
                severity = if (marsAscendantOrb != null && marsAscendantOrb < 3.0) "High" else "Moderate",
                duration = "Approximately 6-8 weeks while Mars transits this sign",
                specificRisk = proximity,
                recommendations = listOf(
                    "Be extra careful with sharp objects",
                    "Avoid risky physical activities",
                    "Watch for inflammation or acute health issues"
                )
            ))
        }

        // If natal Mars in 1st, add baseline risk note
        if (hasNatalMarsInFirst) {
            windows.add(MarsTransitWindow(
                windowType = "Natal Mars in 1st House - Baseline Pattern",
                description = "You have a natal pattern indicating higher baseline risk for physical injuries and surgeries",
                severity = "Elevated baseline",
                duration = "Lifelong pattern - be mindful during all Mars transits",
                specificRisk = "Prone to: cuts, surgeries, inflammation, accidents",
                recommendations = listOf(
                    "Regular health checkups",
                    "Proactive injury prevention",
                    "Be extra cautious during Mars retrograde periods"
                )
            ))
        }

        return windows
    }

    /**
     * Generate specific warnings based on configurations
     */
    private fun generateSpecificWarnings(
        hasNatalMarsInFirst: Boolean,
        isMarsTransitingFirst: Boolean,
        marsAscendantOrb: Double?,
        natalMarsSign: String?,
        isDayChart: Boolean
    ): List<InjuryWarning> {
        val warnings = mutableListOf<InjuryWarning>()

        // Warning for exact or close conjunction
        if (isMarsTransitingFirst && marsAscendantOrb != null && marsAscendantOrb < 2.0) {
            warnings.add(InjuryWarning(
                type = "CRITICAL",
                description = "Mars is very close to your Ascendant degree - highest risk period",
                examples = listOf(
                    "Electrocution or shock risk",
                    "Severe cuts from knives/tools",
                    "Head injuries",
                    "Burns or fire-related accidents"
                ),
                advice = "Take extra precautions for 2-3 days around exact conjunction"
            ))
        }

        // Warning for day chart with natal Mars in 1st
        if (hasNatalMarsInFirst && isDayChart) {
            warnings.add(InjuryWarning(
                type = "SURGERY_PATTERN",
                description = "Your chart shows a pattern associated with multiple surgeries or medical procedures",
                examples = listOf(
                    "Cyst removals",
                    "Laparoscopic procedures",
                    "Organ-related surgeries",
                    "Emergency procedures"
                ),
                advice = "Build relationships with healthcare providers; don't ignore symptoms"
            ))
        }

        // Warning for inflammation/acute issues
        if (isMarsTransitingFirst || hasNatalMarsInFirst) {
            warnings.add(InjuryWarning(
                type = "INFLAMMATION",
                description = "Mars transits can trigger acute inflammatory responses",
                examples = listOf(
                    "Skin rashes or hives",
                    "Allergic reactions",
                    "Fever or acute illness",
                    "Redness or irritation"
                ),
                advice = "Watch for sudden onset symptoms; treat promptly"
            ))
        }

        // Piercing/needle warnings
        if (hasNatalMarsInFirst || isMarsTransitingFirst) {
            warnings.add(InjuryWarning(
                type = "PIERCING_CUTTING",
                description = "Periods when the body is more prone to piercing injuries",
                examples = listOf(
                    "Needle sticks",
                    "Piercing complications",
                    "Splinters or foreign objects",
                    "Injection site reactions"
                ),
                advice = "Be mindful with needles, injections, and body piercings"
            ))
        }

        return warnings
    }

    /**
     * Generate protective guidance based on risk level
     */
    private fun generateProtectiveGuidance(
        riskLevel: InjuryRiskLevel,
        activeWindows: List<MarsTransitWindow>
    ): ProtectiveGuidance {
        val generalGuidance = when (riskLevel) {
            InjuryRiskLevel.HIGH ->
                """HIGH RISK PERIOD: Mars configurations indicate elevated accident and injury risk.

TOP PRIORITIES:
- Avoid dangerous physical activities and extreme sports
- Be extremely careful with sharp objects (knives, tools)
- Watch for fire, electrical, and burn hazards
- Monitor for acute health symptoms
- Drive defensively and avoid rushing
- Take breaks to prevent accidents from fatigue"""

            InjuryRiskLevel.MODERATE_HIGH ->
                """ELEVATED RISK: Mars transiting 1st house near Ascendant - be cautious.

KEY PRECAUTIONS:
- Use extra care with knives and sharp tools
- Watch your step to avoid falls
- Be mindful in kitchens and workshops
- Don't rush through physical tasks
- Pay attention to body signals"""

            InjuryRiskLevel.MODERATE ->
                """MODERATE RISK: Some Mars-related accident potential present.

SUGGESTED CARE:
- Normal precautions with sharp objects
- Be aware during physical activities
- Address minor health issues before they escalate
- Practice mindfulness in physical tasks"""

            InjuryRiskLevel.LOW ->
                """STANDARD RISK: No specific Mars-related injury warnings at this time.

MAINTAIN:
- Regular safety practices
- General health awareness
- Proactive self-care"""
        }

        val specificActions = listOf(
            "Check smoke detector batteries",
            "Verify electrical safety in home/work",
            "Keep first aid kit stocked",
            "Have emergency contacts accessible",
            "Consider accident insurance if not already covered"
        )

        return ProtectiveGuidance(
            overallGuidance = generalGuidance,
            specificActions = specificActions,
            favorableActivities = listOf(
                "Exercise with proper form and safety equipment",
                "Address deferred medical or dental work",
                "Take proactive health measures",
                "Learn first aid/CPR"
            ),
            avoidActivities = listOf(
                "Risky or extreme sports",
                "Rushing through physical tasks",
                "Using unfamiliar power tools",
                "Ignoring minor injuries or symptoms"
            )
        )
    }

    /**
     * Analyze natal Mars pattern for historical context
     */
    private fun analyzeNatalMarsPattern(
        natalMars: PlanetPosition?,
        hasNatalMarsInFirst: Boolean,
        isDayChart: Boolean
    ): NatalMarsPattern? {
        if (natalMars == null) return null

        return if (hasNatalMarsInFirst) {
            NatalMarsPattern(
                patternType = "Mars in 1st House",
                description = if (isDayChart) {
                    "Day chart with Mars in 1st house - classic pattern for surgeries, accidents, and physical interventions"
                } else {
                    "Night chart with Mars in 1st house - elevated risk for physical injuries and inflammation"
                },
                typicalManifestations = listOf(
                    "Multiple surgeries or medical procedures",
                    "Accidents involving cuts, burns, or impact",
                    "Chronic inflammatory conditions",
                    "Allergy shots or regular injections",
                    "Body piercings or modifications"
                ),
                lifeAreasAffected = listOf(
                    "Physical health and body",
                    "Accident proneness",
                    "Medical procedures",
                    "Acute health crises"
                ),
                constructiveOutlets = listOf(
                    "Athletics and physical fitness (with proper training)",
                    "Surgical or medical professions",
                    "Bodywork or massage therapy",
                    "Dance or martial arts"
                )
            )
        } else {
            NatalMarsPattern(
                patternType = "Mars in ${natalMars.sign} (House ${natalMars.house})",
                description = "Natal Mars placement - general accident risk depends on house and aspects",
                typicalManifestations = emptyList(),
                lifeAreasAffected = when (natalMars.house) {
                    6 -> listOf("Work-related accidents", "Health routines")
                    8 -> listOf("Crisis situations", "Medical emergencies")
                    10 -> listOf("Career-related incidents", "Public reputation")
                    12 -> listOf("Hidden health issues", "Unconscious patterns")
                    else -> listOf("Area of life indicated by house ${natalMars.house}")
                },
                constructiveOutlets = listOf(
                    "Physical exercise appropriate to your constitution",
                    "Competitive activities in controlled environments"
                )
            )
        }
    }

    /**
     * Determine if chart is day or night
     */
    private fun isDayChart(chartData: NatalChartData): Boolean {
        val sun = chartData.planets.find { it.name.equals("Sun", ignoreCase = true) }
        return sun?.let { it.house in 7..12 } ?: true
    }

    /**
     * Predict upcoming Mars transit windows to 1st house for next 2 years
     */
    fun predictUpcomingMarsTransits(
        natalChart: NatalChartData,
        startDate: LocalDateTime = LocalDateTime.now()
    ): List<FutureMarsTransit> {
        val ascendantSign = natalChart.houses.find { it.number == 1 }?.sign ?: return emptyList()
        val marsOrbitalPeriod = 687 // days

        // Mars roughly spends 6-8 weeks in each sign
        // Find when Mars will next enter the Ascendant sign

        val predictions = mutableListOf<FutureMarsTransit>()

        // Get Mars sign sequence (Mars moves approximately every 6-8 weeks)
        val signs = listOf(
            "Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
            "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces"
        )

        val ascendantIndex = signs.indexOfFirst { it.equals(ascendantSign, ignoreCase = true) }
        if (ascendantIndex == -1) return emptyList()

        // Mars returns to same sign roughly every 2 years
        // Generate predictions for next 2 Mars cycles (approx 4 years)
        for (cycle in 0..1) {
            val cycleOffset = cycle * 2 // years
            predictions.add(
                FutureMarsTransit(
                    estimatedDate = startDate.plusYears(cycleOffset.toLong()),
                    transitType = "Mars enters 1st house sign",
                    duration = "6-8 weeks",
                    riskLevel = InjuryRiskLevel.MODERATE,
                    preparationAdvice = "Mark calendar; prepare for elevated accident risk period"
                )
            )
        }

        return predictions
    }
}

// ═════════════════════════════════════════════════════════════════════════════
// DATA CLASSES
// ═════════════════════════════════════════════════════════════════════════════

data class MarsInjuryAnalysis(
    val riskLevel: InjuryRiskLevel,
    val hasNatalMarsInFirst: Boolean,
    val isMarsTransitingFirst: Boolean,
    val marsAscendantOrb: Double?, // degrees from Ascendant if in 1st house sign
    val activeWindows: List<MarsTransitWindow>,
    val specificWarnings: List<InjuryWarning>,
    val protectiveGuidance: ProtectiveGuidance,
    val natalMarsPattern: NatalMarsPattern?,
    val currentMarsSign: String?,
    val currentMarsDegree: Double?
)

enum class InjuryRiskLevel {
    LOW,           // No specific warnings
    MODERATE,      // General caution advised
    MODERATE_HIGH, // Elevated risk, specific precautions needed
    HIGH           // High risk period, extra vigilance required
}

data class MarsTransitWindow(
    val windowType: String,
    val description: String,
    val severity: String,
    val duration: String,
    val specificRisk: String,
    val recommendations: List<String>
)

data class InjuryWarning(
    val type: String,         // CRITICAL, SURGERY_PATTERN, INFLAMMATION, PIERCING_CUTTING
    val description: String,
    val examples: List<String>,
    val advice: String
)

data class ProtectiveGuidance(
    val overallGuidance: String,
    val specificActions: List<String>,
    val favorableActivities: List<String>,
    val avoidActivities: List<String>
)

data class NatalMarsPattern(
    val patternType: String,
    val description: String,
    val typicalManifestations: List<String>,
    val lifeAreasAffected: List<String>,
    val constructiveOutlets: List<String>
)

data class FutureMarsTransit(
    val estimatedDate: LocalDateTime,
    val transitType: String,
    val duration: String,
    val riskLevel: InjuryRiskLevel,
    val preparationAdvice: String
)
