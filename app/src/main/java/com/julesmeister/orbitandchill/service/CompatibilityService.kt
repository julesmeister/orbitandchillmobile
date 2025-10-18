package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.constants.SIGNS
import com.julesmeister.orbitandchill.data.NatalChartData
import kotlin.math.abs

/**
 * Service for calculating synastry compatibility scores
 *
 * Based on traditional astrological compatibility factors:
 * - Venus compatibility (romantic attraction)
 * - Moon compatibility (emotional connection)
 * - Juno compatibility (long-term partnership)
 * - Ascendant-Descendant axis (magnetic attraction)
 * - 5th House compatibility (fun and creativity)
 */
object CompatibilityService {

    data class CompatibilityScore(
        val venusScore: Int,
        val moonScore: Int,
        val junoScore: Int,
        val ascDescScore: Int,
        val fifthHouseScore: Int,
        val businessScore: Int,
        val trustScore: Int,
        val overallScore: Int,
        val venusDescription: String,
        val moonDescription: String,
        val junoDescription: String,
        val ascDescDescription: String,
        val fifthHouseDescription: String,
        val businessDescription: String,
        val trustDescription: String,
        val venusDetails: String,
        val moonDetails: String,
        val junoDetails: String,
        val ascDescDetails: String,
        val fifthHouseDetails: String,
        val businessDetails: String,
        val trustDetails: String,
        val redFlags: List<String>
    )

    fun calculateCompatibility(chart1: NatalChartData, chart2: NatalChartData): CompatibilityScore {
        val venusScore = calculateVenusCompatibility(chart1, chart2)
        val moonScore = calculateMoonCompatibility(chart1, chart2)
        val junoScore = calculateJunoCompatibility(chart1, chart2)
        val ascDescScore = calculateAscDescCompatibility(chart1, chart2)
        val fifthHouseScore = calculateFifthHouseCompatibility(chart1, chart2)
        val businessScore = calculateBusinessCompatibility(chart1, chart2)
        val trustScore = calculateTrustCompatibility(chart1, chart2)
        val redFlags = calculateRedFlags(chart1, chart2)

        val overall = (venusScore.first + moonScore.first + junoScore.first +
                      ascDescScore.first + fifthHouseScore.first) / 5

        return CompatibilityScore(
            venusScore = venusScore.first,
            moonScore = moonScore.first,
            junoScore = junoScore.first,
            ascDescScore = ascDescScore.first,
            fifthHouseScore = fifthHouseScore.first,
            businessScore = businessScore.first,
            trustScore = trustScore.first,
            overallScore = overall,
            venusDescription = venusScore.second.first,
            moonDescription = moonScore.second.first,
            junoDescription = junoScore.second.first,
            ascDescDescription = ascDescScore.second.first,
            fifthHouseDescription = fifthHouseScore.second.first,
            businessDescription = businessScore.second.first,
            trustDescription = trustScore.second.first,
            venusDetails = venusScore.second.second,
            moonDetails = moonScore.second.second,
            junoDetails = junoScore.second.second,
            ascDescDetails = ascDescScore.second.second,
            fifthHouseDetails = fifthHouseScore.second.second,
            businessDetails = businessScore.second.second,
            trustDetails = trustScore.second.second,
            redFlags = redFlags
        )
    }

    private fun calculateVenusCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        val venus1 = chart1.planets.find { it.name.equals("venus", ignoreCase = true) }
            ?: return Pair(50, Pair("Venus data not available", "Unable to calculate Venus compatibility"))
        val venus2 = chart2.planets.find { it.name.equals("venus", ignoreCase = true) }
            ?: return Pair(50, Pair("Venus data not available", "Unable to calculate Venus compatibility"))

        val aspect = getAspectBetween(venus1.longitude, venus2.longitude)
        val venus1Sign = venus1.sign
        val venus2Sign = venus2.sign

