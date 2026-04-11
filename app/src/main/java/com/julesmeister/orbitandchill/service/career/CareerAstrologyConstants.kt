package com.julesmeister.orbitandchill.service.career

internal object CareerAstrologyConstants {

    // Moon Sign Career Analysis - Emotional security at work (simplified, actionable)
    val MOON_CAREER_INTERPRETATIONS = mapOf(
        "Aries" to MoonCareerData(
            emotionalNeeds = "You need freedom to make decisions quickly and see immediate results. Being able to act on your own ideas keeps you motivated.",
            workEnvironment = "fast-paced places where you can take charge and see your impact right away—startups, sales teams, or competitive environments",
            burnoutRisks = listOf("Bosses who micromanage every detail", "Waiting forever for decisions to get made", "Boring, repetitive work with no challenge"),
            idealAtmosphere = "Startup or fast-moving company where you get clear goals and the freedom to hit them your way"
        ),
        "Taurus" to MoonCareerData(
            emotionalNeeds = "You need steady paychecks, predictable schedules, and knowing exactly what's expected of you. Change stresses you out.",
            workEnvironment = "stable, comfortable workplaces with reliable coworkers and steady income—no sudden layoffs or chaos",
            burnoutRisks = listOf("Not knowing if you'll get paid on time", "Constantly changing procedures", "Unpredictable hours or schedule"),
            idealAtmosphere = "Established company with solid benefits, regular hours, and long-term job security"
        ),
        "Gemini" to MoonCareerData(
            emotionalNeeds = "You need variety throughout the day, interesting conversations, and new things to learn constantly. Sitting still bores you.",
            workEnvironment = "flexible, social workplaces with different tasks and lots of people to talk to—no day should be exactly the same",
            burnoutRisks = listOf("Doing the exact same task over and over", "Working alone all day with no one to talk to", "No chances to learn new skills"),
            idealAtmosphere = "Collaborative office where you can work on multiple projects and chat with different teams"
        ),
        "Cancer" to MoonCareerData(
            emotionalNeeds = "You need to feel like your team is family and that people actually care about you as a person, not just as a worker.",
            workEnvironment = "supportive, warm team culture where people check in on each other and celebrate personal milestones",
            burnoutRisks = listOf("Harsh criticism in front of others", "Cold, uncaring workplace where you're just a number", "No real friendships at work"),
            idealAtmosphere = "Tight-knit team where everyone looks out for each other and your boss knows your kid's name"
        ),
        "Leo" to MoonCareerData(
            emotionalNeeds = "You need recognition, creative freedom, and to feel proud of what you produce. Being invisible drains your energy.",
            workEnvironment = "places where your talents get noticed and celebrated—opportunities to shine and show what you can do",
            burnoutRisks = listOf("Nobody noticing your good work", "No chance to be creative or express yourself", "Working hard with zero appreciation"),
            idealAtmosphere = "Company that celebrates wins publicly and gives you room to put your personal stamp on your work"
        ),
        "Virgo" to MoonCareerData(
            emotionalNeeds = "You need to feel useful, see tangible results from your efforts, and perfect your skills over time. Messiness frustrates you.",
            workEnvironment = "organized settings where competence matters and quality gets noticed—systems that actually make sense",
            burnoutRisks = listOf("Chaos and disorganization everywhere", "Busywork that serves no real purpose", "Nobody appreciating your attention to detail"),
            idealAtmosphere = "Professional environment with clear procedures and managers who value quality over speed"
        ),
        "Libra" to MoonCareerData(
            emotionalNeeds = "You need peaceful relationships with coworkers, fair treatment, and a workplace that looks nice. Conflict wears you down fast.",
            workEnvironment = "collaborative, polite culture where people work together without drama and the office looks pleasant",
            burnoutRisks = listOf("Constant office drama and arguments", "Unfair treatment or favoritism", "Being isolated from your team"),
            idealAtmosphere = "Friendly workplace where collaboration matters more than competition and everyone gets heard"
        ),
        "Scorpio" to MoonCareerData(
            emotionalNeeds = "You need work that matters deeply, authentic relationships with colleagues, and privacy to focus intensely. Small talk drains you.",
            workEnvironment = "intense, committed culture where people dig deep into problems and loyalty goes both ways",
            burnoutRisks = listOf("Surface-level work with no real impact", "Backstabbing or broken trust", "No privacy or personal boundaries"),
            idealAtmosphere = "High-trust environment where you can focus deeply on meaningful projects with people who have your back"
        ),
        "Sagittarius" to MoonCareerData(
            emotionalNeeds = "You need freedom to explore, a bigger purpose behind your work, and chances to keep growing. Feeling trapped kills your motivation.",
            workEnvironment = "adventurous culture with opportunities to learn new things and possibly travel or work on global projects",
            burnoutRisks = listOf("Same routine every single day with no change", "Nowhere to grow or advance", "Bosses who control every little thing"),
            idealAtmosphere = "Company with a mission you believe in, opportunities to learn, and maybe even some travel"
        ),
        "Capricorn" to MoonCareerData(
            emotionalNeeds = "You need respect, clear signs of progress, and to feel like you're building something lasting. Recognition matters to you.",
            workEnvironment = "structured workplace with clear paths to promotion and titles that mean something—prestige matters",
            burnoutRisks = listOf("Working hard with no recognition", "Dead-end job with no way up", "Unprofessional or sloppy culture"),
            idealAtmosphere = "Respected organization where promotions are earned and your hard work gets you tangible status"
        ),
        "Aquarius" to MoonCareerData(
            emotionalNeeds = "You need to try new approaches, work on interesting problems, and feel like your work helps people or makes the world better.",
            workEnvironment = "progressive, open-minded culture that welcomes weird ideas and cares about making a difference",
            burnoutRisks = listOf("Rigid rules that make no sense", "Outdated methods nobody will update", "Work that serves no greater purpose"),
            idealAtmosphere = "Forward-thinking company that encourages innovation and actually contributes something positive to society"
        ),
        "Pisces" to MoonCareerData(
            emotionalNeeds = "You need creative freedom, compassion from coworkers, and work that feels meaningful on a soul level. Harsh environments crush you.",
            workEnvironment = "gentle, artistic culture where intuition matters as much as logic and creativity is valued",
            burnoutRisks = listOf("Harsh, rigid boundaries with no flexibility", "Impossible deadlines with no wiggle room", "No outlet for creativity or imagination"),
            idealAtmosphere = "Flexible, caring environment focused on helping people or creating something beautiful"
        )
    )

