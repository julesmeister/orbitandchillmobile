package com.julesmeister.orbitandchill.util

import com.julesmeister.orbitandchill.data.WorldCities

/**
 * Determine timezone from geographic coordinates.
 * Strategy: nearest city lookup via WorldCities, then bounding box fallback.
 */
fun determineTimezoneFromCoordinates(latitude: Double, longitude: Double): String {
    // Check geographic bounding boxes first. This avoids mis-assigning locations near
    // international borders to a closer foreign city (e.g. Key West -> Havana).

    // North America
    if (longitude in -170.0..-130.0 && latitude in 50.0..72.0) return "America/Anchorage" // Alaska
    if (longitude in -161.0..-154.0 && latitude in 18.0..23.0) return "Pacific/Honolulu" // Hawaii
    if (longitude in -115.0..-109.0 && latitude in 31.0..37.0) return "America/Phoenix" // Arizona
    if (longitude in -126.0..-114.0 && latitude in 32.0..50.0) return "America/Los_Angeles" // Pacific
    if (longitude in -115.0..-102.0 && latitude in 31.0..49.0) return "America/Denver" // Mountain
    if (longitude in -104.0..-85.0 && latitude in 24.0..50.0) return "America/Chicago" // Central
    if (longitude in -86.0..-65.0 && latitude in 24.0..50.0) return "America/New_York" // Eastern
    if (longitude in -65.0..-52.0 && latitude in 44.0..52.0) return "America/Halifax" // Atlantic Canada
    if (longitude in -80.0..-60.0 && latitude in 18.0..25.0) return "America/Santo_Domingo" // Caribbean
    if (longitude in -100.0..-85.0 && latitude in 14.0..25.0) return "America/Mexico_City" // Mexico Central
    if (longitude in -115.0..-100.0 && latitude in 25.0..32.0) return "America/Tijuana" // Mexico Pacific

    // South America
    if (longitude in -50.0..-35.0 && latitude in -25.0..-5.0) return "America/Sao_Paulo" // Brazil East
    if (longitude in -70.0..-50.0 && latitude in -55.0..-35.0) return "America/Argentina/Buenos_Aires" // Argentina
    if (longitude in -75.0..-65.0 && latitude in -5.0..12.0) return "America/Bogota" // Colombia
    if (longitude in -80.0..-70.0 && latitude in -18.0..5.0) return "America/Lima" // Peru
    if (longitude in -75.0..-65.0 && latitude in -55.0..-35.0) return "America/Santiago" // Chile
    if (longitude in -60.0..-50.0 && latitude in -15.0..5.0) return "America/Caracas" // Venezuela
    if (longitude in -60.0..-45.0 && latitude in -35.0..-25.0) return "America/Montevideo" // Uruguay
    if (longitude in -65.0..-55.0 && latitude in -28.0..-20.0) return "America/Asuncion" // Paraguay
    if (longitude in -80.0..-75.0 && latitude in -5.0..5.0) return "America/Guayaquil" // Ecuador

    // Europe
    if (longitude in -11.0..-6.0 && latitude in 51.0..55.5) return "Europe/Dublin" // Ireland
    if (longitude in -8.0..2.0 && latitude in 49.5..61.0) return "Europe/London" // UK
    if (longitude in -10.0..-6.0 && latitude in 36.0..42.2) return "Europe/Lisbon" // Portugal
    if (longitude in -6.0..4.0 && latitude in 36.0..44.0) return "Europe/Madrid" // Spain
    if (longitude in -5.0..10.0 && latitude in 42.0..51.0) return "Europe/Paris" // France
    if (longitude in 5.0..15.0 && latitude in 45.0..55.0) return "Europe/Berlin" // Germany
    if (longitude in 10.0..19.0 && latitude in 45.0..48.0) return "Europe/Vienna" // Austria
    if (longitude in 12.0..19.0 && latitude in 37.0..47.0) return "Europe/Rome" // Italy
    if (longitude in 14.0..23.0 && latitude in 45.0..55.0) return "Europe/Warsaw" // Poland
    if (longitude in 12.0..20.0 && latitude in 45.0..48.0) return "Europe/Prague" // Czech
    if (longitude in 16.0..23.0 && latitude in 45.0..49.0) return "Europe/Budapest" // Hungary
    if (longitude in 20.0..30.0 && latitude in 44.0..48.0) return "Europe/Bucharest" // Romania
    if (longitude in 20.0..30.0 && latitude in 42.0..46.0) return "Europe/Sofia" // Bulgaria
    if (longitude in 18.0..23.0 && latitude in 42.0..46.0) return "Europe/Belgrade" // Serbia
    if (longitude in 13.0..20.0 && latitude in 42.0..46.0) return "Europe/Zagreb" // Croatia
    if (longitude in 22.0..30.0 && latitude in 54.0..61.0) return "Europe/Helsinki" // Finland
    if (longitude in 10.0..20.0 && latitude in 55.0..60.0) return "Europe/Copenhagen" // Denmark
    if (longitude in 5.0..20.0 && latitude in 56.0..62.0) return "Europe/Stockholm" // Sweden
    if (longitude in 5.0..15.0 && latitude in 58.0..64.0) return "Europe/Oslo" // Norway
    if (longitude in 22.0..30.0 && latitude in 53.0..57.0) return "Europe/Kyiv" // Ukraine
    if (longitude in 23.0..30.0 && latitude in 53.0..57.0) return "Europe/Minsk" // Belarus
    if (longitude in 37.0..45.0 && latitude in 55.0..58.0) return "Europe/Moscow" // Moscow
    if (longitude in 28.0..35.0 && latitude in 40.0..42.0) return "Europe/Istanbul" // Turkey
    if (longitude in 40.0..52.0 && latitude in 40.0..42.0) return "Asia/Baku" // Azerbaijan
    if (longitude in 42.0..52.0 && latitude in 51.0..56.0) return "Asia/Yekaterinburg" // Russia East
    if (longitude in 68.0..76.0 && latitude in 42.0..45.0) return "Asia/Almaty" // Kazakhstan
    if (longitude in 65.0..72.0 && latitude in 40.0..42.0) return "Asia/Tashkent" // Uzbekistan
    if (longitude in 43.0..50.0 && latitude in 41.0..43.0) return "Asia/Tbilisi" // Georgia
    if (longitude in 22.0..30.0 && latitude in 58.0..61.0) return "Europe/Tallinn" // Estonia
    if (longitude in 22.0..28.0 && latitude in 55.0..58.0) return "Europe/Riga" // Latvia
    if (longitude in 22.0..27.0 && latitude in 53.0..56.0) return "Europe/Vilnius" // Lithuania
    if (longitude in 13.0..16.0 && latitude in 45.0..47.0) return "Europe/Ljubljana" // Slovenia
    if (longitude in 18.0..22.0 && latitude in 48.0..49.0) return "Europe/Bratislava" // Slovakia
    if (longitude in 21.0..22.0 && latitude in 41.0..42.0) return "Europe/Skopje" // N. Macedonia
    if (longitude in 19.0..20.0 && latitude in 41.0..42.0) return "Europe/Tirana" // Albania
    if (longitude in -25.0..-13.0 && latitude in 63.0..67.0) return "Atlantic/Reykjavik" // Iceland

    // Middle East & Africa
    if (longitude in 30.0..36.0 && latitude in 22.0..32.0) return "Africa/Cairo" // Egypt
    if (longitude in 30.0..40.0 && latitude in 12.0..16.0) return "Africa/Khartoum" // Sudan
    if (longitude in 32.0..40.0 && latitude in -2.0..5.0) return "Africa/Nairobi" // Kenya
    if (longitude in 38.0..48.0 && latitude in 3.0..15.0) return "Africa/Addis_Ababa" // Ethiopia
    if (longitude in 28.0..35.0 && latitude in -35.0..-22.0) return "Africa/Johannesburg" // South Africa
    if (longitude in -8.0..10.0 && latitude in 28.0..37.0) return "Africa/Casablanca" // Morocco
    if (longitude in 0.0..10.0 && latitude in 33.0..37.0) return "Africa/Algiers" // Algeria
    if (longitude in 8.0..15.0 && latitude in 32.0..38.0) return "Africa/Tunis" // Tunisia
    if (longitude in -5.0..5.0 && latitude in 4.0..12.0) return "Africa/Accra" // Ghana
    if (longitude in 2.0..10.0 && latitude in 4.0..14.0) return "Africa/Lagos" // Nigeria
    if (longitude in 10.0..20.0 && latitude in -2.0..10.0) return "Africa/Kinshasa" // DR Congo
    if (longitude in 12.0..20.0 && latitude in -10.0..2.0) return "Africa/Luanda" // Angola
    if (longitude in 35.0..42.0 && latitude in -10.0..-1.0) return "Africa/Dar_es_Salaam" // Tanzania
    if (longitude in 30.0..35.0 && latitude in -5.0..5.0) return "Africa/Kampala" // Uganda
    if (longitude in 25.0..35.0 && latitude in -20.0..-10.0) return "Africa/Harare" // Zimbabwe
    if (longitude in 25.0..35.0 && latitude in -18.0..-8.0) return "Africa/Lusaka" // Zambia
    if (longitude in 30.0..40.0 && latitude in -28.0..-15.0) return "Africa/Maputo" // Mozambique
    if (longitude in -18.0..-5.0 && latitude in 12.0..18.0) return "Africa/Dakar" // Senegal
    if (longitude in -15.0..-5.0 && latitude in 9.0..13.0) return "Africa/Bamako" // Mali
    if (longitude in -5.0..5.0 && latitude in 9.0..15.0) return "Africa/Ouagadougou" // Burkina Faso
    if (longitude in -15.0..-8.0 && latitude in 7.0..13.0) return "Africa/Conakry" // Guinea
    if (longitude in -15.0..-10.0 && latitude in 6.0..10.0) return "Africa/Monrovia" // Liberia
    if (longitude in 8.0..15.0 && latitude in 2.0..8.0) return "Africa/Douala" // Cameroon
    if (longitude in 15.0..20.0 && latitude in -25.0..-17.0) return "Africa/Windhoek" // Namibia
    if (longitude in 22.0..30.0 && latitude in -25.0..-18.0) return "Africa/Gaborone" // Botswana

    // Asia
    if (longitude in 120.0..127.0 && latitude in 5.0..20.0) return "Asia/Manila" // Philippines
    if (longitude in 130.0..146.0 && latitude in 30.0..46.0) return "Asia/Tokyo" // Japan
    if (longitude in 125.0..130.0 && latitude in 33.0..44.0) return "Asia/Seoul" // Korea
    if (longitude in 103.0..105.0 && latitude in 1.0..6.0) return "Asia/Singapore" // Singapore
    if (longitude in 100.0..105.0 && latitude in 12.0..22.0) return "Asia/Bangkok" // Thailand
    if (longitude in 105.0..110.0 && latitude in 15.0..22.0) return "Asia/Ho_Chi_Minh" // Vietnam
    if (longitude in 105.0..110.0 && latitude in 1.0..5.0) return "Asia/Kuala_Lumpur" // Malaysia
    if (longitude in 106.0..115.0 && latitude in -8.0..5.0) return "Asia/Jakarta" // Indonesia
    if (longitude in 115.0..120.0 && latitude in -9.0..-5.0) return "Asia/Makassar" // Indonesia Central
    if (longitude in 125.0..135.0 && latitude in -10.0..-5.0) return "Asia/Jayapura" // Indonesia East
    if (longitude in 95.0..100.0 && latitude in 20.0..29.0) return "Asia/Yangon" // Myanmar
    if (longitude in 88.0..95.0 && latitude in 20.0..29.0) return "Asia/Dhaka" // Bangladesh
    if (longitude in 72.0..80.0 && latitude in 18.0..25.0) return "Asia/Mumbai" // India West
    if (longitude in 80.0..90.0 && latitude in 20.0..30.0) return "Asia/Kolkata" // India East
    if (longitude in 75.0..80.0 && latitude in 10.0..15.0) return "Asia/Colombo" // Sri Lanka
    if (longitude in 65.0..75.0 && latitude in 23.0..37.0) return "Asia/Karachi" // Pakistan
    if (longitude in 44.0..52.0 && latitude in 23.0..30.0) return "Asia/Riyadh" // Saudi Arabia
    if (longitude in 50.0..56.0 && latitude in 23.0..27.0) return "Asia/Dubai" // UAE
    if (longitude in 51.0..52.0 && latitude in 25.0..27.0) return "Asia/Qatar" // Qatar
    if (longitude in 47.0..48.0 && latitude in 28.0..30.0) return "Asia/Kuwait" // Kuwait
    if (longitude in 55.0..60.0 && latitude in 21.0..24.0) return "Asia/Muscat" // Oman
    if (longitude in 34.0..36.0 && latitude in 29.0..34.0) return "Asia/Jerusalem" // Israel
    if (longitude in 44.0..49.0 && latitude in 29.0..34.0) return "Asia/Baghdad" // Iraq
    if (longitude in 48.0..56.0 && latitude in 28.0..40.0) return "Asia/Tehran" // Iran
    if (longitude in 35.0..37.0 && latitude in 32.0..36.0) return "Asia/Amman" // Jordan
    if (longitude in 35.0..36.0 && latitude in 33.0..35.0) return "Asia/Beirut" // Lebanon
    if (longitude in 113.0..122.0 && latitude in 22.0..42.0) return "Asia/Shanghai" // China
    if (longitude in 95.0..105.0 && latitude in 28.0..40.0) return "Asia/Urumqi" // China West
    if (longitude in 75.0..80.0 && latitude in 28.0..35.0) return "Asia/Kathmandu" // Nepal
    if (longitude in 88.0..92.0 && latitude in 26.0..29.0) return "Asia/Thimphu" // Bhutan

    // Australia & Oceania
    if (longitude in 140.0..155.0 && latitude in -40.0..-28.0) return "Australia/Sydney" // Australia East
    if (longitude in 140.0..150.0 && latitude in -45.0..-35.0) return "Australia/Melbourne" // Australia South
    if (longitude in 150.0..155.0 && latitude in -30.0..-20.0) return "Australia/Brisbane" // Australia NE
    if (longitude in 115.0..125.0 && latitude in -35.0..-25.0) return "Australia/Perth" // Australia West
    if (longitude in 130.0..140.0 && latitude in -38.0..-30.0) return "Australia/Adelaide" // Australia Central
    if (longitude in 145.0..150.0 && latitude in -45.0..-40.0) return "Australia/Hobart" // Tasmania
    if (longitude in 128.0..138.0 && latitude in -18.0..-10.0) return "Australia/Darwin" // Australia NT
    if (longitude in 172.0..175.0 && latitude in -44.0..-41.0) return "Pacific/Auckland" // New Zealand
    if (longitude in 174.0..176.0 && latitude in -42.0..-40.0) return "Pacific/Wellington" // NZ Capital
    if (longitude in 170.0..173.0 && latitude in -44.0..-42.0) return "Pacific/Christchurch" // NZ South

    // Fallback to nearest known city for locations not covered by bounding boxes
    WorldCities.findNearestCity(latitude, longitude)?.timezone?.let { return it }

    // Default fallback
    return "UTC"
}
