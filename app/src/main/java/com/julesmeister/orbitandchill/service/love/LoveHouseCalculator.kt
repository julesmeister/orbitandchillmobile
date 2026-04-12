package com.julesmeister.orbitandchill.service.love

import android.util.Log
import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * House Analyses - Relationship houses (5, 7, 8)
 */
internal object LoveHouseCalculator {

    fun analyzeHouse5(chartData: NatalChartData): House5Analysis {
        val house5 = chartData.houses.find { it.number == 5 }
        val rawSign = house5?.sign ?: "Leo"
        val sign = rawSign.capitalize()
        Log.d("LoveHouseCalculator", "House5 raw: '$rawSign', capitalized: '$sign'")

        val element = LoveCalculatorUtils.getElementForSign(sign)
        val planets = LoveCalculatorUtils.getPlanetsInHouse(5, chartData)
        val ruler = LoveCalculatorUtils.getRulerForSign(sign)

        val house5Const = LoveEmotionalConstants.HOUSE5_INTERPRETATIONS
        val house5Data = house5Const[sign] ?: LoveCalculatorUtils.getDefaultHouse5Data()
        Log.d("LoveHouseCalculator", "House5 data is default: ${house5Data === LoveCalculatorUtils.getDefaultHouse5Data()}")

        return House5Analysis(
            sign = sign,
            element = element,
            planetsInHouse = planets,
            rulerPlanet = ruler,
            interpretation = "Your 5th house in $sign shows how you experience romance and pleasure.",
            romanceStyle = house5Data.romanceStyle,
            datingApproach = house5Data.datingApproach,
            funExpression = house5Data.funExpression,
            creativityInLove = house5Data.creativityInLove,
            pleasureSeeking = house5Data.pleasureSeeking
        )
    }

    fun analyzeHouse7(chartData: NatalChartData): House7Analysis {
        val house7 = chartData.houses.find { it.number == 7 }
        val rawSign = house7?.sign ?: "Libra"
        val sign = rawSign.capitalize()
        Log.d("LoveHouseCalculator", "House7 raw: '$rawSign', capitalized: '$sign'")

        val element = LoveCalculatorUtils.getElementForSign(sign)
        val planets = LoveCalculatorUtils.getPlanetsInHouse(7, chartData)
        val ruler = LoveCalculatorUtils.getRulerForSign(sign)

        val house7Const = LoveEmotionalConstants.HOUSE7_INTERPRETATIONS
        val house7Data = house7Const[sign] ?: LoveCalculatorUtils.getDefaultHouse7Data()
        Log.d("LoveHouseCalculator", "House7 data is default: ${house7Data === LoveCalculatorUtils.getDefaultHouse7Data()}")

        return House7Analysis(
            sign = sign,
            element = element,
            planetsInHouse = planets,
            rulerPlanet = ruler,
            interpretation = "Your 7th house in $sign reveals your approach to committed partnerships.",
            partnershipStyle = house7Data.partnershipStyle,
            commitmentApproach = house7Data.commitmentApproach,
            idealPartnerTraits = house7Data.idealPartnerTraits,
            relationshipDynamics = house7Data.relationshipDynamics,
            marriageIndications = house7Data.marriageIndications
        )
    }

    fun analyzeHouse8(chartData: NatalChartData): House8Analysis {
        val house8 = chartData.houses.find { it.number == 8 }
        val rawSign = house8?.sign ?: "Scorpio"
        val sign = rawSign.capitalize()
        Log.d("LoveHouseCalculator", "House8 raw: '$rawSign', capitalized: '$sign'")

        val element = LoveCalculatorUtils.getElementForSign(sign)
        val planets = LoveCalculatorUtils.getPlanetsInHouse(8, chartData)
        val ruler = LoveCalculatorUtils.getRulerForSign(sign)

        val intimacyDepth = LoveCalculatorUtils.getIntimacyDepthForSign(sign)
        val emotionalBonding = LoveCalculatorUtils.getEmotionalBondingForSign(sign)
        Log.d("LoveHouseCalculator", "House8 intimacyDepth: '${intimacyDepth.take(30)}...', emotionalBonding: '${emotionalBonding.take(30)}...'")

        return House8Analysis(
            sign = sign,
            element = element,
            planetsInHouse = planets,
            rulerPlanet = ruler,
            interpretation = "Your 8th house in $sign shows how you handle intimacy and deep bonding.",
            intimacyDepth = LoveCalculatorUtils.getIntimacyDepthForSign(sign),
            transformationStyle = LoveCalculatorUtils.getTransformationStyleForSign(sign),
            sharedResources = LoveCalculatorUtils.getSharedResourcesForSign(sign),
            emotionalBonding = LoveCalculatorUtils.getEmotionalBondingForSign(sign),
            crisisHandling = LoveCalculatorUtils.getCrisisHandlingForSign(sign)
        )
    }
}