    data class MoonCareerData(
        val emotionalNeeds: String,
        val workEnvironment: String,
        val burnoutRisks: List<String>,
        val idealAtmosphere: String
    )

    // Saturn House Analysis - Obstacle and Mastery Zone (simplified, actionable)
    val SATURN_HOUSE_CAREER_THEMES = mapOf(
        1 to SaturnHouseData(
            earlyObstacle = "not feeling confident in yourself or your abilities early in your career",
            masteryZone = "You become a natural leader people trust—your early self-doubt turns into solid confidence",
            ageOfMastery = 42,
            trajectory = "By your early 40s, the confidence issues you had young become the reason people trust your leadership"
        ),
        2 to SaturnHouseData(
            earlyObstacle = "money stress and feeling like your work wasn't valued financially",
            masteryZone = "You become great at managing money and others come to you for financial advice",
            ageOfMastery = 38,
            trajectory = "By your late 30s, early money struggles turn into serious financial wisdom"
        ),
        3 to SaturnHouseData(
            earlyObstacle = "nervous about speaking up and difficulty getting your ideas across",
            masteryZone = "You become a skilled communicator and people respect your knowledge—great for teaching or writing",
            ageOfMastery = 40,
            trajectory = "By your early 40s, communication fears become communication strengths"
        ),
        4 to SaturnHouseData(
            earlyObstacle = "home life instability that made it hard to focus on career",
            masteryZone = "You become someone others turn to for advice on building security—for real estate, counseling, or family businesses",
            ageOfMastery = 44,
            trajectory = "By your mid-40s, early home challenges become expertise in creating stability"
        ),
        5 to SaturnHouseData(
            earlyObstacle = "scared to be creative or put yourself out there, fear of failure",
            masteryZone = "You develop serious creative discipline—your work has weight and authority in arts, design, or entertainment",
            ageOfMastery = 41,
            trajectory = "By your early 40s, creative blocks become creative mastery with real substance"
        ),
        6 to SaturnHouseData(
            earlyObstacle = "health issues or workplace problems that slowed you down early",
            masteryZone = "You become an expert at efficient systems, health, or specialized technical skills—great for healthcare, tech, or operations",
            ageOfMastery = 37,
            trajectory = "By your late 30s, early health or work struggles become expertise in wellness and efficiency"
        ),
        7 to SaturnHouseData(
            earlyObstacle = "difficult partnerships—business relationships that didn't work out",
            masteryZone = "You become excellent at managing partnerships and negotiating fair deals—great for law, consulting, or business development",
            ageOfMastery = 43,
            trajectory = "By your early 40s, early partnership problems become partnership expertise"
        ),
        8 to SaturnHouseData(
            earlyObstacle = "major setbacks or losses that shook your confidence—crisis or big changes",
            masteryZone = "You become someone who can handle crises and help others through transformation—great for therapy, finance, or emergency services",
            ageOfMastery = 45,
            trajectory = "By your mid-40s, early hard times become deep resilience and crisis management skills"
        ),
        9 to SaturnHouseData(
            earlyObstacle = "feeling limited by your education or background, wanting more than what was available",
            masteryZone = "You become a teacher, expert, or guide for others—your lived experience becomes your qualification",
            ageOfMastery = 46,
            trajectory = "By your mid-40s, early limitations become the experience that makes you a respected teacher"
        ),
        10 to SaturnHouseData(
            earlyObstacle = "career taking longer to get going than your peers, feeling behind",
            masteryZone = "You become a recognized authority in your field—your slow start becomes lasting credibility",
            ageOfMastery = 36,
            trajectory = "By your mid-30s, the slow start turns into solid, respected professional standing"
        ),
        11 to SaturnHouseData(
            earlyObstacle = "feeling like you didn't fit in anywhere, struggling to find your people",
            masteryZone = "You become a connector and community leader—great for network building, social media, or community organizing",
            ageOfMastery = 39,
            trajectory = "By your late 30s, early isolation becomes the ability to bring people together and lead groups"
        ),
        12 to SaturnHouseData(
            earlyObstacle = "working behind the scenes without recognition, or dealing with private fears",
            masteryZone = "You become a master of behind-the-scenes work—research, healing, institutions, or spiritual guidance",
            ageOfMastery = 48,
            trajectory = "By your late 40s, invisible early work becomes recognized deep expertise and wisdom"
        )
    )

