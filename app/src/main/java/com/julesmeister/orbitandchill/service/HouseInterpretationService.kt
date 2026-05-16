package com.julesmeister.orbitandchill.service

/**
 * House Interpretation Service
 *
 * Provides detailed interpretations for planets in houses and house cusp signs
 * Ported from React project's houseInterpretations.ts
 * REWRITTEN: Oct 23, 2025 - Planet-in-House interpretations now in beginner-friendly language
 */
object HouseInterpretationService {

    /**
     * Get interpretation for a planet or celestial point in a specific house
     * @param planet Planet or celestial point name (lowercase)
     *               Planets: sun, moon, mercury, venus, mars, jupiter, saturn, uranus, neptune, pluto
     *               Celestial points: chiron, lilith, northnode, southnode, partoffortune, vertex
     * @param house House number (1-12)
     * @return Interpretation text for the planet/point in that house
     */
    fun getPlanetInHouseInterpretation(planet: String, house: Int): String {
        if (house < 1 || house > 12) {
            return "Invalid house number: $house"
        }

        // Check if this is a celestial point or angular point first
        val planetNormalized = planet.lowercase().replace(" ", "")
        val celestialPoints = listOf(
            "chiron", "lilith", "blackmoonlilith",
            "northnode", "nn", "southnode", "sn",
            "partoffortune", "pof", "vertex",
            "ascendant", "ac", "asc",
            "ic", "imumcoeli",
            "mc", "midheaven",
            "dc", "descendant"
        )

        if (planetNormalized in celestialPoints) {
            return CelestialPointHouseInterpretationService.getCelestialPointInHouseInterpretation(planetNormalized, house)
        }

        // Otherwise, handle traditional planets
        val interpretations = when (planetNormalized) {
            "sun" -> sunInHouse
            "moon" -> moonInHouse
            "mercury" -> mercuryInHouse
            "venus" -> venusInHouse
            "mars" -> marsInHouse
            "jupiter" -> jupiterInHouse
            "saturn" -> saturnInHouse
            "uranus" -> uranusInHouse
            "neptune" -> neptuneInHouse
            "pluto" -> plutoInHouse
            else -> return "Interpretation not available for $planet"
        }

        return interpretations[house] ?: "Interpretation not available for $planet in house $house"
    }

    /**
     * Get interpretation with practical scenario for a planet in a house
     * @param planet Planet name (lowercase)
     * @param house House number (1-12)
     * @return Combined interpretation and scenario text
     */
    fun getPlanetInHouseInterpretationWithScenario(planet: String, house: Int): String {
        val baseInterpretation = getPlanetInHouseInterpretation(planet, house)
        val scenario = HouseScenariosService.getScenario(planet, house)

        return if (scenario.isNotEmpty()) {
            "$baseInterpretation\n\n$scenario"
        } else {
            baseInterpretation
        }
    }

    /**
     * Get related interpretations for a planet in a house
     * @param planet Planet name (lowercase)
     * @param house House number (1-12)
     * @return List of cross-references to related interpretations
     */
    fun getRelatedInterpretations(planet: String, house: Int): List<CrossReference> {
        return CrossReferenceService.getRelatedForPlanetInHouse(planet, house)
    }

    /**
     * Get interpretation for a sign on a house cusp
     * @param house House number (1-12)
     * @param sign Sign name (lowercase: aries, taurus, gemini, etc.)
     * @return Interpretation text for that sign on the house cusp
     */
    fun getHouseCuspSignInterpretation(house: Int, sign: String): String {
        if (house < 1 || house > 12) {
            return "Invalid house number: $house"
        }

        val interpretations = houseCuspSigns[house]
        return interpretations?.get(sign.lowercase())
            ?: "${sign.replaceFirstChar { it.uppercase() }} on the ${house}th house cusp brings the qualities of this sign to matters related to this life area."
    }

    // Sun in Houses - WHO you are shows up WHERE
    private val sunInHouse = mapOf(
        1 to "YOU are your whole personality. Like, what people see IS you. No filter. You walk into a room and people notice. Your vibe, your energy, your whole presence - that's your identity. You're naturally confident about being yourself. Leadership? You just do it without thinking. Being visible and authentic is your thing.",

        2 to "Your identity IS what you value. Your worth comes from what you build, own, create. Money and stuff aren't just nice to have - they're part of who you ARE. You feel most yourself when you're building security. You've got a talent for attracting resources. Your confidence grows with your bank account.",

        3 to "You ARE the communicator. Your identity lives in your words, ideas, connections. You find yourself through talking, learning, teaching. Constantly curious. Always connecting dots. You might write, teach, or just be the person everyone talks to. Your siblings or neighbors matter more than for most people.",

        4 to "Home IS you. Family IS you. Your roots define you. You might be the family anchor or find your deepest fulfillment in domestic life. Your sense of self comes from where you came from and what you're building as emotional security. Private life matters more than public image.",

        5 to "You ARE creative expression. Romance, art, play, kids - that's where your identity lives. You shine when you're creating or loving or playing. Drama? Yeah, you bring it. Entertainment, children, creative work - these aren't hobbies, they're WHO YOU ARE. You need to express yourself to feel alive.",

        6 to "You find yourself through being useful. Service, health, daily work - that's where your identity lives. You feel most YOU when you're helping, fixing, improving. Your routine isn't boring - it's how you express who you are. You might be known for your work ethic or health dedication.",

        7 to "You find yourself through OTHER PEOPLE. Seriously. Partnerships define you. You discover who you are by being in relationship. You're naturally good at cooperation, seeing others' perspectives. But you might struggle knowing who you are when you're alone. Your identity emerges through the mirror of partnership.",

        8 to "Your identity involves DEPTH. Transformation, intensity, what's hidden - that's your zone. You're drawn to psychology, mysteries, shared resources, power dynamics. You find yourself through intense experiences. Crisis? You handle it. Other people's money or secrets? You get involved. Your self-concept transforms repeatedly.",

        9 to "You ARE the seeker. Higher learning, travel, philosophy, meaning - that's your identity. You find yourself through expanding horizons. Teaching, publishing, exploring foreign cultures - these aren't interests, they're WHO YOU ARE. Your sense of purpose requires growth and understanding.",

        10 to "Your identity IS your public life. Career, reputation, what you're known for - that's who you are. You're naturally ambitious. You NEED recognition and achievement to feel like yourself. You might be well-known or just driven to be. Professional success isn't optional - it's core to your identity.",

        11 to "You find yourself through GROUPS. Friends, causes, community, future visions - that's where your identity lives. You discover who you are through collective efforts. You might be known for your ideals or ability to inspire social change. Friendship isn't just nice - it's essential to knowing yourself.",

        12 to "Your identity lives in the UNSEEN. Spirituality, compassion, service, what's hidden - that's you. You might work behind the scenes or in institutions. Your ego isn't loud. You find yourself by transcending yourself. Serving something bigger than you is how you become yourself. Solitude reveals you."
    )

