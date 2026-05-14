package com.julesmeister.orbitandchill.service.bazi

import com.julesmeister.orbitandchill.data.Pillar

/**
 * Detailed pillar interpretations - practical, personalized explanations
 * Delegates to modular files for each pillar
 */
object PillarDetailedInterpretations {

    fun getYearPillarInterpretation(pillar: Pillar) = YearPillarInterpretations.getInterpretation(pillar)

    fun getMonthPillarInterpretation(pillar: Pillar) = MonthPillarInterpretations.getInterpretation(pillar)

    fun getDayPillarInterpretation(pillar: Pillar) = DayPillarInterpretations.getInterpretation(pillar)

    fun getHourPillarInterpretation(pillar: Pillar) = HourPillarInterpretations.getInterpretation(pillar)
}

data class PillarInterpretation(
    val name: String,
    val translation: String,
    val position: String,
    val branchAnimal: String,
    val timeframe: String,
    val stemMeaning: String,
    val branchMeaning: String,
    val lifeApplication: String,
    val strengths: String,
    val challenges: String,
    val advice: String
)