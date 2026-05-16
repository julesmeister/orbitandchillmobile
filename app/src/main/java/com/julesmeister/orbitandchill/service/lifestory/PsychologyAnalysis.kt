package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.NatalInsightsService
import java.time.LocalDate
import java.time.Period
import kotlin.math.abs

/**
 * Psychological and Unique Profile Analysis
 * Philosophy orientation, unique chart markers, and life chapter insights
 */

// ═════════════════════════════════════════════════════════════════════════════
// UNIQUE PLACEMENTS ANALYZER
// ═════════════════════════════════════════════════════════════════════════════

object UniquePlacementsAnalyzer {

    fun analyzeUniquePlacements(
        chartData: NatalChartData,
        insights: NatalInsightsService.NatalInsights
    ): UniquePlacementsAnalysis {
        val markers = mutableListOf<UniqueMarker>()

        // 1. 5th House Moon + 10th Ruler in 5th - Creative-Career Nurturing Pattern
        val fifthHousePlanets = chartData.planets.filter { it.house == 5 }
        val moonInFifth = fifthHousePlanets.find { it.name.equals("Moon", ignoreCase = true) }
        val rulerOfTenth = HouseRulerAnalyzer.getRulerOfHouse(10)
        val rulerOfTenthPlacement = chartData.planets.find { it.name.equals(rulerOfTenth, ignoreCase = true) }

        if (moonInFifth != null && rulerOfTenthPlacement?.house == 5) {
            markers.add(UniqueMarker(
                type = "SurrogacySignature",
                description = "Moon in 5th house + career ruler in 5th",
                planetsInvolved = listOf("Moon", rulerOfTenth),
                house = 5,
                interpretation = "Your nurturing instincts (Moon) connect strongly with creative self-expression (5th house), and your career-driven planet also lands in the 5th. This suggests your work might involve children, creativity, or bringing ideas to life—and you'd care deeply about it. You may express your 'parenting' energy through creative projects or teaching rather than traditional parenthood."
            ))
        }

        // 2. Mars in 1st house (day chart) - Physical Drive Pattern
        val sun = chartData.planets.find { it.name.equals("Sun", ignoreCase = true) }
        val isDayChart = sun?.let { it.house in 7..12 } ?: true
        val marsInFirst = chartData.planets.find { it.name.equals("Mars", ignoreCase = true) && it.house == 1 }

        if (marsInFirst != null && isDayChart) {
            markers.add(UniqueMarker(
                type = "SurgeryIndicator",
                description = "Mars in 1st house (day chart)",
                planetsInvolved = listOf("Mars"),
                house = 1,
                interpretation = "Mars in the 1st house gives a strong drive to act, assert, and initiate. In a day chart, this energy is explicit—you're naturally more direct and physical. This can show up as high energy, a competitive nature, or a body that runs hot. You may have a more visible relationship with physical activity, sports, or physical work. The 'surgeries' part may be overblown in traditional astrology, but your body definitely signals when something's off—you're not great at ignoring pain or pushing through without consequences."
            ))
        }

        // 3. Eclipse Birth
        val sunForEclipse = chartData.planets.find { it.name.lowercase() == "sun" }
        val moonForEclipse = chartData.planets.find { it.name.lowercase() == "moon" }
        if (sunForEclipse != null && moonForEclipse != null) {
            val separation = EclipseAnalyzer.calculateAngularSeparation(sunForEclipse.longitude, moonForEclipse.longitude)
            val isSolarEclipse = separation < 3.0
            val eclipseType = if (isSolarEclipse) "solar" else "lunar"
            
            if (separation < 3.0 || abs(separation - 180.0) < 3.0) {
                val interpretation = buildEclipseBirthInterpretation(eclipseType)
                markers.add(UniqueMarker(
                    type = "EclipseBirth",
                    description = "Born during a $eclipseType eclipse",
                    planetsInvolved = listOf("Sun", "Moon"),
                    house = 0,
                    interpretation = interpretation
                ))
            }
        }

        // 4. Grand Stellium (4+ planets in one house)
        val houseCounts = chartData.planets.groupBy { it.house }.mapValues { it.value.size }
        val grandStellium = houseCounts.entries.find { it.value >= 4 }
        if (grandStellium != null) {
            val house = grandStellium.key
            val planets = chartData.planets.filter { it.house == house }.map { it.name }
            val houseName = HouseRulerAnalyzer.getFullHouseName(house)
            val planetList = planets.joinToString(", ")
            
            val interpretation = buildStelliumInterpretation(house, houseName, planets)
            
            markers.add(UniqueMarker(
                type = "GrandStellium",
                description = "$house house contains ${planets.size} planets: $planetList",
                planetsInvolved = planets,
                house = house,
                interpretation = interpretation
            ))
        }

        // 5. Saturn-Neptune Hard Aspect
        val saturn = chartData.planets.find { it.name.equals("Saturn", ignoreCase = true) }
        val neptune = chartData.planets.find { it.name.equals("Neptune", ignoreCase = true) }
        if (saturn != null && neptune != null) {
            val aspect = EclipseAnalyzer.calculateAngularSeparation(saturn.longitude, neptune.longitude)
            if (aspect < 10.0 || abs(aspect - 180.0) < 10.0 || abs(aspect - 90.0) < 10.0) {
                val aspectType = when {
                    aspect < 10.0 -> "conjunction"
                    abs(aspect - 180.0) < 10.0 -> "opposition"
                    else -> "square"
                }
                val interpretation = buildSaturnNeptuneInterpretation(aspectType, saturn.house, neptune.house)
                markers.add(UniqueMarker(
                    type = "SaturnNeptuneContact",
                    description = "Saturn-Neptune $aspectType (Saturn in ${getHouseName(saturn.house)}, Neptune in ${getHouseName(neptune.house)})",
                    planetsInvolved = listOf("Saturn", "Neptune"),
                    house = 0,
                    interpretation = interpretation
                ))
            }
        }

        val rarityScore = calculateRarityScore(markers, chartData)
        val summary = buildUniqueSummary(markers, rarityScore)

        return UniquePlacementsAnalysis(
            hasDistinctiveMarkers = markers.isNotEmpty(),
            uniqueMarkers = markers,
            summary = summary,
            rarityScore = rarityScore
        )
    }

