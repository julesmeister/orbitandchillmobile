package com.julesmeister.orbitandchill.data

/**
 * Major world cities database for astrocartography search
 * Includes ~350+ major cities worldwide with coordinates
 */
data class WorldCity(
    val name: String,
    val country: String,
    val region: String,  // Continent/region
    val latitude: Double,
    val longitude: Double,
    val population: Long? = null,
    val timezone: String? = null // IANA timezone identifier
)

object WorldCities {

    val CITIES = listOf(
        // North America
        WorldCity("New York", "USA", "North America", 40.7128, -74.0060, 8336000, "America/New_York"),
        WorldCity("Los Angeles", "USA", "North America", 34.0522, -118.2437, 3980000, "America/Los_Angeles"),
        WorldCity("Chicago", "USA", "North America", 41.8781, -87.6298, 2716000, "America/Chicago"),
        WorldCity("Houston", "USA", "North America", 29.7604, -95.3698, 2328000, "America/Chicago"),
        WorldCity("Phoenix", "USA", "North America", 33.4484, -112.0740, 1690000, "America/Phoenix"),
        WorldCity("Philadelphia", "USA", "North America", 39.9526, -75.1652, 1584000, "America/New_York"),
        WorldCity("San Antonio", "USA", "North America", 29.4241, -98.4936, 1547000, "America/Chicago"),
        WorldCity("San Diego", "USA", "North America", 32.7157, -117.1611, 1423000, "America/Los_Angeles"),
        WorldCity("Dallas", "USA", "North America", 32.7767, -96.7970, 1344000, "America/Chicago"),
        WorldCity("San Jose", "USA", "North America", 37.3382, -121.8863, 1021000, "America/Los_Angeles"),
        WorldCity("Austin", "USA", "North America", 30.2672, -97.7431, 978000, "America/Chicago"),
        WorldCity("Jacksonville", "USA", "North America", 30.3322, -81.6557, 950000, "America/New_York"),
        WorldCity("Fort Worth", "USA", "North America", 32.7555, -97.3308, 935000, "America/Chicago"),
        WorldCity("Columbus", "USA", "North America", 39.9612, -82.9988, 906000, "America/New_York"),
        WorldCity("Charlotte", "USA", "North America", 35.2271, -80.8431, 885000, "America/New_York"),
        WorldCity("San Francisco", "USA", "North America", 37.7749, -122.4194, 875000, "America/Los_Angeles"),
        WorldCity("Oakland", "USA", "North America", 37.8044, -122.2712, 433000, "America/Los_Angeles"),
        WorldCity("Indianapolis", "USA", "North America", 39.7684, -86.1581, 864000, "America/Indiana/Indianapolis"),
        WorldCity("Seattle", "USA", "North America", 47.6062, -122.3321, 754000, "America/Los_Angeles"),
        WorldCity("Denver", "USA", "North America", 39.7392, -104.9903, 717000, "America/Denver"),
        WorldCity("Washington", "USA", "North America", 38.9072, -77.0369, 712000, "America/New_York"),
        WorldCity("Boston", "USA", "North America", 42.3601, -71.0589, 692000, "America/New_York"),
        WorldCity("El Paso", "USA", "North America", 31.7619, -106.4850, 681000, "America/Denver"),
        WorldCity("Nashville", "USA", "North America", 36.1627, -86.7816, 678000, "America/Chicago"),
        WorldCity("Detroit", "USA", "North America", 42.3314, -83.0458, 670000, "America/Detroit"),
        WorldCity("Oklahoma City", "USA", "North America", 35.4676, -97.5164, 649000, "America/Chicago"),
        WorldCity("Portland", "USA", "North America", 45.5152, -122.6784, 650000, "America/Los_Angeles"),
        WorldCity("Las Vegas", "USA", "North America", 36.1699, -115.1398, 656000, "America/Los_Angeles"),
        WorldCity("Louisville", "USA", "North America", 38.2527, -85.7585, 617000, "America/Kentucky/Louisville"),
        WorldCity("Baltimore", "USA", "North America", 39.2904, -76.6122, 586000, "America/New_York"),
        WorldCity("Milwaukee", "USA", "North America", 43.0389, -87.9065, 577000, "America/Chicago"),
        WorldCity("Miami", "USA", "North America", 25.7617, -80.1918, 417650, "America/New_York"),
        WorldCity("Atlanta", "USA", "North America", 33.7490, -84.3880, 447841, "America/New_York"),
        WorldCity("Minneapolis", "USA", "North America", 44.9778, -93.2650, 400070, "America/Chicago"),
        WorldCity("New Orleans", "USA", "North America", 29.9511, -90.0715, 378715, "America/Chicago"),
        WorldCity("Orlando", "USA", "North America", 28.5383, -81.3792, 255483, "America/New_York"),
        WorldCity("Tampa", "USA", "North America", 27.9506, -82.4572, 352957, "America/New_York"),
        WorldCity("Salt Lake City", "USA", "North America", 40.7608, -111.8910, 191180, "America/Denver"),
        WorldCity("Cleveland", "USA", "North America", 41.4993, -81.6944, 390113, "America/New_York"),
        WorldCity("Wichita", "USA", "North America", 37.6889, -97.3361, 386552, "America/Chicago"),
        WorldCity("St. Louis", "USA", "North America", 38.6270, -90.1994, 318416, "America/Chicago"),
        WorldCity("Pittsburgh", "USA", "North America", 40.4406, -79.9959, 305841, "America/New_York"),
        WorldCity("Cincinnati", "USA", "North America", 39.1031, -84.5120, 297517, "America/New_York"),
        WorldCity("Buffalo", "USA", "North America", 42.8864, -78.8784, 258959, "America/New_York"),
        WorldCity("Anchorage", "USA", "North America", 61.2181, -149.9003, 300950, "America/Anchorage"),
        WorldCity("Honolulu", "USA", "North America", 21.3069, -157.8583, 347884, "Pacific/Honolulu"),
        WorldCity("Boise", "USA", "North America", 43.6187, -116.2023, 214237, "America/Boise"),
        WorldCity("Des Moines", "USA", "North America", 41.6005, -93.6091, 207510, "America/Chicago"),

        // Canada
        WorldCity("Toronto", "Canada", "North America", 43.6532, -79.3832, 2930000, "America/Toronto"),
        WorldCity("Montreal", "Canada", "North America", 45.5017, -73.5673, 1780000, "America/Montreal"),
        WorldCity("Calgary", "Canada", "North America", 51.0447, -114.0719, 1340000, "America/Edmonton"),
        WorldCity("Ottawa", "Canada", "North America", 45.4215, -75.6972, 1010000, "America/Toronto"),
        WorldCity("Edmonton", "Canada", "North America", 53.5461, -113.4938, 1010000, "America/Edmonton"),
        WorldCity("Vancouver", "Canada", "North America", 49.2827, -123.1207, 675000, "America/Vancouver"),

        // Mexico
        WorldCity("Mexico City", "Mexico", "North America", 19.4326, -99.1332, 9209944, "America/Mexico_City"),
        WorldCity("Guadalajara", "Mexico", "North America", 20.6597, -103.3496, 1495000, "America/Mexico_City"),
        WorldCity("Monterrey", "Mexico", "North America", 25.6866, -100.3161, 1135000, "America/Monterrey"),
        WorldCity("Guatemala City", "Guatemala", "North America", 14.6349, -90.5069, 2110000, "America/Guatemala"),
        WorldCity("San Salvador", "El Salvador", "North America", 13.6929, -89.2182, 1700000, "America/El_Salvador"),
        WorldCity("Tegucigalpa", "Honduras", "North America", 14.0723, -87.1921, 1157000, "America/Tegucigalpa"),
        WorldCity("Managua", "Nicaragua", "North America", 12.1364, -86.2514, 1042000, "America/Managua"),
        WorldCity("Nassau", "Bahamas", "North America", 25.0443, -77.3504, 274000, "America/Nassau"),
        WorldCity("Kingston", "Jamaica", "North America", 18.0179, -76.8099, 662000, "America/Jamaica"),
        WorldCity("Bridgetown", "Barbados", "North America", 13.1132, -59.5988, 110000, "America/Barbados"),

        // US Territories & Caribbean
        WorldCity("San Juan", "Puerto Rico", "North America", 18.4655, -66.1057, 342000, "America/Puerto_Rico"),
        WorldCity("Ponce", "Puerto Rico", "North America", 18.0111, -66.6141, 155000, "America/Puerto_Rico"),
        WorldCity("Mayagüez", "Puerto Rico", "North America", 18.2008, -67.1396, 89000, "America/Puerto_Rico"),
        WorldCity("Carolina", "Puerto Rico", "North America", 18.3808, -65.9574, 176000, "America/Puerto_Rico"),
        WorldCity("Charlotte Amalie", "US Virgin Islands", "North America", 18.3419, -64.9306, 52000, "America/St_Thomas"),
        WorldCity("Christiansted", "US Virgin Islands", "North America", 17.7466, -64.7032, 25000, "America/St_Thomas"),
        WorldCity("Hagåtña", "Guam", "Oceania", 13.4772, 144.7504, 1051, "Pacific/Guam"),
        WorldCity("Dededo", "Guam", "Oceania", 13.5177, 144.8369, 44943, "Pacific/Guam"),
        WorldCity("Pago Pago", "American Samoa", "Oceania", -14.2757, -170.7020, 11000, "Pacific/Pago_Pago"),
        WorldCity("Saipan", "Northern Mariana Islands", "Oceania", 15.1850, 145.7467, 48000, "Pacific/Saipan"),
        WorldCity("Havana", "Cuba", "North America", 23.1136, -82.3666, 2140000, "America/Havana"),
        WorldCity("Santiago de Cuba", "Cuba", "North America", 20.0247, -75.8219, 431000, "America/Havana"),
        WorldCity("Camagüey", "Cuba", "North America", 21.3808, -77.9169, 321000, "America/Havana"),
        WorldCity("Holguín", "Cuba", "North America", 20.8883, -76.2590, 326000, "America/Havana"),
        WorldCity("Santo Domingo", "Dominican Republic", "North America", 18.4861, -69.9312, 2900000, "America/Santo_Domingo"),
        WorldCity("Santiago de los Caballeros", "Dominican Republic", "North America", 19.4517, -70.6970, 965000, "America/Santo_Domingo"),
        WorldCity("La Romana", "Dominican Republic", "North America", 18.4285, -68.9680, 130000, "America/Santo_Domingo"),
        WorldCity("Port-au-Prince", "Haiti", "North America", 18.5944, -72.3074, 2615000, "America/Port-au-Prince"),
        WorldCity("Cap-Haïtien", "Haiti", "North America", 19.7570, -72.2043, 249000, "America/Port-au-Prince"),
        WorldCity("Belize City", "Belize", "North America", 17.5046, -88.1962, 66000, "America/Belize"),
        WorldCity("Belmopan", "Belize", "North America", 17.2510, -88.7590, 20000, "America/Belize"),
        WorldCity("Georgetown", "Guyana", "South America", 6.8013, -58.1551, 235000, "America/Guyana"),
        WorldCity("Paramaribo", "Suriname", "South America", 5.8520, -55.2038, 240000, "America/Paramaribo"),
        WorldCity("Cayenne", "French Guiana", "South America", 4.9227, -52.3266, 137000, "America/Cayenne"),
        WorldCity("Saint-Pierre", "Saint Pierre and Miquelon", "North America", 46.7772, -56.1824, 6000, "America/Miquelon"),
        WorldCity("Nuuk", "Greenland", "North America", 64.1814, -51.6941, 18900, "America/Nuuk"),
        WorldCity("Willemstad", "Curaçao", "North America", 12.1077, -68.9325, 150000, "America/Curacao"),
        WorldCity("Oranjestad", "Aruba", "North America", 12.5189, -70.0358, 35000, "America/Aruba"),
        WorldCity("George Town", "Cayman Islands", "North America", 19.2866, -81.3742, 35000, "America/Cayman"),
        WorldCity("Hamilton", "Bermuda", "North America", 32.2949, -64.7830, 3500, "Atlantic/Bermuda"),
        WorldCity("Fort-de-France", "Martinique", "North America", 14.6160, -61.0588, 90000, "America/Martinique"),
        WorldCity("Basse-Terre", "Guadeloupe", "North America", 16.0019, -61.7276, 12000, "America/Guadeloupe"),
        WorldCity("Castries", "Saint Lucia", "North America", 14.0101, -60.9875, 22000, "America/St_Lucia"),
        WorldCity("St. George's", "Grenada", "North America", 12.0564, -61.7485, 4000, "America/Grenada"),
        WorldCity("Roseau", "Dominica", "North America", 15.3090, -61.3874, 16800, "America/Dominica"),
        WorldCity("Kingstown", "Saint Vincent and the Grenadines", "North America", 13.1577, -61.2257, 16500, "America/St_Vincent"),
        WorldCity("St. John's", "Antigua and Barbuda", "North America", 17.1185, -61.8450, 22000, "America/Antigua"),
        WorldCity("Basseterre", "Saint Kitts and Nevis", "North America", 17.3026, -62.7177, 14000, "America/St_Kitts"),

        // Europe
        WorldCity("London", "UK", "Europe", 51.5074, -0.1278, 8982000, "Europe/London"),
        WorldCity("Paris", "France", "Europe", 48.8566, 2.3522, 2161000, "Europe/Paris"),
        WorldCity("Berlin", "Germany", "Europe", 52.5200, 13.4050, 3645000, "Europe/Berlin"),
        WorldCity("Hamburg", "Germany", "Europe", 53.5511, 9.9937, 1845000, "Europe/Berlin"),
        WorldCity("Munich", "Germany", "Europe", 48.1351, 11.5820, 1488000, "Europe/Berlin"),
        WorldCity("Frankfurt", "Germany", "Europe", 50.1109, 8.6821, 753000, "Europe/Berlin"),
        WorldCity("Stuttgart", "Germany", "Europe", 48.7758, 9.1829, 635000, "Europe/Berlin"),
        WorldCity("Düsseldorf", "Germany", "Europe", 51.2277, 6.7735, 619000, "Europe/Berlin"),
        WorldCity("Cologne", "Germany", "Europe", 50.9375, 6.9603, 1080000, "Europe/Berlin"),
        WorldCity("Leipzig", "Germany", "Europe", 51.3397, 12.3731, 600000, "Europe/Berlin"),
        WorldCity("Dresden", "Germany", "Europe", 51.0504, 13.7373, 550000, "Europe/Berlin"),
        WorldCity("Nuremberg", "Germany", "Europe", 49.4521, 11.0767, 518000, "Europe/Berlin"),
        WorldCity("Hannover", "Germany", "Europe", 52.3759, 9.7320, 540000, "Europe/Berlin"),
        WorldCity("Bremen", "Germany", "Europe", 53.0793, 8.8017, 570000, "Europe/Berlin"),
        WorldCity("Essen", "Germany", "Europe", 51.4556, 7.0116, 580000, "Europe/Berlin"),
        WorldCity("Dortmund", "Germany", "Europe", 51.5136, 7.4653, 590000, "Europe/Berlin"),
        WorldCity("Madrid", "Spain", "Europe", 40.4168, -3.7038, 3223000, "Europe/Madrid"),
        WorldCity("Barcelona", "Spain", "Europe", 41.3851, 2.1734, 1620000, "Europe/Madrid"),
        WorldCity("Valencia", "Spain", "Europe", 39.4699, -0.3763, 791000, "Europe/Madrid"),
        WorldCity("Seville", "Spain", "Europe", 37.3891, -5.9845, 688000, "Europe/Madrid"),
        WorldCity("Bilbao", "Spain", "Europe", 43.2630, -2.9350, 345000, "Europe/Madrid"),
        WorldCity("Vigo", "Spain", "Europe", 42.2406, -8.7207, 293000, "Europe/Madrid"),
        WorldCity("Zaragoza", "Spain", "Europe", 41.6488, -0.8891, 675000, "Europe/Madrid"),
        WorldCity("Malaga", "Spain", "Europe", 36.7213, -4.4214, 578000, "Europe/Madrid"),
        WorldCity("Murcia", "Spain", "Europe", 37.9922, -1.1307, 452000, "Europe/Madrid"),
        WorldCity("Palma", "Spain", "Europe", 39.5694, 2.6502, 416000, "Europe/Madrid"),
        WorldCity("Tenerife", "Spain", "Europe", 28.2916, -16.6291, 950000, "Atlantic/Canary"),
        WorldCity("Rome", "Italy", "Europe", 41.9028, 12.4964, 2873000, "Europe/Rome"),
        WorldCity("Milan", "Italy", "Europe", 45.4642, 9.1900, 1366000, "Europe/Rome"),
        WorldCity("Naples", "Italy", "Europe", 40.8518, 14.2681, 960000, "Europe/Rome"),
        WorldCity("Turin", "Italy", "Europe", 45.0679, 7.6823, 870000, "Europe/Rome"),
        WorldCity("Palermo", "Italy", "Europe", 38.1157, 13.3615, 670000, "Europe/Rome"),
        WorldCity("Genoa", "Italy", "Europe", 44.4056, 8.9463, 580000, "Europe/Rome"),
        WorldCity("Bologna", "Italy", "Europe", 44.4949, 11.3426, 390000, "Europe/Rome"),
        WorldCity("Florence", "Italy", "Europe", 43.7696, 11.2558, 380000, "Europe/Rome"),
        WorldCity("Venice", "Italy", "Europe", 45.4408, 12.3155, 260000, "Europe/Rome"),
        WorldCity("Verona", "Italy", "Europe", 45.4384, 10.9916, 258000, "Europe/Rome"),
        WorldCity("Vienna", "Austria", "Europe", 48.2082, 16.3738, 1911000, "Europe/Vienna"),
        WorldCity("Graz", "Austria", "Europe", 47.0707, 15.4395, 290000, "Europe/Vienna"),
        WorldCity("Linz", "Austria", "Europe", 48.3064, 14.2858, 205000, "Europe/Vienna"),
        WorldCity("Salzburg", "Austria", "Europe", 47.8095, 13.0550, 155000, "Europe/Vienna"),
        WorldCity("Prague", "Czech Republic", "Europe", 50.0755, 14.4378, 1309000, "Europe/Prague"),
        WorldCity("Brno", "Czech Republic", "Europe", 49.1951, 16.6068, 380000, "Europe/Prague"),
        WorldCity("Ostrava", "Czech Republic", "Europe", 49.8209, 18.2625, 290000, "Europe/Prague"),
        WorldCity("Brussels", "Belgium", "Europe", 50.8503, 4.3517, 1209000, "Europe/Brussels"),
        WorldCity("Antwerp", "Belgium", "Europe", 51.2199, 4.4035, 530000, "Europe/Brussels"),
        WorldCity("Ghent", "Belgium", "Europe", 51.0538, 3.7267, 260000, "Europe/Brussels"),
        WorldCity("Liège", "Belgium", "Europe", 50.6337, 5.5675, 200000, "Europe/Brussels"),
        WorldCity("Budapest", "Hungary", "Europe", 47.4979, 19.0402, 1752000, "Europe/Budapest"),
        WorldCity("Debrecen", "Hungary", "Europe", 47.5316, 21.6269, 203000, "Europe/Budapest"),
        WorldCity("Szeged", "Hungary", "Europe", 46.2530, 20.1483, 162000, "Europe/Budapest"),
        WorldCity("Warsaw", "Poland", "Europe", 52.2297, 21.0122, 1791000, "Europe/Warsaw"),
        WorldCity("Kraków", "Poland", "Europe", 50.0647, 19.9450, 779000, "Europe/Warsaw"),
        WorldCity("Łódź", "Poland", "Europe", 51.7592, 19.4560, 670000, "Europe/Warsaw"),
        WorldCity("Wrocław", "Poland", "Europe", 51.1079, 17.0385, 640000, "Europe/Warsaw"),
        WorldCity("Poznań", "Poland", "Europe", 52.4064, 16.9252, 532000, "Europe/Warsaw"),
        WorldCity("Gdańsk", "Poland", "Europe", 54.3520, 18.6466, 470000, "Europe/Warsaw"),
        WorldCity("Amsterdam", "Netherlands", "Europe", 52.3676, 4.9041, 872000, "Europe/Amsterdam"),
        WorldCity("Rotterdam", "Netherlands", "Europe", 51.9225, 4.4792, 655000, "Europe/Amsterdam"),
        WorldCity("The Hague", "Netherlands", "Europe", 52.0705, 4.3007, 545000, "Europe/Amsterdam"),
        WorldCity("Utrecht", "Netherlands", "Europe", 52.0907, 5.1214, 357000, "Europe/Amsterdam"),
        WorldCity("Eindhoven", "Netherlands", "Europe", 51.4416, 5.4697, 235000, "Europe/Amsterdam"),
        WorldCity("Stockholm", "Sweden", "Europe", 59.3293, 18.0686, 975000, "Europe/Stockholm"),
        WorldCity("Gothenburg", "Sweden", "Europe", 57.7089, 11.9746, 590000, "Europe/Stockholm"),
        WorldCity("Malmö", "Sweden", "Europe", 55.6050, 13.0038, 350000, "Europe/Stockholm"),
        WorldCity("Uppsala", "Sweden", "Europe", 59.8586, 17.6389, 177000, "Europe/Stockholm"),
        WorldCity("Copenhagen", "Denmark", "Europe", 55.6761, 12.5683, 794000, "Europe/Copenhagen"),
        WorldCity("Aarhus", "Denmark", "Europe", 56.1629, 10.2039, 280000, "Europe/Copenhagen"),
        WorldCity("Odense", "Denmark", "Europe", 55.3959, 10.3883, 180000, "Europe/Copenhagen"),
        WorldCity("Dublin", "Ireland", "Europe", 53.3498, -6.2603, 553000, "Europe/Dublin"),
        WorldCity("Cork", "Ireland", "Europe", 51.8969, -8.4863, 210000, "Europe/Dublin"),
        WorldCity("Limerick", "Ireland", "Europe", 52.6638, -8.6267, 100000, "Europe/Dublin"),
        WorldCity("Athens", "Greece", "Europe", 37.9838, 23.7275, 664000, "Europe/Athens"),
        WorldCity("Thessaloniki", "Greece", "Europe", 40.6401, 22.9449, 315000, "Europe/Athens"),
        WorldCity("Patras", "Greece", "Europe", 38.2466, 21.7349, 170000, "Europe/Athens"),
        WorldCity("Lisbon", "Portugal", "Europe", 38.7223, -9.1393, 505000, "Europe/Lisbon"),
        WorldCity("Porto", "Portugal", "Europe", 41.1579, -8.6291, 240000, "Europe/Lisbon"),
        WorldCity("Braga", "Portugal", "Europe", 41.5454, -8.4265, 180000, "Europe/Lisbon"),
        WorldCity("Zurich", "Switzerland", "Europe", 47.3769, 8.5417, 434000, "Europe/Zurich"),
        WorldCity("Geneva", "Switzerland", "Europe", 46.2044, 6.1432, 201000, "Europe/Zurich"),
        WorldCity("Basel", "Switzerland", "Europe", 47.5596, 7.5886, 175000, "Europe/Zurich"),
        WorldCity("Lausanne", "Switzerland", "Europe", 46.5197, 6.6323, 140000, "Europe/Zurich"),
        WorldCity("Oslo", "Norway", "Europe", 59.9139, 10.7522, 693000, "Europe/Oslo"),
        WorldCity("Bergen", "Norway", "Europe", 60.3913, 5.3221, 280000, "Europe/Oslo"),
        WorldCity("Trondheim", "Norway", "Europe", 63.4305, 10.3951, 200000, "Europe/Oslo"),
        WorldCity("Stavanger", "Norway", "Europe", 58.9700, 5.7331, 140000, "Europe/Oslo"),
        WorldCity("Helsinki", "Finland", "Europe", 60.1699, 24.9384, 656000, "Europe/Helsinki"),
        WorldCity("Espoo", "Finland", "Europe", 60.2055, 24.6556, 290000, "Europe/Helsinki"),
        WorldCity("Tampere", "Finland", "Europe", 61.4978, 23.7610, 240000, "Europe/Helsinki"),
        WorldCity("Turku", "Finland", "Europe", 60.4515, 22.2666, 195000, "Europe/Helsinki"),
        WorldCity("Edinburgh", "UK", "Europe", 55.9533, -3.1883, 488000, "Europe/London"),
        WorldCity("Manchester", "UK", "Europe", 53.4808, -2.2426, 552000, "Europe/London"),
        WorldCity("Birmingham", "UK", "Europe", 52.4862, -1.8904, 1140000, "Europe/London"),
        WorldCity("Glasgow", "UK", "Europe", 55.8642, -4.2518, 620000, "Europe/London"),
        WorldCity("Liverpool", "UK", "Europe", 53.4084, -2.9916, 500000, "Europe/London"),
        WorldCity("Leeds", "UK", "Europe", 53.8008, -1.5491, 490000, "Europe/London"),
        WorldCity("Sheffield", "UK", "Europe", 53.3811, -1.4701, 580000, "Europe/London"),
        WorldCity("Bristol", "UK", "Europe", 51.4545, -2.5879, 470000, "Europe/London"),
        WorldCity("Newcastle", "UK", "Europe", 54.9783, -1.6178, 300000, "Europe/London"),
        WorldCity("Belfast", "UK", "Europe", 54.5973, -5.9301, 350000, "Europe/London"),
        WorldCity("Cardiff", "UK", "Europe", 51.4816, -3.1791, 360000, "Europe/London"),
        WorldCity("Lyon", "France", "Europe", 45.7640, 4.8357, 516000, "Europe/Paris"),
        WorldCity("Marseille", "France", "Europe", 43.2965, 5.3698, 861000, "Europe/Paris"),
        WorldCity("Toulouse", "France", "Europe", 43.6047, 1.4442, 480000, "Europe/Paris"),
        WorldCity("Nice", "France", "Europe", 43.7102, 7.2620, 340000, "Europe/Paris"),
        WorldCity("Nantes", "France", "Europe", 47.2184, -1.5536, 310000, "Europe/Paris"),
        WorldCity("Strasbourg", "France", "Europe", 48.5734, 7.7521, 280000, "Europe/Paris"),
        WorldCity("Montpellier", "France", "Europe", 43.6108, 3.8772, 285000, "Europe/Paris"),
        WorldCity("Bordeaux", "France", "Europe", 44.8378, -0.5792, 250000, "Europe/Paris"),
        WorldCity("Lille", "France", "Europe", 50.6292, 3.0573, 235000, "Europe/Paris"),
        WorldCity("Rennes", "France", "Europe", 48.1173, -1.6778, 220000, "Europe/Paris"),
        WorldCity("Reims", "France", "Europe", 49.2583, 4.0347, 180000, "Europe/Paris"),
        WorldCity("Bucharest", "Romania", "Europe", 44.4268, 26.1025, 1709458, "Europe/Bucharest"),
        WorldCity("Sofia", "Bulgaria", "Europe", 42.6977, 23.3219, 1236000, "Europe/Sofia"),
        WorldCity("Belgrade", "Serbia", "Europe", 44.7866, 20.4489, 1166000, "Europe/Belgrade"),
        WorldCity("Zagreb", "Croatia", "Europe", 45.8150, 15.9819, 806000, "Europe/Zagreb"),
        WorldCity("Bratislava", "Slovakia", "Europe", 48.1486, 17.1077, 424000, "Europe/Bratislava"),
        WorldCity("Tallinn", "Estonia", "Europe", 59.4370, 24.7535, 426000, "Europe/Tallinn"),
        WorldCity("Riga", "Latvia", "Europe", 56.9496, 24.1052, 632000, "Europe/Riga"),
        WorldCity("Vilnius", "Lithuania", "Europe", 54.6872, 25.2797, 544000, "Europe/Vilnius"),
        WorldCity("Ljubljana", "Slovenia", "Europe", 46.0569, 14.5058, 279000, "Europe/Ljubljana"),
        WorldCity("Skopje", "North Macedonia", "Europe", 41.9973, 21.4280, 544000, "Europe/Skopje"),
        WorldCity("Tirana", "Albania", "Europe", 41.3275, 19.8187, 418000, "Europe/Tirane"),
        WorldCity("Reykjavik", "Iceland", "Europe", 64.1265, -21.8174, 122000, "Atlantic/Reykjavik"),

        // Asia
        WorldCity("Tokyo", "Japan", "Asia", 35.6762, 139.6503, 13960000, "Asia/Tokyo"),
        WorldCity("Delhi", "India", "Asia", 28.6139, 77.2090, 32941000, "Asia/Kolkata"),
        WorldCity("Shanghai", "China", "Asia", 31.2304, 121.4737, 28517000, "Asia/Shanghai"),
        WorldCity("Beijing", "China", "Asia", 39.9042, 116.4074, 21893000, "Asia/Shanghai"),
        WorldCity("Mumbai", "India", "Asia", 19.0760, 72.8777, 21297000, "Asia/Kolkata"),
        WorldCity("Istanbul", "Turkey", "Asia/Europe", 41.0082, 28.9784, 15460000, "Europe/Istanbul"),
        WorldCity("Kolkata", "India", "Asia", 22.5726, 88.3639, 14850000, "Asia/Kolkata"),
        WorldCity("Manila", "Philippines", "Asia", 14.5995, 120.9842, 18410000, "Asia/Manila"),
        WorldCity("Tianjin", "China", "Asia", 39.0842, 117.2009, 14072000, "Asia/Shanghai"),
        WorldCity("Guangzhou", "China", "Asia", 23.1291, 113.2644, 16096000, "Asia/Shanghai"),
        WorldCity("Shenzhen", "China", "Asia", 22.5431, 114.0579, 12528000, "Asia/Shanghai"),
        WorldCity("Chengdu", "China", "Asia", 30.5728, 104.0668, 11357000, "Asia/Shanghai"),
        WorldCity("Wuhan", "China", "Asia", 30.5928, 114.3055, 11212000, "Asia/Shanghai"),
        WorldCity("Seoul", "South Korea", "Asia", 37.5665, 126.9780, 9776000, "Asia/Seoul"),
        WorldCity("Jakarta", "Indonesia", "Asia", -6.2088, 106.8456, 10770000, "Asia/Jakarta"),
        WorldCity("Bangkok", "Thailand", "Asia", 13.7563, 100.5018, 10539000, "Asia/Bangkok"),
        WorldCity("Ho Chi Minh City", "Vietnam", "Asia", 10.8231, 106.6297, 9200000, "Asia/Ho_Chi_Minh"),
        WorldCity("Singapore", "Singapore", "Asia", 1.3521, 103.8198, 5850000, "Asia/Singapore"),
        WorldCity("Hong Kong", "China", "Asia", 22.3193, 114.1694, 7482000, "Asia/Hong_Kong"),
        WorldCity("Taipei", "Taiwan", "Asia", 25.0330, 121.5654, 2646000, "Asia/Taipei"),
        WorldCity("Kuala Lumpur", "Malaysia", "Asia", 3.1390, 101.6869, 8104000, "Asia/Kuala_Lumpur"),
        WorldCity("Bangalore", "India", "Asia", 12.9716, 77.5946, 12326000, "Asia/Kolkata"),
        WorldCity("Chennai", "India", "Asia", 13.0827, 80.2707, 11563000, "Asia/Kolkata"),
        WorldCity("Hyderabad", "India", "Asia", 17.3850, 78.4867, 10534000, "Asia/Kolkata"),
        WorldCity("Pune", "India", "Asia", 18.5204, 73.8567, 7012000, "Asia/Kolkata"),
        WorldCity("Ahmedabad", "India", "Asia", 23.0225, 72.5714, 8622000, "Asia/Kolkata"),
        WorldCity("Surat", "India", "Asia", 21.1702, 72.8311, 6935000, "Asia/Kolkata"),
        WorldCity("Karachi", "Pakistan", "Asia", 24.8607, 67.0011, 16051000, "Asia/Karachi"),
        WorldCity("Lahore", "Pakistan", "Asia", 31.5204, 74.3587, 13540000, "Asia/Karachi"),
        WorldCity("Dhaka", "Bangladesh", "Asia", 23.8103, 90.4125, 21005000, "Asia/Dhaka"),
        WorldCity("Riyadh", "Saudi Arabia", "Asia", 24.7136, 46.6753, 7686000, "Asia/Riyadh"),
        WorldCity("Dubai", "UAE", "Asia", 25.2048, 55.2708, 3331000, "Asia/Dubai"),
        WorldCity("Tel Aviv", "Israel", "Asia", 32.0853, 34.7818, 1397000, "Asia/Jerusalem"),
        WorldCity("Tehran", "Iran", "Asia", 35.6892, 51.3890, 8694000, "Asia/Tehran"),
        WorldCity("Surabaya", "Indonesia", "Asia", -7.2575, 112.7521, 2874000, "Asia/Jakarta"),
        WorldCity("Bandung", "Indonesia", "Asia", -6.9175, 107.6191, 2394000, "Asia/Jakarta"),
        WorldCity("Medan", "Indonesia", "Asia", 3.5952, 98.6722, 2435000, "Asia/Jakarta"),
        WorldCity("Palembang", "Indonesia", "Asia", -2.9909, 104.7567, 1668000, "Asia/Jakarta"),
        WorldCity("Makassar", "Indonesia", "Asia", -5.1476, 119.4327, 1423000, "Asia/Makassar"),
        WorldCity("Cebu City", "Philippines", "Asia", 10.3157, 123.8854, 964000, "Asia/Manila"),
        WorldCity("Davao City", "Philippines", "Asia", 7.1907, 125.4553, 1776000, "Asia/Manila"),
        WorldCity("Quezon City", "Philippines", "Asia", 14.6760, 121.0437, 2960000, "Asia/Manila"),
        WorldCity("Hanoi", "Vietnam", "Asia", 21.0285, 105.8542, 8053000, "Asia/Ho_Chi_Minh"),
        WorldCity("Da Nang", "Vietnam", "Asia", 16.0544, 108.2022, 1134000, "Asia/Ho_Chi_Minh"),
        WorldCity("Abu Dhabi", "UAE", "Asia", 24.4539, 54.3773, 1483000, "Asia/Dubai"),
        WorldCity("Doha", "Qatar", "Asia", 25.2854, 51.5310, 956000, "Asia/Qatar"),
        WorldCity("Kuwait City", "Kuwait", "Asia", 29.3759, 47.9774, 2989000, "Asia/Kuwait"),
        WorldCity("Muscat", "Oman", "Asia", 23.5859, 58.4059, 1421000, "Asia/Muscat"),
        WorldCity("Amman", "Jordan", "Asia", 31.9454, 35.9284, 4007000, "Asia/Amman"),
        WorldCity("Beirut", "Lebanon", "Asia", 33.8938, 35.5018, 2200000, "Asia/Beirut"),
        WorldCity("Jeddah", "Saudi Arabia", "Asia", 21.5433, 39.1728, 3430000, "Asia/Riyadh"),
        WorldCity("Mecca", "Saudi Arabia", "Asia", 21.3891, 39.8579, 1534000, "Asia/Riyadh"),
        WorldCity("Medina", "Saudi Arabia", "Asia", 24.5247, 39.5692, 1180000, "Asia/Riyadh"),
        WorldCity("Manama", "Bahrain", "Asia", 26.2285, 50.5860, 635000, "Asia/Bahrain"),
        WorldCity("Jaipur", "India", "Asia", 26.9124, 75.7873, 3046000, "Asia/Kolkata"),
        WorldCity("Chongqing", "China", "Asia", 29.5628, 106.5528, 15872000, "Asia/Shanghai"),

        // Australia & Oceania
        WorldCity("Sydney", "Australia", "Oceania", -33.8688, 151.2093, 5312000, "Australia/Sydney"),
        WorldCity("Melbourne", "Australia", "Oceania", -37.8136, 144.9631, 5078000, "Australia/Melbourne"),
        WorldCity("Brisbane", "Australia", "Oceania", -27.4698, 153.0251, 2569000, "Australia/Brisbane"),
        WorldCity("Perth", "Australia", "Oceania", -31.9505, 115.8605, 2192000, "Australia/Perth"),
        WorldCity("Adelaide", "Australia", "Oceania", -34.9285, 138.6007, 1352000, "Australia/Adelaide"),
        WorldCity("Auckland", "New Zealand", "Oceania", -36.8485, 174.7633, 1660000, "Pacific/Auckland"),
        WorldCity("Wellington", "New Zealand", "Oceania", -41.2865, 174.7762, 419000, "Pacific/Auckland"),
        WorldCity("Christchurch", "New Zealand", "Oceania", -43.5321, 172.6362, 383000, "Pacific/Auckland"),
        WorldCity("Canberra", "Australia", "Oceania", -35.2809, 149.1300, 395000, "Australia/Sydney"),
        WorldCity("Gold Coast", "Australia", "Oceania", -28.0167, 153.4000, 540000, "Australia/Brisbane"),
        WorldCity("Hobart", "Australia", "Oceania", -42.8821, 147.3272, 222000, "Australia/Hobart"),
        WorldCity("Darwin", "Australia", "Oceania", -12.4634, 130.8456, 132000, "Australia/Darwin"),

        // South America
        WorldCity("Buenos Aires", "Argentina", "South America", -34.6037, -58.3816, 15180000, "America/Argentina/Buenos_Aires"),
        WorldCity("Rio de Janeiro", "Brazil", "South America", -22.9068, -43.1729, 6748000, "America/Sao_Paulo"),
        WorldCity("São Paulo", "Brazil", "South America", -23.5505, -46.6333, 12333000, "America/Sao_Paulo"),
        WorldCity("Brasília", "Brazil", "South America", -15.7975, -47.8919, 3015000, "America/Sao_Paulo"),
        WorldCity("Salvador", "Brazil", "South America", -12.9714, -38.5014, 2887000, "America/Bahia"),
        WorldCity("Fortaleza", "Brazil", "South America", -3.7172, -38.5433, 2687000, "America/Fortaleza"),
        WorldCity("Belo Horizonte", "Brazil", "South America", -19.9167, -43.9345, 2521000, "America/Sao_Paulo"),
        WorldCity("Curitiba", "Brazil", "South America", -25.4284, -49.2733, 1963000, "America/Sao_Paulo"),
        WorldCity("Manaus", "Brazil", "South America", -3.1190, -60.0217, 2219000, "America/Manaus"),
        WorldCity("Recife", "Brazil", "South America", -8.0476, -34.8770, 1653000, "America/Recife"),
        WorldCity("Porto Alegre", "Brazil", "South America", -30.0346, -51.2177, 1483000, "America/Sao_Paulo"),
        WorldCity("Bogotá", "Colombia", "South America", 4.7110, -74.0721, 10783000, "America/Bogota"),
        WorldCity("Medellín", "Colombia", "South America", 6.2576, -75.5659, 2529000, "America/Bogota"),
        WorldCity("Cali", "Colombia", "South America", 3.4516, -76.5320, 2547000, "America/Bogota"),
        WorldCity("Lima", "Peru", "South America", -12.0464, -77.0428, 10719000, "America/Lima"),
        WorldCity("Arequipa", "Peru", "South America", -16.4090, -71.5375, 1008000, "America/Lima"),
        WorldCity("Santiago", "Chile", "South America", -33.4489, -70.6693, 7119000, "America/Santiago"),
        WorldCity("Valparaíso", "Chile", "South America", -33.0458, -71.6197, 295000, "America/Santiago"),
        WorldCity("Caracas", "Venezuela", "South America", 10.4806, -66.9036, 2894000, "America/Caracas"),
        WorldCity("Maracaibo", "Venezuela", "South America", 10.6354, -71.6434, 2100000, "America/Caracas"),
        WorldCity("Montevideo", "Uruguay", "South America", -34.9011, -56.1645, 1719000, "America/Montevideo"),
        WorldCity("Asunción", "Paraguay", "South America", -25.2637, -57.5759, 3254000, "America/Asuncion"),
        WorldCity("Córdoba", "Argentina", "South America", -31.4201, -64.1888, 1430000, "America/Argentina/Cordoba"),
        WorldCity("Rosario", "Argentina", "South America", -32.9468, -60.6393, 1359000, "America/Argentina/Cordoba"),
        WorldCity("Mendoza", "Argentina", "South America", -32.8908, -68.8458, 1150000, "America/Argentina/Mendoza"),
        WorldCity("La Paz", "Bolivia", "South America", -16.4897, -68.1193, 890000, "America/La_Paz"),
        WorldCity("Quito", "Ecuador", "South America", -0.1807, -78.4678, 2800000, "America/Guayaquil"),
        WorldCity("Guayaquil", "Ecuador", "South America", -2.1700, -79.9217, 2700000, "America/Guayaquil"),
        WorldCity("San José", "Costa Rica", "North America", 9.9281, -84.0907, 345000, "America/Costa_Rica"),
        WorldCity("Panama City", "Panama", "North America", 8.9824, -79.5199, 1400000, "America/Panama"),
        WorldCity("Port of Spain", "Trinidad and Tobago", "South America", 10.6549, -61.5019, 300000, "America/Port_of_Spain"),

        // Africa
        WorldCity("Cairo", "Egypt", "Africa", 30.0444, 31.2357, 20901000, "Africa/Cairo"),
        WorldCity("Lagos", "Nigeria", "Africa", 6.5244, 3.3792, 14368000, "Africa/Lagos"),
        WorldCity("Kinshasa", "DR Congo", "Africa", -4.4419, 15.2663, 14970000, "Africa/Kinshasa"),
        WorldCity("Johannesburg", "South Africa", "Africa", -26.2041, 28.0473, 5649000, "Africa/Johannesburg"),
        WorldCity("Cape Town", "South Africa", "Africa", -33.9249, 18.4241, 4618000, "Africa/Johannesburg"),
        WorldCity("Casablanca", "Morocco", "Africa", 33.5731, -7.5898, 3711000, "Africa/Casablanca"),
        WorldCity("Nairobi", "Kenya", "Africa", -1.2921, 36.8219, 4738000, "Africa/Nairobi"),
        WorldCity("Addis Ababa", "Ethiopia", "Africa", 9.0084, 38.7575, 4709000, "Africa/Addis_Ababa"),
        WorldCity("Algiers", "Algeria", "Africa", 36.7538, 3.0588, 3412000, "Africa/Algiers"),
        WorldCity("Accra", "Ghana", "Africa", 5.6037, -0.1870, 2571000, "Africa/Accra"),
        WorldCity("Dar es Salaam", "Tanzania", "Africa", -6.7924, 39.2083, 6436000, "Africa/Dar_es_Salaam"),
        WorldCity("Luanda", "Angola", "Africa", -8.8390, 13.2894, 8503000, "Africa/Luanda"),
        WorldCity("Abidjan", "Ivory Coast", "Africa", 5.3600, -4.0083, 4983000, "Africa/Abidjan"),
        WorldCity("Tunis", "Tunisia", "Africa", 36.8065, 10.1815, 2292000, "Africa/Tunis"),
        WorldCity("Khartoum", "Sudan", "Africa", 15.5007, 32.5599, 5863000, "Africa/Khartoum"),
        WorldCity("Abuja", "Nigeria", "Africa", 9.0765, 7.3986, 1400000, "Africa/Lagos"),
        WorldCity("Kano", "Nigeria", "Africa", 12.0022, 8.5919, 4000000, "Africa/Lagos"),
        WorldCity("Ibadan", "Nigeria", "Africa", 7.3775, 3.9470, 3500000, "Africa/Lagos"),
        WorldCity("Dakar", "Senegal", "Africa", 14.7167, -17.4677, 1150000, "Africa/Dakar"),
        WorldCity("Rabat", "Morocco", "Africa", 34.0209, -6.8416, 1900000, "Africa/Casablanca"),
        WorldCity("Marrakech", "Morocco", "Africa", 31.6295, -7.9811, 950000, "Africa/Casablanca"),
        WorldCity("Durban", "South Africa", "Africa", -29.8587, 31.0218, 3440000, "Africa/Johannesburg"),
        WorldCity("Pretoria", "South Africa", "Africa", -25.7479, 28.2293, 2900000, "Africa/Johannesburg"),
        WorldCity("Kampala", "Uganda", "Africa", 0.3476, 32.5825, 1700000, "Africa/Kampala"),
        WorldCity("Harare", "Zimbabwe", "Africa", -17.8292, 31.0522, 1600000, "Africa/Harare"),
        WorldCity("Lusaka", "Zambia", "Africa", -15.4167, 28.2871, 2900000, "Africa/Lusaka"),
        WorldCity("Maputo", "Mozambique", "Africa", -25.9692, 32.5732, 1300000, "Africa/Maputo"),
        WorldCity("Bamako", "Mali", "Africa", 12.6392, -8.0029, 2500000, "Africa/Bamako"),
        WorldCity("Ouagadougou", "Burkina Faso", "Africa", 12.2383, -1.5616, 2700000, "Africa/Ouagadougou"),
        WorldCity("Yaoundé", "Cameroon", "Africa", 3.8480, 11.5021, 2800000, "Africa/Douala"),
        WorldCity("Douala", "Cameroon", "Africa", 4.0483, 9.7043, 3300000, "Africa/Douala"),
        WorldCity("Conakry", "Guinea", "Africa", 9.6412, -13.5784, 2100000, "Africa/Conakry"),
        WorldCity("Freetown", "Sierra Leone", "Africa", 8.4606, -13.2317, 1300000, "Africa/Freetown"),
        WorldCity("Monrovia", "Liberia", "Africa", 6.3153, -10.8074, 1500000, "Africa/Monrovia"),
        WorldCity("Abidjan", "Ivory Coast", "Africa", 5.3600, -4.0083, 4983000, "Africa/Abidjan"),
        WorldCity("Kumasi", "Ghana", "Africa", 6.6885, -1.6244, 3000000, "Africa/Accra"),
        WorldCity("Mombasa", "Kenya", "Africa", -4.0435, 39.6682, 1200000, "Africa/Nairobi"),
        WorldCity("Zanzibar City", "Tanzania", "Africa", -6.1659, 39.2026, 250000, "Africa/Dar_es_Salaam"),
        WorldCity("Alexandria", "Egypt", "Africa", 31.2001, 29.9187, 5200000, "Africa/Cairo"),
        WorldCity("Giza", "Egypt", "Africa", 30.0131, 31.2089, 8800000, "Africa/Cairo"),
        WorldCity("Port Harcourt", "Nigeria", "Africa", 4.8156, 7.0498, 1865000, "Africa/Lagos"),
        WorldCity("Omdurman", "Sudan", "Africa", 15.6500, 32.4833, 2395000, "Africa/Khartoum"),
        WorldCity("Port Elizabeth", "South Africa", "Africa", -33.9608, 25.6022, 1100000, "Africa/Johannesburg"),
        WorldCity("Windhoek", "Namibia", "Africa", -22.5609, 17.0658, 322000, "Africa/Windhoek"),
        WorldCity("Gaborone", "Botswana", "Africa", -24.6285, 25.9231, 231000, "Africa/Gaborone"),

        // Russia & CIS
        WorldCity("Moscow", "Russia", "Europe/Asia", 55.7558, 37.6173, 12506000, "Europe/Moscow"),
        WorldCity("Saint Petersburg", "Russia", "Europe", 59.9311, 30.3609, 5375000, "Europe/Moscow"),
        WorldCity("Novosibirsk", "Russia", "Asia", 55.0084, 82.9357, 1620000, "Asia/Novosibirsk"),
        WorldCity("Yekaterinburg", "Russia", "Asia", 56.8389, 60.6057, 1493000, "Asia/Yekaterinburg"),
        WorldCity("Kazan", "Russia", "Europe", 55.8304, 49.0661, 1257000, "Europe/Moscow"),
        WorldCity("Kyiv", "Ukraine", "Europe", 50.4501, 30.5234, 2967000, "Europe/Kyiv"),
        WorldCity("Minsk", "Belarus", "Europe", 53.9045, 27.5615, 2005000, "Europe/Minsk"),
        WorldCity("Almaty", "Kazakhstan", "Asia", 43.2220, 76.8512, 2021000, "Asia/Almaty"),
        WorldCity("Tashkent", "Uzbekistan", "Asia", 41.2995, 69.2401, 2657000, "Asia/Tashkent"),
        WorldCity("Baku", "Azerbaijan", "Asia", 40.4093, 49.8671, 2301000, "Asia/Baku"),
        WorldCity("Tbilisi", "Georgia", "Asia", 41.7151, 44.8271, 1072000, "Asia/Tbilisi")
    )

