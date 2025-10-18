package com.julesmeister.orbitandchill.service.suitability

import com.julesmeister.orbitandchill.data.PlacementAttributes
import com.julesmeister.orbitandchill.data.EnergyType

/**
 * Sun in Leo Placement Attributes
 * Creative, dramatic, generous, confident identity (Sun's domicile)
 */
object SunInLeoAttributes {

    fun getAttributes(house: Int): PlacementAttributes? {
        return when (house) {
            1 -> leo1stHouse()
            2 -> leo2ndHouse()
            3 -> leo3rdHouse()
            4 -> leo4thHouse()
            5 -> leo5thHouse()
            6 -> leo6thHouse()
            7 -> leo7thHouse()
            8 -> leo8thHouse()
            9 -> leo9thHouse()
            10 -> leo10thHouse()
            11 -> leo11thHouse()
            12 -> leo12thHouse()
            else -> null
        }
    }

    private fun leo1stHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 1,

        strengths = listOf("Natural confidence", "Charisma", "Creativity", "Leadership presence", "Generosity"),
        challenges = listOf("Pride", "Need for attention", "Ego sensitivity", "Drama", "Arrogance"),
        motivations = listOf("Recognition", "Creative expression", "Being admired", "Leadership", "Celebration"),
        talents = listOf("Performance", "Creative leadership", "Inspiring others", "Dramatic flair", "Confidence"),
        coreTraits = listOf("Confident", "Dramatic", "Generous", "Creative", "Regal"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Dramatic, confident, and magnetically charismatic presentation (Sun's domicile)",

        careerFields = listOf(
            "Entertainment", "Performing arts", "Leadership", "Creative direction",
            "Public speaking", "Fashion", "Luxury brands", "Executive roles"
        ),
        businessIdeas = listOf(
            "Entertainment production company",
            "Luxury brand business",
            "Creative agency",
            "Performance coaching",
            "Event production company",
            "Personal branding consultancy",
            "Celebrity management",
            "Creative leadership training"
        ),
        workStyle = "Bold, creative, needs recognition and autonomy, inspires others",
        idealWorkEnvironment = "Creative, prestigious, allows for self-expression and leadership",
        leadershipStyle = "Inspiring, generous, leads from the heart, charismatic presence",

        loveStyle = "Passionate, romantic, generous, loves grand gestures",
        romanticNeeds = listOf("Admiration", "Loyalty", "Romance", "Excitement", "Attention"),
        idealPartnerTraits = listOf("Loyal", "Appreciative", "Confident", "Romantic", "Supportive audience"),
        relationshipChallenges = listOf("Need for attention", "Pride", "Drama", "Ego clashes"),
        dealbreakers = listOf("Disloyalty", "Lack of appreciation", "Stealing spotlight", "Disrespect"),

        moneyApproach = "Generous spending, earns through creativity and charisma, luxury-oriented",
        incomeStreams = listOf(
            "Creative work", "Performance fees", "Leadership roles", "Brand partnerships",
            "Entertainment", "Luxury sales", "Public appearances"
        ),
        spendingTendencies = "Generous, loves luxury, enjoys treating others, status purchases",
        wealthBuildingTips = listOf(
            "Monetize your charisma and creativity",
            "Build personal brand",
            "Invest in luxury and entertainment sectors",
            "Create multiple income streams from talent"
        ),

        learningStyle = "Creative, theatrical, learns through performance and self-expression",
        educationApproach = "Prefers inspiring subjects, creative education, leadership development",
        skillDevelopment = listOf("Creative skills", "Leadership", "Performance", "Personal branding"),
        mentalStrengths = listOf("Creative thinking", "Confident decision-making", "Inspiring vision"),

        healthFocus = listOf("Heart", "Back", "Spine", "Circulation"),
        wellnessActivities = listOf(
            "Dance", "Dramatic fitness", "Luxury spa", "Performance activities",
            "Heart-healthy exercise", "Fun workouts", "Social fitness"
        ),
        stressManagement = "Creative expression, attention and appreciation, play, celebration",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Performing arts", "Creative hobbies", "Luxury experiences", "Social events",
            "Leadership activities", "Drama", "Fashion", "Entertainment"
        ),
        creativeOutlets = listOf("Performance", "Dramatic arts", "Fashion", "Creative leadership"),
        leisureActivities = listOf("Entertainment", "Social gatherings", "Luxury experiences", "Creative play"),

        lifeThemes = listOf("Creative expression", "Leadership", "Recognition", "Celebration", "Generosity"),
        soulPurpose = "To shine brightly, inspire others, and create with confident authenticity",
        karmaLessons = listOf("Humility", "Sharing spotlight", "Ego balance", "Service over recognition"),
        spiritualGifts = listOf("Radiant heart", "Creative power", "Inspiring presence"),

        homeStyle = "Luxurious, dramatic, entertaining-ready, showcasing personal style",
        familyRole = "The star, entertainer, generous provider, family pride",
        domesticNeeds = listOf("Impressive space", "Entertainment area", "Luxury", "Self-expression"),

        socialStyle = "Charismatic, entertaining, center of attention, generous host",
        communicationStrengths = listOf("Dramatic expression", "Confidence", "Inspiration", "Warmth"),
        networkingApproach = "Charismatic connections, generous networking, memorable presence",
        friendshipStyle = "Loyal and generous to friends, expects appreciation and loyalty"
    )

    private fun leo2ndHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 2,

