package com.julesmeister.orbitandchill.service.qimen

/**
 * Detailed Qimen Nine Palaces interpretations
 * Delegates to modular files for each row
 */
object NinePalacesDetailedInterpretations {

    fun getPalaceInterpretation(position: Int): PalaceInterpretation {
        return when (position) {
            1 -> FirstRowPalaceInterpretations.getKanPalaceInterpretation()
            2 -> FirstRowPalaceInterpretations.getKunPalaceInterpretation()
            3 -> FirstRowPalaceInterpretations.getZhenPalaceInterpretation()
            4 -> SecondRowPalaceInterpretations.getXunPalaceInterpretation()
            5 -> SecondRowPalaceInterpretations.getZhongPalaceInterpretation()
            6 -> SecondRowPalaceInterpretations.getQianPalaceInterpretation()
            7 -> ThirdRowPalaceInterpretations.getDuiPalaceInterpretation()
            8 -> ThirdRowPalaceInterpretations.getGenPalaceInterpretation()
            9 -> ThirdRowPalaceInterpretations.getLiPalaceInterpretation()
            else -> getDefaultPalaceInterpretation()
        }
    }

    private fun getDefaultPalaceInterpretation() = PalaceInterpretation(
        position = 0,
        name = "Unknown Palace",
        direction = "Unknown",
        trigram = "Unknown",
        element = "Unknown",
        lifeDomain = "General",
        whatItMeans = "Position details not available.",
        howItAffectsYou = "Consult a Qimen expert for detailed analysis.",
        strengths = "General strengths apply.",
        challenges = "General challenges apply.",
        advice = "Work with an experienced practitioner for full analysis."
    )
}

data class PalaceInterpretation(
    val position: Int,
    val name: String,
    val direction: String,
    val trigram: String,
    val element: String,
    val lifeDomain: String,
    val whatItMeans: String,
    val howItAffectsYou: String,
    val strengths: String,
    val challenges: String,
    val advice: String
)