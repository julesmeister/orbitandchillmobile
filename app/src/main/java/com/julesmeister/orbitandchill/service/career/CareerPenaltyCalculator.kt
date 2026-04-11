package com.julesmeister.orbitandchill.service.career

import android.util.Log
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.career.CareerEnvironmentConstants.CareerEnvironment
import com.julesmeister.orbitandchill.service.career.CareerPenaltyMappings.getCareerEnvironment
import com.julesmeister.orbitandchill.service.career.CareerWorkStyleConstants.SIGN_WORK_PREFERENCES
import com.julesmeister.orbitandchill.service.career.CareerWorkStyleConstants.MERCURY_WORK_PREFERENCES
import com.julesmeister.orbitandchill.service.career.CareerWorkStyleConstants.MARS_WORK_PREFERENCES

/**
 * Calculates career penalties based on sign conflicts.
 * Separated from CareerPathCalculator for better maintainability.
 */
internal object CareerPenaltyCalculator {

    data class PenaltyResult(
        val scoreAdjustment: Float,
        val conflictFactors: List<String>
    )

    /**
     * Apply all sign conflict penalties to career scores.
     * Returns updated career scores and matching factors.
     */
    fun applySignConflictPenalties(
        careerScores: MutableMap<String, Float>,
        matchingFactors: MutableMap<String, MutableList<String>>,
        chartData: NatalChartData,
        house10Sign: String
    ): Int {
        val sunSign = chartData.planets.find { it.name.equals("sun", ignoreCase = true) }?.sign
        val moonSign = chartData.planets.find { it.name.equals("moon", ignoreCase = true) }?.sign
        val mercurySign = chartData.planets.find { it.name.equals("mercury", ignoreCase = true) }?.sign
        val marsSign = chartData.planets.find { it.name.equals("mars", ignoreCase = true) }?.sign
        val venusSign = chartData.planets.find { it.name.equals("venus", ignoreCase = true) }?.sign

        Log.d("CareerPenaltyCalc", "=== SIGN CONFLICT CHECK ===")
        Log.d("CareerPenaltyCalc", "Sun: $sunSign, Moon: $moonSign, Mercury: $mercurySign, Mars: $marsSign, Venus: $venusSign")
        Log.d("CareerPenaltyCalc", "MC/10th: $house10Sign, Total careers: ${careerScores.size}")
        Log.d("CareerPenaltyCalc", "Sample careers: ${careerScores.keys.take(10)}")

        var penaltiesApplied = 0

        careerScores.keys.forEach { career ->
            val careerEnv = getCareerEnvironment(career)
            val signConflicts = mutableListOf<String>()

            // Debug trace for Accountant
            if (career.contains("Accountant", ignoreCase = true)) {
                Log.d("CareerPenaltyCalc", ">>> CHECKING ACCOUNTANT: env=$careerEnv")
            }

            // SUN SIGN CONFLICTS - Core identity mismatches
            sunSign?.let { rawSign ->
                val sign = rawSign.replaceFirstChar { it.uppercase() }
                applySunSignPenalties(career, careerScores, sign, careerEnv, signConflicts)?.let { penaltiesApplied++ }
            }

            // MOON SIGN CONFLICTS - Emotional need mismatches
            moonSign?.let { rawSign ->
                val sign = rawSign.replaceFirstChar { it.uppercase() }
                applyMoonSignPenalties(career, careerScores, sign, careerEnv, signConflicts)?.let { penaltiesApplied++ }
            }

            // MERCURY SIGN CONFLICTS - Thinking style mismatches
            mercurySign?.let { rawSign ->
                val sign = rawSign.replaceFirstChar { it.uppercase() }
                applyMercurySignPenalties(career, careerScores, sign, careerEnv, signConflicts)?.let { penaltiesApplied++ }
            }

            // MARS SIGN CONFLICTS - Drive/conflict style mismatches
            marsSign?.let { rawSign ->
                val sign = rawSign.replaceFirstChar { it.uppercase() }
                applyMarsSignPenalties(career, careerScores, sign, careerEnv, signConflicts)?.let { penaltiesApplied++ }
            }

            // VENUS SIGN CONFLICTS - Collaboration style mismatches
            venusSign?.let { rawSign ->
                val sign = rawSign.replaceFirstChar { it.uppercase() }
                applyVenusSignPenalties(career, careerScores, sign, careerEnv, signConflicts)?.let { penaltiesApplied++ }
            }

            // 10th HOUSE SIGN CONFLICTS - Career approach mismatches
            applyHouse10Penalties(career, careerScores, house10Sign, careerEnv, signConflicts)?.let { penaltiesApplied++ }

            // Add conflict factors to matching factors (so they show in UI)
            if (signConflicts.isNotEmpty()) {
                matchingFactors.getOrPut(career) { mutableListOf() }.addAll(signConflicts)
                Log.d("CareerPenaltyCalc", "Conflicts for '$career': $signConflicts (env: rigid=${careerEnv.rigid9to5}, routine=${careerEnv.routineHeavy}, micro=${careerEnv.micromanagement}, competitive=${careerEnv.competitive}, detail=${careerEnv.detailOriented})")
            }
        }

        Log.d("CareerPenaltyCalc", "=== TOTAL PENALTIES APPLIED: $penaltiesApplied ===")
        return penaltiesApplied
    }

