package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.*
import io.github.cosinekitty.astronomy.*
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
    val details: String = "",
    val person1Info: String = "",
    val person2Info: String = ""
)

object VedicKutaService {

    data class ChartData(
        val nakshatraIdx: Int, val moonSignIdx: Int, val moonDeg: Double,
        val ayanamsa: Double, val risingSignIdx: Int,
        val planetSigns: Map<String, Int>, val planetDegs: Map<String, Double>
    )

    fun calculateKutaMatch(
        p1Birth: LocalDateTime, p1Tz: String, p1Lat: Double, p1Lon: Double,
        p2Birth: LocalDateTime, p2Tz: String, p2Lat: Double, p2Lon: Double,
        p1Name: String = "Partner 1", p2Name: String = "Partner 2"
    ): VedicKutaResult {
        val chart1 = computeChart(p1Birth, p1Tz, p1Lat, p1Lon)
        val chart2 = computeChart(p2Birth, p2Tz, p2Lat, p2Lon)
        val criteria = mutableListOf<KutaCriterion>()

        // Run calculators
        val varna = cVarna(chart1, chart2, p1Name, p2Name)
        val vasya = cVasya(chart1, chart2, p1Name, p2Name)
        val dina = cDina(chart1, chart2)
        val yoni = cYoni(chart1, chart2)
        val graha = cGrahaMaitram(chart1, chart2)
        val guna = cGuna(chart1, chart2, p1Name, p2Name)
        val rasi = cRasi(chart1, chart2, p1Name, p2Name)
        val nadi = cNadi(chart1, chart2)
        val mahendra = cMahendra(chart1, chart2)
        val stree = cStreeDeergha(chart1, chart2)
        val rajju = cRajju(chart1, chart2, p1Name, p2Name)
        val vedha = cVedha(chart1, chart2)
        val kuja = cKujaDosa(chart1, chart2, p1Name, p2Name)
        val lagna = cLagnaAnd7th(chart1, chart2)
        val badConst = cBadConstellations(chart1, chart2, p1Name, p2Name)
        val sex = cSexEnergy(chart1, chart2, p1Name, p2Name)

        // Exception handlers (sequential, like VedAstro)
        val ovStree = if (stree.nature == VedicEventNature.Bad && rasi.nature == VedicEventNature.Good && graha.nature == VedicEventNature.Good)
            listOf(k("Stree Deergha",0,0,VedicEventNature.Neutral,"bad Stree-Deerga is neutralized by good Rasi Kuta and Graha Maitri"))
        else emptyList()
        val ovRajju = if (rajju.nature == VedicEventNature.Bad && graha.nature == VedicEventNature.Good &&
            rasi.nature == VedicEventNature.Good && dina.nature == VedicEventNature.Good && mahendra.nature == VedicEventNature.Good)
            listOf(k("Rajju",0,0,VedicEventNature.Neutral,"bad Rajju Kuta is neutralized by good Graha Maitri, Rasi, Dina and Mahendra"))
        else emptyList()
        val rajjuOverride = ovRajju.firstOrNull()?.nature ?: rajju.nature
        val ovNadi = if (nadi.nature == VedicEventNature.Bad && rasi.nature == VedicEventNature.Good && rajjuOverride != VedicEventNature.Bad)
            listOf(k("Nadi Kuta",8,0,VedicEventNature.Neutral,"bad Nadi Kuta is neutralized by good Rasi Kuta and Rajju"))
        else emptyList()

        val overrides = ovStree + ovRajju + ovNadi

        val all = mutableListOf(varna, vasya, dina, yoni, graha, guna, rasi, nadi, mahendra, stree, rajju, vedha, kuja, lagna, badConst, sex)
        overrides.forEach { ov ->
            val idx = all.indexOfFirst { it.name == ov.name }
            if (idx >= 0) all[idx] = ov else all.add(ov)
        }
        criteria.addAll(all)

        val totalEarned = criteria.filter { it.maxPoints > 0 }.sumOf { it.earnedPoints }
        val rawPct = (totalEarned / 36.0) * 100.0
        val rounded = (round(rawPct / 5.0) * 5.0).toInt()
        return VedicKutaResult(rounded, criteria)
    }

