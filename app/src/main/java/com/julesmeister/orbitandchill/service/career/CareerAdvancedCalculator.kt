package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.getElementForSign
import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import com.julesmeister.orbitandchill.service.MODERN_RULERS
import com.julesmeister.orbitandchill.service.ZODIAC_SIGNS

/**
 * Advanced career analysis: Moon, Saturn, House 11, Part of Fortune, Jupiter
 */
internal object CareerAdvancedCalculator {

    fun analyzeMoonCareer(chartData: NatalChartData): MoonCareerAnalysis {
        val moon = chartData.planets.find { it.name == "moon" }
            ?: return MoonCareerAnalysis(
                moonSign = "Unknown",
                moonHouse = 0,
                moonElement = "Unknown",
                emotionalNeedsAtWork = "",
                workEnvironmentSustainability = "",
                burnoutRiskFactors = emptyList(),
                idealWorkAtmosphere = ""
            )

        val moonSign = moon.sign
        val moonHouse = moon.house
        val moonElement = getElementForSign(moonSign)

        return MoonCareerAnalysis(
            moonSign = moonSign,
            moonHouse = moonHouse,
            moonElement = moonElement,
            emotionalNeedsAtWork = "", // Built by interpreter
            workEnvironmentSustainability = "", // Built by interpreter
            burnoutRiskFactors = emptyList(), // Built by interpreter
            idealWorkAtmosphere = "" // Built by interpreter
        )
    }

    fun analyzeSaturn(chartData: NatalChartData): SaturnAnalysis {
        val saturn = chartData.planets.find { it.name == "saturn" }
            ?: return SaturnAnalysis(
                saturnSign = "Unknown",
                saturnHouse = 0,
                saturnElement = "Unknown",
                earlyCareerObstacle = "",
                masteryZone = "",
                ageOfMastery = 40,
                masteryTrajectory = "",
                saturnRetrograde = false
            )

        val saturnSign = saturn.sign
        val saturnHouse = saturn.house
        val saturnElement = getElementForSign(saturnSign)

        return SaturnAnalysis(
            saturnSign = saturnSign,
            saturnHouse = saturnHouse,
            saturnElement = saturnElement,
            earlyCareerObstacle = "", // Built by interpreter
            masteryZone = "", // Built by interpreter
            ageOfMastery = CareerAstrologyConstants.SATURN_HOUSE_CAREER_THEMES[saturnHouse]?.ageOfMastery ?: 40,
            masteryTrajectory = "", // Built by interpreter
            saturnRetrograde = saturn.retrograde
        )
    }

    fun analyzeHouse11(chartData: NatalChartData): House11Analysis {
        val house11 = chartData.houses.find { it.number == 11 }
        val planetsIn11 = chartData.planets.filter { it.house == 11 }.map { it.name }

        val sign = house11?.sign ?: "Unknown"
        val element = getElementForSign(sign)

        // Find 11th house ruler (modern ruler of Aquarius is Uranus, traditional is Saturn)
        val rulerPlanet = if (sign == "Aquarius") "Uranus" else {
            MODERN_RULERS[sign] ?: "Saturn"
        }

        return House11Analysis(
            sign = sign,
            element = element,
            planetsInHouse = planetsIn11,
            rulerPlanet = rulerPlanet,
            audienceAndGoals = "", // Built by interpreter
            platformPotential = "", // Built by interpreter
            communityEngagement = "", // Built by interpreter
            modernCareerRelevance = "" // Built by interpreter
        )
    }

    fun analyzePartOfFortuneCareer(chartData: NatalChartData): PartOfFortuneCareer {
        val partOfFortune = chartData.planets.find { it.name.equals("partOfFortune", ignoreCase = true) }
            ?: return PartOfFortuneCareer(
                house = 0,
                sign = "Unknown",
                interpretation = "Part of Fortune data not available",
                careerImplication = "",
                fortuneArea = ""
            )

        val house = partOfFortune.house
        val sign = partOfFortune.sign

        return PartOfFortuneCareer(
            house = house,
            sign = sign,
            interpretation = "", // Built by interpreter
            careerImplication = CareerAstrologyConstants.PART_OF_FORTUNE_HOUSE_CAREER[house] ?: "Career success through natural talents",
            fortuneArea = "" // Built by interpreter
        )
    }

    fun analyzeJupiterCareer(chartData: NatalChartData, personAge: Double): JupiterCareerAnalysis {
        val jupiter = chartData.planets.find { it.name.equals("jupiter", ignoreCase = true) }
            ?: return JupiterCareerAnalysis(
                jupiterHouse = 0,
                jupiterSign = "Unknown",
                isCareerRuler = false,
                tier = "Tier 2",
                houseInterpretation = "Jupiter data not available",
                careerExpansionAreas = emptyList(),
                timingRelevance = "",
                jupiterReturnStatus = CareerTimingCalculator.calculateJupiterReturnStatus(personAge)
            )

        // Get MC (house 10) sign to check if Jupiter is career ruler
        val house10 = chartData.houses.find { it.number == 10 }
        val mcSign = house10?.let {
            ZODIAC_SIGNS[(it.cusp / 30.0).toInt().coerceIn(0, 11)]
        } ?: "Unknown"

        // Jupiter rules Sagittarius (traditional and modern) and Pisces (traditional only)
        // For modern astrology, Neptune rules Pisces, but Jupiter still has traditional influence
        val isCareerRuler = mcSign == "Sagittarius" || mcSign == "Pisces"
        val tier = if (isCareerRuler) "Tier 1" else "Tier 2"

        val jupiterHouse = jupiter.house
        val jupiterSign = jupiter.sign
        val houseData = CareerAstrologyConstants.JUPITER_HOUSE_CAREER_THEMES[jupiterHouse]

        return JupiterCareerAnalysis(
            jupiterHouse = jupiterHouse,
            jupiterSign = jupiterSign,
            isCareerRuler = isCareerRuler,
            tier = tier,
            houseInterpretation = houseData?.interpretation ?: "Jupiter in ${jupiterHouse}${getOrdinalSuffix(jupiterHouse)} house brings expansion and growth opportunities",
            careerExpansionAreas = houseData?.expansionAreas ?: emptyList(),
            timingRelevance = "", // Built by interpreter
            jupiterReturnStatus = CareerTimingCalculator.calculateJupiterReturnStatus(personAge)
        )
    }
}
