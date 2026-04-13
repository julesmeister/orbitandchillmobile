package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Career Podcast Extensions Calculator
 * Additional analyses derived from Chris Brennan's podcast episodes:
 * - Saturn in Career Houses (10th/6th) - Charlie Sheen case study
 * - Addiction/Recovery Calling (Saturn-Neptune) - Betty Ford pattern
 */
object CareerPodcastExtensionsCalculator {

    /**
     * Analyze Saturn in career houses (10th or 6th)
     * Source: Charlie Sheens Birth Chart.log
     */
    fun analyzeSaturnCareerHouses(chartData: NatalChartData, isNightChart: Boolean): SaturnCareerHousesAnalysis {
        val saturn = chartData.planets.find { it.name.equals("Saturn", ignoreCase = true) }

        val saturnInTenth = if (saturn?.house == 10) {
            analyzeSaturnInTenth(saturn, isNightChart, chartData)
        } else null

        val saturnInSixth = if (saturn?.house == 6) {
            analyzeSaturnInSixth(saturn, chartData)
        } else null

        val hasCareerHouseSaturn = saturnInTenth != null || saturnInSixth != null

        return SaturnCareerHousesAnalysis(
            saturnInTenth = saturnInTenth,
            saturnInSixth = saturnInSixth,
            hasCareerHouseSaturn = hasCareerHouseSaturn,
            careerTrajectoryPattern = determineCareerTrajectory(saturnInTenth, saturnInSixth, isNightChart),
            publicReputationRisk = assessReputationRisk(saturnInTenth, isNightChart),
            redemptionArcPotential = assessRedemptionPotential(saturn, isNightChart)
        )
    }

    private fun analyzeSaturnInTenth(
        saturn: com.julesmeister.orbitandchill.data.PlanetPosition,
        isNightChart: Boolean,
        chartData: NatalChartData
    ): SaturnInTenthAnalysis {
        // In night charts, Saturn is the most challenging planet
        // In day charts, Mars is most challenging, Saturn is more manageable
        val severity = if (isNightChart) "High" else "Moderate"

        // Determine pattern based on Saturn's sign and aspects
        val pattern = when {
            saturn.retrograde -> "DelayedSuccess"
            isNightChart -> "PeakFall"
            else -> "SteadyClimb"
        }

        return SaturnInTenthAnalysis(
            isNightChart = isNightChart,
            severity = severity,
            pattern = pattern,
            careerPeakIndicator = buildCareerPeakIndicator(isNightChart),
            downfallRisk = buildDownfallRisk(isNightChart, saturn.retrograde),
            recoveryPotential = buildRecoveryPotential(isNightChart),
            guidance = buildSaturnTenthGuidance(isNightChart, pattern)
        )
    }

    private fun analyzeSaturnInSixth(
        saturn: com.julesmeister.orbitandchill.data.PlanetPosition,
        chartData: NatalChartData
    ): SaturnInSixthAnalysis {
        return SaturnInSixthAnalysis(
            workHealthChallenges = "Saturn in the 6th house indicates that work and health matters may require extra patience and discipline. You may face obstacles in daily routines or feel that service to others comes with significant responsibility.",
            serviceOrientation = "This placement often creates a strong sense of duty toward helping others, particularly through structured, practical service. You may be drawn to roles where you support people through difficult processes.",
            dailyRoutineObstacles = "Daily work routines may feel burdensome at times, or you may experience delays and obstacles in getting work done efficiently. This improves with age and experience.",
            masteryThroughService = "By your 40s, this placement often indicates mastery in service-oriented fields. You become known for reliability, thoroughness, and the ability to handle difficult situations with grace."
        )
    }

    private fun buildCareerPeakIndicator(isNightChart: Boolean): String {
        return if (isNightChart) {
            "You may achieve significant career heights, possibly becoming well-known or highly paid in your field. However, the peak may be followed by challenges that test your relationship with that success."
        } else {
            "Career achievement comes through steady, persistent effort. You're likely to build a solid reputation over time, with recognition coming later in life rather than early."
        }
    }

    private fun buildDownfallRisk(isNightChart: Boolean, isRetrograde: Boolean): String {
        return if (isNightChart) {
            if (isRetrograde) {
                "There's risk of significant career setbacks, often related to personal choices or external circumstances that challenge your position. The retrograde suggests these issues may be revisiting patterns from earlier in life."
            } else {
                "Career peaks may be followed by public challenges or falls from grace. This is not guaranteed but indicates a need for careful management of success and public image."
            }
        } else {
            "In day charts, Saturn in the 10th is more manageable. Challenges tend to come through external circumstances rather than personal choices, and recovery is often possible."
        }
    }

