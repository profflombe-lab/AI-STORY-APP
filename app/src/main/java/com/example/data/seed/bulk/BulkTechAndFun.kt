package com.example.data.seed.bulk

import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType

object BulkTechAndFun {
    private fun t(id: String, sub: String, topic: String, mood: Mood, type: QuestionType, depth: DepthLevel, text: String, followUp: String) =
        bq(id, "modern_tech", sub, topic, mood, type, depth, bulkAllPartners, text, followUp)

    private fun fn(id: String, sub: String, topic: String, mood: Mood, type: QuestionType, depth: DepthLevel, text: String, followUp: String) =
        bq(id, "fun_entertainment", sub, topic, mood, type, depth, bulkFriendPartners, text, followUp)

    val techQuestions: List<QuestionItem> = listOf(
        t("bt_01", "tech_future", "Technology", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What part of your daily life do you happily hand over to smart devices—and what stays strictly human?", "Where do you draw the line?"),
        t("bt_02", "tech_future", "Technology", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Do easy answers online make people smarter, or less likely to think deeply?", "Are you seeing both already?"),
        t("bt_03", "tech_future", "Technology", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Would you trust a computer-assisted diagnosis over a doctor's judgment?", "What does a human bring that software can't?"),
        t("bt_04", "tech_future", "Technology", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "If a computer helps write a love letter or apology, do the words still feel personal?", "Why does effort matter behind words?"),
        t("bt_05", "tech_future", "Technology", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.DEEP, "Is it fair for companies to use artists' work without paying them?", "Where do you draw the line?"),
        t("bt_06", "tech_future", "Technology", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Which jobs feel safe from automation twenty years from now?", "And which jobs might change the most?"),
        t("bt_07", "tech_future", "Technology", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What embarrassing or weird message have you asked a friend to help you word?", "Did the other person notice?"),
        t("bt_08", "tech_future", "Technology", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "If a virtual character feels like a real friend, is spending time with it healthy or lonely?", "What is real friendship made of?"),
        t("bt_09", "tech_future", "Technology", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Should schools limit online answer tools or teach students how to question what they read?", "What skill matters most when answers are easy to find?"),
        t("bt_10", "tech_future", "Technology", Mood.THOUGHT_PROVOKING, QuestionType.HYPOTHETICAL, DepthLevel.MEDIUM, "If you could leave a lifelike recording of yourself for your family, would they find it comforting?", "Could it ever feel like too much?"),
        t("bt_11", "tech_future", "Technology", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.DEEP, "When edited videos look completely real, how can people decide what to trust?", "What habits help you check a story?"),
        t("bt_12", "tech_future", "Technology", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.MEDIUM, "If machines did half of today's work, how should people share the benefits?", "What would you do with a free day?"),
        t("bt_13", "social_media", "Social Media", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "If likes and follower counts vanished tomorrow, who would suddenly stop posting?", "Would you post more or less?"),
        t("bt_14", "social_media", "Social Media", Mood.RESPECTFUL_HARD, QuestionType.OPEN, DepthLevel.MEDIUM, "Be honest: which app secretly makes you compare your life and feel worse?", "Why haven't you deleted it yet?"),
        t("bt_15", "social_media", "Social Media", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What kind of post makes you hit mute in under two seconds?", "Subtle bragging or vague drama quotes?"),
        t("bt_16", "social_media", "Social Media", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Should parents post photos of their young kids online before the kids can consent?", "Does private vs public change your answer?"),
        t("bt_17", "social_media", "Social Media", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "How fake is the average happy couple post online?", "What makes real love look boring on camera?"),
        t("bt_18", "social_media", "Social Media", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "Do online comment sections reveal who people really are—or create monsters?", "Why does anonymity make cruelty cheap?"),
        t("bt_19", "social_media", "Social Media", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What account or creator genuinely made your life calmer or wiser?", "What did you unfollow to protect peace?"),
        t("bt_20", "social_media", "Social Media", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Should your partner follow exes and old flings on social media?", "Is 'it's just an app' a fair excuse?"),
        t("bt_21", "social_media", "Social Media", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "How long after meeting someone new do you wait before casually stalking their profile?", "Ever accidentally liked a four-year-old photo?"),
        t("bt_22", "social_media", "Social Media", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Has cancel culture saved real accountability or just turned mobs into judges?", "Where is the line between critique and cruelty?"),
        t("bt_23", "social_media", "Social Media", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Would you go completely offline for thirty days if it paid you nothing?", "What scares you about missing out?"),
        t("bt_24", "social_media", "Social Media", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "Are short videos slowly rewiring how long we can enjoy a slow book or real conversation?", "When did you last feel bored cleanly?"),
        t("bt_25", "digital_habits", "Phones", Mood.DIRECT, QuestionType.OPEN, DepthLevel.LIGHT, "What's your honest daily screen time—and which app is robbing you blind?", "Did guessing beat checking the real number?"),
        t("bt_26", "digital_habits", "Phones", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "Have you ever opened your phone to check the time and ended up scrolling for twenty minutes?", "Still forgot what time it was?"),
        t("bt_27", "digital_habits", "Phones", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Should phones be banned face-down from the dinner table during every meal?", "Who breaks that rule fastest in your house?"),
        t("bt_28", "digital_habits", "Phones", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Do you grab your phone within sixty seconds of waking up?", "How differently does your morning feel without it?"),
        t("bt_29", "digital_habits", "Phones", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "Are you a clean inbox zero person or someone with 14,000 unread emails?", "Does chaos stress you or comfort you?"),
        t("bt_30", "digital_habits", "Phones", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Is checking 'read receipts' and 'last seen' healthy, or pure overthinking fuel?", "Should every app kill those features?"),
        t("bt_31", "digital_habits", "Phones", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.MEDIUM, "How much privacy have you quietly traded away for free convenience?", "Would you pay monthly for zero tracking?"),
        t("bt_32", "digital_habits", "Phones", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "Voice notes: love them, tolerate them, or instantly annoyed when one hits four minutes?", "What's the longest voice note you've survived?"),
        t("bt_33", "digital_habits", "Phones", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "When your phone dies in public with no charger, do you feel panicked or weirdly free?", "Could you still find home without GPS?"),
        t("bt_34", "digital_habits", "Phones", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "What analog thing from before smartphones do you secretly miss most?", "Mixtapes, paper maps, or knocking on doors?"),
        t("bt_35", "digital_habits", "Phones", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "How many browser tabs do you have open right now—be truthful?", "Are you ever actually going to read them?"),
        t("bt_36", "digital_habits", "Phones", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Does texting make us closer all day—or steal real face-to-face depth?", "When is a 5-minute call better than 40 texts?"),
        t("bt_37", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Should billionaires even exist while families struggle for basic groceries?", "Where does fair reward cross into excess?"),
        t("bt_38", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Is a four-day work week the future of health, or would productivity collapse?", "Which industries could do it tomorrow?"),
        t("bt_39", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Should college degrees still be required for good jobs, or are skills enough?", "What did school actually teach you best?"),
        t("bt_40", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.DEEP, "Is modern medicine lengthening life nicely, or forgetting quality of living?", "What makes old age rich?"),
        t("bt_41", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Should cash stay forever so purchases stay private, or go 100% digital?", "Who loses most in a cashless town?"),
        t("bt_42", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Is space exploration worth billions right now while earth has huge problems?", "Does big dreaming solve earthly issues too?"),
        t("bt_43", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Should influencers have to clearly label every single edited photo and filter?", "Would that actually help teens feel better?"),
        t("bt_44", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Are dating apps helping shy people find love—or turning humans into fast shopping?", "Would you prefer a real-life setup?"),
        t("bt_45", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Is extreme free speech worth protecting even ugly opinions?", "Who should ever be trusted to draw the line?"),
        t("bt_46", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.DEEP, "Do modern cities make life richer with options or lonelier with crowds?", "Which lifestyle fits your soul?"),
        t("bt_47", "debates", "Big Debates", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Should tipping culture vanish and wages just be included honestly in prices?", "Would service get better or worse?"),
        t("bt_48", "tech_future", "Technology", Mood.INTELLECTUAL, QuestionType.HYPOTHETICAL, DepthLevel.MEDIUM, "If you could erase one modern invention permanently to make people happier, which would you choose?", "What would happen the week after it's gone?")
    )

    val funQuestions: List<QuestionItem> = listOf(
        fn("bfu_01", "hypothetical", "What If", Mood.FUNNY, QuestionType.HYPOTHETICAL, DepthLevel.LIGHT, "If animals suddenly started leaving Yelp reviews of humans, what would your pet write?", "How many stars do you actually get?"),
        fn("bfu_02", "hypothetical", "What If", Mood.FUNNY, QuestionType.WOULD_YOU_RATHER, DepthLevel.LIGHT, "Would you rather have a rewind button for awkward jokes or a mute button for loud chewers?", "Which one saves your sanity daily?"),
        fn("bfu_03", "hypothetical", "What If", Mood.FUNNY, QuestionType.HYPOTHETICAL, DepthLevel.LIGHT, "If you had to survive one zombie apocalypse with the last person you texted, are you dead or thriving?", "Who carries the weapons?"),
        fn("bfu_04", "hypothetical", "What If", Mood.FUNNY, QuestionType.WOULD_YOU_RATHER, DepthLevel.LIGHT, "Would you rather speak every language fluently or talk strictly to dogs and cats?", "Which animal spills the best gossip?"),
        fn("bfu_05", "hypothetical", "What If", Mood.FUNNY, QuestionType.HYPOTHETICAL, DepthLevel.LIGHT, "If a dramatic theme song played every time you walked into a room, what song plays?", "And what plays when you trip?"),
        fn("bfu_06", "hypothetical", "What If", Mood.FUNNY, QuestionType.HYPOTHETICAL, DepthLevel.LIGHT, "You win $10,000, but you must spend it on something totally useless in 24 hours—what do you buy?", "No gifts, no investing!"),
        fn("bfu_07", "hypothetical", "What If", Mood.FUNNY, QuestionType.WOULD_YOU_RATHER, DepthLevel.LIGHT, "Would you rather always have to whisper everything or always shout your thoughts?", "Which job gets ruined faster?"),
        fn("bfu_08", "hypothetical", "What If", Mood.FUNNY, QuestionType.HYPOTHETICAL, DepthLevel.LIGHT, "If you could instantly ban one tiny daily annoyance forever, what vanishes?", "Slow walkers, buffering Wi-Fi, or wet socks?"),
        fn("bfu_09", "hypothetical", "What If", Mood.FUNNY, QuestionType.HYPOTHETICAL, DepthLevel.LIGHT, "If your life were a sitcom, what is the exact title of this current season?", "Who is the chaos sidekick?"),
        fn("bfu_10", "hypothetical", "What If", Mood.FUNNY, QuestionType.WOULD_YOU_RATHER, DepthLevel.LIGHT, "Would you rather fight one horse-sized duck or one hundred duck-sized horses?", "Explain your battle plan cleanly!"),
        fn("bfu_11", "hypothetical", "What If", Mood.FUNNY, QuestionType.HYPOTHETICAL, DepthLevel.LIGHT, "If you became invisible for one totally harmless afternoon, what prank do you pull?", "Who panics first?"),
        fn("bfu_12", "hypothetical", "What If", Mood.FUNNY, QuestionType.HYPOTHETICAL, DepthLevel.LIGHT, "If you could replace handshakes worldwide with one absurd greeting, what's the move?", "High-five, spin, or bow?"),
        fn("bfu_13", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "What's the funniest mistake you made while trying desperately to look cool?", "Did anyone catch it on video?"),
        fn("bfu_14", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "Tell me about a time you laughed so hard at the worst possible moment you had to fake coughing.", "Funeral, meeting, or quiet class?"),
        fn("bfu_15", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "What is the most confident wrong thing you ever said out loud before getting corrected?", "How smoothly did you recover?"),
        fn("bfu_16", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "What's the weirdest text you accidentally sent to the completely wrong person?", "Did you panic-explain or blame autocorrect?"),
        fn("bfu_17", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "Tell me your worst haircut disaster—and how long you wore a hat.", "Did you tip the barber anyway?"),
        fn("bfu_18", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "What childhood lie did you tell with total confidence that your parents knew immediately?", "Did they play along?"),
        fn("bfu_19", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "What's the dumbest injury you ever got that sounds fake when explained?", "Tell the epic lie vs the real truth!"),
        fn("bfu_20", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "Have you ever waved enthusiastically back at someone waving at the person behind you?", "How did you pretend to scratch your head?"),
        fn("bfu_21", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "What cooking fail made even the smoke alarm give up on you?", "Did you still eat it?"),
        fn("bfu_22", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "What's the funniest misunderstanding between two languages or accents you've witnessed?", "Could you keep a straight face?"),
        fn("bfu_23", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "Tell me about a time you walked into the totally wrong car, room, or group.", "How many seconds until you realized?"),
        fn("bfu_24", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "What rumor in school was so wild it actually made you sound cooler?", "Did you deny it or enjoy the fame?"),
        fn("bfu_25", "pop_culture", "Entertainment", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "Which movie villain secretly made way more sense than the hero?", "Defend your villain right now!"),
        fn("bfu_26", "pop_culture", "Entertainment", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What terrible show or movie do you shamelessly love while critics trash it?", "What's your guilty comfort rewatch?"),
        fn("bfu_27", "pop_culture", "Entertainment", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "If you had to perform one song on karaoke right now for $1,000, what's your weapon?", "Are you singing serious or full drama?"),
        fn("bfu_28", "pop_culture", "Entertainment", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "Which famous actor could play you in a chaotic comedy movie about your life?", "Who definitely shouldn't play you?"),
        fn("bfu_29", "pop_culture", "Entertainment", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What movie plot falls completely apart the second someone sends one normal text?", "Name the guilty classic!"),
        fn("bfu_30", "pop_culture", "Entertainment", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "Which fictional reality TV show would you crush—and which one eliminates you in episode one?", "Would you be villain or comic relief?"),
        fn("bfu_31", "pop_culture", "Entertainment", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What song makes you automatically drive five miles faster on an open road?", "Skip or scream-sing?"),
        fn("bfu_32", "pop_culture", "Entertainment", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "If you could erase your memory of one legendary show just to binge it fresh, which one?", "How many hours of sleep disappear?"),
        fn("bfu_33", "pop_culture", "Entertainment", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What overrated movie everyone worships honestly bored you to tears?", "Brace yourself for debate!"),
        fn("bfu_34", "pop_culture", "Entertainment", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What animated character actually matches your personality way too closely?", "Own up to it!"),
        fn("bfu_35", "pop_culture", "Entertainment", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What old video game, board game, or card game turns sweet friends into ruthless enemies?", "Who flips the table first?"),
        fn("bfu_36", "pop_culture", "Entertainment", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "If two fictional heroes fought in a parking lot, who wins and why?", "No superpowers allowed—pure chaos!"),
        fn("bfu_37", "food_travel", "Food & Laughs", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What weird food combination do you swear is amazing while everyone looks disgusted?", "Will you share a bite right now?"),
        fn("bfu_38", "food_travel", "Food & Laughs", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What popular food is wildly overrated and you refuse to pretend otherwise?", "Say it loud and watch the room turn!"),
        fn("bfu_39", "food_travel", "Food & Laughs", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "You get one last midnight snack table—only three items allowed. What's on it?", "What drink seals the deal?"),
        fn("bfu_40", "food_travel", "Food & Laughs", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "If you had to eat only one country's food for the rest of your life, which country wins?", "Hardest dish to give up?"),
        fn("bfu_41", "food_travel", "Food & Laughs", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What's your exact ridiculous order when you're hungry and impatient?", "Are you nice to waiters or silently glaring?"),
        fn("bfu_42", "food_travel", "Food & Laughs", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "Would you survive on a deserted island with your best friend—or who gets voted off first?", "What totally useless item did you pack?"),
        fn("bfu_43", "hypothetical", "What If", Mood.FUNNY, QuestionType.HYPOTHETICAL, DepthLevel.LIGHT, "If aliens landed and demanded one snack to prove humanity deserves peace, what do you hand them?", "No pressure—earth depends on you!"),
        fn("bfu_44", "funny_stories", "Funny Story", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What fake talent or completely useless superpower do you proudly brag about?", "Can you prove it right now?"),
        fn("bfu_45", "pop_culture", "Entertainment", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "If you opened a comedy club tonight, what everyday topic would fill your first five minutes?", "Who's sitting nervously in row one?"),
        fn("bfu_46", "hypothetical", "What If", Mood.FUNNY, QuestionType.WOULD_YOU_RATHER, DepthLevel.LIGHT, "Would you rather accidentally reply-all to a meme at work or slip softly into a fountain on a first date?", "Which story haunts you longer?")
    )
}
