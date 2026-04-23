package com.julesmeister.orbitandchill.service

import android.util.Log
import com.julesmeister.orbitandchill.data.*
import com.julesmeister.orbitandchill.service.astrocartography.AstrocartographyInterpretations
import io.github.cosinekitty.astronomy.*
import io.github.cosinekitty.astronomy.siderealTime
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.time.ZonedDateTime
import kotlin.math.*

/**
 * Astrocartography Service - calculates planetary lines for relocation astrology
 * 
 * Converts planetary positions from equatorial coordinates (RA/Dec) to geographic
 * lines showing where planets are angular (on MC, IC, AC, or DC).
 */
object AstrocartographyService {

    // Planets to include in calculations
    private val PLANETS = listOf(
        Body.Sun, Body.Moon, Body.Mercury, Body.Venus, Body.Mars,
        Body.Jupiter, Body.Saturn, Body.Uranus, Body.Neptune, Body.Pluto
    )

    /**
     * Calculate complete astrocartography data for a natal chart
     */
    fun calculateAstrocartography(
        chartData: NatalChartData,
        birthLat: Double,
        birthLng: Double,
        birthDateTime: LocalDateTime? = null,
        birthTimezone: String = "UTC"
    ): AstrocartographyResult {
        // Convert local birth time to UTC for astronomy calculations
        val time = birthDateTime?.let {
            val zoneId = java.time.ZoneId.of(birthTimezone)
            val zonedDateTime = it.atZone(zoneId)
            val utcInstant = zonedDateTime.toInstant()
            val utcDateTime = java.time.LocalDateTime.ofInstant(utcInstant, java.time.ZoneOffset.UTC)

            // DEBUG: Log timezone conversion
            Log.d("AstroCarto", "TZ Conversion: Local($birthTimezone)=$it -> UTC=$utcDateTime")

            Time(
                utcDateTime.year,
                utcDateTime.monthValue,
                utcDateTime.dayOfMonth,
                utcDateTime.hour,
                utcDateTime.minute,
                utcDateTime.second.toDouble()
            )
        } ?: Time(2000, 1, 1, 12, 0, 0.0).also {
            Log.d("AstroCarto", "Using default time (no birth datetime provided)")
        }

        val planetaryData = PLANETS.mapNotNull { body ->
            try {
                calculatePlanetaryLines(body, time, birthLat, birthLng)
            } catch (e: Exception) {
                null
            }
        }

        return AstrocartographyResult(
            birthLatitude = birthLat,
            birthLongitude = birthLng,
            planets = planetaryData
        )
    }

    /**
     * Calculate all 4 lines (MC, IC, AC, DC) for a single planet
     */
    private fun calculatePlanetaryLines(
        body: Body,
        time: Time,
        birthLat: Double,
        birthLng: Double
    ): PlanetaryAstroData? {
        val planetName = getPlanetName(body)
        
        // Get equatorial coordinates (RA/Dec) using birth location as observer
        val equatorial = getEquatorialCoordinates(body, time, birthLat, birthLng)
            ?: return null

        val color = PlanetColors.getColor(planetName)

        // Calculate MC/IC lines (meridian lines - vertical)
        val mcicLines = calculateMCICLines(equatorial.rightAscension, time, planetName, color)

        // Calculate AC/DC lines (horizon lines - curved)
        val acdcLines = calculateACDCLines(
            equatorial.rightAscension,
            equatorial.declination,
            time,
            planetName,
            color
        )

        return PlanetaryAstroData(
            planet = planetName,
            mcLine = mcicLines.first,
            icLine = mcicLines.second,
            acLine = acdcLines.first,
            dcLine = acdcLines.second
        )
    }

    /**
     * Get equatorial coordinates (Right Ascension and Declination) for a planet
     * Uses birth location as observer to match web version calculation
     */
    private fun getEquatorialCoordinates(body: Body, time: Time, birthLat: Double, birthLng: Double): EquatorialPosition? {
        return try {
            // Use birth location as observer (matching web version behavior)
            val observer = Observer(birthLat, birthLng, 0.0)
            val equator = equator(body, time, observer, EquatorEpoch.OfDate, Aberration.Corrected)

            val planetName = getPlanetName(body)
            // DEBUG: Log equatorial coordinates
            Log.d("AstroCarto", "Planet: $planetName | RA: ${"%.4f".format(equator.ra)}h | Dec: ${"%.2f".format(equator.dec)}°")

            EquatorialPosition(
                planet = planetName,
                rightAscension = equator.ra,  // hours (0-24)
                declination = equator.dec     // degrees (-90 to +90)
            )
        } catch (e: Exception) {
            null
        }
    }

    /**
     * Calculate Greenwich Mean Sidereal Time
     */
    private fun calculateGMST(time: Time): Double {
        // Use the astronomy library's built-in GMST calculation
        // Convert time to Julian Day manually
        val jd = time.ut // Get universal time as Julian Day
        val T = (jd - 2451545.0) / 36525.0

        // IAU 2000 formula for GMST
        var gmst = 280.46061837 +
                   360.98564736629 * (jd - 2451545.0) +
                   0.000387933 * T * T -
                   T * T * T / 38710000.0

        // Normalize to 0-360 degrees
        gmst = gmst % 360.0
        if (gmst < 0) gmst += 360.0

        return gmst / 15.0  // Convert to hours
    }