    private fun calculateRarityScore(markers: List<UniqueMarker>, chartData: NatalChartData): Int {
        var score = markers.size * 15
        if (markers.any { it.type == "EclipseBirth" }) score += 25
        if (markers.any { it.type == "GrandStellium" }) score += 20
        if (markers.any { it.type == "SaturnNeptuneContact" }) score += 10
        return score.coerceIn(0, 100)
    }

    private fun buildUniqueSummary(markers: List<UniqueMarker>, rarityScore: Int): String {
        return when {
            markers.isEmpty() -> "Your chart spreads planetary energy across multiple areas—no single life domain dominates. This means your path isn't about mastering one thing but weaving many threads together. You adapt, shift, and grow through a variety of experiences rather than one major theme."
            rarityScore >= 75 -> "Your chart stands out. You have ${markers.size} configurations that most people don't have—and that shapes everything. Your life likely includes experiences that feel 'different' or 'intense' compared to others. That's not coincidence—it's your chart. The challenge is using these distinctive energies consciously."
            rarityScore >= 50 -> "You have ${markers.size} notable patterns that set you apart. Your chart isn't 'normal' in a good way—you've got specific areas where energy concentrates or distinctive configurations that create unique life themes. These will show up as recurring threads in your story."
            else -> "Your chart has ${markers.size} small but real markers that make your path yours. Nothing dramatic, but definite. These might seem subtle now but watch for how they shape your particular way of moving through life."
        }
    }

