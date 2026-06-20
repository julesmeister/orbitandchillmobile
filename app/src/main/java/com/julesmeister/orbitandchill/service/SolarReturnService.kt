package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import io.github.cosinekitty.astronomy.*
import com.julesmeister.orbitandchill.service.solarreturn.SolarReturnPlanetMeanings
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.ZoneOffset

data class SolarReturnPlanetInterpretation(
    val planet: String,
    val house: Int,
    val sign: String,
    val interpretation: String
)

data class SolarReturnHouseInterpretation(
    val house: Int,
    val sign: String,
    val interpretation: String
)

data class SolarReturnResult(
    val solarReturnDateTime: LocalDateTime,
    val solarReturnChart: NatalChartData,
    val natalSunLongitude: Double,
    val risingSign: String,
    val risingSignDegree: Double,
    val year: Int,
    val planetsInHouses: List<SolarReturnPlanetInterpretation>,
    val houseInterpretations: List<SolarReturnHouseInterpretation>,
    val houseMeanings: Map<Int, String>,
    val summaryTheme: String
)

object SolarReturnService {

    fun calculateSolarReturn(
        person: Person,
        chartData: NatalChartData
    ): SolarReturnResult {
        val natalSun = chartData.planets.find { it.name == "sun" }
            ?: throw IllegalStateException("Natal Sun position not found")
        val natalSunLongitude = natalSun.longitude

        val today = LocalDate.now()
        val birthDate = person.birthDateTime.toLocalDate()
        val birthdayThisYear = birthDate.withYear(today.year)
        val targetYear = if (today < birthdayThisYear) today.year - 1 else today.year

        val srTime = findSolarReturnTime(
            natalSunLongitude = natalSunLongitude,
            birthDateTime = person.birthDateTime,
            timezone = person.timezone,
            targetYear = targetYear
        )

        val srLocalDateTime = toLocalDateTime(srTime, person.timezone)

        val srChart = calculatePlanetaryPositions(srTime, person.latitude, person.longitude)

        val risingSignIndex = (srChart.ascendant / 30.0).toInt().coerceIn(0, 11)
        val risingSign = ZODIAC_SIGNS[risingSignIndex]

        val planetsByHouse = srChart.planets
            .filter { it.isPlanet }
            .groupBy { it.house }

        val planetsInHouses = srChart.planets
            .filter { it.isPlanet }
            .sortedBy { it.house }
            .map { planet ->
                SolarReturnPlanetInterpretation(
                    planet = planet.name.replaceFirstChar { it.uppercase() },
                    house = planet.house,
                    sign = planet.sign,
                    interpretation = SolarReturnPlanetMeanings.getPlanetInHouseInterpretation(planet.name, planet.house)
                )
            }

        val houseInterpretations = srChart.houses.map { house ->
            val planetsInThisHouse = planetsByHouse[house.number]?.map { it.name.replaceFirstChar { c -> c.uppercase() } } ?: emptyList()
            SolarReturnHouseInterpretation(
                house = house.number,
                sign = house.sign,
                interpretation = buildHouseInterpretation(house.number, house.sign, planetsInThisHouse)
            )
        }

        val ascendantHouse = srChart.houses.find { it.number == 1 }
        val summaryTheme = buildSummaryTheme(risingSign, ascendantHouse?.sign ?: risingSign, planetsInHouses)

        return SolarReturnResult(
            solarReturnDateTime = srLocalDateTime,
            solarReturnChart = srChart,
            natalSunLongitude = natalSunLongitude,
            risingSign = risingSign,
            risingSignDegree = srChart.ascendant,
            year = targetYear,
            planetsInHouses = planetsInHouses,
            houseInterpretations = houseInterpretations,
            houseMeanings = HOUSE_THEMES.mapIndexed { index, theme -> (index + 1) to theme }.toMap(),
            summaryTheme = summaryTheme
        )
    }

    private fun findSolarReturnTime(
        natalSunLongitude: Double,
        birthDateTime: LocalDateTime,
        timezone: String,
        targetYear: Int
    ): Time {
        val zoneId = ZoneId.of(timezone)
        val birthdayNoon = LocalDateTime.of(targetYear, birthDateTime.month, birthDateTime.dayOfMonth, 12, 0)
        val startUtc = birthdayNoon.atZone(zoneId).withZoneSameInstant(ZoneOffset.UTC)
        val startTime = Time(
            startUtc.year, startUtc.monthValue, startUtc.dayOfMonth,
            startUtc.hour, startUtc.minute, startUtc.second.toDouble()
        )

        val limitDays = 4.0
        val result = searchSunLongitude(natalSunLongitude, startTime, limitDays)
        if (result != null) return result

        val endUtc = startUtc.plusDays(3)
        val endTime = Time(
            endUtc.year, endUtc.monthValue, endUtc.dayOfMonth,
            endUtc.hour, endUtc.minute, endUtc.second.toDouble()
        )
        return binarySearchSunLongitude(natalSunLongitude, startTime, endTime)
    }

