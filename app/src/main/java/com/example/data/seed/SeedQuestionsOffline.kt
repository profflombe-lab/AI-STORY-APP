package com.example.data.seed

import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.Partner
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType

object SeedQuestionsOffline {
    private val partners = listOf(
        Partner.ANYONE, Partner.BEST_FRIEND, Partner.NEW_FRIEND, Partner.FAMILY,
        Partner.GROUP, Partner.COLLEAGUE, Partner.BOYFRIEND, Partner.GIRLFRIEND,
        Partner.HUSBAND, Partner.WIFE
    )

    private fun q(
        id: String,
        category: String,
        subCategory: String,
        topic: String,
        text: String,
        followUp: String,
        mood: Mood = Mood.CASUAL,
        type: QuestionType = QuestionType.OPEN,
        depth: DepthLevel = DepthLevel.MEDIUM
    ) = QuestionItem(
        id = id,
        text = text,
        followUp = followUp,
        categoryId = category,
        subCategoryId = subCategory,
        topic = topic,
        mood = mood,
        type = type,
        depth = depth,
        partners = partners,
        tags = listOf(category, subCategory),
        popularity = 70 + Math.floorMod(id.hashCode(), 28),
        isNew = true
    )

    val questions: List<QuestionItem> = listOf(
        q("oh_01", "health_wellbeing", "healthy_habits", "Healthy Habits", "What small habit makes your day noticeably better?", "How did you make it stick?", depth = DepthLevel.LIGHT),
        q("oh_02", "health_wellbeing", "healthy_habits", "Healthy Habits", "Which healthy routine do you find genuinely enjoyable rather than forced?", "What would make it easier to do more often?", Mood.PERSONAL),
        q("oh_03", "health_wellbeing", "rest_balance", "Rest & Balance", "What helps you switch off when your mind is still busy?", "When did you last give yourself a proper break?", Mood.THOUGHT_PROVOKING),
        q("oh_04", "health_wellbeing", "rest_balance", "Rest & Balance", "Would you rather have one completely free day each week or a shorter workday every day?", "How would you spend that extra time?", Mood.INTELLECTUAL, QuestionType.WOULD_YOU_RATHER),
        q("oh_05", "health_wellbeing", "body_mind", "Body & Mind", "What kind of movement makes you feel more like yourself?", "Do you prefer doing it alone or with someone?", Mood.PERSONAL),
        q("oh_06", "health_wellbeing", "body_mind", "Body & Mind", "How can you tell when stress is affecting your body?", "What is one thing that helps you recover?", Mood.THOUGHT_PROVOKING),
        q("oh_07", "health_wellbeing", "wellbeing_goals", "Wellbeing Goals", "If you could improve one part of your wellbeing this year, what would you choose?", "What is a realistic first step?", Mood.DEEP, QuestionType.REFLECTION, DepthLevel.DEEP),
        q("oh_08", "health_wellbeing", "wellbeing_goals", "Wellbeing Goals", "What does feeling healthy mean to you beyond a number on a scale?", "Has your definition changed over time?", Mood.THOUGHT_PROVOKING, depth = DepthLevel.DEEP),
        q("oh_09", "health_wellbeing", "healthy_habits", "Healthy Habits", "Which everyday choice gives you the most energy later in the day?", "How could you make that choice your default?", Mood.PERSONAL),
        q("oh_10", "health_wellbeing", "healthy_habits", "Healthy Habits", "What is a health tip you tried that actually worked for you?", "Who or what helped you discover it?", Mood.CASUAL, QuestionType.EXPERIENCE),
        q("oh_11", "health_wellbeing", "rest_balance", "Rest & Balance", "What is your favorite way to spend a slow, unplanned morning?", "What usually gets in the way of doing that?", Mood.CASUAL, depth = DepthLevel.LIGHT),
        q("oh_12", "health_wellbeing", "rest_balance", "Rest & Balance", "How do you know when you need to say no and protect your time?", "What boundary would help you feel more rested?", Mood.THOUGHT_PROVOKING, QuestionType.REFLECTION),
        q("oh_13", "health_wellbeing", "body_mind", "Body & Mind", "What activity helps you feel grounded when your thoughts are racing?", "Would you recommend it to a friend?", Mood.THOUGHT_PROVOKING),
        q("oh_14", "health_wellbeing", "body_mind", "Body & Mind", "What is one kind thing you wish people understood about mental wellbeing?", "How can friends offer support without assuming?", Mood.EMOTIONAL, depth = DepthLevel.DEEP),
        q("oh_15", "health_wellbeing", "wellbeing_goals", "Wellbeing Goals", "What wellbeing goal would feel meaningful even if nobody else noticed?", "What would progress look like in a month?", Mood.PERSONAL, QuestionType.REFLECTION),
        q("oh_16", "health_wellbeing", "wellbeing_goals", "Wellbeing Goals", "Would you rather have more energy every day or feel calmer under pressure?", "What small routine could move you toward it?", Mood.INTELLECTUAL, QuestionType.WOULD_YOU_RATHER),

        q("lc_01", "learning_curiosity", "new_skills", "New Skills", "What skill would you love to learn if you had a patient teacher?", "What would you make or do with it?", Mood.CASUAL, QuestionType.HYPOTHETICAL, DepthLevel.LIGHT),
        q("lc_02", "learning_curiosity", "new_skills", "New Skills", "What is something useful you taught yourself without a class?", "What resource helped you most?", Mood.PERSONAL, QuestionType.EXPERIENCE),
        q("lc_03", "learning_curiosity", "school_days", "School Days", "Which teacher helped you see yourself differently?", "What did they notice in you?", Mood.EMOTIONAL, QuestionType.EXPERIENCE, DepthLevel.DEEP),
        q("lc_04", "learning_curiosity", "school_days", "School Days", "What school subject would you enjoy more if it were taught differently?", "How would you change the lesson?", Mood.INTELLECTUAL),
        q("lc_05", "learning_curiosity", "big_questions", "Big Questions", "What question do you wish people asked each other more often?", "What answer would you give today?", Mood.THOUGHT_PROVOKING, depth = DepthLevel.DEEP),
        q("lc_06", "learning_curiosity", "big_questions", "Big Questions", "Would you rather know the answer to every question or keep discovering new mysteries?", "Which mystery would you investigate first?", Mood.INTELLECTUAL, QuestionType.WOULD_YOU_RATHER),
        q("lc_07", "learning_curiosity", "learning_style", "Learning Style", "Do you learn best by reading, watching, listening, or trying it yourself?", "What is a time that approach worked really well?", Mood.PERSONAL),
        q("lc_08", "learning_curiosity", "learning_style", "Learning Style", "What opinion have you changed after learning more about a subject?", "What evidence or experience changed your mind?", Mood.THOUGHT_PROVOKING, QuestionType.REFLECTION, DepthLevel.DEEP),
        q("lc_09", "learning_curiosity", "new_skills", "New Skills", "What practical skill do you think everyone should learn before adulthood?", "When would that skill come in handy?", Mood.INTELLECTUAL),
        q("lc_10", "learning_curiosity", "new_skills", "New Skills", "What is a skill you learned the hard way through practice?", "What would you tell a beginner?", Mood.PERSONAL, QuestionType.EXPERIENCE),
        q("lc_11", "learning_curiosity", "school_days", "School Days", "What school project or assignment are you still proud of?", "What made it memorable?", Mood.CASUAL, QuestionType.EXPERIENCE, DepthLevel.LIGHT),
        q("lc_12", "learning_curiosity", "school_days", "School Days", "What important life skill do you wish school had taught you?", "How did you end up learning it?", Mood.THOUGHT_PROVOKING),
        q("lc_13", "learning_curiosity", "big_questions", "Big Questions", "If you could get a clear answer to one question about the world, what would you ask?", "Would the answer change how you live?", Mood.INTELLECTUAL, QuestionType.HYPOTHETICAL, DepthLevel.DEEP),
        q("lc_14", "learning_curiosity", "big_questions", "Big Questions", "What topic can make you lose track of time when you start learning about it?", "What was the first thing that hooked you?", Mood.CASUAL),
        q("lc_15", "learning_curiosity", "learning_style", "Learning Style", "What helps you remember a new idea after the lesson is over?", "How do you use that idea in real life?", Mood.PERSONAL),
        q("lc_16", "learning_curiosity", "learning_style", "Learning Style", "Would you rather learn a subject from an expert or explore it with curious friends?", "What makes that way of learning work for you?", Mood.INTELLECTUAL, QuestionType.WOULD_YOU_RATHER),

        q("ne_01", "nature_environment", "outdoor_memories", "Outdoor Memories", "Where is your favorite place to get fresh air and clear your head?", "What do you notice there that you miss indoors?", Mood.CASUAL, depth = DepthLevel.LIGHT),
        q("ne_02", "nature_environment", "outdoor_memories", "Outdoor Memories", "What outdoor memory from childhood can you still picture clearly?", "Who was there with you?", Mood.EMOTIONAL, QuestionType.EXPERIENCE),
        q("ne_03", "nature_environment", "animals", "Animals", "If you could spend a day observing any animal in the wild, which would you choose?", "What would you hope to learn from it?", Mood.INTELLECTUAL, QuestionType.HYPOTHETICAL),
        q("ne_04", "nature_environment", "animals", "Animals", "What animal encounter has stayed with you the longest?", "Did it change how you think about animals?", Mood.PERSONAL, QuestionType.EXPERIENCE),
        q("ne_05", "nature_environment", "seasons_weather", "Seasons & Weather", "Which kind of weather makes you feel happiest to be outside?", "What is your ideal plan for that day?", Mood.CASUAL, depth = DepthLevel.LIGHT),
        q("ne_06", "nature_environment", "seasons_weather", "Seasons & Weather", "Does a change of season affect your mood or energy?", "Is there a season you look forward to most?", Mood.THOUGHT_PROVOKING, QuestionType.REFLECTION),
        q("ne_07", "nature_environment", "caring_for_earth", "Caring for Earth", "What practical change would make it easier for people to waste less?", "Would you adopt that change yourself?", Mood.INTELLECTUAL, QuestionType.BELIEF),
        q("ne_08", "nature_environment", "caring_for_earth", "Caring for Earth", "What place in nature do you hope future generations can still enjoy?", "What could help protect it?", Mood.SERIOUS, depth = DepthLevel.DEEP),
        q("ne_09", "nature_environment", "outdoor_memories", "Outdoor Memories", "What outdoor activity would you like to try for the first time?", "Who would you invite to join you?", Mood.CASUAL, QuestionType.HYPOTHETICAL),
        q("ne_10", "nature_environment", "outdoor_memories", "Outdoor Memories", "Have you ever watched a sunset or sunrise that felt unforgettable?", "Where were you, and who was there?", Mood.EMOTIONAL, QuestionType.EXPERIENCE, DepthLevel.LIGHT),
        q("ne_11", "nature_environment", "animals", "Animals", "If you could understand one animal for a day, which would you choose?", "What would you ask it first?", Mood.FUNNY, QuestionType.HYPOTHETICAL),
        q("ne_12", "nature_environment", "animals", "Animals", "What animal do you think has a personality most like yours?", "What trait do you share?", Mood.CASUAL),
        q("ne_13", "nature_environment", "seasons_weather", "Seasons & Weather", "What is the coziest thing to do on a rainy day?", "What food or drink belongs with it?", Mood.CASUAL, depth = DepthLevel.LIGHT),
        q("ne_14", "nature_environment", "seasons_weather", "Seasons & Weather", "Would you choose a place with long summers or crisp winters?", "What would your ideal day there look like?", Mood.INTELLECTUAL, QuestionType.WOULD_YOU_RATHER),
        q("ne_15", "nature_environment", "caring_for_earth", "Caring for Earth", "What local park, beach, or trail deserves more care and attention?", "What is one helpful thing people could do there?", Mood.PERSONAL),
        q("ne_16", "nature_environment", "caring_for_earth", "Caring for Earth", "Should protecting nature be mostly a personal responsibility or a government priority?", "What makes shared action effective?", Mood.CONTROVERSIAL, QuestionType.DEBATE, DepthLevel.DEEP),

        q("he_01", "hobbies_everyday", "free_time", "Free Time", "What do you naturally reach for when you finally have an hour to yourself?", "Would you like to make more time for it?", Mood.CASUAL, depth = DepthLevel.LIGHT),
        q("he_02", "hobbies_everyday", "free_time", "Free Time", "What hobby would you try if you did not have to be good at it?", "Would you rather learn alone or with a group?", Mood.FUNNY, QuestionType.HYPOTHETICAL),
        q("he_03", "hobbies_everyday", "simple_joys", "Simple Joys", "What ordinary thing can reliably make you smile?", "Who first introduced you to it?", Mood.EMOTIONAL, depth = DepthLevel.LIGHT),
        q("he_04", "hobbies_everyday", "simple_joys", "Simple Joys", "What is your perfect low-cost afternoon?", "What small detail would make it even better?", Mood.CASUAL, QuestionType.HYPOTHETICAL),
        q("he_05", "hobbies_everyday", "personal_style", "Personal Style", "What item do you own that feels most like you?", "What story comes with it?", Mood.PERSONAL, QuestionType.EXPERIENCE),
        q("he_06", "hobbies_everyday", "personal_style", "Personal Style", "Do you prefer a familiar favorite or trying something new when you shop, eat, or travel?", "When did taking a chance pay off?", Mood.INTELLECTUAL, QuestionType.WOULD_YOU_RATHER),
        q("he_07", "hobbies_everyday", "daily_routines", "Daily Routines", "What part of your daily routine would you miss if it disappeared?", "How could you make more room for it?", Mood.THOUGHT_PROVOKING, QuestionType.REFLECTION),
        q("he_08", "hobbies_everyday", "daily_routines", "Daily Routines", "What is one small upgrade that would make an ordinary weekday feel special?", "When could you try it next?", Mood.CASUAL, depth = DepthLevel.LIGHT),
        q("he_09", "hobbies_everyday", "free_time", "Free Time", "Which hobby would you be excited to share with a friend?", "What makes it fun to do together?", Mood.PERSONAL),
        q("he_10", "hobbies_everyday", "free_time", "Free Time", "What do you enjoy doing that surprises people who only know you casually?", "How did you first get into it?", Mood.FUNNY, QuestionType.EXPERIENCE),
        q("he_11", "hobbies_everyday", "simple_joys", "Simple Joys", "What is a small treat you look forward to during an ordinary week?", "Who would you share it with?", Mood.CASUAL, depth = DepthLevel.LIGHT),
        q("he_12", "hobbies_everyday", "simple_joys", "Simple Joys", "What simple pleasure became more meaningful as you got older?", "What do you appreciate about it now?", Mood.THOUGHT_PROVOKING),
        q("he_13", "hobbies_everyday", "personal_style", "Personal Style", "What color, scent, or sound would you choose to represent your current season of life?", "Why does it fit right now?", Mood.THOUGHT_PROVOKING, QuestionType.REFLECTION),
        q("he_14", "hobbies_everyday", "personal_style", "Personal Style", "What personal preference do you defend even when everyone else disagrees?", "Has anyone ever convinced you to change it?", Mood.FUNNY),
        q("he_15", "hobbies_everyday", "daily_routines", "Daily Routines", "What is the first thing you like to do after a busy day is over?", "What helps you feel at home again?", Mood.PERSONAL),
        q("he_16", "hobbies_everyday", "daily_routines", "Daily Routines", "If you could remove one boring task from your week forever, which would go?", "What would you do with the time instead?", Mood.FUNNY, QuestionType.HYPOTHETICAL)
    )
}