    // Moon in Houses - WHERE your emotional life happens
    private val moonInHouse = mapOf(
        1 to "Your feelings ARE your personality. Everyone can see your emotions on your face. You can't hide what you feel - it shows. You're moody and that's just... you. People see you as nurturing, caring, protective. Your emotions change your whole vibe and even how you look. Super instinctive reactions to everything.",

        2 to "You need MONEY to feel emotionally okay. Seriously. Financial security = emotional security for you. When your bank account is good, you feel good. When it's not? Anxiety city. You might get emotionally attached to your stuff. Income might fluctuate with your moods. Material comfort isn't shallow - it's how you feel safe.",

        3 to "Your emotions live in your WORDS. You process feelings by talking about them. You need to communicate what you feel to understand what you feel. Close emotional bonds with siblings or neighbors. Your feelings change FAST - like every conversation shifts your mood. Mental stimulation is emotional nourishment for you.",

        4 to "HOME. That's where your emotions live. This is Moon's natural spot - you're EXTRA emotional about family and home. Your house is your emotional sanctuary. Family stuff hits you deep. You're super nurturing, maybe even psychic about loved ones' needs. Private life = emotional life.",

        5 to "Your heart is DRAMATIC. Big feelings about romance, creativity, kids. You express emotions through art or play. Your romantic life is your emotional center. Children (yours or others') touch your heart deeply. Joy and play aren't optional - they're emotional necessities. Creative expression = emotional expression.",

        6 to "You feel good when you're USEFUL. Your emotions tie to your daily routine, health, work. When your routine is off, your emotions are off. Service makes you feel emotionally fulfilled. You might be drawn to healing work. Your mood affects your health and vice versa. Being helpful = feeling secure.",

        7 to "Your emotional life happens through OTHER PEOPLE. Relationships are your emotional anchor. You find emotional security through partnerships. You're naturally caring in relationships but maybe too dependent emotionally. You need someone to nurture and someone to nurture you. Alone? You don't know how to feel.",

        8 to "Your emotions are INTENSE. Deep. Transformative. You don't do surface feelings. Emotional crises? They happen. And they change you. You've got crazy psychological insight into emotions - yours and others'. You're drawn to emotional depth and transformation. Light and fluffy? Not your emotional style.",

        9 to "Big ideas and beliefs affect your FEELINGS. Travel, philosophy, learning - these touch your heart. You get emotionally moved by meaning and wisdom. Foreign cultures might feel like emotional home. Your emotions need expansion and growth. Beliefs aren't just mental - they're deeply felt.",

        10 to "Your emotions are PUBLIC. Your career involves your heart somehow. You might be known for being nurturing or caring. Professional success affects your emotional state deeply. Your feelings might literally be part of your job. People see your emotional nature as part of your public image.",

        11 to "You feel through FRIENDS and groups. Your social circle is your emotional family. Causes and ideals touch your heart. You get emotionally invested in collective stuff - communities, movements, future visions. Friendship isn't casual - it's where your emotional satisfaction lives.",

        12 to "Your emotional life is HIDDEN. Private. Maybe even from yourself. You feel everyone else's emotions like they're yours. Psychic sensitivity is real for you. Drawn to spiritual or charitable emotional expression. Subconscious patterns run your feelings. Solitude might be where you actually feel your feelings."
    )

    // Mercury in Houses - WHERE your mind lives
    private val mercuryInHouse = mapOf(
        1 to "You ARE your thoughts. Your mind is literally your personality. People know you as 'the smart one' or 'the talker.' You think fast, talk constantly, ask questions, make connections. Your identity is intellectual. Communication isn't a skill - it's WHO YOU ARE. Quick-witted. Always learning. Always curious.",

        2 to "Your mind is on MONEY. Values. Resources. Practical stuff. You think about finances, possessions, what things are worth. Business-minded. Your ideas need to make actual money or build something real to matter. You might talk about money a lot. Good at business communication. Ideas = value.",

        3 to "Mercury's HOME. You're EXTRA communicative, curious, articulate. Constantly learning, reading, talking, writing, connecting. Your neighborhood matters. Siblings matter. Short trips matter. You might work in media, teaching, writing, driving. Your mind needs constant stimulation or you go nuts. Communication is your zone.",

        4 to "Your mind lives at HOME. You think about family, roots, emotional security. You might work from home or in real estate. You communicate with emotional awareness. Family history fascinates you. Your thinking is influenced by feelings and tradition. Home office? Perfect for you.",

        5 to "You think CREATIVELY. Your mind is playful, dramatic, fun. You express ideas through art, entertainment, stories. You might teach kids or write creatively. Thinking isn't serious work - it's creative expression. Romance inspires your mind. Kids inspire your mind. Play inspires your mind.",

        6 to "Your mind is PRACTICAL. Analytical. Problem-solving. You think about health, work, efficiency, improvement. Perfect for technical writing, healthcare communication, service industries. Your daily routine includes mental work. You communicate to help and fix things. Details matter to you.",

        7 to "You think through CONVERSATION. Seriously - you need to talk to someone to figure out what you think. Partnerships stimulate your mind. Great for counseling, law, public relations, mediation. You're diplomatic in communication. You think best when bouncing ideas off someone else.",

        8 to "Your mind goes DEEP. You think about psychology, mysteries, what's hidden, what people aren't saying. Research, investigation, intense topics - that's your mental zone. Your words have transformative power. You see beneath surfaces. Taboo topics? You go there.",

        9 to "Your mind seeks MEANING. Philosophy, foreign cultures, higher learning, big ideas. You might publish, teach, or work internationally. Your thinking is expansive, optimistic, always growing. Travel stimulates your mind. Different beliefs fascinate you. You think BIG.",

        10 to "Your mind is your CAREER. Your communication skills are public and professional. You might be known for your expertise or speaking. Your thinking is ambitious, achievement-oriented. Mental work is your reputation. You speak with authority in your field.",

        11 to "You think about the FUTURE. Groups. Causes. Technology. Innovation. Your ideas are ahead of their time. Great with friends and networks. Might work in tech or humanitarian fields. You communicate well in groups. Progressive thinking is your thing.",

        12 to "Your mind is INTUITIVE. Spiritual. Unconscious. You receive ideas through inspiration, dreams, meditation. Might write spiritually or work in institutions. Your thinking is sometimes unclear to others but deep. You process mentally in private. Subconscious thoughts run the show."
    )

