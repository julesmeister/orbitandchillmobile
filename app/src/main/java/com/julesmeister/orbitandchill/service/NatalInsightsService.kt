package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.insights.ParentalWoundInterpretations
import com.julesmeister.orbitandchill.service.insights.StelliumInterpretations

/**
 * Natal Insights Service
 *
 * Synthesizes chart data into narrative "life story" insights —
 * the kind of things a professional astrologer would tell a client.
 *
 * Features:
 * - Stellium detection (3+ planets in same sign or house)
 * - Parental wound pattern identification
 * - Element/modality void detection
 * - Chart ruler narrative
 * - Unaspected planet detection
 */
object NatalInsightsService {

    data class NatalInsights(
        val chartRuler: ChartRulerService.ChartRulerInfo?,
        val stelliums: List<Stellium>,
        val parentalWounds: List<ParentalWound>,
        val elementBalance: ElementSummary,
        val modalityBalance: ModalitySummary,
        val unaspectedPlanets: List<String>,
        val chironWound: ChironInsight?,
        val nodePurpose: NodeInsight?,
        // NEW: Planetary Joys - Traditional astrology feature
        val planetaryJoys: List<PlanetaryJoy>
    )

    data class Stellium(
        val type: String, // "sign" or "house"
        val location: String, // sign name or house number
        val planets: List<String>,
        val narrative: String
    )

    data class ParentalWound(
        val planet1: String,
        val planet2: String,
        val aspect: String,
        val interpretation: ParentalWoundInterpretations.WoundInterpretation
    )

    data class ElementSummary(
        val fire: Int, val earth: Int, val air: Int, val water: Int,
        val dominant: String,
        val lacking: String?,
        val narrative: String
    )

    data class ModalitySummary(
        val cardinal: Int, val fixed: Int, val mutable: Int,
        val dominant: String,
        val lacking: String?,
        val narrative: String
    )

    data class ChironInsight(
        val sign: String,
        val house: Int,
        val woundSummary: String
    )

    data class NodeInsight(
        val northNodeSign: String,
        val northNodeHouse: Int,
        val southNodeSign: String,
        val southNodeHouse: Int,
        val purposeSummary: String
    )

    /**
     * Planetary Joys - Traditional astrology concept
     * Based on: 3rd House and 5th House podcast episodes
     *
     * Certain planets "rejoice" or function especially well in specific houses.
     * This creates natural strength and positive manifestation for those planets.
     */
    data class PlanetaryJoy(
        val planet: String,
        val houseOfJoy: Int,
        val isInHouseOfJoy: Boolean,
        val houseActuallyIn: Int,
        val joyMeaning: String,
        val manifestation: String
    )

    private val majorPlanets = listOf("sun", "moon", "mercury", "venus", "mars",
        "jupiter", "saturn", "uranus", "neptune", "pluto")

    /**
     * Generate complete natal insights from chart data
     */
    private val SIGNS = listOf(
        "aries", "taurus", "gemini", "cancer", "leo", "virgo",
        "libra", "scorpio", "sagittarius", "capricorn", "aquarius", "pisces"
    )

    private fun longitudeToSign(longitude: Double): String {
        val index = (longitude / 30.0).toInt().coerceIn(0, 11)
        return SIGNS[index]
    }

    fun generateInsights(chartData: NatalChartData): NatalInsights {
        val planets = chartData.planets.filter { it.name.lowercase() in majorPlanets }

        // Include Ascendant and Midheaven as chart points for element/modality balance
        val ascSign = longitudeToSign(chartData.ascendant)
        val mcSign = longitudeToSign(chartData.midheaven)
        val chartPointSigns = listOf(ascSign, mcSign)

        return NatalInsights(
            chartRuler = ChartRulerService.getChartRuler(chartData),
            stelliums = detectStelliums(planets),
            parentalWounds = findParentalWounds(chartData),
            elementBalance = analyzeElements(planets, chartPointSigns),
            modalityBalance = analyzeModalities(planets, chartPointSigns),
            unaspectedPlanets = findUnaspectedPlanets(chartData),
            chironWound = getChironInsight(chartData),
            nodePurpose = getNodeInsight(chartData),
            planetaryJoys = calculatePlanetaryJoys(chartData)
        )
    }

