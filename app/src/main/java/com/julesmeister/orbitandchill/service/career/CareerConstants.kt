package com.julesmeister.orbitandchill.service.career

/**
 * Core career constants for planet keywords, element traits, sign characteristics,
 * and career descriptions/mappings.
 *
 * For work style constants, see: CareerWorkStyleConstants.kt
 * For environment constants, see: CareerEnvironmentConstants.kt
 * For astrology constants (Moon, Saturn, 11th House, Jupiter, Part of Fortune), see: CareerAstrologyConstants.kt
 */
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
        "Creator" to "YouTuber • Vlogger • Content Creator • Social Media Influencer • Twitch Streamer • Performer • Event Production",

        // Innovation & Strategy
        "Product Innovator" to "Develop breakthrough products and bring new ideas to market",
        "Technology Scout" to "Identify emerging technologies and trends before they go mainstream",
        "Design Strategist" to "Blend design thinking with business strategy to solve complex problems",
        "R&D Specialist" to "Research and develop new products, processes, or technologies",

        // Government & Diplomacy
        "Diplomat" to "Represent national interests and negotiate international agreements",
        "Policy Analyst" to "Research and analyze policies to guide government decisions",
        "Government Relations" to "Navigate regulatory landscapes and build public-sector partnerships",
        "Public Administrator" to "Manage public programs and ensure effective government services",
        "Legislative Aide" to "Support lawmakers with research, policy analysis, and constituent services",

        // Hospitality & Food
        "Catering Coordinator" to "Plan and execute food service for events and gatherings",
        "Event Planner" to "Design and coordinate memorable events and celebrations",
        "Concierge" to "Provide exceptional service and personalized recommendations to guests",
        "Front Desk" to "Welcome guests and manage hospitality operations",
        "Guest Services" to "Ensure visitor satisfaction and resolve accommodation needs",

        // Fashion & Beauty
        "Stylist" to "Create visual looks and guide fashion or image choices for clients",
        "Fashion Designer" to "Design clothing and accessories that define style trends",
        "Fashion Buyer" to "Select merchandise that defines retail offerings and trends",
        "Merchandise Specialist" to "Plan product displays and optimize retail presentation",
        "Fashion Editor" to "Curate fashion content and set editorial direction",
        "Cosmetologist" to "Provide professional beauty treatments and skincare services",
        "Esthetician" to "Specialize in skin care, facials, and beauty treatments",
        "Beauty Brand Founder" to "Create and build cosmetic or skincare product lines",
        "Makeup Artist" to "Transform appearances through professional makeup artistry",

        // Technology & Data
        "Junior Developer" to "Write code and build features under senior guidance",
        "Software Developer" to "Create applications and software solutions",
        "Data Analyst" to "Transform raw data into actionable business insights",
        "Systems Analyst" to "Bridge business needs with technical system requirements",
        "Technical Lead" to "Guide development teams and make architectural decisions",
        "Help Desk Technician" to "Solve technical problems and support end users",
        "IT Support" to "Maintain technology systems and assist users with issues",
        "Network Technician" to "Build and maintain computer network infrastructure",
        "Web Developer" to "Create websites and web applications",
        "Database Administrator" to "Manage and secure organizational data systems",

        // Healthcare
        "Physical Therapist" to "Help patients recover mobility and manage pain",
        "Dentist" to "Diagnose and treat oral health conditions",
        "Pharmacist" to "Dispense medications and counsel patients on proper use",
        "Medical Technician" to "Perform diagnostic tests and laboratory procedures",
        "Registered Nurse" to "Provide comprehensive patient care and medical support",
        "Nurse Practitioner" to "Deliver advanced nursing care and diagnose conditions",
        "ICU Nurse" to "Care for critically ill patients in intensive care units",
        "Surgical Nurse" to "Assist in operating rooms and support surgical procedures",
        "Nurse Educator" to "Train the next generation of nursing professionals",

        // Legal & Compliance
        "Paralegal" to "Support attorneys with legal research and case preparation",
        "Legal Assistant" to "Manage legal documentation and office procedures",
        "Compliance Officer" to "Ensure organizations follow laws and regulations",
        "Contract Specialist" to "Draft, review, and negotiate business agreements",

        // Insurance & Risk
        "Risk Manager" to "Identify and mitigate business risks and liabilities",
        "Insurance Investigator" to "Research claims and detect fraudulent activity",

        // Education
        "Professor" to "Teach at university level and conduct academic research",
        "Dean" to "Lead academic departments and shape educational programs",
        "Research Fellow" to "Pursue advanced research in academic institutions",
        "Academic Advisor" to "Guide students through educational and career planning",
        "University Administrator" to "Manage operations and strategy for higher education",

        // Media & Creative
        "Editor" to "Shape written content and guide publication quality",
        "Publisher" to "Oversee the production and distribution of books or media",
        "Literary Agent" to "Represent authors and negotiate publishing deals",
        "Production Editor" to "Manage the publishing process from manuscript to print",
        "Digital Content Manager" to "Oversee online content strategy and production",
        "Film Director" to "Lead creative vision and guide film production",
        "Cinematographer" to "Capture visual storytelling through camera work",
        "Film Editor" to "Craft narrative flow through post-production editing",
        "Producer" to "Manage film or media project logistics and financing",
        "Screenwriter" to "Create compelling stories and dialogue for film and TV",
        "Musician" to "Perform and create music across genres and venues",
        "Music Producer" to "Shape sound and guide recording artists to their best work",
        "Composer" to "Write original music for film, games, and performance",
        "Sound Engineer" to "Capture, mix, and perfect audio recordings",
        "Music Teacher" to "Instruct students in instrumental or vocal performance",

        // Travel & Aviation
        "Travel Agent" to "Plan trips and create memorable travel experiences",
        "Tour Operator" to "Design and lead group travel experiences",
        "Hospitality Specialist" to "Optimize guest experiences in hotels and resorts",
        "Flight Attendant" to "Ensure passenger safety and comfort during air travel",
        "Travel Photographer" to "Capture destinations and moments for publications",
        "Commercial Pilot" to "Fly aircraft for airlines and transport passengers",
        "Air Traffic Controller" to "Manage aircraft movement and ensure flight safety",
        "Aircraft Mechanic" to "Maintain and repair aircraft to safety standards",
        "Aviation Safety Inspector" to "Ensure compliance with aviation regulations",
        "Flight Instructor" to "Train new pilots in flying techniques and safety",

        // Entrepreneurship & Business
        "Freelancer" to "Work independently across projects and clients",
        "Small Business Owner" to "Operate and grow your own local enterprise",
        "E-commerce Seller" to "Build online retail businesses and digital storefronts",
        "Solopreneur" to "Run a one-person business across multiple revenue streams",

        // Military & Security
        "Officer" to "Lead military personnel and execute strategic operations",
        "Defense Contractor" to "Provide specialized services and technology to military",
        "Military Strategist" to "Plan operations and analyze tactical scenarios",
        "Logistics Coordinator" to "Manage supply chains and resource distribution",
        "Intelligence Analyst" to "Analyze information to support national security",

        // Construction & Engineering
        "Site Supervisor" to "Oversee construction projects and ensure safety compliance",
        "Contractor" to "Manage construction projects from planning to completion",
        "Estimator" to "Calculate project costs and resource requirements",
        "Safety Inspector" to "Ensure workplace safety and regulatory compliance",
        "Trade Specialist" to "Apply specialized skills in construction trades",

        // Science & Research
        "Scientist" to "Conduct research to advance knowledge in your field",
        "Field Researcher" to "Gather data and conduct studies in natural environments",
        "Science Communicator" to "Translate complex science for public understanding",
        "Biotech Specialist" to "Apply biological science to develop new products",

        // Wellness & Spirituality
        "Astrologer" to "Interpret celestial patterns to provide guidance and insight",
        "Metaphysical Counselor" to "Guide clients through spiritual and energetic healing",
        "Spiritual Advisor" to "Provide wisdom and guidance on life's deeper questions",
        "Esoteric Teacher" to "Teach ancient wisdom traditions and mystical practices",
        "Intuitive Guide" to "Help others access their inner wisdom and intuition",
        "Spiritual Teacher" to "Share practices for spiritual growth and awakening",
        "Meditation Instructor" to "Guide others in mindfulness and meditation practice",
        "Mindfulness Coach" to "Teach present-moment awareness for stress reduction",
        "Yoga Instructor" to "Lead physical and spiritual practice for wellbeing",
        "Retreat Leader" to "Create transformative experiences in immersive settings",
        "Energy Healer" to "Work with subtle energies to promote wellness and balance",
        "Massage Therapist" to "Provide therapeutic touch for relaxation and healing",
        "Holistic Practitioner" to "Address wellness through integrated mind-body approaches",
        "Wellness Director" to "Oversee health programs and wellness initiatives",
        "Alternative Medicine" to "Provide non-conventional healing modalities",

        // Mental Health & Psychology
        "Psychiatrist" to "Diagnose and treat mental health conditions medically",
        "Behavioral Analyst" to "Study behavior patterns and develop intervention strategies",
        "Industrial Psychologist" to "Apply psychology to workplace and organizational issues",
        "Criminal Profiler" to "Analyze criminal behavior to assist law enforcement",

        // Investigation & Security
        "Private Investigator" to "Gather information and solve cases for clients",
        "Detective" to "Investigate crimes and gather evidence for prosecution",
        "Forensic Analyst" to "Analyze crime scene evidence in laboratory settings",
        "Fraud Examiner" to "Detect and prevent financial fraud and deception",

        // Politics & Public Affairs
        "Campaign Manager" to "Lead political campaigns and drive electoral strategy",
        "Policy Director" to "Shape legislative agendas and policy priorities",
        "Lobbyist" to "Advocate for organizational interests with lawmakers",
        "Public Affairs" to "Manage public perception and government relationships",

        // Social Services
        "Social Worker" to "Support individuals and families through challenging situations",
        "Case Manager" to "Coordinate services and resources for client needs",
        "Community Organizer" to "Mobilize people to create social change",
        "Child Welfare Specialist" to "Protect children and support family wellbeing",
        "Clinical Social Worker" to "Provide therapy and mental health services",
        "Program Coordinator" to "Manage nonprofit programs and service delivery",
        "Grant Writer" to "Secure funding through compelling proposal writing",
        "Volunteer Coordinator" to "Recruit and manage volunteer teams",
        "Community Liaison" to "Bridge organizations with community stakeholders",
        "Outreach Specialist" to "Connect services with those who need them most",

        // HR & Administration
        "HR Assistant" to "Support human resources operations and employee services",
        "Recruiter" to "Find and attract talent to organizations",
        "HR Generalist" to "Handle broad human resources functions and employee relations",
        "Training Coordinator" to "Develop and deliver employee development programs",
        "Benefits Specialist" to "Manage employee compensation and benefits programs",
        "Administrative Assistant" to "Support office operations and executive needs",
        "Office Coordinator" to "Manage workplace logistics and administrative systems",
        "Operations Specialist" to "Optimize business processes and operational efficiency",
        "Process Specialist" to "Design and improve organizational workflows",
        "Executive Assistant" to "Provide high-level support to senior leadership",
        "Administrative Staff" to "Keep office operations running smoothly",
        "Facilities Specialist" to "Manage physical workspace and building operations",

        // Food & Nutrition
        "Restaurant Owner" to "Operate dining establishments and create culinary experiences",
        "Food Scientist" to "Develop food products and ensure safety standards",
        "Nutritionist" to "Guide healthy eating and dietary planning",

        // IT & Security
        "Systems Administrator" to "Maintain computer systems and network infrastructure",
        "Security Analyst" to "Protect organizations from cyber threats and attacks",
        "IT Coordinator" to "Manage information technology operations and projects",
        "Cloud Specialist" to "Design and manage cloud computing infrastructure",

        // Marine & Environment
        "Marine Biologist" to "Study ocean life and marine ecosystems",
        "Oceanographer" to "Research physical and chemical properties of oceans",
        "Aquarium Specialist" to "Care for marine animals in controlled environments",
        "Fisheries Specialist" to "Manage fish populations and sustainable harvesting",
        "Coastal Planner" to "Manage development and preservation of coastal areas",

        // Speaking & Training
        "Keynote Speaker" to "Deliver impactful presentations at major events",
        "Motivational Speaker" to "Inspire audiences to take action and transform",
        "Corporate Trainer" to "Develop employee skills and organizational capabilities",
        "TED Speaker" to "Share ideas worth spreading on global stages",
        "Conference Host" to "Facilitate engaging professional gatherings",

        // Sports
        "Professional Athlete" to "Compete at the highest levels of your sport",
        "Sports Psychologist" to "Support athletic performance through mental training",
        "Talent Scout" to "Identify and recruit promising athletic prospects",
        "Sports Marketer" to "Promote teams, athletes, and sporting events",

        // Quality & Compliance
        "Quality Specialist" to "Ensure products and services meet quality standards",
        "QA Analyst" to "Test software and systems to ensure they work correctly",
        "Test Lead" to "Manage testing teams and quality assurance processes",
        "Process Auditor" to "Evaluate and improve organizational processes",

        // Care & Nurturing
        "Childcare Provider" to "Care for and educate young children",
        "Elder Care Specialist" to "Support senior citizens with daily needs",
        "Family Therapist" to "Help families resolve conflicts and improve relationships",

        // Mining & Extraction
        "Mine Operator" to "Manage mining operations and resource extraction",
        "Geologist" to "Study earth materials and locate mineral resources",
        "Mine Safety Inspector" to "Ensure safe conditions in mining operations",
        "Extraction Specialist" to "Oversee efficient resource removal operations",
        "Environmental Compliance" to "Ensure operations meet environmental regulations",

        // Crisis & Risk
        "Crisis Responder" to "Provide immediate assistance during emergencies",
        "Emergency Coordinator" to "Organize response to disasters and critical events",
        "Risk Analyst" to "Identify and evaluate potential business threats",
        "Business Continuity Specialist" to "Plan for organizational resilience during disruptions",
        "Security Specialist" to "Protect people, property, and information assets",

        // Activism & Change
        "Advocate" to "Champion causes and represent marginalized voices",
        "Policy Researcher" to "Study issues and develop evidence-based solutions",
        "Grassroots Coordinator" to "Build community movements from the ground up",
        "Movement Builder" to "Create lasting social change through collective action",
        "Change Management" to "Guide organizations through transitions and transformations",
        "Organizational Development" to "Improve organizational effectiveness and culture",
        "Rehabilitation Specialist" to "Help individuals recover and reintegrate",
        "Turnaround Manager" to "Revitalize struggling organizations and operations",
        "Process Improvement" to "Streamline operations and eliminate inefficiencies",

        // Philanthropy & Nonprofit
        "Grantmaker" to "Distribute funds to support charitable causes",
        "Donor Relations" to "Cultivate relationships with philanthropic supporters",
        "Philanthropic Advisor" to "Guide charitable giving and impact strategies",
        "Impact Specialist" to "Measure and maximize social or environmental outcomes",
        "Foundation Staff" to "Support mission-driven organizations and their programs",

        // Maritime & Shipping
        "Ship Captain" to "Command vessels and ensure safe maritime operations",
        "Port Specialist" to "Manage port operations and cargo logistics",
        "Marine Surveyor" to "Inspect ships and maritime structures for safety",
        "Naval Architect" to "Design ships and marine vessels",
        "Shipping Logistics Specialist" to "Coordinate maritime transport and cargo",

        // Charity & Relief
        "Program Staff" to "Deliver services in charitable organizations",
        "Field Coordinator" to "Manage operations in remote or challenging locations",
        "Disaster Relief Worker" to "Provide aid during emergencies and catastrophes",
        "Fundraising Specialist" to "Generate resources for mission-driven organizations",
        "Community Outreach" to "Engage communities and build supportive relationships",

        // Gaming & Esports
        "Esports Player" to "Compete professionally in video game tournaments",
        "Game Developer" to "Create interactive entertainment experiences",
        "Game Tester" to "Identify bugs and ensure game quality",
        "Community Manager" to "Build and engage player communities",
        "Tournament Organizer" to "Plan and execute competitive gaming events",

        // Sustainability & Green
        "Solar Technician" to "Install and maintain solar energy systems",
        "Wind Turbine Tech" to "Service and repair wind power equipment",
        "Sustainability Consultant" to "Advise organizations on environmental practices",
        "Green Building Specialist" to "Design and construct environmentally friendly buildings",

        // Animal Care
        "Dog Trainer" to "Teach obedience and specialized skills to canines",
        "Pet Groomer" to "Provide hygiene and styling services for pets",
        "Veterinary Tech" to "Support veterinarians in animal medical care",
        "Animal Behaviorist" to "Study and modify animal behavior issues",
        "Zookeeper" to "Care for animals in zoo and wildlife settings",

        // Events & Venues
        "Wedding Planner" to "Create perfect celebrations for couples' special days",
        "Event Coordinator" to "Plan and execute professional and social gatherings",
        "Conference Planner" to "Organize professional conferences and conventions",
        "Festival Organizer" to "Create large-scale cultural and entertainment events",
        "Venue Manager" to "Oversee operations at event and performance spaces",

        // Heritage & Preservation
        "Librarian" to "Organize and facilitate access to information resources",
        "Archivist" to "Preserve and manage historical records and documents",
        "Archaeologist" to "Study human history through material remains",
        "Museum Curator" to "Manage collections and create educational exhibitions",
        "Preservation Specialist" to "Protect and restore historical artifacts and sites",

        // Podcasting & Audio
        "Podcast Producer" to "Create and manage podcast content and production",
        "Audio Engineer" to "Record and mix sound for professional quality output",
        "Show Host" to "Lead engaging conversations and interview guests",
        "Content Editor" to "Refine podcast episodes for clarity and impact",
        "Voice Actor" to "Provide vocal talent for media and entertainment"
    )
}
