package com.julesmeister.orbitandchill.service.career

internal object CareerConstants {

    val PLANET_CAREER_KEYWORDS = mapOf(
        "Sun" to listOf("Leadership", "Management", "Public Relations", "Entertainment", "Government", "Content Creation"),
        "Moon" to listOf("Healthcare", "Hospitality", "Real Estate", "Nurturing Professions", "Food Industry", "Counseling", "Human Resources", "Animal Care"),
        "Mercury" to listOf("Writing", "Teaching", "Communications", "Tech", "Analytics", "Sales", "Insurance", "Content Creation", "Design", "Human Resources", "Podcasting"),
        "Venus" to listOf("Arts", "Design", "Fashion", "Beauty", "Diplomacy", "Finance", "Real Estate", "Insurance", "Food Industry", "Hospitality", "Animal Care", "Event Planning"),
        "Mars" to listOf("Entrepreneurship", "Engineering", "Sports", "Military", "Surgery", "Construction", "Sales", "Gaming"),
        "Jupiter" to listOf("Law", "Higher Education", "Publishing", "Travel", "Philanthropy", "Coaching", "Content Creation"),
        "Saturn" to listOf("Corporate", "Finance", "Architecture", "Administration", "Research", "Elder Care", "Insurance", "Surgery", "Project Management", "Sustainability", "Heritage"),
        "Uranus" to listOf("Technology", "Innovation", "Activism", "Science", "Aviation", "Astrology", "Analytics", "Design", "Entrepreneurship"),
        "Neptune" to listOf("Film", "Music", "Spirituality", "Healing", "Maritime", "Charity Work", "Content Creation", "Psychology", "Counseling", "Coaching"),
        "Pluto" to listOf("Psychology", "Investigation", "Mining", "Transformation", "Taxes", "Crisis Management", "Surgery", "Research", "Healthcare")
    )

    val ELEMENT_CAREER_TRAITS = mapOf(
        "Fire" to listOf(
            "Leadership", "Entrepreneurship", "Creative Direction", "Public Speaking",
            "Sales", "Entertainment", "Competitive Sports", "Politics"
        ),
        "Earth" to listOf(
            "Finance", "Medicine", "Engineering", "Agriculture", "Real Estate",
            "Architecture", "Project Management", "Quality Assurance"
        ),
        "Air" to listOf(
            "Technology", "Writing", "Public Relations", "Consulting", "Law",
            "Journalism", "Marketing", "Network Administration"
        ),
        "Water" to listOf(
            "Counseling", "Healing", "Art Therapy", "Social Work", "Marine Biology",
            "Non-profit", "Nursing", "Human Resources"
        )
    )

    val SIGN_FLAVORS = mapOf(
        "Aries" to "approached with initiative and pioneering spirit",
        "Taurus" to "handled with patience and steady determination",
        "Gemini" to "managed through communication and adaptability",
        "Cancer" to "nurtured with care and emotional intelligence",
        "Leo" to "pursued with creativity and confident self-expression",
        "Virgo" to "executed with precision and attention to detail",
        "Libra" to "balanced through harmony and diplomatic skill",
        "Scorpio" to "transformed through depth and strategic focus",
        "Sagittarius" to "expanded through vision and exploration",
        "Capricorn" to "built through discipline and long-term planning",
        "Aquarius" to "innovated through original thinking and collaboration",
        "Pisces" to "experienced through intuition and compassionate service"
    )

    val SIGN_STRENGTHS = mapOf(
        "Aries" to "bold initiative and courageous innovation",
        "Taurus" to "patient persistence and reliable expertise",
        "Gemini" to "versatile communication and adaptive thinking",
        "Cancer" to "nurturing leadership and emotional intelligence",
        "Leo" to "creative vision and charismatic presence",
        "Virgo" to "meticulous skill and helpful service",
        "Libra" to "diplomatic grace and balanced judgment",
        "Scorpio" to "strategic depth and transformative power",
        "Sagittarius" to "expansive vision and philosophical guidance",
        "Capricorn" to "disciplined ambition and authoritative mastery",
        "Aquarius" to "innovative thinking and humanitarian vision",
        "Pisces" to "intuitive creativity and compassionate service"
    )