    // ── Stellium Detection ──────────────────────────────────────────────

    private fun detectStelliums(planets: List<PlanetPosition>): List<Stellium> {
        val stelliums = mutableListOf<Stellium>()

        // By sign
        planets.groupBy { it.sign.lowercase() }
            .filter { it.value.size >= 3 }
            .forEach { (sign, group) ->
                val names = group.map { it.name.replaceFirstChar { c -> c.uppercase() } }
                stelliums.add(Stellium(
                    type = "sign",
                    location = sign.replaceFirstChar { it.uppercase() },
                    planets = names,
                    narrative = StelliumInterpretations.getSignStelliumNarrative(sign, names)
                ))
            }

        // By house
        planets.groupBy { it.house }
            .filter { it.value.size >= 3 }
            .forEach { (house, group) ->
                val names = group.map { it.name.replaceFirstChar { c -> c.uppercase() } }
                stelliums.add(Stellium(
                    type = "house",
                    location = "House $house",
                    planets = names,
                    narrative = StelliumInterpretations.getHouseStelliumNarrative(house, names)
                ))
            }

        return stelliums
    }

    // ── Parental Wound Detection ────────────────────────────────────────

    private fun findParentalWounds(chartData: NatalChartData): List<ParentalWound> {
        val wounds = mutableListOf<ParentalWound>()
        val aspects = chartData.aspects

        val woundPairs = listOf(
            "moon" to "saturn", "sun" to "saturn",
            "moon" to "pluto", "sun" to "pluto"
        )

        for ((p1, p2) in woundPairs) {
            val matching = aspects.filter { aspect ->
                val a = aspect.planet1.lowercase()
                val b = aspect.planet2.lowercase()
                (a == p1 && b == p2) || (a == p2 && b == p1)
            }
            for (aspect in matching) {
                val interp = ParentalWoundInterpretations.getWound(p1, p2, aspect.aspect)
                if (interp != null) {
                    wounds.add(ParentalWound(
                        planet1 = p1.replaceFirstChar { it.uppercase() },
                        planet2 = p2.replaceFirstChar { it.uppercase() },
                        aspect = aspect.aspect.replaceFirstChar { it.uppercase() },
                        interpretation = interp
                    ))
                }
            }
        }
        return wounds
    }

    // ── Element/Modality Analysis ───────────────────────────────────────

    private fun analyzeElements(planets: List<PlanetPosition>, chartPointSigns: List<String> = emptyList()): ElementSummary {
        var fire = 0; var earth = 0; var air = 0; var water = 0
        val allSigns = planets.map { it.sign.lowercase() } + chartPointSigns
        for (sign in allSigns) {
            when (sign) {
                "aries", "leo", "sagittarius" -> fire++
                "taurus", "virgo", "capricorn" -> earth++
                "gemini", "libra", "aquarius" -> air++
                "cancer", "scorpio", "pisces" -> water++
            }
        }
        val counts = mapOf("Fire" to fire, "Earth" to earth, "Air" to air, "Water" to water)
        val dominant = counts.maxByOrNull { it.value }?.key ?: "Fire"
        val lacking = counts.entries.firstOrNull { it.value == 0 }?.key

        val narrative = buildString {
            append("You lead with $dominant energy. ")
            if (lacking != null) {
                append(when (lacking) {
                    "Fire" -> "With no Fire in your chart, you may struggle with motivation, confidence, or spontaneity. You compensate through other elements but sometimes lack the spark to just GO."
                    "Earth" -> "With no Earth in your chart, grounding and practical follow-through can be challenging. Great ideas may float without solid execution — you need earthy people around you."
                    "Air" -> "With no Air in your chart, abstract thinking and social communication may feel unnatural. You process through feelings or actions rather than analysis — and that's okay, but learning to articulate helps."
                    "Water" -> "With no Water in your chart, accessing and processing emotions can feel foreign. You may intellectualize feelings or express them through action rather than vulnerability."
                    else -> ""
                })
            } else {
                append("Your elements are reasonably balanced — you have access to all four modes of processing experience.")
            }
        }

        return ElementSummary(fire, earth, air, water, dominant, lacking, narrative)
    }