    // ─── Chart computation ──────────────────────────────────────
    private fun computeChart(localDateTime: LocalDateTime, tz: String, lat: Double, lon: Double): ChartData {
        val utc = localDateTime.atZone(ZoneId.of(tz)).withZoneSameInstant(ZoneOffset.UTC)
        val aya = VedicLifePredictionService.calculateLahiriAyanamsaInternally(utc)
        val t = Time(utc.year, utc.monthValue, utc.dayOfMonth, utc.hour, utc.minute, utc.second.toDouble())
        val obs = Observer(lat, lon, 0.0)

        fun siderealLon(body: Body): Double {
            val g = geoVector(body, t, Aberration.Corrected)
            val e = equatorialToEcliptic(g); var l = e.elon - aya
            while (l < 0) l += 360; while (l >= 360) l -= 360; return l
        }
        val moonLon = siderealLon(Body.Moon)
        val nakshatraIdx = (moonLon / (360.0 / 27.0)).toInt().coerceIn(0, 26)
        val moonSignIdx = (moonLon / 30.0).toInt() % 12

        val allPlanets = mapOf(
            "Sun" to Body.Sun, "Moon" to Body.Moon, "Mars" to Body.Mars,
            "Mercury" to Body.Mercury, "Jupiter" to Body.Jupiter,
            "Venus" to Body.Venus, "Saturn" to Body.Saturn
        )
        val planetSigns = allPlanets.mapValues { (_, body) -> (siderealLon(body) / 30.0).toInt() % 12 }
        val planetDegs = allPlanets.mapValues { (_, body) -> siderealLon(body) }

        // Lunar nodes
        val nodeLon = calculateMeanNode(utc, aya)
        val nodeSign = (nodeLon / 30.0).toInt() % 12
        val ketuLon = (nodeLon + 180) % 360; val ketuSign = (ketuLon / 30.0).toInt() % 12
        val allSigns = planetSigns + mapOf("Rahu" to nodeSign, "Ketu" to ketuSign)
        val allDegs = planetDegs + mapOf("Rahu" to nodeLon, "Ketu" to ketuLon)

        // Rising sign
        val sidTime = siderealTime(t)
        val lst = (sidTime + lon / 15.0); val obl = 23.439291
        val asc = atan2(-cos(obl * PI / 180) * sin(lst * 15 * PI / 180), cos(lst * 15 * PI / 180))
        val risingSignIdx = ((asc * 180 / PI + 360) % 360.0 / 30.0).toInt() % 12

        return ChartData(nakshatraIdx, moonSignIdx, moonLon, aya, risingSignIdx, allSigns, allDegs)
    }

    fun computeChartForSynastry(
        localDateTime: LocalDateTime, tz: String, lat: Double, lon: Double
    ): ChartData = computeChart(localDateTime, tz, lat, lon)

    private fun calculateMeanNode(utc: ZonedDateTime, aya: Double): Double {
        val ref = ZonedDateTime.of(2000, 1, 1, 12, 0, 0, 0, ZoneOffset.UTC)
        val days = Duration.between(ref, utc).seconds / (60.0 * 60 * 24); val T = days / 36525.0
        var lon = 125.0445479 - 1934.1362891 * T + 0.0020754 * T*T + T*T*T/467441.0 - T*T*T*T/60616000.0
        lon = ((lon % 360) + 360) % 360; var s = lon - aya; while (s < 0) s += 360; while (s >= 360) s -= 360; return s
    }

    private fun houseForPlanet(signIdx: Int, risingIdx: Int): Int = ((signIdx - risingIdx + 12) % 12) + 1

