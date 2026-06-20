package com.julesmeister.orbitandchill.service.matrix

/**
 * Emotional Nature (Position B) - Month of Birth Energy
 * How you FEEL about everything and process emotions
 */
object EmotionalNatureInterpretations {

    fun getInterpretation(arcana: Int): String {
        return when (arcana) {
            1 -> """HOW YOU FEEL: Your emotions come out as ACTION. Feeling sad? Time to reorganize your life. Happy? You're starting three new projects. You process feelings by DOING something about them.
SHADOW SIDE: Avoiding emotional depth through constant activity. Never sitting with feelings long enough to truly process them—you fix instead of feel.
HEALING PRACTICE: Schedule intentional stillness. Let yourself feel without fixing for 10 minutes a day. Not every emotion needs a solution—some just need witness."""

            2 -> """HOW YOU FEEL: You feel EVERYTHING, and that's your gift. Your emotional antenna picks up on everyone's moods before they even speak. You process feelings by talking, crying, or creating deep connections.
SHADOW SIDE: Absorbing others' emotions as your own. Not knowing where you end and others begin leaves you emotionally exhausted.
HEALING PRACTICE: Daily energetic boundaries. Ask yourself: "Is this MY feeling or someone else's?" Your empathy is a gift, not a burden you must carry."""

            3 -> """HOW YOU FEEL: Your feelings are VIBRANT. When you're happy, you're glowing. When you're upset, everyone knows. You express emotions through creativity, conversation, and probably your Instagram stories.
SHADOW SIDE: Processing everything publicly without sitting with yourself first. Drama becomes your emotional release valve.
HEALING PRACTICE: Journal privately before sharing publicly. Your emotions deserve a private audience before a public one—not every feeling needs an audience."""

            4 -> """HOW YOU FEEL: You're the emotional fortress. Feelings get filed away, dealt with later. You process by building, fixing, or creating structure. Crying at work? Never. Crying at home alone at 2am while organizing your closet? More likely.
SHADOW SIDE: Emotional suppression leading to sudden explosions. Using productivity to avoid feeling creates pressure that eventually bursts.
HEALING PRACTICE: Schedule weekly "feel time" where you deliberately check in with your emotions without judgment. Feelings filed away still exist—they just wait."""

            5 -> """HOW YOU FEEL: Your emotions are RESTLESS. Feeling stuck? You need to move, travel, or at least rearrange your furniture. You process feelings through change and new experiences.
SHADOW SIDE: Avoiding emotional intimacy through constant motion. Using change to escape vulnerability and deeper connection.
HEALING PRACTICE: Practice staying still WITH uncomfortable feelings. Movement is valid, but so is sitting with the hard stuff. Growth happens in the pause, not just the motion."""

            6 -> """HOW YOU FEEL: Love and harmony are your emotional language. You feel through relationships and beauty. A good playlist, a beautiful sunset, or quality time with loved ones heals your heart.
SHADOW SIDE: Avoiding discord at all costs. Sacrificing authenticity for harmony—people-pleasing your way through emotional situations.
HEALING PRACTICE: Learn to sit with discord instead of always seeking peace. Conflict can be productive, and avoiding it doesn't make it disappear. Real harmony includes honest tension."""

            7 -> """HOW YOU FEEL: You feel in LAYERS. There's what you show, what you think you feel, and what you actually feel deep down. You process emotions through analysis, solitude, and probably journaling.
SHADOW SIDE: Intellectualizing feelings instead of feeling them. Using analysis as a shield against vulnerability and real emotional release.
HEALING PRACTICE: Put down the journal and just BE with the feeling in your body. Not everything needs to be analyzed—some feelings just need to be felt physically."""

            8 -> """HOW YOU FEEL: Power and control help you feel safe emotionally. When life feels chaotic, you double down on achievement. You process feelings through accomplishment and proving yourself.
SHADOW SIDE: Vulnerability feels like weakness. Using power to push people away when you're hurting most.
HEALING PRACTICE: Vulnerability is strength, not weakness. Let someone see you struggle—it won't diminish your power. True strength includes the courage to be soft."""

            9 -> """HOW YOU FEEL: Your emotional range is VAST. You feel not just your feelings but everyone's, plus the weight of the world. You process through helping others, teaching, or finding the lesson.
SHADOW SIDE: Losing yourself in others' pain. Using being needed as a substitute for emotional self-care and avoiding your own inner work.
HEALING PRACTICE: You can't save everyone, and that's okay. Prioritize your emotional wellbeing before taking on others' burdens. Your healing comes first."""

            10 -> """HOW YOU FEEL: Your emotions are a WHEEL—constantly changing, evolving, surprising even you. What felt important yesterday might not matter today. You process feelings by accepting change.
SHADOW SIDE: Emotional unpredictability destabilizing your life. Using change as an excuse not to commit to emotional growth patterns.
HEALING PRACTICE: Build anchors—routines, relationships, practices that ground you even when your feelings shift. Roots and wings, not just wings."""

            11 -> """HOW YOU FEEL: You feel through your sense of JUSTICE. Unfairness hurts you emotionally more than personal slights. You process feelings by speaking truth and balancing scales.
SHADOW SIDE: Righteous anger becoming coldness. Using "fairness" to distance yourself from vulnerable emotions and human complexity.
HEALING PRACTICE: Not every emotional situation needs a verdict. Sometimes feelings just need to be felt, not judged. Let yourself be human before being right."""

            12 -> """HOW YOU FEEL: You process emotions by RELEASING them. You're the queen of letting go, surrendering control, and trusting the flow. Holding grudges feels exhausting.
SHADOW SIDE: Letting go too easily of things worth fighting for. Using surrender as avoidance of necessary confrontation.
HEALING PRACTICE: Some things are worth fighting for. Distinguish between surrendering what doesn't serve and abandoning what matters. Release with wisdom."""

            13 -> """HOW YOU FEEL: Your emotions are INTENSE. You don't do surface-level feelings—it's all or nothing, deep dive or nothing. You process by transforming, ending old patterns, and rising from the ashes.
SHADOW SIDE: Only knowing how to feel BIG. Dismissing subtle emotions as unimportant and burning bridges emotionally when transformation isn't needed.
HEALING PRACTICE: Not every feeling needs to be a transformation. Allow yourself gentle, small, quiet emotions too. Softness is not weakness."""

            14 -> """HOW YOU FEEL: You feel in BALANCE. Too much emotion? You rationalize. Too logical? You tap into feelings. You process by finding the middle ground and avoiding extremes.
SHADOW SIDE: Using moderation to avoid emotional depth. Never letting yourself fully feel anything because full feeling is "too much."
HEALING PRACTICE: Give yourself permission to go to extremes occasionally. A controlled outburst can be healing—balance includes knowing when to be unbalanced."""

            15 -> """HOW YOU FEEL: Your emotions are PASSIONATE and sometimes possessive. You feel desire, attachment, and connection deeply. You process through physical experiences and pleasure.
SHADOW SIDE: Clinging to what no longer serves. Confusing intensity with intimacy and mistaking emotional addiction for genuine connection.
HEALING PRACTICE: Know when to release instead of cling. Detachment is not rejection—it's freedom. Let people and things go with love, not fear."""

            16 -> """HOW YOU FEEL: Your emotions are EXPLOSIVE. When you feel, everyone feels it. You process through breakthrough moments, sudden releases, and sometimes dramatic exits.
SHADOW SIDE: Creating drama for emotional release. Burning relationships instead of communicating needs clearly and calmly.
HEALING PRACTICE: Slow burn is valid too. Not every emotion needs immediate expression—some need quiet contemplation first. Let your feelings breathe before they erupt."""

            17 -> """HOW YOU FEEL: You feel through HOPE. Even in dark times, you emotionally orient toward light and possibility. You process feelings by finding meaning and trusting the universe.
SHADOW SIDE: Spiritual bypassing. Using optimism to skip the messy, uncomfortable emotions that actually need your attention.
HEALING PRACTICE: It's okay to feel negative emotions fully. Hope isn't about bypassing pain—it's about trusting you can survive it. Feel it first, find meaning second."""

            18 -> """HOW YOU FEEL: Your emotions are MYSTERIOUS, even to you. You feel in dreams, intuitions, and vibes you can't quite explain. You process through creative expression and diving into the subconscious.
SHADOW SIDE: Getting lost in emotional confusion. Fear of the unknown paralyzing your emotional expression and keeping you stuck.
HEALING PRACTICE: Ground your emotional insights in practical reality. Your feelings are valid, but check them against what's actually happening. Trust but verify."""

            19 -> """HOW YOU FEEL: You feel OPTIMISTICALLY. Your emotional default is sunshine and confidence. Setbacks are just temporary clouds. You process feelings through positivity and action.
SHADOW SIDE: Toxic positivity. Using optimism to avoid processing sadness and disappointment, leaving real emotions unaddressed.
HEALING PRACTICE: Allow yourself to feel sadness without immediately looking for the silver lining. Some feelings just need witness, not reframing. Sadness is not failure."""

            20 -> """HOW YOU FEEL: You've felt it ALL and came out the other side wiser. Your emotional maturity is next-level. You process through self-awareness, forgiveness, and acceptance.
SHADOW SIDE: Believing you're "done" with emotional growth. Dismissing new feelings as beneath your evolved self because you've "already done the work."
HEALING PRACTICE: The work never ends, and that's beautiful. Every emotional stage has a new lesson—mastery is knowing you're always a beginner at something."""

            21 -> """HOW YOU FEEL: You feel FULFILLED when you're achieving and celebrating. Success is emotional nourishment for you. You process feelings through manifestation and making dreams real.
SHADOW SIDE: Tying self-worth to achievement. Feeling empty when not producing or succeeding, never feeling enough.
HEALING PRACTICE: Your worth isn't what you accomplish. Practice feeling enough exactly as you are, with nothing to prove. Being > doing."""

            22 -> """HOW YOU FEEL: Your emotions are SPONTANEOUS and wild. You feel in the moment, trust your gut, and let your heart lead even when it doesn't make sense. You process through adventure and leaps of faith.
SHADOW SIDE: Impulsive emotional decisions. Following every feeling without considering consequences creates unnecessary chaos.
HEALING PRACTICE: Overthinking feelings isn't your issue—but pausing before acting on them could save you from unnecessary fallout. Spontaneity with a moment of reflection is wisdom."""

            else -> "Your emotional world is uniquely yours. Trust how you feel and process—it's exactly right for you."
        }
    }