    // Venus in Houses - WHERE you find love, beauty, pleasure
    private val venusInHouse = mapOf(
        1 to "Your CHARM is your whole vibe. People see you and think 'attractive.' Not just physically - your energy is magnetic. You naturally draw people in. Love and beauty are part of your identity. You can't separate yourself from your aesthetic. What you wear, how you present - it matters to you.",
        2 to "You attract MONEY. Like, you just do. And you spend it on beautiful things. Your taste? Expensive. You want luxury, comfort, quality. Love comes through shared values - you're attracted to people who appreciate the same things you do. Material beauty makes you happy. No shame.",
        3 to "You're CHARMING when you talk. Seriously. Your words are sweet. You might write love letters, text flirty, speak beautifully. You get along with siblings and neighbors easily. Short trips can lead to romance. Communication IS foreplay for you. You express love through conversation.",
        4 to "HOME is where your heart is. Family connections bring you love and joy. Your house is probably gorgeous - you can't live in an ugly space. You're super close to your mom or female relatives. Domestic harmony matters. You want a beautiful nest to retreat to.",
        5 to "Venus's HOME turf. You're EXTRA romantic, creative, artistic. Love affairs are a big deal in your life. You might perform, create art, work with kids. Dating is fun for you. Pleasure-seeking comes naturally. You're here for the joy, the drama, the romance of it all.",
        6 to "You show love through ACTS OF SERVICE. Seriously. You do things for people. You might find romance at work or through health activities. Attracted to helpful, practical partners. Your daily routine needs beauty in it - work somewhere pretty or make your tasks aesthetic.",
        7 to "Venus's OTHER home. RELATIONSHIPS are everything. You're naturally diplomatic, charming, attractive to others. Marriage and partnerships are central to your happiness. You're good at compromise. You NEED a partner - being alone feels wrong. You complete yourself through others.",
        8 to "INTENSE love. You don't do casual - it's all or nothing. Drawn to passionate, transformative, slightly dangerous relationships. You might benefit financially through marriage or shared resources. Intimacy is deep for you. Sex and money get intertwined. You transform through love.",
        9 to "You're attracted to FOREIGN everything. Different cultures, philosophies, accents. Love might come through travel or college. You appreciate beauty in belief systems. Attracted to adventurous, educated, philosophical partners. Long-distance relationships? You're down. Wanderlust meets romance.",
        10 to "Your charm is VISIBLE. Career might involve beauty, art, diplomacy, relationships. People see you as attractive and harmonious. Attracted to successful, ambitious partners. Your reputation includes being pleasant, artistic, diplomatic. Beauty in your work matters - aesthetics are professional for you.",
        11 to "You find love through FRIENDS first. Your social circle is where romance happens. Attracted to progressive, unconventional, humanitarian partners. Friends appreciate your artistic or diplomatic side. Group activities bring you pleasure. Love feels better when there's friendship underneath.",
        12 to "HIDDEN love. Secret relationships, unrequited crushes, spiritual connections. Your love nature is compassionate, self-sacrificing, healing. Drawn to charitable or artistic expressions of love. You might love people you can't have. Romance lives in your imagination. Compassion IS love for you."
    )

    // Mars in Houses - WHERE you fight, assert, act
    private val marsInHouse = mapOf(
        1 to "Your ENERGY is your personality. People see you and think 'intense.' Athletic, competitive, direct. You walk into rooms with aggressive confidence. Quick to anger, quick to action. You don't wait - you GO. Might be accident-prone or have scars. Your vibe is warrior energy.",
        2 to "You FIGHT for money. Seriously. You work your ass off for material security. Super competitive about resources. Earning feels like battle. You spend aggressively too - impulse purchases on stuff you want NOW. Your energy is steady, practical, determined. You hustle HARD.",
        3 to "Your MIND is aggressive. You argue. Debate. Your words are weapons. Sharp tongue. Quick wit. Might be into competitive driving, sports journalism, heated discussions. Siblings? You fight with them. Communication has edge. You think fast and speak faster.",
        4 to "You're DEFENSIVE about home and family. Your private life is protected territory. Family conflicts? Yeah, probably. You fight FOR your family even if you fight WITH them. Might do aggressive home improvement projects. Your anger comes from feeling emotionally unsafe.",
        5 to "You're PASSIONATE about creativity, romance, kids. Your art has aggression. Your dating style is pursuit mode. You chase what you want. Sports and competition light you up. Sex drive is high. You play to WIN. Creative energy is fiery and dramatic.",
        6 to "You're a WORKHORSE. Your job involves physical energy, competition, or fighting (literally or metaphorically). Healthcare warrior, military service, competitive professions. You push yourself hard with health and routine. Service through action. You improve things by DOING.",
        7 to "You attract FIGHTERS. Strong, assertive partners who challenge you. Or YOU fight IN relationships. Arguments happen. Sexual chemistry is intense. You might compete with partners. Legal battles possible. You assert yourself THROUGH partnership - that's where your anger shows up.",
        8 to "INTENSE energy directed at transformation, sex, shared money. You might be drawn to surgery, crisis management, finance battles. Managing intense situations is your thing. Other people's resources? You fight for control there. High sex drive. Transformation through conflict.",
        9 to "You're a CRUSADER. Fighting for beliefs, spreading your philosophy aggressively. Travel energizes you. Higher learning involves competition. You might be that person arguing about religion or politics. Foreign experiences light your fire. Teaching through passion.",
        10 to "Your CAREER is a battlefield. You're ambitious, competitive, known for your drive. Leadership through action. Your reputation includes being energetic, assertive, maybe aggressive. Professional success requires you to FIGHT for it. You're visible as a warrior in your field.",
        11 to "You fight for CAUSES. Social justice warrior energy. Groups energize you but you might clash with them too. Motivated by humanitarian ideals. Progressive changes through aggressive action. You're the person who shows up to protests, pushes for reform.",
        12 to "HIDDEN anger. Passive aggression. Your drive is behind the scenes. Spiritual warrior or fighting invisible enemies (maybe yourself). Might work in institutions. Service through hidden action. Your anger is repressed or directed at yourself. Fight through surrender."
    )

    // Jupiter in Houses - WHERE you get lucky, grow, expand
    private val jupiterInHouse = mapOf(
        1 to "You're LUCKY. Seriously. Optimistic personality that people trust. You might be physically big or just have BIG energy. Opportunities come to you because your vibe is positive and expansive. You radiate confidence. Life tends to work out for you. People believe in you naturally.",
        2 to "You attract WEALTH. Natural money-making ability. Generous with resources. You accumulate stuff through optimism and good judgment. Your values are big - philosophy matters more than pennies. You might overspend though. Luck comes through finances. Money flows when you're hopeful.",
        3 to "Your mind is OPTIMISTIC. Always learning, growing, seeing possibilities. Enthusiastic communicator. Might teach, publish, work in media. Siblings could be successful or you're the optimistic one. Education expands you. Your ideas are big. You communicate with hope and enthusiasm.",
        4 to "Your HOME is abundant. Big house or generous family. Protective about loved ones. You might come from privilege or create it. Real estate could be lucky for you. Family life expands you. Your roots are optimistic. Domestic life feels fortunate.",
        5 to "You're GENEROUS with creativity, kids, romance. Your creative work tends to succeed. You might teach, entertain, work with children. Dating is fun and abundant. Artistic endeavors are lucky. Joy comes easily. You expand through play, art, love. Creative optimism.",
        6 to "Work and health are LUCKY zones. You bring optimism to daily routines. Might work in healthcare, teaching, service. Generous with coworkers. Helping others makes you grow. Health improves when you're hopeful. Service expands you. Jobs tend to work out.",
        7 to "You attract GENEROUS partners. Optimistic about relationships. Marriage could bring benefits - money, opportunity, growth. Legal stuff works in your favor. Partnerships expand you. You might marry someone wise, educated, or lucky. Relationships feel abundant.",
        8 to "LUCKY with other people's money. Inheritance, investments, insurance - these could benefit you. You approach transformation with hope. Might be into healing or research. Crisis becomes opportunity. Shared resources expand. Death and rebirth are growth moments.",
        9 to "Jupiter's HOME. You're EXTRA lucky with travel, learning, philosophy, meaning. Naturally wise. Education is your zone. You might teach, travel internationally, study religion. Beliefs expand you. Foreign stuff is lucky. You find meaning everywhere. Growth through wisdom.",
        10 to "Your CAREER involves expansion. Teaching, law, international business, moral leadership. Good reputation. Ethical behavior brings professional success. You're known for being wise, generous, optimistic. Authority comes through education or philosophy. Public life is lucky.",
        11 to "Your FRIENDS are lucky. Social connections bring opportunities. Hopes and wishes get fulfilled through groups. Generous with humanitarian causes. Your tribe expands you. Collective activities are fortunate. Community brings growth. Social life is abundant.",
        12 to "HIDDEN generosity. Charitable work behind the scenes. Spiritual growth through service. Institutions might employ you. Your greatest expansion comes through surrender, compassion, helping others quietly. Spiritual life is lucky. Growth through transcendence."
    )

