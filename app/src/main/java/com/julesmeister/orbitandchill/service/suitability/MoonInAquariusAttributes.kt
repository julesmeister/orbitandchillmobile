package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Aquarius Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Aquarius: Fixed Air - Innovative, humanitarian, independent, unconventional, future-oriented
 *
 * Moon in Aquarius = Detached emotions, intellectual feelings, need for independence and innovation
 */
object MoonInAquariusAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> aquarius1stHouse()
            2 -> aquarius2ndHouse()
            3 -> aquarius3rdHouse()
            4 -> aquarius4thHouse()
            5 -> aquarius5thHouse()
            6 -> aquarius6thHouse()
            7 -> aquarius7thHouse()
            8 -> aquarius8thHouse()
            9 -> aquarius9thHouse()
            10 -> aquarius10thHouse()
            11 -> aquarius11thHouse()
            12 -> aquarius12thHouse()
            else -> null
        }
    }

    private fun aquarius1stHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 1,

        strengths = listOf("Unique emotional perspective", "Independent nature", "Innovative thinking", "Humanitarian outlook", "Intellectual emotions"),
        challenges = listOf("Emotional detachment", "Difficulty with intimacy", "Rebellious tendencies", "Feeling like an outsider"),
        motivations = listOf("Independence", "Innovation", "Humanitarian causes", "Uniqueness"),
        talents = listOf("Objective perspective", "Innovative problem-solving", "Group awareness", "Future-thinking"),
        coreTraits = listOf("Unconventional", "Detached", "Innovative", "Independent", "Humanitarian"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity centered on uniqueness, innovation, independence, and detached perspective",

        careerFields = listOf("Technology", "Social innovation", "Humanitarian work", "Science", "Future-focused industries", "Community organizing"),
        businessIdeas = listOf("Tech startup", "Social enterprise", "Innovation consulting", "Future-tech products", "Humanitarian platform", "Community solutions"),
        workStyle = "Independent, innovative, needs freedom, unconventional approach, group-aware",
        idealWorkEnvironment = "Progressive, tech-forward, independent role, humanitarian mission, innovative culture",
        leadershipStyle = "Leads through innovation, independence, humanitarian vision, unconventional methods",

        loveStyle = "Emotionally detached, needs independence, friendship-based love, unconventional romance",
        romanticNeeds = listOf("Independence", "Mental connection", "Friendship first", "Unconventional relationship"),
        idealPartnerTraits = listOf("Independent", "Intellectually stimulating", "Unconventional", "Humanitarian"),
        relationshipChallenges = listOf("Emotional detachment", "Need for space", "Difficulty with traditional intimacy"),
        dealbreakers = listOf("Possessiveness", "Conventionality", "Emotional neediness", "Close-mindedness")
    )

    private fun aquarius2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 2,

        strengths = listOf("Innovative income", "Unconventional finances", "Humanitarian spending", "Tech-based earning", "Future-focused investments"),
        challenges = listOf("Unpredictable income", "Detachment from money", "Impractical spending on causes", "Financial instability"),
        motivations = listOf("Financial independence", "Innovative wealth", "Humanitarian funding", "Unconventional resources"),
        talents = listOf("Tech income", "Innovative investments", "Crowdfunding", "Future-market awareness"),
        coreTraits = listOf("Unconventional earner", "Tech-savvy financier", "Humanitarian spender", "Independent resources"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through unconventional finances, innovative income, humanitarian spending",

        careerFields = listOf("Tech industry", "Cryptocurrency", "Social enterprises", "Innovation economy", "Freelance tech", "Future investments"),
        businessIdeas = listOf("Tech product business", "Social impact investing", "Innovation platform", "Crypto services", "Humanitarian fundraising", "Future-tech consulting"),
        workStyle = "Earns through innovation, unconventional income streams, tech-based revenue",
        idealWorkEnvironment = "Independent earning, tech-forward income, humanitarian business model, unconventional finances",
        leadershipStyle = "Leads through innovative financial thinking and humanitarian resource management",

        loveStyle = "Shows love through innovative gifts, humanitarian donations together, unconventional sharing",
        romanticNeeds = listOf("Financial independence", "Unconventional sharing", "Tech resources", "Humanitarian spending"),
        idealPartnerTraits = listOf("Financially independent", "Tech-savvy", "Humanitarian values", "Unconventional"),
        relationshipChallenges = listOf("Financial unpredictability", "Detachment from money matters", "Impractical spending"),
        dealbreakers = listOf("Financial control", "Conventional money views", "Greed", "Anti-technology")
    )

    private fun aquarius3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 3,

        strengths = listOf("Innovative communication", "Objective thinking", "Humanitarian messaging", "Tech-savvy learning", "Future-focused ideas"),
        challenges = listOf("Emotionally detached communication", "Overly rational", "Difficulty with small talk", "Unconventional to point of misunderstanding"),
        motivations = listOf("Innovative ideas", "Humanitarian communication", "Mental independence", "Future thinking"),
        talents = listOf("Tech communication", "Objective analysis", "Innovative teaching", "Future-trend spotting"),
        coreTraits = listOf("Unconventional thinker", "Tech communicator", "Objective speaker", "Independent learner"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through innovative communication, objective thinking, humanitarian ideas",

        careerFields = listOf("Tech writing", "Social media innovation", "Future forecasting", "Science communication", "Humanitarian journalism", "Tech education"),
        businessIdeas = listOf("Tech blog", "Innovation newsletter", "Future-trends platform", "Humanitarian communication service", "Tech education business", "Social innovation content"),
        workStyle = "Innovative communication, objective messaging, tech-forward dialogue, independent thinking",
        idealWorkEnvironment = "Tech-enabled communication, innovative ideas welcomed, independent thought valued, humanitarian mission",
        leadershipStyle = "Leads through innovative ideas and objective communication",

        loveStyle = "Communicates love intellectually, innovative conversations, humanitarian discussions, detached expressions",
        romanticNeeds = listOf("Intellectual stimulation", "Innovative dialogue", "Mental independence", "Unconventional communication"),
        idealPartnerTraits = listOf("Intellectually curious", "Tech-savvy", "Good communicator", "Open-minded"),
        relationshipChallenges = listOf("Emotional detachment in talk", "Overly rational", "Difficulty with emotional expressions"),
        dealbreakers = listOf("Anti-intellectualism", "Conventional thinking", "Emotional manipulation", "Close-mindedness")
    )

    private fun aquarius4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 4,

        strengths = listOf("Unconventional home", "Progressive family", "Tech-forward domestic life", "Independent roots", "Humanitarian upbringing"),
        challenges = listOf("Detached from family", "Unconventional upbringing causing alienation", "Unstable home", "Difficulty with traditional family"),
        motivations = listOf("Independent home", "Progressive family", "Unconventional roots", "Humanitarian foundation"),
        talents = listOf("Creating unique home", "Tech home setup", "Progressive parenting", "Independent nurturing"),
        coreTraits = listOf("Unconventional homebody", "Tech-forward parent", "Independent nurturer", "Progressive family member"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through unconventional home, progressive family, independent domestic life",

        careerFields = listOf("Smart home tech", "Alternative housing", "Progressive family services", "Home innovation", "Unconventional real estate", "Family counseling"),
        businessIdeas = listOf("Smart home consulting", "Alternative living spaces", "Progressive parenting coaching", "Home tech business", "Unconventional family services", "Future home design"),
        workStyle = "Works from innovative home, independent domestic setup, tech-forward base",
        idealWorkEnvironment = "Home-based tech work, unconventional domestic setting, independent family life",
        leadershipStyle = "Leads family through progressive values and innovative approaches",

        loveStyle = "Creates unconventional home together, progressive family values, independent yet committed partnership",
        romanticNeeds = listOf("Independent home life", "Progressive family", "Unconventional domestic partnership", "Tech-forward home"),
        idealPartnerTraits = listOf("Progressive", "Independent", "Unconventional", "Tech-savvy homebody"),
        relationshipChallenges = listOf("Detachment from family", "Unconventional causing conflict", "Instability at home"),
        dealbreakers = listOf("Traditional family expectations", "Conventional home life", "Possessive family dynamics", "Anti-technology home")
    )

    private fun aquarius5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 5,

        strengths = listOf("Innovative creativity", "Unconventional self-expression", "Humanitarian art", "Tech-based creativity", "Progressive parenting"),
        challenges = listOf("Detached from emotions in art", "Unconventional romance causing issues", "Difficulty with traditional parenting", "Erratic creativity"),
        motivations = listOf("Innovative expression", "Unconventional romance", "Humanitarian creativity", "Tech artistry"),
        talents = listOf("Tech creativity", "Innovative arts", "Progressive entertainment", "Unconventional self-expression"),
        coreTraits = listOf("Unconventional creator", "Detached romantic", "Innovative artist", "Progressive parent"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through innovative creativity, unconventional romance, humanitarian expression",

        careerFields = listOf("Tech arts", "Digital creativity", "Social innovation entertainment", "Future-focused arts", "Progressive child development", "Unconventional entertainment"),
        businessIdeas = listOf("Tech art business", "Digital creative platform", "Innovation entertainment", "Progressive parenting products", "Social impact arts", "Future creativity services"),
        workStyle = "Innovative creative approach, unconventional expression, tech-forward artistry",
        idealWorkEnvironment = "Creative tech environment, unconventional expression welcomed, humanitarian arts mission",
        leadershipStyle = "Leads creative projects through innovation and unconventional vision",

        loveStyle = "Unconventional romance, friendship-based love, emotionally detached, innovative expressions",
        romanticNeeds = listOf("Friendship in romance", "Independence in love", "Unconventional relationship", "Intellectual connection"),
        idealPartnerTraits = listOf("Best friend first", "Unconventional", "Independent", "Intellectually creative"),
        relationshipChallenges = listOf("Emotional detachment", "Unconventional causing confusion", "Need for independence"),
        dealbreakers = listOf("Traditional romance expectations", "Possessive love", "Emotional neediness", "Conventional relationship")
    )

    private fun aquarius6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 6,

        strengths = listOf("Innovative work methods", "Tech-forward health", "Unconventional routines", "Humanitarian service", "Independent work ethic"),
        challenges = listOf("Erratic routines", "Unconventional health practices", "Difficulty with traditional jobs", "Detachment from daily tasks"),
        motivations = listOf("Innovative productivity", "Unconventional wellness", "Independent work", "Humanitarian service"),
        talents = listOf("Tech productivity", "Innovative health approaches", "Unconventional service", "Independent work methods"),
        coreTraits = listOf("Unconventional worker", "Tech-health focused", "Independent servant", "Innovative routines"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through innovative work, unconventional health, humanitarian service",

        careerFields = listOf("Tech jobs", "Alternative health", "Innovation consulting", "Freelance work", "Humanitarian service", "Future-focused productivity"),
        businessIdeas = listOf("Tech productivity tools", "Alternative wellness business", "Innovation consulting", "Freelance platform", "Humanitarian service org", "Future work methods"),
        workStyle = "Independent work, unconventional methods, tech-forward productivity, humanitarian focus",
        idealWorkEnvironment = "Remote/flexible work, tech-enabled, unconventional routines, humanitarian mission",
        leadershipStyle = "Leads through innovative work methods and humanitarian service approach",

        loveStyle = "Shows love through innovative help, tech support, humanitarian service together, unconventional care",
        romanticNeeds = listOf("Independent routines", "Unconventional wellness together", "Tech lifestyle", "Humanitarian service partnership"),
        idealPartnerTraits = listOf("Health-conscious innovator", "Independent", "Tech-savvy", "Humanitarian"),
        relationshipChallenges = listOf("Erratic schedules", "Unconventional health causing concern", "Work independence conflicts"),
        dealbreakers = listOf("Rigid routines", "Traditional health only", "Controlling work", "Anti-technology")
    )

    private fun aquarius7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 7,

        strengths = listOf("Independent partnerships", "Unconventional marriage", "Humanitarian collaboration", "Intellectual unions", "Progressive relationships"),
        challenges = listOf("Emotional detachment in partnership", "Fear of losing independence", "Unconventional causing relationship issues", "Difficulty with commitment"),
        motivations = listOf("Independent partnership", "Unconventional union", "Intellectual collaboration", "Humanitarian marriage"),
        talents = listOf("Progressive partnerships", "Intellectual mediation", "Unconventional collaboration", "Independent yet committed"),
        coreTraits = listOf("Independent partner", "Unconventional spouse", "Intellectual collaborator", "Progressive relationship-seeker"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through independent partnerships, unconventional marriage, intellectual unions",

        careerFields = listOf("Partnership innovation", "Alternative mediation", "Progressive counseling", "Tech collaboration", "Humanitarian partnerships", "Unconventional law"),
        businessIdeas = listOf("Progressive relationship coaching", "Alternative partnership consulting", "Tech collaboration platform", "Humanitarian partnership services", "Unconventional mediation", "Independent union consulting"),
        workStyle = "Independent collaboration, unconventional partnerships, intellectual teamwork, progressive cooperation",
        idealWorkEnvironment = "Independent partnerships, unconventional collaboration, tech-enabled teamwork, humanitarian unions",
        leadershipStyle = "Co-leads through innovation, independence, and unconventional partnership approach",

        loveStyle = "Needs independence in partnership, best friends first, unconventional marriage, intellectual connection",
        romanticNeeds = listOf("Partnership independence", "Friendship foundation", "Intellectual equality", "Unconventional relationship"),
        idealPartnerTraits = listOf("Independent", "Best friend", "Intellectually equal", "Unconventional", "Progressive"),
        relationshipChallenges = listOf("Emotional detachment", "Fear of losing self", "Unconventional causing conflict", "Commitment fears"),
        dealbreakers = listOf("Possessiveness", "Traditional marriage expectations", "Emotional dependency", "Close-mindedness")
    )

    private fun aquarius8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 8,

        strengths = listOf("Innovative transformation", "Unconventional psychology", "Humanitarian depth work", "Independent intimacy", "Future-focused rebirth"),
        challenges = listOf("Detachment from deep emotions", "Unconventional intimacy causing issues", "Difficulty with emotional surrender", "Erratic transformation"),
        motivations = listOf("Innovative transformation", "Unconventional depth", "Independent intimacy", "Humanitarian psychology"),
        talents = listOf("Progressive psychology", "Innovative healing", "Unconventional depth work", "Independent transformation"),
        coreTraits = listOf("Unconventionally deep", "Detached transformer", "Innovative psychologist", "Independent in intimacy"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotional security through unconventional transformation, innovative depth, independent intimacy",

        careerFields = listOf("Alternative psychology", "Innovation therapy", "Humanitarian depth work", "Tech-based healing", "Progressive transformation coaching", "Unconventional finance"),
        businessIdeas = listOf("Alternative therapy practice", "Innovation healing platform", "Progressive psychology services", "Tech transformation tools", "Humanitarian depth coaching", "Unconventional resource management"),
        workStyle = "Unconventional depth work, innovative transformation approaches, independent yet deep",
        idealWorkEnvironment = "Progressive psychology setting, innovative healing space, unconventional intimacy work, tech-enabled depth",
        leadershipStyle = "Leads through innovative transformation and unconventional depth approaches",

        loveStyle = "Unconventional intimacy, intellectually deep, detached yet transformative, progressive sexuality",
        romanticNeeds = listOf("Unconventional intimacy", "Intellectual depth", "Independent transformation", "Progressive sexuality"),
        idealPartnerTraits = listOf("Unconventionally intimate", "Intellectually deep", "Transformatively independent", "Progressively open"),
        relationshipChallenges = listOf("Emotional detachment in intimacy", "Unconventional causing discomfort", "Fear of full surrender"),
        dealbreakers = listOf("Traditional intimacy expectations", "Possessive depth", "Emotional manipulation", "Close-minded sexuality")
    )

    private fun aquarius9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 9,

        strengths = listOf("Progressive philosophy", "Innovative education", "Humanitarian beliefs", "Future-focused worldview", "Unconventional wisdom"),
        challenges = listOf("Detached from traditional beliefs", "Overly radical philosophy", "Difficulty with conventional education", "Alienating worldview"),
        motivations = listOf("Progressive truth-seeking", "Innovative education", "Humanitarian philosophy", "Future wisdom"),
        talents = listOf("Future forecasting", "Progressive teaching", "Innovative philosophy", "Unconventional wisdom"),
        coreTraits = listOf("Progressive philosopher", "Innovative educator", "Humanitarian believer", "Future-focused thinker"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through progressive philosophy, innovative education, humanitarian beliefs",

        careerFields = listOf("Future studies", "Progressive education", "Humanitarian teaching", "Innovation philosophy", "Alternative education", "Future-focused research"),
        businessIdeas = listOf("Future education platform", "Progressive philosophy coaching", "Humanitarian teaching business", "Innovation wisdom services", "Alternative learning", "Future studies consulting"),
        workStyle = "Progressive teaching, innovative education, unconventional philosophy, humanitarian wisdom sharing",
        idealWorkEnvironment = "Progressive education setting, innovative learning environment, future-focused institution, humanitarian mission",
        leadershipStyle = "Leads through progressive philosophy and innovative educational vision",

        loveStyle = "Intellectual soul connection, progressive beliefs partnership, humanitarian philosophy together, future-focused love",
        romanticNeeds = listOf("Shared progressive values", "Intellectual exploration", "Humanitarian beliefs", "Future vision together"),
        idealPartnerTraits = listOf("Progressively minded", "Intellectually curious", "Humanitarian", "Future-focused"),
        relationshipChallenges = listOf("Overly radical beliefs", "Detachment from tradition", "Alienating philosophy"),
        dealbreakers = listOf("Conservative beliefs", "Close-mindedness", "Anti-intellectualism", "Backward-looking")
    )

    private fun aquarius10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 10,

        strengths = listOf("Innovative career", "Unconventional success", "Humanitarian reputation", "Tech-forward leadership", "Progressive authority"),
        challenges = listOf("Career instability", "Unconventional reputation causing issues", "Difficulty with traditional success", "Detachment from career emotions"),
        motivations = listOf("Innovative success", "Humanitarian impact", "Unconventional achievement", "Future-focused career"),
        talents = listOf("Tech leadership", "Innovation authority", "Humanitarian career building", "Progressive reputation"),
        coreTraits = listOf("Unconventional professional", "Tech-forward leader", "Humanitarian achiever", "Progressive authority"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through innovative career, unconventional success, humanitarian reputation",

        careerFields = listOf("Tech leadership", "Social innovation", "Future industries", "Humanitarian organizations", "Progressive sectors", "Alternative careers"),
        businessIdeas = listOf("Tech startup leadership", "Social enterprise", "Innovation consulting firm", "Humanitarian organization", "Future-tech company", "Progressive business"),
        workStyle = "Unconventional career path, innovative professional approach, humanitarian mission-driven, tech-forward",
        idealWorkEnvironment = "Tech industry, social innovation sector, unconventional success path, humanitarian mission, progressive culture",
        leadershipStyle = "Leads through innovation, humanitarian vision, unconventional methods, and future focus",

        loveStyle = "Career independence important, progressive power couple, humanitarian partnership, unconventional professional support",
        romanticNeeds = listOf("Career independence", "Progressive professional values", "Humanitarian mission support", "Unconventional success"),
        idealPartnerTraits = listOf("Professionally independent", "Progressively successful", "Humanitarian", "Tech-savvy"),
        relationshipChallenges = listOf("Career instability", "Unconventional path causing concern", "Work-life detachment"),
        dealbreakers = listOf("Traditional career expectations", "Anti-technology", "Conventional success obsession", "Non-humanitarian values")
    )

    private fun aquarius11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 11,

        strengths = listOf("Natural networker", "Humanitarian friendships", "Innovative community", "Progressive groups", "Future-focused aspirations"),
        challenges = listOf("Detached from close friendships", "Unconventional causing group alienation", "Difficulty with traditional social structures", "Erratic social life"),
        motivations = listOf("Humanitarian community", "Progressive friendships", "Innovative networking", "Future aspirations"),
        talents = listOf("Community organizing", "Progressive networking", "Humanitarian group leadership", "Innovative social connections"),
        coreTraits = listOf("Humanitarian friend", "Progressive networker", "Innovative community member", "Future-focused aspirator"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through humanitarian friendships, progressive community, innovative groups - HOME placement!",

        careerFields = listOf("Community organizing", "Social innovation", "Nonprofit leadership", "Progressive networking", "Humanitarian causes", "Future-focused groups"),
        businessIdeas = listOf("Social impact organization", "Progressive networking platform", "Humanitarian community business", "Innovation group services", "Future-focused social enterprise", "Community tech solutions"),
        workStyle = "Collaborative humanitarian work, progressive team dynamics, innovative group projects, future-focused networking",
        idealWorkEnvironment = "Humanitarian organizations, progressive groups, innovative teams, future-oriented communities, tech-enabled networking",
        leadershipStyle = "Leads groups through humanitarian vision, progressive values, and innovative community building",

        loveStyle = "Friends-to-lovers ideal, group-oriented romance, humanitarian partnership, progressive social love",
        romanticNeeds = listOf("Friendship foundation", "Shared humanitarian values", "Progressive social life", "Group acceptance"),
        idealPartnerTraits = listOf("Best friend", "Humanitarian", "Socially progressive", "Group-oriented", "Future-focused"),
        relationshipChallenges = listOf("Emotional detachment", "Group vs couple balance", "Unconventional social causing issues"),
        dealbreakers = listOf("Selfish values", "Traditional social expectations", "Anti-humanitarian", "Close-minded groups")
    )

    private fun aquarius12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Aquarius",
        houseNumber = 12,

        strengths = listOf("Innovative spirituality", "Humanitarian compassion", "Progressive healing", "Unconventional transcendence", "Future-focused service"),
        challenges = listOf("Spiritual detachment", "Unconventional practices causing alienation", "Difficulty with traditional spirituality", "Erratic healing"),
        motivations = listOf("Innovative healing", "Humanitarian service", "Progressive spirituality", "Unconventional transcendence"),
        talents = listOf("Alternative healing", "Progressive compassion", "Innovative meditation", "Humanitarian service"),
        coreTraits = listOf("Unconventionally spiritual", "Humanitarian healer", "Progressive servant", "Innovative transcendent"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through innovative spirituality, humanitarian service, unconventional healing",

        careerFields = listOf("Alternative healing", "Progressive spirituality", "Humanitarian service", "Innovation therapy", "Future-focused compassion work", "Unconventional retreats"),
        businessIdeas = listOf("Alternative healing center", "Progressive spiritual practice", "Humanitarian service organization", "Innovation meditation", "Future healing modalities", "Unconventional retreat business"),
        workStyle = "Behind-the-scenes innovation, humanitarian service, unconventional healing, progressive spirituality",
        idealWorkEnvironment = "Alternative spiritual setting, humanitarian service organization, progressive healing space, innovative compassion work",
        leadershipStyle = "Leads through humanitarian compassion and innovative spiritual vision",

        loveStyle = "Spiritual friendship love, humanitarian partnership, progressive soul connection, unconventional transcendent intimacy",
        romanticNeeds = listOf("Spiritual independence", "Humanitarian values", "Progressive spirituality", "Unconventional healing together"),
        idealPartnerTraits = listOf("Spiritually progressive", "Humanitarian healer", "Compassionately innovative", "Unconventionally transcendent"),
        relationshipChallenges = listOf("Spiritual detachment", "Unconventional causing confusion", "Difficulty with emotional surrender"),
        dealbreakers = listOf("Traditional spirituality only", "Selfish values", "Conventional healing", "Close-minded transcendence")
    )
}
