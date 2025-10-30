package com.julesmeister.orbitandchill.service.pdf

import com.itextpdf.kernel.colors.DeviceRgb
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.Cell
import com.itextpdf.layout.element.Paragraph
import com.itextpdf.layout.element.Table
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.service.ChartScoringService

/**
 * PDF table generator for planetary aspects
 */
object PdfAspectsTable {

    private val headerColor = DeviceRgb(66, 66, 66)
    private val celestialPoints = setOf("vertex", "chiron", "partoffortune", "southnode", "northnode", "lilith")

    fun addAspectsTable(document: Document, chartData: NatalChartData) {
        // Filter and score aspects
        val scoredAspects = chartData.aspects
            .filter { !isCelestialPoint(it.planet1) && !isCelestialPoint(it.planet2) }
            .map { ChartScoringService.calculateAspectScore(it) }
            .sortedByDescending { kotlin.math.abs(it.score) }

        val table = Table(floatArrayOf(3f, 2f, 1.5f, 2f)).useAllAvailableWidth()

        // Add headers
        listOf("Planets", "Aspect", "Orb", "Tone").forEach { header ->
            table.addHeaderCell(Cell().add(Paragraph(header)
                .setFontColor(com.itextpdf.kernel.colors.ColorConstants.WHITE))
                .setBackgroundColor(headerColor)
                .setBold())
        }

        // Add rows
        scoredAspects.forEach { scoredAspect ->
            val aspect = scoredAspect.aspect
            table.addCell(cell("${aspect.planet1} — ${aspect.planet2}"))
            table.addCell(cell("${getAspectSymbol(aspect.aspect)} ${aspect.aspect}"))
            table.addCell(cell(String.format("%.1f°", aspect.orb)))
            table.addCell(cell(getAspectTone(aspect.aspect).replaceFirstChar { it.uppercase() }))
        }

        document.add(table)
    }

    private fun isCelestialPoint(planetName: String) =
        celestialPoints.contains(planetName.lowercase())

    private fun cell(text: String) = Cell().add(Paragraph(text).setFontSize(9f))

    private fun getAspectSymbol(aspectType: String) = when (aspectType.lowercase()) {
        "conjunction" -> "☌"
        "opposition" -> "☍"
        "trine" -> "△"
        "square" -> "□"
        "sextile" -> "⚹"
        else -> ""
    }

    private fun getAspectTone(aspectType: String) = when (aspectType.lowercase()) {
        "conjunction" -> "neutral"
        "trine", "sextile" -> "harmonious"
        "square", "opposition" -> "challenging"
        else -> "neutral"
    }
}