    // Saturn in Houses - WHERE life tests you, teaches you, makes you work
    private val saturnInHouse = mapOf(
        1 to "Life feels HARD. You seem older than your age. Serious vibe. Responsibility hit you early. You approach everything with discipline and caution. Success comes slowly through persistent effort. People respect you but you might struggle with confidence. Your personality is mature, responsible, sometimes heavy.",
        2 to "MONEY is where you struggle. Financial restrictions early in life. You're super cautious with resources. Build security slowly through careful planning. Quality over quantity always. You value things that last. Might feel like you never have enough. Wealth comes late but it's earned and lasting.",
        3 to "Your MIND is serious. Practical. Disciplined. Learning might have been hard early on. Communication develops slowly but becomes authoritative. Siblings could be a source of responsibility or difficulty. You think carefully, speak with weight. Mental mastery through time and effort.",
        4 to "HOME feels restrictive. Family responsibilities are real. Maybe your childhood was strict or you had to grow up fast. You work HARD to create security. Emotional walls. Real estate could be a long-term investment. Domestic life requires effort but builds strong foundations.",
        5 to "You're SERIOUS about creativity, romance, kids. Might delay having children or take parenting super seriously. Creative expression requires discipline - you're not naturally playful. Romance feels like work. Joy develops slowly. Your fun side emerges with age and effort.",
        6 to "WORK is your discipline. Health too. You're naturally structured about routines. Traditional professions fit you. Healthcare, corporate, government. Service obligations are serious business. You prefer structured environments. Your work ethic is unmatched. Health improves with discipline.",
        7 to "RELATIONSHIPS require work. You're cautious about partnerships. Might marry late or to someone older/mature. Commitment is serious. Relationships aren't easy but they're enduring. You learn responsibility through partnership. Divorce is rare - you stick it out.",
        8 to "CRISIS management is your thing. Serious about shared resources, transformation, death. Might work in insurance, taxes, estate planning. You face intense experiences with discipline and master them. Inheritance might come late. Transformation is slow but deep.",
        9 to "LEARNING requires discipline. Traditional education. Conservative beliefs. Wisdom comes through structured study and hard experience. You might teach in traditional settings. Travel is purposeful, not fun. Philosophy is serious. Truth through time.",
        10 to "Saturn's HOME. Your CAREER is everything. Authority comes naturally but slowly. You rise to positions of responsibility through discipline and time. Success is late but lasting. You're known for being reliable, mature, authoritative. Professional mastery is your life work.",
        11 to "FRIENDS are few but solid. Older, established people. Social groups require effort. You achieve goals through persistent work, not luck. Cautious about causes. Your tribe is serious, responsible. Community involvement is structured. Social success comes late.",
        12 to "HIDDEN discipline. Work in institutions or behind the scenes. Spiritual development requires structure - meditation practice, disciplined retreat. Solitude teaches you. Face subconscious fears with courage. Karma and past-life lessons. Spiritual mastery through time."
    )

    // Uranus in Houses - WHERE sudden change, rebellion, innovation happens
    private val uranusInHouse = mapOf(
        1 to "You're WEIRD. Original. Stand out. Naturally rebellious. Your personality is unconventional. You might change your appearance or life approach SUDDENLY. People see you as different, eccentric, ahead of your time. You inspire others to be authentic. Can't conform if you tried.",
        2 to "Your MONEY situation is unpredictable. Irregular income. Unusual sources. Maybe crypto, tech, freelance. Unconventional attitudes toward possessions. You might pioneer new financial approaches. Sudden windfalls or losses. Can't do traditional 9-5 earning. Freedom over security.",
        3 to "Your MIND is genius-level different. Original ideas. Inventive thinking. Often ahead of your time. Might work in tech, innovation, avant-garde stuff. Brilliant but sometimes impractical. Communication is electric, surprising. You say unexpected things. Thinking is revolutionary.",
        4 to "Your HOME life is unstable or unconventional. Sudden moves. Unusual living situations. Family might be progressive or chaotic. Roots involve humanitarian themes or disruption. Can't do traditional domestic life. Need freedom at home. Living arrangements are unique.",
        5 to "Your CREATIVITY is experimental. Original. Unconventional. Romance involves sudden attractions - love at first sight then sudden breakups. Dating is unpredictable. Might work in progressive education or innovative entertainment. Your art is ahead of its time. Can't create traditionally.",
        6 to "You REBEL against routine. Work needs to be innovative - tech, alternative health, humanitarian service. Flexible arrangements only. Traditional 9-5? No thanks. Health approaches are unconventional. You bring innovation to daily life. Routine feels like death.",
        7 to "You need FREEDOM in relationships. Partnerships are unconventional. Sudden attractions and separations. Can't do traditional marriage. Need partners who respect independence. Relationships might be open, long-distance, or unusual. Commitment feels restrictive. Love needs space.",
        8 to "SUDDEN transformation. Innovative approach to shared resources, sex, death. Cutting-edge research. Revolutionary financial systems. Experiences sudden, electric changes. Other people's money comes and goes unpredictably. Transformation through shock. Crisis brings awakening.",
        9 to "Your PHILOSOPHY is revolutionary. Progressive. Humanitarian. Involved in social change, revolutionary education. Beliefs are ahead of their time. You challenge traditional religion. Travel brings sudden awakening. Teaching involves innovation. Truth through rebellion.",
        10 to "Your CAREER is unusual. Tech, innovation, social reform. Unconventional profession. Progressive industries. Known for being original, forward-thinking. Your reputation is 'that weird genius.' Career changes suddenly. Authority through being different. Public life is electric.",
        11 to "Uranus's HOME. You're EXTRA progressive. Friendship, groups, humanitarian causes are natural. Social reform, tech advancement. Your tribe is the future. Community involvement is revolutionary. Friends are eccentric. Collective change is your zone.",
        12 to "SUDDEN spiritual insights. Unconventional mysticism. Revolutionary understanding comes in flashes. Work behind the scenes in progressive institutions. Social reform through hidden means. Spiritual awakening is electric, unexpected. Liberation through transcendence."
    )