        return when (aspect) {
            "Conjunction" -> Pair(95, Pair(
                "Your Venuses are conjunct - strong romantic attraction and shared values!",
                "With both Venus in ${venus1Sign}, you share identical love languages and romantic desires. You naturally understand how to please each other, appreciate the same expressions of affection, and find beauty in the same things. This creates an effortless romantic flow where you both give and receive love in ways that deeply resonate. The attraction is magnetic and your values align beautifully."
            ))
            "Trine" -> Pair(90, Pair(
                "Your Venuses trine - natural harmony in love and affection",
                "Venus in ${venus1Sign} and ${venus2Sign} form a harmonious trine, creating easy, flowing romantic energy. You intuitively understand each other's needs for affection and pleasure. There's a natural grace to your interactions - no awkwardness, just smooth connection. You bring out each other's romantic side effortlessly, making dating feel natural and enjoyable rather than forced or anxiety-inducing."
            ))
            "Sextile" -> Pair(85, Pair(
                "Your Venuses sextile - easy flow of romantic energy",
                "The sextile between Venus in ${venus1Sign} and ${venus2Sign} brings complementary romantic styles that enhance each other. While different, your approaches to love and pleasure support rather than clash. You each bring something the other appreciates, creating variety without conflict. This aspect encourages growth in how you both experience and express love, keeping the romance fresh and interesting."
            ))
            "Opposition" -> Pair(70, Pair(
                "Your Venuses oppose - magnetic attraction with some tension",
                "Venus in ${venus1Sign} opposing ${venus2Sign} creates intense magnetic attraction mixed with noticeable differences in love styles. You're fascinated by each other's contrasting approaches to romance and pleasure. While this can create initial sparks, you may occasionally feel like you speak different love languages. The key is appreciating rather than trying to change these differences - they can make your relationship more dynamic and teach you new ways to love."
            ))
            "Square" -> Pair(60, Pair(
                "Your Venuses square - passionate but challenging romantic dynamic",
                "With Venus in ${venus1Sign} square ${venus2Sign}, there's undeniable attraction but also friction in how you express love. What one finds romantic, the other might find confusing or miss entirely. You might have different spending styles, social preferences, or ideas about romance. This isn't a dealbreaker - many passionate relationships have this aspect - but it requires conscious effort to appreciate each other's unique way of loving and willingness to sometimes show love in your partner's preferred style, not just your own."
            ))
            else -> {
                val elementScore = calculateElementCompatibility(venus1.sign, venus2.sign)
                val elementDesc = getElementDescription(venus1.sign, venus2.sign)
                val element1 = getElement(venus1Sign)
                val element2 = getElement(venus2Sign)

                val detailText = when {
                    element1 == element2 -> "With Venus in ${venus1Sign} and ${venus2Sign} (both ${element1} signs), you share strong romantic compatibility. You have similar values about love, pleasure, and relationships. You're attracted to similar qualities and express affection in ways that naturally resonate with each other. This shared elemental energy means less explaining and more understanding when it comes to romance."
                    (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") ->
                        "Venus in ${venus1Sign} (${element1}) and ${venus2Sign} (${element2}) form an excellent elemental pairing. Fire and Air feed each other - ${element1} brings passion and excitement while ${element2} adds intellectual stimulation and social grace. You inspire each other romantically, keep things fresh and interesting, and share an enthusiasm for life and love that creates vibrant connection."
                    (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") ->
                        "Venus in ${venus1Sign} (${element1}) and ${venus2Sign} (${element2}) create beautiful romantic compatibility. Water and Earth support each other naturally - ${element1} provides ${if (element1 == "Water") "emotional depth and intuition" else "stability and sensuality"} while ${element2} offers ${if (element2 == "Water") "nurturing and emotional understanding" else "grounding and reliability"}. This creates a relationship rich in both feeling and substance."
                    else -> "Venus in ${venus1Sign} (${element1}) and ${venus2Sign} (${element2}) have different romantic styles that require understanding. ${element1} Venus seeks ${getElementNeed(element1)} while ${element2} Venus needs ${getElementNeed(element2)}. Success comes from appreciating these differences and finding a middle ground where both feel loved and valued."
                }

                Pair(elementScore, Pair("Venus signs show ${elementDesc} romantic compatibility", detailText))
            }
        }
    }

    private fun calculateMoonCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        val moon1 = chart1.planets.find { it.name.equals("moon", ignoreCase = true) }
            ?: return Pair(50, Pair("Moon data not available", "Unable to calculate Moon compatibility"))
        val moon2 = chart2.planets.find { it.name.equals("moon", ignoreCase = true) }
            ?: return Pair(50, Pair("Moon data not available", "Unable to calculate Moon compatibility"))

        val aspect = getAspectBetween(moon1.longitude, moon2.longitude)
        val moon1Sign = moon1.sign
        val moon2Sign = moon2.sign

        return when (aspect) {
            "Conjunction" -> Pair(95, Pair(
                "Your Moons are conjunct - deep emotional understanding",
                "With both Moons in ${moon1Sign}, you share the same emotional language and instinctive reactions. You understand each other's moods without explanation, know how to comfort each other intuitively, and feel emotionally safe together. This creates a profound sense of 'coming home' when you're together. Your emotional needs align so naturally that supporting each other feels effortless rather than draining."
            ))
            "Trine" -> Pair(90, Pair(
                "Your Moons trine - emotional harmony and comfort",
                "Moon in ${moon1Sign} and ${moon2Sign} create flowing emotional harmony. You instinctively know how to nurture and support each other. There's an ease to your emotional connection - no walking on eggshells, no confusion about moods. You bring each other comfort and emotional security naturally. This aspect creates the kind of relationship where you can truly relax and be yourself emotionally."
            ))
            "Sextile" -> Pair(85, Pair(
                "Your Moons sextile - supportive emotional connection",
                "The sextile between Moon in ${moon1Sign} and ${moon2Sign} brings complementary emotional styles. While you process feelings differently, these differences support rather than conflict. You help each other grow emotionally - one might teach emotional expression while the other models emotional stability. This creates a relationship where both partners feel understood even when approaching emotions from different angles."
            ))
            "Opposition" -> Pair(65, Pair(
                "Your Moons oppose - complementary but different emotional needs",
                "Moon in ${moon1Sign} opposing ${moon2Sign} creates attraction through difference but also emotional misunderstandings. What makes one feel secure might make the other anxious. You're drawn to each other's contrasting emotional approaches but may struggle to truly understand each other's needs. Success requires recognizing that your partner's emotional reality is different, not wrong, and making conscious effort to meet each other halfway."
            ))
            "Square" -> Pair(55, Pair(
                "Your Moons square - emotional friction requiring compromise",
                "With Moon in ${moon1Sign} square ${moon2Sign}, your emotional needs and instinctive reactions can clash. What comforts one might irritate the other. You may inadvertently trigger each other's emotional wounds or react in ways that leave your partner feeling unsupported. This requires conscious emotional work - learning each other's triggers, communicating needs clearly instead of expecting mind-reading, and actively choosing responses that support your partner even when they don't come naturally."
            ))
            else -> {
                val elementScore = calculateElementCompatibility(moon1.sign, moon2.sign)
                val elementDesc = getElementDescription(moon1.sign, moon2.sign)
                val element1 = getElement(moon1Sign)
                val element2 = getElement(moon2Sign)

                val detailText = when {
                    element1 == element2 -> "With Moon in ${moon1Sign} and ${moon2Sign} (both ${element1} signs), you have natural emotional understanding. You process feelings similarly, need similar things to feel emotionally secure, and comfort each other in ways that truly land. There's an unspoken emotional bond - you just 'get' each other's moods and reactions without lengthy explanations."
                    (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") ->
                        "Moon in ${moon1Sign} (${element1}) and ${moon2Sign} (${element2}) create lively emotional compatibility. You stimulate each other - Fire's emotional passion meets Air's mental processing. Neither drowns in heavy emotions, allowing for lightness and growth. You help each other avoid emotional stagnation through enthusiasm and intellectual perspective."
                    (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") ->
                        "Moon in ${moon1Sign} (${element1}) and ${moon2Sign} (${element2}) form nurturing emotional compatibility. Water's emotional depth is grounded by Earth's stability, while Earth's sometimes stoic nature is softened by Water's intuitive care. You create emotional security together - one through tangible support, the other through emotional understanding."
                    else -> "Moon in ${moon1Sign} (${element1}) and ${moon2Sign} (${element2}) process emotions quite differently. ${element1} Moons need ${getElementEmotionalNeed(element1)} while ${element2} Moons seek ${getElementEmotionalNeed(element2)}. Building emotional intimacy requires patience, clear communication about needs, and willingness to support your partner in ways that might not come naturally to you."
                }

                Pair(elementScore, Pair("Moon signs show ${elementDesc} emotional connection", detailText))
            }
        }
    }

    private fun calculateJunoCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        // Juno represents marriage and long-term commitment
        // Use Venus positions but interpret through partnership lens (not romance)
        val venus1 = chart1.planets.find { it.name.equals("venus", ignoreCase = true) }
        val venus2 = chart2.planets.find { it.name.equals("venus", ignoreCase = true) }

        if (venus1 == null || venus2 == null) {
            return Pair(70, Pair(
                "Partnership potential looks favorable",
                "While we can't calculate Juno (asteroid) positions, your charts show good partnership potential based on other compatibility factors."
            ))
        }

        // Use Venus aspects but with DIFFERENT interpretations focused on commitment
        val aspect = getAspectBetween(venus1.longitude, venus2.longitude)
        val venus1Sign = venus1.sign
        val venus2Sign = venus2.sign

        return when (aspect) {
            "Conjunction" -> Pair(94, Pair(
                "Identical vision for marriage and life partnership",
                "Both partners approach commitment with the same mindset and values. You're aligned on fundamental partnership questions: How much independence vs togetherness? Traditional vs modern relationship roles? Financial priorities? Family planning? This makes major life decisions smoother - you're naturally on the same page about what committed partnership should look like. Less arguing over relationship structure, more building a shared life vision."
            ))
            "Trine" -> Pair(90, Pair(
                "Your commitment styles support and strengthen each other",
                "You complement each other's approach to partnership beautifully. One partner's strengths naturally fill the other's gaps - perhaps one excels at emotional support while the other handles practical matters, or one brings stability while the other adds flexibility. This creates a balanced partnership where you're genuinely better together than apart. Marriage becomes teamwork where both feel valued for their unique contributions."
            ))
            "Sextile" -> Pair(85, Pair(
                "Build a strong partnership through mutual growth",
                "Your partnership styles are different but harmoniously so. You challenge each other to grow in commitment - one might teach better communication while the other models healthy boundaries. These differences spark growth rather than resentment. You help each other become better partners over time, creating a relationship that deepens and matures beautifully rather than stagnating."
            ))
            "Opposition" -> Pair(70, Pair(
                "Opposite but potentially balanced partnership needs",
                "You have contrasting visions of what partnership should be. One might prioritize independence and personal space while the other seeks deep merging and togetherness. One may want traditional roles while the other prefers egalitarian partnership. This creates friction but also potential balance - IF you respect these differences as equally valid rather than trying to 'fix' your partner. Success requires compromise, clear boundaries, and appreciation for what your partner's opposite approach brings to the relationship."
            ))
            "Square" -> Pair(60, Pair(
                "Partnership requires conscious work and compromise",
                "Your commitment styles clash fundamentally. What one sees as devotion, the other might experience as suffocation or neglect. Different timelines for commitment (one ready to marry, the other wanting space), different financial values (saver vs spender), or opposing views on relationship priorities create ongoing friction. This isn't insurmountable - many strong marriages have this aspect - but it demands emotional maturity, excellent communication, couples counseling if needed, and genuine willingness to meet in the middle rather than expecting your partner to fully adopt your approach."
            ))
            else -> {
                val elementScore = calculateElementCompatibility(venus1.sign, venus2.sign)
                val element1 = getElement(venus1Sign)
                val element2 = getElement(venus2Sign)

                val detailText = when {
                    element1 == element2 -> "You share the same fundamental approach to commitment and partnership. Both partners value similar things in marriage - whether that's ${getMarriageValue(element1)}. You're building toward the same kind of life, which makes long-term planning and major decisions easier. There's less 'selling' your partner on your vision because you already want the same things."
                    (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") ->
                        "Fire and Air create an exciting, growth-oriented partnership. You keep each other evolving - Fire brings passion and motivation to build something meaningful, while Air adds intellectual perspective and adaptability. This prevents the relationship from falling into dull routine. You'll likely have an adventurous life together, willing to take risks and embrace change as a team."
                    (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") ->
                        "Earth and Water build secure, nurturing partnerships. Together you create both material stability and emotional depth in marriage. Earth handles practical partnership matters (finances, home, career planning) while Water maintains emotional connection and intimacy. This combination creates lasting partnerships where both security and emotional fulfillment are prioritized."
                    (element1 == "Fire" && element2 == "Water") || (element1 == "Water" && element2 == "Fire") ->
                        "Fire and Water partnership styles can clash - Fire's independence vs Water's need for closeness, Fire's optimism vs Water's caution. But these differences can balance if respected: Fire prevents emotional drowning, Water prevents reckless decisions. Success requires both partners valuing what the other brings rather than seeing it as wrong."
                    (element1 == "Earth" && element2 == "Air") || (element1 == "Air" && element2 == "Earth") ->
                        "Earth wants stability and commitment; Air needs freedom and flexibility. One plans five years ahead, the other wants to keep options open. This creates partnership friction around everything from where to live to financial decisions. Working long-term requires compromise: Earth providing security without rigidity, Air bringing freshness without flakiness."
                    (element1 == "Fire" && element2 == "Earth") || (element1 == "Earth" && element2 == "Fire") ->
                        "Fire and Earth approach partnership very differently - Fire wants passion and adventure, Earth wants stability and security. Fire might feel Earth is too cautious; Earth might think Fire is irresponsible. But together they can balance: Earth grounds Fire's dreams into reality, Fire inspires Earth to take chances. Partnership works when both styles are valued equally."
                    else -> "Air and Water process partnership differently - Air intellectually, Water emotionally. Air needs space and logic; Water needs closeness and feeling. One talks through issues, the other needs emotional presence. Sustainable partnership requires both partners learning the other's language: Air engaging emotionally, Water allowing space."
                }

                Pair(elementScore - 3, Pair(getJunoElementDescription(element1, element2), detailText))
            }
        }
    }

    private fun getMarriageValue(element: String): String {
        return when (element) {
            "Fire" -> "passion, adventure, and maintaining excitement and independence within commitment"
            "Earth" -> "stability, security, building wealth together, and creating tangible life structures"
            "Air" -> "intellectual partnership, personal freedom, communication, and maintaining individual identity"
            "Water" -> "deep emotional bonding, family, intuitive connection, and emotional security"
            else -> "balance and understanding"
        }
    }

    private fun getJunoElementDescription(element1: String, element2: String): String {
        return when {
            element1 == element2 -> "Strong alignment in marriage and commitment values"
            (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") -> "Dynamic, growth-oriented partnership potential"
            (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") -> "Stable, nurturing long-term partnership"
            (element1 == "Fire" && element2 == "Water") || (element1 == "Water" && element2 == "Fire") -> "Requires balancing passion and emotional needs"
            (element1 == "Earth" && element2 == "Air") || (element1 == "Air" && element2 == "Earth") -> "Balancing stability needs with freedom needs"
            (element1 == "Fire" && element2 == "Earth") || (element1 == "Earth" && element2 == "Fire") -> "Adventure and security - different but potentially balanced"
            else -> "Different partnership styles requiring communication"
        }
    }

    private fun calculateAscDescCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        val asc1 = chart1.ascendant
        val desc1 = (asc1 + 180) % 360
        val asc2 = chart2.ascendant

        // Get the signs for more detailed interpretation
        val asc1Sign = SIGNS[(asc1 / 30).toInt()].replaceFirstChar { it.uppercase() }
        val asc2Sign = SIGNS[(asc2 / 30).toInt()].replaceFirstChar { it.uppercase() }
        val desc1Sign = SIGNS[(desc1 / 30).toInt()].replaceFirstChar { it.uppercase() }

        val aspect = getAspectBetween(asc2, desc1)

        return when (aspect) {
            "Conjunction" -> Pair(95, Pair(
                "Your Ascendant conjuncts their Descendant - powerful magnetic attraction!",
                "With your ${asc2Sign} rising matching their ${desc1Sign} descendant, you naturally embody the qualities they're drawn to in a partner. There's an instant recognition - you feel like exactly what they've been looking for. This creates powerful magnetic attraction and a sense that you 'complete' each other. You balance their personality naturally, bringing out their best self while they help you shine."
            ))
            "Opposition" -> Pair(90, Pair(
                "Your Ascendants oppose - complementary personalities",
                "${asc1Sign} rising and ${asc2Sign} rising are opposite signs, creating the classic 'opposites attract' dynamic. You approach life from contrasting but complementary angles. What one lacks, the other provides naturally. This creates fascination and balance - you see the world differently but this expands both your perspectives. The challenge is honoring these differences rather than trying to make your partner more like you."
            ))
            "Trine" -> Pair(85, Pair(
                "Your Ascendants trine - natural rapport and understanding",
                "With ${asc1Sign} rising and ${asc2Sign} rising in harmonious trine, you naturally 'get' each other's vibe. Your social styles mesh easily, you present yourselves to the world in compatible ways, and there's immediate comfort in each other's presence. You don't have to explain yourselves or adjust your personality around each other - you can just be yourselves and it works beautifully."
            ))
            "Sextile" -> Pair(80, Pair(
                "Your Ascendants sextile - easy communication and harmony",
                "${asc1Sign} rising and ${asc2Sign} rising create easy, flowing interaction. You communicate well, understand each other's perspective naturally, and bring out positive traits in each other. There's mutual respect for how each person approaches life. This aspect makes being together feel natural and enjoyable - no awkwardness, just smooth connection."
            ))
            "Square" -> Pair(65, Pair(
                "Your Ascendants square - dynamic tension in how you present yourselves",
                "With ${asc1Sign} rising square ${asc2Sign} rising, you approach life quite differently. Your social styles, first impressions, and ways of navigating the world can clash. What feels natural to one might seem strange or wrong to the other. This creates friction but also growth - you challenge each other to see things from a new angle. Success requires accepting that your partner's approach is different, not inferior."
            ))
            else -> Pair(70, Pair(
                "Good basic compatibility in personality expression",
                "Your ${asc1Sign} rising and their ${asc2Sign} rising create decent compatibility. While not a major aspect, there's enough common ground for mutual understanding. You may need to make some adjustments to fully appreciate each other's style, but the differences aren't insurmountable. Building rapport requires genuine interest in understanding your partner's perspective."
            ))
        }
    }

    private fun calculateFifthHouseCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        val fifthHouse1 = chart1.houses[4].cusp
        val fifthHouse2 = chart2.houses[4].cusp

        // Get the signs for more detailed interpretation
        val house1Sign = SIGNS[(fifthHouse1 / 30).toInt()].replaceFirstChar { it.uppercase() }
        val house2Sign = SIGNS[(fifthHouse2 / 30).toInt()].replaceFirstChar { it.uppercase() }

        val aspect = getAspectBetween(fifthHouse1, fifthHouse2)

        return when (aspect) {
            "Conjunction" -> Pair(95, Pair(
                "5th houses conjunct - shared interests in fun, creativity, and romance!",
                "With both 5th house cusps in ${house1Sign}, you share nearly identical ideas about fun, pleasure, and romance. You enjoy the same activities, have similar creative outlets, and find joy in the same experiences. Dating feels natural because you both light up doing similar things. This creates effortless enjoyment of each other's company - you don't have to compromise on how to spend fun time together because you naturally want the same things."
            ))
            "Trine" -> Pair(90, Pair(
                "5th houses trine - natural joy and playfulness together",
                "Your 5th houses in ${house1Sign} and ${house2Sign} create flowing playful energy. You enhance each other's capacity for fun and creativity. Activities that bring joy to one also delight the other, even if expressed differently. There's a natural lightness to your connection - laughter comes easily, adventures feel exciting, and you bring out each other's playful side effortlessly. Time together feels energizing rather than draining."
            ))
            "Sextile" -> Pair(85, Pair(
                "5th houses sextile - easy flow of creative and romantic energy",
                "The sextile between 5th houses in ${house1Sign} and ${house2Sign} brings complementary approaches to fun and romance. You introduce each other to new enjoyments - one might love active adventures while the other enjoys creative pursuits, and you both appreciate trying each other's favorite activities. This variety keeps the relationship fresh and exciting without causing conflict over how to spend time together."
            ))
            "Opposition" -> Pair(70, Pair(
                "5th houses oppose - different but complementary approaches to fun",
                "With 5th houses in opposite signs (${house1Sign} and ${house2Sign}), you seek fun and pleasure in contrasting ways. What one finds exciting might seem boring or overwhelming to the other. Dating can require compromise - one wants adventure, the other prefers cozy evenings. The key is appreciating these differences and taking turns, allowing both partners to share their joys rather than insisting on one approach."
            ))
            "Square" -> Pair(60, Pair(
                "5th houses square - different ideas about pleasure and creativity",
                "5th houses in square aspect (${house1Sign} and ${house2Sign}) can create friction around fun, romance, and creativity. Your ideas about what constitutes a good time can clash significantly. One's perfect date might be the other's nightmare. This requires clear communication about needs, willingness to compromise, and finding activities that genuinely excite both people rather than one always sacrificing their preferences."
            ))
            else -> Pair(75, Pair(
                "Good potential for fun and creative connection",
                "Your 5th houses in ${house1Sign} and ${house2Sign} show decent compatibility for fun and romance. While you might not always want identical activities, you can find common ground. Success comes from curiosity about what brings your partner joy and willingness to sometimes choose their preferred activities. The differences can actually keep things interesting if approached with openness."
            ))
        }
    }

    private fun getAspectBetween(lon1: Double, lon2: Double): String? {
        val diff = abs((lon1 - lon2 + 180) % 360 - 180)

        return when {
            diff <= 8 -> "Conjunction"
            abs(diff - 60) <= 6 -> "Sextile"
            abs(diff - 90) <= 7 -> "Square"
            abs(diff - 120) <= 8 -> "Trine"
            abs(diff - 180) <= 8 -> "Opposition"
            else -> null
        }
    }

    private fun calculateElementCompatibility(sign1: String, sign2: String): Int {
        val element1 = getElement(sign1)
        val element2 = getElement(sign2)

        return when {
            element1 == element2 -> 85 // Same element
            (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") -> 80
            (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") -> 80
            (element1 == "Fire" && element2 == "Earth") || (element1 == "Earth" && element2 == "Fire") -> 60
            (element1 == "Air" && element2 == "Water") || (element1 == "Water" && element2 == "Air") -> 60
            else -> 70
        }
    }

    private fun getElement(sign: String): String {
        return when (sign.lowercase()) {
            "aries", "leo", "sagittarius" -> "Fire"
            "taurus", "virgo", "capricorn" -> "Earth"
            "gemini", "libra", "aquarius" -> "Air"
            "cancer", "scorpio", "pisces" -> "Water"
            else -> "Unknown"
        }
    }

    private fun getElementDescription(sign1: String, sign2: String): String {
        val element1 = getElement(sign1)
        val element2 = getElement(sign2)

        return when {
            element1 == element2 -> "strong"
            (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") -> "excellent"
            (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") -> "excellent"
            (element1 == "Fire" && element2 == "Earth") || (element1 == "Earth" && element2 == "Fire") -> "challenging"
            (element1 == "Air" && element2 == "Water") || (element1 == "Water" && element2 == "Air") -> "challenging"
            else -> "moderate"
        }
    }

    private fun getElementNeed(element: String): String {
        return when (element) {
            "Fire" -> "passion, excitement, and spontaneous adventure in love"
            "Earth" -> "stability, sensuality, and tangible expressions of affection"
            "Air" -> "intellectual connection, communication, and social engagement"
            "Water" -> "emotional depth, intuitive understanding, and nurturing care"
            else -> "connection"
        }
    }

    private fun getElementEmotionalNeed(element: String): String {
        return when (element) {
            "Fire" -> "enthusiasm, independence, and space to process emotions through action"
            "Earth" -> "stability, practical support, and time to process feelings slowly"
            "Air" -> "mental space, verbal processing, and logical understanding of emotions"
            "Water" -> "deep emotional intimacy, intuitive connection, and safe space for vulnerability"
            else -> "understanding"
        }
    }

    private fun getPartnershipNeed(element: String): String {
        return when (element) {
            "Fire" -> "freedom, passion, and an adventurous partner who keeps things exciting"
            "Earth" -> "stability, loyalty, and a reliable partner who builds security together"
            "Air" -> "mental stimulation, communication, and a partner who gives space and independence"
            "Water" -> "emotional intimacy, deep bonding, and a partner who prioritizes the relationship"
            else -> "balance"
        }
    }

    private fun calculateBusinessCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        val mercury1 = chart1.planets.find { it.name.equals("mercury", ignoreCase = true) }
        val mercury2 = chart2.planets.find { it.name.equals("mercury", ignoreCase = true) }
        val jupiter1 = chart1.planets.find { it.name.equals("jupiter", ignoreCase = true) }
        val jupiter2 = chart2.planets.find { it.name.equals("jupiter", ignoreCase = true) }
        val saturn1 = chart1.planets.find { it.name.equals("saturn", ignoreCase = true) }
        val saturn2 = chart2.planets.find { it.name.equals("saturn", ignoreCase = true) }

        if (mercury1 == null || mercury2 == null || jupiter1 == null || jupiter2 == null || saturn1 == null || saturn2 == null) {
            return Pair(70, Pair("Business potential looks promising", "Based on available chart data, you show good potential for professional collaboration."))
        }

        var score = 60
        val strengths = mutableListOf<String>()
        val details = mutableListOf<String>()

        // Mercury-Jupiter aspects: Enthusiastic idea exchange, student/teacher dynamic
        val mercJupAspect1 = getAspectBetween(mercury1.longitude, jupiter2.longitude)
        val mercJupAspect2 = getAspectBetween(mercury2.longitude, jupiter1.longitude)

        if (mercJupAspect1 == "Trine" || mercJupAspect1 == "Sextile" || mercJupAspect2 == "Trine" || mercJupAspect2 == "Sextile") {
            score += 15
            strengths.add("Enthusiastic idea exchange")
            details.add("Mercury-Jupiter harmony creates excellent brainstorming and strategic planning. One person's practical thinking combines beautifully with the other's vision and optimism. Great for marketing, sales, or any venture requiring both details and big-picture thinking.")
        }

        // Mercury-Saturn aspects: Structured communication, realistic planning
        val mercSatAspect1 = getAspectBetween(mercury1.longitude, saturn2.longitude)
        val mercSatAspect2 = getAspectBetween(mercury2.longitude, saturn1.longitude)

        if (mercSatAspect1 == "Trine" || mercSatAspect1 == "Sextile" || mercSatAspect2 == "Trine" || mercSatAspect2 == "Sextile") {
            score += 15
            strengths.add("Structured communication")
            details.add("Mercury-Saturn harmony provides disciplined thinking and clear professional boundaries. Excellent for contracts, negotiations, and long-term business planning. You respect each other's expertise and communicate professionally even under pressure.")
        }

        // Jupiter-Saturn aspects: Balance optimism with realism (HIGHLY favorable for business)
        val jupSatAspect = getAspectBetween(jupiter1.longitude, saturn2.longitude)
        val jupSatAspect2 = getAspectBetween(jupiter2.longitude, saturn1.longitude)

        if (jupSatAspect == "Trine" || jupSatAspect == "Sextile" || jupSatAspect2 == "Trine" || jupSatAspect2 == "Sextile") {
            score += 20
            strengths.add("Perfect balance of vision and practicality")
            details.add("Jupiter-Saturn harmony is the gold standard for business partnerships. One brings expansive vision and growth opportunities while the other provides structure and risk management. This creates sustainable success - ambitious enough to grow but grounded enough to avoid reckless decisions.")
        }

        val description = if (strengths.isEmpty()) {
            "Moderate business potential - requires clear communication"
        } else {
            "Excellent business compatibility: ${strengths.joinToString(", ")}"
        }

        val detailText = if (details.isEmpty()) {
            "While you don't have the classic 'business partnership' aspects, you can still work together successfully with clear roles, contracts, and regular communication. Make sure to establish professional boundaries and put agreements in writing."
        } else {
            details.joinToString("\n\n")
        }

        return Pair(score, Pair(description, detailText))
    }

    private fun calculateTrustCompatibility(chart1: NatalChartData, chart2: NatalChartData): Pair<Int, Pair<String, String>> {
        val saturn1 = chart1.planets.find { it.name.equals("saturn", ignoreCase = true) }
        val saturn2 = chart2.planets.find { it.name.equals("saturn", ignoreCase = true) }
        val venus1 = chart1.planets.find { it.name.equals("venus", ignoreCase = true) }
        val venus2 = chart2.planets.find { it.name.equals("venus", ignoreCase = true) }
        val sun1 = chart1.planets.find { it.name.equals("sun", ignoreCase = true) }
        val sun2 = chart2.planets.find { it.name.equals("sun", ignoreCase = true) }
        val moon1 = chart1.planets.find { it.name.equals("moon", ignoreCase = true) }
        val moon2 = chart2.planets.find { it.name.equals("moon", ignoreCase = true) }

        if (saturn1 == null || saturn2 == null) {
            return Pair(70, Pair("Trust potential looks good", "Based on available chart data, you show potential for building trust and loyalty over time."))
        }

        var score = 65
        val strengths = mutableListOf<String>()
        val details = mutableListOf<String>()

        // Saturn-Venus aspects: Timeless loyalty, central operative principle
        if (venus1 != null && venus2 != null) {
            val satVenAspect1 = getAspectBetween(saturn1.longitude, venus2.longitude)
            val satVenAspect2 = getAspectBetween(saturn2.longitude, venus1.longitude)

            if (satVenAspect1 == "Trine" || satVenAspect1 == "Sextile" || satVenAspect2 == "Trine" || satVenAspect2 == "Sextile") {
                score += 20
                strengths.add("Deep loyalty and commitment")
                details.add("Saturn-Venus harmony creates timeless loyalty and devotion. You grow more reliable and trustworthy to each other over time. This aspect brings seriousness to love - you're in this for the long haul. There's a deep sense of responsibility toward each other's well-being and happiness.")
            }
        }

        // Saturn-Sun aspects: Mutual respect and reliability
        if (sun1 != null && sun2 != null) {
            val satSunAspect1 = getAspectBetween(saturn1.longitude, sun2.longitude)
            val satSunAspect2 = getAspectBetween(saturn2.longitude, sun1.longitude)

            if (satSunAspect1 == "Trine" || satSunAspect1 == "Sextile" || satSunAspect2 == "Trine" || satSunAspect2 == "Sextile") {
                score += 15
                strengths.add("Mutual respect and reliability")
                details.add("Saturn-Sun harmony builds trust through consistent actions. You prove your reliability through time, showing up when needed and following through on commitments. This creates deep respect - you admire each other's integrity and can count on each other completely.")
            }
        }

        // Saturn-Moon aspects: Emotional security and stability
        if (moon1 != null && moon2 != null) {
            val satMoonAspect1 = getAspectBetween(saturn1.longitude, moon2.longitude)
            val satMoonAspect2 = getAspectBetween(saturn2.longitude, moon1.longitude)

            if (satMoonAspect1 == "Trine" || satMoonAspect1 == "Sextile" || satMoonAspect2 == "Trine" || satMoonAspect2 == "Sextile") {
                score += 15
                strengths.add("Emotional security and stability")
                details.add("Saturn-Moon harmony provides deep emotional security. You create a safe space for vulnerability, knowing your partner won't betray your trust or use emotional information against you. This builds the kind of trust where you can be completely yourself without fear of judgment or abandonment.")
            }
        }

        val description = if (strengths.isEmpty()) {
            "Trust builds gradually through consistent actions"
        } else {
            "Strong trust potential: ${strengths.joinToString(", ")}"
        }

        val detailText = if (details.isEmpty()) {
            "While you don't have strong Saturn contacts, trust can still develop through time and consistent behavior. Focus on keeping promises, being reliable, and showing up for each other repeatedly. Trust is built through actions, not just aspects."
        } else {
            details.joinToString("\n\n")
        }

        return Pair(score, Pair(description, detailText))
    }

    private fun calculateRedFlags(chart1: NatalChartData, chart2: NatalChartData): List<String> {
        val redFlags = mutableListOf<String>()

        val neptune1 = chart1.planets.find { it.name.equals("neptune", ignoreCase = true) }
        val neptune2 = chart2.planets.find { it.name.equals("neptune", ignoreCase = true) }
        val pluto1 = chart1.planets.find { it.name.equals("pluto", ignoreCase = true) }
        val pluto2 = chart2.planets.find { it.name.equals("pluto", ignoreCase = true) }
        val venus1 = chart1.planets.find { it.name.equals("venus", ignoreCase = true) }
        val venus2 = chart2.planets.find { it.name.equals("venus", ignoreCase = true) }
        val mars1 = chart1.planets.find { it.name.equals("mars", ignoreCase = true) }
        val mars2 = chart2.planets.find { it.name.equals("mars", ignoreCase = true) }

        // Neptune-Venus/Mars harsh aspects: Deception potential, fantasy vs reality
        if (neptune1 != null && venus2 != null) {
            val aspect = getAspectBetween(neptune1.longitude, venus2.longitude)
            if (aspect == "Square" || aspect == "Opposition") {
                redFlags.add("⚠️ Neptune-Venus tension: Watch for idealization or deception. One may see the other through rose-colored glasses rather than reality. Be honest about who you really are.")
            }
        }
        if (neptune2 != null && venus1 != null) {
            val aspect = getAspectBetween(neptune2.longitude, venus1.longitude)
            if (aspect == "Square" || aspect == "Opposition") {
                redFlags.add("⚠️ Neptune-Venus tension: Risk of fantasy vs reality in love. Make sure you're seeing each other clearly, not just the idealized version you want to see.")
            }
        }
        if (neptune1 != null && mars2 != null) {
            val aspect = getAspectBetween(neptune1.longitude, mars2.longitude)
            if (aspect == "Square" || aspect == "Opposition") {
                redFlags.add("⚠️ Neptune-Mars tension: Potential for passive-aggressive behavior or unclear motivations. Communicate desires and boundaries directly.")
            }
        }
        if (neptune2 != null && mars1 != null) {
            val aspect = getAspectBetween(neptune2.longitude, mars1.longitude)
            if (aspect == "Square" || aspect == "Opposition") {
                redFlags.add("⚠️ Neptune-Mars tension: Energy and desires may get confused or misdirected. Be clear about what you want and expect from each other.")
            }
        }

        // Pluto-Venus harsh aspects: Fear of betrayal, control issues
        if (pluto1 != null && venus2 != null) {
            val aspect = getAspectBetween(pluto1.longitude, venus2.longitude)
            if (aspect == "Square" || aspect == "Opposition") {
                redFlags.add("⚠️ Pluto-Venus tension: Intense but potentially controlling dynamic. Watch for jealousy, possessiveness, or power struggles in love. Respect boundaries.")
            }
        }
        if (pluto2 != null && venus1 != null) {
            val aspect = getAspectBetween(pluto2.longitude, venus1.longitude)
            if (aspect == "Square" || aspect == "Opposition") {
                redFlags.add("⚠️ Pluto-Venus tension: Deep attraction mixed with control issues. One may feel consumed or manipulated. Maintain healthy independence and personal power.")
            }
        }

        // Pluto-Mars harsh aspects: Power struggles, domination
        if (pluto1 != null && mars2 != null) {
            val aspect = getAspectBetween(pluto1.longitude, mars2.longitude)
            if (aspect == "Square" || aspect == "Opposition") {
                redFlags.add("⚠️ Pluto-Mars tension: Potential for intense power struggles or sexual manipulation. Channel this intensity constructively or it becomes destructive.")
            }
        }
        if (pluto2 != null && mars1 != null) {
            val aspect = getAspectBetween(pluto2.longitude, mars1.longitude)
            if (aspect == "Square" || aspect == "Opposition") {
                redFlags.add("⚠️ Pluto-Mars tension: Battles for dominance and control. This can be transformative or toxic - conscious awareness is key.")
            }
        }

        if (redFlags.isEmpty()) {
            redFlags.add("✅ No major red flag aspects detected. This doesn't guarantee a perfect relationship, but there are no glaring warning signs in the chart comparison.")
        }

        return redFlags
    }
}
