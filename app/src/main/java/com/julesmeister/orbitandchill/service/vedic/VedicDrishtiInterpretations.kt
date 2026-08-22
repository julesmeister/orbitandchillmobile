package com.julesmeister.orbitandchill.service.vedic

data class VedicAspectInterpretation(
    val aspectPlanet: String,
    val aspectedHouse: Int,
    val aspectType: String,
    val effect: String,
    val interpretation: String,
    val strength: String
)

object VedicDrishtiInterpretations {

    private val SEVEN_TH_ASPECT = mapOf(
        "Sun" to mapOf(
            1 to "The Sun aspecting the 1st house brings strong self-identity, authority, and pride. The native is visible and commands attention. Ego issues may arise if the Sun is afflicted.",
            2 to "Sun aspecting the 2nd brings focus on family wealth and speech. The native's voice carries authority and they may earn through government or authoritative positions. Eye troubles possible.",
            3 to "Sun in 7th aspect to 3rd gives courage, strong willpower, and success through self-effort. Good for siblings and communication. The native is bold and assertive.",
            4 to "Sun aspecting the 4th brings authority over property and home life. The native may have a powerful mother or maternal figure. Property gains but domestic peace may be disturbed.",
            5 to "Sun aspecting the 5th brings creative power, strong intelligence, and authority over children. The native is a natural teacher or leader. Children may be authoritative.",
            6 to "Sun aspecting the 6th gives power over enemies, success in legal matters, and authority in service. The native overcomes competition through sheer force of personality.",
            7 to "Sun aspecting the 7th brings a powerful, authoritative partner. The partner may be egoistic or hold government position. Marriage brings visibility and status.",
            8 to "Sun aspecting the 8th brings transformation through authority, possible inheritance, and deep research ability. Health issues related to heart or bones possible.",
            9 to "Sun aspecting the 9th brings a powerful father figure, authority in religion or philosophy, and success through teachers. The native may be a spiritual teacher.",
            10 to "Sun aspecting the 10th brings career authority, government recognition, and leadership. The native achieves fame and recognition in their profession.",
            11 to "Sun aspecting the 11th brings gains through authority, government, and powerful friends. The native earns well and has influential social circles.",
            12 to "Sun aspecting the 12th brings expenditure on health, possible eye troubles, and spiritual transformation. The native may spend on charitable causes or hospitals."
        ),
        "Moon" to mapOf(
            1 to "Moon aspecting the 1st brings emotional sensitivity, nurturing personality, and a caring public image. The native is emotionally expressive and moody.",
            2 to "Moon aspecting the 2nd brings emotional speech, family nurturing, and fluctuating finances. The native may earn through food, dairy, or women-related fields.",
            3 to "Moon aspecting the 3rd brings emotional connection with siblings, nurturing communication, and creative expression. The native is a supportive friend and sibling.",
            4 to "Moon aspecting the 4th brings emotional comfort at home, nurturing mother, and property through women. The native has a strong emotional foundation.",
            5 to "Moon aspecting the 5th brings emotional intelligence, creative children, and intuitive intelligence. The native is a nurturing parent and creative thinker.",
            6 to "Moon aspecting the 6th brings emotional health challenges, nurturing enemies into friends, and service through care. The native heals through emotional connection.",
            7 to "Moon aspecting the 7th brings an emotional, nurturing partner. The marriage is filled with emotional depth and care. The partner may be in food or hospitality.",
            8 to "Moon aspecting the 8th brings emotional transformation, deep psychological changes, and possible inheritance through women. Emotional upheavals are common.",
            9 to "Moon aspecting the 9th brings emotional connection to religion, a nurturing teacher, and travel for emotional fulfillment. The native finds peace in spirituality.",
            10 to "Moon aspecting the 10th brings emotional career fulfillment, nurturing public image, and success through care. The native is known for their caring nature.",
            11 to "Moon aspecting the 11th brings gains through women, emotional friendships, and fluctuating income. The native earns through nurturing and care.",
            12 to "Moon aspecting the 12th brings emotional expenditure, hospitalization, and spiritual dreams. The native may have vivid dreams and emotional release through solitude."
        ),
        "Mars" to mapOf(
            1 to "Mars aspecting the 1st brings aggressive energy, physical vitality, and a warrior personality. The native is bold, competitive, and sometimes quarrelsome.",
            2 to "Mars aspecting the 2nd brings harsh speech, financial aggression, and family disputes. The native may earn through engineering, sports, or military. Eye troubles possible.",
            3 to "Mars aspecting the 3rd gives tremendous courage, sibling rivalry, and success through self-effort. The native is a natural fighter and communicator.",
            4 to "Mars aspecting the 4th brings property disputes, domestic quarrels, and vehicle accidents. The native may have a restless home life but strong willpower.",
            5 to "Mars aspecting the 5th brings aggressive children, creative fire, and intelligence through action. The native is a passionate parent and creative thinker.",
            6 to "Mars aspecting the 6th gives power over enemies, success in competition, and victory in legal matters. The native is a natural warrior in disputes.",
            7 to "Mars aspecting the 7th brings a passionate, aggressive partner. Marriage may have conflicts but also intense physical chemistry. Manglik effects possible.",
            8 to "Mars aspecting the 8th brings transformation through conflict, possible surgery, and inheritance disputes. The native has deep investigative power.",
            9 to "Mars aspecting the 9th brings aggressive philosophy, conflicts with father or teachers, and courage in spiritual pursuit. The native fights for their beliefs.",
            10 to "Mars aspecting the 10th brings aggressive career, engineering or military success, and authority through action. The native is a dynamic professional.",
            11 to "Mars aspecting the 11th brings gains through aggression, competition, and bold action. The native earns through sports, engineering, or military.",
            12 to "Mars aspecting the 12th brings expenditure on conflicts, hospitalization from injuries, and spiritual warfare. The native may have hidden enemies or foreign connections."
        ),
        "Mercury" to mapOf(
            1 to "Mercury aspecting the 1st brings intellectual personality, communication skills, and a youthful appearance. The native is clever and articulate.",
            2 to "Mercury aspecting the 2nd brings financial intelligence, eloquent speech, and earning through communication. The native may be a writer, speaker, or trader.",
            3 to "Mercury aspecting the 3rd brings excellent communication, sibling bonding through intellect, and writing ability. The native is a natural storyteller.",
            4 to "Mercury aspecting the 4th brings intellectual home environment, property through writing or education, and a clever mother. The native is well-read.",
            5 to "Mercury aspecting the 5th brings creative intelligence, analytical children, and success in education. The native is a brilliant student and thinker.",
            6 to "Mercury aspecting the 6th brings analytical health, success in disputes through intelligence, and service through communication. The native outwits opponents.",
            7 to "Mercury aspecting the 7th brings an intellectual partner, communication in marriage, and business partnerships. The partner may be younger or in writing.",
            8 to "Mercury aspecting the 8th brings analytical depth, research ability, and hidden knowledge. The native may have a sharp mind for investigation.",
            9 to "Mercury aspecting the 9th brings intellectual philosophy, educational travel, and communication with teachers. The native is a lifelong learner.",
            10 to "Mercury aspecting the 10th brings career in communication, writing, or education. The native is known for their intellectual contributions.",
            11 to "Mercury aspecting the 11th brings gains through communication, writing, and intellectual networks. The native earns through education or media.",
            12 to "Mercury aspecting the 12th brings expenditure on education, secret writing, and spiritual communication. The native may write in isolation or foreign lands."
        ),
        "Jupiter" to mapOf(
            1 to "Jupiter aspecting the 1st brings wisdom, generosity, and a philosophical personality. The native is optimistic, moral, and naturally teacher-like.",
            2 to "Jupiter aspecting the 2nd brings family wealth, eloquent speech, and moral values. The native may earn through teaching, law, or religious professions.",
            3 to "Jupiter aspecting the 3rd brings wisdom in communication, supportive siblings, and courageous teaching. The native communicates with authority and warmth.",
            4 to "Jupiter aspecting the 4th brings property prosperity, a wise mother, and domestic harmony. The native has a blessed home life and educational foundation.",
            5 to "Jupiter aspecting the 5th brings blessed children, creative wisdom, and educational success. The native is a natural teacher and creative philosopher.",
            6 to "Jupiter aspecting the 6th brings healing health, victory over enemies through wisdom, and service through teaching. The native heals through knowledge.",
            7 to "Jupiter aspecting the 7th brings a wise, generous partner. Marriage is blessed with wisdom, teaching, and philosophical connection. The partner may be a teacher.",
            8 to "Jupiter aspecting the 8th brings deep wisdom, spiritual transformation, and inheritance through teaching. The native may have psychic or spiritual abilities.",
            9 to "Jupiter aspecting the 9th brings supreme wisdom, blessed teachers, and spiritual fortune. The native is a natural spiritual teacher and philosopher.",
            10 to "Jupiter aspecting the 10th brings career in teaching, law, or spiritual guidance. The native is respected and honored in their profession.",
            11 to "Jupiter aspecting the 11th brings gains through teaching, wisdom, and generous networks. The native earns through education and spiritual communities.",
            12 to "Jupiter aspecting the 12th brings spiritual expenditure, hospitalization for healing, and foreign travel for wisdom. The native may serve in foreign lands."
        ),
        "Venus" to mapOf(
            1 to "Venus aspecting the 1st brings beauty, charm, and artistic personality. The native is attractive, creative, and has a love for luxury and comfort.",
            2 to "Venus aspecting the 2nd brings financial luxury, beautiful speech, and earning through art or beauty. The native may be a singer, artist, or designer.",
            3 to "Venus aspecting the 3rd brings artistic communication, charming siblings, and creative expression. The native is a natural artist in their speech.",
            4 to "Venus aspecting the 4th brings beautiful home, luxury property, and domestic happiness. The native creates a beautiful and comfortable living space.",
            5 to "Venus aspecting the 5th brings creative children, romantic intelligence, and artistic talent. The native is a creative parent and romantic thinker.",
            6 to "Venus aspecting the 6th brings beauty in service, healing through art, and success in disputes through charm. The native may be a beauty therapist.",
            7 to "Venus aspecting the 7th brings a beautiful, charming partner. Marriage is filled with romance, luxury, and artistic connection. The partner may be an artist.",
            8 to "Venus aspecting the 8th brings deep romantic transformation, luxury inheritance, and sexual intensity. The native has profound romantic experiences.",
            9 to "Venus aspecting the 9th brings artistic philosophy, romantic travel, and love for culture. The native finds beauty in spiritual and philosophical pursuits.",
            10 to "Venus aspecting the 10th brings career in art, beauty, or luxury. The native is known for their creative contributions and aesthetic sense.",
            11 to "Venus aspecting the 11th brings gains through art, beauty, and romantic networks. The native earns through creative industries and social connections.",
            12 to "Venus aspecting the 12th brings expenditure on luxury, romantic solitude, and spiritual beauty. The native may find beauty in foreign lands or isolation."
        ),
        "Saturn" to mapOf(
            1 to "Saturn aspecting the 1st brings discipline, maturity, and a serious personality. The native is responsible, hardworking, and may appear older than their years.",
            2 to "Saturn aspecting the 2nd brings financial discipline, harsh speech, and family responsibility. The native may earn through hard work and discipline.",
            3 to "Saturn aspecting the 3rd brings disciplined communication, sibling responsibility, and courage through patience. The native is a persistent communicator.",
            4 to "Saturn aspecting the 4th brings property responsibility, domestic discipline, and a serious home environment. The native may have a strict mother figure.",
            5 to "Saturn aspecting the 5th brings disciplined children, creative restriction, and educational challenges. The native may have delayed but meaningful creative success.",
            6 to "Saturn aspecting the 6th brings victory over enemies through patience, health discipline, and service through hard work. The native outlasts opposition.",
            7 to "Saturn aspecting the 7th brings a mature, disciplined partner. Marriage may be delayed but is stable and lasting. The partner may be older or serious.",
            8 to "Saturn aspecting the 8th brings deep transformation through discipline, inheritance delays, and spiritual maturity. The native has profound life changes.",
            9 to "Saturn aspecting the 9th brings philosophical discipline, teacher challenges, and spiritual patience. The native learns through hardship and experience.",
            10 to "Saturn aspecting the 10th brings career discipline, professional delays, and eventual success through hard work. The native is a late bloomer professionally.",
            11 to "Saturn aspecting the 11th brings disciplined gains, patient networking, and delayed but substantial income. The native earns through persistence.",
            12 to "Saturn aspecting the 12th brings spiritual discipline, expenditure control, and solitude for growth. The native may serve in foreign lands or institutions."
        ),
        "Rahu" to mapOf(
            1 to "Rahu aspecting the 1st brings unconventional personality, foreign influence on self, and desire for worldly success. The native is ambitious and unconventional.",
            2 to "Rahu aspecting the 2nd brings unconventional speech, foreign wealth, and desire for material security. The native may earn through technology or foreign connections.",
            3 to "Rahu aspecting the 3rd brings unconventional communication, foreign siblings, and desire for courage. The native is a bold and innovative communicator.",
            4 to "Rahu aspecting the 4th brings unconventional home, foreign property, and desire for domestic change. The native may live abroad or have a unique home.",
            5 to "Rahu aspecting the 5th brings unconventional children, creative innovation, and desire for intellectual success. The native is a creative pioneer.",
            6 to "Rahu aspecting the 6th brings unconventional health, foreign enemies, and desire for service. The native overcomes obstacles through innovation.",
            7 to "Rahu aspecting the 7th brings unconventional partner, foreign marriage, and desire for partnership. The partner may be from a different culture or background.",
            8 to "Rahu aspecting the 8th brings unconventional transformation, hidden knowledge, and desire for depth. The native has powerful occult or research abilities.",
            9 to "Rahu aspecting the 9th brings unconventional philosophy, foreign travel, and desire for wisdom. The native may follow an unconventional spiritual path.",
            10 to "Rahu aspecting the 10th brings unconventional career, foreign profession, and desire for public success. The native is a trailblazer in their field.",
            11 to "Rahu aspecting the 11th brings unconventional gains, foreign networks, and desire for social success. The native earns through innovation and foreign connections.",
            12 to "Rahu aspecting the 12th brings unconventional expenditure, foreign travel, and spiritual desire. The native may serve in foreign lands or have spiritual experiences abroad."
        ),
        "Ketu" to mapOf(
            1 to "Ketu aspecting the 1st brings spiritual personality, detachment from self, and past-life wisdom. The native has a mystical quality and detachment.",
            2 to "Ketu aspecting the 2nd brings spiritual speech, detached wealth, and past-life values. The native may have unusual eating habits or speech patterns.",
            3 to "Ketu aspecting the 3rd brings spiritual communication, detached siblings, and past-life courage. The native communicates with spiritual insight.",
            4 to "Ketu aspecting the 4th brings spiritual home, detached property, and past-life domestic patterns. The native may have an unconventional home life.",
            5 to "Ketu aspecting the 5th brings spiritual children, detached creativity, and past-life intelligence. The native has unusual creative or intellectual gifts.",
            6 to "Ketu aspecting the 6th brings spiritual health, detached enemies, and past-life service. The native overcomes obstacles through spiritual means.",
            7 to "Ketu aspecting the 7th brings spiritual partner, detached marriage, and past-life relationship patterns. The partner may be spiritual or unconventional.",
            8 to "Ketu aspecting the 8th brings deep spiritual transformation, past-life karma, and mystical research. The native has powerful psychic or occult abilities.",
            9 to "Ketu aspecting the 9th brings spiritual wisdom, detached philosophy, and past-life spiritual merit. The native is a natural spiritual teacher.",
            10 to "Ketu aspecting the 10th brings spiritual career, detached profession, and past-life work patterns. The native may work in spiritual or healing fields.",
            11 to "Ketu aspecting the 11th brings spiritual gains, detached networks, and past-life social patterns. The native earns through spiritual communities.",
            12 to "Ketu aspecting the 12th brings spiritual expenditure, foreign travel, and past-life karma completion. The native may serve in foreign lands or ashrams."
        )
    )