    data class SaturnHouseData(
        val earlyObstacle: String,
        val masteryZone: String,
        val ageOfMastery: Int,
        val trajectory: String
    )

    // 11th House Career Analysis - Audience, Goals, Dreams (simplified, actionable)
    val HOUSE11_CAREER_THEMES = mapOf(
        "Aries" to House11Data(
            audience = "people who want to take action—athletes, entrepreneurs, people starting new things",
            platform = "bold leadership where you inspire people to get moving and take initiative",
            engagement = "direct, energetic communication that gets people excited about your cause",
            modernRelevance = "Great fit for: Startup founders, fitness coaches, personal development trainers, sales leaders"
        ),
        "Taurus" to House11Data(
            audience = "people who want stability, quality, and things that last—value seekers",
            platform = "building communities around quality, comfort, and reliability that people trust",
            engagement = "consistent, dependable presence that people can count on over time",
            modernRelevance = "Great fit for: Lifestyle brands, sustainable products, luxury goods, real estate, food businesses"
        ),
        "Gemini" to House11Data(
            audience = "people hungry for information, connections, and learning new things",
            platform = "sharing knowledge across multiple channels—writing, video, podcasts, social media",
            engagement = "active conversation, networking, and connecting people with ideas",
            modernRelevance = "Great fit for: Content creators, podcasters, educators, tech writers, social media managers"
        ),
        "Cancer" to House11Data(
            audience = "people seeking emotional support, family connections, and caring communities",
            platform = "safe, warm spaces where people feel at home and build real bonds",
            engagement = "deep personal connection and creating family-like community ties",
            modernRelevance = "Great fit for: Wellness communities, parenting blogs, healing practices, family services"
        ),
        "Leo" to House11Data(
            audience = "creative people, performers, and those looking for inspiration and fun",
            platform = "center stage where your creativity and personality entertains and motivates",
            engagement = "generous, heart-centered leadership that celebrates individual expression",
            modernRelevance = "Great fit for: Entertainers, artists, motivational speakers, creative directors, YouTubers"
        ),
        "Virgo" to House11Data(
            audience = "people looking for practical help, useful skills, and systems that work",
            platform = "educational communities focused on teaching helpful skills and practical knowledge",
            engagement = "detailed, useful content that genuinely improves people's daily lives",
            modernRelevance = "Great fit for: Productivity coaches, health experts, technical trainers, how-to content creators"
        ),
        "Libra" to House11Data(
            audience = "people seeking fairness, beauty, harmony, and working together well",
            platform = "bringing people together in partnership through elegant, diplomatic spaces",
            engagement = "balanced, beautiful communication that fosters cooperation and connection",
            modernRelevance = "Great fit for: Mediators, designers, relationship coaches, partnership facilitators, event planners"
        ),
        "Scorpio" to House11Data(
            audience = "people seeking transformation, depth, and real emotional truth",
            platform = "intense communities focused on healing, empowerment, and meaningful change",
            engagement = "deep commitment and guiding others through important life changes",
            modernRelevance = "Great fit for: Therapists, transformational coaches, investigative journalists, researchers"
        ),
        "Sagittarius" to House11Data(
            audience = "adventurers, truth-seekers, and people hungry to grow and explore",
            platform = "broad platforms that inspire growth, learning, and global connection",
            engagement = "inspiring, optimistic communication that opens people's minds",
            modernRelevance = "Great fit for: Travel bloggers, educators, publishers, mission-driven organizations, international business"
        ),
        "Capricorn" to House11Data(
            audience = "ambitious people seeking structure, success, and professional advancement",
            platform = "authoritative communities focused on achieving goals and building careers",
            engagement = "professional networking and mentorship that creates lasting success",
            modernRelevance = "Great fit for: Executive coaches, professional networks, career platforms, business mentors"
        ),
        "Aquarius" to House11Data(
            audience = "innovators, change-makers, and forward-thinking people",
            platform = "progressive platforms that challenge old ways and improve things for everyone",
            engagement = "visionary communication that brings people together around important causes",
            modernRelevance = "Great fit for: Tech founders, social activists, community organizers, future-thinkers, innovators"
        ),
        "Pisces" to House11Data(
            audience = "dreamers, artists, healers, and those seeking spiritual connection",
            platform = "compassionate, creative communities focused on helping people and inspiring dreams",
            engagement = "empathic, artistic expression that touches hearts and inspires imagination",
            modernRelevance = "Great fit for: Spiritual teachers, artists, healers, charity workers, musicians, filmmakers"
        )
    )