    private fun buildStelliumInterpretation(house: Int, houseName: String, planets: List<String>): String {
        val houseThemes = mapOf(
            1 to "Your identity and how you present yourself to the world",
            2 to "Your values, money, and what you consider worth investing in",
            3 to "Your communication style, daily routines, and relationships with siblings",
            4 to "Your home, family, roots, and inner emotional world",
            5 to "Your creative expression, romance, and how you experience joy",
            6 to "Your work, health habits, and how you serve others",
            7 to "Your closest partnerships and how you relate to others",
            8 to "Your shared resources, transformations, and deepest desires",
            9 to "Your beliefs, higher education, and thirst for meaning",
            10 to "Your career, public image, and what you want to be remembered for",
            11 to "Your friendships, group affiliations, and hopes for the future",
            12 to "Your spiritual life, subconscious patterns, and what you hide from others"
        )
        
        val theme = houseThemes[house] ?: "life"
        val planetCount = planets.size
        
        val challengeGuidance = when (house) {
            1 -> "You may feel others perceive you strongly—work on balancing self-expression with listening."
            2 -> "Financial matters will be a recurring theme—develop practical skills rather than relying on luck."
            3 -> "You process through talking—ensure you have outlets for your thoughts."
            4 -> "Family dynamics shape much of your journey—healing ancestral patterns is key."
            5 -> "Your creative gifts are prominent—find ways to express them rather than suppressing them."
            6 -> "Work serves as a coping mechanism—ensure you're working on what genuinely matters to you."
            7 -> "Partnerships accelerate your growth—choose consciously and work through conflicts."
            8 -> "Transformation is your teacher—avoid resisting change even when it's uncomfortable."
            9 -> "Meaning matters more than comfort—follow your questions even when answers are unclear."
            10 -> "Your public life carries significant weight—check your motivation behind achievements."
            11 -> "You attract unusual friendships and group experiences—surround yourself with people who challenge growth."
            12 -> "Your inner world is vast and often hidden—journaling or therapy can help process what you carry."
            else -> "This area of life will be a central theme you return to throughout your journey."
        }
        
        return "You have $planetCount planets clustered in your ${houseName.lowercase().replace(" house", "")} house—that's a lot of energy focused on ${theme}. This is the loudest voice in your chart, and it won't be quiet. People with this configuration often describe feeling an almost magnetic pull toward these life areas, like they can't NOT engage with them. The challenge? When one area gets all the attention, other life areas can feel neglected—you'll need to consciously develop balance.\n\n$challengeGuidance"
    }

    private fun buildSaturnNeptuneInterpretation(aspectType: String, saturnHouse: Int, neptuneHouse: Int): String {
        val base = if (aspectType == "conjunction") {
            "Saturn and Neptune are blended in your chart—you've got both the drive to build something real AND the pull toward something bigger than yourself. This isn't an easy combo."
        } else if (aspectType == "opposition") {
            "Saturn and Neptune are pulling in opposite directions in your chart—one part of you wants structure and stability, another part dreams of transcendence. You may swing between these energies."
        } else {
            "Saturn and Neptune are at tension in your chart—you feel the push-pull between being practical and being idealistic. This creates internal friction that can fuel transformation if you work with it."
        }
        
        val dailyReality = "\n\nIn daily life, this might show up as: you set ambitious goals but doubt whether they're 'realistic,' or you build something only to wonder if it matters. You might oscillate between cynicism and faith—feeling one way for a while, then flipping to the other."
        
        val guidance = if (aspectType == "conjunction") {
            "\n\nYour path isn't about choosing between reality AND dreams—it's about finding a form for your vision. Whether it's art, business, spirituality, or healing, ask yourself: 'How can I make this dream tangible?' That question is your work."
        } else {
            "\n\nYour growth comes through integrating both energies rather than choosing one. Practical spirituality—applying inner work to outer life—is your path. When you catch yourself in extremes, that's your cue to find the middle ground."
        }
        
        return base + dailyReality + guidance
    }

    private fun getHouseName(house: Int): String {
        return when (house) {
            1 -> "1st"
            2 -> "2nd"
            3 -> "3rd"
            4 -> "4th"
            5 -> "5th"
            6 -> "6th"
            7 -> "7th"
            8 -> "8th"
            9 -> "9th"
            10 -> "10th"
            11 -> "11th"
            12 -> "12th"
            else -> "${house}th"
        }
    }