    val SIGN_DEVELOPMENT = mapOf(
        "Aries" to "take bold initiative and embrace leadership challenges",
        "Taurus" to "build expertise gradually and demonstrate reliability",
        "Gemini" to "cultivate versatile skills and communication networks",
        "Cancer" to "develop nurturing leadership and emotional intelligence",
        "Leo" to "embrace creative visibility and mentor others",
        "Virgo" to "master specific skills and offer exceptional service",
        "Libra" to "build collaborative partnerships and diplomatic expertise",
        "Scorpio" to "develop strategic depth and transformational impact",
        "Sagittarius" to "expand through teaching, publishing, or global connections",
        "Capricorn" to "demonstrate mastery through patience and authority",
        "Aquarius" to "innovate within communities and embrace uniqueness",
        "Pisces" to "integrate creativity and compassion into professional service"
    )

    val CAREER_DESCRIPTIONS = mapOf(
        "Management" to "Team Lead • Supervisor • Assistant Manager • Project Manager • Operations Manager • General Manager • Director",
        "Entrepreneurship" to "Building something from nothing, taking calculated risks",
        "Engineering" to "Applying analytical skills to solve practical problems",
        "Medicine" to "Healing and caring for others' physical wellbeing",
        "Finance" to "Bookkeeping • Junior Accounting • Financial Analysis • Tax Preparation • Investment Advisory • Auditing",
        "Technology" to "Working with digital systems, coding, or technical innovation",
        "Writing" to "Content Writing • Technical Writing • Copywriting • Journalism • Reporting • Editing • Publishing • Screenwriting",
        "Teaching" to "K-12 Teaching • Higher Education • Professor • Curriculum Design • Corporate Training • Instructional Design",
        "Arts" to "Creative expression through visual or performing arts",
        "Design" to "Creating aesthetic and functional solutions",
        "Counseling" to "Career Counseling • School Counseling • Marriage Therapy • Rehabilitation • Mental Health Support",
        "Law" to "Working within legal systems and justice",
        "Research" to "Investigating questions and discovering new knowledge",
        "Sales" to "Sales Associate • Account Executive • Business Development • Customer Success • Territory Sales",
        "Architecture" to "Building Design • Urban Planning • Landscape Architecture • Interior Design • Architectural Engineering • Construction Planning",
        "Administration" to "Keeping organizations running smoothly through systems and processes",
        "Elder Care" to "Supporting and advocating for older adults",
        "Agriculture" to "Working with land, food systems, and natural resources",
        "Real Estate" to "Real Estate Agent • Property Management • Real Estate Development • Appraisal • Mortgage Brokering",
        "Project Management" to "Coordinating complex projects from start to finish",
        "Quality Assurance" to "Ensuring standards and excellence in products or services",
        "Corporate" to "Working within established business structures and organizations",
        "Higher Education" to "Advanced learning, research, and academic environments",
        "Publishing" to "Sharing knowledge through books, media, and digital platforms",
        "Travel" to "Exploring the world through tourism, transportation, or cultural exchange",
        "Philanthropy" to "Directing resources toward social good and charitable causes",
        "Coaching" to "Career Coaching • Wellness Coaching • Performance Coaching • Skills Coaching • Executive Coaching",
        "Sports" to "Physical performance, competition, and athletic pursuits",
        "Military" to "Service, discipline, and strategic defense",
        "Surgery" to "Precise medical intervention and healing through procedure",
        "Construction" to "Building physical structures and infrastructure",
        "Innovation" to "Creating new solutions and disrupting old ways",
        "Science" to "Systematic study and discovery of how things work",
        "Aviation" to "Flight, aerospace, and air transportation",
        "Astrology" to "Understanding cosmic patterns and their meaning",
        "Film" to "Visual storytelling and cinematic art",
        "Music" to "Creating and performing sound and rhythm",
        "Spirituality" to "Exploring meaning, purpose, and transcendence",
        "Healing" to "Restoring wellness through various therapeutic modalities",
        "Maritime" to "Ocean-related work and water-based industries",
        "Charity Work" to "Direct service to those in need",
        "Psychology" to "Understanding human behavior and mental processes",
        "Investigation" to "Uncovering truth and solving mysteries",
        "Mining" to "Extracting resources from the earth",
        "Transformation" to "Facilitating change and personal growth",
        "Taxes" to "Navigating financial regulations and obligations",
        "Crisis Management" to "Handling emergencies and high-stakes situations",
        "Gaming" to "Competitive esports • Game development • Testing • Community management • Tournament organizing",
        "Sustainability" to "Solar • Wind energy • Environmental consulting • Green building • Conservation",
        "Animal Care" to "Dog training • Pet grooming • Veterinary tech • Animal behavior • Zookeeping",
        "Event Planning" to "Wedding planning • Event coordination • Conferences • Festivals • Venue management",
        "Heritage" to "Library science • Archiving • Archaeology • Museum curation • Historical preservation",
        "Podcasting" to "Audio production • Show hosting • Voice acting • Content editing • Sound engineering",
        "Marketing" to "Digital Marketing • Brand Marketing • Content Marketing • Social Media • Product Marketing • Growth",
        "Communications" to "Corporate Communications • Internal Communications • Speechwriting • Media Relations • Messaging",
        "Public Relations" to "Public Relations • Media Relations • Crisis Communications • Reputation Management • Brand Ambassador",
        "Content Creation" to "YouTuber • Vlogger • Content Creator • Social Media Influencer • Twitch Streamer • Performer • Event Production"
    )