    private fun binarySearchSunLongitude(targetLon: Double, startTime: Time, endTime: Time): Time {
        var lo = startTime.ut
        var hi = endTime.ut
        val precision = 1.0 / 86400.0

        while (hi - lo > precision) {
            val mid = (lo + hi) / 2.0
            val midTime = Time(mid)
            val lon = sunLongitudeAt(midTime)

            var diff = lon - targetLon
            if (diff > 180) diff -= 360
            if (diff < -180) diff += 360

            if (diff < 0) lo = mid else hi = mid
        }

        return Time((lo + hi) / 2.0)
    }

    private fun sunLongitudeAt(time: Time): Double {
        return sunPosition(time).elon
    }

    private fun toLocalDateTime(time: Time, timezone: String): LocalDateTime {
        val dt = time.toDateTime()
        val utcDT = LocalDateTime.of(dt.year, dt.month, dt.day, dt.hour, dt.minute, dt.second.toInt())
        return utcDT.atZone(ZoneOffset.UTC).withZoneSameInstant(ZoneId.of(timezone)).toLocalDateTime()
    }

    private fun buildHouseInterpretation(house: Int, sign: String, planets: List<String>): String {
        val houseMeaning = HOUSE_THEMES.getOrNull(house - 1) ?: ""
        return if (planets.isNotEmpty()) {
            val planetList = planets.joinToString(", ")
            "With $planetList in the ${ordinalHouse(house)} House ($houseMeaning), the focus is on ${houseThemeLower(house)}. " +
                    "These planetary energies activate this area of life for the year ahead."
        } else {
            "The ${ordinalHouse(house)} House ($houseMeaning) has no planets this year. " +
                    "The focus quietly shifts to ${houseThemeLower(house)} as the ruling sign $sign influences this domain."
        }
    }

    private fun buildSummaryTheme(risingSign: String, ascSign: String, planets: List<SolarReturnPlanetInterpretation>): String {
        val prominentHouse = planets.groupBy { it.house }.maxByOrNull { it.value.size }?.key ?: 1
        val houseMeaning = HOUSE_THEMES.getOrNull(prominentHouse - 1) ?: "personal growth"
        val planetsInProminent = planets.filter { it.house == prominentHouse }.map { it.planet }
        val planetList = if (planetsInProminent.isNotEmpty()) planetsInProminent.joinToString(", ") else "the solar energy"
        return "This Solar Return year emphasizes $houseMeaning, with the Ascendant in $ascSign. " +
                "The ${ordinalHouse(prominentHouse)} House is the most active area, " +
                "activated by $planetList, directing attention to ${houseThemeFor(prominentHouse)}."
    }

    private fun ordinalHouse(n: Int): String = "$n${ordinalSuffix(n)}"

    private fun houseThemeFor(house: Int): String = when (house) {
        1 -> "self-image, identity, and new beginnings"
        2 -> "finances, values, and self-worth"
        3 -> "communication, learning, and local connections"
        4 -> "home, family, and emotional foundations"
        5 -> "creativity, romance, and self-expression"
        6 -> "health, daily routines, and service"
        7 -> "relationships, partnerships, and contracts"
        8 -> "transformation, shared resources, and intimacy"
        9 -> "travel, education, and spiritual expansion"
        10 -> "career, public image, and life direction"
        11 -> "friendships, community, and aspirations"
        12 -> "solitude, spirituality, and hidden matters"
        else -> "life"
    }

    private fun houseThemeLower(house: Int): String = when (house) {
        1 -> "personal identity and self-discovery"
        2 -> "financial stability and building resources"
        3 -> "connecting with your local environment"
        4 -> "nurturing your home and inner security"
        5 -> "creative expression and joyful pursuits"
        6 -> "improving daily habits and wellbeing"
        7 -> "cultivating meaningful partnerships"
        8 -> "embracing transformation and shared depth"
        9 -> "expanding horizons through knowledge"
        10 -> "achieving career goals and public recognition"
        11 -> "building community and collective visions"
        12 -> "integrating solitude and spiritual wisdom"
        else -> "personal evolution"
    }

    private fun ordinalSuffix(n: Int): String = when {
        n % 100 in 11..13 -> "th"
        n % 10 == 1 -> "st"
        n % 10 == 2 -> "nd"
        n % 10 == 3 -> "rd"
        else -> "th"
    }
}
