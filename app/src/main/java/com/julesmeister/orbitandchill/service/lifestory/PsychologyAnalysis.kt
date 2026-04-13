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

        // 1. Surrogacy/Gestational Carrier Signature
        val fifthHousePlanets = chartData.planets.filter { it.house == 5 }
        val moonInFifth = fifthHousePlanets.find { it.name.equals("Moon", ignoreCase = true) }
        val rulerOfTenth = HouseRulerAnalyzer.getRulerOfHouse(10)
        val rulerOfTenthPlacement = chartData.planets.find { it.name.equals(rulerOfTenth, ignoreCase = true) }

        if (moonInFifth != null && rulerOfTenthPlacement?.house == 5) {
            markers.add(UniqueMarker(
                type = "SurrogacySignature",
                description = "Nurturing through 5th house with career connection",
                planetsInvolved = listOf("Moon", rulerOfTenth),
                house = 5,
                interpretation = "You may have a unique connection to nurturing others' children or supporting family creation in unconventional ways. This signature sometimes appears for gestational carriers or those who help others build families."
            ))
        }

        // 2. Multiple Surgeries Indicator
        val sun = chartData.planets.find { it.name.equals("Sun", ignoreCase = true) }
        val isDayChart = sun?.let { it.house in 7..12 } ?: true
        val marsInFirst = chartData.planets.find { it.name.equals("Mars", ignoreCase = true) && it.house == 1 }

        if (marsInFirst != null && isDayChart) {
            markers.add(UniqueMarker(
                type = "SurgeryIndicator",
                description = "Mars in 1st house in day chart",
                planetsInvolved = listOf("Mars"),
                house = 1,
                interpretation = "You may experience more surgical procedures or physical interventions than average. This placement often indicates a distinctive relationship with your physical body through medical experiences."
            ))
        }

        // 3. Eclipse Birth
        val sunForEclipse = chartData.planets.find { it.name.lowercase() == "sun" }
        val moonForEclipse = chartData.planets.find { it.name.lowercase() == "moon" }
        if (sunForEclipse != null && moonForEclipse != null) {
            val separation = EclipseAnalyzer.calculateAngularSeparation(sunForEclipse.longitude, moonForEclipse.longitude)
            if (separation < 3.0 || abs(separation - 180.0) < 3.0) {
                markers.add(UniqueMarker(
                    type = "EclipseBirth",
                    description = "Born during an eclipse",
                    planetsInvolved = listOf("Sun", "Moon"),
                    house = 0,
                    interpretation = "You were born during a rare celestial alignment. Eclipse births often correlate with distinctive life paths marked by significant beginnings, endings, and turning points."
                ))
            }
        }

        // 4. Grand Stellium (4+ planets in one house)
        val houseCounts = chartData.planets.groupBy { it.house }.mapValues { it.value.size }
        val grandStellium = houseCounts.entries.find { it.value >= 4 }
        if (grandStellium != null) {
            val house = grandStellium.key
            val planets = chartData.planets.filter { it.house == house }.map { it.name }
            markers.add(UniqueMarker(
                type = "GrandStellium",
                description = "$house house contains ${planets.size} planets",
                planetsInvolved = planets,
                house = house,
                interpretation = "You have an extraordinary concentration of energy in your ${HouseRulerAnalyzer.getFullHouseName(house).split(" ").first()}. This makes this life area overwhelmingly significant and distinctive in your story."
            ))
        }

        // 5. Saturn-Neptune Hard Aspect
        val saturn = chartData.planets.find { it.name.equals("Saturn", ignoreCase = true) }
        val neptune = chartData.planets.find { it.name.equals("Neptune", ignoreCase = true) }
        if (saturn != null && neptune != null) {
            val aspect = EclipseAnalyzer.calculateAngularSeparation(saturn.longitude, neptune.longitude)
            if (aspect < 10.0 || abs(aspect - 180.0) < 10.0 || abs(aspect - 90.0) < 10.0) {
                markers.add(UniqueMarker(
                    type = "SaturnNeptuneContact",
                    description = "Saturn-Neptune ${if (aspect < 10.0) "conjunction" else if (abs(aspect - 180.0) < 10.0) "opposition" else "square"}",
                    planetsInvolved = listOf("Saturn", "Neptune"),
                    house = 0,
                    interpretation = "You have a distinctive signature for depth, mystery, and potential for profound transformation. This combination can indicate both vulnerability to escapist patterns and exceptional capacity for helping others through similar struggles."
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
            markers.isEmpty() -> "Your chart shows a balanced distribution of planetary energies without extreme distinctive markers. Your life story unfolds through steady, organic development rather than unusual patterns."
            rarityScore >= 75 -> "Your birth chart contains highly distinctive configurations that set your life story apart. You have ${markers.size} significant unique markers indicating an uncommon life path with distinctive themes and turning points."
            rarityScore >= 50 -> "Your chart shows several notable unique placements that distinguish your life story. You have ${markers.size} distinctive markers that make your path characteristically your own."
            else -> "Your chart contains ${markers.size} distinctive marker${if (markers.size > 1) "s" else ""} that add unique flavor to your life story, even within a generally typical configuration."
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
