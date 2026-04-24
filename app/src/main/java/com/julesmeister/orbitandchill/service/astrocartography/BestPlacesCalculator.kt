package com.julesmeister.orbitandchill.service.astrocartography

import android.util.Log
import com.julesmeister.orbitandchill.data.*
import kotlin.math.*

/**
 * Best Places Calculator - Mathematical optimization for city ranking
 * 
 * Uses calculus-based exponential decay and vectorized weighted scoring:
 * Score = Σ(wᵢ × e^(-dᵢ/λ)) + paran_bonuses
 * 
 * Where:
 * - wᵢ = effective weight for planet-line-category combination
 * - dᵢ = distance to planetary line in km
 * - λ = decay constant (300km)
 * - e = Euler's number (natural exponential base)
 */
object BestPlacesCalculator {
    
    private const val TAG = "BestPlacesCalc"
    
    // Maximum cities to rank per category (for performance)
    private const val MAX_CITIES_TO_RANK = 150
    private const val TOP_RESULTS_COUNT = 5
    
    /**
     * Calculate best places for all categories
     * Optimized to minimize distance calculations through pre-computation
     */
    fun calculateBestPlaces(
        astroData: AstrocartographyResultExtended,
        cities: List<WorldCity> = WorldCities.CITIES
    ): BestPlacesResult {
        val startTime = System.currentTimeMillis()
        
        // Pre-process planetary lines into searchable structure for O(1) distance lookups
        val lineIndex = LineSpatialIndex(astroData.planets)
        
        // Calculate scores for all cities in parallel categories
        val cityScores = cities.map { city ->
            calculateCityScore(city, lineIndex, astroData.parans)
        }
        
        // Sort by each category efficiently (O(n log n))
        val career = cityScores.sortedByDescending { it.categoryScores[PlaceCategory.CAREER] ?: 0.0 }
            .take(TOP_RESULTS_COUNT)
        
        val love = cityScores.sortedByDescending { it.categoryScores[PlaceCategory.LOVE] ?: 0.0 }
            .take(TOP_RESULTS_COUNT)
        
        val home = cityScores.sortedByDescending { it.categoryScores[PlaceCategory.HOME] ?: 0.0 }
            .take(TOP_RESULTS_COUNT)
        
        val growth = cityScores.sortedByDescending { it.categoryScores[PlaceCategory.GROWTH] ?: 0.0 }
            .take(TOP_RESULTS_COUNT)
        
        val overall = cityScores.sortedByDescending { it.overallScore }
            .take(TOP_RESULTS_COUNT)
        
        val duration = System.currentTimeMillis() - startTime
        Log.d(TAG, "Calculated best places for ${cities.size} cities in ${duration}ms")
        
        return BestPlacesResult(
            career = career,
            love = love,
            home = home,
            growth = growth,
            overall = overall
        )
    }
    
