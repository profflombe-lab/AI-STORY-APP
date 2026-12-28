package com.example.data.seed

import com.example.data.model.ChallengeItem
import com.example.data.model.CouplesModeType
import com.example.data.model.CouplesPrompt
import com.example.data.model.GroupGamePrompt
import com.example.data.model.GroupGameType
import com.example.data.model.QuizOption
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizResultProfile
import com.example.data.model.SelfDiscoveryQuiz
import com.example.ui.theme.AmberSpark
import com.example.ui.theme.EmeraldGrowth
import com.example.ui.theme.GoldBadge
import com.example.ui.theme.LavenderMind
import com.example.ui.theme.RoseHeart
import com.example.ui.theme.SkyTech
import com.example.ui.theme.TealWave

object SeedCouplesAndGames {

    val couplesPrompts: List<CouplesPrompt> = listOf(
        // KNOW ME
        CouplesPrompt("cp_01", CouplesModeType.KNOW_ME, "Favorite Comfort", "Guess my exact order when I am tired and hungry at night.", "Did they nail it or totally miss?"),
        CouplesPrompt("cp_02", CouplesModeType.KNOW_ME, "Hidden Joy", "What tiny moment always puts a huge smile on my face?", "Tell one time that happened this month."),
        CouplesPrompt("cp_03", CouplesModeType.KNOW_ME, "My Stress Tell", "How can you tell I am stressed even before I say anything?", "What helps calm me down fastest?"),
        CouplesPrompt("cp_04", CouplesModeType.KNOW_ME, "Dream Day", "Describe my idea of a perfect zero-plan Saturday.", "Which part should we do this weekend?"),
        // CHALLENGES
        CouplesPrompt("cp_05", CouplesModeType.CHALLENGES, "No-Phone Hour", "Put both phones in another room for 60 minutes and make tea or a snack together.", "Talk about your favorite moment from this week."),
        CouplesPrompt("cp_06", CouplesModeType.CHALLENGES, "Three True Things", "Hold hands and share 3 real things you love about the other person—no jokes!", "Which one surprised you the most?"),
        CouplesPrompt("cp_07", CouplesModeType.CHALLENGES, "Eye Contact Minute", "Look into each other's eyes quietly for 45 seconds before answering: what did you feel?", "Smile if you need to—just stay present."),
        CouplesPrompt("cp_08", CouplesModeType.CHALLENGES, "Swap Playlists", "Each pick 1 song that reminds you of the other person and play 30 seconds of it.", "Say why that song fits."),
        // CHECK_IN
        CouplesPrompt("cp_09", CouplesModeType.CHECK_IN, "Weekly Heart Check", "On a scale of 1 to 10, how close did you feel to me this week?", "What would bump that number up by 2?"),
        CouplesPrompt("cp_10", CouplesModeType.CHECK_IN, "What I Need", "Is there one small thing I could do next week that would make your life lighter?", "Write it down if helpful."),
        CouplesPrompt("cp_11", CouplesModeType.CHECK_IN, "Appreciation", "What did I do lately that you appreciated, even if you forgot to say thanks?", "How did it make you feel?"),
        CouplesPrompt("cp_12", CouplesModeType.CHECK_IN, "Tiny Friction", "Is there any tiny bother we have been sweeping under the rug?", "Talk about it kindly before it grows."),
        // WOULD YOU RATHER
        CouplesPrompt("cp_13", CouplesModeType.WOULD_YOU_RATHER, "Cozy or Wild", "Would you rather have a candlelit dinner at home or a surprise road trip with no map?", "Defend your pick!"),
        CouplesPrompt("cp_14", CouplesModeType.WOULD_YOU_RATHER, "Mind Read or Time Travel", "Would you rather read my mind for 5 minutes or revisit our very first date?", "Which moment would you watch again?"),
        CouplesPrompt("cp_15", CouplesModeType.WOULD_YOU_RATHER, "Home vs Travel", "Would you rather build a dream house together or travel to 10 countries first?", "Where is stop number one?"),
        CouplesPrompt("cp_16", CouplesModeType.WOULD_YOU_RATHER, "Morning or Midnight", "Would you rather share slow coffee in bed every morning or midnight drives every week?", "Why does that time feel closer?"),
        // TRUTH OR DARE
        CouplesPrompt("cp_17", CouplesModeType.TRUTH_OR_DARE, "Truth: First Crush", "Truth: When was the exact second you knew you really liked me?", "What gave it away?"),
        CouplesPrompt("cp_18", CouplesModeType.TRUTH_OR_DARE, "Dare: Warm Compliment", "Dare: Give me a slow 10-second hug and whisper one flirty compliment.", "Only if both smile and say yes!"),
        CouplesPrompt("cp_19", CouplesModeType.TRUTH_OR_DARE, "Truth: Bold Wish", "Truth: What is one sweet or bold romantic thing you have been shy to ask for?", "Keep it respectful and fun."),
        CouplesPrompt("cp_20", CouplesModeType.TRUTH_OR_DARE, "Dare: Mini Dance", "Dare: Slow dance together right now for 30 seconds—even with no music.", "Pick a song in your head."),
        // MEMORY LANE
        CouplesPrompt("cp_21", CouplesModeType.MEMORY_LANE, "Hardest Laugh", "What is the hardest we have ever laughed together?", "Can you recreate that moment?"),
        CouplesPrompt("cp_22", CouplesModeType.MEMORY_LANE, "Early Memory", "What outfit or smell still reminds you of when we first met?", "What was running through your head back then?"),
        CouplesPrompt("cp_23", CouplesModeType.MEMORY_LANE, "Team Win", "What hard day did we get through together that made us stronger?", "What did you learn about us?"),
        // DATE NIGHT
        CouplesPrompt("cp_24", CouplesModeType.DATE_NIGHT, "Cook-Off Night", "Pick a $15 budget and cook two fun snacks or desserts together in 30 minutes.", "Rate each dish out of 10."),
        CouplesPrompt("cp_25", CouplesModeType.DATE_NIGHT, "Sunset Walk & Talk", "Take a 25-minute evening walk with zero phones and pick 3 TalkDeck cards to answer.", "Bring water or warm drinks."),
        CouplesPrompt("cp_26", CouplesModeType.DATE_NIGHT, "Living Room Cinema", "Build a cozy blanket fort, pick each other's childhood favorite movie, and share popcorn.", "No scrolling allowed."),
        CouplesPrompt("cp_27", CouplesModeType.DATE_NIGHT, "Mystery Café", "Choose a café or food spot neither of you has visited yet and order something new.", "Pick each other's drink."),
        // COMPATIBILITY
        CouplesPrompt("cp_28", CouplesModeType.COMPATIBILITY, "Five-Year Picture", "Where do you picture us living, working, and resting five years from now?", "What dream do we share most?"),
        CouplesPrompt("cp_29", CouplesModeType.COMPATIBILITY, "Money Team", "How should two people who love each other split bills fairly when incomes differ?", "What feels most respectful to you?"),
        CouplesPrompt("cp_30", CouplesModeType.COMPATIBILITY, "Kids & Family", "What kind of family home do you hope to build (with kids, pets, or just us)?", "What feels most important?"),
        // HARD TALKS
        CouplesPrompt("cp_31", CouplesModeType.HARD_TALKS, "Repair After Fights", "When we argue, what helps us cool down and come back together faster?", "What makes things worse when you are upset?"),
        CouplesPrompt("cp_32", CouplesModeType.HARD_TALKS, "Unmet Need", "What is one thing you have wished I understood better about your heart?", "Listen fully before replying."),
        CouplesPrompt("cp_33", CouplesModeType.HARD_TALKS, "Trust Rule", "What single boundary matters most to you so you always feel safe with me?", "Thank each other for speaking honestly.")
    )

