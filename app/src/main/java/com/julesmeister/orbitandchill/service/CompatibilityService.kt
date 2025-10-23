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
            "Opposition" -> Pair(45, Pair(
                "Your Venuses oppose - magnetic attraction but fundamentally different love styles",
                "Venus in ${venus1Sign} opposing ${venus2Sign} creates intense magnetic attraction but deeply contrasting approaches to romance and pleasure. You're fascinated by each other but often speak completely different love languages. What makes one feel loved might leave the other cold. Initial chemistry is strong but long-term compatibility requires MAJOR work - constantly translating between different romantic needs, values about money/pleasure, and what constitutes affection. Many find this exhausting over time."
            ))
            "Square" -> Pair(35, Pair(
                "Your Venuses square - seriously challenging romantic compatibility",
                "With Venus in ${venus1Sign} square ${venus2Sign}, your approaches to love actively clash. What one finds romantic, the other might find irritating or meaningless. Different spending habits cause conflict, social preferences clash, and you rarely agree on how to show affection. One's love language is the other's annoyance. This creates ongoing frustration where both feel unloved despite trying. While some overcome this with therapy and constant communication, most find it creates chronic relationship dissatisfaction."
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
            "Opposition" -> Pair(40, Pair(
                "Your Moons oppose - emotionally incompatible needs and reactions",
                "Moon in ${moon1Sign} opposing ${moon2Sign} creates fundamental emotional incompatibility. What makes one feel secure triggers anxiety in the other. Your emotional needs are diametrically opposed - when one needs closeness, the other needs space; when one needs to talk, the other needs silence. You constantly misread each other's moods and inadvertently hurt each other trying to help. Living together often feels like emotional whiplash. This is one of the hardest aspects for long-term emotional intimacy."
            ))
            "Square" -> Pair(30, Pair(
                "Your Moons square - severe emotional friction and misunderstanding",
                "With Moon in ${moon1Sign} square ${moon2Sign}, your emotional needs actively clash and create chronic relationship pain. What comforts one deeply upsets the other. You trigger each other's worst emotional wounds without trying. One's coping mechanism is the other's trauma trigger. Both feel emotionally unsafe, unsupported, and misunderstood. Even with therapy, this aspect requires enormous emotional work and many couples eventually feel emotionally exhausted. You're fighting against instinctive incompatibility."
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
            "Opposition" -> Pair(42, Pair(
                "Fundamentally opposite partnership visions causing chronic conflict",
                "You have deeply incompatible visions of what partnership should be. One needs independence and space; the other needs constant closeness. One wants traditional roles; the other needs equality. One is ready for deep commitment; the other feels suffocated. These aren't small differences - they're core incompatibilities that create constant friction over money, time, boundaries, and relationship structure. Most find the ongoing compromise exhausting and feel they can never truly be themselves in the partnership."
            ))
            "Square" -> Pair(32, Pair(
                "Severely clashing commitment styles - partnership extremely difficult",
                "Your commitment styles fundamentally clash at every turn. What one views as love feels like betrayal to the other. Different life timelines, opposing financial values, incompatible views on children/family, clashing needs for freedom vs togetherness create relentless conflict. You're essentially building two different relationships in your heads. Even with counseling, many couples with this aspect eventually divorce because the constant compromise feels like sacrificing who they are. This requires extraordinary emotional work most people can't sustain long-term."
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
            "Square" -> Pair(38, Pair(
                "Your Ascendants square - clashing personalities and social styles",
                "With ${asc1Sign} rising square ${asc2Sign} rising, you approach life in fundamentally incompatible ways. Your social styles actively clash - what feels authentic to one seems fake or wrong to the other. First impressions, life approach, personal style, and how you navigate the world are at odds. You often embarrass or annoy each other socially. This creates constant friction in how you present as a couple and makes it hard to feel truly comfortable together in public or private."
            ))
            else -> Pair(55, Pair(
                "Neutral compatibility in personality expression",
                "Your ${asc1Sign} rising and their ${asc2Sign} rising create moderate compatibility. There's no major clash but also no special chemistry in how you present yourselves. You'll need to work to understand each other's perspective and social style. Building rapport requires genuine effort and interest in appreciating your partner's different approach to life."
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
            "Opposition" -> Pair(43, Pair(
                "5th houses oppose - incompatible ideas about fun and pleasure",
                "With 5th houses in opposite signs (${house1Sign} and ${house2Sign}), you seek fun and pleasure in fundamentally incompatible ways. What excites one bores or exhausts the other. One's ideal date is the other's nightmare. You rarely enjoy the same activities, making dating feel like constant compromise where neither is truly happy. Over time, couples often stop doing fun things together and pursue separate social lives, creating emotional distance."
            ))
            "Square" -> Pair(35, Pair(
                "5th houses square - severely clashing approaches to pleasure and romance",
                "5th houses in square aspect (${house1Sign} and ${house2Sign}) create serious friction around fun, romance, and how you enjoy life. Your ideas about pleasure actively clash - one's joy is the other's torture. Dating feels like work rather than fun. Creative expression, romantic gestures, and even parenting styles (5th house rules children) create ongoing conflict. Many couples with this aspect eventually feel they can't truly relax and have fun together."
            ))
            else -> Pair(58, Pair(
                "Moderate potential for fun together - requires effort",
                "Your 5th houses in ${house1Sign} and ${house2Sign} show moderate compatibility for fun and romance. You'll need to actively work to find common ground in activities, dating, and creative pursuits. Success requires genuine curiosity about what brings your partner joy and regular willingness to try their preferred activities, not just your own. Without this effort, you may drift into separate recreational lives."
            ))
        }
    }

    private fun getAspectBetween(lon1: Double, lon2: Double): String? {
        val diff = abs((lon1 - lon2 + 180) % 360 - 180)

        return when {
            diff <= 6 -> "Conjunction"  // Tightened from 8°
            abs(diff - 60) <= 4 -> "Sextile"  // Tightened from 6°
            abs(diff - 90) <= 5 -> "Square"  // Tightened from 7°
            abs(diff - 120) <= 6 -> "Trine"  // Tightened from 8°
            abs(diff - 180) <= 6 -> "Opposition"  // Tightened from 8°
            else -> null
        }
    }

    private fun calculateElementCompatibility(sign1: String, sign2: String): Int {
        val element1 = getElement(sign1)
        val element2 = getElement(sign2)

        return when {
            element1 == element2 -> 70 // Same element - good but not amazing
            (element1 == "Fire" && element2 == "Air") || (element1 == "Air" && element2 == "Fire") -> 65 // Compatible elements
            (element1 == "Earth" && element2 == "Water") || (element1 == "Water" && element2 == "Earth") -> 65 // Compatible elements
            (element1 == "Fire" && element2 == "Water") || (element1 == "Water" && element2 == "Fire") -> 38 // Incompatible - steam/evaporation
            (element1 == "Earth" && element2 == "Air") || (element1 == "Air" && element2 == "Earth") -> 42 // Incompatible - air vs grounded
            (element1 == "Fire" && element2 == "Earth") || (element1 == "Earth" && element2 == "Fire") -> 45 // Challenging - reckless vs cautious
            else -> 50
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

        // Mercury-Jupiter aspects: Enthusiastic idea exchange, philosophy meets intellect
        val mercJupAspect1 = getAspectBetween(mercury1.longitude, jupiter2.longitude)
        val mercJupAspect2 = getAspectBetween(mercury2.longitude, jupiter1.longitude)

        when {
            mercJupAspect1 == "Trine" || mercJupAspect2 == "Trine" -> {
                score += 18
                strengths.add("Excellent intellectual synergy")
                details.add("Mercury-Jupiter trine creates outstanding business collaboration. The Jupiter person is genuinely enthusiastic about Mercury's ideas and brings expansive vision to practical thinking. Communication flows naturally—you think things through together and make realistic plans that are both ambitious and achievable. This aspect favors business partnerships, especially in fields requiring strategic planning, marketing, education, or consulting. Your combined intellectual and philosophical strengths boost productivity significantly.")
            }
            mercJupAspect1 == "Sextile" || mercJupAspect2 == "Sextile" -> {
                score += 15
                strengths.add("Supportive idea exchange")
                details.add("Mercury-Jupiter sextile brings positive, flowing communication for business ventures. Conversations are lively and optimistic—you inspire each other's thinking. The Jupiter partner helps Mercury see bigger possibilities, while Mercury grounds Jupiter's vision with practical details. This combination works well for business partnerships where one handles operations while the other focuses on growth and expansion.")
            }
            mercJupAspect1 == "Square" || mercJupAspect2 == "Square" -> {
                score -= 5
                details.add("⚠️ Mercury-Jupiter square can create business challenges. There may be problems following through on too-grand plans or promising more than can be delivered. Frequent interruptions and arguments about strategy can frustrate both partners. To succeed professionally, establish clear communication protocols and realistic project timelines. Don't let enthusiasm override practical limitations.")
            }
            mercJupAspect1 == "Opposition" || mercJupAspect2 == "Opposition" -> {
                score -= 3
                details.add("Mercury-Jupiter opposition creates dynamic tension in business decisions. One sees details, the other sees possibilities—this can either balance or clash. Success requires respecting both perspectives: the vision AND the logistics. Use this tension constructively by assigning complementary roles rather than competing approaches.")
            }
        }

        // Mercury-Saturn aspects: Structured communication, mental discipline
        val mercSatAspect1 = getAspectBetween(mercury1.longitude, saturn2.longitude)
        val mercSatAspect2 = getAspectBetween(mercury2.longitude, saturn1.longitude)

        when {
            mercSatAspect1 == "Conjunction" || mercSatAspect2 == "Conjunction" -> {
                score += 18
                strengths.add("Productive collaboration")
                details.add("Mercury conjunct Saturn indicates strong potential for productive professional collaboration. You work together effectively on practical matters and problem-solving. There's deep respect for each other's intelligence and ability to think strategically. This aspect is excellent for business partnerships requiring careful analysis, contracts, legal work, or long-term planning. Communication is serious, focused, and results-oriented.")
            }
            mercSatAspect1 == "Trine" || mercSatAspect1 == "Sextile" || mercSatAspect2 == "Trine" || mercSatAspect2 == "Sextile" -> {
                score += 16
                strengths.add("Disciplined professional communication")
                details.add("Mercury-Saturn harmony adds clarity, structure, and professionalism to business communication. You can work together with excellent focus and mutual respect. This aspect is highly favorable for business relationships—you help each other think realistically, maintain clear professional boundaries, and follow through on commitments. Excellent for partnerships involving finance, engineering, project management, or any field requiring precision and accountability.")
            }
            mercSatAspect1 == "Square" || mercSatAspect2 == "Square" -> {
                score -= 8
                details.add("⚠️ Mercury-Saturn square can create communication barriers in professional settings. The Saturn person may come across as critical or dismissive of Mercury's ideas, while Mercury feels constrained or underestimated. Over time, subtle mental competitiveness can develop. To work together successfully, establish clear roles, avoid criticism in favor of constructive feedback, and recognize each partner's expertise in their domain.")
            }
        }

        // Jupiter-Saturn aspects: The gold standard for business (optimism balanced with realism)
        val jupSatAspect = getAspectBetween(jupiter1.longitude, saturn2.longitude)
        val jupSatAspect2 = getAspectBetween(jupiter2.longitude, saturn1.longitude)

        when {
            jupSatAspect == "Trine" || jupSatAspect == "Sextile" || jupSatAspect2 == "Trine" || jupSatAspect2 == "Sextile" -> {
                score += 22
                strengths.add("Perfect vision-stability balance")
                details.add("Jupiter-Saturn harmony is THE gold standard for successful business partnerships. This aspect combines optimism and generosity with realism and structure—a perfect fusion of qualities that boosts productivity exponentially. You stabilize and moderate each other beautifully: Jupiter brings growth opportunities and expansive vision, while Saturn provides discipline, risk management, and long-term planning. Together you make realistic yet ambitious plans. Business goals and ventures are naturally compatible. This is highly favorable for professional collaboration, helping both partners reach a balanced perspective that's hopeful yet grounded.")
            }
            jupSatAspect == "Conjunction" || jupSatAspect2 == "Conjunction" -> {
                score += 18
                strengths.add("Unified business philosophy")
                details.add("Jupiter-Saturn conjunction creates a unified approach to business growth and structure. You share similar philosophies about expansion versus consolidation, risk versus security. This alignment makes strategic decisions easier and helps you build sustainable ventures together. Excellent for partnerships where long-term success matters more than quick wins.")
            }
        }

        // Check 10th house overlays for professional visibility and career support
        val mc1 = chart1.midheaven
        val mc2 = chart2.midheaven
        val mcAspect = getAspectBetween(mc1, mc2)

        if (mcAspect == "Trine" || mcAspect == "Sextile") {
            score += 8
            strengths.add("Aligned career goals")
            details.add("Your Midheavens harmonize, indicating similar professional objectives and aspirations. You support each other's ambitions and work well together in professional settings. This relationship can enhance both partners' public image and career success—you help each other rise to greater heights through mutual support and collaboration.")
        }

        val description = if (strengths.isEmpty()) {
            "Moderate business potential - requires clear communication"
        } else {
            "Strong business compatibility: ${strengths.joinToString(", ")}"
        }

        val detailText = if (details.isEmpty()) {
            "While you don't have the classic 'business partnership' aspects, you can still work together successfully with clear roles, contracts, and regular communication. Make sure to establish professional boundaries and put agreements in writing. Consider defining distinct areas of responsibility where each partner has decision-making authority."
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

        // Saturn-Venus aspects: Timeless loyalty as central operative principle
        if (venus1 != null && venus2 != null) {
            val satVenAspect1 = getAspectBetween(saturn1.longitude, venus2.longitude)
            val satVenAspect2 = getAspectBetween(saturn2.longitude, venus1.longitude)

            when {
                satVenAspect1 == "Trine" || satVenAspect1 == "Sextile" || satVenAspect2 == "Trine" || satVenAspect2 == "Sextile" -> {
                    score += 22
                    strengths.add("Timeless loyalty and devotion")
                    details.add("Saturn-Venus harmony creates the foundation for lasting commitment where LOYALTY becomes the central operative principle. There's an immediate, quiet agreement: 'We are serious about this, and we are here for the long term.' This bond feels like a commitment for the long haul, with both partners growing more supportive, reliable, understanding, and worthy of trust over time. You become increasingly dependable to each other, building material reliability and emotional steadfastness. This aspect brings genuine seriousness to love—not heaviness, but depth and permanence. Both partners feel a profound sense of responsibility toward each other's well-being and happiness.")
                }
                satVenAspect1 == "Conjunction" || satVenAspect2 == "Conjunction" -> {
                    score += 18
                    strengths.add("Serious commitment and loyalty")
                    details.add("Saturn conjunct Venus brings gravity and permanence to affection. The relationship feels significant from the start—this isn't casual or temporary. Trust develops through Saturn's patient, consistent devotion to Venus. There's willingness to make sacrifices when necessary and genuine interest in being responsible to each other. Over time, this aspect creates unshakeable loyalty and the kind of trust that comes from years of proven reliability.")
                }
                satVenAspect1 == "Square" || satVenAspect1 == "Opposition" || satVenAspect2 == "Square" || satVenAspect2 == "Opposition" -> {
                    score -= 5
                    details.add("⚠️ Saturn-Venus tension can create trust challenges. The Saturn person may seem critical, withholding, or overly serious about the relationship, while Venus feels restricted or unappreciated. Building trust requires the Saturn person to express appreciation and affection, not just duty, and the Venus person to understand that Saturn's caution comes from caring deeply, not lack of feeling. Trust develops slowly but can become very strong if both partners work through initial resistance.")
                }
            }
        }

        // Saturn-Sun aspects: Dedicated reliability and mutual respect
        if (sun1 != null && sun2 != null) {
            val satSunAspect1 = getAspectBetween(saturn1.longitude, sun2.longitude)
            val satSunAspect2 = getAspectBetween(saturn2.longitude, sun1.longitude)

            when {
                satSunAspect1 == "Trine" || satSunAspect1 == "Sextile" || satSunAspect2 == "Trine" || satSunAspect2 == "Sextile" -> {
                    score += 18
                    strengths.add("Rock-solid reliability")
                    details.add("Saturn-Sun harmony creates exceptional trust through consistent, reliable actions. Saturn is very dedicated and loyal to Sun, sincerely interested in being responsible and willing to make sacrifices when necessary. You prove your trustworthiness through time—not with grand gestures but through showing up repeatedly, following through on commitments, and maintaining integrity even when it's difficult. This builds profound mutual respect. You admire each other's character, honor each other's word, and can count on each other completely. This is the aspect of partners who become each other's rock.")
                }
                satSunAspect1 == "Conjunction" || satSunAspect2 == "Conjunction" -> {
                    score += 15
                    strengths.add("Serious mutual commitment")
                    details.add("Saturn conjunct Sun creates a relationship based on respect, responsibility, and shared goals. Trust builds through demonstrated competence and reliability. You take each other seriously and hold each other to high standards—which paradoxically creates safety because you know neither will let the other down easily. This aspect favors long-term commitment built on mutual respect rather than just emotion.")
                }
                satSunAspect1 == "Square" || satSunAspect1 == "Opposition" || satSunAspect2 == "Square" || satSunAspect2 == "Opposition" -> {
                    score -= 8
                    details.add("⚠️ Saturn-Sun tension can undermine trust if not handled maturely. Saturn may feel threatened by Sun's confidence or inadvertently undermine Sun's self-expression, while Sun feels criticized or limited by Saturn's caution. Building trust requires Saturn to support rather than diminish Sun's light, and Sun to appreciate Saturn's wisdom rather than seeing it as limitation. When both partners grow into these roles, this aspect can create powerful mutual respect.")
                }
            }
        }

        // Saturn-Moon aspects: Emotional security and reliable nurturing
        if (moon1 != null && moon2 != null) {
            val satMoonAspect1 = getAspectBetween(saturn1.longitude, moon2.longitude)
            val satMoonAspect2 = getAspectBetween(saturn2.longitude, moon1.longitude)

            when {
                satMoonAspect1 == "Sextile" || satMoonAspect1 == "Trine" || satMoonAspect2 == "Sextile" || satMoonAspect2 == "Trine" -> {
                    score += 20
                    strengths.add("Deep emotional security")
                    details.add("Saturn-Moon harmony brings profound emotional security and stability to the relationship. Both partners feel a deep sense of trust and can rely on each other through thick and thin. You create a safe space for vulnerability, knowing your partner won't betray your trust, use emotional information against you, or abandon you when things get difficult. This builds the rare kind of trust where you can be completely yourself—messy emotions, fears, insecurities—without fear of judgment or rejection. Over time, you become each other's emotional anchor, the person you turn to when life gets hard because you KNOW they'll be there.")
                }
                satMoonAspect1 == "Conjunction" || satMoonAspect2 == "Conjunction" -> {
                    score += 12
                    strengths.add("Emotional reliability")
                    details.add("Saturn conjunct Moon creates emotional steadiness and commitment to nurturing each other. The relationship may start with some emotional reserve, but over time develops into deep, dependable care. Trust builds as both partners prove they won't abandon each other emotionally, even during difficult periods. This aspect favors lasting emotional bonds built on proven reliability rather than just chemistry.")
                }
                satMoonAspect1 == "Square" || satMoonAspect1 == "Opposition" || satMoonAspect2 == "Square" || satMoonAspect2 == "Opposition" -> {
                    score -= 10
                    details.add("⚠️ Saturn-Moon tension can create emotional trust issues. Moon may feel emotionally unsafe, criticized, or that their feelings don't matter to Saturn. Saturn may feel overwhelmed by Moon's emotional needs or become emotionally distant as a defense. Building trust requires Saturn to validate Moon's feelings even when they seem irrational, and Moon to understand that Saturn's emotional reserve doesn't mean lack of caring. Trust develops slowly and requires conscious emotional work from both partners.")
                }
            }
        }

        // Saturn-Saturn aspects: Shared sense of responsibility and maturity
        val satSatAspect = getAspectBetween(saturn1.longitude, saturn2.longitude)
        if (satSatAspect == "Trine" || satSatAspect == "Sextile" || satSatAspect == "Conjunction") {
            score += 8
            strengths.add("Shared maturity and values")
            details.add("Your Saturns harmonize, indicating similar approaches to responsibility, commitment, and long-term planning. You share fundamental values about loyalty and trustworthiness. What each partner considers 'keeping your word' aligns, making it easier to trust each other because you're playing by the same rules.")
        }

        val description = if (strengths.isEmpty()) {
            "Trust builds gradually through consistent actions"
        } else {
            "Excellent trust foundation: ${strengths.joinToString(", ")}"
        }

        val detailText = if (details.isEmpty()) {
            "While you don't have strong Saturn contacts for instant trust, loyalty can still develop beautifully through time and consistent behavior. Saturn teaches that the strongest trust isn't given quickly—it's EARNED through repeated reliability. Focus on keeping promises (even small ones), being there for each other consistently, showing up during difficult times, and demonstrating integrity through actions rather than just words. The trust you build this way, though slower, often becomes unshakeable because it's based on proven track record rather than assumption."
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
