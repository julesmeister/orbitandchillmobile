package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
import java.time.*
import kotlin.math.*

object VedicLifePredictionService {

    private const val TOTAL_NAKSHATRAS = 27.0
    private const val NAKSHATRA_SPAN = 360.0 / TOTAL_NAKSHATRAS
    private const val DASA_TOTAL_YEARS = 120.0

    fun calculateLifePrediction(
        birthDateTime: LocalDateTime,
        timezone: String,
        latitude: Double,
        longitude: Double
    ): VedicLifePrediction {
        val zoneId = ZoneId.of(timezone)
        val zonedDateTime = birthDateTime.atZone(zoneId)
        val utcDateTime = zonedDateTime.withZoneSameInstant(ZoneOffset.UTC)

        val astroTime = Time(
            utcDateTime.year, utcDateTime.monthValue, utcDateTime.dayOfMonth,
            utcDateTime.hour, utcDateTime.minute, utcDateTime.second.toDouble()
        )
        val observer = Observer(latitude, longitude, 0.0)

        val ayanamsa = calculateLahiriAyanamsa(utcDateTime)

        val moonSidereal = getPlanetSiderealLongitude(Body.Moon, astroTime, observer, ayanamsa)
        val birthNakshatraResult = calculateBirthNakshatra(moonSidereal)

        val allPlanetPositions = PlanetName.all().associateWith { planet ->
            val body = vedicBody(planet)
            if (body != null) {
                getPlanetSiderealLongitude(body, astroTime, observer, ayanamsa)
            } else {
                when (planet.name) {
                    "Rahu" -> calculateMeanNodeLongitude(utcDateTime, ayanamsa)
                    "Ketu" -> (calculateMeanNodeLongitude(utcDateTime, ayanamsa) + 180) % 360
                    else -> null
                }
            }
        }.filterValues { it != null }.mapValues { it.value!! }

        val dasaPeriods = generateDasaPeriods(
            birthDateTime = utcDateTime.toLocalDateTime(),
            startingDasaLord = birthNakshatraResult.startingDasaLord,
            balanceYears = birthNakshatraResult.startingDasaBalanceYears,
            maxLevel = 5
        )

        val currentGochara = computeCurrentGochara(moonSidereal, allPlanetPositions)
        val ashtakavargaScores = computeAshtakavarga(allPlanetPositions, moonSidereal)
        val now = LocalDateTime.now(ZoneOffset.UTC)
        val activeDasa = dasaPeriods
            .filter { it.level == 1 }
            .firstOrNull { !now.isBefore(it.startTime) && now.isBefore(it.endTime) }

        val muhurtha = VedicMuhurthaService.calculateAllMuhurtha(
            birthDateTime = birthDateTime,
            timezone = timezone,
            latitude = latitude,
            longitude = longitude
        )

        return VedicLifePrediction(
            birthNakshatra = birthNakshatraResult,
            ayanamsa = ayanamsa,
            planetPositions = allPlanetPositions,
            dasaPeriods = dasaPeriods,
            moonSiderealLongitude = moonSidereal,
            currentGochara = currentGochara,
            ashtakavargaScores = ashtakavargaScores,
            currentActiveDasa = activeDasa,
            muhurtha = muhurtha
        )
    }

    fun getMoonSiderealForDate(utc: ZonedDateTime, observer: Observer, ayanamsa: Double): Double {
        val t = Time(utc.year, utc.monthValue, utc.dayOfMonth, utc.hour, utc.minute, utc.second.toDouble())
        return getPlanetSiderealLongitude(Body.Moon, t, observer, ayanamsa)
    }

    private fun calculateLahiriAyanamsa(utc: ZonedDateTime): Double = calculateLahiriAyanamsaInternally(utc)

    fun calculateLahiriAyanamsaInternally(utc: ZonedDateTime): Double {
        val jd = julianDay(utc.year, utc.monthValue, utc.dayOfMonth,
            utc.hour, utc.minute, utc.second.toDouble())
        val t = (jd - 2451545.0) / 36525.0
        val ayanamsaSeconds = 23.0 * 3600 + 51.0 * 60 + 11.08 +
                5029.0966 * t + 1.11161 * t * t + 0.000113 * t * t * t
        return ayanamsaSeconds / 3600.0
    }

    private fun julianDay(y: Int, m: Int, d: Int, h: Int, min: Int, s: Double): Double {
        var year = y
        var month = m
        if (month <= 2) { year -= 1; month += 12 }
        val a = (year / 100.0).toInt()
        val b = 2 - a + (a / 4)
        return (365.25 * (year + 4716)).toInt() + (30.6001 * (month + 1)).toInt() + d + b - 1524.5 +
                (h + min / 60.0 + s / 3600.0) / 24.0
    }