    private fun planetToSignRel(planet: String, signIdx: Int): String {
        val ownMars = listOf(0,7); val ownMerc = listOf(2,5); val ownJup = listOf(8,11)
        val ownVen = listOf(1,6); val ownSat = listOf(9,10)
        val exalt = mapOf("Sun" to 0, "Moon" to 1, "Mars" to 9, "Mercury" to 5, "Jupiter" to 3, "Venus" to 11, "Saturn" to 6)
        val debil = mapOf("Sun" to 6, "Moon" to 7, "Mars" to 3, "Mercury" to 11, "Jupiter" to 9, "Venus" to 5, "Saturn" to 0)
        if (planet == "Rahu" || planet == "Ketu") return "Neutral"
        val isOwn = when (planet) {
            "Sun" -> signIdx == 4; "Moon" -> signIdx == 3; "Mars" -> signIdx in ownMars
            "Mercury" -> signIdx in ownMerc; "Jupiter" -> signIdx in ownJup
            "Venus" -> signIdx in ownVen; "Saturn" -> signIdx in ownSat; else -> false
        }
        if (isOwn) return "Own"
        if (debil[planet] == signIdx) return "Debilitated"
        if (exalt[planet] == signIdx) return "Exalted"
        val lord = listOf("Mars","Venus","Mercury","Moon","Sun","Mercury","Venus","Mars","Jupiter","Saturn","Saturn","Jupiter")[signIdx]
        val friends = mapOf("Sun" to setOf("Moon","Mars","Jupiter"), "Moon" to setOf("Sun","Mercury"),
            "Mars" to setOf("Sun","Moon","Jupiter"), "Mercury" to setOf("Sun","Venus"),
            "Jupiter" to setOf("Sun","Moon","Mars"), "Venus" to setOf("Mercury","Saturn"),
            "Saturn" to setOf("Mercury","Venus"))
        return if (friends[planet]?.contains(lord) == true) "Friendly" else "Neutral"
    }

    private fun desc(name: String, nature: VedicEventNature): String = when (name) {
        "Varna" -> "Spiritual/ego compatibility"
        "Vasya" -> "Degree of magnetic control"
        "Dina" -> "Day to day living compatibility"
        "Yoni" -> "Sex compatibility"
        "Graha Maitram" -> "Happiness, mental compatibility (important)"
        "Guna" -> "Temperament and character compatibility"
        "Rasi Kuta" -> "Rasi compatibility"
        "Nadi Kuta" -> "Nervous energy compatibility (important)"
        "Mahendra" -> "Well-being and longevity"
        "Stree Deergha" -> "Partner well-being, longevity and prosperity"
        "Rajju" -> "Strength/duration of married life (important)"
        "Vedha" -> "Birth constellations compatibility"
        "Kuja Dosa" -> "If bad, may cause health issues to a partner"
        "Lagna & 7th House" -> "Special combination"
        "Bad Constellations" -> "Checks if evil constellation is in chart"
        "Sex Energy" -> "Sexual compatibility based on planets in 7th house"
        else -> ""
    }

    // ─── Kalkulators ──────────────────────────────────────────
    private fun k(name: String, maxPts: Int, earnedPts: Int, nature: VedicEventNature, info: String, p1: String = "", p2: String = "") =
        KutaCriterion(name, maxPts, earnedPts, nature, desc(name, nature), info, p1, p2)

    private fun cVarna(m: ChartData, f: ChartData, n1: String, n2: String): KutaCriterion {
        val mV = listOf(2,1,2,4,3,1,3,4,3,1,2,4)[m.moonSignIdx]
        val fV = listOf(2,1,2,4,3,1,3,4,3,1,2,4)[f.moonSignIdx]
        val g = mV >= fV
        val name = "Varna"
        return k(name, 1, if(g)1 else 0, if(g)VedicEventNature.Good else VedicEventNature.Bad,
            if(g) "$n1 equal or higher Varna than $n2, or both same — is good" else "$n2 higher Varna than $n1 — not a favorable match",
            "${listOf("Sudra","Vaisya","","Kshatriya","Brahmin")[mV]}", "${listOf("Sudra","Vaisya","","Kshatriya","Brahmin")[fV]}")
    }

