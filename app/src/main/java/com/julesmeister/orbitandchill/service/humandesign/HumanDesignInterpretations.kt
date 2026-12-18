package com.julesmeister.orbitandchill.service.humandesign

import com.julesmeister.orbitandchill.service.humandesign.Authority
import com.julesmeister.orbitandchill.service.humandesign.HumanDesignType

/**
 * Human Design Interpretations
 *
 * Plain-language interpretations for Types, Authorities, Profiles, and Centers.
 * Written for beginners: no unexplained jargon, and each one describes how it
 * tends to show up in everyday life (work, relationships, energy, decisions).
 */
object HumanDesignInterpretations {

    // ── Type interpretations ─────────────────────────────────────────────

    data class TypeInterpretation(
        val description: String,
        val strengths: String,
        val challenges: String,
        val lifeAdvice: String
    )

    fun getTypeInterpretation(type: HumanDesignType): TypeInterpretation = when (type) {
        HumanDesignType.MANIFESTOR -> TypeInterpretation(
            description = "You're a starter. You get ideas and want to act on them right away, without waiting for anyone. People often sense a strong, self-contained presence from you, which can come across as intimidating even when you don't mean it to. About 9% of people are this type.",
            strengths = "You can get things going on your own. Where others wait for a sign, you just begin: a new project, a move, a change of direction. You're often the person who gets a group unstuck.",
            challenges = "You may feel angry when people slow you down, question you, or try to control what you do. Others can feel blindsided when you suddenly act, which creates pushback you didn't expect.",
            lifeAdvice = "Things tend to go more smoothly when people around you know what you're about to do. A quick heads-up (\"I'm going to...\") isn't asking permission; it just stops others from feeling surprised and resisting you. When this is working, life feels peaceful rather than full of friction."
        )
        HumanDesignType.GENERATOR -> TypeInterpretation(
            description = "You're a builder with steady, renewable energy. When you're doing something you genuinely enjoy, you can keep going for a long time. When you're not, you run out fast. About 37% of people are this type.",
            strengths = "You have staying power. Work you love can leave you with more energy at the end of the day than when you started. You also have a reliable gut feeling (a quick \"yes\" or \"no\" in your body) that's often wiser than your overthinking.",
            challenges = "Frustration is the big one. It usually shows up when you've said yes to things your gut didn't want: a job, a commitment, a favor. Trying to force your way into things by sheer planning often leads to dead ends.",
            lifeAdvice = "Your best moves usually start with something in front of you: an offer, a question, a situation. You feel a gut pull toward it or away from it. When you follow the pull, you tend to feel satisfied. When you ignore it, you tend to feel frustrated."
        )
        HumanDesignType.MANIFESTING_GENERATOR -> TypeInterpretation(
            description = "You're a fast, multi-tasking builder. You have the steady energy of a Generator plus a drive to move quickly and skip steps. Having many interests at once is normal for you. About 33% of people are this type.",
            strengths = "You're quick and efficient, and you often find shortcuts others miss. You can juggle several projects or passions at the same time, and switching between them keeps you energized rather than scattered.",
            challenges = "Slow, step-by-step paths can feel like torture. Because you move fast, you sometimes skip something important and have to go back. People may call you flaky when you drop things that no longer excite you.",
            lifeAdvice = "Like Generators, you do best when you're reacting to something in front of you and following your gut. Once you're in, moving fast is fine, and letting people know what you're doing helps avoid friction. Dropping things that stop exciting you isn't failure; it's how you work."
        )
        HumanDesignType.PROJECTOR -> TypeInterpretation(
            description = "You're a guide. You're good at seeing how people and systems work, and how they could work better. Your energy comes in bursts rather than a steady supply, so you're built for directing and advising more than nonstop doing. About 20% of people are this type.",
            strengths = "You notice things others miss: what someone is great at, why a team is stuck, how a process could be simpler. When people actually ask for your view, your advice can change things for them.",
            challenges = "You can feel bitter when your advice is ignored or your talents go unnoticed. Trying to keep up with people who have steady all-day energy often leaves you burned out.",
            lifeAdvice = "Your insight lands best when someone has asked for it or clearly values it. Big things (jobs, relationships, where to live) tend to go best when they come as an invitation rather than something you chased. Rest is part of how you work, not laziness."
        )
        HumanDesignType.REFLECTOR -> TypeInterpretation(
            description = "You're a mirror. You take on the moods and energy of the people and places around you, and reflect them back. You feel different depending on who you're with. This type is very rare, about 1% of people.",
            strengths = "You can read a room, a team, or a community better than almost anyone. You sense quickly whether a place is healthy. In the right setting with the right people, you become a wise, honest gauge of how things really are.",
            challenges = "\"Who am I, really?\" can be a lifelong question, because you change with your surroundings. Rushing big decisions or staying in the wrong place often leads to disappointment.",
            lifeAdvice = "Big decisions tend to feel clearer if you give them about a month and talk them over with people you trust. Your surroundings affect you more than most people, so where you live and who you spend time with matter a lot. When life is right, it often surprises and delights you."
        )
    }

