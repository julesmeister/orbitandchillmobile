package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Libra Placement Attributes
 * Diplomatic, harmonious, relationship-oriented identity
 */
object SunInLibraAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> libra1stHouse()
            2 -> libra2ndHouse()
            3 -> libra3rdHouse()
            4 -> libra4thHouse()
            5 -> libra5thHouse()
            6 -> libra6thHouse()
            7 -> libra7thHouse()
            8 -> libra8thHouse()
            9 -> libra9thHouse()
            10 -> libra10thHouse()
            11 -> libra11thHouse()
            12 -> libra12thHouse()
            else -> null
        }
    }

    private fun libra1stHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 1,

        strengths = listOf("Charm", "Diplomacy", "Fairness", "Social grace", "Aesthetic sense"),
        challenges = listOf("Indecision", "People-pleasing", "Conflict avoidance", "Identity through others"),
        motivations = listOf("Harmony", "Balance", "Beauty", "Partnership", "Justice"),
        talents = listOf("Mediation", "Social skills", "Aesthetic judgment", "Creating harmony"),
        coreTraits = listOf("Charming", "Diplomatic", "Fair-minded", "Relationship-oriented", "Refined"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Graceful, charming, and socially aware presentation",

        careerFields = listOf(
            "Law", "Diplomacy", "Fashion", "Interior design", "Art",
            "Public relations", "Counseling", "Mediation", "Beauty industry"
        ),
        businessIdeas = listOf(
            "Interior design studio",
            "Fashion consulting business",
            "Mediation services",
            "Wedding planning company",
            "Art gallery",
            "Beauty salon",
            "Relationship coaching",
            "Aesthetic consulting firm"
        ),
        workStyle = "Collaborative, diplomatic, seeks balance and harmony in work relationships",
        idealWorkEnvironment = "Beautiful, harmonious, collaborative, with partnership opportunities",
        leadershipStyle = "Democratic and consultative, leads through diplomacy and consensus",

        loveStyle = "Romantic, partnership-focused, seeks ideal relationship",
        romanticNeeds = listOf("Romance", "Harmony", "Equality", "Beauty", "Mental connection"),
        idealPartnerTraits = listOf("Charming", "Intelligent", "Fair", "Refined", "Romantic"),
        relationshipChallenges = listOf("Losing self in partnership", "Avoiding conflict", "Indecision", "Idealization"),
        dealbreakers = listOf("Rudeness", "Ugliness", "Unfairness", "Lack of romance", "Crassness"),

        moneyApproach = "Earns through beauty, relationships, diplomacy, and aesthetic services",
        incomeStreams = listOf(
            "Design work", "Consulting", "Art sales", "Beauty services",
            "Relationship coaching", "Mediation fees", "Fashion work"
        ),
        spendingTendencies = "Spends on beauty, art, fashion, relationships, and aesthetics",
        wealthBuildingTips = listOf(
            "Monetize aesthetic talents",
            "Build relationship-based business",
            "Invest in beauty and art",
            "Create partnership ventures"
        ),

        learningStyle = "Learns through discussion, debate, and balanced perspectives",
        educationApproach = "Prefers collaborative learning, debates, and aesthetic subjects",
        skillDevelopment = listOf("Diplomacy", "Aesthetic judgment", "Social skills", "Negotiation"),
        mentalStrengths = listOf("Balanced thinking", "Seeing both sides", "Strategic relating", "Aesthetic intelligence"),

        healthFocus = listOf("Kidneys", "Lower back", "Adrenal glands", "Skin"),
        wellnessActivities = listOf(
            "Partner yoga", "Dance", "Pilates", "Aesthetic sports",
            "Tennis", "Couples activities", "Balanced exercise"
        ),
        stressManagement = "Socializing, beauty activities, harmonious environments, partnership",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder", "Skin"),

        hobbySuggestions = listOf(
            "Art appreciation", "Fashion", "Dancing", "Social events",
            "Decorating", "Music", "Partner activities", "Cultural events"
        ),
        creativeOutlets = listOf("Visual arts", "Fashion design", "Interior decorating", "Music"),
        leisureActivities = listOf("Socializing", "Art galleries", "Beautiful spaces", "Romantic dates"),

        lifeThemes = listOf("Harmony", "Partnership", "Beauty", "Balance", "Justice"),
        soulPurpose = "To create beauty, harmony, and fair relationships",
        karmaLessons = listOf("Independence", "Decision-making", "Healthy conflict", "Self-identity"),
        spiritualGifts = listOf("Harmony creation", "Aesthetic vision", "Diplomatic wisdom"),

        homeStyle = "Beautiful, balanced, harmonious, aesthetically pleasing, romantic",
        familyRole = "The peacemaker, relationship mediator, beauty creator",
        domesticNeeds = listOf("Beauty", "Harmony", "Partnership space", "Aesthetic order"),

        socialStyle = "Charming, diplomatic, socially graceful, popular",
        communicationStrengths = listOf("Diplomacy", "Charm", "Tact", "Balanced perspective"),
        networkingApproach = "Graceful connections, diplomatic introductions, harmonious networking",
        friendshipStyle = "Friendly to all, seeks balance in friendships, loyal and fair"
    )

    private fun libra2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 2,

        strengths = listOf("Aesthetic values", "Fair financial dealings", "Partnership resources", "Beauty monetization"),
        challenges = listOf("Overspending on beauty", "Financial indecision", "Relying on partner's money"),
        motivations = listOf("Beautiful possessions", "Fair exchange", "Shared resources", "Aesthetic value"),
        talents = listOf("Aesthetic judgment", "Fair trading", "Partnership finance", "Value balance"),
        coreTraits = listOf("Values beauty", "Fair with money", "Partnership-oriented finances", "Aesthetic investor"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through beautiful possessions and fair financial partnerships",

        careerFields = listOf(
            "Fashion retail", "Art dealing", "Interior design sales", "Jewelry",
            "Beauty products", "Aesthetic consulting", "Partnership finance", "Fair trade"
        ),
        businessIdeas = listOf(
            "Boutique retail store",
            "Art dealership",
            "Luxury goods business",
            "Beauty product line",
            "Fashion accessories brand",
            "Interior design products",
            "Partnership investment firm",
            "Aesthetic consulting"
        ),
        workStyle = "Values beautiful work environments, fair compensation, partnership opportunities",
        idealWorkEnvironment = "Aesthetically pleasing, fair pay, collaborative financial decisions",
        leadershipStyle = "Leads through fair resource distribution and aesthetic values",

        loveStyle = "Values shared resources, generous with partners, aesthetic romance",
        romanticNeeds = listOf("Financial fairness", "Shared values", "Beautiful gifts", "Equal partnership"),
        idealPartnerTraits = listOf("Financially fair", "Aesthetically aware", "Generous", "Balanced"),
        relationshipChallenges = listOf("Money conflicts", "Overspending on partner", "Financial dependency"),
        dealbreakers = listOf("Financial unfairness", "Cheapness", "No aesthetic sense", "Greed"),

        moneyApproach = "Earns through beauty, partnerships, aesthetic services, fair dealings",
        incomeStreams = listOf(
            "Beauty industry", "Art sales", "Design work", "Fashion",
            "Partnership ventures", "Aesthetic consulting", "Luxury goods"
        ),
        spendingTendencies = "Spends liberally on beauty, art, fashion, and relationships",
        wealthBuildingTips = listOf(
            "Monetize aesthetic sense",
            "Create partnership investments",
            "Build beauty-based business",
            "Invest in art and aesthetics"
        ),

        learningStyle = "Learns about value through aesthetics and partnerships",
        educationApproach = "Fashion education, art valuation, design courses, partnership finance",
        skillDevelopment = listOf("Aesthetic judgment", "Fair negotiation", "Value assessment", "Partnership finance"),
        mentalStrengths = listOf("Value balance", "Aesthetic intelligence", "Fair assessment"),

        healthFocus = listOf("Throat", "Neck", "Thyroid", "Sugar balance"),
        wellnessActivities = listOf(
            "Partner fitness", "Dance", "Aesthetic exercise", "Balanced nutrition",
            "Beauty treatments", "Harmonious movement"
        ),
        stressManagement = "Shopping therapy, beauty treatments, aesthetic experiences, partnership",
        bodyAreas = listOf("Throat", "Neck", "Jaw", "Thyroid"),

        hobbySuggestions = listOf(
            "Art collecting", "Fashion shopping", "Interior decorating", "Jewelry making",
            "Beauty treatments", "Aesthetic hobbies", "Partnership investing"
        ),
        creativeOutlets = listOf("Fashion design", "Jewelry creation", "Art collecting", "Beauty expression"),
        leisureActivities = listOf("Shopping", "Art galleries", "Beauty spas", "Aesthetic experiences"),

        lifeThemes = listOf("Aesthetic value", "Fair exchange", "Partnership resources", "Beauty wealth"),
        soulPurpose = "To create beauty and value through fair partnerships",
        karmaLessons = listOf("Financial independence", "Self-worth beyond beauty", "Budgeting", "Detachment"),
        spiritualGifts = listOf("Aesthetic abundance", "Fair exchange", "Partnership prosperity"),

        homeStyle = "Beautiful possessions, quality items, aesthetically balanced, harmonious",
        familyRole = "The aesthetic provider, fair resource manager, beauty creator",
        domesticNeeds = listOf("Beautiful things", "Harmony", "Quality", "Balanced resources"),

        socialStyle = "Shares generously, values aesthetic friends, fair exchanges",
        communicationStrengths = listOf("Value articulation", "Fair negotiation", "Aesthetic expression"),
        networkingApproach = "Beautiful events, aesthetic circles, partnership networks",
        friendshipStyle = "Generous friends, values aesthetic connections, fair sharing"
    )

    private fun libra3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 3,

        strengths = listOf("Diplomatic communication", "Balanced thinking", "Charming speech", "Fair debate"),
        challenges = listOf("Indecisive speaking", "Avoiding difficult topics", "Over-politeness", "Mental indecision"),
        motivations = listOf("Harmonious communication", "Fair discussion", "Balanced ideas", "Charming expression"),
        talents = listOf("Mediation", "Diplomatic speech", "Balanced writing", "Charming communication"),
        coreTraits = listOf("Diplomatic speaker", "Balanced thinker", "Charming communicator", "Fair-minded"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through diplomatic communication and balanced ideas",

        careerFields = listOf(
            "Mediation", "Public relations", "Journalism", "Teaching", "Counseling",
            "Customer service", "Diplomacy", "Communications", "Writing"
        ),
        businessIdeas = listOf(
            "Mediation service",
            "PR consulting firm",
            "Diplomatic training",
            "Communication coaching",
            "Relationship counseling",
            "Charm school",
            "Balanced journalism platform",
            "Conflict resolution consulting"
        ),
        workStyle = "Communicates diplomatically, seeks balanced perspectives, charming colleague",
        idealWorkEnvironment = "Harmonious communication, collaborative discussions, beautiful office",
        leadershipStyle = "Leads through diplomatic communication and fair dialogue",

        loveStyle = "Communicates romantically, seeks mental harmony, charming words",
        romanticNeeds = listOf("Good conversation", "Mental harmony", "Romantic words", "Fair communication"),
        idealPartnerTraits = listOf("Well-spoken", "Intelligent", "Diplomatic", "Charming", "Fair"),
        relationshipChallenges = listOf("Avoiding tough conversations", "Indecisive communication", "Over-politeness"),
        dealbreakers = listOf("Rudeness", "Poor communication", "Unfair arguments", "Harshness"),

        moneyApproach = "Earns through communication, mediation, PR, diplomatic services",
        incomeStreams = listOf(
            "Mediation fees", "PR consulting", "Writing", "Teaching",
            "Counseling", "Communication coaching", "Diplomatic work"
        ),
        spendingTendencies = "Spends on books, courses, beautiful communication tools, social activities",
        wealthBuildingTips = listOf(
            "Monetize diplomatic skills",
            "Build communication business",
            "Create mediation practice",
            "Leverage charm professionally"
        ),

        learningStyle = "Learns through balanced discussion, debate, and collaborative thinking",
        educationApproach = "Communication studies, mediation training, diplomatic education",
        skillDevelopment = listOf("Diplomatic speech", "Mediation", "Balanced writing", "Charm"),
        mentalStrengths = listOf("Balanced thinking", "Fair analysis", "Diplomatic intelligence"),

        healthFocus = listOf("Shoulders", "Arms", "Hands", "Nervous system balance"),
        wellnessActivities = listOf(
            "Partner activities", "Dance", "Tai chi", "Balanced movement",
            "Social exercise", "Harmonious practices"
        ),
        stressManagement = "Talking it out, balanced perspectives, harmonious communication, socializing",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Debate clubs", "Book clubs", "Writing", "Social media",
            "Public speaking", "Mediation practice", "Communication hobbies"
        ),
        creativeOutlets = listOf("Diplomatic writing", "Balanced journalism", "Charming content", "Mediation art"),
        leisureActivities = listOf("Conversations", "Social gatherings", "Reading", "Cultural discussions"),

        lifeThemes = listOf("Diplomatic communication", "Balanced thinking", "Harmonious expression", "Fair dialogue"),
        soulPurpose = "To communicate diplomatically and create mental harmony",
        karmaLessons = listOf("Direct communication", "Decision-making", "Healthy debate", "Honest expression"),
        spiritualGifts = listOf("Diplomatic wisdom", "Balanced perspective", "Harmonious communication"),

        homeStyle = "Beautiful communication spaces, library, harmonious environment",
        familyRole = "The mediator, diplomatic communicator, family peacemaker",
        domesticNeeds = listOf("Beautiful study space", "Communication tools", "Harmonious environment"),

        socialStyle = "Charming speaker, diplomatic in groups, harmonious communication",
        communicationStrengths = listOf("Diplomacy", "Charm", "Balance", "Tact"),
        networkingApproach = "Charming introductions, diplomatic connections, harmonious networking",
        friendshipStyle = "Communicates diplomatically, values intelligent friends, charming conversations"
    )

    private fun libra4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 4,

        strengths = listOf("Harmonious home", "Family diplomacy", "Beautiful sanctuary", "Balanced roots"),
        challenges = listOf("Avoiding family conflict", "Indecision about home", "Peace at any cost", "Dependent on partner for home"),
        motivations = listOf("Beautiful home", "Family harmony", "Balanced foundation", "Peaceful sanctuary"),
        talents = listOf("Home beautification", "Family mediation", "Creating harmony", "Balanced foundation"),
        coreTraits = listOf("Harmonious at core", "Family diplomat", "Beauty-loving roots", "Peace-seeking foundation"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through harmonious home and beautiful family life",

        careerFields = listOf(
            "Interior design", "Home staging", "Family counseling", "Real estate",
            "Home decor", "Family mediation", "Hospitality", "Event planning"
        ),
        businessIdeas = listOf(
            "Interior design business",
            "Home staging company",
            "Family mediation service",
            "Home decor boutique",
            "Beautiful event venue",
            "Family counseling practice",
            "Home harmony consulting",
            "Aesthetic real estate"
        ),
        workStyle = "May work from beautiful home, creates harmonious work environment",
        idealWorkEnvironment = "Beautiful home office, harmonious family business, aesthetic workplace",
        leadershipStyle = "Diplomatic family leadership, creates home harmony",

        loveStyle = "Seeks partner for family building, values harmonious home life",
        romanticNeeds = listOf("Beautiful home together", "Family harmony", "Balanced partnership", "Peaceful foundation"),
        idealPartnerTraits = listOf("Family-oriented", "Harmonious", "Aesthetically aware", "Peaceful", "Diplomatic"),
        relationshipChallenges = listOf("Avoiding home conflicts", "Indecision about family", "Dependency on partner"),
        dealbreakers = listOf("Ugly home", "Family conflict", "Imbalance", "Discord"),

        moneyApproach = "Invests in beautiful home, family harmony, real estate aesthetics",
        incomeStreams = listOf(
            "Interior design", "Home staging", "Real estate", "Family counseling",
            "Home business", "Aesthetic consulting", "Event hosting"
        ),
        spendingTendencies = "Spends heavily on home beauty, family harmony, aesthetic improvements",
        wealthBuildingTips = listOf(
            "Invest in beautiful real estate",
            "Build home-based aesthetic business",
            "Create family harmony ventures",
            "Monetize home beautification skills"
        ),

        learningStyle = "Learns about family harmony, home aesthetics, balanced roots",
        educationApproach = "Interior design courses, family counseling, home harmony education",
        skillDevelopment = listOf("Home aesthetics", "Family diplomacy", "Interior design", "Harmony creation"),
        mentalStrengths = listOf("Balanced foundation", "Family intelligence", "Home harmony planning"),

        healthFocus = listOf("Stomach", "Chest", "Emotional balance", "Digestive harmony"),
        wellnessActivities = listOf(
            "Home yoga", "Family activities", "Balanced cooking", "Home spa",
            "Harmonious movement", "Family wellness"
        ),
        stressManagement = "Beautiful home retreat, family harmony, aesthetic sanctuary, balanced rest",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system"),

        hobbySuggestions = listOf(
            "Interior decorating", "Home beautification", "Family activities", "Hosting",
            "Gardening", "Home harmony projects", "Aesthetic home hobbies"
        ),
        creativeOutlets = listOf("Home design", "Family art", "Harmonious spaces", "Aesthetic expression"),
        leisureActivities = listOf("Home entertaining", "Family gatherings", "Beautiful home time", "Peaceful sanctuary"),

        lifeThemes = listOf("Home harmony", "Family beauty", "Balanced foundation", "Peaceful roots"),
        soulPurpose = "To create beautiful, harmonious home and family life",
        karmaLessons = listOf("Healthy family conflict", "Home independence", "Authentic emotions", "Boundaries"),
        spiritualGifts = listOf("Home harmony creation", "Family diplomacy", "Aesthetic sanctuary building"),

        homeStyle = "Beautiful, balanced, harmonious, aesthetically perfect, peaceful",
        familyRole = "The harmonizer, beauty creator, family diplomat, peacemaker",
        domesticNeeds = listOf("Beauty", "Harmony", "Balance", "Aesthetic perfection"),

        socialStyle = "Entertains beautifully, creates harmonious family social life",
        communicationStrengths = listOf("Family diplomacy", "Home harmony", "Peaceful communication"),
        networkingApproach = "Home entertaining, family connections, harmonious circles",
        friendshipStyle = "Friends are family, harmonious home gatherings, aesthetic hosting"
    )

    private fun libra5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 5,

        strengths = listOf("Romantic charm", "Artistic talent", "Social creativity", "Playful diplomacy"),
        challenges = listOf("Indecisive in love", "Romance addiction", "Creative indecision", "Pleasing in romance"),
        motivations = listOf("Romantic beauty", "Creative harmony", "Playful partnerships", "Artistic expression"),
        talents = listOf("Romantic arts", "Social creativity", "Charming performance", "Aesthetic play"),
        coreTraits = listOf("Romantic", "Artistically charming", "Playfully diplomatic", "Creatively balanced"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through romance, art, and charming self-expression",

        careerFields = listOf(
            "Performing arts", "Fashion", "Romance writing", "Entertainment",
            "Art", "Music", "Dance", "Creative partnerships", "Wedding industry"
        ),
        businessIdeas = listOf(
            "Wedding planning business",
            "Romance coaching",
            "Art studio",
            "Fashion line",
            "Entertainment company",
            "Creative partnerships",
            "Romantic event planning",
            "Aesthetic performance venue"
        ),
        workStyle = "Creative, collaborative, seeks beautiful work, partnership-oriented projects",
        idealWorkEnvironment = "Beautiful, creative, collaborative, romantic, artistic",
        leadershipStyle = "Leads creative teams diplomatically, inspires through beauty",

        loveStyle = "Highly romantic, idealistic, seeks perfect partner, charming courtship",
        romanticNeeds = listOf("Romance", "Beauty", "Harmony", "Equality", "Charm"),
        idealPartnerTraits = listOf("Romantic", "Charming", "Artistic", "Beautiful", "Balanced"),
        relationshipChallenges = listOf("Romance idealization", "Indecision in love", "Multiple crushes", "Avoiding conflict"),
        dealbreakers = listOf("No romance", "Ugliness", "Rudeness", "Imbalance", "Conflict"),

        moneyApproach = "Earns through creativity, romance industry, arts, beauty, entertainment",
        incomeStreams = listOf(
            "Art sales", "Performance fees", "Wedding services", "Creative work",
            "Romance coaching", "Entertainment", "Fashion design"
        ),
        spendingTendencies = "Spends on romance, dates, art, entertainment, beauty, creative pursuits",
        wealthBuildingTips = listOf(
            "Monetize romantic creativity",
            "Build beauty-based business",
            "Create art income streams",
            "Leverage charm professionally"
        ),

        learningStyle = "Creative learning, playful education, artistic development, romantic study",
        educationApproach = "Arts education, creative training, romantic literature, aesthetic learning",
        skillDevelopment = listOf("Artistic skills", "Romantic intelligence", "Creative charm", "Aesthetic expression"),
        mentalStrengths = listOf("Creative balance", "Romantic thinking", "Artistic intelligence"),

        healthFocus = listOf("Heart", "Back", "Spine", "Romantic stress"),
        wellnessActivities = listOf(
            "Partner dance", "Romantic walks", "Beautiful exercise", "Couples yoga",
            "Aesthetic sports", "Creative movement", "Harmonious fitness"
        ),
        stressManagement = "Romance, creativity, art, beauty, playful partnerships, entertainment",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Dating", "Art creation", "Dance", "Music", "Fashion", "Theater",
            "Romantic hobbies", "Creative partnerships", "Beautiful entertainment"
        ),
        creativeOutlets = listOf("Visual arts", "Music", "Dance", "Fashion design", "Romantic writing"),
        leisureActivities = listOf("Dating", "Art events", "Entertainment", "Creative play", "Romantic activities"),

        lifeThemes = listOf("Romance", "Creative beauty", "Playful harmony", "Artistic expression", "Charming joy"),
        soulPurpose = "To express romantic creativity and inspire through beauty and charm",
        karmaLessons = listOf("Love commitment", "Creative decisions", "Authentic romance", "Independent joy"),
        spiritualGifts = listOf("Romantic heart", "Creative harmony", "Charming spirit"),

        homeStyle = "Beautiful creative spaces, romantic ambiance, artistic decor",
        familyRole = "The romantic, creative one, charming family member, aesthetic leader",
        domesticNeeds = listOf("Creative space", "Romantic environment", "Beautiful surroundings"),

        socialStyle = "Charming, romantic, creatively social, playfully diplomatic",
        communicationStrengths = listOf("Romantic expression", "Creative charm", "Playful diplomacy"),
        networkingApproach = "Creative events, romantic circles, artistic communities, charming connections",
        friendshipStyle = "Creatively playful friends, romantic confidants, aesthetic companions"
    )

    private fun libra6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 6,

        strengths = listOf("Harmonious work relationships", "Balanced health", "Diplomatic service", "Beautiful work environment"),
        challenges = listOf("Work indecision", "People-pleasing at work", "Health imbalance", "Avoiding work conflict"),
        motivations = listOf("Work harmony", "Balanced health", "Beautiful workspace", "Fair service"),
        talents = listOf("Team mediation", "Work diplomacy", "Health balance", "Service charm"),
        coreTraits = listOf("Harmonious worker", "Balanced health-seeker", "Diplomatic server", "Work relationship-focused"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through harmonious work and balanced health",

        careerFields = listOf(
            "HR", "Customer service", "Healthcare", "Wellness", "Hospitality",
            "Team mediation", "Office management", "Health consulting", "Beauty services"
        ),
        businessIdeas = listOf(
            "HR consulting",
            "Wellness coaching",
            "Beauty spa",
            "Health balance services",
            "Team mediation business",
            "Harmonious workplace consulting",
            "Customer service training",
            "Work-life balance coaching"
        ),
        workStyle = "Seeks work harmony, diplomatic with colleagues, balanced approach",
        idealWorkEnvironment = "Beautiful, harmonious, collaborative, balanced, fair treatment",
        leadershipStyle = "Leads through diplomacy, creates harmonious teams, fair management",

        loveStyle = "May meet partners through work, values work-life balance in relationships",
        romanticNeeds = listOf("Work understanding", "Health compatibility", "Balance", "Harmony"),
        idealPartnerTraits = listOf("Hardworking but balanced", "Health-conscious", "Harmonious", "Fair"),
        relationshipChallenges = listOf("Work-relationship conflicts", "Imbalance", "Pleasing boss/partner"),
        dealbreakers = listOf("Work-life imbalance", "Unhealthy habits", "Workplace unfairness"),

        moneyApproach = "Earns through service, health work, beauty services, diplomatic roles",
        incomeStreams = listOf(
            "Service work", "Healthcare", "Beauty services", "HR consulting",
            "Team mediation", "Wellness coaching", "Hospitality"
        ),
        spendingTendencies = "Spends on health, beauty, work aesthetics, balanced lifestyle",
        wealthBuildingTips = listOf(
            "Build service business with beauty focus",
            "Create wellness income streams",
            "Monetize diplomatic work skills",
            "Balance work and income"
        ),

        learningStyle = "Learns through balanced practice, harmonious training, collaborative work",
        educationApproach = "Health certifications, service training, wellness education, beauty courses",
        skillDevelopment = listOf("Work diplomacy", "Health balance", "Service charm", "Team harmony"),
        mentalStrengths = listOf("Balanced thinking", "Work intelligence", "Health wisdom"),

        healthFocus = listOf("Kidneys", "Lower back", "Balance", "Adrenals", "Sugar regulation"),
        wellnessActivities = listOf(
            "Balanced exercise", "Partner fitness", "Yoga", "Dance", "Pilates",
            "Beauty treatments", "Harmonious wellness", "Social fitness"
        ),
        stressManagement = "Work harmony, balanced routine, beauty treatments, social support",
        bodyAreas = listOf("Intestines", "Digestive system", "Kidneys", "Lower back"),

        hobbySuggestions = listOf(
            "Health optimization", "Beauty treatments", "Work hobbies", "Balanced activities",
            "Service volunteering", "Team sports", "Harmonious hobbies"
        ),
        creativeOutlets = listOf("Work beautification", "Health content", "Service art", "Wellness expression"),
        leisureActivities = listOf("Spa days", "Balanced relaxation", "Health activities", "Beauty time"),

        lifeThemes = listOf("Work harmony", "Health balance", "Beautiful service", "Diplomatic work"),
        soulPurpose = "To create harmonious work environments and balanced health",
        karmaLessons = listOf("Work boundaries", "Health priority", "Authentic service", "Work independence"),
        spiritualGifts = listOf("Healing harmony", "Work diplomacy", "Balance wisdom"),

        homeStyle = "Clean but beautiful, organized aesthetically, health-conscious, harmonious",
        familyRole = "The work balancer, health leader, service provider, harmony creator",
        domesticNeeds = listOf("Home office beauty", "Health space", "Balanced environment"),

        socialStyle = "Work friends, health communities, harmonious service circles",
        communicationStrengths = listOf("Work diplomacy", "Health discussion", "Service charm"),
        networkingApproach = "Professional harmony, work relationships, health circles, balanced networking",
        friendshipStyle = "Work friends, health buddies, balanced connections, harmonious colleagues"
    )

    private fun libra7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 7,

        strengths = listOf("Partnership mastery", "Relationship charm", "Diplomatic connections", "Harmonious bonding", "Natural at relationships"),
        challenges = listOf("Identity through partner", "Codependency", "Can't be alone", "Over-compromise"),
        motivations = listOf("Perfect partnership", "Relationship harmony", "Marriage", "Balance in love"),
        talents = listOf("Partnership creation", "Relationship diplomacy", "Harmonious bonding", "Charm"),
        coreTraits = listOf("Partnership-focused", "Relationship natural", "Charming connector", "Harmony-seeking"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through partnerships and harmonious relationships (Libra's domicile)",

        careerFields = listOf(
            "Marriage counseling", "Partnership consulting", "Law", "Mediation",
            "Public relations", "Diplomacy", "Relationship coaching", "Matchmaking"
        ),
        businessIdeas = listOf(
            "Marriage counseling practice",
            "Matchmaking service",
            "Partnership consulting",
            "Wedding planning empire",
            "Relationship coaching business",
            "Couples retreat center",
            "Diplomatic consulting",
            "Partnership mediation firm"
        ),
        workStyle = "Thrives in partnerships, collaborative, diplomatic in business relationships",
        idealWorkEnvironment = "Partnership-based, collaborative, harmonious, beautiful offices",
        leadershipStyle = "Leads through partnerships, diplomatic alliances, collaborative leadership",

        loveStyle = "Relationship expert, seeks ideal partnership, romantic and committed",
        romanticNeeds = listOf("Partnership", "Harmony", "Balance", "Romance", "Equality", "Beauty"),
        idealPartnerTraits = listOf("Charming", "Balanced", "Fair", "Romantic", "Diplomatic", "Beautiful"),
        relationshipChallenges = listOf("Losing self in partner", "Codependency", "Over-compromise", "Avoiding being single"),
        dealbreakers = listOf("Unfairness", "Disharmony", "Rudeness", "No commitment", "Imbalance"),

        moneyApproach = "Earns through partnerships, relationships, diplomacy, counseling, mediation",
        incomeStreams = listOf(
            "Partnership profits", "Relationship coaching", "Mediation fees", "Counseling",
            "Wedding services", "Diplomatic work", "Matchmaking fees"
        ),
        spendingTendencies = "Spends on partner, relationships, beauty, romance, shared experiences",
        wealthBuildingTips = listOf(
            "Create relationship-based business",
            "Build partnership ventures",
            "Monetize relationship expertise",
            "Leverage diplomatic skills"
        ),

        learningStyle = "Learns through partnerships, relationships, balanced perspectives",
        educationApproach = "Relationship education, partnership training, counseling degrees, mediation courses",
        skillDevelopment = listOf("Partnership mastery", "Relationship intelligence", "Diplomatic expertise", "Harmony creation"),
        mentalStrengths = listOf("Partnership thinking", "Relationship wisdom", "Balanced perspective"),

        healthFocus = listOf("Kidneys", "Lower back", "Partnership stress", "Adrenals", "Balance"),
        wellnessActivities = listOf(
            "Partner workouts", "Couples yoga", "Dance with partner", "Shared fitness",
            "Beautiful exercise", "Balanced activities", "Relationship wellness"
        ),
        stressManagement = "Partner time, relationship harmony, diplomatic resolution, balanced connection",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder", "Skin"),

        hobbySuggestions = listOf(
            "Partner activities", "Relationship hobbies", "Couples events", "Social partnerships",
            "Romantic adventures", "Diplomatic games", "Shared interests"
        ),
        creativeOutlets = listOf("Partnership projects", "Relationship art", "Collaborative creation", "Romantic expression"),
        leisureActivities = listOf("Dating", "Partner time", "Relationship building", "Social coupling", "Romantic activities"),

        lifeThemes = listOf("Partnership mastery", "Relationship harmony", "Diplomatic bonding", "Love balance", "Commitment"),
        soulPurpose = "To master harmonious partnerships and model balanced relationships",
        karmaLessons = listOf("Independence", "Self-identity", "Healthy alone time", "Boundaries", "Self-love"),
        spiritualGifts = listOf("Partnership wisdom", "Relationship harmony", "Diplomatic heart"),

        homeStyle = "Partner-focused, beautiful shared spaces, romantic, harmoniously decorated",
        familyRole = "The partner, relationship model, harmony creator, couple-focused",
        domesticNeeds = listOf("Partner space", "Romantic environment", "Beautiful shared home", "Balance"),

        socialStyle = "Always partnered socially, brings partner everywhere, couples-focused",
        communicationStrengths = listOf("Relationship diplomacy", "Partnership clarity", "Harmonious dialogue"),
        networkingApproach = "Through partnerships, couple connections, diplomatic relationships, harmonious bonding",
        friendshipStyle = "Couple friends, relationship-focused, harmonious connections, partner-inclusive"
    )

    private fun libra8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 8,

        strengths = listOf("Fair shared resources", "Diplomatic transformation", "Balanced intimacy", "Partnership depth"),
        challenges = listOf("Avoiding deep conflict", "Financial dependency on partner", "Superficial intimacy", "Power imbalance"),
        motivations = listOf("Shared resources", "Deep partnership", "Transformation harmony", "Fair power"),
        talents = listOf("Resource mediation", "Intimate diplomacy", "Transformation balance", "Fair crisis management"),
        coreTraits = listOf("Diplomatically deep", "Partnership resources", "Balanced transformation", "Intimately fair"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through deep partnerships and shared resources",

        careerFields = listOf(
            "Estate planning", "Partnership finance", "Couples therapy", "Mediation",
            "Tax law", "Shared resource management", "Intimacy coaching", "Crisis counseling"
        ),
        businessIdeas = listOf(
            "Couples financial planning",
            "Estate mediation service",
            "Intimacy coaching",
            "Partnership resource consulting",
            "Fair divorce mediation",
            "Shared investment firm",
            "Crisis relationship counseling",
            "Transformation partnerships"
        ),
        workStyle = "Works with shared resources, partnership investments, diplomatic crisis management",
        idealWorkEnvironment = "Partnership finance, shared resources, deep collaborations, fair power",
        leadershipStyle = "Leads through resource fairness, diplomatic transformation, balanced power",

        loveStyle = "Deep but balanced intimacy, shares resources fairly, transformative partnerships",
        romanticNeeds = listOf("Deep connection", "Resource fairness", "Intimate balance", "Shared power"),
        idealPartnerTraits = listOf("Financially fair", "Intimately balanced", "Deep but diplomatic", "Resource-sharing"),
        relationshipChallenges = listOf("Financial dependency", "Avoiding deep issues", "Power imbalance", "Superficial depth"),
        dealbreakers = listOf("Financial unfairness", "Resource greed", "Power abuse", "Intimacy imbalance"),

        moneyApproach = "Shared resources, partnership investments, fair estate planning, diplomatic finance",
        incomeStreams = listOf(
            "Partnership investments", "Estate planning", "Mediation fees", "Couples counseling",
            "Shared ventures", "Fair tax services", "Crisis consulting"
        ),
        spendingTendencies = "Spends on shared investments, partner resources, transformation, intimacy enhancement",
        wealthBuildingTips = listOf(
            "Create fair partnership investments",
            "Build shared resource ventures",
            "Master estate planning",
            "Develop crisis mediation income"
        ),

        learningStyle = "Deep partnership learning, transformation through relationships, shared knowledge",
        educationApproach = "Psychology, estate planning, intimacy coaching, partnership finance, crisis mediation",
        skillDevelopment = listOf("Deep diplomacy", "Resource fairness", "Intimacy intelligence", "Transformation balance"),
        mentalStrengths = listOf("Deep balance", "Crisis diplomacy", "Partnership depth"),

        healthFocus = listOf("Reproductive health", "Elimination balance", "Intimate wellness", "Deep health"),
        wellnessActivities = listOf(
            "Couples intimacy practices", "Partner transformation", "Deep yoga", "Balanced healing",
            "Shared wellness", "Intimate fitness", "Crisis recovery"
        ),
        stressManagement = "Deep partnership connection, fair resource management, diplomatic crisis resolution",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder"),

        hobbySuggestions = listOf(
            "Partnership investing", "Deep relationship work", "Transformation study", "Crisis meditation",
            "Intimacy development", "Shared resource planning", "Fair power dynamics"
        ),
        creativeOutlets = listOf("Deep art", "Transformation expression", "Partnership projects", "Intimate creativity"),
        leisureActivities = listOf("Deep partner time", "Shared intimacy", "Transformation retreats", "Crisis bonding"),

        lifeThemes = listOf("Shared resources", "Deep partnership", "Transformation balance", "Intimate fairness", "Crisis harmony"),
        soulPurpose = "To create fair shared resources and balanced deep partnerships",
        karmaLessons = listOf("Financial independence", "Deep authenticity", "Healthy power", "True intimacy"),
        spiritualGifts = listOf("Deep diplomacy", "Transformation balance", "Intimate wisdom"),

        homeStyle = "Shared beautifully, partner resources balanced, intimate privacy, transformative",
        familyRole = "The resource mediator, intimacy balancer, crisis diplomat, fair power holder",
        domesticNeeds = listOf("Shared space", "Intimate privacy", "Resource balance", "Fair control"),

        socialStyle = "Deep but balanced connections, intimate diplomacy, fair power circles",
        communicationStrengths = listOf("Deep diplomacy", "Intimate fairness", "Crisis balance"),
        networkingApproach = "Deep partnerships, shared resource circles, transformation networks, intimate connections",
        friendshipStyle = "Deep balanced bonds, shared resources with friends, transformative relationships"
    )

    private fun libra9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 9,

        strengths = listOf("Diplomatic philosophy", "Balanced beliefs", "Fair-minded education", "Harmonious travel"),
        challenges = listOf("Philosophical indecision", "Avoiding belief conflicts", "Over-compromising values", "Superficial learning"),
        motivations = listOf("Balanced wisdom", "Fair philosophy", "Harmonious expansion", "Beautiful travel"),
        talents = listOf("Diplomatic teaching", "Balanced perspectives", "Fair philosophy", "Harmonious learning"),
        coreTraits = listOf("Philosophically balanced", "Diplomatically wise", "Fair believer", "Harmonious student"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through balanced philosophy and diplomatic wisdom",

        careerFields = listOf(
            "Law", "Diplomatic service", "International relations", "Teaching",
            "Publishing", "Philosophy", "Cultural mediation", "Travel industry"
        ),
        businessIdeas = listOf(
            "International law firm",
            "Diplomatic consulting",
            "Cultural mediation service",
            "Beautiful travel agency",
            "Philosophy education platform",
            "International partnership consulting",
            "Fair trade business",
            "Cultural harmony programs"
        ),
        workStyle = "Diplomatic education, balanced teaching, harmonious international work",
        idealWorkEnvironment = "International, cultured, balanced perspectives, beautiful locations, diplomatic",
        leadershipStyle = "Teaches through diplomacy, leads with balanced philosophy, harmonious education",

        loveStyle = "Seeks partner with compatible beliefs, values cultural harmony, educational romance",
        romanticNeeds = listOf("Shared beliefs", "Cultural compatibility", "Intellectual balance", "Travel together"),
        idealPartnerTraits = listOf("Educated", "Cultured", "Diplomatic", "Fair-minded", "Well-traveled"),
        relationshipChallenges = listOf("Belief conflicts", "Philosophical differences", "Cultural imbalance"),
        dealbreakers = listOf("Closed-mindedness", "Cultural rudeness", "Unfair beliefs", "No education"),

        moneyApproach = "Earns through law, diplomacy, international work, teaching, cultural services",
        incomeStreams = listOf(
            "Legal fees", "Diplomatic work", "Teaching", "Publishing", "International consulting",
            "Travel services", "Cultural mediation", "Education"
        ),
        spendingTendencies = "Spends on travel, education, books, cultural experiences, beautiful journeys",
        wealthBuildingTips = listOf(
            "Build international business",
            "Create diplomatic income",
            "Monetize cultural expertise",
            "Develop educational ventures"
        ),

        learningStyle = "Balanced learning, diplomatic education, cultural study, fair perspectives",
        educationApproach = "Law school, international studies, philosophy, cultural education, balanced learning",
        skillDevelopment = listOf("Diplomatic wisdom", "Cultural intelligence", "Fair philosophy", "Balanced teaching"),
        mentalStrengths = listOf("Balanced thinking", "Cultural diplomacy", "Fair perspective"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Travel health", "Balance"),
        wellnessActivities = listOf(
            "Travel fitness", "International yoga", "Cultural activities", "Balanced movement",
            "Beautiful hikes", "Partner travel activities", "Harmonious exploration"
        ),
        stressManagement = "Travel, learning, cultural experiences, philosophical balance, beautiful expansion",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve"),

        hobbySuggestions = listOf(
            "Travel", "Cultural study", "Philosophy reading", "Language learning",
            "International activities", "Fair trade support", "Educational hobbies"
        ),
        creativeOutlets = listOf("Travel writing", "Cultural art", "Philosophical expression", "International creativity"),
        leisureActivities = listOf("Travel", "Cultural events", "Educational experiences", "Beautiful journeys", "International socializing"),

        lifeThemes = listOf("Diplomatic wisdom", "Balanced philosophy", "Cultural harmony", "Fair beliefs", "Beautiful expansion"),
        soulPurpose = "To teach diplomatic wisdom and create cultural harmony",
        karmaLessons = listOf("Belief commitment", "Philosophical authenticity", "Cultural boundaries", "Deep learning"),
        spiritualGifts = listOf("Diplomatic wisdom", "Cultural balance", "Fair perspective"),

        homeStyle = "International decor, cultural items, beautiful library, balanced aesthetics",
        familyRole = "The diplomat, cultural educator, philosophical balancer, travel coordinator",
        domesticNeeds = listOf("Cultural beauty", "Library space", "International aesthetics", "Balanced environment"),

        socialStyle = "International friends, cultural circles, diplomatic networks, balanced perspectives",
        communicationStrengths = listOf("Diplomatic teaching", "Cultural sensitivity", "Balanced wisdom"),
        networkingApproach = "International diplomacy, cultural connections, educational networks, harmonious expansion",
        friendshipStyle = "International friends, cultured connections, balanced perspectives, diplomatic bonds"
    )

    private fun libra10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 10,

        strengths = listOf("Diplomatic leadership", "Public charm", "Fair reputation", "Harmonious career", "Aesthetic professionalism"),
        challenges = listOf("Career indecision", "People-pleasing professionally", "Avoiding career conflict", "Public dependency"),
        motivations = listOf("Harmonious success", "Fair leadership", "Beautiful reputation", "Balanced achievement"),
        talents = listOf("Public diplomacy", "Career charm", "Fair management", "Aesthetic leadership"),
        coreTraits = listOf("Diplomatically successful", "Charmingly professional", "Fair leader", "Aesthetically accomplished"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through diplomatic career and harmonious public image",

        careerFields = listOf(
            "Law", "Diplomacy", "Public relations", "Fashion", "Beauty industry",
            "Interior design", "HR leadership", "Mediation", "Arts administration"
        ),
        businessIdeas = listOf(
            "PR agency",
            "Diplomatic consulting firm",
            "Fashion house",
            "Beauty empire",
            "Interior design company",
            "Legal mediation practice",
            "HR consulting business",
            "Aesthetic brand development"
        ),
        workStyle = "Diplomatic professional, charming leader, seeks career harmony and beauty",
        idealWorkEnvironment = "Beautiful office, harmonious teams, diplomatic culture, fair leadership, public acclaim",
        leadershipStyle = "Diplomatic executive, fair manager, charming leader, harmonious team builder",

        loveStyle = "Career often involves romance/beauty, seeks supportive partner for public image",
        romanticNeeds = listOf("Career support", "Public harmony", "Shared success", "Beautiful partnership"),
        idealPartnerTraits = listOf("Professionally supportive", "Socially graceful", "Aesthetically aware", "Fair", "Charming"),
        relationshipChallenges = listOf("Career-relationship balance", "Public image pressure", "Work harmony focus"),
        dealbreakers = listOf("Career sabotage", "Public embarrassment", "Professional unfairness", "Ugly reputation"),

        moneyApproach = "Earns through diplomacy, public charm, beauty industries, fair leadership",
        incomeStreams = listOf(
            "Executive salary", "PR fees", "Legal work", "Beauty industry", "Fashion",
            "Mediation services", "Public speaking", "Aesthetic consulting"
        ),
        spendingTendencies = "Spends on professional image, beauty, career aesthetics, public presentation",
        wealthBuildingTips = listOf(
            "Build beauty-based empire",
            "Create diplomatic brand",
            "Leverage public charm",
            "Develop fair leadership business"
        ),

        learningStyle = "Professional diplomacy education, leadership training, aesthetic mastery",
        educationApproach = "Law school, business school, fashion institute, PR education, leadership programs",
        skillDevelopment = listOf("Executive diplomacy", "Public charm", "Fair leadership", "Aesthetic professionalism"),
        mentalStrengths = listOf("Diplomatic strategy", "Public intelligence", "Career balance"),

        healthFocus = listOf("Stress from public life", "Kidneys", "Lower back", "Balance"),
        wellnessActivities = listOf(
            "Executive fitness", "Beautiful exercise", "Balanced wellness", "Public sports",
            "Professional yoga", "Aesthetic activities", "Harmonious movement"
        ),
        stressManagement = "Career harmony, public success, diplomatic achievement, beautiful reputation",
        bodyAreas = listOf("Knees", "Bones", "Skin (10th house)", "Kidneys (Libra)"),

        hobbySuggestions = listOf(
            "Professional networking", "Public events", "Career beautification", "Diplomatic hobbies",
            "Leadership activities", "Aesthetic professional development"
        ),
        creativeOutlets = listOf("Professional art", "Public beauty", "Career aesthetics", "Diplomatic expression"),
        leisureActivities = listOf("Professional events", "Public socializing", "Career networking", "Beautiful public spaces"),

        lifeThemes = listOf("Diplomatic leadership", "Public harmony", "Fair success", "Aesthetic achievement", "Career balance"),
        soulPurpose = "To lead diplomatically and create harmonious public success",
        karmaLessons = listOf("Career authenticity", "Professional boundaries", "Leadership decisiveness", "Public independence"),
        spiritualGifts = listOf("Diplomatic authority", "Public charm", "Fair leadership"),

        homeStyle = "Professional elegance, public-ready, beautiful entertaining, status aesthetics",
        familyRole = "The diplomatic achiever, public success model, fair provider, career leader",
        domesticNeeds = listOf("Professional entertaining space", "Beautiful home office", "Public-ready aesthetics"),

        socialStyle = "Public charm, professional diplomacy, high-society networking, graceful presence",
        communicationStrengths = listOf("Public diplomacy", "Executive charm", "Fair leadership", "Professional grace"),
        networkingApproach = "High-level diplomacy, beautiful events, professional charm, fair connections",
        friendshipStyle = "Professional relationships, public connections, diplomatic networks, fair colleagues"
    )

    private fun libra11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 11,

        strengths = listOf("Social harmony", "Diplomatic friendships", "Fair groups", "Beautiful causes", "Balanced goals"),
        challenges = listOf("Goal indecision", "Friend people-pleasing", "Group conflict avoidance", "Social dependency"),
        motivations = listOf("Harmonious friendships", "Fair causes", "Beautiful goals", "Balanced community"),
        talents = listOf("Social diplomacy", "Group harmony", "Fair networking", "Aesthetic causes"),
        coreTraits = listOf("Socially diplomatic", "Fair-minded friend", "Harmonious networker", "Balanced goal-setter"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through harmonious friendships and beautiful social causes",

        careerFields = listOf(
            "Social work", "Community organizing", "Networking", "Social media",
            "Group counseling", "Fair trade advocacy", "Social justice", "Community arts"
        ),
        businessIdeas = listOf(
            "Social networking platform",
            "Community harmony consulting",
            "Fair trade business",
            "Social justice organization",
            "Group mediation service",
            "Beautiful community spaces",
            "Friendship coaching",
            "Aesthetic social ventures"
        ),
        workStyle = "Social networking, group harmony, diplomatic team work, fair collaboration",
        idealWorkEnvironment = "Social, networked, beautiful community, fair groups, harmonious teams",
        leadershipStyle = "Leads social groups diplomatically, creates community harmony, fair networking",

        loveStyle = "Friends first romance, seeks partner through social circles, values shared friendships",
        romanticNeeds = listOf("Friendship foundation", "Social compatibility", "Shared friends", "Group harmony"),
        idealPartnerTraits = listOf("Socially graceful", "Good with friends", "Diplomatic", "Community-minded", "Fair"),
        relationshipChallenges = listOf("Friend vs partner", "Social time priority", "Group dependency"),
        dealbreakers = listOf("Friend dislike", "Social rudeness", "Group unfairness", "Antisocial behavior"),

        moneyApproach = "Earns through networking, social ventures, community work, fair causes",
        incomeStreams = listOf(
            "Social ventures", "Networking income", "Community organizing", "Group consulting",
            "Fair trade profits", "Social media", "Friendship coaching"
        ),
        spendingTendencies = "Spends on friends, social causes, group activities, community beauty",
        wealthBuildingTips = listOf(
            "Build social network business",
            "Create community ventures",
            "Monetize friendship skills",
            "Develop fair cause income"
        ),

        learningStyle = "Social learning, group study, network education, collaborative knowledge",
        educationApproach = "Social studies, community education, networking courses, group learning",
        skillDevelopment = listOf("Social diplomacy", "Network harmony", "Group mediation", "Community building"),
        mentalStrengths = listOf("Social intelligence", "Group balance", "Network thinking"),

        healthFocus = listOf("Ankles", "Calves", "Circulation", "Social stress"),
        wellnessActivities = listOf(
            "Group fitness", "Social sports", "Friend workouts", "Community wellness",
            "Beautiful group activities", "Harmonious team exercise"
        ),
        stressManagement = "Friend time, social harmony, group activities, community beauty, networking",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system"),

        hobbySuggestions = listOf(
            "Social groups", "Community service", "Friend activities", "Networking events",
            "Fair causes", "Group hobbies", "Beautiful social gatherings"
        ),
        creativeOutlets = listOf("Social art", "Community projects", "Group creativity", "Network expression"),
        leisureActivities = listOf("Friend gatherings", "Social events", "Community activities", "Group entertainment", "Networking"),

        lifeThemes = listOf("Social harmony", "Friendship diplomacy", "Community beauty", "Fair causes", "Group balance"),
        soulPurpose = "To create social harmony and build beautiful communities",
        karmaLessons = listOf("Friend boundaries", "Goal commitment", "Social independence", "Authentic networking"),
        spiritualGifts = listOf("Social harmony", "Community diplomacy", "Network balance"),

        homeStyle = "Social gathering space, friend-welcoming, beautiful party areas, community-oriented",
        familyRole = "The social connector, friend coordinator, community diplomat, network builder",
        domesticNeeds = listOf("Party space", "Friend accommodations", "Beautiful social areas", "Community connection"),

        socialStyle = "Popular, diplomatic networker, harmonious friend, community builder",
        communicationStrengths = listOf("Social diplomacy", "Friend charm", "Group harmony", "Network grace"),
        networkingApproach = "Charming connections, beautiful events, diplomatic networking, fair groups",
        friendshipStyle = "Many friends, diplomatic bonds, harmonious circles, balanced friendships"
    )

    private fun libra12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Libra",
        houseNumber = 12,

        strengths = listOf("Spiritual harmony", "Hidden diplomacy", "Compassionate service", "Aesthetic spirituality"),
        challenges = listOf("Hidden codependency", "Spiritual indecision", "Unconscious people-pleasing", "Lost boundaries"),
        motivations = listOf("Spiritual beauty", "Hidden harmony", "Compassionate balance", "Transcendent peace"),
        talents = listOf("Spiritual diplomacy", "Healing harmony", "Aesthetic meditation", "Compassionate service"),
        coreTraits = listOf("Spiritually harmonious", "Hidden diplomat", "Compassionately balanced", "Aesthetically spiritual"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through spiritual harmony and hidden beauty",

        careerFields = listOf(
            "Spiritual counseling", "Art therapy", "Hospital chaplaincy", "Retreat facilitation",
            "Compassionate service", "Healing arts", "Prison counseling", "Hospice care"
        ),
        businessIdeas = listOf(
            "Spiritual retreat center",
            "Art therapy practice",
            "Healing sanctuary",
            "Compassion coaching",
            "Beautiful healing spaces",
            "Spiritual mediation",
            "Aesthetic healing center",
            "Hidden harmony consulting"
        ),
        workStyle = "Behind-scenes harmony, spiritual diplomacy, compassionate service, hidden beauty work",
        idealWorkEnvironment = "Spiritual, beautiful, private, compassionate, healing-focused",
        leadershipStyle = "Spiritual harmony leadership, hidden diplomacy, compassionate guidance",

        loveStyle = "Spiritual romance, hidden relationships, compassionate love, transcendent connection",
        romanticNeeds = listOf("Spiritual connection", "Hidden harmony", "Compassionate understanding", "Transcendent beauty"),
        idealPartnerTraits = listOf("Spiritually aware", "Compassionate", "Understanding", "Aesthetically sensitive", "Deep"),
        relationshipChallenges = listOf("Hidden codependency", "Spiritual confusion", "Boundary dissolution", "Unconscious merging"),
        dealbreakers = listOf("Spiritual harshness", "No compassion", "Ugliness", "Lack of depth"),

        moneyApproach = "Earns through spiritual work, healing, compassionate service, hidden beauty",
        incomeStreams = listOf(
            "Spiritual counseling", "Healing arts", "Art therapy", "Compassionate service",
            "Retreat facilitation", "Behind-scenes work", "Aesthetic healing"
        ),
        spendingTendencies = "Spends on spiritual growth, healing, retreats, hidden beauty, compassion",
        wealthBuildingTips = listOf(
            "Build spiritual business",
            "Create healing income",
            "Monetize compassion",
            "Develop aesthetic spirituality ventures"
        ),

        learningStyle = "Spiritual learning, intuitive study, compassionate education, aesthetic meditation",
        educationApproach = "Spiritual studies, art therapy, healing arts, compassion training, meditation",
        skillDevelopment = listOf("Spiritual diplomacy", "Healing harmony", "Compassionate service", "Aesthetic spirituality"),
        mentalStrengths = listOf("Spiritual balance", "Compassionate wisdom", "Aesthetic intuition"),

        healthFocus = listOf("Feet", "Immune system", "Spiritual health", "Emotional balance"),
        wellnessActivities = listOf(
            "Meditation", "Spiritual yoga", "Art therapy", "Beautiful healing",
            "Compassionate practices", "Water activities", "Aesthetic spirituality"
        ),
        stressManagement = "Spiritual practice, hidden retreat, compassionate service, aesthetic meditation, harmony",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system"),

        hobbySuggestions = listOf(
            "Meditation", "Spiritual art", "Compassion practice", "Hidden beauty creation",
            "Healing activities", "Aesthetic spirituality", "Solitude with beauty"
        ),
        creativeOutlets = listOf("Spiritual art", "Healing expression", "Aesthetic meditation", "Compassionate creativity"),
        leisureActivities = listOf("Spiritual retreats", "Meditation", "Art therapy", "Beautiful solitude", "Healing"),

        lifeThemes = listOf("Spiritual harmony", "Hidden beauty", "Compassionate service", "Aesthetic spirituality", "Transcendent peace"),
        soulPurpose = "To create spiritual harmony and serve with compassionate beauty",
        karmaLessons = listOf("Spiritual boundaries", "Sacred independence", "Authentic solitude", "Deep self-love"),
        spiritualGifts = listOf("Spiritual harmony", "Healing beauty", "Compassionate wisdom"),

        homeStyle = "Spiritual sanctuary, beautiful meditation space, harmonious retreat, aesthetic peace",
        familyRole = "The spiritual harmonizer, hidden healer, compassionate guide, beauty mystic",
        domesticNeeds = listOf("Meditation space", "Spiritual beauty", "Private sanctuary", "Healing environment"),

        socialStyle = "Spiritually private, compassionate circles only, hidden harmony, aesthetic spirituality",
        communicationStrengths = listOf("Spiritual diplomacy", "Compassionate expression", "Healing harmony"),
        networkingApproach = "Spiritual circles, healing communities, compassionate networks, hidden beauty connections",
        friendshipStyle = "Spiritual friends, compassionate bonds, healing relationships, aesthetic souls"
    )
}
