package com.julesmeister.orbitandchill.service.astrocartography

import android.util.Log
import com.julesmeister.orbitandchill.data.*
import kotlin.math.*

/**
 * Best Places Calculator - Energy-based city ranking
 *
 * Energy = Σ(wᵢ × e^(-dᵢ/λ))
 *
 * Where:
 * - wᵢ = energy weight for selected planet-line combination
 * - dᵢ = distance to planetary line in km
 * - λ = decay constant (300km)
 */
object BestPlacesCalculator {

    private const val TAG = "BestPlacesCalc"
    private const val TOP_RESULTS_COUNT = 15
    private const val EARTH_RADIUS_KM = 6371.0
    
    /**
     * Calculate best places based on selected planets only
     * Returns unified energy-based ranking
     */
    fun calculateBestPlaces(
        astroData: AstrocartographyResultExtended,
        selectedPlanets: Set<String>,
        selectedLineTypes: Set<AstroLineType> = AstroLineType.values().toSet(),
        cities: List<WorldCity> = WorldCities.CITIES
    ): BestPlacesResult {
        val startTime = System.currentTimeMillis()
        
        // Filter planetary lines to only selected planets
        val filteredPlanets = astroData.planets.filter { it.planet in selectedPlanets }
        
        // Pre-process planetary lines into searchable structure
        val lineIndex = LineSpatialIndex(
            filteredPlanets,
            astroData.birthLatitude,
            astroData.birthLongitude,
            selectedLineTypes
        )
        
        // Calculate energy for all cities
        val cityEnergies = cities.map { city ->
            calculateCityEnergy(city, lineIndex, selectedPlanets)
        }
        
        // Filter out cities with 0 energy and sort by energy
        val filteredCities = cityEnergies
            .filter { it.energyLevel > 0 }
            .sortedByDescending { it.energyLevel }
        
        // Normalize energy so top result is always 100
        val maxEnergy = filteredCities.firstOrNull()?.energyLevel ?: 1.0
        val normalizedCities = filteredCities.map { cityEnergy ->
            cityEnergy.copy(
                energyLevel = if (maxEnergy > 0) {
                    (cityEnergy.energyLevel / maxEnergy * 100.0).coerceIn(0.0, 100.0)
                } else {
                    0.0
                }
            )
        }
        
        val topCities = normalizedCities.take(TOP_RESULTS_COUNT)
        
        val duration = System.currentTimeMillis() - startTime
        Log.d(TAG, "Calculated energy for ${cities.size} cities with ${selectedPlanets.size} planets in ${duration}ms")
        
        // Debug: Log all city names to verify they're being processed
        Log.d(TAG, "Processing cities: ${cities.take(10).map { it.name }}...")
        Log.d(TAG, "Total cityEnergies calculated: ${cityEnergies.size}")
        
        // Debug: Check if Brazil cities exist in input
        val brazilCitiesInInput = cities.filter { it.country == "Brazil" }
        Log.d(TAG, "Brazil cities in input: ${brazilCitiesInInput.map { it.name }}")
        
        // Debug: Log Brazil and Oslo cities specifically
        val brazilCities = cityEnergies.filter { it.city.country == "Brazil" }.sortedByDescending { it.energyLevel }
        Log.d(TAG, "Found ${brazilCities.size} Brazil cities in cityEnergies")
        brazilCities.forEach { cityEnergy ->
            Log.d(TAG, "BRAZIL: ${cityEnergy.city.name} - Energy: ${cityEnergy.energyLevel.toInt()}, " +
                "Planets: ${cityEnergy.activePlanets.map { it.planet }}, Best: ${cityEnergy.bestLine?.planet} ${cityEnergy.bestLine?.lineType?.name}")
        }
        
        val oslo = cityEnergies.find { it.city.name == "Oslo" }
        Log.d(TAG, "Oslo found: ${oslo != null}")
        oslo?.let {
            Log.d(TAG, "OSLO DEBUG: Energy=${it.energyLevel.toInt()}, " +
                "ActivePlanets=${it.activePlanets.map { p -> "${p.planet} ${p.lineType.name}(${p.distanceKm.toInt()}km)" }}, " +
                "BestLine=${it.bestLine?.planet} ${it.bestLine?.lineType?.name} dist=${it.bestLine?.distanceKm?.toInt()}km, " +
                "Parans=${it.paranCount}")
        }
        
        return BestPlacesResult(
            cities = topCities,
            selectedPlanets = selectedPlanets
        )
    }
    