    val groupGamePrompts: List<GroupGamePrompt> = listOf(
        // PASS THE PHONE
        GroupGamePrompt("gg_01", GroupGameType.PASS_THE_PHONE, "Say the last song you played out loud—no skipping!", "Next person shares their worst ringtone or alarm sound."),
        GroupGamePrompt("gg_02", GroupGameType.PASS_THE_PHONE, "Show the 5th photo in your gallery (skip anything private!).", "Tell the funny story behind it in 20 seconds."),
        GroupGamePrompt("gg_03", GroupGameType.PASS_THE_PHONE, "Name one skill you are secretly terrible at.", "Pass to someone you think would beat you at it."),
        GroupGamePrompt("gg_04", GroupGameType.PASS_THE_PHONE, "Compliment the person to your right in 5 words.", "They must pass the phone and say thank you dramatically."),
        // MOST LIKELY
        GroupGamePrompt("gg_05", GroupGameType.MOST_LIKELY, "Who is most likely to forget their own keys right outside the door?", "Point together on 3—loser explains their worst forgetful day!"),
        GroupGamePrompt("gg_06", GroupGameType.MOST_LIKELY, "Who is most likely to survive a zombie night the longest?", "Give them a 10-second battle plan."),
        GroupGamePrompt("gg_07", GroupGameType.MOST_LIKELY, "Who is most likely to start a funny argument over pizza toppings?", "Pick your winner topping right now."),
        GroupGamePrompt("gg_08", GroupGameType.MOST_LIKELY, "Who is most likely to go viral by total accident?", "Guess what they would be doing in the video."),
        GroupGamePrompt("gg_09", GroupGameType.MOST_LIKELY, "Who is most likely to adopt three stray pets without telling anyone?", "Name one pet right now."),
        // GUESS WHO
        GroupGamePrompt("gg_10", GroupGameType.GUESS_WHO, "Think of someone in the room and give 3 nice clues about their habits.", "Everyone else gets one guess each!"),
        GroupGamePrompt("gg_11", GroupGameType.GUESS_WHO, "Pick a famous movie character in your head and answer only YES or NO.", "Group has 10 questions to solve it."),
        GroupGamePrompt("gg_12", GroupGameType.GUESS_WHO, "Write/say one mystery fun fact about yourself from childhood.", "Everyone guesses whose memory it is!"),
        // NEVER HAVE I
        GroupGamePrompt("gg_13", GroupGameType.NEVER_HAVE_I, "Never have I ever laughed so hard I dropped my drink or food.", "Everyone who has tells the quick story!"),
        GroupGamePrompt("gg_14", GroupGameType.NEVER_HAVE_I, "Never have I ever pretended to text so I wouldn't have to talk.", "Be honest—finger down!"),
        GroupGamePrompt("gg_15", GroupGameType.NEVER_HAVE_I, "Never have I ever stayed up until sunrise just talking or watching shows.", "Best late-night memory wins a cheer."),
        GroupGamePrompt("gg_16", GroupGameType.NEVER_HAVE_I, "Never have I ever walked into the wrong room or waved back at someone waving behind me.", "Show us the recovery move!"),
        // TWO TRUTHS
        GroupGamePrompt("gg_17", GroupGameType.TWO_TRUTHS, "Share 2 true travel/food moments and 1 fake one.", "Group votes on the lie before you reveal."),
        GroupGamePrompt("gg_18", GroupGameType.TWO_TRUTHS, "Share 2 true childhood stories and 1 made-up trouble story.", "Ask one follow-up question to catch the lie!"),
        GroupGamePrompt("gg_19", GroupGameType.TWO_TRUTHS, "Share 2 real hidden talents and 1 fake talent.", "Bonus laugh if you try acting it out."),
        // HOT SEAT
        GroupGamePrompt("gg_20", GroupGameType.HOT_SEAT, "Rapid Round: 1) Morning or night? 2) Sweet or salty? 3) Text or call? 4) Biggest pet peeve? 5) Dream city?", "Answer all 5 in under 20 seconds!"),
        GroupGamePrompt("gg_21", GroupGameType.HOT_SEAT, "Rapid Round: 1) Last app opened? 2) Best meal ever? 3) Favorite movie? 4) One goal this year? 5) First job?", "Group may ask 1 bonus question."),
        GroupGamePrompt("gg_22", GroupGameType.HOT_SEAT, "Rapid Round: 1) Worst fashion phase? 2) Hidden comfort song? 3) Celebrity crush? 4) Dream superpower? 5) Best friend trait?", "Keep it fast and friendly!"),
        // DEBATE ARENA
        GroupGamePrompt("gg_23", GroupGameType.DEBATE_ARENA, "Is pineapple on pizza a delicious win or a food crime?", "Each side gets 30 seconds to argue!"),
        GroupGamePrompt("gg_24", GroupGameType.DEBATE_ARENA, "Should movies stay 90 minutes long instead of 3 hours?", "Vote after both sides speak."),
        GroupGamePrompt("gg_25", GroupGameType.DEBATE_ARENA, "Is it better to be always 15 minutes early or 5 minutes late?", "Pick your team and stand strong."),
        GroupGamePrompt("gg_26", GroupGameType.DEBATE_ARENA, "Would you rather have free flights for life or free restaurant food for life?", "Convince one person to switch sides."),
        // TEAM TALK
        GroupGamePrompt("gg_27", GroupGameType.TEAM_TALK, "Your team has $100 to plan the coolest evening for the whole group. What is the plan?", "Compare ideas—most creative wins!"),
        GroupGamePrompt("gg_28", GroupGameType.TEAM_TALK, "You must invent a brand-new holiday for the whole world. What do people do on that day?", "Name the holiday and its food."),
        GroupGamePrompt("gg_29", GroupGameType.TEAM_TALK, "Pick 3 items your team would bring on a 7-day cabin trip with zero internet.", "Everyone must agree on all 3!"),
        // PLAYER PICKER
        GroupGamePrompt("gg_30", GroupGameType.PLAYER_PICKER, "Use the Player Picker below to choose who shares the next story or answers the card!", "Add your friends' names and tap Pick.")
    )