        strengths = listOf("Generous with resources", "Creative earning", "Luxury appreciation", "Confident money mindset"),
        challenges = listOf("Overspending", "Living beyond means", "Pride about money", "Expensive taste"),
        motivations = listOf("Luxury lifestyle", "Financial generosity", "Status possessions", "Creative wealth"),
        talents = listOf("Creative money-making", "Luxury sales", "Generous giving", "Brand building"),
        coreTraits = listOf("Generous spender", "Luxury-loving", "Creatively resourceful", "Proud of possessions"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through generous resources and luxury possessions",

        careerFields = listOf(
            "Luxury sales", "Creative industries", "Entertainment business", "Fashion",
            "Jewelry", "High-end real estate", "Brand management", "Creative entrepreneurship"
        ),
        businessIdeas = listOf(
            "Luxury goods business",
            "High-end fashion line",
            "Creative product brand",
            "Entertainment merchandise",
            "Jewelry business",
            "Luxury lifestyle brand",
            "Premium service business",
            "Celebrity product line"
        ),
        workStyle = "Earns through creativity and charisma, generous with earnings",
        idealWorkEnvironment = "Luxury-oriented, creative earning, prestigious products/services",
        leadershipStyle = "Leads through generous resource management and creative wealth building",

        loveStyle = "Shows love through generous gifts and luxury experiences",
        romanticNeeds = listOf("Appreciates generosity", "Enjoys luxury", "Values quality", "Respects earning"),
        idealPartnerTraits = listOf("Appreciative", "Generous", "Quality-conscious", "Successful", "Loyal"),
        relationshipChallenges = listOf("Overspending on partner", "Money pride", "Expensive dates", "Status focus"),
        dealbreakers = listOf("Stinginess", "Cheapness", "No appreciation for gifts", "Financial disloyalty"),

        moneyApproach = "Generous, creative earning, luxury-focused, confident spender",
        incomeStreams = listOf(
            "Creative work", "Luxury sales", "Entertainment", "Brand income",
            "Performance fees", "High-end services", "Prestigious work"
        ),
        spendingTendencies = "Loves luxury, generous gifts, entertainment, quality over quantity, status items",
        wealthBuildingTips = listOf(
            "Monetize creative talents",
            "Build luxury brand",
            "Balance generosity with saving",
            "Invest in entertainment and luxury sectors"
        ),

        learningStyle = "Learns about value through creativity and luxury appreciation",
        educationApproach = "Luxury business, creative entrepreneurship, brand building",
        skillDevelopment = listOf("Creative wealth building", "Luxury sales", "Brand management", "Generous giving"),
        mentalStrengths = listOf("Creative value creation", "Confident money mindset", "Generous thinking"),

        healthFocus = listOf("Throat", "Neck", "Thyroid", "Heart health"),
        wellnessActivities = listOf(
            "Luxury fitness", "Premium wellness", "Beautiful exercise", "Social workouts",
            "High-end spa", "Creative movement", "Fun fitness"
        ),
        stressManagement = "Shopping therapy, generous giving, luxury experiences, creative expression",
        bodyAreas = listOf("Throat", "Neck", "Jaw", "Thyroid"),

        hobbySuggestions = listOf(
            "Luxury shopping", "Creative collecting", "Fashion", "Jewelry appreciation",
            "High-end hobbies", "Generous activities", "Brand building"
        ),
        creativeOutlets = listOf("Fashion design", "Luxury crafts", "Creative products", "Brand expression"),
        leisureActivities = listOf("Luxury experiences", "Shopping", "Entertaining", "Quality time", "Generous giving"),

        lifeThemes = listOf("Generous wealth", "Luxury appreciation", "Creative earning", "Quality value"),
        soulPurpose = "To create wealth creatively and share generously through luxury and quality",
        karmaLessons = listOf("Financial discipline", "Non-attachment to luxury", "Humble giving", "Budgeting"),
        spiritualGifts = listOf("Generous heart", "Creative abundance", "Luxury manifestation"),

        homeStyle = "Luxurious furnishings, quality possessions, impressive display, generous hosting",
        familyRole = "The generous provider, luxury lover, quality teacher, proud owner",
        domesticNeeds = listOf("Luxury items", "Quality", "Impressive possessions", "Entertainment ready"),

        socialStyle = "Generous with friends, luxury-focused, quality connections, impressive host",
        communicationStrengths = listOf("Value expression", "Generous offers", "Quality articulation"),
        networkingApproach = "Generous connections, luxury circles, high-end networking, quality relationships",
        friendshipStyle = "Generous gift-giver, luxury experiences with friends, quality over quantity"
    )

    private fun leo3rdHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 3,

        strengths = listOf("Dramatic communication", "Confident speaking", "Creative writing", "Inspiring teaching"),
        challenges = listOf("Dominating conversations", "Exaggeration", "Need for communication praise", "Dramatic speech"),
        motivations = listOf("Impressive communication", "Inspiring others", "Creative expression", "Being heard"),
        talents = listOf("Public speaking", "Dramatic storytelling", "Creative writing", "Charismatic communication"),
        coreTraits = listOf("Confident speaker", "Creative communicator", "Dramatic writer", "Inspiring teacher"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through dramatic communication and creative expression",

        careerFields = listOf(
            "Public speaking", "Broadcasting", "Writing", "Teaching", "Drama",
            "Creative communication", "Marketing", "Entertainment media"
        ),
        businessIdeas = listOf(
            "Public speaking business",
            "Creative writing service",
            "Drama coaching",
            "Entertainment blog/vlog",
            "Motivational speaking",
            "Creative communication agency",
            "Storytelling platform",
            "Inspiring content creation"
        ),
        workStyle = "Communicates boldly, inspires through words, creative expression, dramatic flair",
        idealWorkEnvironment = "Allows creative communication, appreciates expression, audience available",
        leadershipStyle = "Leads through inspiring communication and creative ideas",

        loveStyle = "Romantic words, dramatic declarations, loves compliments and verbal appreciation",
        romanticNeeds = listOf("Verbal admiration", "Intellectual appreciation", "Romantic communication", "Being heard"),
        idealPartnerTraits = listOf("Good listener", "Appreciative", "Articulate", "Confident", "Romantic speaker"),
        relationshipChallenges = listOf("Dominating talk", "Needing communication praise", "Dramatic discussions"),
        dealbreakers = listOf("Not listening", "Criticism of communication", "Boring conversation", "No appreciation"),

        moneyApproach = "Earns through communication, speaking, writing, creative expression",
        incomeStreams = listOf(
            "Speaking fees", "Writing income", "Teaching", "Broadcasting",
            "Creative content", "Drama work", "Communication consulting"
        ),
        spendingTendencies = "Spends on communication tools, creative courses, impressive tech, books",
        wealthBuildingTips = listOf(
            "Monetize your voice and words",
            "Build speaking/teaching business",
            "Create inspiring content",
            "Leverage dramatic communication"
        ),

        learningStyle = "Creative learning, dramatic study, learns through teaching and performance",
        educationApproach = "Creative subjects, communication arts, drama, inspiring education",
        skillDevelopment = listOf("Public speaking", "Creative writing", "Dramatic arts", "Inspiring communication"),
        mentalStrengths = listOf("Creative thinking", "Confident ideas", "Inspiring vision"),

        healthFocus = listOf("Shoulders", "Arms", "Hands", "Nervous system", "Respiratory health"),
        wellnessActivities = listOf(
            "Active hobbies", "Creative movement", "Social exercise", "Dramatic fitness",
            "Fun activities", "Expressive movement", "Inspiring workouts"
        ),
        stressManagement = "Talking it out, creative writing, dramatic expression, inspiring others",
        bodyAreas = listOf("Shoulders", "Arms", "Hands", "Lungs", "Nervous system"),

        hobbySuggestions = listOf(
            "Public speaking", "Creative writing", "Drama", "Storytelling",
            "Broadcasting hobbies", "Teaching", "Inspiring communication"
        ),
        creativeOutlets = listOf("Dramatic writing", "Performance", "Creative communication", "Storytelling"),
        leisureActivities = listOf("Conversations", "Social gatherings", "Creative expression", "Drama activities"),

        lifeThemes = listOf("Dramatic communication", "Inspiring expression", "Creative words", "Confident speaking"),
        soulPurpose = "To inspire and entertain through creative, confident communication",
        karmaLessons = listOf("Listening", "Humble communication", "Sharing spotlight in conversation", "Less drama"),
        spiritualGifts = listOf("Inspiring voice", "Creative expression", "Confident communication"),

        homeStyle = "Communication-friendly, entertaining spaces, impressive library, creative areas",
        familyRole = "The communicator, storyteller, inspiring teacher, dramatic speaker",
        domesticNeeds = listOf("Communication space", "Creative expression area", "Impressive environment"),

        socialStyle = "Dramatic communicator, confident speaker, inspiring conversations, charismatic",
        communicationStrengths = listOf("Confidence", "Drama", "Inspiration", "Creativity"),
        networkingApproach = "Charismatic communication, inspiring connections, memorable conversations",
        friendshipStyle = "Entertaining communicator, inspiring friend, dramatic storyteller"
    )

