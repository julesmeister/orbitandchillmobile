package com.julesmeister.orbitandchill.data

import java.time.LocalDateTime

enum class VedicEventNature(val label: String) {
    Empty(""),
    Good("Good"),
    Neutral("Neutral"),
    Bad("Bad")
}

data class VedicCalculatorResult(
    val occurring: Boolean,
    val natureOverride: VedicEventNature = VedicEventNature.Empty,
    val descriptionOverride: String = ""
) {
    companion object {
        val NOT_OCCURRING = VedicCalculatorResult(occurring = false)
        val IS_OCCURRING = VedicCalculatorResult(occurring = true)
    }
}

@JvmInline
value class PlanetName(val name: String) {
    companion object {
        private val ALL = listOf("Sun","Moon","Mars","Mercury","Jupiter","Venus","Saturn","Rahu","Ketu")
        val Sun = PlanetName("Sun")
        val Moon = PlanetName("Moon")
        val Mars = PlanetName("Mars")
        val Mercury = PlanetName("Mercury")
        val Jupiter = PlanetName("Jupiter")
        val Venus = PlanetName("Venus")
        val Saturn = PlanetName("Saturn")
        val Rahu = PlanetName("Rahu")
        val Ketu = PlanetName("Ketu")
        fun all() = ALL.map { PlanetName(it) }
        fun parse(s: String): PlanetName? = if (s in ALL) PlanetName(s) else null
    }
    override fun toString() = name
}

data class DasaPeriod(
    val lord: PlanetName,
    val parentLord: PlanetName,
    val level: Int,
    val levelName: String,
    val startTime: LocalDateTime,
    val endTime: LocalDateTime,
    val durationHours: Double,
    val nature: VedicEventNature,
    val description: String
) {
    val durationDays: Double get() = durationHours / 24.0
}

data class Nakshatra(
    val name: String,
    val lord: PlanetName,
    val degrees: Double
) {
    companion object {
        val ALL = listOf(
            "Ashwini" to PlanetName.Ketu,
            "Bharani" to PlanetName.Venus,
            "Krittika" to PlanetName.Sun,
            "Rohini" to PlanetName.Moon,
            "Mrigashira" to PlanetName.Mars,
            "Ardra" to PlanetName.Rahu,
            "Punarvasu" to PlanetName.Jupiter,
            "Pushya" to PlanetName.Saturn,
            "Ashlesha" to PlanetName.Mercury,
            "Magha" to PlanetName.Ketu,
            "Purva Phalguni" to PlanetName.Venus,
            "Uttara Phalguni" to PlanetName.Sun,
            "Hasta" to PlanetName.Moon,
            "Chitra" to PlanetName.Mars,
            "Swati" to PlanetName.Rahu,
            "Vishakha" to PlanetName.Jupiter,
            "Anuradha" to PlanetName.Saturn,
            "Jyeshtha" to PlanetName.Mercury,
            "Mula" to PlanetName.Ketu,
            "Purva Ashadha" to PlanetName.Venus,
            "Uttara Ashadha" to PlanetName.Sun,
            "Shravana" to PlanetName.Moon,
            "Dhanishta" to PlanetName.Mars,
            "Shatabhisha" to PlanetName.Rahu,
            "Purva Bhadrapada" to PlanetName.Jupiter,
            "Uttara Bhadrapada" to PlanetName.Saturn,
            "Revati" to PlanetName.Mercury
        )
        fun forMoonLongitude(moonSiderealDegrees: Double): Nakshatra {
            val index = (moonSiderealDegrees / (360.0 / 27.0)).toInt().coerceIn(0, 26)
            val (name, lord) = ALL[index]
            return Nakshatra(name, lord, moonSiderealDegrees)
        }
    }
}

data class VimshottariDasaConfig(
    val planet: PlanetName,
    val years: Double
) {
    companion object {
        val DASA_PERIODS = listOf(
            VimshottariDasaConfig(PlanetName.Sun, 6.0),
            VimshottariDasaConfig(PlanetName.Moon, 10.0),
            VimshottariDasaConfig(PlanetName.Mars, 7.0),
            VimshottariDasaConfig(PlanetName.Rahu, 18.0),
            VimshottariDasaConfig(PlanetName.Jupiter, 16.0),
            VimshottariDasaConfig(PlanetName.Saturn, 19.0),
            VimshottariDasaConfig(PlanetName.Mercury, 17.0),
            VimshottariDasaConfig(PlanetName.Ketu, 7.0),
            VimshottariDasaConfig(PlanetName.Venus, 20.0)
        )
        val TOTAL_YEARS = DASA_PERIODS.sumOf { it.years }
    }
}

data class BirthNakshatraResult(
    val nakshatra: Nakshatra,
    val elapsedFraction: Double,
    val remainingFraction: Double,
    val startingDasaLord: PlanetName,
    val startingDasaBalanceYears: Double
)