    /**
     * Calculate MC (Midheaven) and IC (Imum Coeli) lines
     * These are vertical meridian lines where the planet culminates
     */
    private fun calculateMCICLines(
        planetRA: Double,  // hours
        time: Time,
        planetName: String,
        color: androidx.compose.ui.graphics.Color
    ): Pair<AstroLine?, AstroLine?> {
        // Use astronomy library's sidereal time calculation (more accurate than custom formula)
        val gmst = siderealTime(time)

        // MC longitude calculation
        val mcLongitude = 15.0 * (planetRA - gmst)
        val normalizedMC = normalizeLongitude(mcLongitude)

        // IC is opposite MC
        val icLongitude = if (normalizedMC > 0) normalizedMC - 180 else normalizedMC + 180
        val normalizedIC = normalizeLongitude(icLongitude)

        // DEBUG: Log calculations for positioning verification
        Log.d("AstroCarto", "Planet: $planetName | RA: ${"%.4f".format(planetRA)}h | GMST: ${"%.4f".format(gmst)}h | MC: ${"%.2f".format(normalizedMC)}° | IC: ${"%.2f".format(normalizedIC)}°")

        // Generate meridian line coordinates (vertical line from pole to pole)
        val mcCoordinates = generateMeridianCoordinates(normalizedMC)
        val icCoordinates = generateMeridianCoordinates(normalizedIC)

        val mcLine = AstroLine(
            type = AstroLineType.MC,
            planet = planetName,
            coordinates = mcCoordinates,
            color = color
        )

        val icLine = AstroLine(
            type = AstroLineType.IC,
            planet = planetName,
            coordinates = icCoordinates,
            color = color
        )

        return Pair(mcLine, icLine)
    }

    /**
     * Calculate AC (Ascendant) and DC (Descendant) lines
     * These are curved horizon lines where the planet rises/sets
     */
    private fun calculateACDCLines(
        planetRA: Double,
        planetDec: Double,
        time: Time,
        planetName: String,
        color: androidx.compose.ui.graphics.Color
    ): Pair<AstroLine?, AstroLine?> {
        val gmst = siderealTime(time)
        val acCoordinates = mutableListOf<AstroLinePoint>()
        val dcCoordinates = mutableListOf<AstroLinePoint>()

        // Iterate through latitudes with variable step size
        // Use smaller steps at higher latitudes where lines curve more
        var lat = -89.0
        while (lat <= 89.0) {
            val stepSize = if (abs(lat) > 60) 0.25 else 0.5
            
            val risingSetting = calculateRisingSettingLongitudes(
                planetRA, planetDec, lat, gmst
            )
            
            if (risingSetting != null) {
                acCoordinates.add(AstroLinePoint(lat, risingSetting.first))
                dcCoordinates.add(AstroLinePoint(lat, risingSetting.second))
            }
            
            lat += stepSize
        }

        val acLine = if (acCoordinates.isNotEmpty()) {
            AstroLine(
                type = AstroLineType.AC,
                planet = planetName,
                coordinates = acCoordinates,
                color = color
            )
        } else null

        val dcLine = if (dcCoordinates.isNotEmpty()) {
            AstroLine(
                type = AstroLineType.DC,
                planet = planetName,
                coordinates = dcCoordinates,
                color = color
            )
        } else null

        return Pair(acLine, dcLine)
    }

    /**
     * Calculate rising and setting longitudes for a given latitude
     */
    private fun calculateRisingSettingLongitudes(
        ra: Double,        // hours
        dec: Double,       // degrees
        latitude: Double, // degrees
        gmst: Double       // hours
    ): Pair<Double, Double>? {
        val latRad = Math.toRadians(latitude)
        val decRad = Math.toRadians(dec)
        
        // Check if planet is circumpolar (never rises or sets)
        val criticalDec = 90.0 - abs(latitude)
        if (abs(dec) > criticalDec) {
            return null  // Circumpolar
        }
        
        // Calculate hour angle H
        val cosH = -tan(latRad) * tan(decRad)
        
        if (abs(cosH) > 1.0) {
            return null  // Planet doesn't rise/set at this latitude
        }
        
        val H = acos(cosH)
        val hHours = Math.toDegrees(H) / 15.0  // Convert to hours
        
        // Local Sidereal Time at rising and setting
        val lstRising = ra - hHours
        val lstSetting = ra + hHours
        
        // Convert to geographic longitude
        val lngRising = 15.0 * (lstRising - gmst)
        val lngSetting = 15.0 * (lstSetting - gmst)
        
        return Pair(normalizeLongitude(lngRising), normalizeLongitude(lngSetting))
    }

    /**
     * Generate meridian line coordinates (vertical line at constant longitude)
     */
    private fun generateMeridianCoordinates(longitude: Double): List<AstroLinePoint> {
        val coordinates = mutableListOf<AstroLinePoint>()
        for (lat in -90..90 step 2) {
            coordinates.add(AstroLinePoint(lat.toDouble(), longitude))
        }
        return coordinates
    }

    /**
     * Normalize longitude to -180 to +180 range
     */
    private fun normalizeLongitude(lng: Double): Double {
        var result = lng
        while (result > 180.0) result -= 360.0
        while (result < -180.0) result += 360.0
        return result
    }

    /**
     * Get display name for a planet
     */
    private fun getPlanetName(body: Body): String {
        return when (body) {
            Body.Sun -> "Sun"
            Body.Moon -> "Moon"
            Body.Mercury -> "Mercury"
            Body.Venus -> "Venus"
            Body.Mars -> "Mars"
            Body.Jupiter -> "Jupiter"
            Body.Saturn -> "Saturn"
            Body.Uranus -> "Uranus"
            Body.Neptune -> "Neptune"
            Body.Pluto -> "Pluto"
            else -> body.name
        }
    }

    /**
     * Get interpretation for a planetary line
     * Delegates to AstrocartographyInterpretations for line meanings
     */
    fun getLineInterpretation(planet: String, lineType: AstroLineType): LineInterpretation {
        return AstrocartographyInterpretations.getLineInterpretation(planet, lineType)
    }
}