    /**
     * Calculate energy level for a single city
     */
    private fun calculateCityEnergy(
        city: WorldCity,
        lineIndex: LineSpatialIndex,
        selectedPlanets: Set<String>
    ): CityEnergy {
        val cityLat = city.latitude
        val cityLng = city.longitude
        
        // Distance to birth place
        val distanceToBirth = calculateHaversineDistance(
            cityLat, cityLng,
            lineIndex.birthLat, lineIndex.birthLng
        )
        
        var totalEnergy = 0.0
        var bestLine: BestLineInfo? = null
        var maxContribution = 0.0
        // Track closest line per planet for active planets display
        val planetClosestLine = mutableMapOf<String, Pair<AstroLineType, Double>>()
        
        // Calculate energy from each planetary line
        lineIndex.allLines.forEach { lineInfo ->
            if (lineInfo.planet in selectedPlanets) {
                val distanceKm = lineIndex.getDistanceToLine(cityLat, cityLng, lineInfo)
                val decayFactor = EnergyWeights.exponentialDecay(distanceKm)
                
                if (decayFactor > 0.001) {
                    val weight = EnergyWeights.getEnergyWeight(lineInfo.planet, lineInfo.lineType)
                    val contribution = weight * decayFactor
                    totalEnergy += contribution
                    
                    // Track closest line per planet (for active planets display)
                    val existing = planetClosestLine[lineInfo.planet]
                    if (existing == null || distanceKm < existing.second) {
                        planetClosestLine[lineInfo.planet] = Pair(lineInfo.lineType, distanceKm)
                    }
                    
                    // Track best line
                    if (contribution > maxContribution) {
                        maxContribution = contribution
                        bestLine = BestLineInfo(
                            planet = lineInfo.planet,
                            lineType = lineInfo.lineType,
                            distanceKm = distanceKm,
                            contribution = contribution,
                            interpretation = getLineInterpretation(lineInfo.planet, lineInfo.lineType)
                        )
                    }
                }
            }
        }

        // Scale to 0-100 range
        val scaledEnergy = (totalEnergy * EnergyWeights.ENERGY_SCALE_FACTOR).coerceIn(0.0, 100.0)
        
        // Build active planets list with line type and distance
        val activePlanets = planetClosestLine.map { (planet, lineInfo) ->
            ActivePlanetInfo(
                planet = planet,
                lineType = lineInfo.first,
                distanceKm = lineInfo.second
            )
        }.sortedBy { it.planet }
        
        return CityEnergy(
            city = city,
            energyLevel = scaledEnergy,
            bestLine = bestLine,
            challengingLine = null, // Simplified - no challenging lines in energy model
            paranCount = 0, // Parans no longer included in calculation
            distanceToBirthPlaceKm = distanceToBirth,
            activePlanets = activePlanets
        )
    }
    
    /**
     * Spatial index for efficient line distance calculations
     */
    private class LineSpatialIndex(
        planets: List<PlanetaryAstroData>,
        val birthLat: Double,
        val birthLng: Double,
        private val selectedLineTypes: Set<AstroLineType>
    ) {
        
        val allLines: List<LineInfo> = planets.flatMap { planetData ->
            listOfNotNull(
                planetData.mcLine?.takeIf { AstroLineType.MC in selectedLineTypes }
                    ?.let { LineInfo(planetData.planet, AstroLineType.MC, it) },
                planetData.icLine?.takeIf { AstroLineType.IC in selectedLineTypes }
                    ?.let { LineInfo(planetData.planet, AstroLineType.IC, it) },
                planetData.acLine?.takeIf { AstroLineType.AC in selectedLineTypes }
                    ?.let { LineInfo(planetData.planet, AstroLineType.AC, it) },
                planetData.dcLine?.takeIf { AstroLineType.DC in selectedLineTypes }
                    ?.let { LineInfo(planetData.planet, AstroLineType.DC, it) }
            )
        }
        
        private val lineSegments = allLines.map { lineInfo ->
            LineSegments(lineInfo, segmentCoordinates(lineInfo.line.coordinates))
        }
        
        fun getDistanceToLine(lat: Double, lng: Double, lineInfo: LineInfo): Double {
            val segments = lineSegments.find { it.lineInfo == lineInfo }?.segments
                ?: return Double.MAX_VALUE
            return segments.minOf { segment -> pointToSegmentDistance(lat, lng, segment) }
        }
        
        private fun segmentCoordinates(coords: List<AstroLinePoint>): List<LineSegment> {
            if (coords.size < 2) return emptyList()
            return coords.zipWithNext { p1, p2 -> LineSegment(p1.lat, p1.lng, p2.lat, p2.lng) }
        }
    }
    