    private fun getPlanetSiderealLongitude(
        body: Body, time: Time, observer: Observer, ayanamsa: Double
    ): Double {
        val geo = geoVector(body, time, Aberration.Corrected)
        val ecliptic = equatorialToEcliptic(geo)
        val tropical = ecliptic.elon
        var sidereal = tropical - ayanamsa
        while (sidereal < 0) sidereal += 360
        while (sidereal >= 360) sidereal -= 360
        return sidereal
    }

    private fun calculateMeanNodeLongitude(utc: ZonedDateTime, ayanamsa: Double): Double {
        val refDate = ZonedDateTime.of(2000, 1, 1, 12, 0, 0, 0, ZoneOffset.UTC)
        val daysSince = java.time.Duration.between(refDate, utc).seconds / (60.0 * 60 * 24)
        val T = daysSince / 36525.0
        var meanLon = 125.0445479 - 1934.1362891 * T + 0.0020754 * T * T +
                T * T * T / 467441.0 - T * T * T * T / 60616000.0
        meanLon = ((meanLon % 360) + 360) % 360
        var sidereal = meanLon - ayanamsa
        while (sidereal < 0) sidereal += 360
        while (sidereal >= 360) sidereal -= 360
        return sidereal
    }

    private fun vedicBody(planet: PlanetName): Body? = when (planet.name) {
        "Sun" -> Body.Sun; "Moon" -> Body.Moon; "Mars" -> Body.Mars
        "Mercury" -> Body.Mercury; "Jupiter" -> Body.Jupiter
        "Venus" -> Body.Venus; "Saturn" -> Body.Saturn
        "Rahu", "Ketu" -> null
        else -> null
    }

    private fun calculateBirthNakshatra(moonSidereal: Double): BirthNakshatraResult {
        val nakshatraIndex = (moonSidereal / NAKSHATRA_SPAN).toInt().coerceIn(0, 26)
        val (nakshatraName, nakshatraLord) = Nakshatra.ALL[nakshatraIndex]

        val nakshatraStart = nakshatraIndex * NAKSHATRA_SPAN
        val elapsedInNakshatra = moonSidereal - nakshatraStart
        val elapsedFraction = elapsedInNakshatra / NAKSHATRA_SPAN
        val remainingFraction = 1.0 - elapsedFraction

        val dasaSequence = VimshottariDasaConfig.DASA_PERIODS.map { it.planet }
        val nakshatraLordIndex = dasaSequence.indexOf(nakshatraLord)
        val totalDasaYears = VimshottariDasaConfig.TOTAL_YEARS

        val startingDasaLord = nakshatraLord
        val fullDasaYears = VimshottariDasaConfig.DASA_PERIODS
            .first { it.planet == startingDasaLord }.years
        val startingDasaBalanceYears = fullDasaYears * remainingFraction

        return BirthNakshatraResult(
            nakshatra = Nakshatra(nakshatraName, nakshatraLord, moonSidereal),
            elapsedFraction = elapsedFraction,
            remainingFraction = remainingFraction,
            startingDasaLord = startingDasaLord,
            startingDasaBalanceYears = startingDasaBalanceYears
        )
    }

    private fun generateDasaPeriods(
        birthDateTime: LocalDateTime,
        startingDasaLord: PlanetName,
        balanceYears: Double,
        scanYears: Int = 120,
        maxLevel: Int = 3
    ): List<DasaPeriod> {
        val dasaSequence = VimshottariDasaConfig.DASA_PERIODS
        val dasaConfigMap = dasaSequence.associateBy { it.planet }

        val periods = mutableListOf<DasaPeriod>()
        var currentStart = birthDateTime
        var remainingBalance = balanceYears

        val startIndex = dasaSequence.indexOfFirst { it.planet == startingDasaLord }

        for (i in 0 until scanYears) {
            val dasaIndex = (startIndex + i) % dasaSequence.size
            val dasaConfig = dasaSequence[dasaIndex]

            val dasaYears = if (i == 0) remainingBalance else dasaConfig.years
            val dasaEnd = currentStart.plusDays((dasaYears * 365.25).toLong())

            val (nature, description) =
                com.julesmeister.orbitandchill.service.vedic.VedicPeriodMeanings.majorPeriod(dasaConfig.planet)

            periods.add(DasaPeriod(
                lord = dasaConfig.planet,
                parentLord = dasaConfig.planet,
                level = 1,
                levelName = "Dasa",
                startTime = currentStart,
                endTime = dasaEnd,
                durationHours = dasaYears * 365.25 * 24,
                nature = nature,
                description = description
            ))

            periods.addAll(generateSubPeriods(
                parentLord = dasaConfig.planet,
                periodStart = currentStart,
                periodDurationYears = dasaYears,
                level = 2,
                maxLevel = maxLevel
            ))

            currentStart = dasaEnd

            if (currentStart.isAfter(birthDateTime.plusYears(scanYears.toLong()))) break
        }

        return periods.filter { it.durationHours > 0.01 }
            .sortedBy { it.startTime }
    }

    private val LEVEL_NAMES = listOf("", "Dasa", "Bhukti", "Antaram", "Sukshma", "Prana")

