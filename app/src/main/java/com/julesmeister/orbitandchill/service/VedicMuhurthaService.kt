package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
import java.time.*
import kotlin.math.*

data class TarabalaResult(
    val name: String,
    val nature: VedicEventNature,
    val cycle: Int,
    val description: String
)

data class ChandrabalaResult(
    val houseFromMoon: Int,
    val isGood: Boolean,
    val description: String
)

data class PanchakaResult(
    val name: String,
    val isGood: Boolean,
    val description: String
)

enum class GhatakaType(val label: String, val effect: String) {
    MoonSign("Moon sign", "harm to your reputation"),
    TithiGroup("Lunar day", "emotional strain"),
    WeekDay("Weekday", "physical strain or minor injury"),
    MoonConstellation("Moon's star", "emotional strain"),
    Lagna("Rising sign", "physical strain or minor injury")
}

data class GhatakaResult(
    val types: List<GhatakaType>,
    val isActive: Boolean
)

data class TravelMuhurthaResult(
    val goodLunarDay: Boolean,
    val badLunarDay: Boolean,
    val goodConstellation: Boolean,
    val badConstellation: Boolean,
    val badForEast: Boolean,
    val badForSouth: Boolean,
    val badForWest: Boolean,
    val badForNorth: Boolean,
    val goodLagna: Boolean,
    val bestLagna: Boolean,
    val worstLagna: Boolean,
    val badLagna: Boolean,
    val goodPlanetsInLagna: Boolean,
    val goodMoonJupiterYoga: Boolean,
    val fortifiedMoonYoga: Boolean,
    val strongJupiterYoga: Boolean,
    val easyPeacefulYoga: Boolean,
    val neutralizeBadYoga: Boolean,
    val strongBeneficsYoga: Boolean,
    val idealPlanetsYoga: Boolean
)

object VedicMuhurthaService {

    val TARABALA_NAMES = listOf(
        "Janma", "Sampat", "Vipat", "Kshema", "Pratyak",
        "Sadhana", "Naidhana", "Mitra", "ParamaMitra"
    )

    val TARABALA_DESCRIPTIONS = mapOf(
        "Janma" to "Your own birth star returns: a sensitive day for health",
        "Sampat" to "A day linked to wealth and gains",
        "Vipat" to "A day linked to losses and mishaps",
        "Kshema" to "A day of wellbeing and prosperity",
        "Pratyak" to "A day of obstacles and pushback",
        "Sadhana" to "A day for achieving what you set out to do",
        "Naidhana" to "The most difficult star of the cycle",
        "Mitra" to "A friendly, supportive day",
        "ParamaMitra" to "A very friendly, supportive day"
    )

    val TARABALA_NATURES = mapOf(
        "Janma" to VedicEventNature.Bad,
        "Sampat" to VedicEventNature.Good,
        "Vipat" to VedicEventNature.Bad,
        "Kshema" to VedicEventNature.Good,
        "Pratyak" to VedicEventNature.Bad,
        "Sadhana" to VedicEventNature.Good,
        "Naidhana" to VedicEventNature.Bad,
        "Mitra" to VedicEventNature.Good,
        "ParamaMitra" to VedicEventNature.Good
    )