    // Neptune in Houses - WHERE illusion, spirituality, dissolution happens
    private val neptuneInHouse = mapOf(
        1 to "You're DREAMY. Sensitive. Compassionate. Mysterious vibe. People see you as ethereal, hard to pin down. Naturally artistic. Psychically sensitive. Your identity is fluid. Might struggle with boundaries. Others project onto you. You absorb everything.",
        2 to "Your MONEY situation is foggy. Unclear finances. Might involve deception (yours or others'). Idealistic about possessions - you give stuff away. Earn through art or spirituality. Bad with practical money. Boundaries around resources are weak. Can be taken advantage of financially.",
        3 to "Your MIND is intuitive, not logical. Imaginative thinking. You receive information psychically. Communication is poetic, artistic, spiritual. Might teach spirituality or create art. Empathetic in conversation. Thinking is foggy but deep. Logic? Not your thing.",
        4 to "Your HOME is spiritual or artistic. Psychic family connections. Might live near water. Roots involve spirituality or confusion. Family boundaries are weak. Childhood might have been chaotic or idealized. Domestic life is dreamy, sometimes delusional.",
        5 to "Your CREATIVITY is pure imagination. Spiritual or artistic expression. Romance involves idealization - you fall for the fantasy, not the person. Naturally gifted with children. Dating is confusing. You might sacrifice yourself for love. Art channels the divine.",
        6 to "You bring COMPASSION to work. Healing professions, social services, art. You serve through spiritual or creative means. Work boundaries are weak - you give too much. Health is mysterious. Service is sacrifice. Daily life involves helping, healing, dissolving ego.",
        7 to "You seek SPIRITUAL connection in partnerships. Idealize partners. Fall for artists, addicts, spiritual people. Relationships involve sacrifice or confusion. You might be the martyr or the savior. Boundaries in love are nonexistent. Marriage is transcendent or delusional.",
        8 to "PSYCHIC insights into death, sex, transformation. Spiritual healing. Mystical approach to crisis. Others' resources are foggy - inheritance might be complicated. Intimacy dissolves boundaries. Transformation through compassion. You heal through spiritual means.",
        9 to "Your PHILOSOPHY is mystical. Spiritual teaching, compassionate beliefs. Seek transcendent meaning through religion or spirituality. Education is inspirational, not logical. Travel for spiritual reasons. Truth is felt, not thought. Belief involves surrender.",
        10 to "Your CAREER involves spirituality, art, compassion. Film, music, healing professions. Reputation is 'sensitive,' 'idealistic,' maybe 'flaky.' Professional boundaries are weak. You're known for being artistic or spiritual. Public service through sacrifice.",
        11 to "Your FRIENDS are spiritual or artistic. Drawn to humanitarian causes - saving the world. Groups involve spirituality or creativity. Ideals inspire collective compassion. Social circle is empathetic. Community is your spiritual family.",
        12 to "Neptune's HOME. You're EXTRA psychic. Naturally compassionate. Work in spiritual or charitable institutions. This is your zone - transcendence, service, dissolving ego. Spirituality isn't a practice, it's WHO YOU ARE. Boundaries with the universe are nonexistent."
    )

    // Pluto in Houses - WHERE power, transformation, intensity lives
    private val plutoInHouse = mapOf(
        1 to "You're INTENSE. Powerful personality that transforms everyone you meet. Others sense your depth immediately. Psychological insight is natural. You've been through major personal transformation. Your presence is magnetic and a little scary. You can't do surface-level anything.",
        2 to "INTENSE relationship with money. Financial transformation - rags to riches or vice versa. Involved with others' resources. Power to transform material circumstances. Control issues around possessions. Money involves power dynamics. You rebuild from financial ashes.",
        3 to "Your WORDS have power. Penetrating thinking. Research, investigation, psychological communication. You see what people hide. Communication transforms others. Might be obsessed with learning. Your mind goes to dark places. Taboo topics are interesting.",
        4 to "HOME involves power struggles. Family secrets. Transformation through domestic crisis. You might uncover hidden family stuff. Emotional security requires going through hell first. Living situation changes dramatically. Family life is intense, maybe traumatic.",
        5 to "INTENSE creativity. Powerful self-expression. Romance involves obsession, power dynamics, transformation. You don't date casually - it's all or nothing. Creative work transforms people. Might be drawn to psychological arts. Children change you profoundly.",
        6 to "You bring TRANSFORMATION to work. Healing professions, research, crisis management. Daily routines involve intensity. Power to change health and service. Work through deep stuff. Might be obsessed with improvement. Service involves handling darkness.",
        7 to "INTENSE partnerships. Power dynamics in relationships. Attract transformative partners. Love involves control, obsession, rebirth. You learn about power through intimacy. Relationships change you fundamentally. Marriage is psychological warfare or deep healing.",
        8 to "Pluto's HOME. You're EXTRA intense about sex, death, transformation, shared money. Natural crisis manager. Ability to facilitate deep healing. Regeneration is your thing. Other people's resources? You control them. This is your power zone.",
        9 to "Your PHILOSOPHY involves transformation. Challenge conventional beliefs aggressively. Revolutionary education, transformative spiritual practices. Seek ultimate truth through destruction and rebirth. Teaching transforms people. Travel changes you fundamentally.",
        10 to "Your CAREER involves transformation, research, crisis. Powerful public reputation. Known for handling intense situations. Professional life involves power. You might be feared or respected. Authority through managing darkness. Career is your control zone.",
        11 to "Your FRIENDS are intense. Groups involve transformation or social revolution. Drawn to causes requiring fundamental change. You inspire collective transformation. Community is where you exercise power. Social circle goes deep.",
        12 to "DEEP spiritual transformation. Working with shadow, unconscious. Institutions facilitate healing. Hidden power. Spiritual development involves facing darkness. You transform others from behind the scenes. The underworld is your spiritual home."
    )

