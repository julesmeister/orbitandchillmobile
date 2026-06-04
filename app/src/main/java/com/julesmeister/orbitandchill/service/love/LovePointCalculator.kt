package com.julesmeister.orbitandchill.service.love

import com.julesmeister.orbitandchill.data.NatalChartData

/**
 * Asteroid and Point Analyses - Juno, Eros, Descendant
 */
internal object LovePointCalculator {

    fun analyzeJuno(chartData: NatalChartData): JunoAnalysis {
        // Juno is often approximated or calculated - using Venus as proxy if not available
        val venus = chartData.planets.find { it.name == "Venus" }
        val sign = (venus?.sign ?: "Libra").replaceFirstChar { it.uppercase() }
        val house = venus?.let { LoveCalculatorUtils.getHouseForPlanet(it, chartData) } ?: 7

        return JunoAnalysis(
            junoSign = sign,
            junoHouse = house,
            interpretation = "Your commitment style reflects ${sign} qualities - ${LoveCalculatorUtils.getCommitmentStyleForSign(sign)}",
            soulMateIndicators = LoveCalculatorUtils.getSoulMateIndicatorsForSign(sign),
            commitmentNeeds = LoveCalculatorUtils.getCommitmentNeedsForSign(sign),
            marriagePotential = LoveCalculatorUtils.getMarriagePotentialForSign(sign),
            partnerCharacteristics = LoveCalculatorUtils.getPartnerCharacteristicsForSign(sign)
        )
    }

    fun analyzeEros(chartData: NatalChartData): ErosAnalysis {
        // Eros often calculated - using Mars as proxy if not available
        val mars = chartData.planets.find { it.name == "Mars" }
        val sign = (mars?.sign ?: "Aries").replaceFirstChar { it.uppercase() }
        val house = mars?.let { LoveCalculatorUtils.getHouseForPlanet(it, chartData) } ?: 1

        return ErosAnalysis(
            erosSign = sign,
            erosHouse = house,
            interpretation = "Your passionate nature carries ${sign} energy - ${LoveCalculatorUtils.getEroticNatureForSign(sign)}",
            eroticNature = LoveCalculatorUtils.getEroticNatureForSign(sign),
            turnOns = LoveCalculatorUtils.getTurnOnsForSign(sign),
            seductionStyle = LoveCalculatorUtils.getSeductionStyleForSign(sign),
            passionTriggers = LoveCalculatorUtils.getPassionTriggersForSign(sign)
        )
    }

    fun analyzeDescendant(chartData: NatalChartData): DescendantAnalysis {
        // Descendant is opposite the Ascendant (house 7 cusp)
        val house7 = chartData.houses.find { it.number == 7 }
        val sign = (house7?.sign ?: "Libra").replaceFirstChar { it.uppercase() }
        val element = LoveCalculatorUtils.getElementForSign(sign)
        val ruler = LoveCalculatorUtils.getRulerForSign(sign)

        return DescendantAnalysis(
            sign = sign,
            element = element,
            rulerPlanet = ruler,
            interpretation = "Your Descendant in $sign shows the qualities you seek in partners and project onto others.",
            partnerProjection = LoveCalculatorUtils.getPartnerProjectionForSign(sign),
            relationshipApproach = LoveCalculatorUtils.getRelationshipApproachForSign(sign),
            shadowIntegration = LoveCalculatorUtils.getShadowIntegrationForSign(sign),
            othersFirstImpression = LoveCalculatorUtils.getOthersFirstImpressionForSign(sign)
        )
    }
}
