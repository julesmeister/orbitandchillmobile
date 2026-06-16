package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import java.time.*
import kotlin.math.*

data class VedicKutaResult(
    val totalScorePercent: Int,
    val criteria: List<KutaCriterion>
)

data class KutaCriterion(
    val name: String,
    val maxPoints: Int,
    val earnedPoints: Int,
    val nature: VedicEventNature,
    val description: String,
    val maleInfo: String = "",
    val femaleInfo: String = ""
)

object VedicKutaService {

    private const val TOTAL_NAKSHATRAS = 27.0
    private const val NAKSHATRA_SPAN = 360.0 / TOTAL_NAKSHATRAS

    private val NAVAGRAHA = listOf("Sun","Moon","Mars","Mercury","Jupiter","Venus","Saturn","Rahu","Ketu")

    private val ZODIAC_SIGNS = listOf(
        "Aries","Taurus","Gemini","Cancer","Leo","Virgo",
        "Libra","Scorpio","Sagittarius","Capricorn","Aquarius","Pisces"
    )

    private val SIGN_LORDS = mapOf(
        0 to "Mars", 1 to "Venus", 2 to "Mercury", 3 to "Moon",
        4 to "Sun", 5 to "Mercury", 6 to "Venus", 7 to "Mars",
        8 to "Jupiter", 9 to "Saturn", 10 to "Saturn", 11 to "Jupiter"
    )

    private val PLANET_FRIENDS = mapOf(
        "Sun" to listOf("Moon","Mars","Jupiter"),
        "Moon" to listOf("Sun","Mercury"),
        "Mars" to listOf("Sun","Moon","Jupiter"),
        "Mercury" to listOf("Sun","Venus"),
        "Jupiter" to listOf("Sun","Moon","Mars"),
        "Venus" to listOf("Mercury","Saturn"),
        "Saturn" to listOf("Mercury","Venus")
    )
    private val PLANET_ENEMIES = mapOf(
        "Sun" to listOf("Venus","Saturn"),
        "Moon" to emptyList(),
        "Mars" to listOf("Mercury"),
        "Mercury" to listOf("Moon"),
        "Jupiter" to listOf("Venus","Mercury"),
        "Venus" to listOf("Sun","Moon"),
        "Saturn" to listOf("Sun","Moon","Mars")
    )

    private val CONSTELLATION_NAMES = listOf(
        "Ashwini","Bharani","Krittika","Rohini","Mrigashira","Ardra",
        "Punarvasu","Pushya","Ashlesha","Magha","Purva Phalguni","Uttara Phalguni",
        "Hasta","Chitra","Swati","Vishakha","Anuradha","Jyeshtha",
        "Mula","Purva Ashadha","Uttara Ashadha","Shravana","Dhanishtha","Shatabhisha",
        "Purva Bhadrapada","Uttara Bhadrapada","Revati"
    )

    private val CONSTELLATION_ANIMALS = listOf(
        "Horse" to "Male", "Elephant" to "Male", "Sheep" to "Female",
        "Serpent" to "Male", "Serpent" to "Female", "Dog" to "Female",
        "Cat" to "Female", "Sheep" to "Male", "Cat" to "Male",
        "Rat" to "Male", "Rat" to "Female", "Cow" to "Female",
        "Buffalo" to "Female", "Tiger" to "Female", "Buffalo" to "Male",
        "Tiger" to "Male", "Hare" to "Female", "Hare" to "Male",
        "Dog" to "Male", "Monkey" to "Female", "Mongoose" to "Female",
        "Monkey" to "Male", "Lion" to "Female", "Horse" to "Female",
        "Lion" to "Male", "Cow" to "Male", "Elephant" to "Female"
    )

    private val GANA_MAP = listOf(
        "Deva","Rakshasa","Rakshasa","Manusha","Deva","Rakshasa",
        "Deva","Deva","Rakshasa","Rakshasa","Manusha","Manusha",
        "Deva","Rakshasa","Deva","Rakshasa","Deva","Rakshasa",
        "Rakshasa","Manusha","Manusha","Deva","Rakshasa","Rakshasa",
        "Manusha","Manusha","Deva"
    )