    val SPECIFIC_CAREER_MAPPINGS = mapOf(
        "Management" to listOf("Manager"),
        "Entrepreneurship" to listOf("Freelancer", "Small Business Owner", "Startup Founder", "E-commerce Seller", "Solopreneur"),
        "Engineering" to listOf("Engineer"),
        "Medicine" to listOf("Physician"),
        "Healthcare" to listOf("Nurse", "Physical Therapist", "Dentist", "Pharmacist", "Medical Technician"),
        "Finance" to listOf("Accountant"),
        "Insurance" to listOf("Insurance Agent", "Insurance Broker", "Claims Adjuster", "Underwriter", "Risk Manager"),
        "Technology" to listOf("Junior Developer", "Software Developer", "Data Analyst", "Systems Analyst", "Technical Lead"),
        "Tech" to listOf("Help Desk Technician", "IT Support", "Network Technician", "Web Developer", "Database Administrator"),
        "Writing" to listOf("Writer"),
        "Teaching" to listOf("Educator"),
        "Arts" to listOf("Artist"),
        "Design" to listOf("Designer"),
        "Counseling" to listOf("Counselor"),
        "Law" to listOf("Lawyer", "Paralegal", "Legal Assistant", "Compliance Officer", "Contract Specialist"),
        "Research" to listOf("Researcher"),
        "Sales" to listOf("Sales Representative"),
        "Architecture" to listOf("Architect"),
        "Real Estate" to listOf("Real Estate Professional"),
        "Corporate" to listOf("Administrative Assistant", "Office Coordinator", "Business Analyst", "Operations Specialist", "Process Specialist"),
        "Higher Education" to listOf("Professor", "Dean", "Research Fellow", "Academic Advisor", "University Administrator"),
        "Publishing" to listOf("Editor", "Publisher", "Literary Agent", "Production Editor", "Digital Content Manager"),
        "Travel" to listOf("Travel Agent", "Tour Operator", "Hospitality Specialist", "Flight Attendant", "Travel Photographer"),
        "Coaching" to listOf("Coach"),
        "Sports" to listOf("Athlete", "Coach"),
        "Military" to listOf("Officer", "Defense Contractor", "Military Strategist", "Logistics Coordinator", "Intelligence Analyst"),
        "Surgery" to listOf("Surgeon", "Surgical Nurse", "Anesthesiologist", "Surgical Technician", "Surgical Coordinator"),
        "Construction" to listOf("Site Supervisor", "Contractor", "Estimator", "Safety Inspector", "Trade Specialist"),
        "Innovation" to listOf("Product Innovator", "Technology Scout", "Design Strategist", "R&D Specialist"),
        "Science" to listOf("Scientist", "Researcher", "Field Researcher", "Science Communicator", "Biotech Specialist"),
        "Aviation" to listOf("Commercial Pilot", "Air Traffic Controller", "Aircraft Mechanic", "Aviation Safety Inspector", "Flight Instructor"),
        "Astrology" to listOf("Astrologer", "Metaphysical Counselor", "Spiritual Advisor", "Esoteric Teacher", "Intuitive Guide"),
        "Film" to listOf("Film Director", "Cinematographer", "Film Editor", "Producer", "Screenwriter"),
        "Music" to listOf("Musician", "Music Producer", "Composer", "Sound Engineer", "Music Teacher"),
        "Spirituality" to listOf("Spiritual Teacher", "Meditation Instructor", "Mindfulness Coach", "Yoga Instructor", "Retreat Leader"),
        "Healing" to listOf("Energy Healer", "Massage Therapist", "Holistic Practitioner", "Wellness Director", "Alternative Medicine"),
        "Psychology" to listOf("Psychologist", "Psychiatrist", "Behavioral Analyst", "Industrial Psychologist", "Criminal Profiler"),
        "Investigation" to listOf("Private Investigator", "Detective", "Forensic Analyst", "Fraud Examiner", "Insurance Investigator"),
        "Analytics" to listOf("Analyst"),
        "Communications" to listOf("Communications Specialist"),
        "Marketing" to listOf("Marketer"),
        "Public Relations" to listOf("PR Specialist"),
        "Consulting" to listOf("Management Advisor", "Strategy Specialist", "Business Analyst", "Process Consultant", "Operations Advisor"),
        "Content Creation" to listOf("Creator"),
        "Government" to listOf("Policy Analyst", "Government Relations", "Public Administrator", "Diplomat", "Legislative Aide"),
        "Politics" to listOf("Campaign Manager", "Legislative Aide", "Policy Director", "Lobbyist", "Public Affairs"),
        "Social Work" to listOf("Social Worker", "Case Manager", "Community Organizer", "Child Welfare Specialist", "Clinical Social Worker"),
        "Non-profit" to listOf("Program Coordinator", "Grant Writer", "Volunteer Coordinator", "Community Liaison", "Outreach Specialist"),
        "Human Resources" to listOf("HR Assistant", "Recruiter", "HR Generalist", "Training Coordinator", "Benefits Specialist"),
        "Nursing" to listOf("Registered Nurse", "Nurse Practitioner", "ICU Nurse", "Surgical Nurse", "Nurse Educator"),
        "Hospitality" to listOf("Event Planner", "Concierge", "Front Desk", "Guest Services", "Catering Coordinator"),
        "Food Industry" to listOf("Chef", "Restaurant Owner", "Food Scientist", "Nutritionist", "Catering Coordinator"),
        "Network Administration" to listOf("Network Technician", "Systems Administrator", "Security Analyst", "IT Coordinator", "Cloud Specialist"),
        "Marine Biology" to listOf("Marine Biologist", "Oceanographer", "Aquarium Specialist", "Fisheries Specialist", "Coastal Planner"),
        "Creative Direction" to listOf("Creative Lead"),
        "Public Speaking" to listOf("Keynote Speaker", "Motivational Speaker", "Corporate Trainer", "TED Speaker", "Conference Host"),
        "Competitive Sports" to listOf("Professional Athlete", "Coach", "Sports Psychologist", "Talent Scout", "Sports Marketer"),
        "Quality Assurance" to listOf("Quality Specialist", "QA Analyst", "Test Lead", "Compliance Officer", "Process Auditor"),
        "Nurturing Professions" to listOf("Childcare Provider", "Elder Care Specialist", "Nurse", "Social Worker", "Family Therapist"),
        "Mining" to listOf("Mine Operator", "Geologist", "Mine Safety Inspector", "Extraction Specialist", "Environmental Compliance"),
        "Crisis Management" to listOf("Crisis Responder", "Emergency Coordinator", "Risk Analyst", "Business Continuity Specialist", "Security Specialist"),
        "Activism" to listOf("Advocate", "Community Organizer", "Policy Researcher", "Grassroots Coordinator", "Movement Builder"),
        "Transformation" to listOf("Change Management", "Organizational Development", "Rehabilitation Specialist", "Turnaround Manager", "Process Improvement"),
        "Philanthropy" to listOf("Grantmaker", "Donor Relations", "Philanthropic Advisor", "Impact Specialist", "Foundation Staff"),
        "Maritime" to listOf("Ship Captain", "Port Specialist", "Marine Surveyor", "Naval Architect", "Shipping Logistics Specialist"),
        "Charity Work" to listOf("Program Staff", "Field Coordinator", "Disaster Relief Worker", "Fundraising Specialist", "Community Outreach"),
        "Administration" to listOf("Office Coordinator", "Executive Assistant", "Administrative Staff", "Operations Specialist", "Facilities Specialist"),
        "Diplomacy" to listOf("Diplomat", "Negotiation Specialist", "International Relations", "Protocol Officer", "Ambassador"),
        "Beauty" to listOf("Cosmetologist", "Esthetician", "Stylist", "Beauty Brand Founder", "Makeup Artist"),
        "Fashion" to listOf("Fashion Designer", "Stylist", "Fashion Buyer", "Merchandise Specialist", "Fashion Editor"),
        "Surgery" to listOf("Surgeon"),
        "Elder Care" to listOf("Geriatric Care Manager", "Nursing Home Administrator", "Senior Services Coordinator", "Gerontologist", "Elder Advocate"),
        "Gaming" to listOf("Esports Player", "Game Developer", "Game Tester", "Community Manager", "Tournament Organizer"),
        "Sustainability" to listOf("Solar Technician", "Wind Turbine Tech", "Sustainability Consultant", "Environmental Compliance", "Green Building Specialist"),
        "Animal Care" to listOf("Dog Trainer", "Pet Groomer", "Veterinary Tech", "Animal Behaviorist", "Zookeeper"),
        "Event Planning" to listOf("Wedding Planner", "Event Coordinator", "Conference Planner", "Festival Organizer", "Venue Manager"),
        "Heritage" to listOf("Librarian", "Archivist", "Archaeologist", "Museum Curator", "Preservation Specialist"),
        "Podcasting" to listOf("Podcast Producer", "Audio Engineer", "Show Host", "Content Editor", "Voice Actor")
    )