    private fun cVasya(m: ChartData, f: ChartData, n1: String, n2: String): KutaCriterion {
        val t = mapOf(0 to listOf(4,7), 1 to listOf(3,6), 2 to listOf(5), 3 to listOf(7,8), 4 to listOf(6),
            5 to listOf(11,2), 6 to listOf(9,5), 7 to listOf(3), 8 to listOf(11), 9 to listOf(0,10), 10 to listOf(0), 11 to listOf(9))
        val g = t[m.moonSignIdx]?.contains(f.moonSignIdx) == true || t[f.moonSignIdx]?.contains(m.moonSignIdx) == true
        return k("Vasya", 2, if(g)2 else 0, if(g)VedicEventNature.Good else VedicEventNature.Bad,
            if(g) "one partner has natural influence over the other" else "neither $n1 nor $n2 has magnetic control",
            ZODIAC_SIGNS[m.moonSignIdx], ZODIAC_SIGNS[f.moonSignIdx])
    }

    private fun cDina(m: ChartData, f: ChartData): KutaCriterion {
        val cnt = countSign(f.moonSignIdx, m.moonSignIdx); val rem = cnt % 9; val g = rem in listOf(2,4,6,8,0)
        return k("Dina", 3, if(g)3 else 0, if(g)VedicEventNature.Good else VedicEventNature.Bad,
            "day to day living compatibility. remainder is $rem",
            ZODIAC_SIGNS[m.moonSignIdx], ZODIAC_SIGNS[f.moonSignIdx])
    }

    private fun cYoni(m: ChartData, f: ChartData): KutaCriterion {
        data class Animal(val name: String, val gender: String)
        val animals = listOf(
            Animal("Horse","Male"),Animal("Elephant","Male"),Animal("Sheep","Female"),
            Animal("Serpent","Male"),Animal("Serpent","Female"),Animal("Dog","Female"),
            Animal("Cat","Female"),Animal("Sheep","Male"),Animal("Cat","Male"),
            Animal("Rat","Male"),Animal("Rat","Female"),Animal("Cow","Female"),
            Animal("Buffalo","Female"),Animal("Tiger","Female"),Animal("Buffalo","Male"),
            Animal("Tiger","Male"),Animal("Hare","Female"),Animal("Hare","Male"),
            Animal("Dog","Male"),Animal("Monkey","Female"),Animal("Mongoose","Female"),
            Animal("Monkey","Male"),Animal("Lion","Female"),Animal("Horse","Female"),
            Animal("Lion","Male"),Animal("Cow","Male"),Animal("Elephant","Female"))
        val ma = animals[m.nakshatraIdx]; val fa = animals[f.nakshatraIdx]
        val mNum = ANIMALS[ma.name]?:0; val fNum = ANIMALS[fa.name]?:0
        val grade = YONI[mNum][fNum]
        return when {
            ma.name == fa.name && ma.gender != fa.gender -> k("Yoni",4,4,VedicEventNature.Good,"favourable results to the fullest extent, harmony and progeny","${ma.name} (${ma.gender})","${fa.name} (${fa.gender})")
            grade >= 3 -> k("Yoni",4,4,VedicEventNature.Good,"passable, not best but ok","${ma.name} (${ma.gender})","${fa.name} (${fa.gender})")
            else -> k("Yoni",4,0,VedicEventNature.Bad,"pairs are hostile, should be avoided","${ma.name} (${ma.gender})","${fa.name} (${fa.gender})")
        }
    }

    private fun cGrahaMaitram(m: ChartData, f: ChartData): KutaCriterion {
        val lords = listOf("Mars","Venus","Mercury","Moon","Sun","Mercury","Venus","Mars","Jupiter","Saturn","Saturn","Jupiter")
        val mL = lords[m.moonSignIdx]; val fL = lords[f.moonSignIdx]
        val friends = mapOf("Sun" to setOf("Moon","Mars","Jupiter"),"Moon" to setOf("Sun","Mercury"),"Mars" to setOf("Sun","Moon","Jupiter"),
            "Mercury" to setOf("Sun","Venus"),"Jupiter" to setOf("Sun","Moon","Mars"),"Venus" to setOf("Mercury","Saturn"),"Saturn" to setOf("Mercury","Venus"))
        return when {
            mL == fL -> k("Graha Maitram",5,5,VedicEventNature.Good,"GrahaMaitram is said to obtain in full",mL,fL)
            friends[mL]?.contains(fL) == true && friends[fL]?.contains(mL) == true -> k("Graha Maitram",5,5,VedicEventNature.Good,"Rasi Kuta is said to obtain in full",mL,fL)
            friends[mL]?.contains(fL) == true || friends[fL]?.contains(mL) == true -> k("Graha Maitram",5,5,VedicEventNature.Good,"one is friend and the other a neutral, it is passable",mL,fL)
            else -> k("Graha Maitram",5,0,VedicEventNature.Bad,"no good connection between these horoscopes",mL,fL)
        }
    }