    private fun analyzeModalities(planets: List<PlanetPosition>, chartPointSigns: List<String> = emptyList()): ModalitySummary {
        var cardinal = 0; var fixed = 0; var mutable = 0
        val allSigns = planets.map { it.sign.lowercase() } + chartPointSigns
        for (sign in allSigns) {
            when (sign) {
                "aries", "cancer", "libra", "capricorn" -> cardinal++
                "taurus", "leo", "scorpio", "aquarius" -> fixed++
                "gemini", "virgo", "sagittarius", "pisces" -> mutable++
            }
        }
        val counts = mapOf("Cardinal" to cardinal, "Fixed" to fixed, "Mutable" to mutable)
        val dominant = counts.maxByOrNull { it.value }?.key ?: "Cardinal"
        val lacking = counts.entries.firstOrNull { it.value <= 1 }?.key

        val narrative = buildString {
            append(when (dominant) {
                "Cardinal" -> "You're a natural initiator — you start things, set agendas, and lead. But finishing what you start may be the real challenge."
                "Fixed" -> "You're incredibly determined and persistent — once committed, nothing moves you. But flexibility and letting go of what no longer serves you is your growth edge."
                "Mutable" -> "You're adaptable, versatile, and comfortable with change. But committing to one direction and seeing it through is your lifelong lesson."
                else -> ""
            })
            if (lacking != null && lacking != dominant) {
                append(" ")
                append(when (lacking) {
                    "Cardinal" -> "Low Cardinal energy means you may wait for others to initiate or struggle to start new projects."
                    "Fixed" -> "Low Fixed energy means staying power and follow-through require conscious effort."
                    "Mutable" -> "Low Mutable energy means adapting to change and going with the flow doesn't come naturally."
                    else -> ""
                })
            }
        }

        return ModalitySummary(cardinal, fixed, mutable, dominant, lacking, narrative)
    }

    // ── Unaspected Planets ──────────────────────────────────────────────

    private fun findUnaspectedPlanets(chartData: NatalChartData): List<String> {
        val aspected = mutableSetOf<String>()
        for (aspect in chartData.aspects) {
            aspected.add(aspect.planet1.lowercase())
            aspected.add(aspect.planet2.lowercase())
        }
        return majorPlanets.filter { it !in aspected }
            .map { it.replaceFirstChar { c -> c.uppercase() } }
    }

    // ── Chiron & Node Summaries ─────────────────────────────────────────

    private fun getChironInsight(chartData: NatalChartData): ChironInsight? {
        val chiron = chartData.planets.find { it.name.lowercase() == "chiron" } ?: return null
        val summary = when (chiron.house) {
            1 -> "Your core wound is about your right to exist and be seen as yourself."
            2 -> "Your core wound is about self-worth and feeling valued."
            3 -> "Your core wound is about being heard and having your ideas matter."
            4 -> "Your core wound is about belonging, family, and feeling emotionally safe."
            5 -> "Your core wound is about creative expression and receiving love."
            6 -> "Your core wound is about feeling capable, useful, and healthy."
            7 -> "Your core wound is about relationships and feeling worthy of love."
            8 -> "Your core wound is about trust, intimacy, and surviving loss."
            9 -> "Your core wound is about faith, meaning, and feeling your beliefs matter."
            10 -> "Your core wound is about achievement, recognition, and authority."
            11 -> "Your core wound is about belonging to a group and feeling accepted."
            12 -> "Your core wound is about boundaries, spiritual connection, and self-sacrifice."
            else -> "Your Chiron placement reveals your deepest wound and greatest healing gift."
        }
        return ChironInsight(chiron.sign, chiron.house, summary)
    }

