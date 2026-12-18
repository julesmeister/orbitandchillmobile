package com.julesmeister.orbitandchill.service.vedic

import com.julesmeister.orbitandchill.data.PlanetName
import com.julesmeister.orbitandchill.data.VedicEventNature

/**
 * Plain-language meanings for Vimshottari periods.
 * Themes describe a whole major period (dasa); pair texts describe a sub-period
 * (bhukti) of one planet running inside another planet's major period.
 * Natures follow the classical Bhukti tables.
 */
object VedicPeriodMeanings {

    data class PlanetTheme(val headline: String, val summary: String, val areas: List<String>)

    private val G = VedicEventNature.Good
    private val N = VedicEventNature.Neutral
    private val B = VedicEventNature.Bad

    val THEMES: Map<String, PlanetTheme> = mapOf(
        "Sun" to PlanetTheme(
            "Identity, recognition and authority",
            "A chapter about stepping into your own light: career standing, how others see you, and your dealings with bosses, officials and your father. Confidence grows, while pride and clashes with people in charge can surface.",
            listOf("Career standing", "Confidence", "Authority", "Father", "Vitality")
        ),
        "Moon" to PlanetTheme(
            "Feelings, home and nurturing",
            "A chapter centred on your emotional life, home and the people who look after you. Moods, family ties and your relationship with your mother take the foreground, and public life or travel often increase.",
            listOf("Home", "Emotions", "Mother", "Public life", "Comfort")
        ),
        "Mars" to PlanetTheme(
            "Drive, courage and competition",
            "A chapter of energy and push. Ambition, property, siblings and competition come up often, and so do impatience, arguments and minor injuries.",
            listOf("Energy", "Property", "Siblings", "Competition", "Courage")
        ),
        "Mercury" to PlanetTheme(
            "Learning, communication and trade",
            "A chapter of the busy, curious mind. Study, business, writing, deals and friendships are in the foreground, along with nervous energy and a crowded schedule.",
            listOf("Study", "Business", "Communication", "Friends", "Skills")
        ),
        "Jupiter" to PlanetTheme(
            "Growth, wisdom and good fortune",
            "Traditionally one of the kindest chapters. Learning, teachers, children, faith and steady prosperity are its themes, along with a generally more hopeful outlook.",
            listOf("Learning", "Children", "Mentors", "Wealth", "Faith")
        ),
        "Venus" to PlanetTheme(
            "Love, comfort and beauty",
            "The longest chapter, focused on relationships, pleasure and the good things in life. Romance, marriage, art, home comforts and vehicles are classic themes, as is a pull toward indulgence.",
            listOf("Relationships", "Marriage", "Art", "Comfort", "Vehicles")
        ),
        "Saturn" to PlanetTheme(
            "Responsibility, hard work and lasting results",
            "A slow, serious chapter. Duties, work, patience and dealing with limits come first; rewards arrive late but tend to last. Tiredness, loneliness and delays are common along the way.",
            listOf("Work", "Discipline", "Patience", "Elders", "Endurance")
        ),
        "Rahu" to PlanetTheme(
            "Ambition, change and the unfamiliar",
            "A restless chapter of big wants and sudden turns. Foreign places, new technology, unconventional paths and fast rises are its themes, along with confusion, anxiety and things not being quite what they seem.",
            listOf("Ambition", "Foreign places", "Sudden change", "Unconventional paths", "Restlessness")
        ),
        "Ketu" to PlanetTheme(
            "Letting go, inner life and detachment",
            "A quieter chapter that loosens attachments. Endings, spirituality, research and time alone are its themes. Worldly things can feel less important or slip away, while intuition sharpens.",
            listOf("Spirituality", "Endings", "Research", "Solitude", "Intuition")
        )
    )

    fun theme(planet: PlanetName): PlanetTheme? = THEMES[planet.name]

    /** Nature and plain description of [minor]'s sub-period inside [major]'s period. */
    fun subPeriod(major: PlanetName, minor: PlanetName): Pair<VedicEventNature, String> =
        PAIRS["${major.name}-${minor.name}"] ?: (N to "")

    /** A major period is judged by the planet's own sub-period. */
    fun majorPeriod(planet: PlanetName): Pair<VedicEventNature, String> =
        (PAIRS["${planet.name}-${planet.name}"]?.first ?: N) to (THEMES[planet.name]?.summary ?: "")

