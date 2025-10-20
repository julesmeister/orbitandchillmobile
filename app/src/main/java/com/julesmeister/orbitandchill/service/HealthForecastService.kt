package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset
import kotlin.math.abs

/**
 * Health Forecast Service
 * Calculates long-term health predictions based on sustained outer planet transits
 *
 * Focus: Saturn, Uranus, Neptune, Pluto transits to 6th house and natal planets
 * These indicate chronic conditions, major health transformations, sustained health periods
 */
object HealthForecastService {

    // Outer planets for long-term health forecasting
    private val outerPlanets = listOf(
        Body.Saturn,   // 28-30 year cycle - chronic issues, bones, teeth
        Body.Uranus,   // 84 year cycle - sudden changes, nervous system
        Body.Neptune,  // 165 year cycle - immune system, infections, misdiagnosis
        Body.Pluto     // 248 year cycle - transformation, major surgery, hereditary
    )

    // Hard aspects for health predictions
    private data class AspectConfig(
        val name: String,
        val degrees: Double,
        val orb: Double
    )

    private val hardAspects = listOf(
        AspectConfig("Conjunction", 0.0, 8.0),
        AspectConfig("Square", 90.0, 7.0),
        AspectConfig("Opposition", 180.0, 8.0)
    )

    /**
     * Generate health forecasts for a person over specified time frame
     */
    fun generateForecasts(
        person: Person,
        natalChart: NatalChartData,
        timeFrame: ForecastTimeFrame,
        startDate: LocalDateTime = LocalDateTime.now()
    ): List<HealthForecast> {
        val forecasts = mutableListOf<HealthForecast>()
        val endDate = startDate.plusMonths(timeFrame.months.toLong())

        // Check transits to 6th house cusp
        natalChart.houses.find { it.number == 6 }?.let { sixthHouse ->
            forecasts.addAll(
                calculateTransitsToPoint(
                    person,
                    "6th House Cusp",
                    sixthHouse.cusp,
                    startDate,
                    endDate
                )
            )
        }

        // Check transits to natal planets
        natalChart.planets.forEach { planet ->
            forecasts.addAll(
                calculateTransitsToPoint(
                    person,
                    planet.name,
                    planet.longitude,
                    startDate,
                    endDate
                )
            )
        }

        return forecasts
            .sortedBy { it.startDate }
            .distinctBy { "${it.transitingPlanet}-${it.aspectType}-${it.natalPoint}-${it.exactDate}" }
    }

    /**
     * Calculate outer planet transits to a specific natal point
     */
    private fun calculateTransitsToPoint(
        person: Person,
        natalPointName: String,
        natalLongitude: Double,
        startDate: LocalDateTime,
        endDate: LocalDateTime
    ): List<HealthForecast> {
        val forecasts = mutableListOf<HealthForecast>()

        outerPlanets.forEach { planet ->
            hardAspects.forEach { aspect ->
                val transitForecasts = findAspectPeriods(
                    person,
                    planet,
                    natalPointName,
                    natalLongitude,
                    aspect,
                    startDate,
                    endDate
                )
                forecasts.addAll(transitForecasts)
            }
        }

        return forecasts
    }

    /**
     * Find periods when a transiting planet makes an aspect to a natal point
     */
    private fun findAspectPeriods(
        person: Person,
        transitingPlanet: Body,
        natalPointName: String,
        natalLongitude: Double,
        aspect: AspectConfig,
        startDate: LocalDateTime,
        endDate: LocalDateTime
    ): List<HealthForecast> {
        val forecasts = mutableListOf<HealthForecast>()
        var currentDate = startDate
        var inAspect = false
        var aspectStartDate: LocalDateTime? = null
        var exactDate: LocalDateTime? = null
        var minOrb = Double.MAX_VALUE

        // Sample every 7 days for outer planets (they move slowly)
        val stepDays = when (transitingPlanet) {
            Body.Saturn -> 7L
            Body.Uranus -> 14L
            Body.Neptune, Body.Pluto -> 30L
            else -> 7L
        }

        while (currentDate.isBefore(endDate)) {
            val transitLongitude = getTransitLongitude(transitingPlanet, currentDate)
            val orb = calculateOrb(transitLongitude, natalLongitude, aspect.degrees)

            if (orb <= aspect.orb) {
                if (!inAspect) {
                    // Aspect is forming
                    aspectStartDate = currentDate
                    inAspect = true
                }

                // Track exact aspect
                if (orb < minOrb) {
                    minOrb = orb
                    exactDate = currentDate
                }
            } else if (inAspect && orb > aspect.orb) {
                // Aspect is separating - create forecast
                aspectStartDate?.let { start ->
                    forecasts.add(
                        createHealthForecast(
                            person,
                            transitingPlanet,
                            natalPointName,
                            natalLongitude,
                            aspect,
                            start,
                            currentDate,
                            exactDate,
                            minOrb
                        )
                    )
                }
                inAspect = false
                aspectStartDate = null
                exactDate = null
                minOrb = Double.MAX_VALUE
            }

            currentDate = currentDate.plusDays(stepDays)
        }

        // Handle case where aspect is still active at end date
        if (inAspect && aspectStartDate != null) {
            forecasts.add(
                createHealthForecast(
                    person,
                    transitingPlanet,
                    natalPointName,
                    natalLongitude,
                    aspect,
                    aspectStartDate,
                    endDate,
                    exactDate,
                    minOrb
                )
            )
        }

        return forecasts
    }

