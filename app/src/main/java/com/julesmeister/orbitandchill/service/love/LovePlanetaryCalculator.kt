package com.julesmeister.orbitandchill.service.love

import android.util.Log
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition

/**
 * Planetary Position Analyses - Venus, Mars, Moon
 */
internal object LovePlanetaryCalculator {

    fun analyzeVenus(chartData: NatalChartData): VenusAnalysis {
        Log.d("LovePlanetaryCalculator", "analyzeVenus ENTRY - planets count: ${chartData.planets.size}")
        val venus = chartData.planets.find { it.name.equals("Venus", ignoreCase = true) }
            ?: run {
                Log.d("LovePlanetaryCalculator", "Venus not found in: ${chartData.planets.map { it.name }}")
                return getDefaultVenusAnalysis()
            }

        val sign = venus.sign.capitalize()
        val house = LoveCalculatorUtils.getHouseForPlanet(venus, chartData)
        val element = LoveCalculatorUtils.getElementForSign(sign)
        val mode = LoveCalculatorUtils.getModeForSign(sign)

        Log.d("LovePlanetaryCalculator", "Venus raw sign: '${venus.sign}', capitalized: '$sign'")

        val venusConst = LoveSignConstants.VENUS_SIGN_INTERPRETATIONS
        Log.d("LovePlanetaryCalculator", "Venus map is null: ${venusConst == null}")
        Log.d("LovePlanetaryCalculator", "Venus map size: ${venusConst?.size ?: -1}")

        val venusData = venusConst?.get(sign) ?: LoveCalculatorUtils.getDefaultVenusSignData()

        Log.d("LovePlanetaryCalculator", "Venus data is default: ${venusData === LoveCalculatorUtils.getDefaultVenusSignData()}")
        Log.d("LovePlanetaryCalculator", "Venus loveLanguage empty: ${venusData.loveLanguage.isEmpty()}")

        return VenusAnalysis(
            venusSign = sign,
            venusHouse = house,
            venusElement = element,
            venusMode = mode,
            interpretation = "Your Venus in $sign shapes how you express love and what you find beautiful.",
            loveLanguage = venusData.loveLanguage,
            attractionStyle = venusData.attractionStyle,
            relationshipNeeds = venusData.relationshipNeeds,
            romanticStrengths = venusData.strengths,
            romanticChallenges = venusData.challenges,
            giftGivingStyle = venusData.giftGiving,
            aestheticPreferences = venusData.aesthetics
        )
    }

    fun analyzeMars(chartData: NatalChartData): MarsAnalysis {
        val mars = chartData.planets.find { it.name.equals("Mars", ignoreCase = true) }
            ?: return LoveCalculatorUtils.getDefaultMarsAnalysis()

        val sign = mars.sign.capitalize()
        val house = LoveCalculatorUtils.getHouseForPlanet(mars, chartData)
        val element = LoveCalculatorUtils.getElementForSign(sign)

        Log.d("LovePlanetaryCalculator", "Mars raw sign: '${mars.sign}', capitalized: '$sign'")
        val marsConst = LoveSignConstants.MARS_SIGN_INTERPRETATIONS
        val marsData = marsConst[sign] ?: LoveCalculatorUtils.getDefaultMarsSignData()
        Log.d("LovePlanetaryCalculator", "Mars data is default: ${marsData === LoveCalculatorUtils.getDefaultMarsSignData()}")

        return MarsAnalysis(
            marsSign = sign,
            marsHouse = house,
            marsElement = element,
            interpretation = "Your Mars in $sign shows how you pursue what you desire and express passion.",
            desireStyle = marsData.desireStyle,
            passionExpression = marsData.passionExpression,
            pursuitApproach = marsData.pursuitApproach,
            sexualNature = marsData.sexualNature,
            conflictStyle = marsData.conflictStyle,
            initiativeStyle = marsData.initiativeStyle
        )
    }

    fun analyzeMoon(chartData: NatalChartData): MoonLoveAnalysis {
        val moon = chartData.planets.find { it.name.equals("Moon", ignoreCase = true) }
            ?: return LoveCalculatorUtils.getDefaultMoonAnalysis()

        val sign = moon.sign.capitalize()
        val house = LoveCalculatorUtils.getHouseForPlanet(moon, chartData)
        val element = LoveCalculatorUtils.getElementForSign(sign)

        Log.d("LovePlanetaryCalculator", "Moon raw sign: '${moon.sign}', capitalized: '$sign'")
        val moonConst = LoveEmotionalConstants.MOON_LOVE_INTERPRETATIONS
        val moonData = moonConst[sign] ?: LoveCalculatorUtils.getDefaultMoonLoveData()
        Log.d("LovePlanetaryCalculator", "Moon data is default: ${moonData === LoveCalculatorUtils.getDefaultMoonLoveData()}")

        return MoonLoveAnalysis(
            moonSign = sign,
            moonHouse = house,
            moonElement = element,
            interpretation = "Your Moon in $sign reveals your emotional needs in relationships.",
            emotionalNeeds = moonData.emotionalNeeds,
            securityNeeds = moonData.securityNeeds,
            nurturingStyle = moonData.nurturingStyle,
            comfortLanguage = moonData.comfortLanguage,
            intimacyTriggers = moonData.intimacyTriggers
        )
    }

    private fun getDefaultVenusAnalysis() = VenusAnalysis(
        venusSign = "Libra", venusHouse = 7, venusElement = "Air", venusMode = "Cardinal",
        interpretation = "Default Venus analysis", loveLanguage = "", attractionStyle = "",
        relationshipNeeds = "", romanticStrengths = emptyList(), romanticChallenges = emptyList(),
        giftGivingStyle = "", aestheticPreferences = ""
    )
}