    private fun buildEclipseBirthInterpretation(eclipseType: String): String {
        return if (eclipseType == "solar") {
            "You were born during a solar eclipse—when the Moon blocked the Sun. In astrology, this marks a reset of your identity and life direction. Solar eclipse births often feel like their life unfolds in chapters rather than a continuous flow—moments of sudden change, new beginnings, and reinvention.\n\nYou may have always felt slightly 'different' from others, as if your life doesn't follow the typical rhythm. That's not in your head—it's baked into your chart. Eclipses bring transformation, and being born during one suggests your life will include significant turning points.\n\nThe key? Don't resist the resets. Your path isn't about building one stable life—it's about embracing each new chapter. The intensity you're drawn to is part of your purpose."
        } else {
            "You were born during a lunar eclipse—when the Earth's shadow fell on the Moon. This marks a heightened emotional sensitivity and an inner life that runs deep. Lunar eclipse births often have powerful intuition and a strong connection to their emotional world.\n\nYou may have experienced emotional intensity from an early age—feeling things more viscerally than peers, or picking up on undercurrents others missed. This isn't a weakness; it's a gift, though it can feel overwhelming at times.\n\nThe key? Your growth comes through emotional mastery—learning to navigate your feelings rather than being controlled by them. Healing, whether your own or others', is likely a central theme. You see what others hide."
        }
    }
}

// ═════════════════════════════════════════════════════════════════════════════
// PHILOSOPHY ANALYZER
// ═════════════════════════════════════════════════════════════════════════════

object PhilosophyAnalyzer {

    fun analyzePhilosophyOrientation(
        chartData: NatalChartData,
        sectInfo: ChartSectInfo,
        fateFortune: FateFortuneAnalysis
    ): PhilosophyOrientation {
        val saturnStrength = calculateSaturnStrength(chartData)
        val jupiterStrength = calculateJupiterStrength(chartData)
        val twelfthHouseActivity = chartData.planets.count { it.house == 12 }
        val mutableSignsCount = chartData.planets.count {
            val sign = getSignFromLongitude(it.longitude)
            sign in listOf("Gemini", "Virgo", "Sagittarius", "Pisces")
        }

        val determinismLevel = when {
            saturnStrength >= 3 && twelfthHouseActivity >= 2 -> DeterminismLevel.COMPLETE
            jupiterStrength >= 3 && mutableSignsCount >= 3 -> DeterminismLevel.PARTIAL
            else -> DeterminismLevel.BALANCED
        }

        val neptuneStrength = chartData.planets.count { it.name.equals("Neptune", ignoreCase = true) && it.house in listOf(12, 8, 4) }
        val marsAngular = chartData.planets.count { it.name.equals("Mars", ignoreCase = true) && it.house in listOf(1, 10) }

        val orientationType = when {
            neptuneStrength >= 1 && saturnStrength >= 2 -> OrientationType.SIGNS
            marsAngular >= 1 && jupiterStrength >= 2 -> OrientationType.CAUSES
            else -> OrientationType.MIXED
        }

        val philosophySummary = buildPhilosophySummary(determinismLevel, orientationType)
        val lifeApproach = buildLifeApproach(determinismLevel)
        val stoicQuote = selectStoicQuote(determinismLevel)
        val interpretation = buildPhilosophyInterpretation(determinismLevel, orientationType)

        return PhilosophyOrientation(
            determinismLevel = determinismLevel,
            orientationType = orientationType,
            philosophySummary = philosophySummary,
            lifeApproach = lifeApproach,
            stoicQuote = stoicQuote,
            interpretation = interpretation
        )
    }

    private fun calculateSaturnStrength(chartData: NatalChartData): Int {
        val saturn = chartData.planets.find { it.name.equals("Saturn", ignoreCase = true) } ?: return 0
        var strength = 0
        if (saturn.house == 10) strength += 2
        if (saturn.house == 1) strength += 1
        if (saturn.house == 12) strength += 2
        return strength
    }

    private fun calculateJupiterStrength(chartData: NatalChartData): Int {
        val jupiter = chartData.planets.find { it.name.equals("Jupiter", ignoreCase = true) } ?: return 0
        var strength = 0
        if (jupiter.house == 9) strength += 2
        if (jupiter.house == 1) strength += 2
        if (jupiter.house == 11) strength += 1
        return strength
    }