    /**
     * Apply Sun sign conflict penalties
     * STRONG PENALTIES (-0.20 to -0.25) - Core identity mismatches
     */
    private fun applySunSignPenalties(
        career: String,
        careerScores: MutableMap<String, Float>,
        sign: String,
        careerEnv: CareerEnvironment,
        signConflicts: MutableList<String>
    ): Int? {
        var penalties = 0
        val isAccountant = career.contains("Accountant", ignoreCase = true)

        SIGN_WORK_PREFERENCES[sign]?.let { pref ->
            if (isAccountant) {
                Log.d("CareerPenaltyCalc", ">>> ACCOUNTANT SUN CHECK: sign=$sign, hatesRoutine=${pref.hatesRoutine}, prefersFlexible=${pref.prefersFlexible}, envRoutine=${careerEnv.routineHeavy}, envRigid=${careerEnv.rigid9to5}")
            }

            // Routine conflict - Sun hates being trapped in boring work
            if (pref.hatesRoutine && careerEnv.routineHeavy) {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.25f
                signConflicts.add("⚠️ Sun in $sign hates routine work—need variety")
                penalties++
                Log.d("CareerPenaltyCalc", "SUN PENALTY: -0.25 to '$career' for routine conflict")
            }

            // Micromanagement conflict - Sun needs autonomy
            if (pref.hatesMicromanagement && careerEnv.micromanagement) {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.20f
                signConflicts.add("⚠️ Sun in $sign needs autonomy—hates being controlled")
                penalties++
                Log.d("CareerPenaltyCalc", "SUN PENALTY: -0.20 to '$career' for micromanagement conflict")
            }

            // Rigid 9-5 conflict - Sun needs flexibility
            if (pref.prefersFlexible && careerEnv.rigid9to5) {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.20f
                signConflicts.add("⚠️ Sun in $sign needs flexibility—hates rigid schedules")
                penalties++
                Log.d("CareerPenaltyCalc", "SUN PENALTY: -0.20 to '$career' for rigid 9-5 conflict")
            }
        } ?: run {
            if (isAccountant) {
                Log.d("CareerPenaltyCalc", ">>> ACCOUNTANT: No SIGN_WORK_PREFERENCES found for sign=$sign")
            }
        }

        return if (penalties > 0) penalties else null
    }