    private val SPECIAL_ASPECTS = mapOf(
        "Mars" to mapOf(
            4 to "Mars' 4th aspect brings energy, courage, and protection to the 4th house matters — home, property, mother, and emotional foundation. The native defends their home and family fiercely.",
            8 to "Mars' 8th aspect brings intensity, transformation, and investigative power to the 8th house — hidden matters, inheritance, and sexuality. The native has deep research ability and transformative power."
        ),
        "Jupiter" to mapOf(
            5 to "Jupiter's 5th aspect (Brahma Drishti) brings wisdom, creativity, and blessings to the 5th house — children, education, and intelligence. The native is a natural teacher and creative philosopher.",
            9 to "Jupiter's 9th aspect brings fortune, dharma, and spiritual blessings to the 9th house — father, teachers, and long-distance travel. The native is a spiritual guide and blessed traveler."
        ),
        "Saturn" to mapOf(
            3 to "Saturn's 3rd aspect brings discipline, effort, and structure to the 3rd house — communication, siblings, and courage. The native communicates with patience and builds skills through persistent effort.",
            10 to "Saturn's 10th aspect brings career discipline, professional restructuring, and authority to the 10th house — career, reputation, and public life. The native achieves career success through hard work and patience."
        )
    )

    fun getAspectInterpretation(aspectingPlanet: String, aspectedHouse: Int, aspectType: String): VedicAspectInterpretation? {
        val interpretation = when (aspectType) {
            "7th" -> SEVEN_TH_ASPECT[aspectingPlanet]?.get(aspectedHouse)
            "4th" -> SPECIAL_ASPECTS["Mars"]?.get(4)?.let { "Mars' 4th aspect: $it" }
            "8th" -> SPECIAL_ASPECTS["Mars"]?.get(8)?.let { "Mars' 8th aspect: $it" }
            "5th" -> SPECIAL_ASPECTS["Jupiter"]?.get(5)?.let { "Jupiter's 5th aspect: $it" }
            "9th" -> SPECIAL_ASPECTS["Jupiter"]?.get(9)?.let { "Jupiter's 9th aspect: $it" }
            "3rd" -> SPECIAL_ASPECTS["Saturn"]?.get(3)?.let { "Saturn's 3rd aspect: $it" }
            "10th" -> SPECIAL_ASPECTS["Saturn"]?.get(10)?.let { "Saturn's 10th aspect: $it" }
            else -> null
        } ?: return null

        val strength = when (aspectType) {
            "7th" -> "Full (100%)"
            "4th", "8th" -> "Full (100%)"
            "5th", "9th" -> "Full (100%)"
            "3rd", "10th" -> "Full (100%)"
            else -> "Partial"
        }

        return VedicAspectInterpretation(
            aspectPlanet = aspectingPlanet,
            aspectedHouse = aspectedHouse,
            aspectType = aspectType,
            effect = "Aspect",
            interpretation = interpretation,
            strength = strength
        )
    }

