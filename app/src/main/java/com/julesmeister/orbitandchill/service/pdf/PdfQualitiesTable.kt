package com.julesmeister.orbitandchill.service.pdf

import com.itextpdf.kernel.colors.DeviceRgb
import com.itextpdf.layout.Document
import com.itextpdf.layout.element.Cell
import com.itextpdf.layout.element.Paragraph
import com.itextpdf.layout.element.Table
import com.julesmeister.orbitandchill.data.NatalChartData
import com.julesmeister.orbitandchill.data.PlanetPosition
import com.julesmeister.orbitandchill.service.DignityInterpretationService

/**
 * PDF table generator for planetary qualities
 */
object PdfQualitiesTable {

    private val headerColor = DeviceRgb(66, 66, 66)
    private val planetOrder = listOf("Sun", "Moon", "Ascendant", "Mercury", "Venus", "Mars",
        "Jupiter", "Saturn", "Uranus", "Neptune", "Pluto")

    fun addQualitiesTable(document: Document, chartData: NatalChartData) {
        val planetsWithAscendant = buildPlanetsList(chartData)

        // Main planetary qualities table
        val table = Table(floatArrayOf(2f, 2f, 1.5f, 2f)).useAllAvailableWidth()
        addHeaders(table, listOf("Planet", "Sign", "House", "Dignity"))

        planetsWithAscendant.forEach { planet ->
            val dignity = DignityInterpretationService.getDignity(
                planet.name.lowercase(),
                planet.sign.lowercase()
            )
            table.addCell(cell(if (planet.retrograde) "${planet.name} ℞" else planet.name))
            table.addCell(cell("${planet.sign} ${formatDegree(planet.longitude % 30)}"))
            table.addCell(cell(planet.house.toString()))
            table.addCell(cell(dignity?.toString() ?: "—"))
        }
        document.add(table)

        // Angular points
        document.add(Paragraph("\nAngular Points")
            .setFontSize(12f)
            .setBold()
            .setMarginTop(10f)
            .setMarginBottom(5f))

        val angularTable = Table(floatArrayOf(2f, 3f)).useAllAvailableWidth()
        addHeaders(angularTable, listOf("Point", "Sign & Degree"))

        val ic = (chartData.ascendant + 270) % 360
        val mc = chartData.midheaven
        val dc = (chartData.ascendant + 180) % 360

        listOf("IC" to ic, "MC" to mc, "DC" to dc).forEach { (name, longitude) ->
            angularTable.addCell(cell(name))
            angularTable.addCell(cell("${getZodiacSign(longitude)} ${formatDegree(longitude % 30)}"))
        }
        document.add(angularTable)

        // House cusps
        document.add(Paragraph("\nHouse Cusps")
            .setFontSize(12f)
            .setBold()
            .setMarginTop(10f)
            .setMarginBottom(5f))

        val houseTable = Table(floatArrayOf(1.5f, 3f)).useAllAvailableWidth()
        addHeaders(houseTable, listOf("House", "Sign & Degree"))

        chartData.houses.forEach { house ->
            houseTable.addCell(cell(house.number.toString()))
            houseTable.addCell(cell("${house.sign} ${formatDegree(house.cusp % 30)}"))
        }
        document.add(houseTable)
    }

    private fun buildPlanetsList(chartData: NatalChartData): List<PlanetPosition> {
        val ascendantPlanet = PlanetPosition(
            name = "Ascendant",
            longitude = chartData.ascendant,
            sign = getZodiacSign(chartData.ascendant),
            house = 1,
            retrograde = false
        )

        return buildList {
            chartData.planets.find { it.name.equals("Sun", ignoreCase = true) }?.let { add(it) }
            chartData.planets.find { it.name.equals("Moon", ignoreCase = true) }?.let { add(it) }
            add(ascendantPlanet)
            chartData.planets.filter {
                !it.name.equals("Sun", ignoreCase = true) &&
                !it.name.equals("Moon", ignoreCase = true)
            }.sortedBy { planetOrder.indexOf(it.name.replaceFirstChar { c -> c.uppercase() }) }
                .forEach { add(it) }
        }
    }

    private fun addHeaders(table: Table, headers: List<String>) {
        headers.forEach { header ->
            table.addHeaderCell(Cell().add(Paragraph(header)
                .setFontColor(com.itextpdf.kernel.colors.ColorConstants.WHITE))
                .setBackgroundColor(headerColor)
                .setBold())
        }
    }

    private fun cell(text: String) = Cell().add(Paragraph(text).setFontSize(9f))

    private fun getZodiacSign(longitude: Double): String {
        val signs = listOf("Aries", "Taurus", "Gemini", "Cancer", "Leo", "Virgo",
            "Libra", "Scorpio", "Sagittarius", "Capricorn", "Aquarius", "Pisces")
        return signs[(longitude / 30).toInt() % 12]
    }

    private fun formatDegree(degree: Double): String {
        val deg = degree.toInt()
        val min = ((degree - deg) * 60).toInt()
        return "${deg}°${String.format("%02d", min)}'"
    }
}