    private fun cGuna(m: ChartData, f: ChartData, n1: String, n2: String): KutaCriterion {
        val ganas = listOf("Deva","Rakshasa","Rakshasa","Manusha","Deva","Rakshasa","Deva","Deva","Rakshasa",
            "Rakshasa","Manusha","Manusha","Deva","Rakshasa","Deva","Rakshasa","Deva","Rakshasa",
            "Rakshasa","Manusha","Manusha","Deva","Rakshasa","Rakshasa","Manusha","Manusha","Deva")
        val mG = ganas[m.nakshatraIdx]; val fG = ganas[f.nakshatraIdx]
        val cnt = countConstellation(f.nakshatraIdx, m.nakshatraIdx)
        return when {
            mG == fG -> k("Guna",6,6,VedicEventNature.Good,"both are same $mG Guna",mG,fG)
            cnt > 14 -> k("Guna",6,0,VedicEventNature.Neutral,"evil maybe ignored, $n2 star is more than 14th from $n1's",mG,fG)
            else -> k("Guna",6,0,VedicEventNature.Bad,"quarrels and disharmony",mG,fG)
        }
    }

    private fun cRasi(m: ChartData, f: ChartData, n1: String, n2: String): KutaCriterion {
        val ftom = countSign(f.moonSignIdx, m.moonSignIdx); val mtof = countSign(m.moonSignIdx, f.moonSignIdx)
        val lords = listOf("Mars","Venus","Mercury","Moon","Sun","Mercury","Venus","Mars","Jupiter","Saturn","Saturn","Jupiter")
        val friends = mapOf("Sun" to setOf("Moon","Mars","Jupiter"),"Moon" to setOf("Sun","Mercury"),"Mars" to setOf("Sun","Moon","Jupiter"),
            "Mercury" to setOf("Sun","Venus"),"Jupiter" to setOf("Sun","Moon","Mars"),"Venus" to setOf("Mercury","Saturn"),"Saturn" to setOf("Mercury","Venus"))
        val sameLord = lords[m.moonSignIdx] == lords[f.moonSignIdx]
        val frLord = friends[lords[m.moonSignIdx]]?.contains(lords[f.moonSignIdx]) == true && friends[lords[f.moonSignIdx]]?.contains(lords[m.moonSignIdx]) == true
        var g = false; var d = ""
        when {
            m.moonSignIdx == f.moonSignIdx -> { g = true; d = "$n1 constellation precedes $n2, marriage to prove happy" }
            ftom == 12 || mtof == 2 -> { g = true; d = "longevity for the couple" }
            ftom == 7 && mtof == 7 -> { g = true; d = "health, agreement and happiness" }
            mtof == 12 || ftom == 2 -> { g = false; d = "evil results will follow" }
            else -> { g = false; d = "unfavourable position" }
        }
        if (!g && (sameLord || frLord)) { g = true; d = "bad, but neutralized by friendly Janma Rasi lord" }
        return k("Rasi Kuta",7,if(g)7 else 0,if(g)VedicEventNature.Good else VedicEventNature.Bad,d,
            ZODIAC_SIGNS[m.moonSignIdx], ZODIAC_SIGNS[f.moonSignIdx])
    }