    private fun getSignFromLongitude(longitude: Double): String {
        val signs = listOf("Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
                          "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces")
        return signs[(longitude / 30).toInt() % 12]
    }

    private fun buildPhilosophySummary(level: DeterminismLevel, type: OrientationType): String {
        return when (level) {
            DeterminismLevel.COMPLETE -> "Your chart suggests a 'complete determinism' orientation — the sense that life events follow a meaningful sequence with important predetermined moments."
            DeterminismLevel.PARTIAL -> "Your chart indicates 'partial determinism' — a balance between fated circumstances and choices that shape your path."
            DeterminismLevel.BALANCED -> "Your chart shows a balanced relationship with fate — some events feel destined, others feel chosen, creating a dynamic interplay."
        }
    }

    private fun buildLifeApproach(level: DeterminismLevel): String {
        return when (level) {
            DeterminismLevel.COMPLETE -> "You may find peace in accepting life's unfolding with equanimity. Your path involves finding freedom through accepting what is, rather than fighting against it."
            DeterminismLevel.PARTIAL -> "You work best when you balance acceptance with agency. Some doors are already open or closed, but you have meaningful choices about which paths to take."
            DeterminismLevel.BALANCED -> "You navigate life by reading both the signs of the times and your own inner compass, blending intuition with deliberate action."
        }
    }

    private fun selectStoicQuote(level: DeterminismLevel): String {
        return when (level) {
            DeterminismLevel.COMPLETE -> "'Those who do not desire the impossible are capable of bearing that which is preordained through their own self-mastery, and become established as soldiers of fate.' — Vettius Valens"
            DeterminismLevel.PARTIAL -> "'The purpose of astrology is to understand the future so that you know what to accept and what you might influence — approaching all events with greater moderation and purpose.'"
            DeterminismLevel.BALANCED -> "'Neither rejoice excessively in the case of good, nor become depressed in the case of bad, but instead be content with whatever is present.'"
        }
    }

    private fun buildPhilosophyInterpretation(level: DeterminismLevel, type: OrientationType): String {
        val baseInterpretation = when (level) {
            DeterminismLevel.COMPLETE -> "Your chart contains strong indicators (Saturn emphasis, 12th house activity) that suggest you experience life as having significant predetermined elements."
            DeterminismLevel.PARTIAL -> "Your chart shows a mix of fated indicators (Saturn) and free-will indicators (Jupiter, mutable signs), suggesting life is a dance between destiny and choice."
            DeterminismLevel.BALANCED -> "Your chart doesn't strongly lean toward complete fate or complete free will, indicating you experience both as real forces in different areas of life."
        }

        val signsCausesAddendum = when (type) {
            OrientationType.SIGNS -> " You tend to experience life as a series of signs and symbols to be interpreted, with synchronicities and omens playing a meaningful role."
            OrientationType.CAUSES -> " You tend to see life through a causal lens — actions have predictable consequences, and understanding mechanisms helps you navigate effectively."
            OrientationType.MIXED -> " You hold both perspectives — sometimes life feels like meaningful signs, other times like straightforward cause and effect."
        }

        return baseInterpretation + signsCausesAddendum
    }
}

// ═════════════════════════════════════════════════════════════════════════════
// ENHANCED CHAPTERS ANALYZER
// ═════════════════════════════════════════════════════════════════════════════

object EnhancedChaptersAnalyzer {