    private fun generateSubPeriods(
        parentLord: PlanetName,
        periodStart: LocalDateTime,
        periodDurationYears: Double,
        level: Int,
        maxLevel: Int
    ): List<DasaPeriod> {
        if (level > maxLevel) return emptyList()

        val dasaSequence = VimshottariDasaConfig.DASA_PERIODS
        val totalDasaYears = DASA_TOTAL_YEARS
        val periodTotalHours = periodDurationYears * 365.25 * 24

        val periods = mutableListOf<DasaPeriod>()
        val startIndex = dasaSequence.indexOfFirst { it.planet == parentLord }
        var currentOffsetHours = 0.0

        for (i in dasaSequence.indices) {
            val subIndex = (startIndex + i) % dasaSequence.size
            val subConfig = dasaSequence[subIndex]
            val subFraction = subConfig.years / totalDasaYears
            val subHours = periodTotalHours * subFraction
            if (subHours < 0.01) continue

            val subStart = periodStart.plusHours(currentOffsetHours.toLong())
            val subEnd = subStart.plusHours(subHours.toLong())

            val (nature, description) = getPlanetDasaRelationship(parentLord, subConfig.planet)

            periods.add(DasaPeriod(
                lord = subConfig.planet,
                parentLord = parentLord,
                level = level,
                levelName = LEVEL_NAMES.getOrElse(level) { "L$level" },
                startTime = subStart,
                endTime = subEnd,
                durationHours = subHours,
                nature = nature,
                description = description
            ))

            periods.addAll(generateSubPeriods(
                parentLord = subConfig.planet,
                periodStart = subStart,
                periodDurationYears = subHours / (365.25 * 24),
                level = level + 1,
                maxLevel = maxLevel
            ))

            currentOffsetHours += subHours
        }

        return periods.filter { it.durationHours > 0.01 }
    }

    private fun computeCurrentGochara(
        moonSidereal: Double,
        currentPositions: Map<PlanetName, Double>
    ): List<GocharaResult> = computeGocharaStatic(moonSidereal, currentPositions)

    fun computeGocharaStatic(
        moonSidereal: Double,
        currentPositions: Map<PlanetName, Double>
    ): List<GocharaResult> {
        return currentPositions.mapNotNull { (planet, planetLon) ->
            if (planet.name == "Rahu" || planet.name == "Ketu") return@mapNotNull null
            val diff = (planetLon - moonSidereal + 360) % 360
            val houseFromMoon = (diff / 30.0).toInt() + 1
            VedicGocharaData.getGocharaNature(planet, houseFromMoon)
        }
    }

    private fun computeAshtakavarga(
        positions: Map<PlanetName, Double>,
        moonSidereal: Double
    ): Map<String, Int> {
        val ashtakaTable = mapOf(
            "Sun" to listOf(3, 3, 3, 3, 2, 3, 4, 5, 3, 5, 7, 2),
            "Moon" to listOf(2, 3, 5, 2, 2, 5, 2, 2, 2, 3, 7, 1),
            "Mars" to listOf(4, 5, 3, 4, 3, 3, 4, 4, 4, 6, 7, 2),
            "Mercury" to listOf(3, 1, 5, 2, 6, 6, 1, 2, 5, 5, 7, 3),
            "Jupiter" to listOf(2, 1, 1, 2, 3, 4, 2, 4, 2, 4, 7, 4),
            "Venus" to listOf(2, 3, 3, 3, 4, 4, 2, 3, 4, 3, 6, 3),
            "Saturn" to listOf(3, 2, 4, 4, 4, 3, 3, 4, 4, 4, 6, 1)
        )
        val moonSignIndex = (moonSidereal / 30.0).toInt() % 12

        val scores = mutableMapOf<String, Int>()
        for ((planet, row) in ashtakaTable) {
            val planetPos = positions[PlanetName(planet)] ?: continue
            val planetSignIndex = (planetPos / 30.0).toInt() % 12
            val distance = (planetSignIndex - moonSignIndex + 12) % 12
            scores[planet] = row[distance]
        }
        val total = scores.values.sum()
        scores["Total"] = total
        return scores
    }

    fun getPlanetDasaRelationship(
        majorPlanet: PlanetName,
        minorPlanet: PlanetName
    ): Pair<VedicEventNature, String> =
        com.julesmeister.orbitandchill.service.vedic.VedicPeriodMeanings.subPeriod(majorPlanet, minorPlanet)
}

data class VedicLifePrediction(
    val birthNakshatra: BirthNakshatraResult,
    val ayanamsa: Double,
    val planetPositions: Map<PlanetName, Double>,
    val dasaPeriods: List<DasaPeriod>,
    val moonSiderealLongitude: Double,
    val currentGochara: List<GocharaResult> = emptyList(),
    val ashtakavargaScores: Map<String, Int> = emptyMap(),
    val currentActiveDasa: DasaPeriod? = null,
    val muhurtha: VedicMuhurthaData? = null
)