    private fun buildRecoveryPotential(isNightChart: Boolean): String {
        return if (isNightChart) {
            "Recovery and redemption arcs are possible, often involving public acknowledgment of mistakes and a demonstration of learned wisdom. Many with this placement find their greatest impact comes from sharing what they've learned from failures."
        } else {
            "Recovery from career setbacks tends to be steady and built on demonstrated reliability. Your reputation rebuilds through consistent, responsible action over time."
        }
    }

    private fun buildSaturnTenthGuidance(isNightChart: Boolean, pattern: String): String {
        return when (pattern) {
            "PeakFall" -> "If you achieve significant career success, consider building a strong support system and ethical foundation. The height of success can be maintained through humility and service. If setbacks occur, know that wisdom gained can become your greatest contribution."
            "DelayedSuccess" -> "Your career path may not follow a conventional timeline. Trust the process and know that achievements coming later in life often prove more durable and meaningful."
            else -> "Build your career on solid, ethical foundations. Saturn in the 10th rewards integrity, persistence, and taking responsibility — especially in public or leadership roles."
        }
    }

    private fun determineCareerTrajectory(
        saturnInTenth: SaturnInTenthAnalysis?,
        saturnInSixth: SaturnInSixthAnalysis?,
        isNightChart: Boolean
    ): String {
        return when {
            saturnInTenth != null && isNightChart -> "Peak and valley pattern possible — significant achievements followed by tests that build wisdom"
            saturnInTenth != null && !isNightChart -> "Steady climb with late recognition — persistence rewarded over time"
            saturnInSixth != null -> "Service-oriented path with mastery through daily dedication"
            else -> "Standard career development pattern"
        }
    }

    private fun assessReputationRisk(saturnInTenth: SaturnInTenthAnalysis?, isNightChart: Boolean): String {
        return when {
            saturnInTenth != null && isNightChart -> "Higher risk period during career peaks — maintain ethical foundations and support systems"
            saturnInTenth != null && !isNightChart -> "Moderate risk — challenges tend to come from external circumstances rather than personal choices"
            else -> "Standard reputation management applies"
        }
    }

    private fun assessRedemptionPotential(
        saturn: com.julesmeister.orbitandchill.data.PlanetPosition?,
        isNightChart: Boolean
    ): String {
        return if (saturn != null && isNightChart) {
            "Strong potential for wisdom and mentorship after challenges. Your lived experience becomes valuable for guiding others."
        } else {
            "Redemption comes through demonstrated responsibility and consistent ethical action over time."
        }
    }

    /**
     * Analyze Saturn-Neptune aspects for addiction/recovery calling potential
     * Source: saturn and neptune.log (Betty Ford case study)
     */
    fun analyzeRecoveryCalling(chartData: NatalChartData): RecoveryCallingAnalysis {
        val saturn = chartData.planets.find { it.name.equals("Saturn", ignoreCase = true) }
        val neptune = chartData.planets.find { it.name.equals("Neptune", ignoreCase = true) }

        if (saturn == null || neptune == null) {
            return RecoveryCallingAnalysis(
                hasSaturnNeptuneAspect = false,
                aspectType = "None",
                vulnerabilityIndicator = "No specific Saturn-Neptune pattern indicated",
                helpingProfessionPotential = "Standard helping capacity",
                treatmentCounselingCalling = "Not specifically indicated",
                livedExperienceValue = "Personal experience valuable but not central to career calling",
                guidance = "Follow general career indicators in your chart."
            )
        }

        val separation = calculateAngularSeparation(saturn.longitude, neptune.longitude)
        val hasAspect = separation < 10.0 || abs(separation - 180.0) < 10.0 || abs(separation - 90.0) < 10.0

        val aspectType = when {
            separation < 10.0 -> "Conjunction"
            abs(separation - 180.0) < 10.0 -> "Opposition"
            abs(separation - 90.0) < 10.0 -> "Square"
            else -> "None"
        }

        return if (hasAspect) {
            RecoveryCallingAnalysis(
                hasSaturnNeptuneAspect = true,
                aspectType = aspectType,
                vulnerabilityIndicator = buildVulnerabilityIndicator(aspectType, saturn.house),
                helpingProfessionPotential = buildHelpingPotential(aspectType),
                treatmentCounselingCalling = buildCounselingCalling(aspectType, saturn.house),
                livedExperienceValue = buildLivedExperienceValue(aspectType),
                guidance = buildRecoveryGuidance(aspectType, saturn.house)
            )
        } else {
            RecoveryCallingAnalysis(
                hasSaturnNeptuneAspect = false,
                aspectType = "None",
                vulnerabilityIndicator = "No specific Saturn-Neptune pattern indicated",
                helpingProfessionPotential = "Standard capacity for helping others",
                treatmentCounselingCalling = "Not specifically highlighted in chart",
                livedExperienceValue = "Personal experiences add value but aren't central career theme",
                guidance = "Focus on other career indicators in your chart."
            )
        }
    }

