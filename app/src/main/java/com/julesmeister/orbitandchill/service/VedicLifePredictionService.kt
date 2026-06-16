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
                    "Ketu" -> (calculateMeanNodeLongitude(utcDateTime, 0.0) + 180) % 360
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
        val ayanamsa = ayanamsaSeconds / 3600.0
        return ayanamsa % 360.0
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

            val relationship = if (i == 0) {
                getPlanetDasaRelationship(startingDasaLord, startingDasaLord)
            } else null
            val nature = relationship?.first ?: VedicEventNature.Neutral
            val description = relationship?.second ?: "Major period of ${dasaConfig.planet.name}"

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
    ): Pair<VedicEventNature, String> = when (majorPlanet.name) {
        "Sun" -> sunBhukti(minorPlanet)
        "Moon" -> moonBhukti(minorPlanet)
        "Mars" -> marsBhukti(minorPlanet)
        "Mercury" -> mercuryBhukti(minorPlanet)
        "Jupiter" -> jupiterBhukti(minorPlanet)
        "Venus" -> venusBhukti(minorPlanet)
        "Saturn" -> saturnBhukti(minorPlanet)
        "Rahu" -> rahuBhukti(minorPlanet)
        "Ketu" -> ketuBhukti(minorPlanet)
        else -> VedicEventNature.Neutral to "Unknown planet"
    }

    private fun sunBhukti(mp: PlanetName): Pair<VedicEventNature, String> = when (mp.name) {
        "Sun" -> VedicEventNature.Bad to "Unpleasantness with relatives and superiors, anxieties, headache, pain in the ear, some tendency to urinary or kidney troubles, sickness, fear from rulers and enemies, fear of death, loss of money, danger to father if the Sun is afflicted, stomachache and travels, gains through religious people, mental sufferings, a wandering life in a foreign country."
        "Moon" -> VedicEventNature.Good to "Winning favour from superiors, increase in business, fresh enterprises, troubles through women, eye troubles, many relatives and friends, indulgence in idle pastimes, jaundice and kindred ailments, new clothes and ornaments, will be happy, healthy, good meals, respect among relatives."
        "Mars" -> VedicEventNature.Bad to "Rheumatic and similar troubles, quarrels, danger of enteric fever, dysentery, troubles to relatives, loss of money by thefts or wasteful expenses, failures, acquisition of wealth in the form of gold and gems, royal favour leading to prosperity, contraction and transmission of bilious and other diseases, mental worries, danger from fire, ill-health, loss of reputation, sorrow."
        "Mercury" -> VedicEventNature.Neutral to "Gain in money, good reputation, acquisition of new clothes and ornaments, new education, trouble through relatives, mental distress, depression of spirits, waste of money and nervous weakness, no comforts, friends becoming enemies, much anxiety and fears, health bad, children ungrateful, disputes and trouble from ruler or judge, suffer disgrace, many short journeys and wanderings."
        "Jupiter" -> VedicEventNature.Good to "Benefits from friends and acquaintances, increase in education, employment in high circles, association with people of high rank, success through obstacles, birth of a child, wealth got through sons (if there is a son), honour to religious people, virtuous acts, good traditional observances, good society and conversations, reputation, gains and court-honours."
        "Venus" -> VedicEventNature.Good to "Gain of money, respect by rulers and gain of vehicles, likelihood of marriage, increase of property, illness, does many good works, acquisition of pearls or other precious stones, fatigue, addiction to immoral females and profitless discussions."
        "Saturn" -> VedicEventNature.Bad to "Constant sickness to family members, new enemies, some loss of property, bodily ailment, much unhappiness, displacement from home accidents, quarrels with relatives, loss of money, disease, lacking in energy, ignoble calls, mental worries, loans, danger from thieve and rulers."
        "Rahu" -> VedicEventNature.Bad to "Many troubles, changes according to the position of Rahu, family disputes, journeys, fear of death, trouble from relatives and enemies, loss of peace or mental misery, loss of money, sorrows, unsuccessful in all attempts, fear of thieves and reptiles, scandals."
        "Ketu" -> VedicEventNature.Bad to "Loss of money, affliction of mind with troubles, fainting or nervous exhaustion, mind full of misgivings, a long journey to a distant place, change of house due to disputes, troubles among relatives and associates, throat disease, mental anguish, ophthalmia, serious illness, fear from kings or rulers and enemies, diseases, cheated by others."
        else -> VedicEventNature.Neutral to ""
    }

    private fun moonBhukti(mp: PlanetName): Pair<VedicEventNature, String> = when (mp.name) {
        "Sun" -> VedicEventNature.Neutral to "Feverish complaints, pains in the eyes, success or failure according to position of the Sun and the Moon, legal power, free from diseases, decadence of enemies, happiness and prosperity, jaundice, dropsy, fever, loss of money, travels, danger to father and mother, piles, weakness, loss of children and friends."
        "Moon" -> VedicEventNature.Good to "Devoted attention to learning, love or music, good clothing, company of refined society, sound health, good reputation, journey to holy places, acquisition of abandoned wealth, power, vehicles and lands; marriage, relatives, fortunate deeds, inclination to public life, change of residence, birth of a child, increase of wealth, prosperity to relatives."
        "Mars" -> VedicEventNature.Bad to "Quarrels and litigation among friends and relatives, headlong enterprises, danger of disputes between husband and wife, between lovers or in regard to marital affairs; disease, petulence, loss of money, waste of wealth, trouble from brothers and friends, danger from fever and fire, injury from instruments or stones, loss of blood and disease to household animals."
        "Mercury" -> VedicEventNature.Good to "Acquisition of wealth from maternal relatives, new clothes and ornaments, settlement of disputes, pleasure through children or lover, increase of wealth, accomplishment of desires, intellectual achievements, new education, honour from rulers, general happiness, enjoyment with females, addiction to betting and drinks."
        "Jupiter" -> VedicEventNature.Good to "Increase of property, plenty of food and comforts, prosperous, benefits from superiors such as masters or governors, birth of a child, vehicles, abundance of clothes and ornaments and success in undertakings, patronage or rulers, gain or property, respect, learned."
        "Venus" -> VedicEventNature.Good to "Sudden gain from wife, enjoys comforts of agriculture, water products and clothing, suffers from diseases inherited by mother, sickness, pain, loss of property, enmity, gain of houses, good works and good meals, birth of children, expenses due to marriage or other auspicious acts."
        "Saturn" -> VedicEventNature.Bad to "Wife's death or separation, much mental anguish, loss of property, loss of friends, ill health, mental trouble due to mother, wind and bilious affections, harsh words, and discussion with unfriendly people, disease due to indigestion, no peace of mind, quarrels with relatives."
        "Rahu" -> VedicEventNature.Bad to "Distress of risks from falls and dangerous diseases, waste of wealth and loss of relatives and no ease to body, loss of money, danger of stirring up enemies, sickness, anxiety, enmity of superiors and elders, anxiety and troubles through wife, scandals, change of residence, diseases of skin, danger from thieves and poison, ill-health to father and mother, suffering from hunger."
        "Ketu" -> VedicEventNature.Bad to "Illness to wife, loss of relatives, suffering from stomach ache, loss or property, sickness of a feverish nature, danger from fire, subject to swellings or eruptions, eye troubles, mind filled with cares, public criticism or displeasure, dishonor, danger to father, mother and children, scandals among equals, eating of prohibited food, bad acts, bad company, loss of money and memory."
        else -> VedicEventNature.Neutral to ""
    }

    private fun marsBhukti(mp: PlanetName): Pair<VedicEventNature, String> = when (mp.name) {
        "Sun" -> VedicEventNature.Neutral to "Gain of money in bad ways, destruction of enemies, good reputation, long journey to foreign lands and peace of mind, blame, odium of ciders, quarrels with them, sufferings by diseases, heartache occasioned by one's own relatives, fever or other inflammatory affection, danger of fire, troubles through persons in position, many enemies."
        "Moon" -> VedicEventNature.Good to "Profit, acquisition of wealth, house renovated or some improvements effected in it, comforts of wealth, heavy sleep, ardent passion, enjoyment by the help or women."
        "Mars" -> VedicEventNature.Bad to "Great heat, dislike of friends, annoyance from brothers and sisters, danger from rulers, failure of all undertakings, danger of hurts according to the sign held by Kuja, trouble with superiors and some anxiety through strangers, foreigners or people abroad and through warlike clan. Danger of open violence, quarrel with relations, loss of money, skin disease, consumption, loss of blood, fistula, and fissures in anus, loss of females and brothers, evil doings and boils."
        "Mercury" -> VedicEventNature.Neutral to "Marriage or inclination to marriage, knowledge and fruits of knowledge, wealth, bodily evils disappear, slander, fear of insects, poisoned by animals and insects, gain of wealth by trade, abundance of houses, trouble from enemies and mental worries, service rendered to friends and relatives, new knowledge, success in litigation."
        "Jupiter" -> VedicEventNature.Good to "Loss of wealth, enemies, end the unfortunate period, favour from superiors and persons in position, gain of money, birth of children, auspicious celebrations, acquisition or wealth through holy people, freedom from illness, public reputation, ascendancy and happiness."
        "Venus" -> VedicEventNature.Good to "Acquisition of property, gain of money, domestic happiness, successful love affairs, inclination towards religious observances and festivities, favourable associations, influenced by priests, skin eruptions, boils, pleasure from travelling, jewels to wife, clothing, money from relatives and brothers, odium.of females and their society, increase of intelligence, enjoyment of females and gain of money."
        "Saturn" -> VedicEventNature.Bad to "Loss of money, diseases, loss of relatives and danger from arms or operation, illness leading to misery, evil threatened by enemies and robbers, disputes with rulers, loss of wealth, quarrel, disputes, litigation, loss of property, cutaneous effects. loss of office or position and much anxiety."
        "Rahu" -> VedicEventNature.Bad to "Danger from rulers and robbers, loss of wealth, success in evil pursuits, suffering from poisonous complaints, loss of relatives, danger from skin diseases, change of residence, some severe kind of cutaneous disease, journey to a foreign country, scandals, loss of cows and buffaloes, illness to wife, loss of memory, fear from insects and thieves, falls into well, fear from ghosts, affection of gonorrhea, fretting and."
        "Ketu" -> VedicEventNature.Bad to "Enmity and quarrels with low people, loss of money due to evil works, commission of signs, great sufferings due to troubles from relatives and brothers and opposition of bad people, family disputes, troubles with one's own kindred diseases, poisonous complaints, trouble through women, many enemies."
        else -> VedicEventNature.Neutral to ""
    }

    private fun mercuryBhukti(mp: PlanetName): Pair<VedicEventNature, String> = when (mp.name) {
        "Sun" -> VedicEventNature.Bad to "Pains in head and stomach, enmity of people, loss of respect, danger of fire, anxieties, sickness to wife, troubles from enemies, many obstacles, troubles through superiors, acquisition of wealth."
        "Moon" -> VedicEventNature.Neutral to "Loss of health, some swellings or hurts in the limbs, quarrels and troubles through women, many difficulties, gain of money through ladies and agriculture and trade, success, happiness, diseases, ill-will of enemies, miscarriage of every concern, risk from quadrupeds."
        "Mars" -> VedicEventNature.Neutral to "Disappearance of all dangers diseases or enemies, fame derived from acts of charity and beneficence, royal favour, danger from jaundice or bilious fever, affections of the blood, neuralgic pains and headaches, troubles through neighbors, sickness, wounds or hurts, quarrels, addiction to drinks, betting and prostitutes, boils and hurts of arms, travels in forests and villages, sorrows, royal disfavour, imprisonment."
        "Mercury" -> VedicEventNature.Good to "Acquisition of beautiful house and apparel, money through relatives, success in every undertaking, the birth of a brother or sister, increase in family, gain in business, good mind charitable acts, learning of mathematics and arts."
        "Jupiter" -> VedicEventNature.Neutral to "Hatred of friends, relatives and elders, wealth, liable to diseases, acquisition of land and wealth, gain by trade, reputation, good happiness, good credit, benefits from superiors, birth of a child or marriage."
        "Venus" -> VedicEventNature.Good to "Observance of duty, conformable to religion and morality, acquisition of wealth, clothes and jewels, birth or good children, happiness in married state, relatives prosper, trade increases, knowledge gained, return from a long journey, if not married, betrothal in this period, health, ornaments, vehicles, house, money gained."
        "Saturn" -> VedicEventNature.Bad to "Bad luck, stranger to success and happiness, severe reversal, enmity, pain in the part governed by Saturn, downfall or disgrace to relatives, mind full of evil forebodings and distress, fear from diseases, loans, loss of children, destruction of family, scandals, troubles from foreigners, earnings through evil ways, acts of charity and beneficence, acquisition of wealth, material comforts through petty chiefs, failure in agricultural operations."
        "Rahu" -> VedicEventNature.Bad to "Intercourse with servants and prostitutes, skin diseases, sufferings from hot diseases, bad company and dirty meals, change or present position, fear and danger through foreigners, disputes concerning property, failure in litigation, evil dreams, headaches, sickness and loss of appetite, wealth from friends and relatives, happiness, new earnings."
        "Ketu" -> VedicEventNature.Bad to "Sorrow, disease, loss of work and Dharma, bilious sickness, aimless wandering, loss of property, misfortune to relatives, troubles through doctors, mental anxiety, trouble from relatives, mental agony, loss of comfort, dread of enemy, failure in business."
        else -> VedicEventNature.Neutral to ""
    }

    private fun jupiterBhukti(mp: PlanetName): Pair<VedicEventNature, String> = when (mp.name) {
        "Sun" -> VedicEventNature.Neutral to "Enemies, victory, ease, great diligence, coming in of wealth, royal favour and sound health, gain,good actions or fruits of good action, loss of bodily strength."
        "Moon" -> VedicEventNature.Good to "Increase of prosperity, gain of fame and fortune, acquisition or property, benefits through children, sexual intercourse with beautiful women, good meals and clothing, success and birth or a female child or marriage to some male member in the family, gain of money."
        "Mars" -> VedicEventNature.Bad to "Disappointments and troubles of various kinds, loss by thefts, loss of near and dear relatives, inflammatory disease, transfer or leave, failure in hopes and business, wandering, high fever, great risks, loss of wealth and depression of mind, pilgrimage to temples, acquisition of wealth and fame, adventures."
        "Mercury" -> VedicEventNature.Good to "Increase of wealth, good and auspicious works in the house, communion with relatives, happy, increase of knowledge, acquisition of wealth through trade, favour from rulers, material comforts, perfect practice of hospitality, gain through knowledge in fine arts, birth of a well-favoured child, advantages from superiors."
        "Jupiter" -> VedicEventNature.Good to "Increase of property, domestic happiness, benefit from employment or occupation, birth of children, reputation, good meals, good deeds, health, royal favour, great diligence, success in all attempts, travels, dips in sacred rivers, pilgrimage, honour at stake if afflicted."
        "Venus" -> VedicEventNature.Good to "Appointment, wealth, reputation, gain of money, savings, development of sons and grandsons, jewels, good and delicious meals, marital happiness, auspicious works, reunion of the family, good success in profession or business, gain of land in the month of Taurus or Libra, much enjoyment, relatives, friends, peace or mind, acquisition or valuables, troubles from females and odium of public."
        "Saturn" -> VedicEventNature.Bad to "A feeling of aversion, mental anguish, waste of wealth through sons, failure of business, increase of wealth and prosperity, pain in the body, rheumatic pains in limbs, trouble through wife or partners, failure in profit and credit, sorrows, fears, enmity of friends and relatives, adultery, unrighteous, a witness in court, quarrels in family, mental depression, funeral ceremonies for others."
        "Rahu" -> VedicEventNature.Bad to "Income through low-caste people, apprehension of diseases, possibility of every possible calamity, deprivation of wealth."
        "Ketu" -> VedicEventNature.Neutral to "Pilgrimages to holy shrines, increase of wealth, suffering for the sake of several seniors and rulers, death of partner if in business, change of residence, separation from relatives and friends, may forsake business, poisonous effects, loss of wealth, destruction of work, illness, boils."
        else -> VedicEventNature.Neutral to ""
    }

    private fun venusBhukti(mp: PlanetName): Pair<VedicEventNature, String> = when (mp.name) {
        "Sun" -> VedicEventNature.Bad to "Anxious about everything, prosperity collapses, troubles with wife, children, land, family, disputes and quarrels, diseases affecting head, belly and eyes, damage in respect of agriculture."
        "Moon" -> VedicEventNature.Good to "Gains of females, education, knowledge, money, children and vehicles, worship of God, accomplishments of desires, troubles through wife, domestic happiness afterwards, pain and disease due to inflammation of nervous tissue and from lust and other passions of human nature."
        "Mars" -> VedicEventNature.Neutral to "Flow of bile, disease of the eyes, great exertion, much income, acquisition or wealth, marriage, acquisition of lands, venereal diseases, danger from arms, exile in foreign places, atheistic tendencies, increase of property through the influence of females, negligence of duty, bent on pleasure and passion, temporary affection of eyes."
        "Mercury" -> VedicEventNature.Good to "Association with prostitutes, enjoyments, knowledge, mathematical learning, success in litigations, inclination to learn music, piles and other hot ailments, pleasure through wife and children, increase of wealth, gain of knowledge in art and sciences, wealth, royal favour, prosperity on a large scale and sound health."
        "Jupiter" -> VedicEventNature.Good to "Means of livelihood settled, gains from profession, benefits through superiors or employers or persons ruled by Jupiter fame, anxiety, quarrels with saints and religious men, gain of knowledge, end of dependence, worship of certain inferior natural forces, happiness and health, marriages, sexual intercourse, increase of family reputation and good deeds, wealth, ultimate happiness, wife and children suffer in the end."
        "Venus" -> VedicEventNature.Good to "Success, good servants and good many pleasures, money plentiful, disappearance of enemies, attainment of fame and birth of children."
        "Saturn" -> VedicEventNature.Bad to "Sexual intercourse with females advanced in age, accession to lands and wealth, disappearance of enemies, affection of excretory system, piles, etc., rheumatic pains in legs and bands, danger to eye sight, distaste for food, loss of appetite, physical condition poor, loss of money, wanderings, servitude, bolting and gambling, addiction to liquor, bad company, etc., ill-health, loss of memory, impotence."
        "Rahu" -> VedicEventNature.Bad to "Meditation, seclusion, quarrels among relatives and his people, entire change of surroundings, schemes of deception, miserliness, acquisition of lost property, dislike of relatives, evil from friends and injury by fire."
        "Ketu" -> VedicEventNature.Bad to "Discordance, death of relatives, injury inflicted by enemies, misgivings in heart, deprivation of wealth, troubles through wife, danger from quadrupeds, illness to partner or a member of the family, accidental blood poisoning, delirious fits, weakness in body and mind, gradual loss of wealth, loss of relatives, bad company, abode in seclusion, manifold sorrows, but happiness in the end."
        else -> VedicEventNature.Neutral to ""
    }

    private fun saturnBhukti(mp: PlanetName): Pair<VedicEventNature, String> = when (mp.name) {
        "Sun" -> VedicEventNature.Bad to "Loss of wife and children, trouble from rulers or robbers, sinking of heart, danger of blood poisoning, haemorrhage of the generative system, chronic poisoning, intestinal swellings, affliction of the eyes, sickness even to healthy children and wife, body full of pain and disorders, danger of death, fear of death to father-in-law."
        "Moon" -> VedicEventNature.Bad to "Increase in cattle, enmity of friends and relatives, cold affections, troubles and sickness, family disputes, loss of money and property, reduction to great need, mortgage of property and its recovery after a lapse of time, death of a near relative, sorrow, dislike of relatives, coming in of money, windy diseases."
        "Mars" -> VedicEventNature.Bad to "Some disgrace, serious enmity, strife, much blame, wanderings from place to place, unsettled life, many enemies, loss of money by fraud or theft, change of residence, serious illness, distress to brothers and friends, hot diseases."
        "Mercury" -> VedicEventNature.Good to "Charitable works, gain of wealth, birth of children, increase of knowledge in some branch, prosperity to children, success to relatives, general prosperity, favours and approbation from superiors, increase of happiness, wealth and fame, benefits occurring from acts of piety and customary religious observances, agriculture and commerce."
        "Jupiter" -> VedicEventNature.Good to "Worship of gods and holy people, happiness to family, increase in bodily comforts, accomplishment of intentions by the help of superiors, increase of family circles, attainment of rank."
        "Venus" -> VedicEventNature.Good to "Auspicious, general happiness, attentions and favours from others, gifts, profits in business, increase of family members, victory over enemies, success in life, goodwill of relatives, accession to wife's property and wealth."
        "Saturn" -> VedicEventNature.Bad to "Brings on diseases, troubles and torments, much mental anguish, capacity of kings and free-hooters, loss of wealth, fear or poisonous effect to cattle, much sufferings to family, fever, wind or phlegm, bodily ailments and colic, body languishes, loss of money and children, serious enmities, dispute and troubles from relatives, blood and bilious complaints, quarrels in family, loss of money, mental derangement."
        "Rahu" -> VedicEventNature.Bad to "Disease in every limb, loss of wealth by rulers, robbers and foes, danger of physical hurts, various physical troubles, fevers, enemies, increase of troubles."
        "Ketu" -> VedicEventNature.Bad to "Rheumatism or sickness, danger of poison, danger from sons, loss of money, contentions and quarrels with vile and wicked people, dread of evil dreams, quarrels in family."
        else -> VedicEventNature.Neutral to ""
    }

    private fun rahuBhukti(mp: PlanetName): Pair<VedicEventNature, String> = when (mp.name) {
        "Sun" -> VedicEventNature.Neutral to "Hot fevers, giddiness, fear and enmity of people, quarrels in family, benefits from persons in good position, fear and suspicion in connection with wife, children and relatives, change of position or residence, love of charitable acts, contentment, cessation of all violence and outrage of contagious diseases, success in examinations, private life happy, much reputation and fame, but mental unrest."
        "Moon" -> VedicEventNature.Good to "Abundance of enjoyments, good crops, coming in of money and communion with kith and kin, loss of relatives, loss of money through wife, pains in the limbs, change of position or residence, danger of personal hurts, unstability of health, sea voyages, gain of lands and money, loss or danger to wife and children."
        "Mars" -> VedicEventNature.Bad to "Danger from rulers, fires or thieves and by arms, defeat in litigation, loss of money due to cousins, difficulties, sorrows, danger to the person due to malice of enemies, tendency to ease or dissolute habits, disputes and mental anxiety, combination of all possible calamities, bewilderment in every work and culpable failure of memory."
        "Mercury" -> VedicEventNature.Neutral to "Many friends and relatives, wife and children, accession to wealth or royal favour. In the first 18 months of this period very busy, seriously inclined to marry. In the latter 12 months, enemies increase through his own action, happiness, birth of children, acquisition of vehicles, happiness to relatives and family, enjoyments with prostitutes, showy, gains through trade, fraudulent schemes."
        "Jupiter" -> VedicEventNature.Good to "Total disappearance of enemies and sickness, royal favour, acquisition of wealth, birth of children, increase of pleasure, gain through nobles or persons in power, benefits and comforts from superiors, success in all efforts, marriage in the house, increase of enemies, litigations and dips in sacred rivers."
        "Venus" -> VedicEventNature.Good to "Accession to vehicles and things of foreign land, troubles from foes, relatives and diseases, acquisition of wealth and other advantages, friendly alliances, wife a source of fortune and happiness, benefits from superiors or beads above in office, liable to deception, false friends, gain in land, birth of a child or marriage."
        "Saturn" -> VedicEventNature.Bad to "Scandal, danger due to fall of a tree, bad associations, divorce of wife or husband, incessant disputes and contests, rheumatism, biliousness, etc., throughout: disease due to wind and bile, distress of relatives, friends and well-wishers, residence in a remote foreign land."
        "Rahu" -> VedicEventNature.Bad to "Disturbance in mind, anxieties, quarrels among relatives, death of partner, master or the head of the family, mental anxiety, danger of poisoning, transfer, all sorts of scandals and quarrels, fever, bites of insects or wounds by arms, death of relatives, going to court as witness, quarrels with parents, diseases, illness to wife, failure of intellect, loss of wealth, wandering in far-off countries and distress there."
        "Ketu" -> VedicEventNature.Bad to "Danger, disease in the anus, no good and timely meals, epidemic diseases, danger of physical hurts and poison, ill-health to children, some swellings in the body, troubles through wife, danger from superiors, loss of wealth and honour, loss of children, death of cattle and misfortunes of all kinds."
        else -> VedicEventNature.Neutral to ""
    }

    private fun ketuBhukti(mp: PlanetName): Pair<VedicEventNature, String> = when (mp.name) {
        "Sun" -> VedicEventNature.Bad to "Disappointment, physical pain, exile in foreign country, peril and obstruction in every business, increase of knowledge, sickness in family, long journey and return, anxiety about wife's health."
        "Moon" -> VedicEventNature.Bad to "Disputes about fair sex, trouble through children, gains and financial success, diseases of biliousness and cold, loss of relatives and money, destruction of wealth and distress of mind."
        "Mars" -> VedicEventNature.Bad to "Odium of sons, wife and younger brothers, loss of relatives, trouble from diseases, foes and bad rulers, path of progress obstructed, fear and anxiety, disputes and contests of different kinds, enemies arise, danger of disputes and destruction through females, sufferings from fever, fear of robbers, death, imprisonment, urinary diseases, loss and difficulties and surgical operations."
        "Mercury" -> VedicEventNature.Neutral to "Society of relatives, friends and the like, material gains from knowledge, danger from relatives, anxiety on account of children, failure in plans, deception, jealousy, falsehood, and knowledge."
        "Jupiter" -> VedicEventNature.Good to "Exemption from ailments, acquisition of lands and birth of children, profitable transactions, association with people of good position, danger of poison, wife an object of pleasure, if unmarried marriage takes place."
        "Venus" -> VedicEventNature.Good to "Wealth and happiness, birth of a child, efforts crowned with success, in the end sickness, wife ill, illness to children, quarrels, loss of relatives and friends, fever and dysentery."
        "Saturn" -> VedicEventNature.Bad to "Loss of wife, danger from enemies, imprisonment, loss of wealth, indigestion, property in danger or ruin, heavy loss in different ways, change of residence, some cutaneous diseases, anxiety owing to sickness of partner misgivings in the heart, mental anguish, difference of opinion with relations, exile in foreign countries."
        "Rahu" -> VedicEventNature.Bad to "Loss of lands, imprisonment, quarrel with friends, danger of blood poisoning, danger of ruin, loss of property, fame and honour, fear of kings and robbers, sorrow, ruin of all business, adultery with mean women."
        "Ketu" -> VedicEventNature.Bad to "Fear of death of wife or children, loss of wealth and happiness, mental troubles, separation from relatives, subject to some estrangement, restraint or detention, danger of poison."
        else -> VedicEventNature.Neutral to ""
    }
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