    data class House11Data(
        val audience: String,
        val platform: String,
        val engagement: String,
        val modernRelevance: String
    )

    // Part of Fortune House Career Interpretations (simplified, actionable)
    val PART_OF_FORTUNE_HOUSE_CAREER = mapOf(
        1 to "You shine when working for yourself and building your own brand—entrepreneurship, freelancing, or being the face of a company",
        2 to "Money management and building wealth comes naturally to you—finance, investing, business ownership, or anything involving resources",
        3 to "Communication is your money-maker—writing, teaching, social media, journalism, or any job where you share information",
        4 to "Home, family, and security are where you find success—real estate, home businesses, caregiving, or property management",
        5 to "Creativity and fun are your path to prosperity—arts, entertainment, working with kids, gaming, or anything joyful",
        6 to "Detailed, helpful work brings you success—healthcare, tech support, service industries, or mastering a specific skill",
        7 to "Partnerships and one-on-one relationships are your strength—counseling, law, business partnerships, or client services",
        8 to "Managing other people's resources is your forte—finance, therapy, insurance, crisis management, or transformation work",
        9 to "Teaching, travel, and big ideas lead to your success—academia, publishing, international business, or higher education",
        10 to "Public recognition and career achievement come naturally—leadership, management, executive roles, or being in the public eye",
        11 to "Your network and community connections bring fortune—social media, community organizing, group facilitation, or humanitarian work",
        12 to "Behind-the-scenes work suits you best—research, healing, institutions, hospitals, or spiritual/charitable organizations"
    )

    // Timing Layer Constants
    val SATURN_RETURN_AGES = listOf(29, 59, 88)
    val JUPITER_RETURN_INTERVAL = 12

