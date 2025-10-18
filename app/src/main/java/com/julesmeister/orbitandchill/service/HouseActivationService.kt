package com.julesmeister.orbitandchill.service

/**
 * House Activation Service
 *
 * Provides specific activation methods for each house + sign combination (144 total)
 * These are especially useful when there are no planets in a house -
 * the sign on the cusp shows HOW to activate that life area.
 */
object HouseActivationService {

    /**
     * Get activation method for a specific house with a specific sign on the cusp
     * @param house House number (1-12)
     * @param sign Sign name (lowercase: aries, taurus, gemini, etc.)
     * @return Specific activation methods for that house + sign combination
     */
    fun getHouseActivation(house: Int, sign: String): String {
        if (house < 1 || house > 12) {
            return "Invalid house number: $house"
        }

        val activations = houseActivations[house]
        return activations?.get(sign.lowercase())
            ?: "Activate the ${house}th house by engaging with its themes through the lens of ${sign.replaceFirstChar { it.uppercase() }} energy."
    }

    // House Activations organized by house number, then by sign
    private val houseActivations = mapOf(
        // 1st House - Self & Identity
        1 to mapOf(
            "aries" to "Start new physical challenges, take martial arts or competitive sports, practice assertiveness training, initiate projects independently, develop courage through adventure sports, or rebrand yourself with a fierce new image.",
            "taurus" to "Invest in quality clothing and grooming, practice yoga or tai chi for body awareness, develop a signature scent or style, garden or work with your hands, create beauty rituals, or build physical strength steadily.",
            "gemini" to "Start a podcast or blog about your experiences, learn multiple skills simultaneously, network actively, practice storytelling, develop your speaking voice, or constantly update your social media presence.",
            "cancer" to "Practice vulnerability with trusted people, honor your moods publicly, develop nurturing presence, work with a therapist on emotional expression, create a personal style that feels like home, or share your feelings through art.",
            "leo" to "Develop your personal brand boldly, take acting or performance classes, dress dramatically and authentically, share your talents publicly, practice confident body language, or lead with your heart.",
            "virgo" to "Create a detailed wellness routine, organize your appearance systematically, develop practical skills visibly, offer helpful advice generously, perfect one skill at a time, or maintain impeccable grooming standards.",
            "libra" to "Work with an image consultant, practice charm and diplomacy, develop aesthetic awareness, seek feedback on your presentation, collaborate on identity projects, or create harmony in your appearance.",
            "scorpio" to "Transform your appearance dramatically, practice emotional depth in interactions, develop magnetic presence, work with shadow aspects of identity, embrace your power visibly, or dive into psychological self-discovery.",
            "sagittarius" to "Travel solo to expand perspective, study philosophy of self, teach what you learn, approach life with visible optimism, take educated risks, or inspire others with your journey.",
            "capricorn" to "Set ambitious personal goals, develop professional presence, work with an executive coach, build reputation through consistent effort, dress for success, or take on leadership roles systematically.",
            "aquarius" to "Embrace your eccentricities publicly, join progressive movements, innovate your personal style, network with diverse groups, champion humanitarian causes visibly, or rebel against conformity authentically.",
            "pisces" to "Practice meditation or yoga daily, develop artistic expression, volunteer compassionately, trust your intuition visibly, create flowing personal style, or connect with the divine through your presence."
        ),

        // 2nd House - Money & Values
        2 to mapOf(
            "aries" to "Start a side business independently, take financial risks with research, compete for higher income, develop quick money-making skills, invest in action-oriented ventures, or pioneer new income streams.",
            "taurus" to "Create a long-term savings plan, invest in real estate or tangible assets, develop skills in finance or gardening, collect quality items, build passive income slowly, or work in beauty/food industries.",
            "gemini" to "Create multiple income streams, trade or flip items, write for money, teach what you know for profit, invest in communication technology, or network for financial opportunities.",
            "cancer" to "Save for family needs, invest in home or nurturing businesses, cook for income, work in childcare or eldercare for pay, protect your resources emotionally, or build wealth through caring professions.",
            "leo" to "Monetize your creative talents, invest in entertainment or luxury goods, charge premium prices confidently, build wealth through performance or leadership, spend generously on joy, or embrace an abundance mindset.",
            "virgo" to "Offer practical skills for payment, organize financial systems meticulously, invest in health or efficiency tools, budget carefully, develop technical skills for income, or profit through helping others.",
            "libra" to "Create joint financial ventures, invest in beauty or art, work in design or consulting for money, balance giving and receiving, negotiate for fair compensation, or profit through relationships.",
            "scorpio" to "Invest in stocks or transformative industries, manage others' resources for profit, work in psychology or crisis management for income, research deep-value investments, or transform your relationship with money.",
            "sagittarius" to "Invest in education or travel industries, teach for income, publish for profit, take calculated financial risks, invest internationally, or earn through sharing wisdom and inspiration.",
            "capricorn" to "Build wealth systematically, invest in traditional assets, work towards financial authority, save consistently, develop business acumen, or profit through patience and strategic planning.",
            "aquarius" to "Invest in technology or humanitarian causes, create unconventional income streams, crowdfund projects, profit through networking, embrace cryptocurrency or new financial models, or earn through social causes.",
            "pisces" to "Earn through healing or creative arts, invest in spiritual or charitable ventures, trust the flow of abundance, work in film/music/photography for income, donate meaningfully, or receive through giving."
        ),

        // 3rd House - Communication & Learning
        3 to mapOf(
            "aries" to "Start a debate club, practice assertive speaking, take short adventurous trips, compete in intellectual contests, write bold opinions, or initiate difficult conversations.",
            "taurus" to "Study hands-on subjects, take nature walks, learn about finance or gardening, speak deliberately, build communication skills slowly, or connect with neighbors through shared resources.",
            "gemini" to "Read multiple books simultaneously, start a blog or podcast, learn several topics at once, network constantly, take frequent short trips, or master social media communication.",
            "cancer" to "Journal your feelings daily, nurture relationships with siblings, share family stories, learn about psychology or history, communicate with empathy, or take trips to places that feel like home.",
            "leo" to "Take public speaking classes, share creative writing, teach with enthusiasm, communicate with drama and flair, travel to exciting places, or express ideas theatrically.",
            "virgo" to "Study technical subjects, organize information systematically, edit or proofread for others, learn practical skills, communicate precisely, or take educational day trips.",
            "libra" to "Practice active listening, mediate conversations, study art or design, communicate diplomatically, take trips with partners, or learn about relationships and aesthetics.",
            "scorpio" to "Research taboo subjects, have intense conversations, study psychology or mysteries, write about transformation, investigate deeply, or communicate with penetrating honesty.",
            "sagittarius" to "Study world religions or cultures, teach what inspires you, travel to expand perspective, communicate optimistically, learn foreign languages, or share wisdom through writing.",
            "capricorn" to "Take formal courses, communicate authoritatively, study business or history, plan educational goals, network professionally, or learn traditional skills systematically.",
            "aquarius" to "Study technology or social sciences, communicate progressive ideas, network in unusual circles, learn unconventional subjects, take trips to progressive places, or share revolutionary thoughts.",
            "pisces" to "Keep a dream journal, study spirituality or arts, communicate poetically, learn through osmosis, take meditative walks, or write fiction or music."
        ),

        // 4th House - Home & Family
        4 to mapOf(
            "aries" to "Create your own home space assertively, initiate family changes, exercise at home, protect your territory fiercely, start family projects independently, or renovate with bold colors.",
            "taurus" to "Invest in quality home furnishings, garden or landscape, cook family meals, create stable routines, collect beautiful home items, or build long-lasting family traditions.",
            "gemini" to "Create a home library, communicate regularly with family, have diverse decorating styles, install smart home technology, host family gatherings frequently, or move/redecorate often.",
            "cancer" to "Make your home a sanctuary, care for family members deeply, cook traditional recipes, create emotional safety, honor your roots, or start family rituals.",
            "leo" to "Decorate dramatically, make your home a showplace, host generous gatherings, take pride in family heritage, create warmth at home, or lead family celebrations.",
            "virgo" to "Deep clean and organize regularly, create efficient home systems, maintain health-conscious home environment, serve family practically, or improve home functionality.",
            "libra" to "Decorate harmoniously, create peaceful home atmosphere, host elegant gatherings, mediate family conflicts, partner in home decisions, or invest in home aesthetics.",
            "scorpio" to "Create a private sanctuary, transform your living space dramatically, explore family secrets, investigate ancestry deeply, protect home intensely, or heal family wounds.",
            "sagittarius" to "Fill home with travel mementos, study family philosophy, host international visitors, create space for learning, inspire family optimism, or expand living space.",
            "capricorn" to "Buy property, create traditional home environment, respect family hierarchy, build lasting home foundation, work from home professionally, or invest in real estate.",
            "aquarius" to "Create unconventional living situation, fill home with technology, host diverse friend groups, honor chosen family, live progressively, or experiment with home innovations.",
            "pisces" to "Create meditation space at home, live near water if possible, make home an artistic sanctuary, forgive family wounds, honor ancestors spiritually, or fill home with music and art."
        ),

        // 5th House - Creativity & Romance
        5 to mapOf(
            "aries" to "Take up competitive sports, pursue romance aggressively, create art courageously, play to win, lead children's activities, or start creative projects independently.",
            "taurus" to "Garden or sculpt, pursue steady romance, create through tactile arts, enjoy gourmet food, play music, or find joy in nature and physical beauty.",
            "gemini" to "Try multiple creative hobbies, flirt verbally, write creatively, play word games, teach children, or communicate playfully in romance.",
            "cancer" to "Create emotionally moving art, nurture children, pursue romance that feels like home, play nostalgically, express feelings creatively, or connect with inner child.",
            "leo" to "Act or perform, romance dramatically, create with heart, play generously, lead children's programs, or express yourself boldly and creatively.",
            "virgo" to "Master detailed creative skills, serve children practically, pursue health-conscious pleasures, perfect artistic techniques, play strategically, or create useful art.",
            "libra" to "Create collaborative art, romance gracefully, play cooperatively, work with children diplomatically, enjoy aesthetic pleasures, or balance creativity with others.",
            "scorpio" to "Create transformative art, pursue passionate romance, play psychological games, connect deeply with children, express creatively from your depths, or transform through play.",
            "sagittarius" to "Travel for pleasure, romance optimistically, create philosophical art, play sports or games of chance, teach children enthusiastically, or explore creative freedom.",
            "capricorn" to "Master creative skills professionally, approach romance seriously, play strategically, guide children responsibly, build creative career, or achieve through artistic discipline.",
            "aquarius" to "Create unconventional art, romance uniquely, play with technology, mentor children progressively, experiment creatively, or express original ideas playfully.",
            "pisces" to "Create music or visual art, romance spiritually, play intuitively, connect with children compassionately, express through dance or poetry, or dream creatively."
        ),

        // 6th House - Health & Service
        6 to mapOf(
            "aries" to "Start intense workouts, volunteer energetically, work independently, tackle health challenges actively, serve courageously, or create dynamic daily routines.",
            "taurus" to "Build steady exercise routine, work with natural health, serve through food or resources, maintain regular habits, create stable work environment, or practice yoga.",
            "gemini" to "Try different exercises, work in communication fields, serve through teaching, vary daily routines, learn about health topics, or multitask efficiently.",
            "cancer" to "Care for others professionally, work in healthcare or childcare, serve emotionally, eat comfort foods mindfully, create supportive work environment, or protect your health emotionally.",
            "leo" to "Exercise through dance or fun activities, work creatively, serve generously, maintain health proudly, lead workplace initiatives, or make wellness enjoyable.",
            "virgo" to "Perfect your health routine, work analytically, serve through detailed help, maintain meticulous habits, organize workspace perfectly, or study holistic health.",
            "libra" to "Exercise with partners, work in beauty or design, serve through mediation, maintain harmonious routines, create aesthetic workspace, or balance health practices.",
            "scorpio" to "Practice intense workouts, work in crisis or healing fields, serve through deep help, transform health dramatically, investigate health mysteries, or work with psychological wellness.",
            "sagittarius" to "Try adventurous fitness, work in education or travel, serve through teaching, explore health philosophies, maintain optimistic routines, or work internationally.",
            "capricorn" to "Build disciplined health routine, work professionally and ambitiously, serve through traditional methods, maintain authoritative presence at work, achieve through steady effort.",
            "aquarius" to "Try unique fitness methods, work in technology or humanitarian fields, serve through progressive causes, maintain unconventional routines, or revolutionize workplace.",
            "pisces" to "Practice gentle yoga or swimming, work in healing or arts, serve selflessly, maintain intuitive health routine, create peaceful workspace, or help through spiritual service."
        ),

        // 7th House - Partnerships & Marriage
        7 to mapOf(
            "aries" to "Seek assertive partners, maintain autonomy in relationships, initiate partnerships, compete healthily with partners, counsel others directly, or pursue dynamic one-on-one connections.",
            "taurus" to "Build stable partnerships, seek loyal reliable partners, invest in relationship quality, create beauty with partners, maintain steady connections, or value long-term commitments.",
            "gemini" to "Talk extensively with partners, seek intellectually stimulating relationships, maintain variety in connections, network through partnerships, learn from partners, or communicate needs clearly.",
            "cancer" to "Nurture partnerships, seek emotionally available partners, create family with partner, protect relationships, connect through shared feelings, or build emotional safety together.",
            "leo" to "Seek generous creative partners, romance dramatically, lead in partnerships proudly, celebrate relationships publicly, create joy with partners, or express heart in all connections.",
            "virgo" to "Help partners practically, seek improvement-oriented relationships, organize partnership logistics, serve together, perfect relationship skills, or maintain healthy relationship habits.",
            "libra" to "Seek harmonious balanced partnerships, practice fairness, create beauty with partners, mediate conflicts gracefully, commit to cooperation, or maintain diplomatic connections.",
            "scorpio" to "Seek transformative intense partnerships, share vulnerably, merge resources and souls, explore psychological dynamics, face relationship shadows, or commit with full intensity.",
            "sagittarius" to "Seek adventurous philosophical partners, grow through relationships, travel with partners, explore beliefs together, maintain freedom in commitment, or inspire each other.",
            "capricorn" to "Seek mature responsible partners, build partnerships professionally, commit for long-term, achieve goals together, respect boundaries, or partner in business ventures.",
            "aquarius" to "Seek unconventional progressive partners, maintain independence in relationships, partner in humanitarian causes, network through connections, innovate relationship structures, or value friendship in love.",
            "pisces" to "Seek compassionate artistic partners, merge spiritually, serve together selflessly, practice forgiveness, connect intuitively, or create magic in relationships."
        ),

        // 8th House - Transformation & Shared Resources
        8 to mapOf(
            "aries" to "Face fears directly, invest boldly, initiate financial partnerships, explore sexuality actively, research independently, or transform through action.",
            "taurus" to "Invest in tangible shared assets, build inheritance patiently, manage joint finances conservatively, transform through body work, or create stability through shared resources.",
            "gemini" to "Study investments intellectually, communicate about shared resources, investigate mysteries, learn about psychology, network for joint ventures, or transform through knowledge.",
            "cancer" to "Process family inheritance issues, nurture through crisis, invest in home or family resources, transform through therapy, or share resources emotionally.",
            "leo" to "Invest in entertainment or creativity, transform dramatically, manage shared resources generously, explore power in relationships, or regenerate through self-expression.",
            "virgo" to "Research investments meticulously, organize shared resources, work in health or crisis management, transform through service, or analyze psychological patterns systematically.",
            "libra" to "Partner in investments, balance give-and-take in resources, mediate inheritance issues, transform through relationships, or create harmony in joint finances.",
            "scorpio" to "Dive into shadow work, invest intensely, merge resources completely, explore taboo subjects, transform through crisis, or investigate life's mysteries fearlessly.",
            "sagittarius" to "Study death and rebirth philosophies, invest in foreign or educational ventures, transform through wisdom, explore sexuality spiritually, or expand through crisis.",
            "capricorn" to "Build inheritance systematically, invest in traditional structures, manage others' resources professionally, transform through discipline, or achieve through shared assets.",
            "aquarius" to "Invest in technology or humanitarian causes, revolutionize shared resources, transform through groups, explore unconventional intimacy, or network for joint ventures.",
            "pisces" to "Transform through meditation or therapy, invest intuitively, merge spiritually with others, explore psychic abilities, or heal through compassionate release."
        ),

        // 9th House - Philosophy & Travel
        9 to mapOf(
            "aries" to "Travel independently to challenging places, pioneer new philosophies, teach boldly, study what excites you, publish courageously, or explore beliefs actively.",
            "taurus" to "Travel to beautiful natural places, study practical philosophy, teach with patience, build educational credentials, invest in learning, or explore steadily.",
            "gemini" to "Study multiple subjects, travel frequently to various places, teach through communication, write about beliefs, network internationally, or explore intellectually.",
            "cancer" to "Travel to ancestral homelands, study family beliefs, teach nurturingly, explore emotional philosophy, publish about feelings, or learn about cultural roots.",
            "leo" to "Travel to exciting destinations, study creative philosophy, teach dramatically, publish confidently, inspire others through beliefs, or explore with enthusiasm.",
            "virgo" to "Analyze philosophies critically, travel with careful planning, teach practical wisdom, perfect foreign language skills, or explore through systematic research.",
            "libra" to "Travel to artistic destinations, study philosophy of beauty and justice, teach cooperatively, publish about harmony, or explore with partners.",
            "scorpio" to "Travel to transformative places, study occult or psychological philosophy, teach intensely, research hidden wisdom, or explore life's deeper meaning.",
            "sagittarius" to "Travel extensively, study multiple philosophies, teach enthusiastically, publish freely, expand consciousness constantly, or live adventurously abroad.",
            "capricorn" to "Pursue advanced degrees, travel for professional reasons, teach authoritatively, study established philosophies, or build educational reputation.",
            "aquarius" to "Study revolutionary ideas, travel to progressive places, teach innovative methods, publish humanitarian philosophy, or explore future-oriented beliefs.",
            "pisces" to "Travel to sacred sites, study mysticism, teach compassionately, publish poetry or spiritual writing, or explore transcendent philosophy."
        ),

        // 10th House - Career & Public Image
        10 to mapOf(
            "aries" to "Start your own business, lead teams directly, pioneer in your field, take career risks, build reputation through courage, or compete professionally.",
            "taurus" to "Create stable career path, work in finance or beauty industries, build professional reputation slowly, invest in quality work, or achieve through persistence.",
            "gemini" to "Work in media or education, network professionally, build versatile career, speak publicly, write professionally, or teach in your field.",
            "cancer" to "Work in caregiving or food industries, build reputation through empathy, create family-like workplace, protect your career emotionally, or lead with compassion.",
            "leo" to "Build creative career, lead with heart, perform or entertain professionally, inspire others through work, shine publicly, or express yourself through profession.",
            "virgo" to "Perfect professional skills, work in health or analysis fields, organize systems at work, serve through expertise, maintain high standards, or improve workplace efficiency.",
            "libra" to "Work in law, design, or diplomacy, build relationships professionally, create harmonious reputation, collaborate for success, or counsel others.",
            "scorpio" to "Work in psychology, finance, or crisis fields, build powerful reputation, transform industries, manage others' resources, or achieve through intensity.",
            "sagittarius" to "Work in education, publishing, or travel industries, inspire through your career, build international reputation, teach what you know, or expand professionally.",
            "capricorn" to "Climb career ladder systematically, build authority, work in traditional industries, achieve recognition through discipline, or master your profession completely.",
            "aquarius" to "Work in technology or humanitarian fields, build progressive reputation, revolutionize your industry, network widely, or create unconventional career.",
            "pisces" to "Work in healing, arts, or spiritual fields, build reputation through service, inspire through creativity, help others professionally, or flow with career opportunities."
        ),

        // 11th House - Friends & Community
        11 to mapOf(
            "aries" to "Start or lead groups, make friends through competition, pioneer social causes, initiate community projects, network independently, or rally friends for action.",
            "taurus" to "Build stable friendships, join groups focused on resources or beauty, network for material goals, maintain long-term connections, or create community through shared values.",
            "gemini" to "Make diverse friends, join multiple groups, communicate in communities, connect people together, network constantly, or facilitate group communication.",
            "cancer" to "Create family-like friend groups, join nurturing communities, make friends through shared feelings, protect group emotionally, or build supportive networks.",
            "leo" to "Lead friend groups, join creative communities, inspire collective projects, celebrate friendships generously, network with heart, or create joy in groups.",
            "virgo" to "Join service organizations, help friends practically, organize group activities, network in professional communities, or improve group efficiency.",
            "libra" to "Create balanced friendships, join aesthetic or justice-oriented groups, mediate in communities, network diplomatically, or collaborate in groups cooperatively.",
            "scorpio" to "Form intense friendships, join transformative groups, investigate community psychology, network strategically, or create powerful alliances.",
            "sagittarius" to "Make international friends, join philosophical or educational groups, inspire community through optimism, network globally, or expand social consciousness.",
            "capricorn" to "Network professionally, join established organizations, build reputation in groups, make friends with successful people, or organize community systematically.",
            "aquarius" to "Join humanitarian causes, make unconventional friends, network in progressive groups, revolutionize community, or champion social change collectively.",
            "pisces" to "Join spiritual or artistic communities, make empathetic friends, serve groups selflessly, network intuitively, or dissolve boundaries in friendship."
        ),

        // 12th House - Spirituality & Subconscious
        12 to mapOf(
            "aries" to "Meditate on fears, volunteer in challenging environments, work behind scenes independently, practice solo spiritual practices, or face subconscious shadows actively.",
            "taurus" to "Practice nature meditation, work in peaceful institutions, build spiritual routine, create sacred physical space, or ground spiritual insights in body.",
            "gemini" to "Keep dream journal, study spiritual texts, work in libraries or research, meditate on thoughts, communicate with subconscious, or write about spiritual insights.",
            "cancer" to "Practice inner child work, volunteer in nurturing institutions, meditate on family wounds, create emotional sanctuary, or heal ancestral patterns.",
            "leo" to "Express spiritual insights creatively, meditate on personal power, work behind scenes in arts, practice heart-centered meditation, or serve children anonymously.",
            "virgo" to "Work in hospitals or care facilities, practice analytical meditation, serve others anonymously, organize spiritual practices, or heal through practical service.",
            "libra" to "Meditate on relationships, work in peaceful institutions, practice balanced spirituality, volunteer in artistic settings, or find peace through beauty.",
            "scorpio" to "Practice shadow work intensely, volunteer in crisis settings, meditate on transformation, explore subconscious fearlessly, or work in healing institutions.",
            "sagittarius" to "Study spiritual philosophy, meditate on meaning, work in educational institutions, practice faith, or volunteer internationally anonymously.",
            "capricorn" to "Practice structured meditation, work professionally in institutions, build spiritual authority, meditate systematically, or serve through traditional methods.",
            "aquarius" to "Meditate on humanity, volunteer in progressive institutions, practice group spiritual work, explore unconventional spirituality, or serve humanitarian causes anonymously.",
            "pisces" to "Practice deep meditation, work in spiritual or healing institutions, volunteer compassionately, dissolve ego, connect with divine, or serve selflessly."
        )
    )
}