    private fun getNodeInsight(chartData: NatalChartData): NodeInsight? {
        val nn = chartData.planets.find {
            it.name.lowercase().replace(" ", "") == "northnode"
        } ?: return null
        val sn = chartData.planets.find {
            it.name.lowercase().replace(" ", "") == "southnode"
        }
        val snSign = sn?.sign ?: getOppositeSign(nn.sign)
        val snHouse = sn?.house ?: ((nn.house + 5) % 12 + 1)

        val summary = "You're moving FROM ${snSign.replaceFirstChar { it.uppercase() }} patterns (comfort zone, old habits) TOWARD ${nn.sign.replaceFirstChar { it.uppercase() }} growth (your soul's purpose). " +
            when (nn.sign.lowercase()) {
                "aries" -> "Learn to be independent, take initiative, and stand on your own."
                "taurus" -> "Learn to slow down, build stability, and trust your own worth."
                "gemini" -> "Learn to communicate, stay curious, and embrace diverse perspectives."
                "cancer" -> "Learn to nurture, feel deeply, and create emotional safety."
                "leo" -> "Learn to shine, create fearlessly, and lead from the heart."
                "virgo" -> "Learn to serve, pay attention to details, and ground your spirituality."
                "libra" -> "Learn to partner, compromise, and see life through others' eyes."
                "scorpio" -> "Learn to go deep, embrace transformation, and trust emotional intensity."
                "sagittarius" -> "Learn to explore, expand your worldview, and trust the journey."
                "capricorn" -> "Learn to build, take responsibility, and create lasting structures."
                "aquarius" -> "Learn to innovate, serve the collective, and embrace your uniqueness."
                "pisces" -> "Learn to surrender, trust intuition, and connect to something greater."
                else -> "Follow your North Node's calling toward growth."
            }

        return NodeInsight(nn.sign, nn.house, snSign, snHouse, summary)
    }

    private fun getOppositeSign(sign: String): String {
        return when (sign.lowercase()) {
            "aries" -> "Libra"; "taurus" -> "Scorpio"; "gemini" -> "Sagittarius"
            "cancer" -> "Capricorn"; "leo" -> "Aquarius"; "virgo" -> "Pisces"
            "libra" -> "Aries"; "scorpio" -> "Taurus"; "sagittarius" -> "Gemini"
            "capricorn" -> "Cancer"; "aquarius" -> "Leo"; "pisces" -> "Virgo"
            else -> sign
        }
    }

    // ═════════════════════════════════════════════════════════════════════════════
    // Planetary Joys Calculation - Traditional Astrology Feature
    // ═════════════════════════════════════════════════════════════════════════════