    // House Cusp Signs - organized by house number
    private val houseCuspSigns = mapOf(
        1 to mapOf(
            "aries" to "You approach life with directness, energy, and pioneering spirit. Your personality is bold and assertive, and you prefer to take initiative rather than wait for others. You make strong first impressions and are seen as courageous and independent.",
            "taurus" to "You approach life with steadiness, practicality, and appreciation for stability. Your personality appears reliable and grounded, and others see you as someone who values security and beauty. You make deliberate, well-considered decisions.",
            "gemini" to "You approach life with curiosity, adaptability, and communication skills. Your personality is versatile and intellectually oriented, and others see you as witty and socially engaging. You adapt quickly to new situations.",
            "cancer" to "You approach life with sensitivity, nurturing instincts, and emotional awareness. Your personality appears caring and protective, and others see you as empathetic and family-oriented. You respond to life through emotional intelligence.",
            "leo" to "You approach life with confidence, creativity, and natural leadership. Your personality is warm and dramatic, and others see you as charismatic and generous. You naturally draw attention and inspire others.",
            "virgo" to "You approach life with precision, service orientation, and attention to detail. Your personality appears competent and helpful, and others see you as organized and reliable. You improve whatever you encounter.",
            "libra" to "You approach life with diplomacy, charm, and desire for harmony. Your personality is gracious and cooperative, and others see you as fair and aesthetically aware. You seek balance in all interactions.",
            "scorpio" to "You approach life with intensity, depth, and transformative power. Your personality appears mysterious and powerful, and others sense your psychological insight. You penetrate beneath surface appearances.",
            "sagittarius" to "You approach life with optimism, adventure, and philosophical curiosity. Your personality is enthusiastic and freedom-loving, and others see you as inspiring and worldly. You expand horizons wherever you go.",
            "capricorn" to "You approach life with ambition, discipline, and respect for structure. Your personality appears mature and authoritative, and others see you as responsible and capable. You build lasting foundations.",
            "aquarius" to "You approach life with originality, independence, and humanitarian ideals. Your personality is unique and progressive, and others see you as innovative and forward-thinking. You champion collective causes.",
            "pisces" to "You approach life with compassion, intuition, and spiritual sensitivity. Your personality appears gentle and empathetic, and others see you as artistic and understanding. You flow with life's currents."
        ),
        2 to mapOf(
            "aries" to "You approach money and values with independence and initiative. You prefer to earn your own way and may take financial risks. Your values center on personal freedom and the courage to pursue what you want.",
            "taurus" to "You have a natural affinity for accumulating resources and building material security. You value quality, beauty, and comfort, and prefer steady, reliable income sources. Financial stability is essential to your well-being.",
            "gemini" to "You may have multiple income sources and changeable financial patterns. You value communication, learning, and intellectual pursuits. Money may come through writing, teaching, or social connections.",
            "cancer" to "Your approach to money is cautious and security-oriented. You may save for emotional security and family needs. Your values are tied to home, family, and creating a safe financial foundation.",
            "leo" to "You may spend generously on luxury and creative pursuits. You value quality, beauty, and things that enhance your image. Money may come through creative talents or leadership positions.",
            "virgo" to "You approach money with careful planning and practical analysis. You value efficiency, health, and useful possessions. You prefer to budget carefully and invest in things that improve your daily life.",
            "libra" to "You value beauty, harmony, and partnerships in financial matters. You may spend on aesthetics and social activities. Money may come through partnerships or artistic endeavors.",
            "scorpio" to "You have an intense relationship with money and may experience financial transformation. You value power and may be involved with others' resources. You approach investments with deep research.",
            "sagittarius" to "You may have an optimistic but sometimes careless approach to money. You value freedom, education, and experiences over material possessions. Money may come through teaching or international ventures.",
            "capricorn" to "You approach money with discipline and long-term planning. You value security, status, and quality investments. You prefer to build wealth slowly through conservative, practical methods.",
            "aquarius" to "You have an unconventional approach to money and may value humanitarian causes over personal wealth. Your income may be irregular or come from innovative sources.",
            "pisces" to "Your relationship with money may be unclear or overly generous. You value spiritual and artistic pursuits and may be careless with practical financial matters."
        ),
        3 to mapOf(
            "aries" to "Your communication style is direct, quick, and sometimes impatient. You prefer rapid exchanges and may speak before thinking. Your relationship with siblings and neighbors is energetic and sometimes competitive.",
            "taurus" to "Your communication is steady, practical, and focused on concrete matters. You prefer face-to-face conversation and may be slow to express your thoughts. Your learning style is methodical and thorough.",
            "gemini" to "This is the natural sign for the 3rd house. Your communication is versatile, quick, and intellectual. You're naturally curious and may have strong relationships with siblings and multiple interests.",
            "cancer" to "Your communication style is nurturing and emotionally aware. You prefer to create emotional safety in conversations. Your relationship with siblings may be protective and family-oriented.",
            "leo" to "Your communication is dramatic, confident, and entertaining. You enjoy storytelling and may be naturally good at public speaking. You prefer conversations that allow for creative expression.",
            "virgo" to "Your communication is precise, helpful, and detail-oriented. You prefer practical conversations and may be naturally good at explaining complex concepts. You learn through systematic study.",
            "libra" to "Your communication style is diplomatic and harmonious. You prefer balanced conversations and avoid conflict. You may be naturally good at mediation and seeing multiple perspectives.",
            "scorpio" to "Your communication is intense and penetrating. You prefer deep conversations and may be naturally good at psychological insight. You're interested in hidden meanings and motivations.",
            "sagittarius" to "Your communication is enthusiastic and philosophical. You prefer conversations about big ideas and may be naturally good at teaching. You're interested in foreign cultures and higher learning.",
            "capricorn" to "Your communication is authoritative and structured. You prefer serious conversations and may speak with natural authority. You learn through traditional methods and respect expertise.",
            "aquarius" to "Your communication is original and progressive. You prefer conversations about future possibilities and may be naturally good at networking. You're interested in technology and social causes.",
            "pisces" to "Your communication is intuitive and compassionate. You prefer emotionally connected conversations and may communicate more through feeling than words. You learn through inspiration and artistic methods."
        ),
        4 to mapOf(
            "aries" to "Your home environment is energetic and independent. You may prefer a home that allows for physical activity and personal freedom. Family dynamics may be competitive or leadership-oriented.",
            "taurus" to "Your home environment is stable, comfortable, and beautiful. You prefer a secure, well-furnished home with natural beauty. Family traditions and material comfort are important to you.",
            "gemini" to "Your home environment is intellectual and communicative. You may have books, communication devices, or learning materials throughout your home. Family relationships involve mental connection.",
            "cancer" to "This is the natural sign for the 4th house. Your home is your emotional sanctuary and family relationships are central to your well-being. You're naturally nurturing and protective of loved ones.",
            "leo" to "Your home environment is warm, creative, and dramatic. You prefer a beautiful home that reflects your personality. Family relationships are generous and you may be the center of family attention.",
            "virgo" to "Your home environment is organized, clean, and functional. You prefer a well-maintained home with everything in its place. You may be the family member who takes care of practical needs.",
            "libra" to "Your home environment is harmonious and aesthetically pleasing. You prefer a balanced, beautiful home atmosphere. Family relationships are cooperative and you avoid domestic conflict.",
            "scorpio" to "Your home environment may involve intensity or privacy. You prefer a protected, private space where you can retreat. Family relationships may be deep but complex.",
            "sagittarius" to "Your home environment reflects your love of freedom and learning. You may have books, travel mementos, or space for philosophical discussion. Family relationships are optimistic and educational.",
            "capricorn" to "Your home environment is traditional and structured. You prefer a well-established, respectable home. Family relationships may involve respect for tradition and achievement.",
            "aquarius" to "Your home environment is unique and progressive. You prefer an unconventional living situation that reflects your individuality. Family relationships are friendly but independent.",
            "pisces" to "Your home environment is peaceful and spiritually oriented. You prefer a quiet, artistic space near water if possible. Family relationships are compassionate and intuitive."
        ),
        5 to mapOf(
            "aries" to "Your creative expression is bold, pioneering, and energetic. You prefer competitive sports and adventurous romance. Your approach to children is active and encouraging of independence.",
            "taurus" to "Your creative expression is practical, beautiful, and sensual. You prefer artistic pursuits that create lasting beauty. Your approach to romance and children is steady and nurturing.",
            "gemini" to "Your creative expression is intellectual and communicative. You may enjoy writing, teaching, or media arts. Your approach to romance involves mental connection and variety.",
            "cancer" to "Your creative expression is nurturing and emotionally rich. You may be drawn to domestic arts or working with children. Your approach to romance is protective and family-oriented.",
            "leo" to "This is the natural sign for the 5th house. Your creative expression is dramatic and attention-getting. You naturally shine in creative and romantic pursuits and are generous with children.",
            "virgo" to "Your creative expression is precise and improvement-oriented. You may enjoy crafts or detailed artistic work. Your approach to romance and children is helpful and practical.",
            "libra" to "Your creative expression seeks beauty and harmony. You may be drawn to partnership arts or aesthetic pursuits. Your approach to romance is charming and cooperative.",
            "scorpio" to "Your creative expression is intense and transformative. You may be drawn to psychological arts or deep emotional expression. Your romantic relationships are passionate and transformative.",
            "sagittarius" to "Your creative expression is philosophical and adventurous. You may enjoy teaching, travel, or cultural arts. Your approach to romance involves shared beliefs and adventures.",
            "capricorn" to "Your creative expression is disciplined and achievement-oriented. You may prefer traditional arts or business creativity. Your approach to romance and children is responsible and long-term oriented.",
            "aquarius" to "Your creative expression is original and humanitarian. You may be drawn to innovative arts or group creativity. Your approach to romance is friendship-based and unconventional.",
            "pisces" to "Your creative expression is intuitive and spiritual. You may be drawn to musical, poetic, or healing arts. Your approach to romance is compassionate and idealistic."
        ),
        6 to mapOf(
            "aries" to "Your approach to work and health is energetic and independent. You prefer jobs that allow for physical activity and leadership. You may be impatient with routine tasks.",
            "taurus" to "Your approach to work is steady, reliable, and practical. You prefer stable employment and may be involved in beauty, food, or financial services. You have good physical endurance.",
            "gemini" to "Your approach to work involves communication and variety. You may have multiple jobs or work in media, education, or transportation. You need mental stimulation in your daily routine.",
            "cancer" to "Your approach to work is nurturing and service-oriented. You may work in healthcare, food service, or childcare. You prefer a supportive work environment that feels like family.",
            "leo" to "Your approach to work is creative and leadership-oriented. You prefer jobs that allow for self-expression and recognition. You bring warmth and enthusiasm to your workplace.",
            "virgo" to "This is the natural sign for the 6th house. Your approach to work is perfectionist and service-oriented. You naturally excel at detailed work and health-conscious routines.",
            "libra" to "Your approach to work emphasizes cooperation and aesthetics. You prefer harmonious work environments and may be involved in beauty, law, or public relations.",
            "scorpio" to "Your approach to work is intense and investigative. You may be involved in research, healing, or crisis management. You prefer work that allows for transformation.",
            "sagittarius" to "Your approach to work involves teaching, travel, or philosophical pursuits. You prefer work that allows for growth and meaning. You may work in education or international fields.",
            "capricorn" to "Your approach to work is ambitious and structured. You prefer traditional career paths and may slowly work your way up to positions of authority.",
            "aquarius" to "Your approach to work is innovative and humanitarian. You may be involved in technology, social causes, or progressive organizations. You prefer flexible work arrangements.",
            "pisces" to "Your approach to work is compassionate and service-oriented. You may be involved in healthcare, arts, or spiritual service. You prefer work that helps others heal."
        ),
        7 to mapOf(
            "aries" to "You attract independent, assertive partners who challenge you. Your approach to relationships may involve conflict or competition. You seek partners who share your pioneering spirit.",
            "taurus" to "You attract stable, reliable partners who provide security. Your approach to relationships is loyal and committed. You seek partners who share your values of comfort and beauty.",
            "gemini" to "You attract communicative, intellectual partners who stimulate your mind. Your approach to relationships involves mental connection. You may have multiple relationships or partners with varied interests.",
            "cancer" to "You attract nurturing, family-oriented partners who provide emotional security. Your approach to relationships is protective and caring. You seek partners who want to create a family.",
            "leo" to "You attract creative, generous partners who appreciate your uniqueness. Your approach to relationships is dramatic and romantic. You seek partners who can match your enthusiasm and creativity.",
            "virgo" to "You attract practical, helpful partners who support your goals. Your approach to relationships involves service and improvement. You seek partners who share your desire for perfection.",
            "libra" to "This is the natural sign for the 7th house. You attract charming, diplomatic partners who complement you perfectly. Your approach to relationships emphasizes balance, beauty, and cooperation.",
            "scorpio" to "You attract intense, transformative partners who challenge you deeply. Your approach to relationships involves psychological depth. You seek partners for profound emotional and spiritual connection.",
            "sagittarius" to "You attract adventurous, philosophical partners who expand your horizons. Your approach to relationships involves shared beliefs and exploration. You seek partners who love freedom and learning.",
            "capricorn" to "You attract ambitious, mature partners who support your goals. Your approach to relationships is serious and long-term oriented. You seek partners who share your desire for achievement.",
            "aquarius" to "You attract independent, progressive partners who respect your uniqueness. Your approach to relationships involves friendship and shared ideals. You seek partners who support your humanitarian goals.",
            "pisces" to "You attract compassionate, artistic partners who understand your sensitivity. Your approach to relationships involves spiritual connection. You seek partners who share your desire to serve others."
        ),
        8 to mapOf(
            "aries" to "Your approach to shared resources is direct and independent. You may experience sudden financial changes or prefer to manage crisis situations with courage and initiative.",
            "taurus" to "Your approach to shared resources is steady and security-oriented. You may be conservative with investments and prefer tangible assets. You approach transformation slowly but thoroughly.",
            "gemini" to "Your approach to shared resources involves communication and analysis. You may be involved in financial education or writing about investments. You adapt quickly to financial changes.",
            "cancer" to "Your approach to shared resources is protective and family-oriented. You may inherit from family or be involved in real estate. You approach transformation through emotional healing.",
            "leo" to "Your approach to shared resources is generous and creative. You may invest in entertainment or luxury items. You approach transformation with confidence and dramatic flair.",
            "virgo" to "Your approach to shared resources is analytical and practical. You may be involved in financial planning or healthcare investments. You approach transformation through systematic improvement.",
            "libra" to "Your approach to shared resources involves partnership and balance. You may benefit through marriage or legal settlements. You approach transformation through relationship healing.",
            "scorpio" to "This is the natural sign for the 8th house. Your approach to shared resources is intense and investigative. You naturally understand the deeper aspects of transformation and regeneration.",
            "sagittarius" to "Your approach to shared resources is optimistic and philosophical. You may invest in education or international ventures. You approach transformation through expanded understanding.",
            "capricorn" to "Your approach to shared resources is disciplined and long-term oriented. You may be involved in estate planning or corporate finance. You approach transformation through patient rebuilding.",
            "aquarius" to "Your approach to shared resources is innovative and humanitarian. You may be involved in technology investments or progressive financial systems. You approach transformation through revolutionary change.",
            "pisces" to "Your approach to shared resources is intuitive and compassionate. You may be involved in charitable investments or spiritual healing. You approach transformation through surrender and compassion."
        ),
        9 to mapOf(
            "aries" to "Your approach to higher learning is pioneering and independent. You prefer to explore new philosophical territories and may be drawn to adventure travel or competitive academics.",
            "taurus" to "Your approach to higher learning is practical and thorough. You prefer traditional education and may study subjects related to finance, art, or natural sciences.",
            "gemini" to "Your approach to higher learning is intellectual and communicative. You may be involved in teaching, writing, or media. You're naturally curious about multiple subjects.",
            "cancer" to "Your approach to higher learning is emotionally oriented and nurturing. You may study subjects related to family, history, or emotional healing. You prefer learning environments that feel safe.",
            "leo" to "Your approach to higher learning is creative and dramatic. You may study performing arts, education, or subjects that allow for self-expression. You're a natural teacher and performer.",
            "virgo" to "Your approach to higher learning is analytical and improvement-oriented. You may study health sciences, technical subjects, or practical applications of knowledge.",
            "libra" to "Your approach to higher learning emphasizes beauty, harmony, and justice. You may study law, arts, or subjects related to relationships and cooperation.",
            "scorpio" to "Your approach to higher learning is intense and investigative. You may study psychology, occult sciences, or subjects that explore the mysteries of life and death.",
            "sagittarius" to "This is the natural sign for the 9th house. Your approach to higher learning is naturally philosophical and expansive. You're drawn to foreign cultures, religion, and wisdom traditions.",
            "capricorn" to "Your approach to higher learning is structured and achievement-oriented. You prefer traditional academic paths and may study business, government, or subjects that lead to authority.",
            "aquarius" to "Your approach to higher learning is progressive and humanitarian. You may study social sciences, technology, or subjects that benefit humanity.",
            "pisces" to "Your approach to higher learning is intuitive and spiritual. You may study arts, healing, or mystical subjects. You learn through inspiration and compassionate understanding."
        ),
        10 to mapOf(
            "aries" to "Your career path involves leadership, independence, and pioneering new territories. You're naturally ambitious and prefer careers where you can be first or take initiative.",
            "taurus" to "Your career path involves stability, beauty, and practical value creation. You may be involved in finance, arts, food, or any field that provides security and tangible results.",
            "gemini" to "Your career path involves communication, education, and intellectual pursuits. You may work in media, teaching, writing, or any field that requires versatility and quick thinking.",
            "cancer" to "Your career path involves nurturing, protection, and family-oriented services. You may work in healthcare, real estate, food service, or any field that provides care for others.",
            "leo" to "Your career path involves creativity, leadership, and self-expression. You may work in entertainment, education, or any field that allows you to shine and inspire others.",
            "virgo" to "Your career path involves service, analysis, and improvement of systems. You may work in healthcare, technical fields, or any area that requires attention to detail and practical problem-solving.",
            "libra" to "Your career path involves beauty, harmony, and partnership. You may work in law, arts, diplomacy, or any field that requires cooperation and aesthetic sense.",
            "scorpio" to "Your career path involves transformation, investigation, and managing intense situations. You may work in psychology, research, finance, or any field dealing with crisis and renewal.",
            "sagittarius" to "Your career path involves teaching, travel, and philosophical pursuits. You may work in education, publishing, international business, or any field that expands horizons.",
            "capricorn" to "This is the natural sign for the 10th house. Your career path involves authority, structure, and long-term achievement. You naturally rise to positions of responsibility and respect.",
            "aquarius" to "Your career path involves innovation, technology, and humanitarian service. You may work in progressive fields or any area that benefits society through original thinking.",
            "pisces" to "Your career path involves compassion, artistry, and spiritual service. You may work in healthcare, arts, or charitable organizations where you can serve others through empathy."
        ),
        11 to mapOf(
            "aries" to "Your approach to friendships and groups is independent and leadership-oriented. You may start groups or organizations and prefer friends who share your pioneering spirit.",
            "taurus" to "Your approach to friendships is steady and loyal. You prefer long-term friendships and may be involved in groups related to finance, arts, or material security.",
            "gemini" to "Your approach to friendships is intellectual and communicative. You may have many acquaintances and be involved in educational or communication-oriented groups.",
            "cancer" to "Your approach to friendships is nurturing and family-like. You prefer close, emotionally supportive friendships and may be involved in groups that feel like extended family.",
            "leo" to "Your approach to friendships is generous and dramatic. You may be the center of your social circle and prefer friends who appreciate your creativity and leadership.",
            "virgo" to "Your approach to friendships is helpful and practical. You prefer friends who share your desire for improvement and may be involved in service-oriented groups.",
            "libra" to "Your approach to friendships is harmonious and cooperative. You prefer balanced friendships and may be involved in groups focused on beauty, justice, or social cooperation.",
            "scorpio" to "Your approach to friendships is intense and selective. You prefer deep, transformative friendships and may be involved in groups dealing with psychology or transformation.",
            "sagittarius" to "Your approach to friendships is optimistic and adventurous. You prefer friends who share your love of learning and may be involved in educational or philosophical groups.",
            "capricorn" to "Your approach to friendships is serious and goal-oriented. You prefer established, successful friends and may be involved in professional or achievement-oriented groups.",
            "aquarius" to "This is the natural sign for the 11th house. Your approach to friendships is humanitarian and progressive. You naturally connect with groups working for social change and human advancement.",
            "pisces" to "Your approach to friendships is compassionate and spiritual. You prefer empathetic friends and may be involved in charitable or artistic groups."
        ),
        12 to mapOf(
            "aries" to "Your subconscious motivations involve independence and leadership. You may work behind the scenes in pioneering or competitive fields. Hidden enemies may be aggressive or impulsive.",
            "taurus" to "Your subconscious motivations involve security and material comfort. You may work behind the scenes in financial or artistic fields. You find spiritual peace through nature and beauty.",
            "gemini" to "Your subconscious motivations involve communication and learning. You may work behind the scenes in education or media. Your spiritual development involves intellectual understanding.",
            "cancer" to "Your subconscious motivations involve nurturing and emotional security. You may work behind the scenes in healthcare or family services. You find spiritual peace through emotional healing.",
            "leo" to "Your subconscious motivations involve creativity and recognition. You may work behind the scenes in entertainment or education. Your spiritual development involves creative self-expression.",
            "virgo" to "Your subconscious motivations involve service and perfection. You may work behind the scenes in healthcare or analytical fields. Your spiritual development involves practical service.",
            "libra" to "Your subconscious motivations involve harmony and partnership. You may work behind the scenes in law or artistic fields. Your spiritual development involves creating balance.",
            "scorpio" to "Your subconscious motivations involve transformation and depth. You may work behind the scenes in psychological or investigative fields. Your spiritual development involves facing the shadow.",
            "sagittarius" to "Your subconscious motivations involve wisdom and freedom. You may work behind the scenes in education or spiritual fields. Your spiritual development involves philosophical understanding.",
            "capricorn" to "Your subconscious motivations involve authority and structure. You may work behind the scenes in government or traditional institutions. Your spiritual development involves disciplined practice.",
            "aquarius" to "Your subconscious motivations involve humanitarian service and innovation. You may work behind the scenes in progressive organizations. Your spiritual development involves serving humanity.",
            "pisces" to "This is the natural sign for the 12th house. Your subconscious motivations naturally involve compassion and spiritual service. You may work in institutions helping others heal and find peace."
        )
    )
}