    val quizzes: List<SelfDiscoveryQuiz> = listOf(
        SelfDiscoveryQuiz(
            id = "quiz_talk_style",
            title = "What Is Your Talk Style?",
            subtitle = "See how you naturally connect with people (just for fun).",
            kind = "Fun Personality Check",
            accentColor = LavenderMind,
            questions = listOf(
                QuizQuestion(
                    "At a cozy dinner, what do you enjoy most?",
                    listOf(
                        QuizOption("Sharing big laughs and funny stories", "spark"),
                        QuizOption("Going deep on real life topics", "deep"),
                        QuizOption("Listening quietly and asking good questions", "guide"),
                        QuizOption("Debating wild ideas and what-ifs", "thinker")
                    )
                ),
                QuizQuestion(
                    "When a friend is having a bad day, you usually:",
                    listOf(
                        QuizOption("Crack a joke to lighten the room", "spark"),
                        QuizOption("Sit with them and talk through feelings", "deep"),
                        QuizOption("Make them tea and just listen", "guide"),
                        QuizOption("Help them map out smart next steps", "thinker")
                    )
                ),
                QuizQuestion(
                    "Your favorite kind of TalkDeck card is:",
                    listOf(
                        QuizOption("Funny stories and dares", "spark"),
                        QuizOption("Love, trust, and heart questions", "deep"),
                        QuizOption("Warm reflections and memories", "guide"),
                        QuizOption("Future tech, money, and debates", "thinker")
                    )
                ),
                QuizQuestion(
                    "After a long hangout, people usually remember that you:",
                    listOf(
                        QuizOption("Made everyone feel joyful", "spark"),
                        QuizOption("Got them to open up for real", "deep"),
                        QuizOption("Made everyone feel safe and heard", "guide"),
                        QuizOption("Shared ideas they kept thinking about", "thinker")
                    )
                )
            ),
            profiles = listOf(
                QuizResultProfile("spark", "The Warm Spark", "You bring lightness, humor, and easy energy into any room. People feel relaxed around you fast.", "When you crack jokes, do you also let people see your quiet side?"),
                QuizResultProfile("deep", "The Heart Opener", "You love real honesty over small talk. One good hour with you feels like ten normal hangouts.", "Who in your life gives you that same deep care back?"),
                QuizResultProfile("guide", "The Calm Listener", "People trust you with their honest thoughts because you never rush or judge them.", "Who gets to listen to YOUR stories when you need support?"),
                QuizResultProfile("thinker", "The Idea Explorer", "You love big questions, clever twists, and learning how other minds work.", "When was the last time someone changed your mind in a good way?")
            )
        ),
        SelfDiscoveryQuiz(
            id = "quiz_values",
            title = "What Matters Most To You?",
            subtitle = "A quick check on your top life value right now.",
            kind = "Values Discovery",
            accentColor = TealWave,
            questions = listOf(
                QuizQuestion(
                    "If you got an extra free week, you would spend it on:",
                    listOf(
                        QuizOption("Quiet rest, health, and slow mornings", "peace"),
                        QuizOption("Exploring a new place with no set plan", "freedom"),
                        QuizOption("Long meals with people you love", "connection"),
                        QuizOption("Building a dream project you care about", "growth")
                    )
                ),
                QuizQuestion(
                    "What bothers you most in daily life?",
                    listOf(
                        QuizOption("Constant noise, stress, and drama", "peace"),
                        QuizOption("Feeling trapped by strict rules", "freedom"),
                        QuizOption("Feeling distant or unseen by loved ones", "connection"),
                        QuizOption("Feeling stuck and not moving forward", "growth")
                    )
                ),
                QuizQuestion(
                    "Which compliment feels the best to hear?",
                    listOf(
                        QuizOption("Being with you feels so calm.", "peace"),
                        QuizOption("You really live life your own way.", "freedom"),
                        QuizOption("You are the best friend anyone could ask for.", "connection"),
                        QuizOption("You have come so far and inspire me.", "growth")
                    )
                )
            ),
            profiles = listOf(
                QuizResultProfile("peace", "Peace First", "A calm mind, kindness, and steady balance matter more than flashy wins.", "What is one noisy thing you can reduce this week?"),
                QuizResultProfile("freedom", "Freedom First", "You thrive with space, choice, and room to follow curiosity.", "Where do you want a little more breathing room right now?"),
                QuizResultProfile("connection", "People First", "Warm relationships and loyalty sit right at the center of your life.", "Who should you send a quick caring text to today?"),
                QuizResultProfile("growth", "Growth First", "Learning, trying new things, and stretching yourself keep you energized.", "What tiny win can you celebrate this week?")
            )
        ),
        SelfDiscoveryQuiz(
            id = "quiz_eq",
            title = "How Do You Handle Tough Talks?",
            subtitle = "Explore your emotional style during disagreements.",
            kind = "Emotional Check-in",
            accentColor = RoseHeart,
            questions = listOf(
                QuizQuestion(
                    "When someone upsets you, your first move is usually:",
                    listOf(
                        QuizOption("Take a breather so I don't say something harsh", "calm"),
                        QuizOption("Speak up right away to clear the air", "direct"),
                        QuizOption("Stay quiet and hope it blows over", "avoid")
                    )
                ),
                QuizQuestion(
                    "When a friend tells you that you hurt them, you feel:",
                    listOf(
                        QuizOption("Ready to listen and understand their side", "calm"),
                        QuizOption("Quick to explain what I meant first", "direct"),
                        QuizOption("Overwhelmed and tempted to shut down", "avoid")
                    )
                ),
                QuizQuestion(
                    "After a tough talk ends well, you usually:",
                    listOf(
                        QuizOption("Feel much closer and relieved", "calm"),
                        QuizOption("Check that both sides know the new plan", "direct"),
                        QuizOption("Feel tired and need quiet alone time", "avoid")
                    )
                )
            ),
            profiles = listOf(
                QuizResultProfile("calm", "Steady Navigator", "You keep warmth and patience alive even when feelings run hot.", "How do you remind others that pauses mean care, not coldness?"),
                QuizResultProfile("direct", "Clear Speaker", "You like solving problems fast and openly without letting tension linger.", "Does adding one softer check-in line help others hear you easier?"),
                QuizResultProfile("avoid", "Gentle Protector", "You hate hurting people or starting fights, so you often hold words inside.", "What small safe phrase helps you speak up sooner?")
            )
        )
    )