    /**
     * Calculate Planetary Joys for all major planets
     * Based on traditional planetary joys scheme:
     * - Mercury rejoices in 1st (identity, communication)
     * - Moon rejoices in 3rd (daily life, siblings, communication)
     * - Venus rejoices in 5th (pleasure, love, creativity)
     * - Mars rejoices in 6th (work, service, overcoming challenges)
     * - Jupiter rejoices in 11th (friends, hopes, community)
     * - Saturn rejoices in 12th (solitude, spiritual work, hidden matters)
     * - Sun rejoices in 9th (wisdom, teaching, travel)
     */
    private fun calculatePlanetaryJoys(chartData: NatalChartData): List<PlanetaryJoy> {
        val joys = mutableListOf<PlanetaryJoy>()

        // Define the planetary joys scheme
        val planetaryJoys = mapOf(
            "Mercury" to 1,
            "Moon" to 3,
            "Venus" to 5,
            "Mars" to 6,
            "Jupiter" to 11,
            "Saturn" to 12,
            "Sun" to 9
        )

        planetaryJoys.forEach { (planetName, houseOfJoy) ->
            val planet = chartData.planets.find { it.name.equals(planetName, ignoreCase = true) }
            if (planet != null) {
                val isInHouseOfJoy = planet.house == houseOfJoy
                joys.add(PlanetaryJoy(
                    planet = planetName,
                    houseOfJoy = houseOfJoy,
                    isInHouseOfJoy = isInHouseOfJoy,
                    houseActuallyIn = planet.house,
                    joyMeaning = getJoyMeaning(planetName, houseOfJoy),
                    manifestation = getJoyManifestation(planetName, isInHouseOfJoy, planet.house)
                ))
            }
        }

        return joys
    }

    private fun getJoyMeaning(planet: String, houseOfJoy: Int): String {
        return when (planet) {
            "Mercury" -> "Mercury rejoices in the 1st house - mental clarity and communication flow naturally to serve your identity and self-expression"
            "Moon" -> "The Moon rejoices in the 3rd house - emotional intelligence and daily rhythms support your communication and close connections"
            "Venus" -> "Venus rejoices in the 5th house - love, beauty, and pleasure are sources of joy and creative fulfillment in your life"
            "Mars" -> "Mars rejoices in the 6th house - energy and drive are channeled productively into work, service, and health routines"
            "Jupiter" -> "Jupiter rejoices in the 11th house - expansion and blessing come through friends, community, and pursuit of your hopes"
            "Saturn" -> "Saturn rejoices in the 12th house - discipline and wisdom develop through solitude, spiritual practice, and working behind the scenes"
            "Sun" -> "The Sun rejoices in the 9th house - your core identity shines through wisdom, teaching, exploration, and higher learning"
            else -> "$planet has its joy in house $houseOfJoy"
        }
    }

    private fun getJoyManifestation(planet: String, isInHouseOfJoy: Boolean, actualHouse: Int): String {
        return if (isInHouseOfJoy) {
            when (planet) {
                "Mercury" -> "Your mind serves your identity powerfully - communication is a natural strength that defines who you are"
                "Moon" -> "Your emotions naturally support daily life and communication - instinctive understanding of siblings and neighbors"
                "Venus" -> "Love and beauty are core to your joy - romantic and creative expression comes effortlessly and brings fulfillment"
                "Mars" -> "Your energy is constructively channeled into work and service - overcoming challenges is your natural mode"
                "Jupiter" -> "Blessings flow through friends and community - your hopes are supported by your social network"
                "Saturn" -> "Wisdom develops through solitude and spiritual practice - you find strength in working behind the scenes"
                "Sun" -> "Your identity is expressed through wisdom and exploration - teaching and higher learning are natural arenas for you"
                else -> "$planet operates with special strength in its house of joy"
            }
        } else {
            val distanceFromJoy = getDistanceFromJoy(actualHouse, getHouseOfJoyForPlanet(planet))
            "${planet} operates from House $actualHouse - $distanceFromJoy from its optimal house of joy"
        }
    }

    private fun getHouseOfJoyForPlanet(planet: String): Int {
        return when (planet) {
            "Mercury" -> 1
            "Moon" -> 3
            "Venus" -> 5
            "Mars" -> 6
            "Jupiter" -> 11
            "Saturn" -> 12
            "Sun" -> 9
            else -> 1
        }
    }

    private fun getDistanceFromJoy(actualHouse: Int, houseOfJoy: Int): String {
        val diff = kotlin.math.abs(actualHouse - houseOfJoy)
        return when {
            diff == 0 -> "exactly positioned"
            diff <= 2 -> "very close to"
            diff <= 4 -> "moderately distant from"
            else -> "distant from"
        }
    }
}
