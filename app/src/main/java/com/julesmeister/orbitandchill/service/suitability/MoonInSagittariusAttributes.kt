package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.EnergyType
import com.julesmeister.orbitandchill.data.PlacementAttributes

/**
 * Moon in Sagittarius Attributes
 *
 * Moon represents: Emotions, instincts, subconscious, mother, nurturing, habits, comfort
 * Sagittarius: Mutable Fire - Expansive, philosophical, adventurous, optimistic, freedom-loving
 *
 * Moon in Sagittarius = Emotional freedom through exploration, optimistic feelings, restless spirit
 */
object MoonInSagittariusAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> sagittarius1stHouse()
            2 -> sagittarius2ndHouse()
            3 -> sagittarius3rdHouse()
            4 -> sagittarius4thHouse()
            5 -> sagittarius5thHouse()
            6 -> sagittarius6thHouse()
            7 -> sagittarius7thHouse()
            8 -> sagittarius8thHouse()
            9 -> sagittarius9thHouse()
            10 -> sagittarius10thHouse()
            11 -> sagittarius11thHouse()
            12 -> sagittarius12thHouse()
            else -> null
        }
    }

    private fun sagittarius1stHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 1,

        strengths = listOf("Optimistic nature", "Emotional freedom", "Adventurous spirit", "Philosophical outlook", "Inspiring presence"),
        challenges = listOf("Emotional restlessness", "Commitment-phobia", "Over-optimism", "Tactless honesty"),
        motivations = listOf("Freedom", "Adventure", "Truth-seeking", "Expansion"),
        talents = listOf("Inspiring others", "Philosophical thinking", "Adventurous living", "Optimistic outlook"),
        coreTraits = listOf("Adventurous", "Optimistic", "Free-spirited", "Philosophical", "Restless"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Identity centered on freedom, adventure, and philosophical exploration",

        careerFields = listOf("Travel industry", "Teaching", "Philosophy", "Adventure sports", "International business", "Motivational speaking"),
        businessIdeas = listOf("Adventure travel company", "Philosophical coaching", "International consulting", "Freedom lifestyle brand", "Inspirational content", "Exploration services"),
        workStyle = "Needs freedom, variety, big-picture thinking, international scope",
        idealWorkEnvironment = "Freedom-based, travel-friendly, diverse, expansive opportunities",
        leadershipStyle = "Leads through inspiration, vision, optimism, and freedom-giving",

        loveStyle = "Freedom-loving, adventurous, optimistic, needs space and exploration",
        romanticNeeds = listOf("Freedom", "Adventure together", "Philosophical connection", "Space to explore"),
        idealPartnerTraits = listOf("Adventurous", "Independent", "Optimistic", "Open-minded"),
        relationshipChallenges = listOf("Commitment fear", "Need for freedom", "Restlessness", "Blunt honesty"),
        dealbreakers = listOf("Possessiveness", "Closed-mindedness", "Lack of adventure", "Pessimism")
    )

    private fun sagittarius2ndHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 2,

        strengths = listOf("Optimistic finances", "Adventurous investments", "Generous spending", "Expansive resources", "Freedom through money"),
        challenges = listOf("Overspending on travel", "Financial over-optimism", "Risky investments", "Lack of savings discipline"),
        motivations = listOf("Financial freedom", "Adventurous income", "Expansive wealth", "Generous giving"),
        talents = listOf("International income", "Optimistic investing", "Adventure monetization", "Freedom-based earning"),
        coreTraits = listOf("Generous", "Adventurous spender", "Optimistic about money", "Freedom-focused finances"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through financial freedom, adventure resources, expansive wealth",

        careerFields = listOf("International finance", "Travel industry income", "Adventure business", "Teaching abroad", "Import/export", "Freedom consulting"),
        businessIdeas = listOf("Adventure tourism", "International trading", "Freedom coaching business", "Travel blogging", "Philosophical products", "Exploration gear company"),
        workStyle = "Earns through adventure, needs financial freedom, optimistic about income",
        idealWorkEnvironment = "Location-independent income, freedom-based, international earning",
        leadershipStyle = "Leads through generous vision and expansive financial thinking",

        loveStyle = "Shows love through generous gifts, adventure experiences, financial freedom",
        romanticNeeds = listOf("Financial independence", "Adventure budget", "Generous sharing", "Freedom resources"),
        idealPartnerTraits = listOf("Financially independent", "Generous", "Adventure-loving", "Optimistic about money"),
        relationshipChallenges = listOf("Financial recklessness", "Overspending on experiences", "Lack of savings"),
        dealbreakers = listOf("Financial control", "Stinginess", "No adventure budget", "Pessimistic about money")
    )

    private fun sagittarius3rdHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 3,

        strengths = listOf("Optimistic communication", "Philosophical thinking", "Adventurous learning", "Inspiring speech", "Big-picture perspective"),
        challenges = listOf("Tactless honesty", "Over-generalizing", "Restless mind", "Blunt communication"),
        motivations = listOf("Truth-telling", "Philosophical exploration", "Inspiring others", "Mental freedom"),
        talents = listOf("Motivational speaking", "Philosophical writing", "Adventurous storytelling", "Optimistic teaching"),
        coreTraits = listOf("Honest communicator", "Philosophical thinker", "Optimistic speaker", "Adventurous learner"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through honest communication, philosophical learning, adventurous thinking",

        careerFields = listOf("Motivational speaking", "Travel writing", "Philosophy teaching", "Adventure journalism", "International communication", "Truth-seeking journalism"),
        businessIdeas = listOf("Inspirational podcast", "Adventure blogging", "Philosophical newsletter", "Truth-telling platform", "Motivation coaching", "Travel storytelling"),
        workStyle = "Free-flowing communication, honest dialogue, big-picture thinking",
        idealWorkEnvironment = "Intellectually free, diverse perspectives, adventurous communication",
        leadershipStyle = "Leads through inspiring vision and honest communication",

        loveStyle = "Honest communication, philosophical talks, adventurous conversations, inspiring words",
        romanticNeeds = listOf("Honest dialogue", "Philosophical connection", "Adventurous communication", "Mental freedom"),
        idealPartnerTraits = listOf("Honest", "Philosophically minded", "Good conversationalist", "Open to truth"),
        relationshipChallenges = listOf("Brutal honesty", "Tactlessness", "Over-generalizing partner", "Restless communication"),
        dealbreakers = listOf("Dishonesty", "Closed-mindedness", "Shallow conversation", "Mental rigidity")
    )

    private fun sagittarius4thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 4,

        strengths = listOf("Adventurous home", "Optimistic family", "Philosophical roots", "Freedom-loving upbringing", "Culturally diverse home"),
        challenges = listOf("Restless at home", "Avoiding domestic roots", "Family freedom conflicts", "Nomadic tendencies"),
        motivations = listOf("Home freedom", "Adventurous base", "Philosophical family", "Expansive roots"),
        talents = listOf("Creating adventurous home", "Philosophical parenting", "Freedom-based nurturing", "Cultural home environment"),
        coreTraits = listOf("Nomadic homebody", "Philosophically rooted", "Freedom-loving family", "Adventurous nurturer"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through adventurous home, philosophical roots, freedom-based family",

        careerFields = listOf("Home-based travel business", "International real estate", "Cultural home consulting", "Adventure parenting coaching", "Nomadic lifestyle design", "Philosophical family therapy"),
        businessIdeas = listOf("Nomadic home consulting", "Adventure family planning", "Cultural home decor", "Freedom parenting coaching", "International home business", "Philosophical family services"),
        workStyle = "Works from anywhere, needs home freedom, nomadic base",
        idealWorkEnvironment = "Location-independent, home base for adventures, cultural domestic setting",
        leadershipStyle = "Leads family through freedom, adventure, and philosophical values",

        loveStyle = "Creates adventurous home together, philosophical family, freedom-based partnership",
        romanticNeeds = listOf("Home freedom", "Adventurous domestic life", "Philosophical family values", "Cultural home"),
        idealPartnerTraits = listOf("Adventurous homebody", "Philosophically rooted", "Culturally open", "Freedom-loving parent"),
        relationshipChallenges = listOf("Restlessness at home", "Avoiding domestic commitment", "Nomadic conflicts"),
        dealbreakers = listOf("Domestic rigidity", "Close-minded family", "Forced roots", "No home freedom")
    )

    private fun sagittarius5thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 5,

        strengths = listOf("Adventurous creativity", "Optimistic self-expression", "Philosophical art", "Freedom-loving play", "Inspiring romance"),
        challenges = listOf("Commitment-phobic romance", "Restless creativity", "Over-optimistic gambling", "Freedom vs children conflict"),
        motivations = listOf("Creative freedom", "Adventurous romance", "Philosophical expression", "Playful exploration"),
        talents = listOf("Inspiring creativity", "Adventurous art", "Philosophical entertainment", "Freedom-based play"),
        coreTraits = listOf("Adventurous creator", "Freedom-loving romantic", "Optimistic player", "Philosophical artist"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through adventurous creativity, freedom-based romance, philosophical play",

        careerFields = listOf("Adventure entertainment", "Philosophical arts", "Freedom-based creativity", "Inspirational content", "Travel romance writing", "Adventure education"),
        businessIdeas = listOf("Adventure content creation", "Philosophical art business", "Freedom lifestyle brand", "Inspirational entertainment", "Travel romance novels", "Adventure play products"),
        workStyle = "Creative freedom, adventurous expression, philosophical approach to art",
        idealWorkEnvironment = "Creatively free, adventurous, philosophically inspiring, playful",
        leadershipStyle = "Leads through inspiring creativity and freedom-giving vision",

        loveStyle = "Adventurous romance, freedom-loving, optimistic love, philosophical connection",
        romanticNeeds = listOf("Romantic freedom", "Adventurous dates", "Philosophical connection", "Playful exploration"),
        idealPartnerTraits = listOf("Adventurous", "Freedom-loving", "Optimistic", "Philosophically romantic"),
        relationshipChallenges = listOf("Commitment fear", "Restless romance", "Need for freedom", "Over-optimism"),
        dealbreakers = listOf("Possessive romance", "Boring dates", "Shallow connection", "Pessimistic love")
    )

    private fun sagittarius6thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 6,

        strengths = listOf("Freedom-based work", "Optimistic health", "Adventurous routines", "Philosophical service", "Expansive wellness"),
        challenges = listOf("Restless routines", "Over-optimistic health", "Commitment-phobic work", "Lack of discipline"),
        motivations = listOf("Work freedom", "Adventurous health", "Philosophical service", "Expansive routines"),
        talents = listOf("Freedom-based productivity", "Optimistic wellness", "Adventurous work ethic", "Philosophical service"),
        coreTraits = listOf("Freedom-loving worker", "Optimistic about health", "Adventurous in routine", "Philosophical servant"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through freedom-based work, adventurous health, philosophical service",

        careerFields = listOf("Adventure fitness", "Travel health consulting", "Philosophical wellness", "Freedom coaching", "International service", "Outdoor health work"),
        businessIdeas = listOf("Adventure fitness programs", "Nomadic wellness coaching", "Philosophical health business", "Freedom productivity consulting", "Travel health services", "Outdoor wellness retreats"),
        workStyle = "Needs work freedom, adventurous tasks, big-picture projects, variety",
        idealWorkEnvironment = "Location-independent, adventurous, philosophical, freedom-based",
        leadershipStyle = "Leads through inspiring vision and freedom-giving service approach",

        loveStyle = "Shows love through adventure wellness, freedom support, philosophical health",
        romanticNeeds = listOf("Work-life freedom", "Adventurous health together", "Philosophical wellness", "Routine flexibility"),
        idealPartnerTraits = listOf("Health-conscious adventurer", "Freedom-supporting", "Optimistic", "Flexible routines"),
        relationshipChallenges = listOf("Restless routines", "Work commitment issues", "Health over-optimism"),
        dealbreakers = listOf("Rigid routines", "Controlling work", "Pessimistic health", "No flexibility")
    )

    private fun sagittarius7thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 7,

        strengths = listOf("Freedom-based partnerships", "Optimistic relationships", "Philosophical marriage", "Adventurous unions", "Inspiring partnerships"),
        challenges = listOf("Commitment-phobia", "Need for independence in partnership", "Restless relationships", "Blunt partner honesty"),
        motivations = listOf("Partnership freedom", "Adventurous marriage", "Philosophical union", "Expansive relationships"),
        talents = listOf("Freedom-loving partnership", "Optimistic collaboration", "Philosophical mediation", "Adventurous union building"),
        coreTraits = listOf("Freedom-needing partner", "Optimistic about relationships", "Philosophical in marriage", "Adventurous collaborator"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through freedom-based partnerships, adventurous marriage, philosophical union",

        careerFields = listOf("Adventure partnership coaching", "Freedom relationship counseling", "International business partnerships", "Philosophical mediation", "Travel couples therapy", "Cross-cultural partnerships"),
        businessIdeas = listOf("Freedom partnership coaching", "Adventure couples retreats", "Philosophical relationship consulting", "International collaboration business", "Travel romance coaching", "Cultural partnership mediation"),
        workStyle = "Needs partnership freedom, collaborative adventures, philosophical partnerships",
        idealWorkEnvironment = "Freedom-based collaborations, adventurous partnerships, international teams",
        leadershipStyle = "Co-leads through freedom-giving, inspiration, and philosophical vision",

        loveStyle = "Needs freedom in partnership, adventurous marriage, honest relationship, philosophical connection",
        romanticNeeds = listOf("Partnership freedom", "Adventurous experiences together", "Honest communication", "Philosophical connection"),
        idealPartnerTraits = listOf("Independent", "Adventurous", "Honest", "Philosophically minded", "Freedom-loving"),
        relationshipChallenges = listOf("Commitment fear", "Need for space", "Brutal honesty", "Restlessness"),
        dealbreakers = listOf("Possessiveness", "Boring partnership", "Dishonesty", "Close-mindedness")
    )

    private fun sagittarius8thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 8,

        strengths = listOf("Optimistic transformation", "Philosophical depth", "Adventurous intimacy", "Freedom through rebirth", "Expansive psychology"),
        challenges = listOf("Avoiding deep commitment", "Over-optimism about transformation", "Restless intimacy", "Blunt about taboos"),
        motivations = listOf("Transformative freedom", "Philosophical depth", "Adventurous rebirth", "Expansive psychology"),
        talents = listOf("Optimistic psychology", "Philosophical transformation", "Adventurous intimacy", "Freedom through depth"),
        coreTraits = listOf("Philosophically deep", "Optimistic transformer", "Adventurous in intimacy", "Freedom-seeking in depth"),

        energyType = EnergyType.INTENSE,
        expressionStyle = "Emotional security through philosophical transformation, adventurous depth, freedom in intimacy",

        careerFields = listOf("Philosophical psychology", "Transformational coaching", "Adventure therapy", "Freedom-based depth work", "International finance psychology", "Taboo truth-telling"),
        businessIdeas = listOf("Transformational retreats", "Philosophical depth coaching", "Adventure healing", "Freedom psychology practice", "Truth-seeking consulting", "Expansive transformation programs"),
        workStyle = "Deep yet freedom-loving, philosophical transformation work, adventurous depth",
        idealWorkEnvironment = "Transformative freedom, philosophical depth work, adventurous healing",
        leadershipStyle = "Leads through transformational vision and philosophical freedom",

        loveStyle = "Deep yet freedom-loving intimacy, philosophical connection, adventurous sexuality, honest about taboos",
        romanticNeeds = listOf("Deep freedom", "Philosophical intimacy", "Adventurous sexuality", "Honest transformation"),
        idealPartnerTraits = listOf("Deeply honest", "Philosophically intimate", "Adventurous in depth", "Transformationally free"),
        relationshipChallenges = listOf("Intimacy vs freedom conflict", "Avoiding deep commitment", "Brutal honesty about taboos"),
        dealbreakers = listOf("Possessive intimacy", "Shallow depth", "Dishonesty", "Controlling transformation")
    )

    private fun sagittarius9thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 9,

        strengths = listOf("Natural philosopher", "Adventurous exploration", "Optimistic beliefs", "Freedom-loving education", "Expansive worldview"),
        challenges = listOf("Over-generalizing beliefs", "Restless learning", "Dogmatic optimism", "Perpetual student syndrome"),
        motivations = listOf("Truth-seeking", "World exploration", "Philosophical freedom", "Expansive learning"),
        talents = listOf("Philosophical teaching", "Adventurous travel", "Optimistic education", "Freedom-based wisdom"),
        coreTraits = listOf("Natural philosopher", "Eternal student", "Adventurous explorer", "Optimistic believer"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through philosophy, travel, higher education, expansive beliefs - HOME placement!",

        careerFields = listOf("Philosophy professor", "Travel guide", "Higher education", "International teaching", "Adventure education", "Inspirational speaking"),
        businessIdeas = listOf("Philosophical coaching empire", "Adventure travel company", "Higher education platform", "Truth-seeking podcast", "International education business", "Inspirational content creation"),
        workStyle = "Needs educational freedom, travel-based work, philosophical exploration, big-picture vision",
        idealWorkEnvironment = "Internationally focused, educational freedom, travel opportunities, philosophical",
        leadershipStyle = "Leads through philosophical vision, inspirational teaching, and truth-seeking",

        loveStyle = "Philosophical soul connection, adventure partnership, educational exploration together, truth-seeking love",
        romanticNeeds = listOf("Philosophical connection", "Travel together", "Educational partnership", "Truth in relationship"),
        idealPartnerTraits = listOf("Philosophical", "Well-traveled", "Educated", "Optimistic", "Truth-seeking"),
        relationshipChallenges = listOf("Over-teaching partner", "Restless for adventure", "Dogmatic beliefs"),
        dealbreakers = listOf("Close-mindedness", "Refusal to travel", "Anti-intellectualism", "Pessimism")
    )

    private fun sagittarius10thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 10,

        strengths = listOf("Inspiring reputation", "Freedom-based career", "Philosophical authority", "Adventurous success", "Expansive leadership"),
        challenges = listOf("Career restlessness", "Authority commitment issues", "Over-optimistic professional goals", "Blunt in business"),
        motivations = listOf("Career freedom", "Inspirational reputation", "Philosophical success", "Adventurous achievement"),
        talents = listOf("Visionary leadership", "Philosophical authority", "Adventurous career building", "Inspiring reputation"),
        coreTraits = listOf("Freedom-seeking professionally", "Inspiring leader", "Philosophical authority", "Adventurous achiever"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through freedom-based career, inspiring reputation, philosophical success",

        careerFields = listOf("Motivational leadership", "Adventure business", "Philosophy teaching", "International career", "Freedom coaching", "Inspirational authority"),
        businessIdeas = listOf("Inspirational brand", "Adventure company", "Philosophical consulting empire", "Freedom coaching business", "International business", "Travel leadership brand"),
        workStyle = "Needs career freedom, big-picture leadership, adventurous professional path",
        idealWorkEnvironment = "Location-independent career, freedom-based success, international reputation",
        leadershipStyle = "Leads through inspiration, vision, freedom-giving, and philosophical authority",

        loveStyle = "Power couple adventures, career freedom partnership, inspiring professional support",
        romanticNeeds = listOf("Career freedom support", "Adventurous professional life", "Philosophical career values", "Inspiring partnership"),
        idealPartnerTraits = listOf("Career-supportive", "Freedom-loving", "Professionally adventurous", "Inspiring"),
        relationshipChallenges = listOf("Career restlessness", "Work-life freedom balance", "Professional honesty"),
        dealbreakers = listOf("Career control", "Limiting professional freedom", "Pessimistic about success", "Boring career")
    )

    private fun sagittarius11thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 11,

        strengths = listOf("Inspiring friendships", "Freedom-loving groups", "Philosophical aspirations", "Adventurous community", "Optimistic future vision"),
        challenges = listOf("Restless friendships", "Over-promising to groups", "Commitment-phobic to causes", "Blunt with friends"),
        motivations = listOf("Freedom in friendship", "Adventurous aspirations", "Philosophical community", "Expansive future"),
        talents = listOf("Inspiring groups", "Philosophical networking", "Adventurous community building", "Optimistic vision"),
        coreTraits = listOf("Adventurous friend", "Philosophically aspirational", "Freedom-loving in groups", "Optimistic networker"),

        energyType = EnergyType.DYNAMIC,
        expressionStyle = "Emotional security through adventurous friendships, philosophical groups, freedom-based aspirations",

        careerFields = listOf("Community inspiration", "Adventure group leadership", "Philosophical networking", "Freedom advocacy", "International community work", "Visionary social causes"),
        businessIdeas = listOf("Adventure community platform", "Philosophical networking groups", "Freedom advocacy organization", "Inspirational social movement", "Travel friend groups", "Visionary community business"),
        workStyle = "Collaborative adventures, philosophical teams, freedom-based networking",
        idealWorkEnvironment = "Diverse community, freedom-loving groups, adventurous teams, philosophical networks",
        leadershipStyle = "Leads groups through inspiration, freedom-giving, and philosophical vision",

        loveStyle = "Friends-to-lovers through adventure, philosophical friendship romance, freedom-based social love",
        romanticNeeds = listOf("Friendship freedom", "Adventurous social life", "Philosophical friend groups", "Shared future vision"),
        idealPartnerTraits = listOf("Great friend", "Adventurous socially", "Philosophically minded", "Freedom-loving in groups"),
        relationshipChallenges = listOf("Flaky friendships", "Friend vs partner time", "Restless social life"),
        dealbreakers = listOf("Possessive about friends", "Boring social life", "Close-minded groups", "No shared vision")
    )

    private fun sagittarius12thHouse() = PlacementAttributes(
        planetName = "Moon",
        signName = "Sagittarius",
        houseNumber = 12,

        strengths = listOf("Spiritual freedom", "Philosophical transcendence", "Optimistic healing", "Adventurous spirituality", "Expansive compassion"),
        challenges = listOf("Spiritual restlessness", "Escaping through philosophy", "Over-optimistic about healing", "Avoiding practical spirituality"),
        motivations = listOf("Spiritual exploration", "Philosophical transcendence", "Freedom through surrender", "Expansive healing"),
        talents = listOf("Philosophical spirituality", "Adventurous healing", "Optimistic compassion", "Freedom in transcendence"),
        coreTraits = listOf("Spiritually adventurous", "Philosophically transcendent", "Optimistically healing", "Freedom-seeking in spirit"),

        energyType = EnergyType.GENTLE,
        expressionStyle = "Emotional security through spiritual freedom, philosophical transcendence, adventurous healing",

        careerFields = listOf("Spiritual teaching", "Philosophical healing", "Adventure meditation", "Freedom spirituality coaching", "International retreats", "Compassionate travel work"),
        businessIdeas = listOf("Spiritual retreat center", "Philosophical healing practice", "Adventure meditation business", "Freedom spirituality coaching", "International healing retreats", "Compassionate travel services"),
        workStyle = "Behind-the-scenes freedom, spiritual exploration work, philosophical healing",
        idealWorkEnvironment = "Spiritually free, philosophically healing, adventurous transcendence work",
        leadershipStyle = "Leads through spiritual inspiration and philosophical compassion",

        loveStyle = "Spiritual adventure partnership, philosophical soul connection, freedom-based transcendent love",
        romanticNeeds = listOf("Spiritual freedom", "Philosophical connection", "Adventurous healing together", "Compassionate understanding"),
        idealPartnerTraits = listOf("Spiritually free", "Philosophically deep", "Compassionately adventurous", "Optimistically healing"),
        relationshipChallenges = listOf("Spiritual escapism", "Avoiding practical reality", "Restless transcendence"),
        dealbreakers = listOf("Spiritual rigidity", "Pessimistic healing", "Lack of compassion", "Materialistic focus")
    )
}