    fun calculateEnhancedChapters(person: Person, chartData: NatalChartData): EnhancedChaptersAnalysis {
        val currentAge = Period.between(person.birthDateTime.toLocalDate(), LocalDate.now()).years
        val mercury = chartData.planets.find { it.name.equals("Mercury", ignoreCase = true) }
        val saturn = chartData.planets.find { it.name.equals("Saturn", ignoreCase = true) }

        // 2nd Saturn Return analysis
        val secondSaturnReturn = if (currentAge >= 55 && currentAge <= 62) {
            SecondSaturnReturnInfo(
                age = 58,
                title = "Second Saturn Return: Life Review & Legacy",
                themes = listOf(
                    "Reviewing the past 29 years since first Saturn return",
                    "Coming to terms with career peaks and valleys",
                    "Public acknowledgment of life story (memoir, documentary)",
                    "Legacy definition and wisdom crystallization"
                ),
                lifeReviewPrompts = listOf(
                    "What have you built that will outlast you?",
                    "What mistakes have you learned the most from?",
                    "What wisdom do you want to pass on?",
                    "What parts of your story need acknowledgment or closure?"
                ),
                publicRevelationPotential = hasPublicRevelationIndicators(chartData),
                guidance = "This is a powerful time for life review. Many people feel called to write memoirs, create documentaries, or publicly share their story during this period. The documentary/memoir release around your second Saturn return can be a form of 'steering the narrative' — coming to terms with your past while shaping how it's understood."
            )
        } else null

        // Life Review Potential
        val lifeReviewIndicators = mutableListOf<String>()
        if (saturn?.house == 10) lifeReviewIndicators.add("Saturn in 10th house")
        if (mercury?.house == 3 || mercury?.house == 9) lifeReviewIndicators.add("Mercury in communication/travel house")
        if (saturn != null && mercury != null) {
            val aspect = EclipseAnalyzer.calculateAngularSeparation(saturn.longitude, mercury.longitude)
            if (aspect < 15.0) lifeReviewIndicators.add("Mercury-Saturn conjunction")
        }

        val lifeReviewPotential = LifeReviewPotential(
            hasStrongIndicator = lifeReviewIndicators.isNotEmpty(),
            indicators = lifeReviewIndicators,
            optimalTiming = if (currentAge in 55..62) "Now — second Saturn return period" else "Ages 58-59 during second Saturn return",
            description = if (lifeReviewIndicators.isNotEmpty()) {
                "Your chart contains indicators that life review and memoir writing will be particularly meaningful for you. The combination of ${lifeReviewIndicators.joinToString(" and ")} suggests a natural inclination to reflect on and document your life journey."
            } else {
                "While life review is valuable for everyone, your chart doesn't contain strong specific indicators for public memoir or documentary potential. Private reflection may be more your style."
            }
        )

        // Memoir Indications
        val mercurySaturnConnection = saturn != null && mercury != null &&
            EclipseAnalyzer.calculateAngularSeparation(saturn.longitude, mercury.longitude) < 20.0

        val memoirIndications = MemoirIndications(
            hasMemoirPotential = mercurySaturnConnection || lifeReviewIndicators.size >= 2,
            mercurySaturnConnection = mercurySaturnConnection,
            publicStorytellingPotential = when {
                mercurySaturnConnection && saturn?.house == 10 -> "High — structured public narrative about career/life journey"
                mercurySaturnConnection -> "Moderate-High — personal story with wisdom component"
                lifeReviewIndicators.size >= 2 -> "Moderate — life story worth documenting"
                else -> "Personal — valuable for you, may not need public release"
            },
            suggestedApproach = when {
                mercurySaturnConnection -> "Structured, chronological approach with lessons learned. Consider themes of responsibility, authority, and wisdom earned through difficulty."
                lifeReviewIndicators.contains("Mercury in communication/travel house") -> "Storytelling through travel, communication, or teaching narrative."
                else -> "Personal journaling first, then consider if there's a broader audience for your specific insights."
            }
        )

        return EnhancedChaptersAnalysis(
            secondSaturnReturn = secondSaturnReturn,
            lifeReviewPotential = lifeReviewPotential,
            memoirIndications = memoirIndications
        )
    }

    private fun hasPublicRevelationIndicators(chartData: NatalChartData): Boolean {
        val mercury = chartData.planets.find { it.name.equals("Mercury", ignoreCase = true) }
        val saturn = chartData.planets.find { it.name.equals("Saturn", ignoreCase = true) }
        val sun = chartData.planets.find { it.name.equals("Sun", ignoreCase = true) }

        if (mercury != null && saturn != null) {
            val aspect = EclipseAnalyzer.calculateAngularSeparation(mercury.longitude, saturn.longitude)
            if (aspect < 15.0) return true
        }

        if (sun?.house == 10) return true
        if (mercury?.house in listOf(1, 10)) return true

        return false
    }
}
