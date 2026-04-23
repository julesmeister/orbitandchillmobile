package com.julesmeister.orbitandchill.data

/**
 * Major world cities database for astrocartography search
 * Includes ~150 major cities worldwide with coordinates
 */
data class WorldCity(
    val name: String,
    val country: String,
    val region: String,  // Continent/region
    val latitude: Double,
    val longitude: Double,
    val population: Long? = null
)

object WorldCities {

    val CITIES = listOf(
        // North America
        WorldCity("New York", "USA", "North America", 40.7128, -74.0060, 8336000),
        WorldCity("Los Angeles", "USA", "North America", 34.0522, -118.2437, 3980000),
        WorldCity("Chicago", "USA", "North America", 41.8781, -87.6298, 2716000),
        WorldCity("Houston", "USA", "North America", 29.7604, -95.3698, 2328000),
        WorldCity("Phoenix", "USA", "North America", 33.4484, -112.0740, 1690000),
        WorldCity("Philadelphia", "USA", "North America", 39.9526, -75.1652, 1584000),
        WorldCity("San Antonio", "USA", "North America", 29.4241, -98.4936, 1547000),
        WorldCity("San Diego", "USA", "North America", 32.7157, -117.1611, 1423000),
        WorldCity("Dallas", "USA", "North America", 32.7767, -96.7970, 1344000),
        WorldCity("San Jose", "USA", "North America", 37.3382, -121.8863, 1021000),
        WorldCity("Austin", "USA", "North America", 30.2672, -97.7431, 978000),
        WorldCity("Jacksonville", "USA", "North America", 30.3322, -81.6557, 950000),
        WorldCity("Fort Worth", "USA", "North America", 32.7555, -97.3308, 935000),
        WorldCity("Columbus", "USA", "North America", 39.9612, -82.9988, 906000),
        WorldCity("Charlotte", "USA", "North America", 35.2271, -80.8431, 885000),
        WorldCity("San Francisco", "USA", "North America", 37.7749, -122.4194, 875000),
        WorldCity("Indianapolis", "USA", "North America", 39.7684, -86.1581, 864000),
        WorldCity("Seattle", "USA", "North America", 47.6062, -122.3321, 754000),
        WorldCity("Denver", "USA", "North America", 39.7392, -104.9903, 717000),
        WorldCity("Washington", "USA", "North America", 38.9072, -77.0369, 712000),
        WorldCity("Boston", "USA", "North America", 42.3601, -71.0589, 692000),
        WorldCity("El Paso", "USA", "North America", 31.7619, -106.4850, 681000),
        WorldCity("Nashville", "USA", "North America", 36.1627, -86.7816, 678000),
        WorldCity("Detroit", "USA", "North America", 42.3314, -83.0458, 670000),
        WorldCity("Oklahoma City", "USA", "North America", 35.4676, -97.5164, 649000),
        WorldCity("Portland", "USA", "North America", 45.5152, -122.6784, 650000),
        WorldCity("Las Vegas", "USA", "North America", 36.1699, -115.1398, 656000),
        WorldCity("Louisville", "USA", "North America", 38.2527, -85.7585, 617000),
        WorldCity("Baltimore", "USA", "North America", 39.2904, -76.6122, 586000),
        WorldCity("Milwaukee", "USA", "North America", 43.0389, -87.9065, 577000),

        // Canada
        WorldCity("Toronto", "Canada", "North America", 43.6532, -79.3832, 2930000),
        WorldCity("Montreal", "Canada", "North America", 45.5017, -73.5673, 1780000),
        WorldCity("Calgary", "Canada", "North America", 51.0447, -114.0719, 1340000),
        WorldCity("Ottawa", "Canada", "North America", 45.4215, -75.6972, 1010000),
        WorldCity("Edmonton", "Canada", "North America", 53.5461, -113.4938, 1010000),
        WorldCity("Vancouver", "Canada", "North America", 49.2827, -123.1207, 675000),

        // Mexico
        WorldCity("Mexico City", "Mexico", "North America", 19.4326, -99.1332, 9209944),
        WorldCity("Guadalajara", "Mexico", "North America", 20.6597, -103.3496, 1495000),
        WorldCity("Monterrey", "Mexico", "North America", 25.6866, -100.3161, 1135000),

        // Europe
        WorldCity("London", "UK", "Europe", 51.5074, -0.1278, 8982000),
        WorldCity("Paris", "France", "Europe", 48.8566, 2.3522, 2161000),
        WorldCity("Berlin", "Germany", "Europe", 52.5200, 13.4050, 3645000),
        WorldCity("Madrid", "Spain", "Europe", 40.4168, -3.7038, 3223000),
        WorldCity("Rome", "Italy", "Europe", 41.9028, 12.4964, 2873000),
        WorldCity("Vienna", "Austria", "Europe", 48.2082, 16.3738, 1911000),
        WorldCity("Hamburg", "Germany", "Europe", 53.5511, 9.9937, 1845000),
        WorldCity("Barcelona", "Spain", "Europe", 41.3851, 2.1734, 1620000),
        WorldCity("Munich", "Germany", "Europe", 48.1351, 11.5820, 1488000),
        WorldCity("Milan", "Italy", "Europe", 45.4642, 9.1900, 1366000),
        WorldCity("Prague", "Czech Republic", "Europe", 50.0755, 14.4378, 1309000),
        WorldCity("Brussels", "Belgium", "Europe", 50.8503, 4.3517, 1209000),
        WorldCity("Budapest", "Hungary", "Europe", 47.4979, 19.0402, 1752000),
        WorldCity("Warsaw", "Poland", "Europe", 52.2297, 21.0122, 1791000),
        WorldCity("Amsterdam", "Netherlands", "Europe", 52.3676, 4.9041, 872000),
        WorldCity("Stockholm", "Sweden", "Europe", 59.3293, 18.0686, 975000),
        WorldCity("Copenhagen", "Denmark", "Europe", 55.6761, 12.5683, 794000),
        WorldCity("Dublin", "Ireland", "Europe", 53.3498, -6.2603, 553000),
        WorldCity("Athens", "Greece", "Europe", 37.9838, 23.7275, 664000),
        WorldCity("Lisbon", "Portugal", "Europe", 38.7223, -9.1393, 505000),
        WorldCity("Zurich", "Switzerland", "Europe", 47.3769, 8.5417, 434000),
        WorldCity("Oslo", "Norway", "Europe", 59.9139, 10.7522, 693000),
        WorldCity("Helsinki", "Finland", "Europe", 60.1699, 24.9384, 656000),
        WorldCity("Edinburgh", "UK", "Europe", 55.9533, -3.1883, 488000),
        WorldCity("Manchester", "UK", "Europe", 53.4808, -2.2426, 552000),
        WorldCity("Lyon", "France", "Europe", 45.7640, 4.8357, 516000),
        WorldCity("Marseille", "France", "Europe", 43.2965, 5.3698, 861000),
        WorldCity("Frankfurt", "Germany", "Europe", 50.1109, 8.6821, 753000),
        WorldCity("Stuttgart", "Germany", "Europe", 48.7758, 9.1829, 635000),
        WorldCity("Düsseldorf", "Germany", "Europe", 51.2277, 6.7735, 619000),

        // Asia
        WorldCity("Tokyo", "Japan", "Asia", 35.6762, 139.6503, 13960000),
        WorldCity("Delhi", "India", "Asia", 28.6139, 77.2090, 32941000),
        WorldCity("Shanghai", "China", "Asia", 31.2304, 121.4737, 28517000),
        WorldCity("Beijing", "China", "Asia", 39.9042, 116.4074, 21893000),
        WorldCity("Mumbai", "India", "Asia", 19.0760, 72.8777, 21297000),
        WorldCity("São Paulo", "Brazil", "South America", -23.5505, -46.6333, 12333000),
        WorldCity("Istanbul", "Turkey", "Asia/Europe", 41.0082, 28.9784, 15460000),
        WorldCity("Kolkata", "India", "Asia", 22.5726, 88.3639, 14850000),
        WorldCity("Manila", "Philippines", "Asia", 14.5995, 120.9842, 18410000),
        WorldCity("Tianjin", "China", "Asia", 39.0842, 117.2009, 14072000),
        WorldCity("Guangzhou", "China", "Asia", 23.1291, 113.2644, 16096000),
        WorldCity("Shenzhen", "China", "Asia", 22.5431, 114.0579, 12528000),
        WorldCity("Chengdu", "China", "Asia", 30.5728, 104.0668, 11357000),
        WorldCity("Wuhan", "China", "Asia", 30.5928, 114.3055, 11212000),
        WorldCity("Seoul", "South Korea", "Asia", 37.5665, 126.9780, 9776000),
        WorldCity("Jakarta", "Indonesia", "Asia", -6.2088, 106.8456, 10770000),
        WorldCity("Bangkok", "Thailand", "Asia", 13.7563, 100.5018, 10539000),
        WorldCity("Ho Chi Minh City", "Vietnam", "Asia", 10.8231, 106.6297, 9200000),
        WorldCity("Singapore", "Singapore", "Asia", 1.3521, 103.8198, 5850000),
        WorldCity("Hong Kong", "China", "Asia", 22.3193, 114.1694, 7482000),
        WorldCity("Taipei", "Taiwan", "Asia", 25.0330, 121.5654, 2646000),
        WorldCity("Kuala Lumpur", "Malaysia", "Asia", 3.1390, 101.6869, 8104000),
        WorldCity("Mumbai", "India", "Asia", 19.0760, 72.8777, 21297000),
        WorldCity("Bangalore", "India", "Asia", 12.9716, 77.5946, 12326000),
        WorldCity("Chennai", "India", "Asia", 13.0827, 80.2707, 11563000),
        WorldCity("Hyderabad", "India", "Asia", 17.3850, 78.4867, 10534000),
        WorldCity("Pune", "India", "Asia", 18.5204, 73.8567, 7012000),
        WorldCity("Ahmedabad", "India", "Asia", 23.0225, 72.5714, 8622000),
        WorldCity("Surat", "India", "Asia", 21.1702, 72.8311, 6935000),
        WorldCity("Karachi", "Pakistan", "Asia", 24.8607, 67.0011, 16051000),
        WorldCity("Lahore", "Pakistan", "Asia", 31.5204, 74.3587, 13540000),
        WorldCity("Dhaka", "Bangladesh", "Asia", 23.8103, 90.4125, 21005000),
        WorldCity("Riyadh", "Saudi Arabia", "Asia", 24.7136, 46.6753, 7686000),
        WorldCity("Dubai", "UAE", "Asia", 25.2048, 55.2708, 3331000),
        WorldCity("Tel Aviv", "Israel", "Asia", 32.0853, 34.7818, 1397000),
        WorldCity("Tehran", "Iran", "Asia", 35.6892, 51.3890, 8694000),

        // Australia & Oceania
        WorldCity("Sydney", "Australia", "Oceania", -33.8688, 151.2093, 5312000),
        WorldCity("Melbourne", "Australia", "Oceania", -37.8136, 144.9631, 5078000),
        WorldCity("Brisbane", "Australia", "Oceania", -27.4698, 153.0251, 2569000),
        WorldCity("Perth", "Australia", "Oceania", -31.9505, 115.8605, 2192000),
        WorldCity("Adelaide", "Australia", "Oceania", -34.9285, 138.6007, 1352000),
        WorldCity("Auckland", "New Zealand", "Oceania", -36.8485, 174.7633, 1660000),
        WorldCity("Wellington", "New Zealand", "Oceania", -41.2865, 174.7762, 419000),

        // South America
        WorldCity("Buenos Aires", "Argentina", "South America", -34.6037, -58.3816, 15180000),
        WorldCity("Rio de Janeiro", "Brazil", "South America", -22.9068, -43.1729, 6748000),
        WorldCity("Bogotá", "Colombia", "South America", 4.7110, -74.0721, 10783000),
        WorldCity("Lima", "Peru", "South America", -12.0464, -77.0428, 10719000),
        WorldCity("Santiago", "Chile", "South America", -33.4489, -70.6693, 7119000),
        WorldCity("Caracas", "Venezuela", "South America", 10.4806, -66.9036, 2894000),
        WorldCity("Montevideo", "Uruguay", "South America", -34.9011, -56.1645, 1719000),
        WorldCity("Asunción", "Paraguay", "South America", -25.2637, -57.5759, 3254000),

        // Africa
        WorldCity("Cairo", "Egypt", "Africa", 30.0444, 31.2357, 20901000),
        WorldCity("Lagos", "Nigeria", "Africa", 6.5244, 3.3792, 14368000),
        WorldCity("Kinshasa", "DR Congo", "Africa", -4.4419, 15.2663, 14970000),
        WorldCity("Johannesburg", "South Africa", "Africa", -26.2041, 28.0473, 5649000),
        WorldCity("Cape Town", "South Africa", "Africa", -33.9249, 18.4241, 4618000),
        WorldCity("Casablanca", "Morocco", "Africa", 33.5731, -7.5898, 3711000),
        WorldCity("Nairobi", "Kenya", "Africa", -1.2921, 36.8219, 4738000),
        WorldCity("Addis Ababa", "Ethiopia", "Africa", 9.0084, 38.7575, 4709000),
        WorldCity("Algiers", "Algeria", "Africa", 36.7538, 3.0588, 3412000),
        WorldCity("Accra", "Ghana", "Africa", 5.6037, -0.1870, 2571000),
        WorldCity("Dar es Salaam", "Tanzania", "Africa", -6.7924, 39.2083, 6436000),
        WorldCity("Luanda", "Angola", "Africa", -8.8390, 13.2894, 8503000),
        WorldCity("Abidjan", "Ivory Coast", "Africa", 5.3600, -4.0083, 4983000),
        WorldCity("Tunis", "Tunisia", "Africa", 36.8065, 10.1815, 2292000),
        WorldCity("Khartoum", "Sudan", "Africa", 15.5007, 32.5599, 5863000),

        // Russia & CIS
        WorldCity("Moscow", "Russia", "Europe/Asia", 55.7558, 37.6173, 12506000),
        WorldCity("Saint Petersburg", "Russia", "Europe", 59.9311, 30.3609, 5375000),
        WorldCity("Novosibirsk", "Russia", "Asia", 55.0084, 82.9357, 1620000),
        WorldCity("Yekaterinburg", "Russia", "Asia", 56.8389, 60.6057, 1493000),
        WorldCity("Kazan", "Russia", "Europe", 55.8304, 49.0661, 1257000),
        WorldCity("Kyiv", "Ukraine", "Europe", 50.4501, 30.5234, 2967000),
        WorldCity("Minsk", "Belarus", "Europe", 53.9045, 27.5615, 2005000),
        WorldCity("Almaty", "Kazakhstan", "Asia", 43.2220, 76.8512, 2021000),
        WorldCity("Tashkent", "Uzbekistan", "Asia", 41.2995, 69.2401, 2657000),
        WorldCity("Baku", "Azerbaijan", "Asia", 40.4093, 49.8671, 2301000),
        WorldCity("Tbilisi", "Georgia", "Asia", 41.7151, 44.8271, 1072000)
    )