    private val PAIRS: Map<String, Pair<VedicEventNature, String>> = mapOf(
        "Sun-Sun" to (B to "Pressure from bosses, officials or relatives can run high, and stress may show up as headaches or low energy. Travel, time away from home and concern for your father are traditional themes, with some support from mentors or spiritual people."),
        "Sun-Moon" to (G to "A warmer stretch: favour from people in charge, new ventures, a busier social life and small treats like new clothes. Friends and family feel supportive, with only minor strain in close relationships."),
        "Sun-Mars" to (B to "A heated, restless phase. Arguments, unexpected expenses and run-down health are common themes, though gains through valuables or backing from someone powerful are also possible."),
        "Sun-Mercury" to (N to "A mixed phase: money coming in, a better reputation and new study, alongside nervous tension, friction with relatives and lots of short trips. Some friendships may shift."),
        "Sun-Jupiter" to (G to "A supportive phase for learning, good connections and recognition. Help from friends and influential people, progress despite obstacles, and in some charts the arrival of a child."),
        "Sun-Venus" to (G to "Money, comfort and nicer possessions tend to arrive, along with respect from people in charge. Marriage or a new relationship is a classic theme, as are overindulgence and tiredness."),
        "Sun-Saturn" to (B to "A heavy, slow phase. Family health worries, new rivals, money strain and low energy are traditional themes, and home life can feel unsettled. Debts or loans may come up."),
        "Sun-Rahu" to (B to "An unsettled phase of family disagreements, travel and efforts that don't quite land. Worry, gossip and money leaks are typical themes."),
        "Sun-Ketu" to (B to "A draining phase of mental strain, nervous exhaustion and second-guessing. A long journey or move, tension with relatives and feeling let down by others are common themes."),

        "Moon-Sun" to (N to "A mixed phase. Recognition and the upper hand over rivals sit alongside fevers or eye strain, travel, money going out and concern for your parents' health."),
        "Moon-Moon" to (G to "A gentle, rewarding phase for learning, music, love and good company. Better health, travel to meaningful places, a home move, marriage or a new child are classic themes."),
        "Moon-Mars" to (B to "A prickly phase: disputes with friends, relatives or a partner, rushed decisions and money slipping away. Minor injuries, fevers and tension with siblings are traditional themes."),
        "Moon-Mercury" to (G to "A bright phase for the mind: study, new skills, disputes settled and money coming in, often through your mother's side of the family. Joy through children or romance, with some pull toward betting or excess."),
        "Moon-Jupiter" to (G to "A prosperous, comfortable phase. Property, support from people in charge, projects that succeed and the birth of a child are classic themes."),
        "Moon-Venus" to (G to "Comfort and pleasant surroundings, with gains through a partner, new property and celebrations. Spending on weddings or other happy events, with some health ups and downs."),
        "Moon-Saturn" to (B to "A lonely, heavy phase. Distance from a partner, worry about your mother, digestive trouble, harsh words and losing touch with friends are traditional themes."),
        "Moon-Rahu" to (B to "An anxious phase. Health scares, friction with people in authority, gossip, a home move and tension with a partner or parents are classic themes. Skin trouble may appear."),
        "Moon-Ketu" to (B to "A troubled phase for the mind, with worry, criticism and family health concerns. Stomach trouble, fevers, rashes and drifting into the wrong company are traditional themes."),

        "Mars-Sun" to (N to "Rivals are beaten and your reputation grows, sometimes with long trips abroad. Clashes with elders, fevers and friction with relatives are common at the same time."),
        "Mars-Moon" to (G to "A comfortable, profitable phase: money comes in, home improvements happen, and relationships feel warm and passionate."),
        "Mars-Mars" to (B to "The most heated phase of this chapter. Short temper, sibling tension, plans that fall through, trouble with people in charge and the risk of injuries or skin and blood problems are traditional themes."),
        "Mars-Mercury" to (N to "A mixed phase. Marriage plans, new skills, trade and wins in disputes come alongside gossip, stress and minor bites or stings."),
        "Mars-Jupiter" to (G to "A turning point that ends a rough patch. Support from people in authority, money, celebrations, a child, better health and a good name are classic themes."),
        "Mars-Venus" to (G to "Property, money and domestic happiness, plus romance, festivities and enjoyable travel. Minor skin eruptions and family gossip are the small downsides."),
        "Mars-Saturn" to (B to "A tough phase of money losses, illness, possible surgery, disputes with authorities and worry about your position at work. Lawsuits and property disputes are traditional themes."),
        "Mars-Rahu" to (B to "An unpredictable phase. Trouble with authorities or theft, money losses, skin problems, a move or foreign travel, gossip and a partner's health are classic themes."),
        "Mars-Ketu" to (B to "A phase of quarrels with difficult people, family disputes and money lost through poor decisions, with a sense of having many opponents."),

        "Mercury-Sun" to (B to "Head and stomach aches, loss of standing, conflict with people in charge and a partner's health are traditional themes, though some money still comes in."),
        "Mercury-Moon" to (N to "A mixed phase. Money through trade, land or the women in your life, alongside relationship friction, minor injuries and plans that don't hold together."),
        "Mercury-Mars" to (N to "Dangers and rivals fade and generosity earns a good name, while irritability, fevers, minor injuries and temptations like drinking or gambling are also part of this phase."),
        "Mercury-Mercury" to (G to "A sharp, productive phase. A nicer home, success in what you start, business gains, a growing family and progress in maths, arts or technical skills."),
        "Mercury-Jupiter" to (N to "Property, trade, good credit and backing from superiors, with marriage or a child possible. Friction with friends, relatives or elders runs alongside."),
        "Mercury-Venus" to (G to "A happy, well-rounded phase: money, nice things, a settled married life, thriving relatives and growing trade. An engagement is a classic theme for those who are single."),
        "Mercury-Saturn" to (B to "A phase of setbacks and worry, with health fears, debt, family strain and trouble with people from abroad. Some money still comes in, sometimes through small backers."),
        "Mercury-Rahu" to (B to "A phase of bad company and an unsettled position. Property or legal disputes, heat-related or skin trouble and restless sleep are traditional themes, with some help from friends."),
        "Mercury-Ketu" to (B to "A low phase: loss of work or direction, aimless wandering, worry about relatives and business setbacks."),

        "Jupiter-Sun" to (N to "Rivals are beaten and money and support from authorities arrive. Health is generally good, though physical stamina may dip."),
        "Jupiter-Moon" to (G to "Prosperity, a good name, property, good food and joy through children. A daughter's birth or a family wedding are classic themes."),
        "Jupiter-Mars" to (B to "Disappointments, theft or loss, illness and job changes are traditional themes, though pilgrimage and adventure can also bring some reward."),
        "Jupiter-Mercury" to (G to "Money through trade or skill, happy events at home, closer family ties, growing knowledge and support from authorities."),
        "Jupiter-Jupiter" to (G to "The richest phase of this chapter: property, a happy home, career benefits, children, recognition and success in most efforts. Travel and pilgrimage are common."),
        "Jupiter-Venus" to (G to "New appointments, savings, family reunions, marital happiness and success at work. Land or property gains, with some gossip along the way."),
        "Jupiter-Saturn" to (B to "A weary phase: low mood, aches, business trouble and strain with a partner or relatives. Some wealth still grows in the background."),
        "Jupiter-Rahu" to (B to "A phase of health worries and money drains, with income from unusual or unconventional sources."),
        "Jupiter-Ketu" to (N to "Pilgrimage and spiritual interests, alongside a home move, distance from loved ones and possible changes or losses in business."),

        "Venus-Sun" to (B to "An anxious phase where things feel shaky: friction at home, over children or property, and head, stomach or eye trouble."),
        "Venus-Moon" to (G to "Gains through education, children and vehicles, and wishes coming true. Early tension with a partner tends to settle into a happier home."),
        "Venus-Mars" to (N to "Plenty of effort and income, marriage and property, alongside eye strain, overindulgence and a pull toward pleasure over duty."),
        "Venus-Mercury" to (G to "Pleasure, learning, music and success in legal matters. Joy through partner and children, rising income and good health."),
        "Venus-Jupiter" to (G to "Income settles and work brings gains, with support from employers, marriage and a growing family name. Some friction with religious or traditional figures."),
        "Venus-Venus" to (G to "Pleasure at its height: money flows, rivals fade, recognition grows and children may arrive."),
        "Venus-Saturn" to (B to "Land and money may come, but health dips, appetite fades and habits like drinking or gambling are traditional themes."),
        "Venus-Rahu" to (B to "A phase of withdrawal and big changes in your surroundings. Family quarrels, schemes and false friends are traditional themes, though lost property may return."),
        "Venus-Ketu" to (B to "A sad, draining phase: family loss, tension with a partner, weakness and slowly falling wealth. Traditionally things brighten toward the end."),

        "Saturn-Sun" to (B to "A hard phase with worries over partner and children, trouble from authorities, eye trouble and painful health issues."),
        "Saturn-Moon" to (B to "Friction with friends and family, money and property strain, and colds or fluid trouble. Things that were pawned or lost come back after a while, and some money arrives."),
        "Saturn-Mars" to (B to "Blame, strife, moving from place to place, losses through fraud or theft, and serious illness are traditional themes."),
        "Saturn-Mercury" to (G to "A productive phase within a heavy chapter: income, children, knowledge, support from superiors and success in farming or commerce."),
        "Saturn-Jupiter" to (G to "Devotion, family happiness, more comfort, help from superiors and a rise in rank."),
        "Saturn-Venus" to (G to "A happy phase: favours, gifts, business profit, a growing family and wins over rivals, sometimes with gains through a partner's family."),
        "Saturn-Saturn" to (B to "The heaviest phase of this chapter: illness, worry, money and family losses, serious disputes and exhaustion."),
        "Saturn-Rahu" to (B to "Aches and fevers, losses through authorities or rivals, and a sense of mounting trouble."),
        "Saturn-Ketu" to (B to "Sickness, conflicts with difficult people, family quarrels and money losses, plus restless sleep and bad dreams."),

        "Rahu-Sun" to (N to "Fevers and dizziness, family friction and moves, alongside support from influential people, exam success and a good reputation. A busy, unsettled mind runs through it."),
        "Rahu-Moon" to (G to "Plenty of enjoyment, good harvests, money and family closeness, along with moves, travel overseas and some worry over partner and children."),
        "Rahu-Mars" to (B to "Trouble from authorities, fire or theft, lost disputes and family money problems. Muddled thinking and forgetfulness are traditional themes."),
        "Rahu-Mercury" to (N to "Busy and social: friends, family, money and marriage plans early on, with rivals building later through your own actions. Trade gains, with some risk of schemes and showing off."),
        "Rahu-Jupiter" to (G to "Rivals and illness fade, and support from people in power brings money, children and success in your efforts. A family wedding is a classic theme."),
        "Rahu-Venus" to (G to "Vehicles and things from abroad, friendly alliances and a partner who brings good fortune, with some risk of false friends. Land, a child or marriage are classic themes."),
        "Rahu-Saturn" to (B to "Gossip, bad associations, separation from a partner, constant disputes and aches. Living far from home is a traditional theme."),
        "Rahu-Rahu" to (B to "A confusing phase: anxiety, family quarrels, scandal, illness and money losses. Moves, transfers and wandering far from home are common."),
        "Rahu-Ketu" to (B to "An unsettled phase of irregular meals, illness, injuries, trouble with a partner or superiors, and loss of standing."),

        "Ketu-Sun" to (B to "Disappointment, aches, obstacles at work and family illness, with a long trip away. Knowledge still grows."),
        "Ketu-Moon" to (B to "Relationship disputes, worries over children and money losses, though some financial success comes too."),
        "Ketu-Mars" to (B to "Friction with partner, children and siblings, illness, opponents and blocked progress. Fevers and surgery are traditional themes."),
        "Ketu-Mercury" to (N to "Time with relatives and friends and gains from knowledge, alongside worries over children, failed plans and deception."),
        "Ketu-Jupiter" to (G to "Relief from illness, property, children, profitable deals and good connections. Marriage is a classic theme for those who are single."),
        "Ketu-Venus" to (G to "Wealth, happiness, a child and success early on, with illness and family strain toward the end."),
        "Ketu-Saturn" to (B to "A heavy phase: separation, rivals, money and property losses, a move and worries about a partner's health."),
        "Ketu-Rahu" to (B to "Losses of land, property and reputation, quarrels with friends and a feeling of being stuck."),
        "Ketu-Ketu" to (B to "Worry for partner and children, money and happiness slipping, emotional distance from family and a sense of restriction.")
    )
}
