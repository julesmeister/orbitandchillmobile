package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.CAREER_HOUSES
import com.julesmeister.orbitandchill.service.PERSONAL_PLANETS
import com.julesmeister.orbitandchill.service.getElementForSign
import com.julesmeister.orbitandchill.service.MODERN_RULERS
import com.julesmeister.orbitandchill.service.TRADITIONAL_RULERS
import com.julesmeister.orbitandchill.service.ZODIAC_SIGNS

/**
 * Core career calculations: house analysis, career ruler, planetary clusters, elemental balance
 */
internal object CareerCoreCalculator {

    fun analyzeHouse(houseNumber: Int, chartData: NatalChartData): HouseCareerAnalysis {
        val house = chartData.houses.find { it.number == houseNumber }
            ?: return HouseCareerAnalysis(
                houseNumber = houseNumber,
                sign = "Unknown",
                signElement = "Unknown",
                planetsInHouse = emptyList(),
                interpretation = "House data not available",
                careerRelevance = 0.5f
            )

        val signIndex = (house.cusp / 30.0).toInt().coerceIn(0, 11)
        val sign = ZODIAC_SIGNS[signIndex]
        val element = getElementForSign(sign)
        val planetsInHouse = chartData.planets.filter { it.house == houseNumber }

        val relevance = when (houseNumber) {
            10 -> 1.0f
            2 -> 0.7f
            6 -> 0.8f
            else -> 0.5f
        }

        return HouseCareerAnalysis(
            houseNumber = houseNumber,
            sign = sign,
            signElement = element,
            planetsInHouse = planetsInHouse,
            interpretation = "", // Built by interpreter
            careerRelevance = relevance
        )
    }

    fun findCareerRuler(chartData: NatalChartData): CareerRulerAnalysis {
        val house10 = chartData.houses.find { it.number == 10 }
            ?: return CareerRulerAnalysis(
                rulerPlanet = "Unknown",
                modernRuler = "Unknown",
                rulerSign = "Unknown",
                rulerHouse = 0,
                rulerElement = "Unknown",
                interpretation = "Midheaven data not available",
                influenceScore = 0.5f
            )

        val signIndex = (house10.cusp / 30.0).toInt().coerceIn(0, 11)
        val sign = ZODIAC_SIGNS[signIndex]
        val traditionalRuler = TRADITIONAL_RULERS[sign] ?: "Sun"
        val modernRuler = MODERN_RULERS[sign] ?: traditionalRuler

        val rulerPosition = chartData.planets.find { it.name.equals(modernRuler, ignoreCase = true) }
            ?: chartData.planets.find { it.name.equals(traditionalRuler, ignoreCase = true) }

        val rulerHouse = rulerPosition?.house ?: 1
        val rulerSign = rulerPosition?.sign ?: sign
        val rulerElement = getElementForSign(rulerSign)

        return CareerRulerAnalysis(
            rulerPlanet = traditionalRuler,
            modernRuler = modernRuler,
            rulerSign = rulerSign,
            rulerHouse = rulerHouse,
            rulerElement = rulerElement,
            interpretation = "", // Built by interpreter
            influenceScore = 0.9f
        )
    }

    fun findPlanetaryClusters(chartData: NatalChartData): List<PlanetaryCluster> {
        val clusters = mutableListOf<PlanetaryCluster>()
        val planetsByHouse = chartData.planets.groupBy { it.house }

        planetsByHouse.forEach { (house, planets) ->
            if (planets.size >= 3) {
                val planetNames = planets.map { it.name }
                clusters.add(PlanetaryCluster(
                    planets = planetNames,
                    house = house,
                    description = "", // Built by interpreter
                    careerImpact = calculateClusterImpact(planets)
                ))
            }
        }

        return clusters.sortedByDescending { it.careerImpact }
    }

    private fun calculateClusterImpact(planets: List<PlanetPosition>): Float {
        var score = 0.5f
        score += (planets.size - 3) * 0.1f
        val personalCount = planets.count { it.name in PERSONAL_PLANETS }
        score += personalCount * 0.1f
        if (planets.firstOrNull()?.house in CAREER_HOUSES) {
            score += 0.2f
        }
        return score.coerceIn(0.0f, 1.0f)
    }

    fun calculateElementalBalance(chartData: NatalChartData): CareerElementalProfile {
        var fire = 0f
        var earth = 0f
        var air = 0f
        var water = 0f

        chartData.planets.forEach { planet ->
            when (getElementForSign(planet.sign)) {
                "Fire" -> fire += 1f
                "Earth" -> earth += 1f
                "Air" -> air += 1f
                "Water" -> water += 1f
            }
        }

        chartData.houses.filter { it.number in CAREER_HOUSES || it.number == 1 }.forEach { house ->
            when (getElementForSign(house.sign)) {
                "Fire" -> fire += 0.5f
                "Earth" -> earth += 0.5f
                "Air" -> air += 0.5f
                "Water" -> water += 0.5f
            }
        }

        val total = fire + earth + air + water
        return CareerElementalProfile(
            fire = if (total > 0) fire / total else 0.25f,
            earth = if (total > 0) earth / total else 0.25f,
            air = if (total > 0) air / total else 0.25f,
            water = if (total > 0) water / total else 0.25f,
            dominantElement = calculateDominant(fire, earth, air, water),
            careerImplication = "" // Built by interpreter
        )
    }

    private fun calculateDominant(fire: Float, earth: Float, air: Float, water: Float): String {
        return when {
            fire >= earth && fire >= air && fire >= water -> "Fire"
            earth >= fire && earth >= air && earth >= water -> "Earth"
            air >= fire && air >= earth && air >= water -> "Air"
            else -> "Water"
        }
    }
}
