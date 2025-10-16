package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.util.Calendar

class AstronomyService {

    private fun getCurrentTime(): Time {
        val calendar = Calendar.getInstance()
        return Time(
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH) + 1,
            calendar.get(Calendar.DAY_OF_MONTH),
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            calendar.get(Calendar.SECOND).toDouble()
        )
    }

    fun getMoonPhaseData(time: Time? = null): MoonPhaseData {
        val currentTime = time ?: getCurrentTime()
        val illumination = illumination(Body.Moon, currentTime)
        val moonPhase = illumination.phaseAngle

        val phaseName = when {
            moonPhase < 22.5 -> "New Moon"
            moonPhase < 67.5 -> "Waxing Crescent"
            moonPhase < 112.5 -> "First Quarter"
            moonPhase < 157.5 -> "Waxing Gibbous"
            moonPhase < 202.5 -> "Full Moon"
            moonPhase < 247.5 -> "Waning Gibbous"
            moonPhase < 292.5 -> "Last Quarter"
            moonPhase < 337.5 -> "Waning Crescent"
            else -> "New Moon"
        }

        return MoonPhaseData(
            phaseName = phaseName,
            illumination = illumination.phaseFraction * 100,
            age = moonPhase / 360.0 * 29.53
        )
    }

    fun getCelestialBodyPosition(
        body: Body,
        latitude: Double,
        longitude: Double,
        time: Time? = null
    ): CelestialBodyPosition {
        val currentTime = time ?: getCurrentTime()
        val observer = Observer(latitude, longitude, 0.0)
        val equatorial = equator(body, currentTime, observer, EquatorEpoch.OfDate, Aberration.Corrected)
        val horizontal = horizon(currentTime, observer, equatorial.ra, equatorial.dec, Refraction.Normal)

        return CelestialBodyPosition(
            name = body.toString(),
            rightAscension = equatorial.ra,
            declination = equatorial.dec,
            distanceAU = equatorial.dist,
            altitude = horizontal.altitude,
            azimuth = horizontal.azimuth
        )
    }

    fun getRiseSetTimes(
        body: Body,
        latitude: Double,
        longitude: Double,
        time: Time? = null
    ): RiseSetTime {
        val currentTime = time ?: getCurrentTime()
        val observer = Observer(latitude, longitude, 0.0)

        val riseResult = try {
            searchRiseSet(body, observer, Direction.Rise, currentTime, 1.0)
        } catch (e: Exception) {
            null
        }

        val setResult = try {
            searchRiseSet(body, observer, Direction.Set, currentTime, 1.0)
        } catch (e: Exception) {
            null
        }

        val transitResult = try {
            searchHourAngle(body, observer, 0.0, currentTime, 1)
        } catch (e: Exception) {
            null
        }

        return RiseSetTime(
            bodyName = body.toString(),
            riseTime = riseResult?.let { timeToLocalDateTime(it) },
            setTime = setResult?.let { timeToLocalDateTime(it) },
            transitTime = transitResult?.time?.let { timeToLocalDateTime(it) }
        )
    }

    fun getAstronomyInfo(
        latitude: Double,
        longitude: Double,
        time: Time? = null
    ): AstronomyInfo {
        val currentTime = time ?: getCurrentTime()
        return AstronomyInfo(
            moonPhase = getMoonPhaseData(currentTime),
            sunPosition = getCelestialBodyPosition(Body.Sun, latitude, longitude, currentTime),
            moonPosition = getCelestialBodyPosition(Body.Moon, latitude, longitude, currentTime),
            sunRiseSet = getRiseSetTimes(Body.Sun, latitude, longitude, currentTime),
            moonRiseSet = getRiseSetTimes(Body.Moon, latitude, longitude, currentTime)
        )
    }

    private fun timeToLocalDateTime(time: Time): LocalDateTime {
        val instant = Instant.ofEpochMilli(((time.ut + 2451545.0 - 2440587.5) * 86400000.0).toLong())
        return LocalDateTime.ofInstant(instant, ZoneId.systemDefault())
    }
}