    /**
     * Calculate comprehensive score for a single city
     * Uses vectorized scoring across all planetary lines
     */
    private fun calculateCityScore(
        city: WorldCity,
        lineIndex: LineSpatialIndex,
        allParans: List<Paran>
    ): CityScore {
        val cityLat = city.latitude
        val cityLng = city.longitude
        
        // Distance to birth place (km) using haversine formula
        val distanceToBirth = calculateHaversineDistance(
            cityLat, cityLng,
            lineIndex.birthLat, lineIndex.birthLng
        )
        
        // Initialize category scores
        val categoryScores = mutableMapOf<PlaceCategory, Double>()
        PlaceCategory.values().forEach { category ->
            categoryScores[category] = 0.0
        }
        
        // Track best and challenging lines
        var bestLine: BestLineInfo? = null
        var challengingLine: ChallengingLineInfo? = null
        var maxPositiveContribution = 0.0
        var maxNegativeContribution = 0.0
        
        // Calculate scores for each planetary line using pre-computed distances
        lineIndex.allLines.forEach { lineInfo ->
            val distanceKm = lineIndex.getDistanceToLine(cityLat, cityLng, lineInfo)
            
            // Apply exponential decay: e^(-d/λ)
            val decayFactor = ScoringWeights.exponentialDecay(distanceKm)
            
            if (decayFactor > 0.001) { // Only process significant influences
                // Calculate contribution for each category
                PlaceCategory.values().forEach { category ->
                    if (category != PlaceCategory.OVERALL) {
                        val weight = ScoringWeights.getEffectiveWeight(
                            lineInfo.planet, lineInfo.lineType, category
                        )
                        val contribution = weight * decayFactor
                        categoryScores[category] = categoryScores[category]!! + contribution
                        
                        // Track best and challenging lines
                        if (weight > 0 && contribution > maxPositiveContribution) {
                            maxPositiveContribution = contribution
                            bestLine = BestLineInfo(
                                planet = lineInfo.planet,
                                lineType = lineInfo.lineType,
                                distanceKm = distanceKm,
                                contribution = contribution,
                                interpretation = getLineInterpretation(lineInfo.planet, lineInfo.lineType)
                            )
                        }
                        if (weight < 0 && contribution < maxNegativeContribution) {
                            maxNegativeContribution = contribution
                            challengingLine = ChallengingLineInfo(
                                planet = lineInfo.planet,
                                lineType = lineInfo.lineType,
                                distanceKm = distanceKm,
                                warning = getChallengingWarning(lineInfo.planet, lineInfo.lineType)
                            )
                        }
                    }
                }
            }
        }
        
        // Calculate paran bonuses
        val paranProximities = findParansAtCity(cityLat, allParans)
        val paranBonus = paranProximities.sumOf { proximity ->
            val baseBonus = ScoringWeights.PARAN_BONUS[proximity.paran.strength] ?: 0.0
            // Apply distance decay to paran bonus too
            baseBonus * ScoringWeights.exponentialDecay(proximity.distanceKm)
        }
        
        // Add paran bonuses to all categories
        PlaceCategory.values().forEach { category ->
            if (category != PlaceCategory.OVERALL) {
                categoryScores[category] = categoryScores[category]!! + paranBonus
            }
        }
        
        // Calculate overall score as weighted average of categories
        val overallRaw = (
            (categoryScores[PlaceCategory.CAREER] ?: 0.0) * 0.25 +
            (categoryScores[PlaceCategory.LOVE] ?: 0.0) * 0.25 +
            (categoryScores[PlaceCategory.HOME] ?: 0.0) * 0.25 +
            (categoryScores[PlaceCategory.GROWTH] ?: 0.0) * 0.25
        )
        
        // Scale to 0-100 range
        val scaledOverall = (overallRaw * ScoringWeights.SCORE_SCALE_FACTOR).coerceIn(0.0, 100.0)
        val scaledCategories = categoryScores.mapValues { (_, raw) ->
            (raw * ScoringWeights.SCORE_SCALE_FACTOR).coerceIn(0.0, 100.0)
        }
        
        return CityScore(
            city = city,
            overallScore = scaledOverall,
            categoryScores = scaledCategories,
            bestLine = bestLine,
            challengingLine = challengingLine,
            paranCount = paranProximities.size,
            distanceToBirthPlaceKm = distanceToBirth
        )
    }
    
    /**
     * Spatial index for efficient line distance calculations
     * Pre-computes line equations for O(1) distance lookups
     */
    private class LineSpatialIndex(planets: List<PlanetaryAstroData>) {
        val birthLat: Double = planets.firstOrNull()?.let { 
            // Extract birth location from first planet's line coordinates
            it.mcLine?.coordinates?.firstOrNull()?.lat ?: 0.0
        } ?: 0.0
        val birthLng: Double = planets.firstOrNull()?.let {
            it.mcLine?.coordinates?.firstOrNull()?.lng ?: 0.0
        } ?: 0.0
        
        val allLines: List<LineInfo> = planets.flatMap { planetData ->
            listOfNotNull(
                planetData.mcLine?.let { LineInfo(planetData.planet, AstroLineType.MC, it) },
                planetData.icLine?.let { LineInfo(planetData.planet, AstroLineType.IC, it) },
                planetData.acLine?.let { LineInfo(planetData.planet, AstroLineType.AC, it) },
                planetData.dcLine?.let { LineInfo(planetData.planet, AstroLineType.DC, it) }
            )
        }
        
        // Pre-compute line segments for faster distance calculation
        private val lineSegments = allLines.map { lineInfo ->
            LineSegments(lineInfo, segmentCoordinates(lineInfo.line.coordinates))
        }
        
        /**
         * Get minimum distance from point to a specific planetary line
         * Uses optimized point-to-line-segment distance
         */
        fun getDistanceToLine(lat: Double, lng: Double, lineInfo: LineInfo): Double {
            val segments = lineSegments.find { it.lineInfo == lineInfo }?.segments
                ?: return Double.MAX_VALUE
            
            return segments.minOf { segment ->
                pointToSegmentDistance(lat, lng, segment)
            }
        }
        
        /**
         * Convert coordinate list to line segments for efficient distance calc
         */
        private fun segmentCoordinates(coords: List<AstroLinePoint>): List<LineSegment> {
            if (coords.size < 2) return emptyList()
            
            return coords.zipWithNext { p1, p2 ->
                LineSegment(p1.lat, p1.lng, p2.lat, p2.lng)
            }
        }
    }
    
    /**
     * Line information wrapper
     */
    private data class LineInfo(
        val planet: String,
        val lineType: AstroLineType,
        val line: AstroLine
    )
    
