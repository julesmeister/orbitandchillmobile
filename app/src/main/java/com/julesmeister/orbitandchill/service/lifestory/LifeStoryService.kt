package com.julesmeister.orbitandchill.service.lifestory

import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.Person
import com.julesmeister.orbitandchill.service.NatalInsightsService

/**
 * Life Story Service - Extended natal insights with timeline view
 *
 * Synthesizes chart data into a comprehensive life narrative.
 * This is a coordinator service that delegates to specialized analyzers.
 */
object LifeStoryService {

    /**
     * Main entry point for life story analysis
     */
    fun analyzeLifeStory(chartData: NatalChartData, person: Person): LifeStoryResult {
        val natalInsights = NatalInsightsService.generateInsights(chartData)
        val chartSect = ChartSectAnalyzer.analyzeChartSect(chartData)
        val lifeChapters = LifeChaptersCalculator.calculateLifeChapters(person)

        // Enhanced eclipse detection
        val eclipseBirth = EclipseAnalyzer.detectEnhancedEclipseBirth(chartData, person)

        val narrativeSummary = buildNarrativeSummary(natalInsights, chartSect, eclipseBirth)

        // Generate Life Role Synthesis
        val lifeRole = LifeRoleSynthesis.synthesizeLifeRole(chartData, natalInsights, chartSect)
        val synthesizedThemes = LifeRoleSynthesis.findSynthesizedThemes(chartData, natalInsights, chartSect)

        // Extended LifeStory Analyses
        val angularPlanets = AngularPlanetsAnalyzer.analyzeAngularPlanets(chartData)
        val houseRulerDerivations = HouseRulerAnalyzer.analyzeHouseRulerDerivations(chartData)
        val fateFortuneHouses = FateFortuneAnalyzer.analyzeFateFortuneHouses(chartData, chartSect)

        // Podcast-derived analyses
        val uniquePlacements = UniquePlacementsAnalyzer.analyzeUniquePlacements(chartData, natalInsights)
        val philosophyOrientation = PhilosophyAnalyzer.analyzePhilosophyOrientation(chartData, chartSect, fateFortuneHouses)
        val enhancedChapters = EnhancedChaptersAnalyzer.calculateEnhancedChapters(person, chartData)

        // NEW: Traditional Predictive Techniques
        val essentialDignities = calculateEssentialDignities(chartData, person)
        val houseRulerPredictions = calculateHouseRulerPredictions(chartData, essentialDignities)

        return LifeStoryResult(
            natalInsights = natalInsights,
            eclipseBirth = eclipseBirth,
            chartSect = chartSect,
            lifeChapters = lifeChapters,
            narrativeSummary = narrativeSummary,
            lifeRole = lifeRole,
            synthesizedThemes = synthesizedThemes,
            angularPlanets = angularPlanets,
            houseRulerDerivations = houseRulerDerivations,
            fateFortuneHouses = fateFortuneHouses,
            uniquePlacements = uniquePlacements,
            philosophyOrientation = philosophyOrientation,
            enhancedChapters = enhancedChapters,
            essentialDignities = essentialDignities,
            houseRulerPredictions = houseRulerPredictions
        )
    }