    fun calculateAllMuhurtha(
        birthDateTime: LocalDateTime,
        timezone: String,
        latitude: Double,
        longitude: Double,
        currentDateTime: LocalDateTime = LocalDateTime.now()
    ): VedicMuhurthaData {
        val zoneId = ZoneId.of(timezone)
        val birthUtc = birthDateTime.atZone(zoneId).withZoneSameInstant(ZoneOffset.UTC)
        val currentUtc = currentDateTime.atZone(ZoneId.systemDefault()).withZoneSameInstant(ZoneOffset.UTC)

        val observer = Observer(latitude, longitude, 0.0)
        val ayanamsa = VedicLifePredictionService.calculateLahiriAyanamsaInternally(birthUtc)

        fun toAstroTime(utc: ZonedDateTime) = Time(
            utc.year, utc.monthValue, utc.dayOfMonth,
            utc.hour, utc.minute, utc.second.toDouble()
        )

        fun siderealMoonLon(utc: ZonedDateTime): Double {
            val t = toAstroTime(utc)
            val geo = geoVector(Body.Moon, t, Aberration.Corrected)
            val ecliptic = equatorialToEcliptic(geo)
            var lon = ecliptic.elon - VedicLifePredictionService.calculateLahiriAyanamsaInternally(utc)
            while (lon < 0) lon += 360
            while (lon >= 360) lon -= 360
            return lon
        }

        fun toNakshatraIndex(lon: Double) = (lon / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        fun toSignIndex(lon: Double) = (lon / 30.0).toInt() % 12

        val birthMoonLon = siderealMoonLon(birthUtc)
        val currentMoonLon = siderealMoonLon(currentUtc)

        val birthNakshatraIdx = toNakshatraIndex(birthMoonLon)
        val currentNakshatraIdx = toNakshatraIndex(currentMoonLon)
        val birthMoonSignIdx = toSignIndex(birthMoonLon)
        val currentMoonSignIdx = toSignIndex(currentMoonLon)

        val tarabala = calculateTarabala(birthNakshatraIdx, currentNakshatraIdx)
        val chandrabala = calculateChandrabala(birthMoonSignIdx, currentMoonSignIdx)
        val panchaka = calculatePanchaka(currentUtc, currentMoonLon, observer)
        val ghataka = calculateGhatakaChakra(birthMoonSignIdx, currentMoonSignIdx, currentNakshatraIdx, currentUtc, observer)
        val travel = calculateTravelMuhurtha(currentUtc, birthMoonSignIdx, birthMoonLon, observer, ayanamsa)

        return VedicMuhurthaData(
            tarabala = tarabala,
            chandrabala = chandrabala,
            panchaka = panchaka,
            ghataka = ghataka,
            travel = travel
        )
    }

    private fun calculateTarabala(birthNakshatraIdx: Int, currentNakshatraIdx: Int): TarabalaResult {
        val counter = if (birthNakshatraIdx > currentNakshatraIdx) {
            (27 - birthNakshatraIdx) + currentNakshatraIdx + 1
        } else if (birthNakshatraIdx == currentNakshatraIdx) {
            1
        } else {
            (currentNakshatraIdx - birthNakshatraIdx) + 1
        }

        val cycle = ceil(counter / 9.0).toInt()
        val tarabalaIndex = if (counter > 9) {
            val mod = counter % 9
            if (mod == 0) 8 else mod - 1
        } else {
            counter - 1
        }

        val name = TARABALA_NAMES[tarabalaIndex]
        val cycleText = when (cycle) {
            1 -> "felt at full strength"
            2 -> "felt at about half strength"
            else -> "only faintly felt"
        }
        val description = "${TARABALA_DESCRIPTIONS[name]}, $cycleText."

        return TarabalaResult(
            name = name,
            nature = TARABALA_NATURES[name] ?: VedicEventNature.Neutral,
            cycle = cycle,
            description = description
        )
    }

    private fun calculateChandrabala(birthMoonSignIdx: Int, currentMoonSignIdx: Int): ChandrabalaResult {
        val houseFromMoon = if (currentMoonSignIdx >= birthMoonSignIdx)
            currentMoonSignIdx - birthMoonSignIdx + 1
        else
            (12 - birthMoonSignIdx) + currentMoonSignIdx + 1

        val isBad = houseFromMoon in listOf(6, 8, 12)
        val description = if (isBad)
            "Today's Moon is ${ordinal(houseFromMoon)} from your birth Moon sign, a weaker spot. " +
            "The effect softens when the Moon is growing brighter or the star strength is good."
        else
            "Today's Moon is ${ordinal(houseFromMoon)} from your birth Moon sign, a supportive spot."

        return ChandrabalaResult(
            houseFromMoon = houseFromMoon,
            isGood = !isBad,
            description = description
        )
    }

    private fun calculatePanchaka(
        utc: ZonedDateTime,
        moonLon: Double,
        observer: Observer
    ): PanchakaResult {
        val t = Time(utc.year, utc.monthValue, utc.dayOfMonth,
            utc.hour, utc.minute, utc.second.toDouble())

        val lunarDay = ((moonLon - sunLon(utc, observer) + 360) % 360 / 12.0).toInt() + 1
        val constellationIdx = (moonLon / (360.0 / 27.0)).toInt() + 1
        val weekdayIdx = utc.dayOfWeek.value // Monday=1..Sunday=7
        val risingSignIdx = calculateRisingSignApprox(utc, observer) + 1

        val total = (lunarDay + constellationIdx + weekdayIdx + risingSignIdx).toDouble()
        val panchakaNumber = (total % 9.0).toInt()

        val (name, isGood) = when (panchakaNumber) {
            1 -> "Mrityu (danger)" to false
            2 -> "Agni (risk from fire)" to false
            4 -> "Raja (bad results)" to false
            6 -> "Chora (evil happenings)" to false
            8 -> "Roga (disease)" to false
            else -> "Shubha (auspicious)" to true
        }

        val description = if (isGood)
            "A clear five-fold check. Traditionally this matters most for big occasions like weddings or moving house."
        else
            "Flags ${name.substringAfter("(").substringBefore(")")}. Traditionally this matters most for big occasions " +
                "like weddings or moving house, less for everyday matters."

        return PanchakaResult(name = name, isGood = isGood, description = description)
    }

    private fun calculateGhatakaChakra(
        birthMoonSignIdx: Int,
        currentMoonSignIdx: Int,
        currentNakshatraIdx: Int,
        utc: ZonedDateTime,
        observer: Observer
    ): GhatakaResult {
        val ghatakaTable = mapOf(
            0 to GhatakaRow(0, "Nanda", 1, 10, 0, 6),   // Aries
            1 to GhatakaRow(5, "Purna", 7, 13, 1, 7),    // Taurus
            2 to GhatakaRow(10, "Bhadra", 2, 15, 3, 9),  // Gemini
            3 to GhatakaRow(4, "Bhadra", 4, 17, 6, 0),   // Cancer
            4 to GhatakaRow(9, "Jaya", 7, 19, 9, 3),     // Leo
            5 to GhatakaRow(2, "Purna", 7, 22, 11, 5),   // Virgo
            6 to GhatakaRow(8, "Rikta", 5, 24, 5, 11),   // Libra
            7 to GhatakaRow(1, "Nanda", 6, 27, 1, 7),    // Scorpio
            8 to GhatakaRow(11, "Jaya", 6, 1, 8, 2),     // Sagittarius
            9 to GhatakaRow(4, "Rikta", 3, 4, 10, 4),    // Capricorn
            10 to GhatakaRow(8, "Jaya", 5, 6, 2, 8),     // Aquarius
            11 to GhatakaRow(10, "Purna", 5, 9, 4, 10)   // Pisces
        )

        val row = ghatakaTable[birthMoonSignIdx] ?: return GhatakaResult(emptyList(), false)

        val activeTypes = mutableListOf<GhatakaType>()

        if (currentMoonSignIdx == row.moonSignIdx) activeTypes.add(GhatakaType.MoonSign)
        if (getTithiGroup(currentNakshatraIdx, utc, observer) == row.tithiGroup)
            activeTypes.add(GhatakaType.TithiGroup)
        if (utc.dayOfWeek.value == row.weekday)
            activeTypes.add(GhatakaType.WeekDay)
        if (currentNakshatraIdx + 1 == row.constellationNumber)
            activeTypes.add(GhatakaType.MoonConstellation)
        val risingSign = calculateRisingSignApprox(utc, observer)
        if (risingSign == row.lagnaSameSex || risingSign == row.lagnaOppositeSex)
            activeTypes.add(GhatakaType.Lagna)

        return GhatakaResult(types = activeTypes, isActive = activeTypes.isNotEmpty())
    }

    private data class GhatakaRow(
        val moonSignIdx: Int,
        val tithiGroup: String,
        val weekday: Int,
        val constellationNumber: Int,
        val lagnaSameSex: Int,
        val lagnaOppositeSex: Int
    )

    private fun calculateTravelMuhurtha(
        utc: ZonedDateTime,
        birthMoonSignIdx: Int,
        birthMoonLon: Double,
        observer: Observer,
        ayanamsa: Double
    ): TravelMuhurthaResult {
        val t = Time(utc.year, utc.monthValue, utc.dayOfMonth,
            utc.hour, utc.minute, utc.second.toDouble())

        val moonLon = getPlanetSiderealLon(Body.Moon, t, observer, ayanamsa)
        val lunarDay = ((moonLon - sunLon(utc, observer) + 360) % 360 / 12.0).toInt() + 1
        val risingSign = calculateRisingSignApprox(utc, observer)
        val nakshatraIdx = (moonLon / (360.0 / 27.0)).toInt()
        val weekdayIdx = utc.dayOfWeek.value

        return TravelMuhurthaResult(
            goodLunarDay = lunarDay in listOf(2, 3, 5, 7, 10, 11, 13),
            badLunarDay = lunarDay in listOf(1, 14, 15), // 1=new moon-ish, 14, 15=full moon
            goodConstellation = nakshatraIdx in listOf(4, 0, 7, 6, 12, 16, 21, 18, 22, 25),
            badConstellation = nakshatraIdx in listOf(2, 1, 8, 15, 10, 11, 5),
            badForEast = weekdayIdx in listOf(7, 2), // Saturday(7) or Monday(2)
            badForSouth = weekdayIdx == 5, // Thursday(5)
            badForWest = weekdayIdx in listOf(1, 6), // Sunday(1) or Friday(6)
            badForNorth = weekdayIdx in listOf(4, 3), // Wednesday(4) or Tuesday(3)
            goodLagna = risingSign in listOf(0, 1, 3, 4, 6, 8), // Aries, Taurus, Cancer, Leo, Libra, Sagittarius
            bestLagna = risingSign == birthMoonSignIdx,
            worstLagna = false, // Requires Janma Lagna calculation - simplified
            badLagna = false,   // Requires Janma Lagna calculation - simplified
            goodPlanetsInLagna = false, // Requires full planet dignity check - simplified
            goodMoonJupiterYoga = false,
            fortifiedMoonYoga = false,
            strongJupiterYoga = false,
            easyPeacefulYoga = false,
            neutralizeBadYoga = false,
            strongBeneficsYoga = false,
            idealPlanetsYoga = false
        )
    }

    private fun sunLon(utc: ZonedDateTime, observer: Observer): Double {
        val t = Time(utc.year, utc.monthValue, utc.dayOfMonth, utc.hour, utc.minute, utc.second.toDouble())
        val geo = geoVector(Body.Sun, t, Aberration.Corrected)
        return equatorialToEcliptic(geo).elon
    }

    private fun getPlanetSiderealLon(body: Body, time: Time, observer: Observer, ayanamsa: Double): Double {
        val geo = geoVector(body, time, Aberration.Corrected)
        var lon = equatorialToEcliptic(geo).elon - ayanamsa
        while (lon < 0) lon += 360; while (lon >= 360) lon -= 360
        return lon
    }

    private fun calculateRisingSignApprox(utc: ZonedDateTime, observer: Observer): Int {
        val t = Time(utc.year, utc.monthValue, utc.dayOfMonth, utc.hour, utc.minute, utc.second.toDouble())
        val sidTime = siderealTime(t)
        val lst = (sidTime + observer.longitude / 15.0)
        val obliquity = 23.439291
        val ascendant = atan2(-cos(obliquity * PI / 180) * sin(lst * 15 * PI / 180),
            cos(lst * 15 * PI / 180))
        val ascDeg = (ascendant * 180 / PI + 360) % 360
        return (ascDeg / 30.0).toInt() % 12
    }

    private fun getTithiGroup(nakshatraIdx: Int, utc: ZonedDateTime, observer: Observer): String {
        val moonLon = getPlanetSiderealLon(Body.Moon,
            Time(utc.year, utc.monthValue, utc.dayOfMonth, utc.hour, utc.minute, utc.second.toDouble()),
            observer, 0.0)
        val lunarDay = ((moonLon - sunLon(utc, observer) + 360) % 360 / 12.0).toInt() + 1
        return when {
            lunarDay in listOf(1, 6, 11, 16, 21, 26) -> "Nanda"
            lunarDay in listOf(2, 7, 12, 17, 22, 27) -> "Bhadra"
            lunarDay in listOf(3, 8, 13, 18, 23, 28) -> "Jaya"
            lunarDay in listOf(4, 9, 14, 19, 24, 29) -> "Rikta"
            else -> "Purna"
        }
    }

    private fun ordinal(n: Int) = when (n) {
        1 -> "1st"; 2 -> "2nd"; 3 -> "3rd"
        else -> "${n}th"
    }
}

data class VedicMuhurthaData(
    val tarabala: TarabalaResult,
    val chandrabala: ChandrabalaResult,
    val panchaka: PanchakaResult,
    val ghataka: GhatakaResult,
    val travel: TravelMuhurthaResult
)