    private fun leo4thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 4,

        strengths = listOf("Generous family", "Impressive home", "Creative sanctuary", "Warm hospitality"),
        challenges = listOf("Home pride", "Family drama", "Need to be family star", "Expensive home tastes"),
        motivations = listOf("Impressive home", "Family pride", "Creative sanctuary", "Generous hosting"),
        talents = listOf("Home entertaining", "Family leadership", "Creative home design", "Generous hospitality"),
        coreTraits = listOf("Proud of home", "Family entertainer", "Creative foundation", "Generous host"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through impressive home and generous family life",

        careerFields = listOf(
            "Real estate", "Interior design", "Home entertainment", "Event hosting",
            "Family business", "Hospitality", "Creative home services"
        ),
        businessIdeas = listOf(
            "Luxury real estate",
            "Home entertainment business",
            "Event venue",
            "Creative home design",
            "Hospitality service",
            "Family entertainment company",
            "Impressive event hosting",
            "Home staging with flair"
        ),
        workStyle = "May work from impressive home, entertains at home, family business leadership",
        idealWorkEnvironment = "Home-based luxury, creative sanctuary, entertaining spaces",
        leadershipStyle = "Leads family generously and creatively, inspiring home leadership",

        loveStyle = "Wants to create impressive family life, generous at home, proud of partnership",
        romanticNeeds = listOf("Beautiful home together", "Family pride", "Generous home life", "Impressive foundation"),
        idealPartnerTraits = listOf("Family-proud", "Generous at home", "Creative", "Good host", "Loyal"),
        relationshipChallenges = listOf("Home pride", "Family drama", "Need to impress", "Expensive tastes"),
        dealbreakers = listOf("Cheap home", "Family disloyalty", "No hospitality", "Embarrassing family"),

        moneyApproach = "Invests in impressive home, generous with family, luxury home expenses",
        incomeStreams = listOf(
            "Real estate", "Home business", "Event hosting", "Hospitality",
            "Family business", "Home entertainment", "Creative home services"
        ),
        spendingTendencies = "Spends on home luxury, family generosity, impressive entertaining, quality furnishings",
        wealthBuildingTips = listOf(
            "Invest in impressive real estate",
            "Build home entertainment business",
            "Create luxury hospitality income",
            "Leverage generous hosting"
        ),

        learningStyle = "Learns about family leadership, home creativity, generous hospitality",
        educationApproach = "Home design, hospitality, family business, creative sanctuary building",
        skillDevelopment = listOf("Home entertaining", "Family leadership", "Creative design", "Generous hosting"),
        mentalStrengths = listOf("Family strategy", "Creative home planning", "Generous thinking"),

        healthFocus = listOf("Stomach", "Chest", "Heart", "Emotional stress"),
        wellnessActivities = listOf(
            "Home workouts", "Family fitness", "Creative exercise", "Generous movement",
            "Heart-healthy activities", "Social home fitness", "Fun family activities"
        ),
        stressManagement = "Home entertaining, family celebration, creative sanctuary, generous hosting",
        bodyAreas = listOf("Stomach", "Chest", "Breasts", "Digestive system", "Heart"),

        hobbySuggestions = listOf(
            "Home entertaining", "Creative home projects", "Family activities", "Hosting events",
            "Impressive decorating", "Generous hospitality", "Home performance"
        ),
        creativeOutlets = listOf("Home design", "Family entertainment", "Creative hosting", "Impressive decorating"),
        leisureActivities = listOf("Home entertaining", "Family gatherings", "Creative relaxation", "Generous hosting"),

        lifeThemes = listOf("Impressive home", "Family pride", "Generous hospitality", "Creative foundation"),
        soulPurpose = "To create impressive, loving home and lead family with generous creativity",
        karmaLessons = listOf("Home humility", "Family equality", "Less home pride", "Modest foundation"),
        spiritualGifts = listOf("Generous heart", "Creative home energy", "Family warmth"),

        homeStyle = "Luxurious, impressive, entertaining-ready, creative showcase, generous spaces",
        familyRole = "The family star, generous host, creative leader, proud parent",
        domesticNeeds = listOf("Impressive space", "Entertainment area", "Luxury", "Creative expression"),

        socialStyle = "Generous home entertaining, impressive hosting, creative hospitality, family pride",
        communicationStrengths = listOf("Family warmth", "Generous hosting", "Creative expression"),
        networkingApproach = "Home entertaining, family connections, generous hospitality circles",
        friendshipStyle = "Friends are family, generous hosting, impressive home gatherings"
    )

    private fun leo5thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 5,