    private val NADI_MAP = listOf(
        "Vatha","Pitha","Sleshma","Sleshma","Pitha","Vatha",
        "Vatha","Pitha","Sleshma","Sleshma","Pitha","Vatha",
        "Vatha","Pitha","Sleshma","Sleshma","Pitha","Vatha",
        "Vatha","Pitha","Sleshma","Sleshma","Pitha","Vatha",
        "Vatha","Pitha","Sleshma"
    )

    private val VARNA_BY_SIGN = listOf(2, 1, 2, 4, 3, 1, 3, 4, 3, 1, 2, 4)

    private val VASYA_TABLE = mapOf(
        0 to listOf(4, 7), 1 to listOf(3, 6), 2 to listOf(5),
        3 to listOf(7, 8), 4 to listOf(6), 5 to listOf(11, 2),
        6 to listOf(9, 5), 7 to listOf(3), 8 to listOf(11),
        9 to listOf(0, 10), 10 to listOf(0), 11 to listOf(9)
    )

    private val RAJJU_GROUP = listOf(
        1,2,5,1,4,2,1,3,5,2,1,3,4,2,3,1,2,4,1,4,3,1,5,4,5,3,1
    )
    private val RAJJU_NAMES = mapOf(1 to "Pada (foot)", 2 to "Kati (waist)", 3 to "Udara (stomach)", 4 to "Kanta (neck)", 5 to "Sira (head)")

    private val VEDHA_PAIRS = setOf(
        0 to 17, 1 to 16, 2 to 15, 3 to 14, 4 to 13,
        5 to 21, 6 to 20, 7 to 19, 8 to 18, 9 to 26,
        10 to 25, 11 to 24, 12 to 23
    )

    private const val YONI_FRIENDLY_THRESHOLD = 3

    private val YONI_MATRIX = arrayOf(
        intArrayOf(0,0,0,0,0,0,0,0,0,0,0,0,0,0,0), // index 0 unused
        intArrayOf(0,4,2,2,3,2,2,2,1,0,1,3,3,2,1), // Horse=1
        intArrayOf(0,2,4,3,3,2,2,2,2,3,1,2,3,2,0), // Elephant=2
        intArrayOf(0,2,3,4,2,1,2,1,3,3,1,2,0,3,1), // Sheep=3
        intArrayOf(0,3,3,2,4,2,1,1,1,1,2,2,2,0,2), // Serpent=4
        intArrayOf(0,2,2,1,2,4,2,1,2,2,1,0,2,1,1), // Dog=5
        intArrayOf(0,2,2,2,1,2,4,0,2,2,1,3,3,2,1), // Cat=6
        intArrayOf(0,2,2,1,1,1,0,4,2,2,2,2,2,1,2), // Rat=7
        intArrayOf(0,1,2,3,1,2,2,2,4,3,0,3,2,2,1), // Cow=8
        intArrayOf(0,0,3,3,1,2,2,2,3,4,1,2,2,2,1), // Buffalo=9
        intArrayOf(0,1,1,1,2,1,1,2,0,1,4,1,1,2,1), // Tiger=10
        intArrayOf(0,1,2,2,2,0,3,2,3,2,1,4,2,2,1), // Hare=11
        intArrayOf(0,3,3,0,2,2,3,2,2,2,1,2,4,3,2), // Monkey=12
        intArrayOf(0,2,2,3,0,1,2,1,2,2,2,2,3,4,2), // Mongoose=13
        intArrayOf(0,1,0,1,2,1,1,2,1,2,1,1,2,2,4)  // Lion=14
    )

    private val ANIMAL_NAMES = mapOf(
        "Horse" to 1, "Elephant" to 2, "Sheep" to 3, "Serpent" to 4,
        "Dog" to 5, "Cat" to 6, "Rat" to 7, "Cow" to 8,
        "Buffalo" to 9, "Tiger" to 10, "Hare" to 11, "Monkey" to 12,
        "Mongoose" to 13, "Lion" to 14
    )

    data class SiderealData(val nakshatraIdx: Int, val moonSignIdx: Int, val nakshatraLord: String)