    val challenges: List<ChallengeItem> = listOf(
        ChallengeItem(
            id = "ch_daily",
            title = "Daily Talk Spark",
            description = "One simple, meaningful question every day to stay connected.",
            categoryLabel = "Daily",
            totalDays = 1,
            pointsReward = 20,
            badgeName = "Daily Spark",
            accentColor = AmberSpark,
            prompts = listOf("Ask someone you care about: 'What made you smile today, even for ten seconds?'")
        ),
        ChallengeItem(
            id = "ch_friend_7",
            title = "7-Day Friendship Boost",
            description = "Small daily talks to bring real warmth back to your friendships.",
            categoryLabel = "Friendship",
            totalDays = 7,
            pointsReward = 70,
            badgeName = "True Buddy",
            accentColor = TealWave,
            prompts = listOf(
                "Day 1: Send a friend one photo or memory that made you laugh.",
                "Day 2: Ask a friend what goal they are excited about this month.",
                "Day 3: Thank a friend for one specific time they had your back.",
                "Day 4: Ask: 'What song or show has been stuck in your head?'",
                "Day 5: Play one quick round of Would You Rather by text.",
                "Day 6: Check in on a quiet friend you haven't texted in a while.",
                "Day 7: Make a simple plan to meet, call, or grab a snack."
            )
        ),
        ChallengeItem(
            id = "ch_couple_7",
            title = "7-Day Closer Couple",
            description = "One warm check-in each night to grow trust and fun together.",
            categoryLabel = "Relationship",
            totalDays = 7,
            pointsReward = 80,
            badgeName = "Warm Hearts",
            accentColor = RoseHeart,
            prompts = listOf(
                "Day 1: Share one small thing I did lately that made you feel loved.",
                "Day 2: Talk about your favorite memory from our first year.",
                "Day 3: Spend 20 minutes with phones away and hold hands.",
                "Day 4: Ask: 'How can I make tomorrow slightly easier for you?'",
                "Day 5: Share one playful wish or dream date idea.",
                "Day 6: Ask what kind of touch or words help most on stressful days.",
                "Day 7: Give each other a real 20-second hug and say one promise for next week."
            )
        ),
        ChallengeItem(
            id = "ch_self_30",
            title = "30-Day Self-Discovery",
            description = "One honest question a day to know yourself a little better.",
            categoryLabel = "Personal",
            totalDays = 30,
            pointsReward = 200,
            badgeName = "Self Guide",
            accentColor = LavenderMind,
            prompts = List(30) { idx ->
                val list = listOf(
                    "What gave you energy today?",
                    "What drained you today?",
                    "Name one thing you are proud of from this week.",
                    "What boundary protected your peace today?",
                    "Who deserves a kind message from you?",
                    "What fear feels smaller than it did last year?",
                    "Write one sentence of kindness to yourself.",
                    "What simple joy did you notice today?",
                    "What habit helps you sleep or rest better?",
                    "What mistake taught you something useful?"
                )
                "Day ${idx + 1}: ${list[idx % list.size]}"
            }
        ),
        ChallengeItem(
            id = "ch_deep_5",
            title = "Deep Talk Week",
            description = "Move past 'How are you?' with 5 real, open questions.",
            categoryLabel = "Deep",
            totalDays = 5,
            pointsReward = 60,
            badgeName = "Deep Diver",
            accentColor = SkyTech,
            prompts = listOf(
                "Day 1: What truth took you the longest to learn?",
                "Day 2: When do you feel most like your real self?",
                "Day 3: What hard season shaped who you are today?",
                "Day 4: What matters most to you right now—peace, love, freedom, or growth?",
                "Day 5: What kind of person do you hope to be five years from now?"
            )
        ),
        ChallengeItem(
            id = "ch_weekend",
            title = "Weekend Bond Pack",
            description = "3 fun, slow questions for Friday night, Saturday, and Sunday.",
            categoryLabel = "Weekend",
            totalDays = 3,
            pointsReward = 40,
            badgeName = "Weekend Host",
            accentColor = GoldBadge,
            prompts = listOf(
                "Friday: Share the funniest moment from your week.",
                "Saturday: Plan a tiny adventure you have never done in your town.",
                "Sunday: Share one thing you are grateful for and one wish for next week."
            )
        ),
        ChallengeItem(
            id = "ch_family",
            title = "Family Bonding",
            description = "Warm stories and laughter across generations.",
            categoryLabel = "Family",
            totalDays = 5,
            pointsReward = 55,
            badgeName = "Family Bridge",
            accentColor = AmberSpark,
            prompts = listOf(
                "Day 1: Ask a relative about their favorite childhood game.",
                "Day 2: Share one family meal everyone still misses.",
                "Day 3: Thank someone at home for one invisible chore they do.",
                "Day 4: Ask: 'What was your very first job like?'",
                "Day 5: Look through 5 old photos together and laugh."
            )
        ),
        ChallengeItem(
            id = "ch_comm",
            title = "Better Listening",
            description = "Build calmer, clearer talks in 5 easy steps.",
            categoryLabel = "Communication",
            totalDays = 5,
            pointsReward = 65,
            badgeName = "Active Listener",
            accentColor = EmeraldGrowth,
            prompts = listOf(
                "Day 1: Listen to someone finish a full story without interrupting.",
                "Day 2: Repeat back what you heard in simple words to make sure it's right.",
                "Day 3: Ask 'Do you want advice or just a listener?' before responding.",
                "Day 4: Give one specific compliment instead of a general one.",
                "Day 5: Put your phone face down during every face-to-face chat today."
            )
        )
    )
}
