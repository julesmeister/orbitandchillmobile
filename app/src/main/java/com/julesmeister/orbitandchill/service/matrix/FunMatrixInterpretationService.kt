package com.julesmeister.orbitandchill.service.matrix

/**
 * Data class for Matrix interpretations
 */
data class MatrixInterpretation(
    val arcanaNumber: Int,
    val position: String,
    val keywords: List<String>,
    val interpretation: String
)

/**
 * Fun, relatable, life-applicable Matrix of Destiny interpretations
 * Less mystical jargon, more "OMG that's so me" energy
 */
object FunMatrixInterpretationService {

    /**
     * Get interpretation for a specific position and arcana number
     * Position guide:
     * - A: Natural Character (Day Energy)
     * - B: Emotional Nature (Month Energy)
     * - C: Life Purpose (Year Energy)
     * - K: Money Flow
     * - M: Love Formula
     * - V: Sexual Energy
     * - And more...
     */
    fun getInterpretation(position: String, arcana: Int): MatrixInterpretation? {
        val interpretation = when (position) {
            "A" -> NaturalCharacterInterpretations.getInterpretation(arcana)
            "B" -> EmotionalNatureInterpretations.getInterpretation(arcana)
            "K" -> MoneyFlowInterpretations.getInterpretation(arcana)
            "M" -> LoveFormulaInterpretations.getInterpretation(arcana)
            "Q" -> MoneyMindsetInterpretations.getInterpretation(arcana)
            // TODO: Add more positions as we create them
            else -> return null
        }

        val keywords = when (position) {
            "A" -> NaturalCharacterInterpretations.getKeywords(arcana)
            "B" -> EmotionalNatureInterpretations.getKeywords(arcana)
            "K" -> MoneyFlowInterpretations.getKeywords(arcana)
            "M" -> LoveFormulaInterpretations.getKeywords(arcana)
            "Q" -> MoneyMindsetInterpretations.getKeywords(arcana)
            else -> emptyList()
        }

        return MatrixInterpretation(
            arcanaNumber = arcana,
            position = position,
            keywords = keywords,
            interpretation = interpretation
        )
    }

    /**
     * Get all interpretations for a position (all 22 arcana)
     */
    fun getAllForPosition(position: String): List<MatrixInterpretation> {
        return (1..22).mapNotNull { arcana ->
            getInterpretation(position, arcana)
        }
    }

    /**
     * Check if a position has fun interpretations available
     */
    fun hasInterpretation(position: String): Boolean {
        return position in listOf("A", "B", "K", "M", "Q")
        // TODO: Update as we add more positions
    }
}
