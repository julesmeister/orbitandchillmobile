package com.julesmeister.orbitandchill.service

import com.julesmeister.orbitandchill.data.PlanetName
import com.julesmeister.orbitandchill.data.VedicEventNature

data class GocharaResult(
    val planet: PlanetName,
    val house: Int,
    val nature: VedicEventNature,
    val description: String
)

object VedicGocharaData {

    fun getGocharaNature(planet: PlanetName, houseFromMoon: Int): GocharaResult {
        val pair = GOCHARA[planet.name]?.get(houseFromMoon)
        return if (pair != null) {
            GocharaResult(planet, houseFromMoon, pair.first, pair.second)
        } else {
            GocharaResult(planet, houseFromMoon, VedicEventNature.Neutral, "No data")
        }
    }

    fun getGocharaForHouse(houseFromMoon: Int): List<GocharaResult> {
        return PlanetName.all().filter { it.name in GOCHARA }.map { planet ->
            getGocharaNature(planet, houseFromMoon)
        }
    }

    private val GOCHARA = mapOf(
        "Sun" to mapOf(
            1 to (VedicEventNature.Bad to "When the Sun traverses through the Rasi occupied by the Moon, the person suffers from loss of wealth, loss of prestige, sickness and will have many obstacles and aimless travels. Financial loss, discomfort, chest pain and aimless journey."),
            2 to (VedicEventNature.Bad to "When he transits in the 2nd house, there will be loss of wealth, he will suffer deceit, he will have full of financial worries. Increase of expenditure, eye trouble, deceit and unhappiness."),
            3 to (VedicEventNature.Good to "In the 3rd house there will be advent of money, happiness, relief from diseases, recognition from superiors, honours and courage. Increase of emoluments, freedom from sickness and destruction of enemies."),
            4 to (VedicEventNature.Bad to "In the 4th house, there will be diseases, constant attacks from opponents, no peace of mind, pressure from creditors, and sorrow and misery. Quarrels with wife, unhappiness in conjugal life and the general ailments."),
            5 to (VedicEventNature.Bad to "The Sun transiting the 5th will cause mental agitation, ill-health, embarrassment and accidents. Increase of enemies and physical indisposition."),
            6 to (VedicEventNature.Good to "The Sun in the 6th gives rise to release from sorrows, worries and troubles, destruction of enemies and peace of mind. Success over enemies, joy and good health."),
            7 to (VedicEventNature.Bad to "The Sun transiting the 7th, produces wearisome travelling, colic and anal troubles, humiliation and sickness. Wearisome travelling, chest pain and stomach troubles."),
            8 to (VedicEventNature.Bad to "In the 8th, Sun's progress gives rise to quarrels with friends, diseases, high blood pressure, royal and official displeasure. Misunderstandings with or separation from wife."),
            9 to (VedicEventNature.Bad to "The Sun's transit in the 9th house will cause to the native danger, humiliation, dependency, disappointment and separation. Accidents, stomach trouble, mental worry and opposition."),
            10 to (VedicEventNature.Good to "One will accomplish his desire and plans, and success will attend on all kinds of undertakings when the Sun is in the 10th. Success in endeavors, honour and realisation of ambition."),
            11 to (VedicEventNature.Good to "In the 11th, the passage of the Sun will confer on a person honour, health, wealth and success. Great success, respect, freedom from disease and prosperity."),
            12 to (VedicEventNature.Bad to "When the Sun passes through the 12th house, there will be sorrow, creation of a situation which causes loss to everything, quarrels and ill-health.")
        ),
        "Moon" to mapOf(
            1 to (VedicEventNature.Good to "When the Moon transits the sign occupied by her at the time of birth of a person, the native will get excellent food, bed and clothes. Good food, comforts and clothes."),
            2 to (VedicEventNature.Bad to "When the Moon passes through the 2nd house, loss of respect and of money and obstacles in the way of success are to be predicted. Loss of respect, money and increase of obstacles."),
            3 to (VedicEventNature.Good to "In the 3rd house, the native gets clothes, pleasure from wife and finance. Domestic happiness and access to money."),
            4 to (VedicEventNature.Bad to "In the 4th, he becomes mentally uneasy. Loss of trust in others and lack of peace of mind."),
            5 to (VedicEventNature.Bad to "In the 5th, suffers from humility, ill-health, pain of mind and other obstacles. Indisposition, grief and disappointment."),
            6 to (VedicEventNature.Good to "In the 6th, enjoys wealth, health, comfort, redemption from enemies. Happiness, success over enemies and good health."),
            7 to (VedicEventNature.Good to "7th house, conveyances, good food and financial equilibrium. Respect from others and sudden influx of unexpected resources."),
            8 to (VedicEventNature.Bad to "The Moon transiting the 8th produces misery, ill-health and fear from unexpected sources. Apprehension, uneasiness and worry."),
            9 to (VedicEventNature.Bad to "In the 9th from herself, pain of mind, chest pain, fatigue of body and the like are caused. Mental pain, stomach trouble and incarceration."),
            10 to (VedicEventNature.Good to "When the Moon passes through the 10th house, success will attend in every sphere of activity. Success, authority and position, realisation of ambition."),
            11 to (VedicEventNature.Good to "In the 11th house, the person will enjoy prosperity, will get wealth and new friends. Prosperity, new friends and good income."),
            12 to (VedicEventNature.Bad to "When the Moon transits through the 12th sign. He suffers from accidents and injuries. Injuries due to fall from vehicles and increased expenditure.")
        ),
        "Mars" to mapOf(
            1 to (VedicEventNature.Bad to "Loss of money, quarrels with relatives, enmity with friends. Bodily ailments and mental distress."),
            2 to (VedicEventNature.Bad to "Diseases, loss of wealth, mental worry and troubles through enemies. Expenditure on undesirable things."),
            3 to (VedicEventNature.Good to "Acquisition of wealth, happiness, success over enemies, honour and favours from superiors."),
            4 to (VedicEventNature.Bad to "Quarrels, fear from enemies and rulers, loss of wealth and distress. Displeasure of superiors."),
            5 to (VedicEventNature.Bad to "Loss of wealth, mental anxiety, sickness of children, and enmity. Troubles through sons."),
            6 to (VedicEventNature.Good to "Good health, victory over enemies, acquisition of wealth and happiness. Freedom from diseases."),
            7 to (VedicEventNature.Bad to "Disputes with wife, misunderstandings, loss of money and eye troubles."),
            8 to (VedicEventNature.Bad to "Danger from fire, theft or weapons, diseases, loss of wealth. Fear of death."),
            9 to (VedicEventNature.Bad to "Quarrels with elders, lack of mental peace, obstacles and physical troubles."),
            10 to (VedicEventNature.Good to "Success, honour, prosperity, and happiness. Good results in professional matters."),
            11 to (VedicEventNature.Good to "Acquisition of wealth, happiness, honour, and success over enemies."),
            12 to (VedicEventNature.Bad to "Loss of wealth, many obstacles, quarrels and physical troubles. Increased expenditure.")
        ),
        "Mercury" to mapOf(
            1 to (VedicEventNature.Bad to "Mental anxiety, quarrels, loss of money, and fear from enemies."),
            2 to (VedicEventNature.Bad to "Loss of wealth, disrespect, obstacles and mental worry. Financial instability."),
            3 to (VedicEventNature.Good to "Acquisition of wealth, new friends, happiness, and success in undertakings."),
            4 to (VedicEventNature.Bad to "Mental anxiety, loss of wealth, sickness, and quarrels with relatives."),
            5 to (VedicEventNature.Bad to "Mental worry, sickness to children, loss of wealth, and fear from enemies."),
            6 to (VedicEventNature.Good to "Success, honour, good health, victory over enemies, acquisition of wealth."),
            7 to (VedicEventNature.Bad to "Disputes, mental anxiety, diseases, and expenditure on undesirable things."),
            8 to (VedicEventNature.Good to "Gains, happiness, success in undertakings, honour, and good health."),
            9 to (VedicEventNature.Bad to "Mental worry, obstacles, delay in undertakings, quarrels with elders."),
            10 to (VedicEventNature.Good to "Success, honour, prosperity, good income, and happiness."),
            11 to (VedicEventNature.Good to "Acquisition of wealth, happiness, success, and prosperity."),
            12 to (VedicEventNature.Bad to "Loss of wealth, obstacles, humiliation, and many troubles.")
        ),
        "Jupiter" to mapOf(
            1 to (VedicEventNature.Bad to "Loss of money, mental worry, obstacles and possible change of residence."),
            2 to (VedicEventNature.Good to "Acquisition of wealth, good food, happiness, and success in undertakings."),
            3 to (VedicEventNature.Bad to "Disgrace, loss of wealth, mental worry and possible change of residence."),
            4 to (VedicEventNature.Bad to "Diseases, mental anxiety, obstacles, and quarrels with friends."),
            5 to (VedicEventNature.Good to "Acquisition of wealth and knowledge, happiness, birth of children, honour."),
            6 to (VedicEventNature.Bad to "Loss of wealth, obstacles, diseases, and humiliation. Enemies prosper."),
            7 to (VedicEventNature.Bad to "Misunderstandings with wife, loss of money, obstacles and diseases."),
            8 to (VedicEventNature.Bad to "Fear from enemies and rulers, diseases, possible change of residence."),
            9 to (VedicEventNature.Good to "Religious inclination, honour, prosperity, happiness and good health."),
            10 to (VedicEventNature.Bad to "Loss of wealth and position, mental worry, obstacles in undertakings."),
            11 to (VedicEventNature.Good to "Acquisition of wealth, honour, happiness, success and good health."),
            12 to (VedicEventNature.Bad to "Mental worry, obstacles, diseases, loss of wealth and fear from enemies.")
        ),
        "Venus" to mapOf(
            1 to (VedicEventNature.Bad to "Mental worry, diseases, loss of money and obstacles."),
            2 to (VedicEventNature.Good to "Acquisition of wealth, happiness, good food and domestic comforts."),
            3 to (VedicEventNature.Good to "Happiness, success, acquisition of wealth, new clothes and ornaments."),
            4 to (VedicEventNature.Good to "Domestic happiness, acquisition of conveyances, good food, respect and honour."),
            5 to (VedicEventNature.Good to "Acquisition of knowledge, prosperity, happiness through children, honour."),
            6 to (VedicEventNature.Bad to "Diseases, mental anxiety, obstacles, loss of wealth, fear from enemies."),
            7 to (VedicEventNature.Good to "Happiness, good food, success, honour and acquisition of conveyances."),
            8 to (VedicEventNature.Good to "Acquisition of wealth, happiness, success in undertakings and good health."),
            9 to (VedicEventNature.Good to "Happiness, prosperity, acquisition of wealth, honour and religious inclinations."),
            10 to (VedicEventNature.Bad to "Loss of wealth, humiliation, obstacles and fear from enemies."),
            11 to (VedicEventNature.Good to "Acquisition of wealth, happiness, success, honour and prosperity."),
            12 to (VedicEventNature.Good to "Acquisition of new friends, money, perfumes and clothes, domestic happiness.")
        ),
        "Saturn" to mapOf(
            1 to (VedicEventNature.Bad to "Diseases, loss of wealth, mental anxiety, obstacles and humiliation."),
            2 to (VedicEventNature.Bad to "Loss of wealth and position, mental worry, sickness, fear from enemies."),
            3 to (VedicEventNature.Good to "Acquisition of wealth, happiness, success, honour and good servants."),
            4 to (VedicEventNature.Bad to "Quarrels, diseases, loss of wealth, mental anxiety, fear from enemies."),
            5 to (VedicEventNature.Bad to "Loss of wealth, mental worry, sickness to children, fear from enemies."),
            6 to (VedicEventNature.Good to "Good health, success over enemies, acquisition of wealth and happiness."),
            7 to (VedicEventNature.Bad to "Misunderstandings with wife, diseases, loss of money, obstacles."),
            8 to (VedicEventNature.Bad to "Fear of death, diseases, loss of wealth, possible imprisonment."),
            9 to (VedicEventNature.Bad to "Loss of wealth and position, quarrels, mental anxiety, many obstacles."),
            10 to (VedicEventNature.Bad to "Loss of wealth and position, mental worry, fear from enemies and rulers."),
            11 to (VedicEventNature.Good to "Acquisition of wealth, happiness, success, honour and prosperity."),
            12 to (VedicEventNature.Bad to "Loss of wealth, many obstacles, diseases, quarrels and humiliation.")
        ),
        "Rahu" to mapOf(
            1 to (VedicEventNature.Bad to "Loss of wealth, mental anxiety, quarrels, fear from enemies and diseases."),
            2 to (VedicEventNature.Bad to "Loss of wealth, obstacles, mental worry, fear from enemies."),
            3 to (VedicEventNature.Bad to "Quarrels with brothers, loss of wealth, mental anxiety, obstacles."),
            4 to (VedicEventNature.Bad to "Domestic unhappiness, loss of wealth, diseases and mental anxiety."),
            5 to (VedicEventNature.Bad to "Loss of wealth, mental worry, sickness to children, fear from enemies."),
            6 to (VedicEventNature.Good to "Good health, success over enemies, acquisition of wealth and happiness."),
            7 to (VedicEventNature.Bad to "Misunderstandings with wife, loss of wealth, diseases, obstacles."),
            8 to (VedicEventNature.Bad to "Fear of death, diseases, loss of wealth, humiliation and obstacles."),
            9 to (VedicEventNature.Bad to "Loss of wealth, obstacles, mental anxiety, quarrels with superiors."),
            10 to (VedicEventNature.Bad to "Loss of position, mental worry, obstacles, humiliation."),
            11 to (VedicEventNature.Good to "Acquisition of wealth, happiness, success, honour and prosperity."),
            12 to (VedicEventNature.Bad to "Loss of wealth, many obstacles, diseases, fear from enemies.")
        ),
        "Ketu" to mapOf(
            1 to (VedicEventNature.Bad to "Diseases, loss of wealth, mental anxiety, fear from poison and weapons."),
            2 to (VedicEventNature.Bad to "Loss of wealth, mental worry, fear from enemies, eye troubles."),
            3 to (VedicEventNature.Bad to "Quarrels with brothers, loss of wealth, mental anxiety, fear from enemies."),
            4 to (VedicEventNature.Bad to "Domestic unhappiness, loss of wealth, diseases, fear from enemies."),
            5 to (VedicEventNature.Bad to "Loss of wealth, mental worry, sickness to children, obstacles."),
            6 to (VedicEventNature.Good to "Good health, success over enemies, acquisition of wealth and happiness."),
            7 to (VedicEventNature.Bad to "Fear from enemies, loss of wealth, diseases, mental anxiety."),
            8 to (VedicEventNature.Bad to "Fear of death, diseases, loss of wealth, many obstacles."),
            9 to (VedicEventNature.Bad to "Quarrels with superiors, loss of position, mental worry, obstacles."),
            10 to (VedicEventNature.Bad to "Loss of position, mental worry, fear from enemies and obstacles."),
            11 to (VedicEventNature.Good to "Acquisition of wealth, happiness, success, honour and prosperity."),
            12 to (VedicEventNature.Bad to "Loss of wealth, many obstacles, diseases, fear from enemies.")
        )
    )
}