    /**
     * Calculate complete essential dignity scoring
     */
    private fun calculateEssentialDignities(
        chartData: NatalChartData,
        person: Person
    ): EssentialDignitiesAnalysis {
        val dignityResult = EssentialDignityCalculator.calculateDignities(chartData, person)

        // Convert calculator results to UI model
        val planetDignities = dignityResult.planetDignities.map { planetDignity ->
            PlanetDignityInfo(
                planet = planetDignity.planet,
                sign = planetDignity.sign,
                degree = planetDignity.degree,
                totalScore = planetDignity.totalScore,
                dignities = planetDignity.dignities.map { d ->
                    DignityEntry(
                        type = convertDignityType(d.type),
                        score = d.score,
                        description = d.description
                    )
                },
                debilities = planetDignity.debilities.map { d ->
                    DignityEntry(
                        type = convertDignityType(d.type),
                        score = d.score,
                        description = d.description
                    )
                },
                strengthInterpretation = planetDignity.strengthInterpretation
            )
        }

        val mostDignified = dignityResult.mostDignifiedPlanet?.let { p ->
            planetDignities.find { it.planet == p.planet }
        }

        val mostChallenged = dignityResult.mostChallengedPlanet?.let { p ->
            planetDignities.find { it.planet == p.planet }
        }

        return EssentialDignitiesAnalysis(
            planetDignities = planetDignities,
            mostDignifiedPlanet = mostDignified,
            mostChallengedPlanet = mostChallenged,
            dignitySummary = dignityResult.dignitySummary,
            predictiveAdvice = dignityResult.predictiveAdvice,
            scoringExplanation = "Scoring: Domicile (+5), Exaltation (+4), Triplicity (+3), Terms (+3), Face (+1), Detriment (-5), Fall (-4)"
        )
    }

    private fun convertDignityType(type: EssentialDignityCalculator.DignityType): DignityType {
        return when (type) {
            EssentialDignityCalculator.DignityType.DOMICILE -> DignityType.DOMICILE
            EssentialDignityCalculator.DignityType.EXALTATION -> DignityType.EXALTATION
            EssentialDignityCalculator.DignityType.TRIPLICITY_DAY -> DignityType.TRIPLICITY_DAY
            EssentialDignityCalculator.DignityType.TRIPLICITY_NIGHT -> DignityType.TRIPLICITY_NIGHT
            EssentialDignityCalculator.DignityType.TERM -> DignityType.TERM
            EssentialDignityCalculator.DignityType.FACE -> DignityType.FACE
            EssentialDignityCalculator.DignityType.DETRIMENT -> DignityType.DETRIMENT
            EssentialDignityCalculator.DignityType.FALL -> DignityType.FALL
        }
    }

    /**
     * Calculate house ruler predictive analysis
     */
    private fun calculateHouseRulerPredictions(
        chartData: NatalChartData,
        essentialDignities: EssentialDignitiesAnalysis
    ): HouseRulerPredictions {
        val dignityMap = essentialDignities.planetDignities.associateBy { it.planet }
        val predictiveResult = HouseRulerPredictiveAnalyzer.analyzeHouseRulers(chartData, 
            EssentialDignityCalculator.DignityAnalysis(
                planetDignities = essentialDignities.planetDignities.map { 
                    EssentialDignityCalculator.PlanetDignity(
                        planet = it.planet,
                        sign = it.sign,
                        degree = it.degree,
                        totalScore = it.totalScore,
                        dignities = it.dignities.map { d ->
                            EssentialDignityCalculator.IndividualDignity(
                                type = convertBackDignityType(d.type),
                                score = d.score,
                                description = d.description
                            )
                        },
                        debilities = it.debilities.map { d ->
                            EssentialDignityCalculator.IndividualDignity(
                                type = convertBackDignityType(d.type),
                                score = d.score,
                                description = d.description
                            )
                        },
                        strengthInterpretation = it.strengthInterpretation
                    )
                },
                mostDignifiedPlanet = null,
                mostChallengedPlanet = null,
                dignitySummary = "",
                predictiveAdvice = ""
            )
        )

        return HouseRulerPredictions(
            thirdHousePrediction = convertPrediction(predictiveResult.thirdHousePrediction),
            seventhHousePrediction = convertPrediction(predictiveResult.seventhHousePrediction),
            ninthHousePrediction = convertPrediction(predictiveResult.ninthHousePrediction),
            eighthHousePrediction = convertPrediction(predictiveResult.eighthHousePrediction),
            otherSignificantRulers = predictiveResult.otherSignificantRulers.map { convertPrediction(it) },
            summaryPrediction = predictiveResult.summaryPrediction,
            traditionalAdvice = predictiveResult.traditionalAdvice
        )
    }

