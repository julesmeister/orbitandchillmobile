package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.MatrixCalculation
import kotlin.math.abs

/**
 * Matrix of Destiny Compatibility Service
 * Analyzes compatibility between two people's matrices
 */
object MatrixCompatibilityService {

    data class MatrixCompatibilityResult(
        val overallScore: Int,
        val overallDescription: String,
        val lifePurposeCompatibility: PositionCompatibility,
        val loveStyleCompatibility: PositionCompatibility,
        val moneyCompatibility: PositionCompatibility,
        val destinyCompatibility: PositionCompatibility,
        val centerCompatibility: PositionCompatibility,
        val combinedInterpretation: String,
        val keyStrengths: List<String>,
        val potentialChallenges: List<String>,
        val growthAreas: List<String>
    )

    data class PositionCompatibility(
        val positionName: String,
        val person1Value: Int,
        val person2Value: Int,
        val matchType: MatchType,
        val score: Int,
        val description: String,
        val dynamic: String
    )

    enum class MatchType {
        IDENTICAL,
        COMPLEMENTARY,
        CHALLENGING,
        NEUTRAL
    }

    fun calculateCompatibility(
        matrix1: MatrixCalculation,
        matrix2: MatrixCalculation,
        person1Name: String,
        person2Name: String
    ): MatrixCompatibilityResult {
        val lifePurposeCompat = analyzePositionCompatibility(
            "Life Purpose",
            matrix1.basePoints.aPoint,
            matrix2.basePoints.aPoint,
            MatrixCompatibilityInterpreter.getArcanaName(matrix1.basePoints.aPoint),
            MatrixCompatibilityInterpreter.getArcanaName(matrix2.basePoints.aPoint),
            person1Name,
            person2Name
        )

        val loveStyleCompat = analyzePositionCompatibility(
            "Love Style",
            matrix1.basePoints.bPoint,
            matrix2.basePoints.bPoint,
            MatrixCompatibilityInterpreter.getArcanaName(matrix1.basePoints.bPoint),
            MatrixCompatibilityInterpreter.getArcanaName(matrix2.basePoints.bPoint),
            person1Name,
            person2Name
        )

        val moneyCompat = analyzePositionCompatibility(
            "Money Energy",
            matrix1.straightSquare.fPoint,
            matrix2.straightSquare.fPoint,
            MatrixCompatibilityInterpreter.getArcanaName(matrix1.straightSquare.fPoint),
            MatrixCompatibilityInterpreter.getArcanaName(matrix2.straightSquare.fPoint),
            person1Name,
            person2Name
        )

        val destinyCompat = analyzePositionCompatibility(
            "Destiny Line",
            matrix1.basePoints.cPoint,
            matrix2.basePoints.cPoint,
            MatrixCompatibilityInterpreter.getArcanaName(matrix1.basePoints.cPoint),
            MatrixCompatibilityInterpreter.getArcanaName(matrix2.basePoints.cPoint),
            person1Name,
            person2Name
        )

        val centerCompat = analyzePositionCompatibility(
            "Personal Center",
            matrix1.centerPoints.ePoint,
            matrix2.centerPoints.ePoint,
            MatrixCompatibilityInterpreter.getArcanaName(matrix1.centerPoints.ePoint),
            MatrixCompatibilityInterpreter.getArcanaName(matrix2.centerPoints.ePoint),
            person1Name,
            person2Name
        )

        val overallScore = listOf(
            lifePurposeCompat.score,
            loveStyleCompat.score,
            moneyCompat.score,
            destinyCompat.score,
            centerCompat.score
        ).average().toInt()

        return MatrixCompatibilityResult(
            overallScore = overallScore,
            overallDescription = MatrixCompatibilityInterpreter.getOverallDescription(overallScore, person1Name, person2Name),
            lifePurposeCompatibility = lifePurposeCompat,
            loveStyleCompatibility = loveStyleCompat,
            moneyCompatibility = moneyCompat,
            destinyCompatibility = destinyCompat,
            centerCompatibility = centerCompat,
            combinedInterpretation = MatrixCompatibilityInterpreter.generateCombinedInterpretation(
                lifePurposeCompat, loveStyleCompat, moneyCompat, destinyCompat, person1Name, person2Name
            ),
            keyStrengths = MatrixCompatibilityInterpreter.generateKeyStrengths(
                lifePurposeCompat, loveStyleCompat, moneyCompat, destinyCompat, centerCompat
            ),
            potentialChallenges = MatrixCompatibilityInterpreter.generatePotentialChallenges(
                lifePurposeCompat, loveStyleCompat, moneyCompat, destinyCompat, centerCompat
            ),
            growthAreas = MatrixCompatibilityInterpreter.generateGrowthAreas(
                lifePurposeCompat, loveStyleCompat, moneyCompat, destinyCompat
            )
        )
    }

    private fun analyzePositionCompatibility(
        positionName: String,
        value1: Int,
        value2: Int,
        name1: String,
        name2: String,
        person1Name: String,
        person2Name: String
    ): PositionCompatibility {
        val matchType = determineMatchType(value1, value2)
        val score = calculatePositionScore(matchType)

        return PositionCompatibility(
            positionName = positionName,
            person1Value = value1,
            person2Value = value2,
            matchType = matchType,
            score = score,
            description = MatrixCompatibilityInterpreter.generatePositionDescription(
                positionName, matchType, name1, name2, value1, value2
            ),
            dynamic = MatrixCompatibilityInterpreter.generatePositionDynamic(
                positionName, matchType, person1Name, person2Name
            )
        )
    }

    private fun determineMatchType(value1: Int, value2: Int): MatchType {
        return when {
            value1 == value2 -> MatchType.IDENTICAL
            areComplementary(value1, value2) -> MatchType.COMPLEMENTARY
            areChallenging(value1, value2) -> MatchType.CHALLENGING
            else -> MatchType.NEUTRAL
        }
    }

    private fun areComplementary(a: Int, b: Int): Boolean {
        return MatrixCompatibilityConstants.COMPLEMENTARY_PAIRS.contains(a to b) ||
               MatrixCompatibilityConstants.COMPLEMENTARY_PAIRS.contains(b to a)
    }

    private fun areChallenging(a: Int, b: Int): Boolean {
        val diff = abs(a - b)
        return diff == 11 || diff == 10 || diff == 12
    }

    private fun calculatePositionScore(matchType: MatchType): Int {
        return when (matchType) {
            MatchType.IDENTICAL -> MatrixCompatibilityConstants.IDENTICAL_SCORE
            MatchType.COMPLEMENTARY -> MatrixCompatibilityConstants.COMPLEMENTARY_SCORE
            MatchType.NEUTRAL -> MatrixCompatibilityConstants.NEUTRAL_SCORE
            MatchType.CHALLENGING -> MatrixCompatibilityConstants.CHALLENGING_SCORE
        }
    }
}