    /**
     * Pre-computed line segments
     */
    private data class LineSegments(
        val lineInfo: LineInfo,
        val segments: List<LineSegment>
    )
    
    /**
     * Line segment for distance calculation
     */
    private data class LineSegment(
        val lat1: Double, val lng1: Double,
        val lat2: Double, val lng2: Double
    )
    
    /**
     * Calculate shortest distance from point to line segment
     * Uses vector projection for mathematical precision
     */
    private fun pointToSegmentDistance(
        pointLat: Double, pointLng: Double,
        segment: LineSegment
    ): Double {
        // Convert to Cartesian coordinates (approximate for small distances)
        val x = pointLng
        val y = pointLat
        val x1 = segment.lng1
        val y1 = segment.lat1
        val x2 = segment.lng2
        val y2 = segment.lat2
        
        // Vector from segment start to end
        val dx = x2 - x1
        val dy = y2 - y1
        
        // Handle degenerate segment
        if (dx == 0.0 && dy == 0.0) {
            return approximateKmDistance(pointLat, pointLng, y1, x1)
        }
        
        // Project point onto line (parametric t value)
        val t = ((x - x1) * dx + (y - y1) * dy) / (dx * dx + dy * dy)
        
        // Clamp t to segment bounds [0, 1]
        val clampedT = t.coerceIn(0.0, 1.0)
        
        // Calculate closest point on segment
        val closestX = x1 + clampedT * dx
        val closestY = y1 + clampedT * dy
        
        // Return distance in km
        return approximateKmDistance(pointLat, pointLng, closestY, closestX)
    }
    
    /**
     * Find parans near a given latitude (parans are at specific latitudes)
     */
    private fun findParansAtCity(cityLat: Double, allParans: List<Paran>): List<ParanProximity> {
        return allParans.mapNotNull { paran ->
            // For parans, we primarily care about latitude proximity
            val latDistance = abs(cityLat - paran.latitude)
            val distanceKm = latDistance * 111.0 // Rough km per degree latitude
            
            if (distanceKm <= ScoringWeights.MAX_INFLUENCE_DISTANCE_KM) {
                ParanProximity(
                    paran = paran,
                    distanceKm = distanceKm,
                    distanceMiles = distanceKm * 0.621371,
                    isWithinOrb = distanceKm < 120.0
                )
            } else null
        }.sortedBy { it.distanceKm }
    }
    
    /**
     * Haversine formula for great-circle distance between two points on Earth
     * More accurate than simple approximations for large distances
     */
    private fun calculateHaversineDistance(
        lat1: Double, lng1: Double,
        lat2: Double, lng2: Double
    ): Double {
        val R = 6371.0 // Earth radius in km
        
        val dLat = Math.toRadians(lat2 - lat1)
        val dLng = Math.toRadians(lng2 - lng1)
        
        val a = sin(dLat / 2).pow(2) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
                sin(dLng / 2).pow(2)
        
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        
        return R * c
    }
    
    /**
     * Approximate distance in km (sufficient for nearby point-to-line distance)
     * Uses simple latitude scaling: 1° lat ≈ 111 km, 1° lng ≈ 111 km × cos(lat)
     */
    private fun approximateKmDistance(lat1: Double, lng1: Double, lat2: Double, lng2: Double): Double {
        val latDiffKm = (lat2 - lat1) * 111.0
        val lngDiffKm = (lng2 - lng1) * 111.0 * cos(Math.toRadians((lat1 + lat2) / 2))
        return sqrt(latDiffKm.pow(2) + lngDiffKm.pow(2))
    }
    
    /**
     * Get quick interpretation for best line
     */
    private fun getLineInterpretation(planet: String, lineType: AstroLineType): String {
        return when (lineType) {
            AstroLineType.MC -> "Career & Public Life"
            AstroLineType.IC -> "Home & Private Life"
            AstroLineType.AC -> "Identity & Self-Expression"
            AstroLineType.DC -> "Relationships & Partnerships"
        } + " - $planet"
    }
    
    /**
     * Get warning for challenging line
     */
    private fun getChallengingWarning(planet: String, lineType: AstroLineType): String {
        return when (planet) {
            "Saturn" -> when (lineType) {
                AstroLineType.MC -> "Career challenges require patience"
                AstroLineType.IC -> "Home life may feel restrictive"
                AstroLineType.AC -> "Self-doubt possible, build confidence"
                AstroLineType.DC -> "Relationships may feel heavy"
            }
            "Mars" -> when (lineType) {
                AstroLineType.MC -> "Career conflicts possible, channel energy"
                AstroLineType.IC -> "Active home, manage aggression"
                AstroLineType.AC -> "Assertive energy, avoid impulsiveness"
                AstroLineType.DC -> "Dynamic relationships, watch arguments"
            }
            else -> "${planet} ${lineType} influence - stay mindful"
        }
    }
}
