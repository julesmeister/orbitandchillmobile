package com.julesmeister.orbitandchill.data

import java.time.LocalDateTime

data class MoonPhaseData(
    val phaseName: String,
    val illumination: Double,
    val age: Double
)

data class CelestialBodyPosition(
    val name: String,
    val rightAscension: Double,
    val declination: Double,
    val distanceAU: Double,
    val altitude: Double,
    val azimuth: Double
)

data class RiseSetTime(
    val bodyName: String,
    val riseTime: LocalDateTime?,
    val setTime: LocalDateTime?,
    val transitTime: LocalDateTime?
)

data class AstronomyInfo(
    val moonPhase: MoonPhaseData,
    val sunPosition: CelestialBodyPosition,
    val moonPosition: CelestialBodyPosition,
    val sunRiseSet: RiseSetTime,
    val moonRiseSet: RiseSetTime
)