    fun getPlanetAspects(planet: String): Map<String, Map<Int, String>> {
        return when (planet) {
            "Mars" -> mapOf(
                "7th" to (SEVEN_TH_ASPECT["Mars"] ?: emptyMap()),
                "4th" to (mapOf(4 to (SPECIAL_ASPECTS["Mars"]?.get(4) ?: ""))),
                "8th" to (mapOf(8 to (SPECIAL_ASPECTS["Mars"]?.get(8) ?: "")))
            )
            "Jupiter" -> mapOf(
                "7th" to (SEVEN_TH_ASPECT["Jupiter"] ?: emptyMap()),
                "5th" to (mapOf(5 to (SPECIAL_ASPECTS["Jupiter"]?.get(5) ?: ""))),
                "9th" to (mapOf(9 to (SPECIAL_ASPECTS["Jupiter"]?.get(9) ?: "")))
            )
            "Saturn" -> mapOf(
                "7th" to (SEVEN_TH_ASPECT["Saturn"] ?: emptyMap()),
                "3rd" to (mapOf(3 to (SPECIAL_ASPECTS["Saturn"]?.get(3) ?: ""))),
                "10th" to (mapOf(10 to (SPECIAL_ASPECTS["Saturn"]?.get(10) ?: "")))
            )
            else -> mapOf("7th" to (SEVEN_TH_ASPECT[planet] ?: emptyMap()))
        }
    }

    fun getAllAspectedHouses(planet: String): List<Int> {
        return when (planet) {
            "Mars" -> listOf(4, 7, 8)
            "Jupiter" -> listOf(5, 7, 9)
            "Saturn" -> listOf(3, 7, 10)
            else -> listOf(7)
        }
    }
}