    // ── Authority interpretations ────────────────────────────────────────

    fun getAuthorityInterpretation(authority: Authority): String = when (authority) {
        Authority.EMOTIONAL -> "Your feelings come in waves: up, down, and back again. A choice that feels amazing today can feel wrong tomorrow. That's why your clearest decisions show up once the wave settles, often after you've slept on it. Decisions made in an excited high or a low mood are the ones you're most likely to regret."
        Authority.SACRAL -> "Your body often knows before your head does. When someone asks you something, you get an instant gut reaction: a lift or pull toward it, or a sinking \"nope.\" You might even make a sound like \"mm-hm\" or \"uh-uh.\" That first gut reaction tends to be more reliable than the reasons your mind comes up with afterward."
        Authority.SPLENIC -> "You get quick, quiet hunches in the moment: \"this person feels off,\" \"take the other road,\" \"say yes now.\" The hunch usually comes once and doesn't repeat. If you wait and overthink, it fades. Looking back, those first instincts are often the ones that were right."
        Authority.EGO_MANIFESTED -> "What you truly want tends to come out of your mouth before you've thought it through: \"I'm going to do that.\" Those spontaneous statements show what you actually have the drive for. Promises made under pressure, or ones you don't really want, are the ones that drain you."
        Authority.EGO_PROJECTED -> "Your clearest choices are the ones your heart keeps coming back to: the things you're willing to put real effort in for. Commitments you make just to please others or prove yourself usually don't last. Situations where people genuinely value you tend to be the right ones."
        Authority.SELF_PROJECTED -> "You find out what you really think by talking. When you explain a decision out loud to someone you trust, you hear your own answer in your words and tone. Their advice matters less than what you notice yourself saying."
        Authority.MENTAL -> "You don't have one inner signal for decisions. Instead, clarity comes from your surroundings and from talking things over. The same choice can feel different depending on where you are and who you're with. Big decisions usually become clear with time, a few different settings, and a few good conversations."
        Authority.LUNAR -> "Your clarity takes about a month to form. Over roughly 28 days your view of a big decision shifts from day to day, and by the end of the cycle you've seen it from every angle. Quick yeses to big things are the ones most likely to disappoint you."
    }

    // ── Profile interpretations ──────────────────────────────────────────

    fun getProfileInterpretation(profile: String): String = when (profile) {
        "1/3" -> "The Investigator / Experimenter. You feel safe once you understand something deeply, so you research before you act. Then you learn the rest by trying things and seeing what breaks. Mistakes aren't failures for you; they're how you find out what really works. Over time this gives you very solid, tested knowledge."
        "1/4" -> "The Investigator / Networker. You like to know your stuff thoroughly, and you share it with the people close to you. Most of your opportunities come through friends, colleagues and people you already know, rather than strangers. You often end up teaching or explaining things to your circle."
        "2/4" -> "The Natural / Networker. You have talents that other people spot before you do. You need plenty of time alone to recharge and do your thing, but opportunities come when people in your circle call you out and ask for your help. You don't have to push yourself forward; your gifts get noticed."
        "2/5" -> "The Natural / Problem-Solver. You have natural talents and need a lot of time to yourself. At the same time, people tend to see you as someone who can fix their problems, and expect a lot from you. You may feel torn between wanting to be left alone and being called on. It helps you to be clear about what you can and can't take on."
        "3/5" -> "The Experimenter / Problem-Solver. You learn by doing, and life brings you lots of trial and error: jobs, relationships and plans that don't work out the first time. People often turn to you for practical fixes. All those experiments make you very good at knowing what actually works in real life."
        "3/6" -> "The Experimenter / Role Model. Your life tends to come in phases. Until about 30 it's full of trying things, mistakes and lessons. From around 30 to 50 you step back a bit and reflect. After that, people increasingly look to you as an example because you've lived through so much."
        "4/6" -> "The Networker / Role Model. Your relationships and community matter a lot; good things come to you through people you know. Your early years tend to be full of trial and error, your middle years more reflective, and later in life you become someone others trust and look up to."
        "4/1" -> "The Networker / Investigator. You share what you know with people close to you, and you need solid ground under you before you do. You tend to research deeply and stick to what you've worked out. Your influence comes through your circle, backed by real knowledge."
        "5/1" -> "The Problem-Solver / Investigator. People often see you as the one with answers and expect you to save the day. That can be a lot of pressure. Because you do your research, you can often deliver, and when you do, people remember it. When you can't meet the expectations, people can be harsh."
        "5/2" -> "The Problem-Solver / Natural. People often see you as the one who can fix things, but you need plenty of time alone to recharge and use your natural talents. You may feel pulled between others' expectations and your need for space. When you show up for the right problem at the right time, you're often exactly what was needed."
        "6/2" -> "The Role Model / Natural. Your life tends to have three phases. Until about 30 it's busy and full of trial and error. From about 30 to 50 you pull back and observe. After 50 you tend to become someone others look up to. Your natural talents keep getting better with age."
        "6/3" -> "The Role Model / Experimenter. You learn by doing all through your life, sometimes by breaking things to see how they work. There's a lot of trial and error, and also a lot of resilience. Over time you become someone people trust, because you speak from real experience rather than theory."
        else -> "Your profile is two themes combined. The first number describes the side of yourself you're aware of. The second describes a side others notice in you, which you may not see yourself."
    }