    /**
     * Apply Moon sign conflict penalties
     * MODERATE PENALTIES (-0.15 to -0.18) - Emotional need mismatches
     */
    private fun applyMoonSignPenalties(
        career: String,
        careerScores: MutableMap<String, Float>,
        sign: String,
        careerEnv: CareerEnvironment,
        signConflicts: MutableList<String>
    ): Int? {
        var penalties = 0

        SIGN_WORK_PREFERENCES[sign]?.let { pref ->
            // Only apply if not already caught by Sun
            val hasRoutineConflict = signConflicts.any { it.contains("hates routine") }

            // Routine conflict - Moon needs emotional variety
            if (pref.hatesRoutine && careerEnv.routineHeavy && !hasRoutineConflict) {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.18f
                signConflicts.add("⚠️ Moon in $sign needs variety—routine drains emotionally")
                penalties++
            }

            // Independence conflict - Moon needs emotional independence
            if (pref.prefersIndependence && (careerEnv.rigid9to5 || careerEnv.micromanagement)) {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.15f
                signConflicts.add("⚠️ Moon in $sign needs independence for emotional balance")
                penalties++
            }
        }

        return if (penalties > 0) penalties else null
    }

    /**
     * Apply Mercury sign conflict penalties
     * MODERATE PENALTIES (-0.12 to -0.18) - Thinking style mismatches
     * NEW: Mercury rules communication, analysis, detail work
     */
    private fun applyMercurySignPenalties(
        career: String,
        careerScores: MutableMap<String, Float>,
        sign: String,
        careerEnv: CareerEnvironment,
        signConflicts: MutableList<String>
    ): Int? {
        var penalties = 0

        MERCURY_WORK_PREFERENCES[sign]?.let { pref ->
            // Detail-oriented work conflict - Mercury sign struggles with details
            if (pref.strugglesWithDetails && careerEnv.detailOriented) {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.15f
                signConflicts.add("⚠️ Mercury in $sign thinks big-picture—struggles with nitty-gritty details")
                penalties++
                Log.d("CareerPenaltyCalc", "MERCURY PENALTY: -0.15 to '$career' for detail work conflict")
            }

            // Data-heavy work conflict - Mercury sign needs conceptual thinking
            if (pref.needsBigPicture && careerEnv.dataHeavy) {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.12f
                signConflicts.add("⚠️ Mercury in $sign needs conceptual work—data-heavy roles feel draining")
                penalties++
                Log.d("CareerPenaltyCalc", "MERCURY PENALTY: -0.12 to '$career' for data-heavy conflict")
            }
        }

        return if (penalties > 0) penalties else null
    }

    /**
     * Apply Mars sign conflict penalties
     * MODERATE PENALTIES (-0.10 to -0.18) - Drive/conflict style mismatches
     * NEW: Mars rules competitiveness, aggression, conflict style
     */
    private fun applyMarsSignPenalties(
        career: String,
        careerScores: MutableMap<String, Float>,
        sign: String,
        careerEnv: CareerEnvironment,
        signConflicts: MutableList<String>
    ): Int? {
        var penalties = 0

        MARS_WORK_PREFERENCES[sign]?.let { pref ->
            // Competitive environment conflict - Mars sign dislikes competition
            if (pref.dislikesCompetition && careerEnv.competitive) {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.18f
                signConflicts.add("⚠️ Mars in $sign dislikes cutthroat competition—prefers steady progress")
                penalties++
                Log.d("CareerPenaltyCalc", "MARS PENALTY: -0.18 to '$career' for competitive environment conflict")
            }

            // Aggressive environment conflict - Mars sign avoids conflict
            if (pref.avoidsConflict && (careerEnv.aggressive || careerEnv.highConflict)) {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.15f
                signConflicts.add("⚠️ Mars in $sign avoids confrontation—high-conflict roles are draining")
                penalties++
                Log.d("CareerPenaltyCalc", "MARS PENALTY: -0.15 to '$career' for aggressive environment conflict")
            }

            // Collaboration needed but Mars sign is too independent
            if (!pref.needsCooperation && careerEnv.collaborative && !careerEnv.competitive) {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.10f
                signConflicts.add("⚠️ Mars in $sign works best solo—heavy collaboration may frustrate")
                penalties++
                Log.d("CareerPenaltyCalc", "MARS PENALTY: -0.10 to '$career' for collaboration mismatch")
            }
        }

        return if (penalties > 0) penalties else null
    }