    val SPECIFIC_CAREER_DESCRIPTIONS = mapOf(
        "Software Engineer" to "Design and build applications, systems, and software solutions",
        "Data Scientist" to "Analyze complex data to uncover insights and drive decisions",
        "Product Manager" to "Lead product development from vision to launch",
        "UX Designer" to "Create intuitive and engaging user experiences",
        "Startup Founder" to "Build and scale new businesses from the ground up",
        "CEO" to "Lead organizations and set strategic direction",
        "Doctor" to "Diagnose and treat medical conditions",
        "Nurse" to "Provide essential patient care and medical support",
        "Lawyer" to "Represent clients and navigate legal systems",
        "Teacher" to "Educate and inspire students of all ages",
        "Management Advisor" to "Guide businesses on leadership, team structure, and organizational growth",
        "Strategy Specialist" to "Help companies plan long-term direction and competitive positioning",
        "Process Consultant" to "Improve how teams work—operations, workflows, and efficiency",
        "Business Analyst" to "Bridge data and decisions: IT, finance, operations, or market analysis",
        "Operations Advisor" to "Optimize daily business operations and resource management",
        "Investment Advisor" to "Guide clients on financial planning and investment decisions",
        "Marketing Manager" to "Drive brand awareness and customer acquisition across channels",
        "Research Scientist" to "Conduct experiments and advance knowledge",
        "Psychologist" to "Study mental processes and help people thrive",
        "Artist" to "Create visual, performing, or written works",
        "Architect" to "Design buildings and structures that shape our world",
        "Journalist" to "Report news and tell compelling stories",
        "Chef" to "Create culinary experiences and manage kitchens",
        "Entrepreneur" to "Identify opportunities and build successful ventures",
        "Insurance Agent" to "Help people protect their assets and plan for the unexpected",
        "Insurance Broker" to "Find the best coverage for clients across multiple providers",
        "Claims Adjuster" to "Investigate and settle insurance claims fairly",
        "Underwriter" to "Evaluate risk and decide what insurance policies to offer",
        "YouTuber" to "Create video content and build an audience around your passion",
        "Vlogger" to "Share your daily life and experiences through video storytelling",
        "Content Creator" to "Make engaging content—video, photos, writing—for online audiences",
        "Social Media Influencer" to "Build a following and partner with brands you believe in",
        "Twitch Streamer" to "Entertain live audiences through gaming, art, or conversation",
        "Coach" to "Career Coaching • Wellness Coaching • Performance Coaching • Skills Coaching • Executive Coaching",
        "Counselor" to "Career Counseling • School Counseling • Marriage & Family Therapy • Rehabilitation • Mental Health Support",
        "Designer" to "UX Design • Product Design • Interior Design • Fashion Design • Industrial Design • Graphic Design",
        "Artist" to "Visual Arts • Illustration • Fine Art • Digital Art • Gallery Curation • Art Direction",
        "Analyst" to "Data Analysis • Business Intelligence • Marketing Analytics • Financial Analysis • Risk Analysis • Systems Analysis",
        "Manager" to "Team Lead • Supervisor • Assistant Manager • Project Manager • Operations Manager • General Manager • Director",
        "Writer" to "Content Writing • Technical Writing • Copywriting • Journalism • Reporting • Editing • Publishing • Screenwriting",
        "Engineer" to "Software Engineering • Mechanical Engineering • Electrical Engineering • Civil Engineering • Systems Architecture",
        "Physician" to "General Practice • Surgery • Internal Medicine • Pediatrics • Psychiatry • Emergency Medicine",
        "Researcher" to "Scientific Research • Lab Research • Clinical Research • Field Research • Data Research • Biotech Research",
        "Surgeon" to "Cardiac Surgery • Neurosurgery • Orthopedic Surgery • Plastic Surgery • General Surgery • Trauma Surgery",
        "Educator" to "K-12 Teaching • Higher Education • Professor • Curriculum Design • Corporate Training • Instructional Design",
        "Accountant" to "Bookkeeping • Junior Accounting • Financial Analysis • Tax Preparation • Investment Advisory • Auditing",
        "Sales Representative" to "Sales Associate • Account Executive • Business Development • Customer Success • Territory Sales",
        "Marketer" to "Digital Marketing • Brand Marketing • Content Marketing • Social Media • Product Marketing • Growth",
        "PR Specialist" to "Public Relations • Media Relations • Crisis Communications • Reputation Management • Brand Ambassador",
        "Communications Specialist" to "Corporate Communications • Internal Communications • Speechwriting • Media Relations • Messaging",
        "Creative Lead" to "Creative Direction • Art Direction • Brand Creative • Content Direction • Visual Direction",
        "Architect" to "Building Design • Urban Planning • Landscape Architecture • Interior Design • Architectural Engineering • Construction Planning",
        "Real Estate Professional" to "Real Estate Agent • Property Management • Real Estate Development • Appraisal • Mortgage Brokering",
        "Creator" to "YouTuber • Vlogger • Content Creator • Social Media Influencer • Twitch Streamer • Performer • Event Production"
    )

