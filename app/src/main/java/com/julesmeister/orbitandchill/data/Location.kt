package com.julesmeister.orbitandchill.data

data class Location(
    val name: String,
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val type: LocationType,
    val children: List<Location> = emptyList()
)

enum class LocationType {
    COUNTRY,
    REGION,
    CITY
}

// Comprehensive location data
object LocationData {
    val philippines = Location(
        name = "Philippines",
        latitude = 12.8797,
        longitude = 121.7740,
        type = LocationType.COUNTRY,
        children = listOf(
            // LUZON
            Location(
                name = "National Capital Region (NCR)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Manila", 14.5995, 120.9842, LocationType.CITY),
                    Location("Quezon City", 14.6760, 121.0437, LocationType.CITY),
                    Location("Makati", 14.5547, 121.0244, LocationType.CITY),
                    Location("Pasig", 14.5764, 121.0851, LocationType.CITY),
                    Location("Taguig", 14.5176, 121.0509, LocationType.CITY),
                    Location("Mandaluyong", 14.5794, 121.0359, LocationType.CITY),
                    Location("Caloocan", 14.6491, 120.9830, LocationType.CITY),
                    Location("Malabon", 14.6620, 120.9570, LocationType.CITY),
                    Location("Navotas", 14.6686, 120.9406, LocationType.CITY),
                    Location("Valenzuela", 14.7008, 120.9830, LocationType.CITY),
                    Location("Las Piñas", 14.4451, 120.9830, LocationType.CITY),
                    Location("Muntinlupa", 14.3788, 121.0429, LocationType.CITY),
                    Location("Parañaque", 14.4793, 121.0198, LocationType.CITY),
                    Location("Pasay", 14.5378, 121.0014, LocationType.CITY),
                    Location("Marikina", 14.6507, 121.1029, LocationType.CITY),
                    Location("San Juan", 14.6019, 121.0355, LocationType.CITY),
                )
            ),
            Location(
                name = "Ilocos Region (Region I)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Laoag", 18.1987, 120.5937, LocationType.CITY),
                    Location("Vigan", 17.5747, 120.3869, LocationType.CITY),
                    Location("San Fernando (La Union)", 16.6163, 120.3167, LocationType.CITY),
                    Location("Batac", 18.0553, 120.5644, LocationType.CITY),
                    Location("Candon", 17.1936, 120.4456, LocationType.CITY),
                    Location("Dagupan", 16.0433, 120.3334, LocationType.CITY),
                    Location("Alaminos", 16.1553, 119.9822, LocationType.CITY),
                    Location("San Carlos", 15.9324, 120.3452, LocationType.CITY),
                    Location("Urdaneta", 15.9761, 120.5711, LocationType.CITY),
                )
            ),
            Location(
                name = "Cagayan Valley (Region II)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Tuguegarao", 17.6132, 121.7270, LocationType.CITY),
                    Location("Ilagan", 17.1483, 121.8887, LocationType.CITY),
                    Location("Cauayan", 16.9276, 121.7706, LocationType.CITY),
                    Location("Santiago", 16.6884, 121.5468, LocationType.CITY),
                )
            ),
            Location(
                name = "Central Luzon (Region III)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Angeles", 15.1450, 120.5887, LocationType.CITY),
                    Location("San Fernando (Pampanga)", 15.0285, 120.6887, LocationType.CITY),
                    Location("Olongapo", 14.8294, 120.2829, LocationType.CITY),
                    Location("Malolos", 14.8433, 120.8114, LocationType.CITY),
                    Location("Meycauayan", 14.7346, 120.9564, LocationType.CITY),
                    Location("San Jose del Monte", 14.8136, 121.0453, LocationType.CITY),
                    Location("Cabanatuan", 15.4860, 120.9670, LocationType.CITY),
                    Location("Gapan", 15.3082, 120.9453, LocationType.CITY),
                    Location("Palayan", 15.5382, 121.0831, LocationType.CITY),
                    Location("Balanga", 14.6767, 120.5367, LocationType.CITY),
                    Location("Tarlac City", 15.4754, 120.5964, LocationType.CITY),
                )
            ),
            Location(
                name = "Calabarzon (Region IV-A)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Antipolo", 14.5863, 121.1755, LocationType.CITY),
                    Location("Bacoor", 14.4593, 120.9385, LocationType.CITY),
                    Location("Cavite City", 14.4791, 120.8970, LocationType.CITY),
                    Location("Dasmariñas", 14.3294, 120.9367, LocationType.CITY),
                    Location("General Trias", 14.3861, 120.8808, LocationType.CITY),
                    Location("Imus", 14.4297, 120.9367, LocationType.CITY),
                    Location("Tagaytay", 14.1153, 120.9621, LocationType.CITY),
                    Location("Trece Martires", 14.2825, 120.8664, LocationType.CITY),
                    Location("Biñan", 14.3365, 121.0808, LocationType.CITY),
                    Location("Calamba", 14.2117, 121.1653, LocationType.CITY),
                    Location("San Pablo", 14.0683, 121.3256, LocationType.CITY),
                    Location("Santa Rosa", 14.3123, 121.1114, LocationType.CITY),
                    Location("Batangas City", 13.7565, 121.0583, LocationType.CITY),
                    Location("Lipa", 13.9411, 121.1624, LocationType.CITY),
                    Location("Tanauan", 14.0865, 121.1499, LocationType.CITY),
                    Location("Lucena", 13.9372, 121.6176, LocationType.CITY),
                    Location("Tayabas", 14.0256, 121.5930, LocationType.CITY),
                )
            ),
            Location(
                name = "Mimaropa (Region IV-B)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Puerto Princesa", 9.7392, 118.7353, LocationType.CITY),
                    Location("Calapan", 13.4117, 121.1803, LocationType.CITY),
                )
            ),
            Location(
                name = "Bicol Region (Region V)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Legazpi", 13.1391, 123.7436, LocationType.CITY),
                    Location("Tabaco", 13.3597, 123.7339, LocationType.CITY),
                    Location("Ligao", 13.2233, 123.5306, LocationType.CITY),
                    Location("Naga", 13.6218, 123.1948, LocationType.CITY),
                    Location("Iriga", 13.4211, 123.4167, LocationType.CITY),
                    Location("Sorsogon City", 12.9744, 124.0075, LocationType.CITY),
                    Location("Masbate City", 12.3688, 123.6178, LocationType.CITY),
                )
            ),
            // VISAYAS
            Location(
                name = "Western Visayas (Region VI)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Iloilo City", 10.7202, 122.5621, LocationType.CITY),
                    Location("Bacolod", 10.6764, 122.9503, LocationType.CITY),
                    Location("Roxas City", 11.5847, 122.7510, LocationType.CITY),
                    Location("Kalibo", 11.7095, 122.3676, LocationType.CITY),
                )
            ),
            Location(
                name = "Central Visayas (Region VII)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Cebu City", 10.3157, 123.8854, LocationType.CITY),
                    Location("Mandaue", 10.3237, 123.9227, LocationType.CITY),
                    Location("Lapu-Lapu", 10.3103, 123.9494, LocationType.CITY),
                    Location("Talisay", 10.2449, 123.8492, LocationType.CITY),
                    Location("Danao", 10.5196, 124.0263, LocationType.CITY),
                    Location("Toledo", 10.3778, 123.6392, LocationType.CITY),
                    Location("Tagbilaran", 9.6479, 123.8538, LocationType.CITY),
                    Location("Dumaguete", 9.3068, 123.3054, LocationType.CITY),
                    Location("Bais", 9.5906, 123.1214, LocationType.CITY),
                )
            ),
            Location(
                name = "Eastern Visayas (Region VIII)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Tacloban", 11.2433, 125.0039, LocationType.CITY),
                    Location("Ormoc", 11.0059, 124.6074, LocationType.CITY),
                    Location("Calbayog", 12.0665, 124.6011, LocationType.CITY),
                    Location("Catbalogan", 11.7750, 124.8853, LocationType.CITY),
                    Location("Borongan", 11.6052, 125.4333, LocationType.CITY),
                    Location("Maasin", 10.1304, 124.8407, LocationType.CITY),
                )
            ),
            // MINDANAO
            Location(
                name = "Zamboanga Peninsula (Region IX)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Zamboanga City", 6.9214, 122.0790, LocationType.CITY),
                    Location("Pagadian", 7.8250, 123.4350, LocationType.CITY),
                    Location("Dipolog", 8.5833, 123.3417, LocationType.CITY),
                    Location("Dapitan", 8.6542, 123.4242, LocationType.CITY),
                )
            ),
            Location(
                name = "Northern Mindanao (Region X)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Cagayan de Oro", 8.4542, 124.6319, LocationType.CITY),
                    Location("Iligan", 8.2280, 124.2452, LocationType.CITY),
                    Location("Malaybalay", 8.1539, 125.1275, LocationType.CITY),
                    Location("Valencia", 7.9059, 125.0942, LocationType.CITY),
                    Location("Oroquieta", 8.4883, 123.8050, LocationType.CITY),
                    Location("Ozamiz", 8.1481, 123.8417, LocationType.CITY),
                    Location("Tangub", 8.0661, 123.7494, LocationType.CITY),
                    Location("Gingoog", 8.8256, 125.1022, LocationType.CITY),
                )
            ),
            Location(
                name = "Davao Region (Region XI)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Davao City", 7.1907, 125.4553, LocationType.CITY),
                    Location("Tagum", 7.4479, 125.8078, LocationType.CITY),
                    Location("Panabo", 7.3070, 125.6840, LocationType.CITY),
                    Location("Samal", 7.0731, 125.7078, LocationType.CITY),
                    Location("Digos", 6.7497, 125.3572, LocationType.CITY),
                    Location("Mati", 6.9549, 126.2183, LocationType.CITY),
                )
            ),
            Location(
                name = "Soccsksargen (Region XII)",
                type = LocationType.REGION,
                children = listOf(
                    Location("General Santos", 6.1164, 125.1716, LocationType.CITY),
                    Location("Koronadal", 6.5008, 124.8458, LocationType.CITY),
                    Location("Tacurong", 6.6897, 124.6772, LocationType.CITY),
                    Location("Kidapawan", 7.0106, 125.0894, LocationType.CITY),
                )
            ),
            Location(
                name = "Caraga (Region XIII)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Butuan", 8.9475, 125.5406, LocationType.CITY),
                    Location("Cabadbaran", 9.1231, 125.5325, LocationType.CITY),
                    Location("Surigao City", 9.7869, 125.4914, LocationType.CITY),
                    Location("Tandag", 9.0783, 126.1983, LocationType.CITY),
                    Location("Bislig", 8.2164, 126.3211, LocationType.CITY),
                    Location("Bayugan", 8.7139, 125.7425, LocationType.CITY),
                )
            ),
            Location(
                name = "BARMM",
                type = LocationType.REGION,
                children = listOf(
                    Location("Cotabato City", 7.2231, 124.2453, LocationType.CITY),
                    Location("Marawi", 8.0000, 124.2917, LocationType.CITY),
                    Location("Lamitan", 6.6528, 122.1364, LocationType.CITY),
                )
            ),
            Location(
                name = "Cordillera Administrative Region (CAR)",
                type = LocationType.REGION,
                children = listOf(
                    Location("Baguio", 16.4023, 120.5960, LocationType.CITY),
                    Location("Tabuk", 17.4189, 121.4443, LocationType.CITY),
                    Location("Bontoc", 17.0893, 120.9774, LocationType.CITY),
                )
            ),
        )
    )

    val unitedStates = Location(
        name = "United States",
        latitude = 37.0902,
        longitude = -95.7129,
        type = LocationType.COUNTRY,
        children = listOf(
            Location("New York", 40.7128, -74.0060, LocationType.CITY),
            Location("Los Angeles", 34.0522, -118.2437, LocationType.CITY),
            Location("Chicago", 41.8781, -87.6298, LocationType.CITY),
            Location("San Francisco", 37.7749, -122.4194, LocationType.CITY),
        )
    )

    val portugal = Location(
        name = "Portugal",
        latitude = 39.3999,
        longitude = -8.2245,
        type = LocationType.COUNTRY,
        children = listOf(
            Location(
                name = "Lisbon Region",
                type = LocationType.REGION,
                children = listOf(
                    Location("Lisbon", 38.7223, -9.1393, LocationType.CITY),
                    Location("Sintra", 38.7969, -9.3905, LocationType.CITY),
                    Location("Cascais", 38.6970, -9.4210, LocationType.CITY),
                    Location("Amadora", 38.7576, -9.2249, LocationType.CITY),
                )
            ),
            Location(
                name = "Porto Region",
                type = LocationType.REGION,
                children = listOf(
                    Location("Porto", 41.1579, -8.6291, LocationType.CITY),
                    Location("Vila Nova de Gaia", 41.1333, -8.6167, LocationType.CITY),
                    Location("Braga", 41.5454, -8.4265, LocationType.CITY),
                    Location("Guimarães", 41.4425, -8.2918, LocationType.CITY),
                )
            ),
            Location(
                name = "Central Portugal",
                type = LocationType.REGION,
                children = listOf(
                    Location("Coimbra", 40.2033, -8.4103, LocationType.CITY),
                    Location("Aveiro", 40.6405, -8.6538, LocationType.CITY),
                    Location("Leiria", 39.7444, -8.8072, LocationType.CITY),
                    Location("Figueira da Foz", 40.1508, -8.8618, LocationType.CITY),
                )
            ),
            Location(
                name = "Algarve",
                type = LocationType.REGION,
                children = listOf(
                    Location("Faro", 37.0194, -7.9322, LocationType.CITY),
                    Location("Portimão", 37.1363, -8.5377, LocationType.CITY),
                    Location("Lagos", 37.1020, -8.6733, LocationType.CITY),
                    Location("Albufeira", 37.0882, -8.2503, LocationType.CITY),
                )
            ),
            Location(
                name = "Madeira & Azores",
                type = LocationType.REGION,
                children = listOf(
                    Location("Funchal", 32.6669, -16.9241, LocationType.CITY),
                    Location("Ponta Delgada", 37.7484, -25.6663, LocationType.CITY),
                )
            ),
        )
    )

    val spain = Location(
        name = "Spain",
        latitude = 40.4637,
        longitude = -3.7492,
        type = LocationType.COUNTRY,
        children = listOf(
            Location(
                name = "Madrid Region",
                type = LocationType.REGION,
                children = listOf(
                    Location("Madrid", 40.4168, -3.7038, LocationType.CITY),
                    Location("Móstoles", 40.3223, -3.8649, LocationType.CITY),
                    Location("Alcalá de Henares", 40.4818, -3.3641, LocationType.CITY),
                    Location("Getafe", 40.3083, -3.7327, LocationType.CITY),
                )
            ),
            Location(
                name = "Catalonia",
                type = LocationType.REGION,
                children = listOf(
                    Location("Barcelona", 41.3851, 2.1734, LocationType.CITY),
                    Location("L'Hospitalet de Llobregat", 41.3594, 2.0994, LocationType.CITY),
                    Location("Girona", 41.9794, 2.8214, LocationType.CITY),
                    Location("Tarragona", 41.1189, 1.2445, LocationType.CITY),
                    Location("Terrassa", 41.5600, 2.0080, LocationType.CITY),
                )
            ),
            Location(
                name = "Andalusia",
                type = LocationType.REGION,
                children = listOf(
                    Location("Seville", 37.3891, -5.9845, LocationType.CITY),
                    Location("Málaga", 36.7213, -4.4214, LocationType.CITY),
                    Location("Granada", 37.1773, -3.5986, LocationType.CITY),
                    Location("Córdoba", 37.8882, -4.7794, LocationType.CITY),
                    Location("Almería", 36.8381, -2.4597, LocationType.CITY),
                    Location("Jaén", 37.7796, -3.7849, LocationType.CITY),
                    Location("Cádiz", 36.5290, -6.2940, LocationType.CITY),
                )
            ),
            Location(
                name = "Valencian Community",
                type = LocationType.REGION,
                children = listOf(
                    Location("Valencia", 39.4699, -0.3763, LocationType.CITY),
                    Location("Alicante", 38.3452, -0.4810, LocationType.CITY),
                    Location("Elche", 38.2655, -0.6988, LocationType.CITY),
                    Location("Castellón de la Plana", 39.9857, -0.0493, LocationType.CITY),
                )
            ),
            Location(
                name = "Basque Country",
                type = LocationType.REGION,
                children = listOf(
                    Location("Bilbao", 43.2630, -2.9350, LocationType.CITY),
                    Location("San Sebastián", 43.3183, -1.9812, LocationType.CITY),
                    Location("Vitoria-Gasteiz", 42.8467, -2.6716, LocationType.CITY),
                )
            ),
            Location(
                name = "Galicia",
                type = LocationType.REGION,
                children = listOf(
                    Location("Santiago de Compostela", 42.8782, -8.5448, LocationType.CITY),
                    Location("A Coruña", 43.3623, -8.4115, LocationType.CITY),
                    Location("Vigo", 42.2406, -8.7207, LocationType.CITY),
                    Location("Pontevedra", 42.4310, -8.6443, LocationType.CITY),
                )
            ),
            Location(
                name = "Canary Islands",
                type = LocationType.REGION,
                children = listOf(
                    Location("Las Palmas de Gran Canaria", 28.1235, -15.4366, LocationType.CITY),
                    Location("Santa Cruz de Tenerife", 28.4636, -16.2518, LocationType.CITY),
                )
            ),
        )
    )

    val allCountries = listOf(
        philippines,
        unitedStates,
        Location("United Kingdom", 51.5074, -0.1278, LocationType.COUNTRY),
        Location("Canada", 45.4215, -75.6972, LocationType.COUNTRY),
        Location("Australia", -33.8688, 151.2093, LocationType.COUNTRY),
        Location("Japan", 35.6762, 139.6503, LocationType.COUNTRY),
        Location("South Korea", 37.5665, 126.9780, LocationType.COUNTRY),
        Location("Singapore", 1.3521, 103.8198, LocationType.COUNTRY),
        portugal,
        spain,
    )
}