        strengths = listOf("Creative mastery", "Romantic charisma", "Playful confidence", "Dramatic talent", "Generous joy"),
        challenges = listOf("Drama in romance", "Attention-seeking", "Creative ego", "Playful excess", "Romance pride"),
        motivations = listOf("Creative recognition", "Romantic celebration", "Playful expression", "Dramatic joy"),
        talents = listOf("Performance", "Creative arts", "Romance", "Dramatic expression", "Inspiring play"),
        coreTraits = listOf("Creatively confident", "Romantically dramatic", "Playfully generous", "Artistically talented"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through creative mastery and dramatic self-expression (Sun and Leo's domicile)",

        careerFields = listOf(
            "Entertainment industry", "Performing arts", "Creative direction", "Fashion design",
            "Film/TV", "Music", "Theater", "Creative coaching", "Celebrity industries"
        ),
        businessIdeas = listOf(
            "Entertainment production",
            "Creative talent agency",
            "Performance coaching",
            "Fashion brand",
            "Entertainment venue",
            "Creative arts studio",
            "Drama school",
            "Celebrity management"
        ),
        workStyle = "Highly creative, dramatic, needs recognition, inspires through talent",
        idealWorkEnvironment = "Creative industries, performance opportunities, recognition, luxury creative spaces",
        leadershipStyle = "Inspires through creative example, generous with talent, dramatic leadership",

        loveStyle = "Grand romantic gestures, passionate, dramatic courtship, generous lover",
        romanticNeeds = listOf("Admiration", "Romance", "Loyalty", "Excitement", "Dramatic love", "Appreciation"),
        idealPartnerTraits = listOf("Loyal", "Romantic", "Appreciative", "Passionate", "Creative", "Fun-loving"),
        relationshipChallenges = listOf("Drama", "Need for attention", "Romance pride", "Jealousy", "Ego in love"),
        dealbreakers = listOf("Disloyalty", "Boring romance", "Lack of passion", "No appreciation", "Stealing romantic spotlight"),

        moneyApproach = "Earns through creativity, performance, entertainment, generous with creative income",
        incomeStreams = listOf(
            "Performance fees", "Creative work", "Entertainment", "Art sales",
            "Creative coaching", "Brand partnerships", "Celebrity income"
        ),
        spendingTendencies = "Spends on entertainment, dates, creative pursuits, luxury fun, generous play",
        wealthBuildingTips = listOf(
            "Monetize creative talents fully",
            "Build entertainment brand",
            "Multiple creative income streams",
            "Leverage dramatic flair professionally"
        ),

        learningStyle = "Creative, playful, learns through performance and dramatic expression",
        educationApproach = "Arts education, performance training, creative mastery, dramatic study",
        skillDevelopment = listOf("Performance mastery", "Creative arts", "Dramatic expression", "Romantic intelligence"),
        mentalStrengths = listOf("Creative genius", "Confident thinking", "Dramatic vision"),

        healthFocus = listOf("Heart", "Back", "Spine", "Creative energy", "Vitality"),
        wellnessActivities = listOf(
            "Dance", "Performance fitness", "Creative movement", "Fun workouts",
            "Heart-healthy exercise", "Dramatic fitness", "Social activities", "Playful sports"
        ),
        stressManagement = "Creative expression, play, performance, romance, entertainment, celebration",
        bodyAreas = listOf("Heart", "Upper back", "Spine"),

        hobbySuggestions = listOf(
            "Performing arts", "Creative hobbies", "Dating adventures", "Entertainment",
            "Dramatic arts", "Fashion", "Music", "Theater", "Creative play"
        ),
        creativeOutlets = listOf("Performance", "Dramatic arts", "Music", "Fashion", "Film", "Theater", "Creative expression"),
        leisureActivities = listOf("Entertainment", "Dating", "Creative play", "Performances", "Celebrations", "Luxury fun"),

        lifeThemes = listOf("Creative mastery", "Romantic drama", "Playful confidence", "Artistic expression", "Generous joy"),
        soulPurpose = "To create, perform, and inspire through dramatic, confident self-expression",
        karmaLessons = listOf("Sharing creative spotlight", "Humble artistry", "Less romantic drama", "Playful equality"),
        spiritualGifts = listOf("Creative fire", "Romantic heart", "Inspiring talent", "Dramatic soul"),

        homeStyle = "Creative showcase, entertainment-ready, dramatic decor, playful luxury, impressive",
        familyRole = "The creative star, romantic one, entertainer, playful leader, talented performer",
        domesticNeeds = listOf("Creative space", "Performance area", "Entertainment center", "Romantic ambiance"),

        socialStyle = "Life of the party, creative entertainer, romantic charmer, generous fun-maker",
        communicationStrengths = listOf("Dramatic expression", "Creative inspiration", "Romantic words", "Confident charm"),
        networkingApproach = "Creative circles, entertainment industry, dramatic connections, generous networking",
        friendshipStyle = "Loyal creative friends, playful companions, generous entertainment, dramatic bonding"
    )

    private fun leo6thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 6,

        strengths = listOf("Creative work", "Generous service", "Confident work ethic", "Inspiring leadership at work"),
        challenges = listOf("Pride in work", "Need for work recognition", "Drama at work", "Ego with colleagues"),
        motivations = listOf("Work recognition", "Creative service", "Inspiring others", "Being valued at work"),
        talents = listOf("Creative problem-solving", "Inspiring coworkers", "Generous service", "Confident work"),
        coreTraits = listOf("Proudly hardworking", "Creatively serving", "Confident worker", "Inspiring colleague"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through creative work excellence and generous service",

        careerFields = listOf(
            "Creative services", "Entertainment industry", "Luxury services", "Leadership roles",
            "Creative healthcare", "Teaching", "Coaching", "Service with flair"
        ),
        businessIdeas = listOf(
            "Creative service business",
            "Luxury wellness service",
            "Inspiring coaching practice",
            "Entertainment services",
            "Creative consulting",
            "Generous service company",
            "Leadership development",
            "Impressive professional services"
        ),
        workStyle = "Creative, needs recognition, generous with effort, inspiring to coworkers",
        idealWorkEnvironment = "Appreciates creativity, recognizes effort, allows leadership, impressive setting",
        leadershipStyle = "Inspires through generous service and creative work example",

        loveStyle = "May meet partner at work, shows love through generous service, proud of work",
        romanticNeeds = listOf("Appreciates work", "Values effort", "Respects career", "Health compatibility"),
        idealPartnerTraits = listOf("Hardworking", "Appreciative", "Healthy", "Supportive of work", "Confident"),
        relationshipChallenges = listOf("Work pride", "Need for work appreciation", "Work-life balance"),
        dealbreakers = listOf("Criticizing work", "Laziness", "No appreciation for effort", "Unhealthy habits"),

        moneyApproach = "Earns through creative service, generous work, impressive effort",
        incomeStreams = listOf(
            "Service work", "Creative consulting", "Coaching fees", "Luxury services",
            "Inspiring work", "Leadership roles", "Professional services"
        ),
        spendingTendencies = "Spends on work image, health, creative tools, generous with coworkers",
        wealthBuildingTips = listOf(
            "Build creative service business",
            "Monetize leadership skills",
            "Create inspiring coaching income",
            "Leverage generous service reputation"
        ),

        learningStyle = "Creative skill development, inspiring education, confident learning",
        educationApproach = "Creative training, leadership courses, service excellence, confident skill-building",
        skillDevelopment = listOf("Creative work skills", "Leadership", "Generous service", "Inspiring methods"),
        mentalStrengths = listOf("Creative problem-solving", "Confident work thinking", "Inspiring vision"),

        healthFocus = listOf("Heart health", "Back", "Spine", "Vitality", "Energy"),
        wellnessActivities = listOf(
            "Fun fitness", "Creative exercise", "Social workouts", "Dance",
            "Heart-healthy activities", "Inspiring movement", "Generous health practices"
        ),
        stressManagement = "Creative work, recognition, generous service, inspiring others, appreciation",
        bodyAreas = listOf("Intestines (6th house)", "Digestive system", "Heart (Leo)", "Back", "Spine"),

        hobbySuggestions = listOf(
            "Creative hobbies", "Service volunteering", "Inspiring activities", "Leadership projects",
            "Health pursuits", "Generous service", "Impressive skills"
        ),
        creativeOutlets = listOf("Work creativity", "Service arts", "Inspiring projects", "Generous expression"),
        leisureActivities = listOf("Creative relaxation", "Service activities", "Health pursuits", "Inspiring hobbies"),

        lifeThemes = listOf("Creative service", "Work recognition", "Generous effort", "Inspiring labor"),
        soulPurpose = "To serve creatively and inspire through generous, confident work",
        karmaLessons = listOf("Humble service", "Work without recognition", "Equal teamwork", "Less work pride"),
        spiritualGifts = listOf("Generous service", "Creative healing", "Inspiring dedication"),

        homeStyle = "Organized creatively, impressive workspace, generous spaces, health-conscious luxury",
        familyRole = "The hardworking one, creative service provider, inspiring worker, generous helper",
        domesticNeeds = listOf("Impressive home office", "Creative workspace", "Health area", "Recognition space"),

        socialStyle = "Work connections, creative service circles, inspiring colleagues, generous networking",
        communicationStrengths = listOf("Work confidence", "Creative service", "Inspiring leadership"),
        networkingApproach = "Professional creativity, generous connections, inspiring work relationships",
        friendshipStyle = "Work friends, creative service bonds, generous colleagues, inspiring companions"
    )

    private fun leo7thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 7,

        strengths = listOf("Loyal partnerships", "Generous relating", "Dramatic romance", "Confident bonding"),
        challenges = listOf("Attracts dramatic partners", "Need for partner admiration", "Pride in relationships", "Ego clashes"),
        motivations = listOf("Impressive partnership", "Loyal bonding", "Romantic celebration", "Being admired by partner"),
        talents = listOf("Generous partnering", "Loyal relating", "Romantic expression", "Confident bonding"),
        coreTraits = listOf("Loyally partnered", "Dramatically romantic", "Generously relating", "Proudly bonded"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through loyal, dramatic partnerships and generous relationships",

        careerFields = listOf(
            "Marriage counseling", "Partnership consulting", "Entertainment partnerships",
            "Creative collaborations", "Public relations", "Luxury partnerships", "Celebrity management"
        ),
        businessIdeas = listOf(
            "Wedding planning empire",
            "Partnership coaching",
            "Entertainment partnerships",
            "Luxury relationship consulting",
            "Creative collaborations",
            "Impressive event planning",
            "Celebrity partnership management",
            "Romantic coaching business"
        ),
        workStyle = "Works best with loyal partners, creative collaborations, impressive partnerships",
        idealWorkEnvironment = "Partnership-focused, loyal teams, creative collaborations, recognizes both partners",
        leadershipStyle = "Leads partnerships generously and loyally, inspires through confident relating",

        loveStyle = "Grand romantic, loyal and generous, dramatic declarations, proud of partner",
        romanticNeeds = listOf("Loyalty", "Admiration", "Romance", "Generosity", "Dramatic love", "Being shown off"),
        idealPartnerTraits = listOf("Loyal", "Confident", "Romantic", "Generous", "Appreciative", "Impressive"),
        relationshipChallenges = listOf("Drama", "Need for attention", "Pride", "Ego battles", "Loyalty tests"),
        dealbreakers = listOf("Disloyalty", "Lack of romance", "Embarrassing partner", "Stinginess", "No appreciation"),

        moneyApproach = "Earns through partnerships, generous with partner, luxury partnership lifestyle",
        incomeStreams = listOf(
            "Partnership business", "Creative collaborations", "Relationship coaching",
            "Wedding industry", "Partnership consulting", "Luxury partnerships"
        ),
        spendingTendencies = "Generous with partner, luxury dates, impressive gifts, romantic experiences",
        wealthBuildingTips = listOf(
            "Build partnership ventures",
            "Create relationship business",
            "Leverage loyal collaborations",
            "Monetize romantic coaching"
        ),

        learningStyle = "Learns through partnerships, confident relating, generous bonding",
        educationApproach = "Relationship courses, partnership training, romantic education, loyal study",
        skillDevelopment = listOf("Partnership skills", "Loyal relating", "Romantic intelligence", "Confident bonding"),
        mentalStrengths = listOf("Partnership strategy", "Loyal thinking", "Romantic vision"),

        healthFocus = listOf("Kidneys", "Lower back", "Heart health", "Partnership stress"),
        wellnessActivities = listOf(
            "Partner workouts", "Couples activities", "Romantic fitness", "Social exercise",
            "Dance with partner", "Fun couples activities", "Heart-healthy together"
        ),
        stressManagement = "Partner appreciation, romantic time, loyal bonding, generous relating",
        bodyAreas = listOf("Kidneys", "Lower back", "Bladder", "Heart"),

        hobbySuggestions = listOf(
            "Partner activities", "Romantic hobbies", "Couples entertainment", "Loyal bonding",
            "Creative partnerships", "Social couple time", "Impressive dates"
        ),
        creativeOutlets = listOf("Partnership creativity", "Romantic arts", "Collaborative projects", "Couple expression"),
        leisureActivities = listOf("Romantic dates", "Partner entertainment", "Loyal bonding time", "Impressive couple activities"),

        lifeThemes = listOf("Loyal partnership", "Dramatic romance", "Generous relating", "Confident bonding"),
        soulPurpose = "To create loyal, generous partnerships and inspire through romantic relating",
        karmaLessons = listOf("Partnership equality", "Sharing spotlight with partner", "Humble relating", "Less drama"),
        spiritualGifts = listOf("Loyal heart", "Generous love", "Romantic soul"),

        homeStyle = "Partnership showcase, romantic spaces, impressive together, generous entertaining",
        familyRole = "The loyal partner, romantic spouse, generous relating model, proud couple",
        domesticNeeds = listOf("Romantic spaces", "Partnership areas", "Impressive home", "Entertainment ready"),

        socialStyle = "Power couple, loyal partnerships, generous relating, impressive bonding",
        communicationStrengths = listOf("Romantic expression", "Loyal communication", "Confident relating"),
        networkingApproach = "Partnership networks, couple connections, loyal collaborations, impressive relating",
        friendshipStyle = "Loyal to partner's friends, couple friendships, generous social bonds"
    )

    private fun leo8thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 8,

        strengths = listOf("Confident transformation", "Generous shared resources", "Dramatic depth", "Powerful intimacy"),
        challenges = listOf("Pride in crisis", "Control through drama", "Ego in depth", "Expensive shared resources"),
        motivations = listOf("Powerful transformation", "Impressive depth", "Generous sharing", "Recognized power"),
        talents = listOf("Crisis leadership", "Generous resource sharing", "Powerful presence", "Dramatic transformation"),
        coreTraits = listOf("Powerfully confident", "Generously deep", "Dramatically transformative", "Impressively intense"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through confident transformation and generous shared power",

        careerFields = listOf(
            "Entertainment finance", "Luxury investment", "Crisis management", "Transformation coaching",
            "Psychology", "Estate planning", "Power consulting", "Dramatic therapy"
        ),
        businessIdeas = listOf(
            "Transformation coaching empire",
            "Luxury investment firm",
            "Crisis leadership consulting",
            "Entertainment finance",
            "Power coaching business",
            "Dramatic therapy practice",
            "Impressive estate planning",
            "Generous resource management"
        ),
        workStyle = "Confident in crisis, generous with shared resources, dramatic transformation work",
        idealWorkEnvironment = "Power positions, impressive depth work, transformative roles, recognized intensity",
        leadershipStyle = "Leads through crisis with confidence and generous power sharing",

        loveStyle = "Passionate intimacy, generous sharing, loyal depth, dramatic connection",
        romanticNeeds = listOf("Deep loyalty", "Passionate intimacy", "Generous sharing", "Power balance", "Dramatic connection"),
        idealPartnerTraits = listOf("Loyal", "Generous", "Confident", "Deep", "Passionate", "Powerful"),
        relationshipChallenges = listOf("Power struggles", "Drama", "Pride in intimacy", "Control issues"),
        dealbreakers = listOf("Disloyalty in depth", "Stinginess with resources", "Weakness", "Betrayal"),

        moneyApproach = "Generous with shared resources, confident investing, luxury transformation expenses",
        incomeStreams = listOf(
            "Investment returns", "Shared ventures", "Crisis management", "Transformation coaching",
            "Entertainment finance", "Power consulting", "Impressive services"
        ),
        spendingTendencies = "Generous sharing, luxury transformation, impressive depth experiences, confident investing",
        wealthBuildingTips = listOf(
            "Build transformation business",
            "Create power consulting income",
            "Leverage crisis leadership",
            "Generous resource management"
        ),

        learningStyle = "Confident depth study, dramatic transformation learning, generous resource education",
        educationApproach = "Psychology, finance, transformation studies, power dynamics, crisis management",
        skillDevelopment = listOf("Crisis leadership", "Transformation skills", "Power intelligence", "Generous sharing"),
        mentalStrengths = listOf("Confident depth thinking", "Crisis clarity", "Transformation vision"),

        healthFocus = listOf("Reproductive health", "Elimination", "Heart health", "Deep vitality"),
        wellnessActivities = listOf(
            "Intense workouts", "Transformative yoga", "Passionate fitness", "Power exercise",
            "Heart-healthy intensity", "Dramatic movement", "Generous self-care"
        ),
        stressManagement = "Transformation work, crisis mastery, passionate expression, generous sharing",
        bodyAreas = listOf("Reproductive organs", "Colon", "Bladder", "Heart"),

        hobbySuggestions = listOf(
            "Transformation study", "Power dynamics", "Crisis hobbies", "Intense activities",
            "Generous sharing", "Dramatic depth", "Impressive intensity"
        ),
        creativeOutlets = listOf("Transformative art", "Power expression", "Dramatic depth", "Intense creativity"),
        leisureActivities = listOf("Deep experiences", "Transformation retreats", "Powerful activities", "Generous sharing"),

        lifeThemes = listOf("Confident transformation", "Generous power", "Dramatic depth", "Loyal intensity"),
        soulPurpose = "To transform confidently and share power generously through dramatic depth",
        karmaLessons = listOf("Humble transformation", "Sharing power equally", "Less control", "Vulnerable depth"),
        spiritualGifts = listOf("Transformation power", "Generous depth", "Crisis courage"),

        homeStyle = "Private luxury, impressive intimacy, generous sharing spaces, powerful ambiance",
        familyRole = "The crisis leader, transformation guide, generous sharer, powerful presence",
        domesticNeeds = listOf("Privacy", "Luxury", "Power spaces", "Impressive depth"),

        socialStyle = "Selective depth connections, powerful presence, generous intimate circles, loyal bonds",
        communicationStrengths = listOf("Confident depth", "Powerful expression", "Generous truth"),
        networkingApproach = "Power networks, transformation circles, generous depth connections, impressive intensity",
        friendshipStyle = "Loyal deep bonds, generous sharing, powerful friendships, transformative connections"
    )

    private fun leo9thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 9,

        strengths = listOf("Inspiring philosophy", "Confident beliefs", "Generous teaching", "Dramatic wisdom"),
        challenges = listOf("Pride in beliefs", "Dramatic philosophy", "Need for teaching recognition", "Know-it-all tendency"),
        motivations = listOf("Inspiring others", "Impressive wisdom", "Generous teaching", "Recognized philosophy"),
        talents = listOf("Motivational teaching", "Inspiring wisdom", "Confident philosophy", "Generous education"),
        coreTraits = listOf("Confidently wise", "Dramatically philosophical", "Generously teaching", "Impressively educated"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through inspiring wisdom and confident philosophy",

        careerFields = listOf(
            "Motivational speaking", "Teaching", "Publishing", "Travel entertainment",
            "Philosophy coaching", "Inspiring education", "Cultural leadership", "International entertainment"
        ),
        businessIdeas = listOf(
            "Motivational speaking empire",
            "Inspiring education platform",
            "Publishing company",
            "Travel entertainment business",
            "Philosophy coaching",
            "Cultural leadership consulting",
            "International creative ventures",
            "Inspiring content creation"
        ),
        workStyle = "Inspiring teaching, confident philosophy sharing, generous wisdom, dramatic education",
        idealWorkEnvironment = "Educational leadership, inspiring roles, international opportunities, recognition",
        leadershipStyle = "Inspires through teaching and generous wisdom sharing",

        loveStyle = "Seeks partner with impressive beliefs, generous philosophical exchange, inspiring romance",
        romanticNeeds = listOf("Shared philosophy", "Intellectual admiration", "Adventure together", "Inspiring partnership"),
        idealPartnerTraits = listOf("Wise", "Confident", "Educated", "Adventurous", "Inspiring", "Generous"),
        relationshipChallenges = listOf("Philosophy pride", "Teaching partner", "Know-it-all", "Dramatic beliefs"),
        dealbreakers = listOf("Closed-minded", "Uninspiring", "No philosophy", "Criticizing beliefs"),

        moneyApproach = "Earns through teaching, speaking, publishing, inspiring others, generous with knowledge",
        incomeStreams = listOf(
            "Speaking fees", "Teaching income", "Publishing royalties", "Travel income",
            "Coaching fees", "Educational products", "International ventures"
        ),
        spendingTendencies = "Spends on travel, education, impressive experiences, generous teaching tools",
        wealthBuildingTips = listOf(
            "Build speaking empire",
            "Create educational products",
            "Monetize inspiring wisdom",
            "Leverage confident teaching"
        ),

        learningStyle = "Inspiring education, confident study, generous learning, dramatic philosophy",
        educationApproach = "Advanced degrees, international study, inspiring subjects, philosophy, teaching credentials",
        skillDevelopment = listOf("Motivational speaking", "Teaching mastery", "Philosophy", "Inspiring wisdom"),
        mentalStrengths = listOf("Confident thinking", "Inspiring vision", "Generous wisdom"),

        healthFocus = listOf("Hips", "Thighs", "Liver", "Heart health", "Travel wellness"),
        wellnessActivities = listOf(
            "Adventure fitness", "Travel activities", "Inspiring movement", "Cultural exercise",
            "Heart-healthy adventure", "Generous wellness", "International activities"
        ),
        stressManagement = "Travel, teaching, inspiring others, philosophical study, generous sharing",
        bodyAreas = listOf("Hips", "Thighs", "Liver", "Sciatic nerve", "Heart"),

        hobbySuggestions = listOf(
            "Travel", "Teaching", "Philosophy study", "Cultural exploration",
            "Inspiring hobbies", "International activities", "Educational pursuits"
        ),
        creativeOutlets = listOf("Inspirational writing", "Teaching content", "Philosophy expression", "Cultural creativity"),
        leisureActivities = listOf("Travel", "Education", "Cultural events", "Inspiring experiences", "Generous teaching"),

        lifeThemes = listOf("Inspiring wisdom", "Confident philosophy", "Generous teaching", "Dramatic education"),
        soulPurpose = "To inspire and teach with confident, generous wisdom",
        karmaLessons = listOf("Humble teaching", "Learning from others", "Less philosophical drama", "Quiet wisdom"),
        spiritualGifts = listOf("Inspiring light", "Generous wisdom", "Confident truth"),

        homeStyle = "International decor, impressive library, cultural showcase, generous entertaining",
        familyRole = "The teacher, philosopher, inspiring educator, generous wisdom sharer",
        domesticNeeds = listOf("Library", "Travel memorabilia", "Impressive study", "Cultural items"),

        socialStyle = "Inspiring teacher, confident philosopher, generous educator, cultural leader",
        communicationStrengths = listOf("Inspiring speech", "Confident teaching", "Generous wisdom"),
        networkingApproach = "Educational circles, inspiring connections, international networks, teaching communities",
        friendshipStyle = "Inspiring friends, generous teaching, confident wisdom sharing, cultural bonds"
    )

    private fun leo10thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 10,

        strengths = listOf("Natural leadership", "Public charisma", "Creative career", "Impressive reputation", "Generous success"),
        challenges = listOf("Need for public recognition", "Career drama", "Pride", "Ego at work", "Status obsession"),
        motivations = listOf("Fame", "Recognition", "Career creativity", "Public admiration", "Impressive achievement"),
        talents = listOf("Leadership presence", "Public performance", "Creative career building", "Inspiring management"),
        coreTraits = listOf("Naturally authoritative", "Publicly charismatic", "Creatively successful", "Impressively ambitious"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through impressive career and public creative leadership",

        careerFields = listOf(
            "Entertainment executive", "Creative director", "CEO/President", "Celebrity",
            "Public figure", "Luxury brand leader", "Performing arts leadership", "Creative industries executive"
        ),
        businessIdeas = listOf(
            "Entertainment empire",
            "Creative production company",
            "Luxury brand business",
            "Celebrity agency",
            "Creative leadership firm",
            "Impressive consultancy",
            "Entertainment ventures",
            "Public brand building"
        ),
        workStyle = "Charismatic leader, creative visionary, needs public recognition, generous boss",
        idealWorkEnvironment = "Leadership role, public visibility, creative industry, impressive status, recognition",
        leadershipStyle = "Inspiring, generous, charismatic, leads with creative confidence and dramatic flair",

        loveStyle = "Career often showcased, seeks supportive partner for public life, generous with success",
        romanticNeeds = listOf("Career support", "Public loyalty", "Shared success", "Recognition respect"),
        idealPartnerTraits = listOf("Supportive", "Confident", "Loyal", "Impressive", "Understanding of public life"),
        relationshipChallenges = listOf("Work-life balance", "Career pride", "Public pressure", "Fame issues"),
        dealbreakers = listOf("Career sabotage", "Public disloyalty", "Embarrassment", "No ambition"),

        moneyApproach = "Earns through creative leadership, public work, entertainment, generous with success",
        incomeStreams = listOf(
            "Executive salary", "Creative work", "Entertainment", "Public appearances",
            "Brand partnerships", "Leadership fees", "Impressive ventures"
        ),
        spendingTendencies = "Luxury lifestyle, impressive image, generous giving, status symbols, public presentation",
        wealthBuildingTips = listOf(
            "Build entertainment empire",
            "Create personal brand",
            "Leverage public charisma",
            "Multiple creative income streams"
        ),

        learningStyle = "Leadership development, creative education, public skill-building, impressive credentials",
        educationApproach = "Executive education, creative degrees, leadership programs, impressive institutions",
        skillDevelopment = listOf("Executive presence", "Creative leadership", "Public speaking", "Brand building"),
        mentalStrengths = listOf("Creative vision", "Confident strategy", "Inspiring thinking"),

        healthFocus = listOf("Heart health", "Spine", "Back", "Stress from public pressure", "Burnout prevention"),
        wellnessActivities = listOf(
            "Executive fitness", "Public sports", "Creative movement", "Heart-healthy exercise",
            "Impressive wellness", "Social fitness", "Generous health practices"
        ),
        stressManagement = "Recognition, creative success, public admiration, generous leadership, celebration",
        bodyAreas = listOf("Knees (10th house)", "Bones", "Skin", "Heart (Leo)", "Spine"),

        hobbySuggestions = listOf(
            "Public hobbies", "Creative leadership", "Impressive pursuits", "Entertainment",
            "Luxury activities", "Generous projects", "Status activities"
        ),
        creativeOutlets = listOf("Public performance", "Creative leadership", "Brand building", "Entertainment"),
        leisureActivities = listOf("Luxury experiences", "Public events", "Creative entertainment", "Impressive activities"),

        lifeThemes = listOf("Creative leadership", "Public success", "Impressive achievement", "Generous fame"),
        soulPurpose = "To lead creatively and inspire through impressive public success",
        karmaLessons = listOf("Humble success", "Private life", "Service over recognition", "Sharing spotlight"),
        spiritualGifts = listOf("Inspiring leadership", "Creative authority", "Generous success"),

        homeStyle = "Impressive, status-conscious, luxury, entertaining-ready, creative showcase",
        familyRole = "The successful one, public figure, creative achiever, generous provider",
        domesticNeeds = listOf("Impressive space", "Status address", "Entertainment area", "Luxury"),

        socialStyle = "Public figure, impressive networking, generous connections, creative leadership presence",
        communicationStrengths = listOf("Public charisma", "Creative vision", "Inspiring leadership", "Confident authority"),
        networkingApproach = "High-level connections, entertainment industry, impressive presence, generous networking",
        friendshipStyle = "Loyal successful friends, generous connections, impressive circles, creative bonds"
    )

    private fun leo11thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 11,

        strengths = listOf("Loyal friendships", "Generous community", "Inspiring social goals", "Creative networking"),
        challenges = listOf("Need to be center of group", "Dramatic friendships", "Pride in social circles", "Attention in groups"),
        motivations = listOf("Social recognition", "Loyal friendships", "Impressive goals", "Generous community"),
        talents = listOf("Group leadership", "Loyal networking", "Inspiring friends", "Generous social vision"),
        coreTraits = listOf("Loyally social", "Generously friendly", "Confidently networked", "Dramatically communal"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through loyal friendships and generous community leadership",

        careerFields = listOf(
            "Community leadership", "Social media influence", "Group entertainment",
            "Networking", "Social causes", "Friendship coaching", "Community organizing"
        ),
        businessIdeas = listOf(
            "Social media empire",
            "Community entertainment",
            "Friendship coaching",
            "Networking platform",
            "Generous social ventures",
            "Group entertainment business",
            "Impressive community organization",
            "Social leadership consulting"
        ),
        workStyle = "Social leadership, loyal networking, generous community work, inspiring group efforts",
        idealWorkEnvironment = "Community-focused, social recognition, group projects, loyal teams",
        leadershipStyle = "Leads groups generously and loyally, inspires through social vision",

        loveStyle = "Seeks partner through social circles, loyal friend-lover, generous social life together",
        romanticNeeds = listOf("Social compatibility", "Loyal friendship", "Generous social life", "Impressive together"),
        idealPartnerTraits = listOf("Socially confident", "Loyal friend", "Generous", "Impressive", "Fun-loving"),
        relationshipChallenges = listOf("Friends vs partner", "Social time priority", "Group attention needs"),
        dealbreakers = listOf("Social embarrassment", "Disloyalty to friends", "Antisocial behavior", "Stinginess with friends"),

        moneyApproach = "Earns through social ventures, networking, community leadership, generous with friends",
        incomeStreams = listOf(
            "Social media", "Community business", "Networking income", "Group ventures",
            "Social leadership", "Friendship coaching", "Community entertainment"
        ),
        spendingTendencies = "Generous with friends, social activities, impressive group events, loyal giving",
        wealthBuildingTips = listOf(
            "Build social media presence",
            "Create community business",
            "Leverage loyal network",
            "Monetize group leadership"
        ),

        learningStyle = "Social learning, group study, generous knowledge sharing, inspiring education",
        educationApproach = "Group learning, social education, community study, leadership development",
        skillDevelopment = listOf("Social leadership", "Loyal networking", "Group inspiration", "Generous community building"),
        mentalStrengths = listOf("Social vision", "Group strategy", "Loyal thinking"),

        healthFocus = listOf("Ankles", "Calves", "Circulation", "Heart health", "Social stress"),
        wellnessActivities = listOf(
            "Group fitness", "Social sports", "Community wellness", "Loyal workout buddies",
            "Heart-healthy social activities", "Generous health sharing", "Impressive group activities"
        ),
        stressManagement = "Friend time, social recognition, generous community, loyal bonding, group celebration",
        bodyAreas = listOf("Ankles", "Calves", "Shins", "Circulatory system", "Heart"),

        hobbySuggestions = listOf(
            "Group activities", "Social hobbies", "Community service", "Friendship events",
            "Loyal bonding", "Impressive social pursuits", "Generous projects"
        ),
        creativeOutlets = listOf("Social creativity", "Group projects", "Community arts", "Generous expression"),
        leisureActivities = listOf("Friend gatherings", "Social events", "Community celebrations", "Loyal bonding", "Group fun"),

        lifeThemes = listOf("Loyal friendship", "Generous community", "Social leadership", "Impressive goals"),
        soulPurpose = "To lead social groups generously and inspire through loyal community building",
        karmaLessons = listOf("Sharing group spotlight", "Humble friendship", "Equal participation", "Less social drama"),
        spiritualGifts = listOf("Loyal heart", "Generous community spirit", "Social inspiration"),

        homeStyle = "Social gathering space, impressive for entertaining, generous hosting, community-oriented",
        familyRole = "The social connector, loyal friend, generous host, community leader",
        domesticNeeds = listOf("Party space", "Impressive entertaining", "Social areas", "Generous hosting capability"),

        socialStyle = "Life of the group, loyal friend, generous networker, inspiring social presence",
        communicationStrengths = listOf("Social charisma", "Loyal expression", "Generous communication", "Inspiring vision"),
        networkingApproach = "Generous connections, loyal networks, impressive social presence, community leadership",
        friendshipStyle = "Extremely loyal, generous friend, social leader, inspiring companion, dramatic bonding"
    )

    private fun leo12thHouse() = PlacementAttributes(
        planetName = "Sun",
        signName = "Leo",
        houseNumber = 12,

        strengths = listOf("Hidden creativity", "Generous compassion", "Spiritual confidence", "Private leadership"),
        challenges = listOf("Hidden pride", "Spiritual ego", "Secret need for recognition", "Unconscious drama"),
        motivations = listOf("Spiritual recognition", "Hidden creativity", "Private generosity", "Secret leadership"),
        talents = listOf("Behind-scenes creativity", "Generous compassion", "Spiritual inspiration", "Hidden confidence"),
        coreTraits = listOf("Secretly confident", "Spiritually creative", "Hidden generous", "Privately inspiring"),

        energyType = EnergyType.ACTIVE,
        expressionStyle = "Identity through hidden creativity and generous spiritual service",

        careerFields = listOf(
            "Spiritual counseling", "Creative healing", "Behind-scenes entertainment",
            "Retreat leadership", "Anonymous charity", "Spiritual performance", "Private coaching"
        ),
        businessIdeas = listOf(
            "Spiritual retreat center",
            "Creative healing practice",
            "Behind-scenes production",
            "Anonymous charity organization",
            "Spiritual coaching",
            "Private creative services",
            "Healing arts center",
            "Compassionate leadership consulting"
        ),
        workStyle = "Behind-scenes creative leadership, generous spiritual service, private inspiring work",
        idealWorkEnvironment = "Private creative spaces, spiritual settings, behind-scenes roles, compassionate work",
        leadershipStyle = "Leads spiritually from behind, inspires through hidden generosity",

        loveStyle = "Secret romantic, generous spiritual connection, private passion, hidden loyalty",
        romanticNeeds = listOf("Spiritual depth", "Private appreciation", "Hidden romance", "Compassionate understanding"),
        idealPartnerTraits = listOf("Spiritually aware", "Compassionate", "Understanding", "Private", "Generous"),
        relationshipChallenges = listOf("Hidden pride", "Secret drama", "Spiritual ego", "Unconscious need for attention"),
        dealbreakers = listOf("Spiritual harshness", "No compassion", "Public humiliation", "Disloyalty in private"),

        moneyApproach = "Earns through spiritual work, behind-scenes creativity, generous compassionate service",
        incomeStreams = listOf(
            "Spiritual counseling", "Creative healing", "Private coaching", "Retreat work",
            "Anonymous services", "Behind-scenes entertainment", "Compassionate consulting"
        ),
        spendingTendencies = "Generous spiritual giving, private luxury, hidden creativity, compassionate donations",
        wealthBuildingTips = listOf(
            "Build spiritual coaching practice",
            "Create healing business",
            "Monetize hidden creativity",
            "Leverage compassionate service"
        ),

        learningStyle = "Spiritual creative learning, private study, generous compassion development, hidden mastery",
        educationApproach = "Spiritual studies, creative healing, compassion training, private education",
        skillDevelopment = listOf("Spiritual creativity", "Compassionate service", "Hidden leadership", "Healing arts"),
        mentalStrengths = listOf("Spiritual confidence", "Compassionate vision", "Creative healing intelligence"),

        healthFocus = listOf("Feet", "Immune system", "Spiritual health", "Heart health", "Hidden vitality"),
        wellnessActivities = listOf(
            "Meditation", "Spiritual yoga", "Creative healing", "Private fitness",
            "Compassionate practices", "Heart-centered spirituality", "Generous self-care"
        ),
        stressManagement = "Spiritual practice, creative expression, generous service, private celebration, hidden creativity",
        bodyAreas = listOf("Feet", "Lymphatic system", "Immune system", "Heart"),

        hobbySuggestions = listOf(
            "Spiritual practice", "Private creativity", "Compassionate service", "Hidden arts",
            "Meditation", "Generous charity", "Healing hobbies", "Secret performance"
        ),
        creativeOutlets = listOf("Spiritual art", "Hidden creativity", "Compassionate expression", "Healing performance"),
        leisureActivities = listOf("Spiritual retreats", "Private creativity", "Generous service", "Hidden expression", "Meditation"),

        lifeThemes = listOf("Hidden creativity", "Spiritual generosity", "Private leadership", "Compassionate inspiration"),
        soulPurpose = "To inspire and heal through hidden creativity and generous spiritual service",
        karmaLessons = listOf("True humility", "Ego transcendence", "Selfless service", "Surrendering recognition"),
        spiritualGifts = listOf("Creative healing light", "Generous compassion", "Spiritual inspiration"),

        homeStyle = "Private sanctuary, spiritually creative, generous spaces, hidden luxury, meditative",
        familyRole = "The hidden healer, spiritual leader, generous servant, private creative",
        domesticNeeds = listOf("Privacy", "Creative space", "Spiritual environment", "Generous sanctuary"),

        socialStyle = "Very private, selective spiritual circles, generous compassion, hidden confidence",
        communicationStrengths = listOf("Spiritual inspiration", "Compassionate expression", "Healing words"),
        networkingApproach = "Spiritual circles, healing communities, behind-scenes connections, compassionate networks",
        friendshipStyle = "Few deep spiritual friends, generous hidden support, loyal compassionate bonds"
    )
}