    val WORK_STYLES = mapOf(
        "Initiator" to WorkStyle(
            description = "You excel at starting projects, taking risks, and inspiring others to action. Fast-paced environments where you can lead and create energize you.",
            idealRoles = listOf("Founder", "Director", "Sales Lead", "Project Initiator", "Team Captain")
        ),
        "Builder" to WorkStyle(
            description = "You thrive when creating tangible results through steady effort. Reliable, patient, and methodical, you're the foundation others depend on.",
            idealRoles = listOf("Operations Manager", "Financial Analyst", "Engineer", "Quality Assurance", "Project Manager")
        ),
        "Thinker" to WorkStyle(
            description = "Your mind is your greatest asset. You need intellectual stimulation, variety, and opportunities to solve complex problems through analysis.",
            idealRoles = listOf("Strategist", "Consultant", "Developer", "Writer", "Researcher")
        ),
        "Nurturer" to WorkStyle(
            description = "You work best when emotionally connected to your purpose. Creating meaning, supporting others, and working with depth fulfills you.",
            idealRoles = listOf("Counselor", "HR Specialist", "Caregiver", "Artist", "Healer")
        ),
        "Adapter" to WorkStyle(
            description = "You adapt your style to the situation, drawing on multiple strengths as needed.",
            idealRoles = listOf("Generalist", "Coordinator", "Facilitator")
        )
    )