    private fun computeSiderealData(localDateTime: LocalDateTime, timezone: String, lat: Double, lon: Double): SiderealData {
        val zoneId = ZoneId.of(timezone)
        val utc = localDateTime.atZone(zoneId).withZoneSameInstant(ZoneOffset.UTC)
        val ayanamsa = VedicLifePredictionService.calculateLahiriAyanamsaInternally(utc)
        val t = io.github.cosinekitty.astronomy.Time(
            utc.year, utc.monthValue, utc.dayOfMonth,
            utc.hour, utc.minute, utc.second.toDouble()
        )
        val obs = io.github.cosinekitty.astronomy.Observer(lat, lon, 0.0)
        val geo = io.github.cosinekitty.astronomy.geoVector(io.github.cosinekitty.astronomy.Body.Moon, t, io.github.cosinekitty.astronomy.Aberration.Corrected)
        val ecl = io.github.cosinekitty.astronomy.equatorialToEcliptic(geo)
        var moonLon = ecl.elon - ayanamsa; while (moonLon < 0) moonLon += 360; while (moonLon >= 360) moonLon -= 360
        val nakshatraIdx = (moonLon / NAKSHATRA_SPAN).toInt().coerceIn(0, 26)
        val moonSignIdx = (moonLon / 30.0).toInt() % 12
        val lordIdx = listOf(0,3,5,3,1,4,2,4,0,2,5,3,1,4,0,2,5,3,1,4,0,2,5,3,1,4,0)[nakshatraIdx]
        val lord = NAVAGRAHA[lordIdx]
        return SiderealData(nakshatraIdx, moonSignIdx, lord)
    }

