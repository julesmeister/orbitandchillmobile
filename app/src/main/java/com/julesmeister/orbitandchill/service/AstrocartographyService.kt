package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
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
            
            Time(
                utcDateTime.year,
                utcDateTime.monthValue,
                utcDateTime.dayOfMonth,
                utcDateTime.hour,
                utcDateTime.minute,
                utcDateTime.second.toDouble()
            )
        } ?: Time(2000, 1, 1, 12, 0, 0.0)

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
            
            EquatorialPosition(
                planet = getPlanetName(body),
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
        val gmst = calculateGMST(time)
        
        // MC longitude calculation
        val mcLongitude = 15.0 * (planetRA - gmst)
        val normalizedMC = normalizeLongitude(mcLongitude)
        
        // IC is opposite MC
        val icLongitude = if (normalizedMC > 0) normalizedMC - 180 else normalizedMC + 180
        val normalizedIC = normalizeLongitude(icLongitude)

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
        val gmst = calculateGMST(time)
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
     */
    fun getLineInterpretation(planet: String, lineType: AstroLineType): LineInterpretation {
        val (title, description, recommendation) = when (lineType) {
            AstroLineType.MC -> getMCInterpretation(planet)
            AstroLineType.IC -> getICInterpretation(planet)
            AstroLineType.AC -> getACInterpretation(planet)
            AstroLineType.DC -> getDCInterpretation(planet)
        }
        
        return LineInterpretation(
            planet = planet,
            lineType = lineType,
            title = "$planet ${LineTypeInfo.getShortName(lineType)}",
            description = description,
            recommendation = recommendation
        )
    }

    private fun getMCInterpretation(planet: String): Triple<String, String, String> {
        return when (planet) {
            "Sun" -> Triple(
                "Career Recognition",
                "Your Sun on the MC brings public visibility and leadership opportunities. You're recognized for your authentic self.",
                "Great for career advancement, public roles, and leadership positions."
            )
            "Moon" -> Triple(
                "Public Sensitivity",
                "Your Moon on the MC connects career with emotional needs. Your public image reflects your inner feelings.",
                "Good for caring professions, public service, and nurturing roles."
            )
            "Mercury" -> Triple(
                "Communications Career",
                "Mercury on the MC favors careers involving communication, writing, teaching, or technology.",
                "Excellent for media, teaching, writing, and information-based work."
            )
            "Venus" -> Triple(
                "Artistic Success",
                "Venus on the MC brings charm and artistic ability into your public life. Success through beauty and harmony.",
                "Ideal for arts, design, fashion, beauty industry, and diplomatic roles."
            )
            "Mars" -> Triple(
                "Ambitious Drive",
                "Mars on the MC gives strong ambition and competitive drive in career. You fight for your position.",
                "Good for competitive fields, sports, military, and entrepreneurial ventures."
            )
            "Jupiter" -> Triple(
                "Career Expansion",
                "Jupiter on the MC brings opportunities, growth, and possibly international connections to your career.",
                "Excellent for teaching, publishing, travel-related work, and business expansion."
            )
            "Saturn" -> Triple(
                "Structured Achievement",
                "Saturn on the MC brings responsibility and hard-won success. Career built through discipline over time.",
                "Good for management, administration, established institutions, and senior positions."
            )
            "Uranus" -> Triple(
                "Innovative Career",
                "Uranus on the MC brings uniqueness and innovation to your public life. Unconventional career paths.",
                "Great for technology, innovation, reform, and breaking new ground."
            )
            "Neptune" -> Triple(
                "Inspiring Vision",
                "Neptune on the MC brings imagination and spiritual qualities to career. Inspiring but potentially unclear boundaries.",
                "Good for arts, healing, spirituality, film, and creative fields."
            )
            "Pluto" -> Triple(
                "Transformative Power",
                "Pluto on the MC brings intensity and transformative power to career. Potential for significant impact.",
                "Powerful for research, psychology, transformation work, and positions of influence."
            )
            else -> Triple(
                "Career Significance",
                "This planetary energy influences your career and public standing significantly.",
                "Consider how this planet's qualities manifest in your professional life."
            )
        }
    }

    private fun getICInterpretation(planet: String): Triple<String, String, String> {
        return when (planet) {
            "Sun" -> Triple(
                "Inner Foundation",
                "Sun on the IC strengthens your connection to home and roots. Your identity is grounded in family.",
                "Focus on creating a home that reflects your true self."
            )
            "Moon" -> Triple(
                "Emotional Home",
                "Moon on the IC brings deep emotional needs for security and nurturing at home.",
                "Prioritize emotional comfort and family connections."
            )
            "Mercury" -> Triple(
                "Learning Environment",
                "Mercury on the IC favors a home that supports learning, communication, and intellectual growth.",
                "Create a study space and keep learning materials at home."
            )
            "Venus" -> Triple(
                "Harmonious Home",
                "Venus on the IC brings beauty and harmony to your domestic life. Pleasurable home environment.",
                "Decorate beautifully and create a peaceful sanctuary."
            )
            "Mars" -> Triple(
                "Active Home Life",
                "Mars on the IC brings energy and activity to home life. May work from home or have active household.",
                "Channel energy into home projects and physical activity at home."
            )
            "Jupiter" -> Triple(
                "Generous Home",
                "Jupiter on the IC brings abundance and expansion to family life. Large or welcoming home.",
                "Great for hosting, large family, or creating space for growth."
            )
            "Saturn" -> Triple(
                "Structured Home",
                "Saturn on the IC brings structure and responsibility to home life. Traditional family values.",
                "Focus on building lasting foundations and long-term security."
            )
            "Uranus" -> Triple(
                "Unconventional Home",
                "Uranus on the IC brings uniqueness to home and family. Unconventional living situations.",
                "Embrace unique living arrangements and freedom at home."
            )
            "Neptune" -> Triple(
                "Dreamy Home",
                "Neptune on the IC brings imagination and spirituality to home life. Ethereal home environment.",
                "Create a spiritual sanctuary and allow creative expression at home."
            )
            "Pluto" -> Triple(
                "Transformative Home",
                "Pluto on the IC brings intensity and transformation to family and roots.",
                "Deep healing and transformation can occur through family connections."
            )
            else -> Triple(
                "Home Significance",
                "This planet strongly influences your home life and inner foundation.",
                "Consider how this planetary energy manifests in your domestic sphere."
            )
        }
    }

    private fun getACInterpretation(planet: String): Triple<String, String, String> {
        return when (planet) {
            "Sun" -> Triple(
                "Radiant Self",
                "Sun on the AC makes you shine and attract attention. Your identity is strongly projected outward.",
                "Be yourself fully. Great for leadership and being recognized."
            )
            "Moon" -> Triple(
                "Emotional Presence",
                "Moon on the AC makes you emotionally responsive and nurturing. Others sense your feelings.",
                "Trust your instincts and care for yourself and others."
            )
            "Mercury" -> Triple(
                "Expressive Communication",
                "Mercury on the AC makes you communicative and mentally active. Express yourself readily.",
                "Share your ideas freely. Great for networking and social connections."
            )
            "Venus" -> Triple(
                "Charming Demeanor",
                "Venus on the AC brings charm, grace, and attractiveness. People are drawn to your presence.",
                "Use your natural charm diplomatically. Good for social situations."
            )
            "Mars" -> Triple(
                "Assertive Energy",
                "Mars on the AC brings assertiveness and physical energy. You take initiative and action.",
                "Channel your energy constructively. Good for sports and competitive activities."
            )
            "Jupiter" -> Triple(
                "Expansive Personality",
                "Jupiter on the AC brings optimism and generosity. You appear fortunate and expansive.",
                "Share your enthusiasm and embrace opportunities that come your way."
            )
            "Saturn" -> Triple(
                "Serious Presence",
                "Saturn on the AC brings seriousness and responsibility. You appear mature and reliable.",
                "Build your reputation through integrity and consistent effort."
            )
            "Uranus" -> Triple(
                "Unique Identity",
                "Uranus on the AC makes you appear unique and unconventional. You stand out from the crowd.",
                "Embrace your individuality and don't be afraid to be different."
            )
            "Neptune" -> Triple(
                "Mystical Aura",
                "Neptune on the AC brings a dreamy, mystical quality. You may appear elusive or sensitive.",
                "Develop healthy boundaries while maintaining your intuitive gifts."
            )
            "Pluto" -> Triple(
                "Intense Impact",
                "Pluto on the AC brings intensity and transformative power to your presence.",
                "Use your power wisely. Good for healing and transformation work."
            )
            else -> Triple(
                "Personal Significance",
                "This planet strongly influences your personal expression and how others see you.",
                "Consider how this planetary energy shapes your approach to life."
            )
        }
    }

    private fun getDCInterpretation(planet: String): Triple<String, String, String> {
        return when (planet) {
            "Sun" -> Triple(
                "Partner Recognition",
                "Sun on the DC attracts partners who help you shine or represent your ideal self.",
                "Look for partners who support your self-expression and identity."
            )
            "Moon" -> Triple(
                "Emotional Partnerships",
                "Moon on the DC attracts nurturing partners. Relationships fulfill emotional needs.",
                "Seek partners who provide emotional security and understanding."
            )
            "Mercury" -> Triple(
                "Intellectual Partners",
                "Mercury on the DC attracts communicative, mentally stimulating partners.",
                "Value intellectual connection and good communication in relationships."
            )
            "Venus" -> Triple(
                "Loving Relationships",
                "Venus on the DC attracts loving, harmonious partnerships. Strong desire for beauty in relationships.",
                "Seek beauty, harmony, and mutual appreciation in partnerships."
            )
            "Mars" -> Triple(
                "Dynamic Partnerships",
                "Mars on the DC attracts active, assertive partners. Relationships have energy and passion.",
                "Balance independence with partnership. Good for working partnerships."
            )
            "Jupiter" -> Triple(
                "Beneficial Partners",
                "Jupiter on the DC attracts fortunate, expansive partners. Relationships bring growth.",
                "Look for partners who expand your horizons and bring opportunities."
            )
            "Saturn" -> Triple(
                "Committed Partnerships",
                "Saturn on the DC attracts serious, mature partners or brings lessons through relationships.",
                "Build lasting commitments with responsible, reliable partners."
            )
            "Uranus" -> Triple(
                "Unconventional Partners",
                "Uranus on the DC attracts unique, unconventional partners. Relationships may be unusual.",
                "Embrace freedom and uniqueness in partnerships."
            )
            "Neptune" -> Triple(
                "Idealized Partners",
                "Neptune on the DC attracts romantic, spiritual partners. May idealize relationships.",
                "Maintain clear vision while appreciating the spiritual connection."
            )
            "Pluto" -> Triple(
                "Transformative Partners",
                "Pluto on the DC attracts intense, transformative partners. Deep, powerful relationships.",
                "Embrace depth and transformation through significant relationships."
            )
            else -> Triple(
                "Partnership Significance",
                "This planet strongly influences your relationships and what you seek in others.",
                "Consider how this planetary energy manifests in your partnerships."
            )
        }
    }
}
