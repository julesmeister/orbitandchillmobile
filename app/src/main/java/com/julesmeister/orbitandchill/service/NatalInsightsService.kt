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
        val fromPastLives: String,
        val soulWork: String,
        val theGift: String,
        val theTrap: String,
        val yourPath: String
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

        // Get raw data
        val rawChartRuler = ChartRulerService.getChartRuler(chartData)
        val rawStelliums = detectStelliums(planets)
        val rawParentalWounds = findParentalWounds(chartData)
        val rawElementBalance = analyzeElements(planets, chartPointSigns)
        val rawModalityBalance = analyzeModalities(planets, chartPointSigns)
        val rawUnaspectedPlanets = findUnaspectedPlanets(chartData)
        val rawChironWound = getChironInsight(chartData)
        val rawNodePurpose = getNodeInsight(chartData)
        val rawPlanetaryJoys = calculatePlanetaryJoys(chartData)

        // Synthesize interpreted insights
        val interpretedChartRuler = rawChartRuler?.let { synthesizeChartRulerInsight(it, chartData) }
        val interpretedStelliums = rawStelliums.map { synthesizeStelliumInsight(it) }
        val interpretedParentalWounds = rawParentalWounds.map { synthesizeParentalWoundInsight(it) }
        val interpretedElementBalance = synthesizeElementInsight(rawElementBalance)
        val interpretedModalityBalance = synthesizeModalityInsight(rawModalityBalance)
        val interpretedChironWound = rawChironWound?.let { synthesizeChironInsight(it) }
        val interpretedNodePurpose = rawNodePurpose?.let { synthesizeNodeInsight(it) }
        val interpretedPlanetaryJoys = rawPlanetaryJoys.map { synthesizePlanetaryJoyInsight(it) }

        return NatalInsights(
            chartRuler = interpretedChartRuler,
            stelliums = interpretedStelliums,
            parentalWounds = interpretedParentalWounds,
            elementBalance = interpretedElementBalance,
            modalityBalance = interpretedModalityBalance,
            unaspectedPlanets = rawUnaspectedPlanets, // Keep raw for display
            chironWound = interpretedChironWound,
            nodePurpose = interpretedNodePurpose,
            planetaryJoys = interpretedPlanetaryJoys
        )
    }

    private fun synthesizeChartRulerInsight(raw: ChartRulerService.ChartRulerInfo, chartData: NatalChartData): ChartRulerService.ChartRulerInfo {
        // Enhance the chart ruler with deeper interpretation
        val enhancedNarrative = """
        Your Chart Ruler is ${raw.rulerDisplayName} in the ${raw.rulerHouse}nd house, ruled by ${raw.ascendantSign.replaceFirstChar { it.uppercase() }} rising.
        This means your life's direction and how you initiate action comes through the lens of ${raw.rulerDisplayName.lowercase()} energy.
        ${raw.narrative}

        In practical terms, this placement suggests that you approach life's challenges and opportunities by first considering: 
        ${getChartRulerPracticalAdvice(raw.rulerDisplayName.lowercase(), raw.rulerHouse)}
        """.trimIndent()

        return raw.copy(narrative = enhancedNarrative.trim())
    }

    private fun getChartRulerPracticalAdvice(ruler: String, house: Int): String {
        return when (ruler) {
            "sun" -> "expressing your authentic self creatively and confidently"
            "moon" -> "honoring your emotional needs and intuition"
            "mercury" -> "communicating your thoughts clearly and gathering information"
            "venus" -> "seeking harmony, beauty, and connection in relationships"
            "mars" -> "taking direct action and asserting your needs"
            "jupiter" -> "expanding your horizons through learning and exploration"
            "saturn" -> "building solid foundations through disciplined effort"
            "uranus" -> "embracing change and innovation in your approach"
            "neptune" -> "trusting your intuition and spiritual guidance"
            "pluto" -> "engaging in deep transformation and personal growth"
            else -> "understanding your core motivations"
        }
    }

    private fun synthesizeStelliumInsight(raw: Stellium): Stellium {
        // Enhance stellium with more practical guidance
        val enhancedNarrative = """
        ${raw.narrative}

        This concentration of energy suggests you have tremendous potential in this area, but may also face challenges with balance.
        To work constructively with this stellium:
        - Recognize when this energy becomes overwhelming or one-sided
        - Seek activities that allow you to express these planetary energies in balanced ways
        - Consider how this stellium interacts with the rest of your chart for holistic understanding
        """.trimIndent()

        return raw.copy(narrative = enhancedNarrative.trim())
    }

    private fun synthesizeParentalWoundInsight(raw: ParentalWound): ParentalWound {
        val enhancedInterpretation = raw.interpretation.copy(
            wound = "${raw.interpretation.wound}\n\nHealing Insight: Recognize that these patterns developed as survival strategies and can be transformed with conscious awareness.",
            pattern = "${raw.interpretation.pattern}\n\nGrowth Opportunity: This pattern reveals where you have untapped strength once healed.",
            healing = "${raw.interpretation.healing}\n\nDaily Practice: Notice when this pattern activates and consciously choose a different response."
        )
        return raw.copy(interpretation = enhancedInterpretation)
    }

    private fun synthesizeElementInsight(raw: ElementSummary): ElementSummary {
        val enhancedNarrative = """
        You lead with ${raw.dominant} energy. ${when (raw.dominant) {
            "Fire" -> "You're naturally enthusiastic, courageous, and action-oriented. You inspire others with your passion and confidence."
            "Earth" -> "You're practical, reliable, and grounded. You excel at creating tangible results and providing stability."
            "Air" -> "You're intellectual, communicative, and adaptable. You thrive on mental stimulation and social connection."
            "Water" -> "You're intuitive, emotional, and empathetic. You deeply feel your way through life and understand others' emotions."
            else -> "You have a unique elemental balance that shapes your approach to life."
        }}
        ${if (raw.lacking != null) {
            "You may sometimes feel a lack of ${raw.lacking.lowercase()} energy, which can show up as ${when (raw.lacking) {
                "Fire" -> "difficulty initiating action or maintaining enthusiasm"
                "Earth" -> "challenges with practical follow-through or financial stability"
                "Air" -> "struggles with abstract thinking or social communication"
                "Water" -> "difficulty accessing or expressing emotions"
                else -> "challenges in this area of life"
            }}. Consider developing this element through: ${when (raw.lacking) {
                "Fire" -> "physical activity, creative expression, and taking calculated risks"
                "Earth" -> "budgeting, organizing your space, and engaging in practical crafts"
                "Air" -> "learning new subjects, practicing clear communication, and engaging in social groups"
                "Water" -> "therapy, artistic expression, and spending time near water"
                else -> "activities that balance your elemental nature"
            }}."
        } else {
            "You have access to all four elements, giving you versatility in how you approach life's challenges."
        }}
        """.trimIndent()

        return raw.copy(narrative = enhancedNarrative.trim())
    }

    private fun synthesizeModalityInsight(raw: ModalitySummary): ModalitySummary {
        val enhancedNarrative = """
        Your dominant modality is ${raw.dominant}. ${when (raw.dominant) {
            "Cardinal" -> "You're a natural initiator and leader who excels at starting new projects and setting directions."
            "Fixed" -> "You're incredibly persistent and stable, able to see projects through to completion and maintain long-term commitments."
            "Mutable" -> "You're adaptable and flexible, able to adjust to changing circumstances and go with the flow."
            else -> "You have a unique modality balance that shapes your approach to life."
        }}
        ${if (raw.lacking != null && raw.lacking != raw.dominant) {
            "You may find it challenging to express ${raw.lacking.lowercase()} energy, which can manifest as ${when (raw.lacking) {
                "Cardinal" -> "difficulty starting new initiatives or taking leadership roles"
                "Fixed" -> "resistance to change or difficulty maintaining long-term commitments"
                "Mutable" -> "inconsistency or difficulty adapting to changing circumstances"
                else -> "challenges in this area of life"
            }}. To develop this modality: ${when (raw.lacking) {
                "Cardinal" -> "practice setting small goals and initiating simple projects"
                "Fixed" -> "work on following through with commitments and establishing routines"
                "Mutable" -> "cultivate flexibility through trying new approaches and adapting to change"
                else -> "activities that balance your modality nature"
            }}."
        } else {
            "You have a balanced approach to initiating, sustaining, and adapting to life's changes."
        }}
        """.trimIndent()

        return raw.copy(narrative = enhancedNarrative.trim())
    }

    private fun synthesizeChironInsight(raw: ChironInsight): ChironInsight {
        val enhancedSummary = """
        ${raw.woundSummary}

        The Gift in Your Wound: What feels like your deepest vulnerability is actually where you have the greatest potential to heal and help others.
        Working With Chiron: Notice when themes of ${raw.sign.lowercase()} and house ${raw.house} come up in your life - these are opportunities for conscious healing.
        """.trimIndent()

        return raw.copy(woundSummary = enhancedSummary.trim())
    }

    private fun synthesizeNodeInsight(raw: NodeInsight): NodeInsight {
        val enhancedPath = """
        ${raw.yourPath}

        Key Insight: Your North Node represents your evolutionary direction - it may feel uncomfortable at first because it's asking you to grow beyond your comfort zone.
        Working With Your Nodes: South Node patterns feel familiar but may hold you back; North Node direction feels unfamiliar but leads to growth.
        """.trimIndent()

        return raw.copy(yourPath = enhancedPath.trim())
    }

    private fun synthesizePlanetaryJoyInsight(raw: PlanetaryJoy): PlanetaryJoy {
        val enhancedManifestation = """
        ${raw.manifestation}

        When Activated: When this planet transits through or aspects its house of joy, you'll feel a natural sense of ease and fulfillment in this area of life.
        Cultivation Tips: Engage in activities related to this planet's themes in its house of joy to strengthen this natural blessing.
        """.trimIndent()

        return raw.copy(manifestation = enhancedManifestation.trim())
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
        val sign = chiron.sign.lowercase()
        val house = chiron.house
        
        val summary = buildChironExplanation(house, sign)
        return ChironInsight(chiron.sign, chiron.house, summary)
    }

    private fun buildChironExplanation(house: Int, sign: String): String {
        val (wound, healing, daily) = when (house) {
            1 -> Triple(
                "You carry a wound around identity—feeling like you don't have the right to just BE yourself. Maybe you had to earn belonging, or your sense of self was constantly questioned.",
                "Your healing comes through simply existing as you are, without justification. What you resist about yourself is often what needs accepting.",
                "You might catch yourself performing for others' approval, or not knowing what YOU actually want. Start small: what would you do if no one was watching?"
            )
            2 -> Triple(
                "Your wound centers on worth—feeling you have to earn the right to have, be valued, or even exist comfortably. Money and security may feel loaded.",
                "Your healing is learning that your worth isn't earned—it's intrinsic. The abundance you seek starts with believing you deserve it.",
                "You might notice self-sabotage around money, or staying in situations that undervalue you. Ask: 'Would I treat a friend this way?'"
            )
            3 -> Triple(
                "Your wound is about being heard—growing up feeling your voice didn't matter or that expressing yourself led to dismissal or criticism.",
                "Your healing comes through finding your voice AND learning that your thoughts don't have to be perfect to be valid. Speaking is the practice.",
                "You might hold back in conversations or catastrophize about minor misunderstandings. Practice: say one unfiltered thought today without over-explaining."
            )
            4 -> Triple(
                "Your wound centers on home and safety—perhaps instability, an absent parent, or feeling you couldn't be emotionally vulnerable without consequence.",
                "Your healing involves creating the emotional safety you didn't receive. This often means facing family patterns rather than repeating them.",
                "You might over-give to others' emotional needs or shut down when things get too close. Building a chosen family or safe space is part of your work."
            )
            5 -> Triple(
                "Your wound is about creative expression and being loved for who you are—not for what you do or produce. Maybe your joy was conditional.",
                "Your healing comes through creating for the joy of it, not for approval. You are lovable simply for existing, not for performing.",
                "You might tie your self-worth to output or hide your creative side from fear of judgment. Ask: 'What would I create if no one ever saw it?'"
            )
            6 -> Triple(
                "Your wound is about competence and usefulness—feeling you have to earn your place by being of service or doing things 'right.'",
                "Your healing is learning that you don't have to prove your worth through work. Rest and self-care are part of the package, not rewards.",
                "You might overwork when stressed or feel guilty taking time off. Learning to receive help is part of the healing."
            )
            7 -> Triple(
                "Your wound centers on partnerships—you may have learned that love is conditional, or that being 'chosen' requires losing yourself.",
                "Your healing involves learning that healthy partnerships don't require self-abandonment. Your worth isn't determined by another's presence.",
                "You might people-please in relationships or attract partners who reflect your unhealed worth wound. Watch for patterns."
            )
            8 -> Triple(
                "Your wound is about trust, intimacy, and transformation—perhaps experiencing loss, betrayal, or feeling you couldn't let people in.",
                "Your healing comes through leaning into intimacy rather than avoiding it. Your intensity is a gift when channeled, not a curse.",
                "You might compartmentalize emotional intimacy or fear losing yourself in close connections. The wound holds the key to deep connection."
            )
            9 -> Triple(
                "Your wound centers on meaning—perhaps growing up without stability of beliefs, or being made to feel your worldview was wrong.",
                "Your healing involves building a personal philosophy you actually believe, not just adopting others' truths. Questioning is part of it.",
                "You might swing between dogmatism and relativism, or feel like you don't have the 'right' beliefs. Your search IS the path."
            )
            10 -> Triple(
                "Your wound is about recognition and authority—feeling you have to prove yourself to matter, or that achievement equals worth.",
                "Your healing comes from understanding that your worth doesn't depend on public recognition. The inner authority matters more than the title.",
                "You might over-identify with work or feel invisible without visible success. Ask: 'What would I do if no one ever knew?'"
            )
            11 -> Triple(
                "Your wound is about belonging—feeling like an outsider or that you don't fit anywhere, even in groups that should feel like home.",
                "Your healing involves finding your unique community AND learning you don't need group approval to be valid. Authenticity attracts belonging.",
                "You might people-please in groups or isolate to avoid rejection. The 'weird' thing about you is often the gift."
            )
            12 -> Triple(
                "Your wound is about boundaries—perhaps absorbing others' emotions, being depleted by giving, or losing yourself in service.",
                "Your healing involves learning you can serve without sacrificing, and that your inner world is worth protecting. Solitude is medicine.",
                "You might over-give and feel resentment, or have difficulty saying no. The spiritual gift requires grounded boundaries."
            )
            else -> Triple(
                "Your core wound and healing path are unique to your chart—exploring your Chiron placement reveals the specific nature.",
                "The wound contains the medicine. What you heal in yourself becomes your gift to others.",
                "Your wounds aren't mistakes—they're the doorway to your purpose."
            )
        }
        
        return "YOUR WOUND: $wound\n\nYOUR HEALING PATH: $healing\n\nIN DAILY LIFE: $daily"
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
        
        val nnSign = nn.sign.lowercase()
        val (fromPastLives, soulWork, theGift, theTrap, yourPath) = buildNorthNodeExplanation(nnSign, snSign, nn.house, snHouse)
        
        return NodeInsight(nn.sign, nn.house, snSign, snHouse, fromPastLives, soulWork, theGift, theTrap, yourPath)
    }
    
    private fun buildNorthNodeExplanation(nnSign: String, snSign: String, nnHouse: Int, snHouse: Int): List<String> {
        return when (nnSign) {
            "aries" -> listOf(
                "You carry a 'pioneer' energy from past lives—perhaps too independent, rushing ahead without support, or learning hard lessons about self-reliance.",
                "Your soul's work now is learning healthy interdependence—not isolating, but allowing others in while staying yourself.",
                "The growth: Take initiative, but also learn to receive. Your independence is a gift; weaponizing it is the trap.",
                "The trap: Using 'I don't need anyone' as armor. True growth: lead by example while staying connected.",
                "Seek situations where you can be first without being alone. Build a team around your vision."
            )
            "taurus" -> listOf(
                "You carry past-life values around stability and security—perhaps accumulating too much attachment or being too rigid about what's 'yours.'",
                "Your growth involves releasing control over outcomes and finding worth that doesn't depend on external security.",
                "The growth: Build material foundations, but stay flexible. Your stability is the gift; attachment to specifics is the trap.",
                "The trap: 'If I just had X, I'd be fine.' True growth: find peace regardless of circumstances.",
                "Practice: What if you lost everything tomorrow and had to start fresh? Can you still be okay?"
            )
            "gemini" -> listOf(
                "You carry a restless, curious energy—perhaps scattered across too many interests or not committing deeply to anything.",
                "Your growth is about depth amidst diversity—collecting wisdom is good, but synthesizing it into a coherent whole matters more.",
                "The growth: Stay curious, but follow threads to resolution. Your versatility is the gift; superficiality is the trap.",
                "The trap: 'I'll learn it later' or collecting information without application. True growth: teach what you learn.",
                "Pick ONE topic and go deep this year. Let your many interests serve one central purpose."
            )
            "cancer" -> listOf(
                "You carry emotional sensitivity from past lives—perhaps absorbing too much, over-giving emotionally, or being emotionally depleted.",
                "Your growth involves learning healthy emotional boundaries and creating your own emotional safety without abandoning yourself.",
                "The growth: Your emotional depth is your gift; codependency is the trap. Learn to feel without losing yourself.",
                "The trap: Defining yourself entirely through others or using emotions to manipulate. True growth: create your own home emotionally.",
                "Build a personal emotional practice—journaling, therapy, or a safe ritual that grounds you independent of others."
            )
            "leo" -> listOf(
                "You carry creative power from past lives—perhaps having it and losing it, or being diminished when you couldn't shine.",
                "Your growth involves claiming your creative authority without ego—shining because it's who you are, not for validation.",
                "The growth: Your creative fire is the gift; performing for applause is the trap. Create for the joy of it.",
                "The trap: Needing to be the star or tying worth to recognition. True growth: shine and let others shine too.",
                "Create something—not for anyone else, but because it's who you are. The work IS the point."
            )
            "virgo" -> listOf(
                "You carry a servant energy—perhaps serving to earn worth, or being hyper-critical of self and others.",
                "Your growth is about healthy service and learning that you're worthy even when you're not 'useful.'",
                "The growth: Your attention to detail is a gift; perfectionism is the trap. Serve from overflow, not obligation.",
                "The trap: 'I'm not enough as I am' or criticizing others for things you'd never do yourself. True growth: serve joyfully.",
                "Do one thing 'imperfectly' on purpose today. Progress over perfection—it's the practice that matters."
            )
            "libra" -> listOf(
                "You carry partnership patterns—perhaps losing yourself in relationships or avoiding them entirely.",
                "Your growth involves learning to partner while maintaining self—and choosing relationships that elevate rather than diminish.",
                "The growth: Your ability to see through others' eyes is a gift; people-pleasing is the trap. Partner from wholeness.",
                "The trap: 'What do THEY want?' instead of 'What do I want?' or staying in partnerships that cost your truth.",
                "Practice: Make one decision today based purely on your preference, not what will keep the peace."
            )
            "scorpio" -> listOf(
                "You carry intensity—perhaps having experienced transformation at deep levels, or using intensity to control.",
                "Your growth is about channeling transformation toward growth rather than destruction, and trusting the process.",
                "The growth: Your depth is your gift; obsession is the trap. Go deep, but release what doesn't serve you.",
                "The trap: 'I need to know everything' or using intimacy as leverage. True growth: transform and let go.",
                "What do you need to let die to be reborn? The fear is part of the path, not a sign to stop."
            )
            "sagittarius" -> listOf(
                "You carry a traveler/teacher energy—perhaps being preachy, not walking your talk, or believing your truth is THE truth.",
                "Your growth involves embodying your philosophy and being humble enough to learn while teaching.",
                "The growth: Your big-picture thinking is the gift; moral superiority is the trap. Expand AND ground.",
                "The trap: 'My way is the right way' or traveling to avoid inner work. True growth: bring wisdom home.",
                "Where have you been avoiding commitment because it feels like 'settling'? Not everything needs to be exploratory."
            )
            "capricorn" -> listOf(
                "You carry responsibility—perhaps taking on too much, or being overly rigid about achievement and status.",
                "Your growth is about earning legacy without losing yourself to the climb—achievement AND presence.",
                "The growth: Your discipline is the gift; being a workaholic is the trap. Build something that lasts.",
                "The trap: 'I must achieve to matter' or seeing others as inferior. True growth: lead with humility.",
                "What would you do if you already 'made it'? The answer often reveals what you're actually building toward."
            )
            "aquarius" -> listOf(
                "You carry rebel energy—perhaps being detached from emotion or pushing for change without heart.",
                "Your growth involves using your unique perspective to serve collective good while staying emotionally engaged.",
                "The growth: Your innovation is the gift; cold detachment is the trap. Bring heart to the revolution.",
                "The trap: 'I'm different, I don't need people' or sacrificing individuals for 'the cause.' True growth: lead through connection.",
                "What idea do you have that you're not sharing because it might make you look 'too normal'?"
            )
            "pisces" -> listOf(
                "You carry spiritual sensitivity—perhaps being lost in the fog, or using spirituality to escape reality.",
                "Your growth involves anchoring your gifts in the material world—being in the world but not of it.",
                "The growth: Your intuition and compassion are gifts; escapism is the trap. Ground your vision.",
                "The trap: 'I'll do it later when I'm more ready' or dissolving into others' reality. True growth: be the light AND the anchor.",
                "What would you do if you fully trusted your intuition? Then—do one concrete thing to make it real today."
            )
            else -> listOf(
                "You're on a path of soul growth. Your past lives shaped you; this lifetime is about integrating those lessons.",
                "Your growth involves moving from your comfort zone (${snSign.replaceFirstChar { it.uppercase() }}) toward uncharted territory (${nnSign.replaceFirstChar { it.uppercase() }}).",
                "The old patterns feel safe but keep you stuck. The new path feels scary but holds expansion.",
                "The trap: Staying in what's familiar even when it doesn't serve you. True growth: feel the fear and move anyway.",
                "Your soul chose this path for a reason—the discomfort is part of the journey, not a sign to turn back."
            )
        }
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