    // Jupiter House Career Themes - Where expansion happens (simplified, actionable)
    val JUPITER_HOUSE_CAREER_THEMES = mapOf(
        1 to JupiterHouseData(
            interpretation = "Your career expands through self-driven initiatives. You grow when you take charge and put yourself out there—entrepreneurship, personal branding, or leadership roles where you're the face of the operation.",
            expansionAreas = listOf("Personal branding", "Entrepreneurship", "Leadership", "Self-employment"),
            keyInsight = "You find success when you bet on yourself and take initiative rather than waiting for opportunities to come to you."
        ),
        2 to JupiterHouseData(
            interpretation = "Money and resources multiply for you. Your career grows through financial expansion—raises, investments, building wealth, or working with valuable assets. You benefit from jobs with earning potential.",
            expansionAreas = listOf("Financial growth", "Wealth building", "Resource management", "High-income careers"),
            keyInsight = "Choose careers with clear paths to increased earnings—your luck flows through tangible financial growth."
        ),
        3 to JupiterHouseData(
            interpretation = "Communication and connections drive your career growth. You expand through writing, teaching, networking, and sharing ideas. Short trips and local connections bring opportunities.",
            expansionAreas = listOf("Writing", "Teaching", "Marketing", "Media", "Networking"),
            keyInsight = "Your career grows when you share what you know—consider content creation, courses, or building a professional network."
        ),
        4 to JupiterHouseData(
            interpretation = "Your foundation supports career success. Family, home, and roots play a role in your professional growth. Real estate or home-based businesses could be lucky for you.",
            expansionAreas = listOf("Real estate", "Home-based business", "Family business", "Property management"),
            keyInsight = "Stability at home creates career expansion—consider how your living situation and family connections support your work."
        ),
        5 to JupiterHouseData(
            interpretation = "Creativity and passion fuel your career growth. You expand through creative work, entertainment, teaching, or anything that brings joy. Taking creative risks pays off.",
            expansionAreas = listOf("Creative industries", "Entertainment", "Teaching", "Arts", "Children's work"),
            keyInsight = "Follow what excites you—your career luck comes from creative expression and taking joyful risks."
        ),
        6 to JupiterHouseData(
            interpretation = "Your daily work and skills become your growth area. You expand through mastering practical skills, health fields, or service work. Efficiency and helpfulness bring rewards.",
            expansionAreas = listOf("Healthcare", "Service industries", "Technical skills", "Wellness", "Daily operations"),
            keyInsight = "Success comes through consistent, helpful work—focus on becoming excellent at specific skills that help others."
        ),
        7 to JupiterHouseData(
            interpretation = "Partnerships expand your career. You grow through one-on-one relationships, client work, business partnerships, or collaborative ventures. Others bring you opportunities.",
            expansionAreas = listOf("Client services", "Business partnerships", "Consulting", "Counseling", "Legal work"),
            keyInsight = "Your career luck flows through relationships—focus on building strong partnerships and fair deals."
        ),
        8 to JupiterHouseData(
            interpretation = "Managing resources and transformation brings growth. You expand through handling other people's resources, crisis management, or deep transformative work. Big changes bring big rewards.",
            expansionAreas = listOf("Finance", "Investment", "Crisis management", "Therapy", "Research"),
            keyInsight = "You're comfortable with intensity and transformation—careers involving depth, power, or managing change suit you."
        ),
        9 to JupiterHouseData(
            interpretation = "Higher learning and exploration drive your career. You expand through education, travel, publishing, or broadening your horizons. International connections bring luck.",
            expansionAreas = listOf("Higher education", "Publishing", "Travel industry", "International business", "Teaching"),
            keyInsight = "Your career grows when you expand your mind—consider advanced degrees, publishing, or global opportunities."
        ),
        10 to JupiterHouseData(
            interpretation = "Career itself is your area of expansion. Your public reputation and professional standing grow naturally. Leadership roles and visible positions bring success. This is Jupiter's strongest house placement.",
            expansionAreas = listOf("Leadership", "Management", "Public roles", "Executive positions", "Career advancement"),
            keyInsight = "Jupiter in the 10th is excellent for career—your professional life naturally expands and brings recognition."
        ),
        11 to JupiterHouseData(
            interpretation = "Community and networks fuel your growth. You expand through groups, social causes, technology, and building communities. Friends and connections bring career opportunities.",
            expansionAreas = listOf("Community building", "Social media", "Technology", "Humanitarian work", "Networking"),
            keyInsight = "Your network is your net worth—careers involving groups, technology, or social impact bring expansion."
        ),
        12 to JupiterHouseData(
            interpretation = "Behind-the-scenes work and spiritual pursuits bring growth. You expand through research, healing, institutions, or spiritual work. Quiet effort leads to surprising rewards.",
            expansionAreas = listOf("Research", "Healing arts", "Institutional work", "Spiritual guidance", "Charity work"),
            keyInsight = "Success comes through serving others or working behind the scenes—don't underestimate quiet, meaningful work."
        )
    )

    data class JupiterHouseData(
        val interpretation: String,
        val expansionAreas: List<String>,
        val keyInsight: String
    )
}