    private fun cNadi(m: ChartData, f: ChartData): KutaCriterion {
        val nadis = listOf("Vatha","Pitha","Sleshma","Sleshma","Pitha","Vatha","Vatha","Pitha","Sleshma",
            "Sleshma","Pitha","Vatha","Vatha","Pitha","Sleshma","Sleshma","Pitha","Vatha",
            "Vatha","Pitha","Sleshma","Sleshma","Pitha","Vatha","Vatha","Pitha","Sleshma")
        val mN = nadis[m.nakshatraIdx]; val fN = nadis[f.nakshatraIdx]
        return if (mN != fN)
            k("Nadi Kuta",8,8,VedicEventNature.Good,"agreement between the couple will be good",mN,fN)
        else
            k("Nadi Kuta",8,0,VedicEventNature.Bad,"same type, should belong to different",mN,fN)
    }

    private fun cMahendra(m: ChartData, f: ChartData): KutaCriterion {
        val cnt = countConstellation(f.nakshatraIdx, m.nakshatraIdx); val g = cnt % 3 == 1
        return k("Mahendra",0,0,if(g)VedicEventNature.Good else VedicEventNature.Bad,
            if(g)"promotes well-being and increases longevity, count $cnt" else "no well-being and no longevity, count $cnt",
            CONSTELLATIONS[m.nakshatraIdx], CONSTELLATIONS[f.nakshatraIdx])
    }

    private fun cStreeDeergha(m: ChartData, f: ChartData): KutaCriterion {
        val cnt = countConstellation(f.nakshatraIdx, m.nakshatraIdx); val g = cnt >= 9
        return k("Stree Deergha",0,0,if(g)VedicEventNature.Good else VedicEventNature.Bad,
            if(g)"constellation count beyond 9, it is $cnt" else "constellation count lower than 9, it is $cnt",
            CONSTELLATIONS[m.nakshatraIdx], CONSTELLATIONS[f.nakshatraIdx])
    }

    private fun cRajju(m: ChartData, f: ChartData, n1: String, n2: String): KutaCriterion {
        val raj = listOf(1,2,5,1,4,2,1,3,5,2,1,3,4,2,3,1,2,4,1,4,3,1,5,4,5,3,1)
        val rNames = mapOf(1 to "Pada (foot)", 2 to "Kati (waist)", 3 to "Udara (stomach)", 4 to "Kanta (neck)", 5 to "Sira (head)")
        val mR = raj[m.nakshatraIdx]; val fR = raj[f.nakshatraIdx]
        return if (mR != fR)
            k("Rajju",0,0,VedicEventNature.Good,"both constellations are in different groups",
                rNames[mR]?:"", rNames[fR]?:"")
        else
            k("Rajju",0,0,VedicEventNature.Bad,"${rNames[mR]} — ${when(mR){5->"$n1 or $n2 may face early end";4->"a partner may face early end";3->"the children may die";2->"poverty may ensue";else->"the couple may be always wandering"}}",
                rNames[mR]?:"", rNames[fR]?:"")
    }

    private fun cVedha(m: ChartData, f: ChartData): KutaCriterion {
        val pairs = setOf(0 to 17, 1 to 16, 2 to 15, 3 to 14, 4 to 13, 5 to 21, 6 to 20, 7 to 19, 8 to 18, 9 to 26, 10 to 25, 11 to 24, 12 to 23)
        val bad = pairs.contains(m.nakshatraIdx to f.nakshatraIdx) || pairs.contains(f.nakshatraIdx to m.nakshatraIdx)
        return k("Vedha",0,0,if(bad)VedicEventNature.Bad else VedicEventNature.Good,
            if(bad)"hostile constellation pair found" else "constellation pair not hostile",
            CONSTELLATIONS[m.nakshatraIdx], CONSTELLATIONS[f.nakshatraIdx])
    }