    /**
     * Apply Venus sign conflict penalties
     * LIGHT PENALTIES (-0.08 to -0.12) - Collaboration/harmony mismatches
     * NEW: Venus rules collaboration, artistry, harmony needs
     */
    private fun applyVenusSignPenalties(
        career: String,
        careerScores: MutableMap<String, Float>,
        sign: String,
        careerEnv: CareerEnvironment,
        signConflicts: MutableList<String>
    ): Int? {
        var penalties = 0

        // Venus in Aries/Leo/Sagittarius (Fire) may struggle with highly collaborative roles
        val fireSigns = listOf("Aries", "Leo", "Sagittarius")
        if (sign in fireSigns && careerEnv.collaborative && !careerEnv.competitive) {
            careerScores[career] = (careerScores[career] ?: 0f) - 0.08f
            signConflicts.add("⚠️ Venus in $sign needs excitement—too much harmony feels dull")
            penalties++
            Log.d("CareerPenaltyCalc", "VENUS PENALTY: -0.08 to '$career' for excessive collaboration")
        }

        // Venus in Earth signs may struggle with aggressive/competitive environments
        val earthSigns = listOf("Taurus", "Virgo", "Capricorn")
        if (sign in earthSigns && (careerEnv.aggressive || careerEnv.highConflict)) {
            careerScores[career] = (careerScores[career] ?: 0f) - 0.12f
            signConflicts.add("⚠️ Venus in $sign values harmony—aggressive workplaces hurt wellbeing")
            penalties++
            Log.d("CareerPenaltyCalc", "VENUS PENALTY: -0.12 to '$career' for aggressive/harmony conflict")
        }

        return if (penalties > 0) penalties else null
    }

    /**
     * Apply 10th House/MC sign conflict penalties
     * LIGHT PENALTIES (-0.05 to -0.10) - Career approach mismatches
     * NEW: MC sign represents career approach and public image
     */
    private fun applyHouse10Penalties(
        career: String,
        careerScores: MutableMap<String, Float>,
        house10Sign: String,
        careerEnv: CareerEnvironment,
        signConflicts: MutableList<String>
    ): Int? {
        var penalties = 0
        val sign = house10Sign.replaceFirstChar { it.uppercase() }

        // Cardinal signs (Aries, Cancer, Libra, Capricorn) on MC like leadership
        // but may struggle with strictly supportive roles
        val cardinalSigns = listOf("Aries", "Cancer", "Libra", "Capricorn")
        val fixedSigns = listOf("Taurus", "Leo", "Scorpio", "Aquarius")
        val mutableSigns = listOf("Gemini", "Virgo", "Sagittarius", "Pisces")

        when {
            // Cardinal MC signs need leadership opportunities
            sign in cardinalSigns && careerEnv.routineHeavy && !careerEnv.micromanagement -> {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.08f
                signConflicts.add("⚠️ $sign on Midheaven wants leadership—purely routine roles feel limiting")
                penalties++
            }

            // Fixed MC signs need stability but may struggle with constant change
            sign in fixedSigns && !careerEnv.routineHeavy && !careerEnv.rigid9to5 -> {
                // Light penalty for very chaotic environments with fixed MC
                careerScores[career] = (careerScores[career] ?: 0f) - 0.05f
                signConflicts.add("⚠️ $sign on Midheaven likes stability—chaotic environments feel unsettling")
                penalties++
            }

            // Mutable MC signs need variety but may struggle with rigid structure
            sign in mutableSigns && careerEnv.rigid9to5 && careerEnv.routineHeavy -> {
                careerScores[career] = (careerScores[career] ?: 0f) - 0.10f
                signConflicts.add("⚠️ $sign on Midheaven needs variety—rigid routine feels suffocating")
                penalties++
            }
        }

        return if (penalties > 0) penalties else null
    }
}