    fun calculateKutaMatch(
        p1Birth: LocalDateTime, p1Tz: String, p1Lat: Double, p1Lon: Double,
        p2Birth: LocalDateTime, p2Tz: String, p2Lat: Double, p2Lon: Double
    ): VedicKutaResult {
        val male = computeSiderealData(p1Birth, p1Tz, p1Lat, p1Lon)
        val female = computeSiderealData(p2Birth, p2Tz, p2Lat, p2Lon)

        val criteria = mutableListOf<KutaCriterion>()

        // 1. Varna (1 pt)
        val mVarna = VARNA_BY_SIGN[male.moonSignIdx]
        val fVarna = VARNA_BY_SIGN[female.moonSignIdx]
        val varnaGood = mVarna >= fVarna
        criteria.add(KutaCriterion("Varna", 1, if (varnaGood) 1 else 0,
            if (varnaGood) VedicEventNature.Good else VedicEventNature.Bad,
            "Spiritual compatibility. Boy higher or equal Varna = good. Girl higher = bad.",
            "Varna $mVarna", "Varna $fVarna"))

        // 2. Vasya (2 pts)
        val vasyaGood = VASYA_TABLE[male.moonSignIdx]?.contains(female.moonSignIdx) == true ||
                VASYA_TABLE[female.moonSignIdx]?.contains(male.moonSignIdx) == true
        criteria.add(KutaCriterion("Vasya", 2, if (vasyaGood) 2 else 0,
            if (vasyaGood) VedicEventNature.Good else VedicEventNature.Bad,
            "Mutual attraction. One Moon sign should control the other.",
            if (VASYA_TABLE[male.moonSignIdx]?.contains(female.moonSignIdx) == true) "Controls female" else "No control",
            if (VASYA_TABLE[female.moonSignIdx]?.contains(male.moonSignIdx) == true) "Controls male" else "No control"))

        // 3. Dina (3 pts)
        val dinaCount = countFromSign(female.moonSignIdx, male.moonSignIdx)
        val dinaRem = dinaCount % 9
        val dinaGood = dinaRem in listOf(2, 4, 6, 8, 0)
        criteria.add(KutaCriterion("Dina", 3, if (dinaGood) 3 else 0,
            if (dinaGood) VedicEventNature.Good else VedicEventNature.Bad,
            "Day-to-day living. Count ${dinaCount} (rem ${dinaRem}) — ${if (dinaGood) "auspicious" else "inauspicious"}.",
            "Count $dinaCount", "Remainder $dinaRem"))

        // 4. Yoni (4 pts)
        val maleAnimalStr = CONSTELLATION_ANIMALS[male.nakshatraIdx].first
        val femaleAnimalStr = CONSTELLATION_ANIMALS[female.nakshatraIdx].first
        val maleGender = CONSTELLATION_ANIMALS[male.nakshatraIdx].second
        val femaleGender = CONSTELLATION_ANIMALS[female.nakshatraIdx].second
        val maleAniNum = ANIMALS[maleAnimalStr] ?: 0
        val femaleAniNum = ANIMALS[femaleAnimalStr] ?: 0
        val yoniGrade = YONI_MATRIX[maleAniNum][femaleAniNum]
        val (yoniNature, yoniPoints, yoniDesc) = if (maleAnimalStr == femaleAnimalStr && maleGender != femaleGender)
            Triple(VedicEventNature.Good, 4, "Perfect harmony — same animal, opposite gender")
        else if (yoniGrade >= YONI_FRIENDLY_THRESHOLD)
            Triple(VedicEventNature.Good, 4, "Friendly yoni — harmonious")
        else
            Triple(VedicEventNature.Bad, 0, "Incompatible yoni — constant quarrels")
        criteria.add(KutaCriterion("Yoni", 4, yoniPoints, yoniNature, yoniDesc, "$maleAnimalStr ($maleGender)", "$femaleAnimalStr ($femaleGender)"))

        // 5. Graha Maitram (5 pts)
        val maleLord = SIGN_LORDS[male.moonSignIdx] ?: ""
        val femaleLord = SIGN_LORDS[female.moonSignIdx] ?: ""
        val (grahaNature, grahaPts, grahaDesc) = if (maleLord == femaleLord)
            Triple(VedicEventNature.Good, 5, "Same lord — Graha Maitram obtains in full")
        else {
            val mfFriend = PLANET_FRIENDS[maleLord]?.contains(femaleLord) == true
            val fmFriend = PLANET_FRIENDS[femaleLord]?.contains(maleLord) == true
            val mfEnemy = PLANET_ENEMIES[maleLord]?.contains(femaleLord) == true
            val fmEnemy = PLANET_ENEMIES[femaleLord]?.contains(maleLord) == true
            when {
                mfFriend && fmFriend -> Triple(VedicEventNature.Good, 5, "Mutual friends — excellent mental compatibility")
                mfFriend || fmFriend -> Triple(VedicEventNature.Good, 5, "One is friend — passable")
                mfEnemy && fmEnemy -> Triple(VedicEventNature.Bad, 0, "Mutual enemies — avoid")
                else -> Triple(VedicEventNature.Neutral, 0, "Neutral — very ordinary")
            }
        }
        criteria.add(KutaCriterion("Graha Maitram", 5, grahaPts, grahaNature, grahaDesc, "Lord: $maleLord", "Lord: $femaleLord"))

        // 6. Guna (6 pts)
        val maleGana = GANA_MAP[male.nakshatraIdx]
        val femaleGana = GANA_MAP[female.nakshatraIdx]
        val countConstel = countFromConstellation(female.nakshatraIdx, male.nakshatraIdx)
        val (gunaNature, gunaPts, gunaDesc) = if (maleGana == femaleGana)
            Triple(VedicEventNature.Good, 6, "Same Gana ($maleGana) — temperamental harmony")
        else if (countConstel > 14)
            Triple(VedicEventNature.Neutral, 0, "Constellations far apart — evil is neutralized")
        else
            Triple(VedicEventNature.Bad, 0, "Different Ganas — disharmony")
        criteria.add(KutaCriterion("Guna", 6, gunaPts, gunaNature, gunaDesc, "Gana: $maleGana", "Gana: $femaleGana"))

        // 7. Rasi Kuta (7 pts)
        val ftom = countFromSign(female.moonSignIdx, male.moonSignIdx)
        val mtof = countFromSign(male.moonSignIdx, female.moonSignIdx)
        var rasiGood = false
        var rasiDesc = ""
        val exceptions = maleLord == femaleLord || (PLANET_FRIENDS[maleLord]?.contains(femaleLord) == true && PLANET_FRIENDS[femaleLord]?.contains(maleLord) == true)
        when {
            male.moonSignIdx == female.moonSignIdx -> rasiGood = true.also { rasiDesc = "Same Moon sign" }
            ftom == 12 || mtof == 2 -> rasiGood = true.also { rasiDesc = "12th/2nd from girl gives longevity" }
            mtof == 12 || ftom == 2 -> rasiGood = false.also { rasiDesc = "Girl 2nd from boy — evil" }
            ftom == 7 && mtof == 7 -> rasiGood = true.also { rasiDesc = "7th/7th — health and happiness" }
            else -> rasiGood = false.also { rasiDesc = "Unfavourable position" }
        }
        if (!rasiGood && exceptions) rasiGood = true.also { rasiDesc += " (neutralized by lord friendship)" }
        criteria.add(KutaCriterion("Rasi Kuta", 7, if (rasiGood) 7 else 0,
            if (rasiGood) VedicEventNature.Good else VedicEventNature.Bad, rasiDesc, "${ftom}th from female", "${mtof}th from male"))

        // 8. Nadi (8 pts)
        val maleNadi = NADI_MAP[male.nakshatraIdx]
        val femaleNadi = NADI_MAP[female.nakshatraIdx]
        var nadiGood = maleNadi != femaleNadi
        var nadiDesc = if (nadiGood) "Different Nadis ($maleNadi / $femaleNadi) — harmonious" else "Same Nadi ($maleNadi) — avoid"
        if (!nadiGood && exceptions) { nadiGood = true; nadiDesc += " (neutralized by lord friendship)" }
        criteria.add(KutaCriterion("Nadi", 8, if (nadiGood) 8 else 0,
            if (nadiGood) VedicEventNature.Good else VedicEventNature.Bad, nadiDesc, "Nadi: $maleNadi", "Nadi: $femaleNadi"))

        // 9. Mahendra (0 pts - but assessed)
        val mhendraCount = countFromConstellation(female.nakshatraIdx, male.nakshatraIdx)
        val mahendraGood = mhendraCount % 3 == 1
        criteria.add(KutaCriterion("Mahendra", 0, 0,
            if (mahendraGood) VedicEventNature.Good else VedicEventNature.Bad,
            "Well-being. Count ${mhendraCount} — ${if (mahendraGood) "promotes well-being" else "neutral"}.", "", ""))

        // 10. Stree Deergha (0 pts)
        val sdCount = countFromConstellation(female.nakshatraIdx, male.nakshatraIdx)
        val sdGood = sdCount >= 9
        criteria.add(KutaCriterion("Stree Deergha", 0, 0,
            if (sdGood) VedicEventNature.Good else VedicEventNature.Bad,
            "Husband's well-being. Constellations beyond 9th = ${if (sdGood) "good" else "bad"}.", "", ""))

        // 11. Rajju (0 pts)
        val maleRajju = RAJJU_GROUP[male.nakshatraIdx]
        val femaleRajju = RAJJU_GROUP[female.nakshatraIdx]
        val rajjuGood = maleRajju != femaleRajju
        criteria.add(KutaCriterion("Rajju", 0, 0,
            if (rajjuGood) VedicEventNature.Good else VedicEventNature.Bad,
            if (rajjuGood) "Different groups — good" else "Same group ${RAJJU_NAMES[maleRajju]} — ${if (maleRajju == 5) "husband's death" else if (maleRajju == 4) "wife may die" else if (maleRajju == 3) "children may die" else if (maleRajju == 2) "poverty" else "wandering"}.", "", ""))

        // 12. Vedha (0 pts)
        val vedhaKey = male.nakshatraIdx to female.nakshatraIdx
        val vedhaGood = !VEDHA_PAIRS.contains(vedhaKey) && !VEDHA_PAIRS.contains(vedhaKey.second to vedhaKey.first)
        criteria.add(KutaCriterion("Vedha", 0, 0,
            if (vedhaGood) VedicEventNature.Good else VedicEventNature.Bad,
            if (vedhaGood) "No hostile constellation pair" else "Hostile constellation pair found!", "", ""))

        // Score
        val totalEarned = criteria.filter { it.maxPoints > 0 }.sumOf { it.earnedPoints }
        val rawPct = (totalEarned / 36.0) * 100.0
        val roundedScore = (round(rawPct / 5.0) * 5.0).toInt()

        return VedicKutaResult(roundedScore, criteria)
    }

    private fun countFromSign(start: Int, end: Int): Int {
        if (start > end) return (12 - start) + end + 1
        if (start == end) return 1
        return (end - start) + 1
    }

    private fun countFromConstellation(start: Int, end: Int): Int {
        if (start > end) return (27 - start) + end + 1
        if (start == end) return 1
        return (end - start) + 1
    }

    private val ANIMALS = mapOf(
        "Horse" to 1, "Elephant" to 2, "Sheep" to 3, "Serpent" to 4,
        "Dog" to 5, "Cat" to 6, "Rat" to 7, "Cow" to 8,
        "Buffalo" to 9, "Tiger" to 10, "Hare" to 11, "Monkey" to 12,
        "Mongoose" to 13, "Lion" to 14
    )
}