    /**
     * Get all cities for a specific country as Location objects.
     */
    fun getCitiesForCountry(countryName: String): List<Location> {
        return CITIES
            .filter { it.country.equals(countryName, ignoreCase = true) }
            .sortedBy { it.name }
            .map { city ->
                Location(
                    name = city.name,
                    latitude = city.latitude,
                    longitude = city.longitude,
                    type = LocationType.CITY
                )
            }
    }

    /**
     * Get all unique countries from the WorldCities database as Location objects.
     * Uses the first city's coordinates for each country as an approximate center.
     */
    fun getAllCountriesAsLocations(): List<Location> {
        return CITIES
            .groupBy { it.country }
            .map { (countryName, cities) ->
                val majorCity = cities.maxByOrNull { it.population ?: 0 } ?: cities.first()
                Location(
                    name = countryName,
                    latitude = majorCity.latitude,
                    longitude = majorCity.longitude,
                    type = LocationType.COUNTRY
                )
            }
            .sortedBy { it.name }
    }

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

    /**
     * Find nearest city with a known timezone to given coordinates.
     * Returns the city if within maxDistanceKm, null otherwise.
     */
    fun findNearestCity(latitude: Double, longitude: Double, maxDistanceKm: Double = 300.0): WorldCity? {
        val citiesWithTz = CITIES.filter { it.timezone != null }
        if (citiesWithTz.isEmpty()) return null

        val nearest = citiesWithTz.minByOrNull { haversineDistance(latitude, longitude, it.latitude, it.longitude) }
            ?: return null

        val distance = haversineDistance(latitude, longitude, nearest.latitude, nearest.longitude)
        return if (distance <= maxDistanceKm) nearest else null
    }

    private fun haversineDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val R = 6371.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = kotlin.math.sin(dLat / 2).let { it * it } +
                kotlin.math.cos(Math.toRadians(lat1)) * kotlin.math.cos(Math.toRadians(lat2)) *
                kotlin.math.sin(dLon / 2).let { it * it }
        val c = 2 * kotlin.math.atan2(kotlin.math.sqrt(a), kotlin.math.sqrt(1 - a))
        return R * c
    }
}