    private data class LineInfo(
        val planet: String,
        val lineType: AstroLineType,
        val line: AstroLine
    )
    
    private data class LineSegments(
        val lineInfo: LineInfo,
        val segments: List<LineSegment>
    )
    
    private data class LineSegment(
        val lat1: Double, val lng1: Double,
        val lat2: Double, val lng2: Double
    )
    
    private fun pointToSegmentDistance(
        pointLat: Double, pointLng: Double,
        segment: LineSegment
    ): Double {
        val point = toUnitVector(pointLat, pointLng)
        val start = toUnitVector(segment.lat1, segment.lng1)
        val end = toUnitVector(segment.lat2, segment.lng2)
        val segmentAngle = angleBetween(start, end)

        if (segmentAngle < 1.0e-10) {
            return calculateHaversineDistance(pointLat, pointLng, segment.lat1, segment.lng1)
        }

        val normal = start.cross(end).normalized()
        val projected = point - normal * point.dot(normal)
        val projectedLength = projected.length()
        if (projectedLength < 1.0e-10) {
            return minOf(
                calculateHaversineDistance(pointLat, pointLng, segment.lat1, segment.lng1),
                calculateHaversineDistance(pointLat, pointLng, segment.lat2, segment.lng2)
            )
        }

        val candidates = listOf(projected.normalized(), (projected * -1.0).normalized())
        val onSegment = candidates.filter { candidate ->
            val arcDistance = angleBetween(start, candidate) + angleBetween(candidate, end)
            abs(arcDistance - segmentAngle) < 1.0e-7
        }

        return (onSegment + listOf(start, end))
            .minOf { candidate: UnitVector ->
                EARTH_RADIUS_KM * angleBetween(point, candidate)
            }
    }

    private data class UnitVector(val x: Double, val y: Double, val z: Double) {
        operator fun plus(other: UnitVector) = UnitVector(x + other.x, y + other.y, z + other.z)
        operator fun minus(other: UnitVector) = UnitVector(x - other.x, y - other.y, z - other.z)
        operator fun times(value: Double) = UnitVector(x * value, y * value, z * value)
        fun dot(other: UnitVector): Double = x * other.x + y * other.y + z * other.z
        fun cross(other: UnitVector) = UnitVector(
            y * other.z - z * other.y,
            z * other.x - x * other.z,
            x * other.y - y * other.x
        )
        fun length(): Double = sqrt(dot(this))
        fun normalized(): UnitVector {
            val vectorLength = length()
            return if (vectorLength < 1.0e-10) this else this * (1.0 / vectorLength)
        }
    }

    private fun toUnitVector(lat: Double, lng: Double): UnitVector {
        val latitude = Math.toRadians(lat)
        val longitude = Math.toRadians(lng)
        val cosLatitude = cos(latitude)
        return UnitVector(
            cosLatitude * cos(longitude),
            cosLatitude * sin(longitude),
            sin(latitude)
        )
    }

    private fun angleBetween(first: UnitVector, second: UnitVector): Double {
        return acos(first.dot(second).coerceIn(-1.0, 1.0))
    }
    
    private fun calculateHaversineDistance(
        lat1: Double, lng1: Double,
        lat2: Double, lng2: Double
    ): Double {
        val R = 6371.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLng = Math.toRadians(lng2 - lng1)
        val a = sin(dLat / 2).pow(2) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
                sin(dLng / 2).pow(2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return R * c
    }
    
    private fun getLineInterpretation(planet: String, lineType: AstroLineType): String {
        return when (lineType) {
            AstroLineType.MC -> "Career & Public Life"
            AstroLineType.IC -> "Home & Private Life"
            AstroLineType.AC -> "Identity & Self-Expression"
            AstroLineType.DC -> "Relationships & Partnerships"
        } + " - $planet"
    }
}