    /**
     * Get transit planet longitude at specific date
     */
    private fun getTransitLongitude(planet: Body, date: LocalDateTime): Double {
        val utc = date.atZone(ZoneOffset.UTC)
        val time = Time(utc.year, utc.monthValue, utc.dayOfMonth,
            utc.hour, utc.minute, utc.second.toDouble())

        val vector = geoVector(planet, time, Aberration.None)
        val ecliptic = equatorialToEcliptic(vector)
        return ecliptic.elon
    }

    /**
     * Calculate orb between transit and natal position
     */
    private fun calculateOrb(transitLon: Double, natalLon: Double, aspectDegrees: Double): Double {
        var diff = abs(transitLon - natalLon)
        if (diff > 180) diff = 360 - diff

        return abs(diff - aspectDegrees)
    }

    /**
     * Create health forecast based on transit data
     */
    private fun createHealthForecast(
        person: Person,
        transitingPlanet: Body,
        natalPointName: String,
        natalLongitude: Double,
        aspect: AspectConfig,
        startDate: LocalDateTime,
        endDate: LocalDateTime,
        exactDate: LocalDateTime?,
        orb: Double
    ): HealthForecast {
        val planetName = transitingPlanet.name
        val healthImpact = analyzeHealthImpact(planetName, aspect.name, natalPointName)

        return HealthForecast(
            personId = person.id,
            startDate = startDate,
            endDate = endDate,
            transitingPlanet = planetName,
            aspectType = aspect.name,
            natalPoint = natalPointName,
            natalPointLongitude = natalLongitude,
            exactDate = exactDate,
            orb = orb,
            affectedBodySystems = healthImpact.bodySystems,
            severityLevel = healthImpact.severity.label,
            healthConcern = healthImpact.concern,
            recommendations = healthImpact.recommendations,
            isRetrograde = false // TODO: Calculate retrograde status
        )
    }

    /**
     * Analyze health impact based on planet, aspect, and natal point
     */
    private data class HealthImpact(
        val bodySystems: String,
        val severity: HealthSeverity,
        val concern: String,
        val recommendations: String
    )

    private fun analyzeHealthImpact(
        planet: String,
        aspect: String,
        natalPoint: String
    ): HealthImpact {
        val is6thHouse = natalPoint == "6th House Cusp"
        val isHardAspect = aspect in listOf("Square", "Opposition")

        // Determine severity
        val severity = when {
            is6thHouse && isHardAspect && planet in listOf("Saturn", "Pluto") -> HealthSeverity.CRITICAL
            is6thHouse && planet in listOf("Saturn", "Neptune", "Pluto") -> HealthSeverity.HIGH
            isHardAspect && planet in listOf("Saturn", "Pluto") -> HealthSeverity.MODERATE
            else -> HealthSeverity.LOW
        }

        // Planet-specific health concerns
        val (bodySystems, concern, recommendations) = when (planet) {
            "Saturn" -> Triple(
                "Skeletal, Immune & Lymphatic",
                "Chronic conditions may develop or worsen. Issues with bones, teeth, skin. Lower vitality. " +
                        "May indicate the start of a long-term health pattern that requires discipline and restructuring of health routines.",
                "Focus on preventive care. Strengthen bones with calcium and vitamin D. Manage chronic conditions proactively. " +
                        "This is a time to take health seriously and build sustainable wellness habits. Regular check-ups recommended."
            )
            "Uranus" -> Triple(
                "Head & Brain, Cardiovascular",
                "Sudden health changes or unexpected diagnoses. Nervous system sensitivity. Irregular heartbeat or circulation issues. " +
                        "May bring breakthrough healing methods or need for innovative treatment approaches.",
                "Stay alert to unusual symptoms. Monitor cardiovascular health. Reduce stress on nervous system. " +
                        "Be open to alternative or cutting-edge healing modalities. Expect the unexpected in health matters."
            )
            "Neptune" -> Triple(
                "Immune & Lymphatic, Digestive",
                "Weakened immunity. Risk of infections, viruses, or mysterious illnesses. Potential for misdiagnosis. " +
                        "Sensitivity to medications, drugs, or environmental toxins. Chronic fatigue or unclear health symptoms.",
                "Boost immune system naturally. Be cautious with medications and seek second opinions. " +
                        "Watch for allergies and sensitivities. Holistic and spiritual healing approaches may be beneficial. Stay hydrated."
            )
            "Pluto" -> Triple(
                "Metabolic, Reproductive, Immune & Lymphatic",
                "Major health transformation. Potential for surgery or removal of organs. Deep-seated or hereditary conditions may surface. " +
                        "Elimination issues or toxic buildup. This transit demands complete health overhaul and regeneration.",
                "Address root causes of health issues, not just symptoms. Consider detoxification. " +
                        "Face health fears and seek transformative healing. This is a time for profound healing and rebirth of the body."
            )
            else -> Triple(
                "General",
                "General health influence requiring attention",
                "Maintain healthy lifestyle and monitor symptoms"
            )
        }

        return HealthImpact(
            bodySystems = bodySystems,
            severity = severity,
            concern = concern,
            recommendations = recommendations
        )
    }
}