    private fun cKujaDosa(m: ChartData, f: ChartData, n1: String, n2: String): KutaCriterion {
        fun scorePerson(c: ChartData): Int {
            val badHouses = setOf(2,4,7,8,12)
            val doshaPlanets = listOf("Mars","Saturn","Rahu","Ketu","Sun")
            var total = 0
            for (p in doshaPlanets) {
                val sign = c.planetSigns[p] ?: continue
                val house = houseForPlanet(sign, c.risingSignIdx)
                if (house !in badHouses) continue
                val rel = planetToSignRel(p, sign)
                val base = when (p) {
                    "Mars" -> if (house in listOf(7,8)) listOf(100,90,80,70,60,50) else listOf(50,45,40,35,30,25)
                    "Saturn","Rahu","Ketu" -> if (house in listOf(7,8)) listOf(75,68,60,53,45,38) else listOf(38,34,30,26,23,19)
                    else -> if (house in listOf(7,8)) listOf(50,45,40,35,30,25) else listOf(25,23,20,18,15,13)
                }
                val idx = listOf("Debilitated","Enemy","Neutral","Friendly","Own","Exalted").indexOfFirst { rel.contains(it) || it == rel }.coerceIn(0,5)
                total += base[idx]
            }
            return total
        }
        val mScore = scorePerson(m); val fScore = scorePerson(f); val diff = abs(mScore - fScore)
        val desc = when {
            diff <= 5 -> "match is good, dosha in both are equal or close"
            mScore > fScore && (mScore - fScore).toDouble() / fScore.toDouble() < 0.25 -> "it is passable, $n1 dosha below 25% of $n2"
            fScore > mScore -> "charts cannot be matched, $n2 chart has more dosha"
            else -> "charts cannot be matched, $n1 dosha above 25% of $n2"
        }
        val g = diff <= 5 || (mScore > fScore && (mScore - fScore).toDouble() / fScore.toDouble() < 0.25)
        return k("Kuja Dosa",0,0,if(g)VedicEventNature.Good else VedicEventNature.Bad,desc,mScore.toString(),fScore.toString())
    }

    private fun cLagnaAnd7th(m: ChartData, f: ChartData): KutaCriterion {
        return k("Lagna & 7th House",0,0,VedicEventNature.Neutral,"no special combination found","","")
    }

    private fun cBadConstellations(m: ChartData, f: ChartData, n1: String, n2: String): KutaCriterion {
        fun checkBad(n: Int, qtr: Int): String? {
            if (n == 18 && qtr == 0) return "cause the death of a parent-in-law (Moola 1st qtr)"
            if (n == 8 && qtr == 0) return "cause evil to $n1 or $n2's mother (Ashlesha 1st qtr)"
            if (n == 17 && qtr == 0) return "cause evil to $n1 or $n2's elder sibling (Jyeshta 1st qtr)"
            if (n == 15 && qtr == 3) return "cause evil to $n1 or $n2's younger sibling (Vishakha 4th qtr)"
            return null
        }
        val moonQtr = ( (m.moonDeg % (360.0/27.0)) / (360.0/27.0) * 4.0 ).toInt().coerceIn(0,3)
        val fMoonQtr = ( (f.moonDeg % (360.0/27.0)) / (360.0/27.0) * 4.0 ).toInt().coerceIn(0,3)
        val bad = checkBad(m.nakshatraIdx, moonQtr) ?: checkBad(f.nakshatraIdx, fMoonQtr)
        return k("Bad Constellations",0,0,if(bad!=null)VedicEventNature.Bad else VedicEventNature.Good,
            bad?: "no evil constellation in either person","","")
    }

