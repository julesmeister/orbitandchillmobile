package com.julesmeister.orbitandchill.service.career

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.getOrdinalSuffix
import io.github.cosinekitty.astronomy.Body
import io.github.cosinekitty.astronomy.equatorialToEcliptic
import io.github.cosinekitty.astronomy.geoVector
import io.github.cosinekitty.astronomy.Time
import java.time.LocalDateTime

/**
 * Career timing calculations: Saturn Return, Jupiter Return, and transit windows
 */
internal object CareerTimingCalculator {

    fun calculateTimingLayer(chartData: NatalChartData, personAge: Double): TimingLayerAnalysis {
        val saturnReturn = calculateSaturnReturnStatus(personAge)
        val jupiterReturn = calculateJupiterReturnStatus(personAge)
        val activeTransits = identifyCareerTransitWindows(chartData, personAge)

        return TimingLayerAnalysis(
            saturnReturnStatus = saturnReturn,
            jupiterReturnStatus = jupiterReturn,
            activeCareerTransits = activeTransits,
            nextOpportunityWindow = calculateNextOpportunityWindow(saturnReturn, jupiterReturn, activeTransits),
            timingSummary = "" // Built by interpreter
        )
    }

    fun calculateSaturnReturnStatus(age: Double): SaturnReturnStatus {
        val saturnReturnAges = listOf(29, 59, 88)
        // Use integer age like profections (completed years)
        val ageInt = age.toInt()
        var hasOccurred = false
        var nextReturnAge = saturnReturnAges.first()
        var yearsUntilNext = nextReturnAge - ageInt

        for (returnAge in saturnReturnAges) {
            if (ageInt >= returnAge) {
                hasOccurred = true
            }
            if (returnAge > ageInt) {
                nextReturnAge = returnAge
                yearsUntilNext = returnAge - ageInt
                break
            }
        }

        val careerPhase = when {
            hasOccurred && ageInt < 59 -> "Mastery Building"
            ageInt >= 59 -> "Established Authority"
            else -> "Pre-Mastery"
        }

        return SaturnReturnStatus(
            hasOccurred = hasOccurred,
            ageAtFirstReturn = 29,
            ageAtSecondReturn = 59,
            nextReturnAge = nextReturnAge,
            yearsUntilNext = yearsUntilNext.toDouble(),
            interpretation = "", // Built by interpreter
            careerPhase = careerPhase
        )
    }

    fun calculateJupiterReturnStatus(age: Double): JupiterReturnStatus {
        val jupiterInterval = 12
        // Use integer age like profections (completed years)
        val ageInt = age.toInt()
        val lastReturn = (ageInt / jupiterInterval) * jupiterInterval
        val nextReturnAge = lastReturn + jupiterInterval
        // Years until next Jupiter return (whole number like profections)
        val yearsUntilNext = nextReturnAge - ageInt

        return JupiterReturnStatus(
            lastReturnAge = lastReturn,
            nextReturnAge = nextReturnAge,
            yearsUntilNext = yearsUntilNext.toDouble(),
            interpretation = "", // Built by interpreter
            expansionTheme = "" // Built by interpreter
        )
    }

    fun identifyCareerTransitWindows(chartData: NatalChartData, age: Double): List<CareerTransitWindow> {
        val windows = mutableListOf<CareerTransitWindow>()

        // Career houses to check for active transits
        val careerHouses = listOf(2, 6, 10, 11)

        // Calculate actual current positions of Jupiter and Saturn
        val now = LocalDateTime.now()
        val astroTime = Time(
            now.year, now.monthValue, now.dayOfMonth,
            now.hour, now.minute, now.second.toDouble()
        )

        // Get current Jupiter position and determine which natal house it's transiting
        try {
            val jupiterGeoVec = geoVector(Body.Jupiter, astroTime, io.github.cosinekitty.astronomy.Aberration.Corrected)
            val jupiterEcliptic = equatorialToEcliptic(jupiterGeoVec)
            val jupiterLongitude = jupiterEcliptic.elon
            val jupiterHouse = determineHouseFromLongitude(jupiterLongitude, chartData.houses)

            if (jupiterHouse in careerHouses) {
                windows.add(CareerTransitWindow(
                    planet = "Jupiter",
                    targetHouse = jupiterHouse,
                    windowType = "12-month expansion",
                    timing = "Current transit",
                    opportunityDescription = "Jupiter amplifies opportunities in ${getHouseTheme(jupiterHouse)}",
                    actionRecommendation = "Take calculated risks and expand in this area"
                ))
            }
        } catch (_: Exception) {
            // If calculation fails, don't add Jupiter transit
        }

        // Get current Saturn position and determine which natal house it's transiting
        try {
            val saturnGeoVec = geoVector(Body.Saturn, astroTime, io.github.cosinekitty.astronomy.Aberration.Corrected)
            val saturnEcliptic = equatorialToEcliptic(saturnGeoVec)
            val saturnLongitude = saturnEcliptic.elon
            val saturnHouse = determineHouseFromLongitude(saturnLongitude, chartData.houses)

            if (saturnHouse in careerHouses) {
                windows.add(CareerTransitWindow(
                    planet = "Saturn",
                    targetHouse = saturnHouse,
                    windowType = "90-day experiment",
                    timing = "Current transit",
                    opportunityDescription = "Saturn demands structure and discipline in ${getHouseTheme(saturnHouse)}",
                    actionRecommendation = "Build lasting foundations and commit to mastery"
                ))
            }
        } catch (_: Exception) {
            // If calculation fails, don't add Saturn transit
        }

        return windows
    }

    /**
     * Determine which house a longitude falls into based on house cusps
     */
    private fun determineHouseFromLongitude(longitude: Double, houses: List<com.julesmeister.orbitandchill.data.HousePosition>): Int {
        val normalizedLongitude = if (longitude < 0) longitude + 360 else longitude

        // Check each house: if longitude is between cusp and next cusp, it's in that house
        for (i in houses.indices) {
            val house = houses[i]
            val nextHouse = houses[(i + 1) % houses.size]
            val cusp = house.cusp
            val nextCusp = nextHouse.cusp

            // Handle the wrap-around case (e.g., house 12 to house 1)
            val inHouse = if (cusp > nextCusp) {
                // House spans the 0° Aries point
                normalizedLongitude >= cusp || normalizedLongitude < nextCusp
            } else {
                // Normal case
                normalizedLongitude >= cusp && normalizedLongitude < nextCusp
            }

            if (inHouse) {
                return house.number
            }
        }

        return 1 // Default to house 1 if not found
    }

    private fun getHouseTheme(house: Int): String {
        return when (house) {
            2 -> "financial resources and values"
            6 -> "daily work and service"
            10 -> "career and public status"
            11 -> "community and goals"
            else -> "life experience"
        }
    }

    private fun calculateNextOpportunityWindow(
        saturnReturn: SaturnReturnStatus,
        jupiterReturn: JupiterReturnStatus,
        activeTransits: List<CareerTransitWindow>
    ): String {
        return if (activeTransits.isNotEmpty()) {
            val house = activeTransits.first().targetHouse
            "Active now: ${activeTransits.first().planet} transit to ${house}${getOrdinalSuffix(house)} house"
        } else if (jupiterReturn.yearsUntilNext < 2) {
            "Jupiter return approaching in ${jupiterReturn.yearsUntilNext.toInt()} years"
        } else if (saturnReturn.yearsUntilNext < 5) {
            "Saturn return approaching in ${saturnReturn.yearsUntilNext.toInt()} years"
        } else {
            "Focus on building skills before next major cycle"
        }
    }
}