    private fun convertBackDignityType(type: DignityType): EssentialDignityCalculator.DignityType {
        return when (type) {
            DignityType.DOMICILE -> EssentialDignityCalculator.DignityType.DOMICILE
            DignityType.EXALTATION -> EssentialDignityCalculator.DignityType.EXALTATION
            DignityType.TRIPLICITY_DAY -> EssentialDignityCalculator.DignityType.TRIPLICITY_DAY
            DignityType.TRIPLICITY_NIGHT -> EssentialDignityCalculator.DignityType.TRIPLICITY_NIGHT
            DignityType.TERM -> EssentialDignityCalculator.DignityType.TERM
            DignityType.FACE -> EssentialDignityCalculator.DignityType.FACE
            DignityType.DETRIMENT -> EssentialDignityCalculator.DignityType.DETRIMENT
            DignityType.FALL -> EssentialDignityCalculator.DignityType.FALL
        }
    }

    private fun convertPrediction(pred: HouseRulerPredictiveAnalyzer.HouseRulerPrediction): HouseRulerPredictionInfo {
        return HouseRulerPredictionInfo(
            ruledHouse = pred.ruledHouse,
            ruledHouseName = pred.ruledHouseName,
            rulerPlanet = pred.rulerPlanet,
            rulerPlacement = RulerPlacementInfo(
                house = pred.rulerPlacement.house,
                houseName = pred.rulerPlacement.houseName,
                sign = pred.rulerPlacement.sign,
                dignityScore = pred.rulerPlacement.dignityScore,
                angularType = when (pred.rulerPlacement.angularType) {
                    HouseRulerPredictiveAnalyzer.AngularType.ANGULAR -> AngularType.ANGULAR
                    HouseRulerPredictiveAnalyzer.AngularType.SUCCEDENT -> AngularType.SUCCEDENT
                    HouseRulerPredictiveAnalyzer.AngularType.CADENT -> AngularType.CADENT
                }
            ),
            condition = when (pred.condition) {
                HouseRulerPredictiveAnalyzer.RulerCondition.VERY_STRONG -> RulerCondition.VERY_STRONG
                HouseRulerPredictiveAnalyzer.RulerCondition.STRONG -> RulerCondition.STRONG
                HouseRulerPredictiveAnalyzer.RulerCondition.MODERATE -> RulerCondition.MODERATE
                HouseRulerPredictiveAnalyzer.RulerCondition.WEAK -> RulerCondition.WEAK
                HouseRulerPredictiveAnalyzer.RulerCondition.AFFLICTED -> RulerCondition.AFFLICTED
            },
            predictions = pred.predictions,
            timingNotes = pred.timingNotes,
            traditionalQuote = pred.traditionalQuote
        )
    }

    /**
     * Build narrative summary combining insights
     */
    private fun buildNarrativeSummary(
        insights: NatalInsightsService.NatalInsights,
        chartSect: ChartSectInfo,
        eclipseBirth: EnhancedEclipseInfo?
    ): String {
        val parts = mutableListOf<String>()

        // Chart ruler foundation
        insights.chartRuler?.let { ruler ->
            parts.add("Your life story is shaped by ${ruler.rulerDisplayName} as your chart ruler, placed in House ${ruler.rulerHouse}.")
        }

        // Sect influence
        parts.add(chartSect.interpretation)

        // Eclipse significance
        eclipseBirth?.let { eclipse ->
            if (eclipse.isEclipseBirth) {
                parts.add(eclipse.interpretation)
            }
        }

        // Dominant element
        val dominant = insights.elementBalance.dominant
        parts.add("With $dominant as your dominant element, you naturally express yourself through ${getElementMode(dominant)}.")

        return parts.joinToString(" ")
    }

    private fun getElementMode(element: String): String {
        return when (element) {
            "Fire" -> "passion, inspiration, and visible action"
            "Earth" -> "practical achievement, stability, and tangible results"
            "Air" -> "intellectual exploration, communication, and social connection"
            "Water" -> "emotional depth, intuition, and meaningful relationships"
            else -> "balanced adaptability"
        }
    }
}