    private fun cSexEnergy(m: ChartData, f: ChartData, n1: String, n2: String): KutaCriterion {
        fun sexType(c: ChartData): String? {
            val marsVenusH7 = setOf("Venus","Mars").any { houseForPlanet(c.planetSigns[it]?:99, c.risingSignIdx) == 7 }
            val mercJupH7 = setOf("Mercury","Jupiter").any { houseForPlanet(c.planetSigns[it]?:99, c.risingSignIdx) == 7 }
            if (marsVenusH7 && mercJupH7) return null
            if (marsVenusH7) return "Strong Sex"
            if (mercJupH7) return "Under-Sexed"
            return null
        }
        val mS = sexType(m); val fS = sexType(f)
        return when {
            mS == null && fS == null -> k("Sex Energy",0,0,VedicEventNature.Neutral,"no evil or good, neutral result","—","—")
            mS == "Strong Sex" && fS == "Strong Sex" -> k("Sex Energy",0,0,VedicEventNature.Good,"both horoscope Mars & Venus In 7th (strong sex)","Strong Sex","Strong Sex")
            mS == "Under-Sexed" && fS == "Under-Sexed" -> k("Sex Energy",0,0,VedicEventNature.Good,"both horoscope Mercury Or Jupiter In 7th (under-sexed)","Under-Sexed","Under-Sexed")
            mS == "Under-Sexed" && fS == "Strong Sex" -> k("Sex Energy",0,0,VedicEventNature.Bad,"$n1 under-sexed & $n2 strong sex","Under-Sexed","Strong Sex")
            mS == "Strong Sex" && fS == "Under-Sexed" -> k("Sex Energy",0,0,VedicEventNature.Bad,"$n1 strong sex & $n2 under-sexed","Strong Sex","Under-Sexed")
            else -> k("Sex Energy",0,0,VedicEventNature.Neutral,"no applicable result",mS?: "—",fS?: "—")
        }
    }

    // ─── Helpers ─────────────────────────────────────────────
    private val ZODIAC_SIGNS = listOf("Aries","Taurus","Gemini","Cancer","Leo","Virgo","Libra","Scorpio","Sagittarius","Capricorn","Aquarius","Pisces")
    private val CONSTELLATIONS = listOf("Ashwini","Bharani","Krittika","Rohini","Mrigashira","Ardra","Punarvasu","Pushya","Ashlesha","Magha","Purva Phalguni","Uttara Phalguni","Hasta","Chitra","Swati","Vishakha","Anuradha","Jyeshtha","Mula","Purva Ashadha","Uttara Ashadha","Shravana","Dhanishtha","Shatabhisha","Purva Bhadrapada","Uttara Bhadrapada","Revati")
    private val ANIMALS = mapOf("Horse" to 1, "Elephant" to 2, "Sheep" to 3, "Serpent" to 4, "Dog" to 5, "Cat" to 6, "Rat" to 7, "Cow" to 8, "Buffalo" to 9, "Tiger" to 10, "Hare" to 11, "Monkey" to 12, "Mongoose" to 13, "Lion" to 14)
    private val YONI = arrayOf(intArrayOf(0,0,0,0,0,0,0,0,0,0,0,0,0,0,0),
        intArrayOf(0,4,2,2,3,2,2,2,1,0,1,3,3,2,1),intArrayOf(0,2,4,3,3,2,2,2,2,3,1,2,3,2,0),
        intArrayOf(0,2,3,4,2,1,2,1,3,3,1,2,0,3,1),intArrayOf(0,3,3,2,4,2,1,1,1,1,2,2,2,0,2),
        intArrayOf(0,2,2,1,2,4,2,1,2,2,1,0,2,1,1),intArrayOf(0,2,2,2,1,2,4,0,2,2,1,3,3,2,1),
        intArrayOf(0,2,2,1,1,1,0,4,2,2,2,2,2,1,2),intArrayOf(0,1,2,3,1,2,2,2,4,3,0,3,2,2,1),
        intArrayOf(0,0,3,3,1,2,2,2,3,4,1,2,2,2,1),intArrayOf(0,1,1,1,2,1,1,2,0,1,4,1,1,2,1),
        intArrayOf(0,1,2,2,2,0,3,2,3,2,1,4,2,2,1),intArrayOf(0,3,3,0,2,2,3,2,2,2,1,2,4,3,2),
        intArrayOf(0,2,2,3,0,1,2,1,2,2,2,2,3,4,2),intArrayOf(0,1,0,1,2,1,1,2,1,2,1,1,2,2,4))

    private fun countSign(s: Int, e: Int): Int = if(s>e)(12-s)+e+1 else if(s==e)1 else (e-s)+1
    private fun countConstellation(s: Int, e: Int): Int = if(s>e)(27-s)+e+1 else if(s==e)1 else (e-s)+1
}