    private fun buildVulnerabilityIndicator(aspectType: String, saturnHouse: Int): String {
        val baseVulnerability = when (aspectType) {
            "Conjunction" -> "High sensitivity to escapist patterns, boundaries may dissolve under stress"
            "Opposition" -> "Tension between structure and escape, may swing between control and release"
            "Square" -> "Friction between responsibilities and desire to transcend, addictive patterns as coping"
            else -> "Standard vulnerability patterns"
        }

        val houseAddendum = when (saturnHouse) {
            12 -> " — especially in private, hidden ways"
            6 -> " — possibly manifesting through work stress or health issues"
            10 -> " — potentially affecting public reputation and career"
            8 -> " — possibly through crises or shared resources"
            else -> ""
        }

        return baseVulnerability + houseAddendum
    }

    private fun buildHelpingPotential(aspectType: String): String {
        return when (aspectType) {
            "Conjunction" -> "Exceptional capacity for helping others through difficult transitions. You understand both structure and dissolution, making you effective with people in crisis."
            "Opposition" -> "Strong ability to see both sides of recovery — the desire for freedom and the need for boundaries. Good for mediation and counseling roles."
            "Square" -> "Powerful potential for transformation work. The tension you navigate can become fuel for helping others through their own stuck patterns."
            else -> "Standard helping capacity"
        }
    }

    private fun buildCounselingCalling(aspectType: String, saturnHouse: Int): String {
        val baseCalling = when (aspectType) {
            "Conjunction" -> "Strong calling toward addiction treatment, recovery counseling, or therapeutic roles"
            "Opposition" -> "Natural capacity for counseling, especially helping people find balance"
            "Square" -> "Potential for transformative work, helping others break through barriers"
            else -> "Standard counseling potential"
        }

        val specialization = when (saturnHouse) {
            12 -> " — particularly suited for behind-the-scenes treatment work"
            6 -> " — excellent for health and wellness counseling"
            10 -> " — may build public reputation in recovery/treatment fields"
            9 -> " — potential for teaching or publishing about recovery"
            else -> ""
        }

        return baseCalling + specialization
    }

    private fun buildLivedExperienceValue(aspectType: String): String {
        return when (aspectType) {
            "Conjunction" -> "Your personal experiences with struggle and recovery become your greatest professional asset. Lived experience is central to your helping capacity."
            "Opposition" -> "The journey between opposing forces in your life adds depth to your understanding of others' struggles."
            "Square" -> "Working through your own tensions and challenges builds expertise that helps others navigate similar patterns."
            else -> "Personal experience adds authenticity but isn't required for effectiveness"
        }
    }

    private fun buildRecoveryGuidance(aspectType: String, saturnHouse: Int): String {
        val baseGuidance = "This placement indicates significant potential for helping others through recovery and transformation. "

        val specificGuidance = when (aspectType) {
            "Conjunction" -> "Consider training in addiction counseling, social work, or therapeutic fields. Your chart suggests this work would be deeply fulfilling."
            "Opposition" -> "You may excel at helping people find middle ground and balance. Coaching, mediation, or counseling could suit you."
            "Square" -> "The challenges you navigate can become the foundation for helping others. Consider peer support, advocacy, or transformative coaching."
            else -> ""
        }

        val houseGuidance = when (saturnHouse) {
            12 -> " Behind-the-scenes work in treatment facilities may appeal to you."
            6 -> " Health and wellness fields, especially daily practice settings, could be ideal."
            10 -> " You may build a public reputation as an expert in recovery or treatment."
            9 -> " Teaching, writing, or international work in recovery fields may call to you."
            else -> ""
        }

        return baseGuidance + specificGuidance + houseGuidance
    }

    private fun calculateAngularSeparation(long1: Double, long2: Double): Double {
        var diff = abs(long1 - long2)
        if (diff > 180) diff = 360 - diff
        return diff
    }
}
