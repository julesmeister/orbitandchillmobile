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
        val growthAreas: List<String>,
        val karmaCompatibility: KarmaCompatibility,
        val higherPurpose: String,
        val karmicResolution: String,
        val dangerZone: List<String>,
        val sharedAbundance: String
    )

    data class KarmaCompatibility(
        val karmicTailMatch: Boolean,
        val karmicTailInterpretation: String,
        val energeticSuppression: Boolean,
        val energeticSuppressionDescription: String,
        val ancestralInterference: Boolean,
        val ancestralInterferenceDescription: String,
        val unionKarma: String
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

        val karmaCompat = calculateKarmaCompatibility(matrix1, matrix2, person1Name, person2Name)
        val higherPurpose = MatrixKarmaInterpreter.generateHigherPurpose(
            lifePurposeCompat, loveStyleCompat, destinyCompat, person1Name, person2Name
        )
        val karmicResolution = MatrixKarmaInterpreter.generateKarmicResolution(
            matrix1.karmicTail, matrix2.karmicTail, person1Name, person2Name
        )
        val dangerZone = MatrixKarmaInterpreter.generateDangerZone(
            moneyCompat, loveStyleCompat, lifePurposeCompat
        )
        val sharedAbundance = MatrixKarmaInterpreter.generateSharedAbundance(
            moneyCompat, destinyCompat, centerCompat
        )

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
            ),
            karmaCompatibility = karmaCompat,
            higherPurpose = higherPurpose,
            karmicResolution = karmicResolution,
            dangerZone = dangerZone,
            sharedAbundance = sharedAbundance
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

    private fun calculateKarmaCompatibility(
        matrix1: MatrixCalculation,
        matrix2: MatrixCalculation,
        person1Name: String,
        person2Name: String
    ): KarmaCompatibility {
        // Check if karmic tails match (using d1 as the primary karmic indicator)
        val tail1 = matrix1.karmicTail
        val tail2 = matrix2.karmicTail
        val karmicTailMatch = tail1.d1 == tail2.d1
        
        // Check for energetic suppression (arcana 4 or 11 in key positions)
        val suppressionArcana = setOf(4, 11)
        val hasSuppression = hasEnergeticSuppression(matrix1, matrix2)
        val p1HasSuppression = suppressionArcana.contains(matrix1.basePoints.aPoint) ||
                               suppressionArcana.contains(matrix1.basePoints.bPoint) ||
                               suppressionArcana.contains(matrix1.centerPoints.ePoint)
        val p2HasSuppression = suppressionArcana.contains(matrix2.basePoints.aPoint) ||
                               suppressionArcana.contains(matrix2.basePoints.bPoint) ||
                               suppressionArcana.contains(matrix2.centerPoints.ePoint)
        
        // Check for ancestral interference (same family patterns)
        val hasAncestralInterference = hasAncestralInterference(matrix1, matrix2)
        
        return KarmaCompatibility(
            karmicTailMatch = karmicTailMatch,
            karmicTailInterpretation = MatrixKarmaInterpreter.generateKarmicTailInterpretation(
                tail1.d1, tail2.d1, karmicTailMatch, person1Name, person2Name
            ),
            energeticSuppression = hasSuppression,
            energeticSuppressionDescription = MatrixKarmaInterpreter.generateEnergeticSuppressionDescription(
                hasSuppression, p1HasSuppression, p2HasSuppression, person1Name, person2Name
            ),
            ancestralInterference = hasAncestralInterference,
            ancestralInterferenceDescription = MatrixKarmaInterpreter.generateAncestralInterferenceDescription(
                hasAncestralInterference, person1Name, person2Name
            ),
            unionKarma = MatrixKarmaInterpreter.generateUnionKarma(
                tail1.d1, tail2.d1, person1Name, person2Name
            )
        )
    }

    private fun hasEnergeticSuppression(matrix1: MatrixCalculation, matrix2: MatrixCalculation): Boolean {
        // Check for arcana 4 (Emperor) or 11 (Strength) in key positions
        val suppressionArcana = setOf(4, 11)
        
        val person1HasSuppression = suppressionArcana.contains(matrix1.basePoints.aPoint) ||
                                   suppressionArcana.contains(matrix1.basePoints.bPoint) ||
                                   suppressionArcana.contains(matrix1.centerPoints.ePoint)
        
        val person2HasSuppression = suppressionArcana.contains(matrix2.basePoints.aPoint) ||
                                   suppressionArcana.contains(matrix2.basePoints.bPoint) ||
                                   suppressionArcana.contains(matrix2.centerPoints.ePoint)
        
        // If one has suppression arcana and the other doesn't, creates dynamic
        return person1HasSuppression xor person2HasSuppression
    }

    private fun hasAncestralInterference(matrix1: MatrixCalculation, matrix2: MatrixCalculation): Boolean {
        // Check if both have same challenging arcana patterns (suggests family karma)
        val challengingArcana = setOf(15, 22, 13, 16)
        
        val person1ChallengingCount = listOf(
            matrix1.basePoints.aPoint, matrix1.basePoints.bPoint, matrix1.basePoints.cPoint,
            matrix1.straightSquare.fPoint, matrix1.straightSquare.gPoint
        ).count { it in challengingArcana }
        
        val person2ChallengingCount = listOf(
            matrix2.basePoints.aPoint, matrix2.basePoints.bPoint, matrix2.basePoints.cPoint,
            matrix2.straightSquare.fPoint, matrix2.straightSquare.gPoint
        ).count { it in challengingArcana }
        
        // If both have multiple challenging arcana, suggests ancestral patterns
        return person1ChallengingCount >= 2 && person2ChallengingCount >= 2
    }
}