    fun getKeywords(arcana: Int): List<String> {
        return when (arcana) {
            1 -> listOf("Action-Based Feelings", "Doer Not Dweller", "Fix-It Mode", "Emotional Warrior")
            2 -> listOf("All The Feels", "Empath Energy", "Emotional Sponge", "Heart Wide Open")
            3 -> listOf("Expressive AF", "Wear Heart on Sleeve", "Creative Emotions", "Colorful Feels")
            4 -> listOf("Emotional Vault", "Controlled Feelings", "Private Processor", "Stable Heart")
            5 -> listOf("Restless Heart", "Needs Movement", "Change Processor", "Emotional Freedom")
            6 -> listOf("Harmony Seeker", "Love Language", "Beauty Healer", "Relationship Feels")
            7 -> listOf("Deep Feeler", "Emotional Analyst", "Layered Heart", "Solitude Processor")
            8 -> listOf("Power Feelings", "Achievement Heals", "Controlled Vulnerability", "Strong Emotions")
            9 -> listOf("Compassion Overload", "Feels Everything", "Wise Heart", "Universal Emotions")
            10 -> listOf("Ever-Changing Feels", "Emotional Wheel", "Accepting Flow", "Mood Cycles")
            11 -> listOf("Justice Feels", "Fair Heart", "Truth Emotions", "Balanced Processing")
            12 -> listOf("Surrender Specialist", "Release Expert", "Let Go Pro", "Perspective Shifter")
            13 -> listOf("Intense Emotions", "Transform or Die", "Deep Dive Feeler", "Phoenix Heart")
            14 -> listOf("Balanced Emotions", "Moderate Feeler", "Calm Center", "Even Keel")
            15 -> listOf("Passionate Heart", "Desire Driven", "Intense Attachments", "Physical Feels")
            16 -> listOf("Explosive Emotions", "Lightning Heart", "Breakthrough Feels", "Dramatic Release")
            17 -> listOf("Hopeful Heart", "Optimistic Processor", "Faith Feeler", "Dream Emotions")
            18 -> listOf("Mysterious Feelings", "Subconscious Heart", "Intuitive Emotions", "Dream Processor")
            19 -> listOf("Sunny Disposition", "Optimistic Heart", "Confident Feels", "Joy Default")
            20 -> listOf("Emotionally Evolved", "Self-Aware Heart", "Mature Feelings", "Awakened Processor")
            21 -> listOf("Achievement Feels", "Success Emotions", "Fulfilled Heart", "Manifestation Joy")
            22 -> listOf("Spontaneous Heart", "Wild Feelings", "Gut-Driven Emotions", "Free Spirit Feels")
            else -> listOf("Unique Emotions", "Personal Processing", "Your Way", "Authentic Feels")
        }
    }
}