    /**
     * Search cities by name (case-insensitive, partial match)
     */
    fun searchCities(query: String, limit: Int = 10): List<WorldCity> {
        if (query.length < 2) return emptyList()
        
        val normalizedQuery = query.lowercase()
        
        return CITIES
            .filter { city ->
                city.name.lowercase().contains(normalizedQuery) ||
                city.country.lowercase().contains(normalizedQuery) ||
                "${city.name} ${city.country}".lowercase().contains(normalizedQuery)
            }
            .sortedBy { city ->
                // Exact match first, then starts with, then contains
                when {
                    city.name.lowercase() == normalizedQuery -> 0
                    city.name.lowercase().startsWith(normalizedQuery) -> 1
                    else -> 2
                }
            }
            .take(limit)
    }

    /**
     * Get city by exact name match
     */
    fun getCityByName(name: String): WorldCity? {
        return CITIES.find { it.name.equals(name, ignoreCase = true) }
    }

    /**
     * Get all cities in a region
     */
    fun getCitiesByRegion(region: String): List<WorldCity> {
        return CITIES.filter { it.region.contains(region, ignoreCase = true) }
    }

    /**
     * Get major cities (population > 1M)
     */
    fun getMajorCities(): List<WorldCity> {
        return CITIES.filter { (it.population ?: 0) > 1000000 }
            .sortedByDescending { it.population }
    }
}