    data class WorkStyle(
        val description: String,
        val idealRoles: List<String>
    )

    // NEW: Sign Work Preferences - Signs that prefer flexible/non-traditional work vs structured/traditional
    val SIGN_WORK_PREFERENCES = mapOf(
        // Signs that HATE rigid 9-5, routine, micromanagement
        "Aries" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs freedom, hates routine"
        ),
        "Taurus" to SignWorkPreference(
            prefersFlexible = false,
            prefersIndependence = false,
            hatesRoutine = false,
            hatesMicromanagement = false,
            description = "needs stability, predictability"
        ),
        "Gemini" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs variety, hates same routine"
        ),
        "Cancer" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = false,
            hatesRoutine = false,
            hatesMicromanagement = false,
            description = "needs emotional connection, gentle environment"
        ),
        "Leo" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs creativity, recognition, hates being invisible"
        ),
        "Virgo" to SignWorkPreference(
            prefersFlexible = false,
            prefersIndependence = false,
            hatesRoutine = false,
            hatesMicromanagement = false,
            description = "needs structure, clear expectations"
        ),
        "Libra" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = false,
            hatesRoutine = false,
            hatesMicromanagement = false,
            description = "needs collaboration, balanced environment"
        ),
        "Scorpio" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs autonomy, depth, hates superficial work"
        ),
        "Sagittarius" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs freedom to explore, hates being trapped"
        ),
        "Capricorn" to SignWorkPreference(
            prefersFlexible = false,
            prefersIndependence = false,
            hatesRoutine = false,
            hatesMicromanagement = false,
            description = "needs structure, hierarchy, clear advancement"
        ),
        "Aquarius" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = true,
            description = "needs innovation, hates conformity and rigid rules"
        ),
        "Pisces" to SignWorkPreference(
            prefersFlexible = true,
            prefersIndependence = true,
            hatesRoutine = true,
            hatesMicromanagement = false,
            description = "needs creative freedom, hates harsh environments"
        )
    )

    data class SignWorkPreference(
        val prefersFlexible: Boolean,
        val prefersIndependence: Boolean,
        val hatesRoutine: Boolean,
        val hatesMicromanagement: Boolean,
        val description: String
    )

    // Career work environment characteristics - for sign conflict detection
    val CAREER_WORK_ENVIRONMENT = mapOf(
        // Rigid 9-5, corporate, routine-heavy careers
        "Corporate" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = true),
        "Administration" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = false),
        "Finance" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = false),
        "Accounting" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = false),
        "Management" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Quality Assurance" to CareerEnvironment(rigid9to5 = false, routineHeavy = true, micromanagement = false),
        "Project Management" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),

        // Flexible, independent careers
        "Entrepreneurship" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Creator" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Writer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Artist" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Designer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Freelancer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Consulting" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Coaching" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Counseling" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),

        // Gig economy / variable
        "Real Estate Professional" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Sales Representative" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Travel" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Gaming" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Event Planning" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),

        // Consolidated specific careers - Rigid/Traditional (Earth signs prefer, Fire/Air/Water may conflict)
        "Manager" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Accountant" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = false),
        "Architect" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Surgeon" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = true),
        "Physician" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = true),
        "Nurse" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = true),
        "Educator" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Lawyer" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Engineer" to CareerEnvironment(rigid9to5 = true, routineHeavy = false, micromanagement = false),
        "Scientist" to CareerEnvironment(rigid9to5 = false, routineHeavy = true, micromanagement = false),
        "Researcher" to CareerEnvironment(rigid9to5 = false, routineHeavy = true, micromanagement = false),
        "Analyst" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = false),
        "Administrator" to CareerEnvironment(rigid9to5 = true, routineHeavy = true, micromanagement = true),
        "Insurance Agent" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Marketer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),

        // Consolidated specific careers - Flexible/Independent (Fire/Air/Water prefer, Earth may conflict)
        "Creator" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Writer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Artist" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Designer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Coach" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Counselor" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Freelancer" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Entrepreneur" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Consultant" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "PR Specialist" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Communications Specialist" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false),
        "Creative Lead" to CareerEnvironment(rigid9to5 = false, routineHeavy = false, micromanagement = false)
    )

    data class CareerEnvironment(
        val rigid9to5: Boolean,
        val routineHeavy: Boolean,
        val micromanagement: Boolean
    )

    // NEW: Moon Sign Career Analysis - Emotional security at work (simplified, actionable)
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

    // NEW: Saturn House Analysis - Obstacle and Mastery Zone (simplified, actionable)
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

    // NEW: 11th House Career Analysis - Audience, Goals, Dreams (simplified, actionable)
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

    // NEW: Part of Fortune House Career Interpretations (simplified, actionable)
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

    // NEW: Timing Layer Constants
    val SATURN_RETURN_AGES = listOf(29, 59, 88)
    val JUPITER_RETURN_INTERVAL = 12

    // NEW: Jupiter House Career Themes - Where expansion happens (simplified, actionable)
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