    // ── Center interpretations (when defined vs. undefined) ──────────────

    data class CenterInterpretation(val defined: String, val undefined: String)

    fun getCenterInterpretation(center: HumanDesignConstants.Center): CenterInterpretation = when (center) {
        HumanDesignConstants.Center.HEAD -> CenterInterpretation(
            defined = "Inspiration and questions come to you steadily. Your mind is rarely empty of ideas. The tricky part is that not every idea needs acting on, and too many at once can feel overwhelming.",
            undefined = "Your mind picks up on other people's questions and worries. You might feel pressure to solve puzzles that aren't really yours. Many of the thoughts racing through your head on a busy day came from other people."
        )
        HumanDesignConstants.Center.AJNA -> CenterInterpretation(
            defined = "You have a consistent way of thinking things through. You tend to reach conclusions in a similar way no matter who you're with, and you can feel quite sure of your opinions.",
            undefined = "You can see many sides of an issue, and your opinion can shift depending on who you're talking to. This makes you open-minded and flexible. Feeling unsure or changing your mind isn't a weakness for you."
        )
        HumanDesignConstants.Center.THROAT -> CenterInterpretation(
            defined = "Speaking up and getting things done comes fairly naturally to you. You have a recognizable way of expressing yourself, and people tend to notice when you talk.",
            undefined = "You may sometimes not know when to speak, or blurt things out to fill silences or get noticed. Your voice can sound different depending on who you're with. When people ask for your thoughts, your words often land better than when you jump in."
        )
        HumanDesignConstants.Center.G -> CenterInterpretation(
            defined = "You have a steady sense of who you are and where you're heading. Even when life changes around you, you still feel like yourself. Other people sometimes use you as a compass.",
            undefined = "Your sense of who you are and where you're going shifts depending on your surroundings and the people you're with. That's normal for you. Places and people where you feel good tend to lead you in the right direction."
        )
        HumanDesignConstants.Center.HEART -> CenterInterpretation(
            defined = "You have reliable willpower. You can make a promise and keep it, push through when you've decided to, and feel good about your own worth without needing others to confirm it.",
            undefined = "You may feel you have to prove yourself, or say yes to promises you can't keep. Comparing your worth to your achievements can wear you down. Your value doesn't depend on how hard you push."
        )
        HumanDesignConstants.Center.SACRAL -> CenterInterpretation(
            defined = "You have a big, renewable supply of energy for work and making things, as long as you enjoy what you're doing. Your gut reactions (a quick \"yes\" or \"no\" feeling) are a strong guide for you.",
            undefined = "You don't have steady all-day energy of your own. Around energetic people you can feel supercharged, then crash later. You may not notice you're tired until you're exhausted. Standard long workdays can be harder for you than for most."
        )
        HumanDesignConstants.Center.SPLEEN -> CenterInterpretation(
            defined = "You have a reliable gut instinct about what's safe or healthy for you, plus a fairly steady sense of well-being. Your hunches come quickly and quietly, in the moment.",
            undefined = "You can feel other people's fears and worries strongly. You might hang on to jobs, relationships or habits longer than is good for you because letting go feels scary. Not every fear you feel is a real warning."
        )
        HumanDesignConstants.Center.SOLAR_PLEXUS -> CenterInterpretation(
            defined = "Your emotions move in their own waves of highs and lows, often without an obvious cause. Other people aren't necessarily the reason for your moods. Feelings come and go, and your view of things shifts with them.",
            undefined = "You soak up other people's feelings. In a tense room you can feel tense; around a happy person you feel happy. You may avoid conflict to keep the peace. Some of the emotions you feel are coming from the people around you."
        )
        HumanDesignConstants.Center.ROOT -> CenterInterpretation(
            defined = "You have a steady inner drive to get things done. You can handle pressure and deadlines fairly well, and the push can fuel you rather than stress you out.",
            undefined = "You feel other people's pressure and urgency strongly. You might rush to finish things just to make the pressure go away, or feel stressed even when nothing is urgent. Not everything is actually an emergency."
        )
    }
}
