package com.example.data.seed

import com.example.data.model.Category
import com.example.data.model.FeaturedCollectionDef
import com.example.data.model.SubCategory
import com.example.ui.theme.AmberSpark
import com.example.ui.theme.CoralAlert
import com.example.ui.theme.EmeraldGrowth
import com.example.ui.theme.GoldBadge
import com.example.ui.theme.LavenderMind
import com.example.ui.theme.RoseHeart
import com.example.ui.theme.SkyTech
import com.example.ui.theme.TealWave

object SeedCategoriesAndMeta {

    val categories: List<Category> = listOf(
        Category(
            id = "relationships",
            name = "Relationships & Romance",
            shortName = "Love",
            description = "Dating, trust, love, hard moments, and growing close.",
            iconKey = "favorite",
            accentColor = RoseHeart,
            subCategories = listOf(
                SubCategory("dating", "Dating", "Early sparks, first dates, and green flags"),
                SubCategory("marriage", "Marriage", "Building a long, happy life together"),
                SubCategory("intimacy", "Intimacy", "Feeling safe, wanted, and close"),
                SubCategory("trust", "Trust", "Honesty, loyalty, and keeping promises"),
                SubCategory("jealousy", "Jealousy", "Handling envy and fear of losing someone"),
                SubCategory("cheating", "Cheating", "Betrayal, boundaries, and healing"),
                SubCategory("breakups", "Breakups", "Letting go and starting fresh")
            )
        ),
        Category(
            id = "personal_growth",
            name = "Personal Development",
            shortName = "Growth",
            description = "Habits, fears, dreams, mistakes, and knowing yourself.",
            iconKey = "self_improvement",
            accentColor = LavenderMind,
            subCategories = listOf(
                SubCategory("self_awareness", "Self-Awareness", "Understanding how you think and feel"),
                SubCategory("mistakes", "Mistakes & Lessons", "What hard times taught you"),
                SubCategory("ambition", "Ambition", "Big dreams and where you want to go"),
                SubCategory("habits", "Habits & Peace", "Daily routines that help or hurt you"),
                SubCategory("fears", "Fears & Courage", "Facing what scares you")
            )
        ),
        Category(
            id = "friendship",
            name = "Friendship & Social Life",
            shortName = "Friends",
            description = "Real friends, loyalty, betrayal, and social moments.",
            iconKey = "groups",
            accentColor = TealWave,
            subCategories = listOf(
                SubCategory("real_friends", "Real Friendship", "What makes a friend feel like home"),
                SubCategory("betrayal", "Betrayal", "When a friend breaks your trust"),
                SubCategory("boundaries", "Boundaries", "Saying no and protecting your peace"),
                SubCategory("social_life", "Social Life", "Fitting in, making friends, and fun times")
            )
        ),
        Category(
            id = "money_career",
            name = "Money & Career",
            shortName = "Money",
            description = "Work, business, debt, saving, and smart choices.",
            iconKey = "payments",
            accentColor = EmeraldGrowth,
            subCategories = listOf(
                SubCategory("finances", "Finances", "Spending, saving, and money habits"),
                SubCategory("debt", "Debt & Stress", "Tough money seasons and recovery"),
                SubCategory("business", "Business", "Building ideas, risk, and leadership"),
                SubCategory("work_life", "Work & Purpose", "Jobs, bosses, and happiness at work")
            )
        ),
        Category(
            id = "family_society",
            name = "Family & Society",
            shortName = "Family",
            description = "Parents, kids, culture, fairness, and community.",
            iconKey = "family_restroom",
            accentColor = AmberSpark,
            subCategories = listOf(
                SubCategory("family_conflicts", "Family Conflicts", "Handling tension with people you love"),
                SubCategory("parenting", "Parenting", "Raising kids with love and limits"),
                SubCategory("culture", "Culture & Values", "Traditions, respect, and change"),
                SubCategory("moral_dilemmas", "Moral Choices", "Right vs wrong when life gets messy")
            )
        ),
        Category(
            id = "modern_tech",
            name = "Modern Life & Tech",
            shortName = "Modern",
            description = "AI, social media, phones, and how the world is changing.",
            iconKey = "devices",
            accentColor = SkyTech,
            subCategories = listOf(
                SubCategory("ai_future", "AI & Future", "Smart machines and human life"),
                SubCategory("social_media", "Social Media", "Likes, envy, and staying real online"),
                SubCategory("digital_habits", "Phone Habits", "Attention, rest, and real-world focus"),
                SubCategory("debates", "Big Debates", "Topics where smart people disagree")
            )
        ),
        Category(
            id = "fun_entertainment",
            name = "Fun & Entertainment",
            shortName = "Fun",
            description = "Funny stories, wild what-ifs, movies, food, and laughs.",
            iconKey = "celebration",
            accentColor = GoldBadge,
            subCategories = listOf(
                SubCategory("hypothetical", "What Ifs", "Silly and wild pretend choices"),
                SubCategory("funny_stories", "Funny Stories", "Moments that still make you laugh"),
                SubCategory("pop_culture", "Movies & Music", "Songs, shows, and favorite worlds"),
                SubCategory("food_travel", "Food & Travel", "Places, meals, and dream trips")
            )
        ),
        Category(
            id = "christian_faith",
            name = "Christian Life & Faith",
            shortName = "Faith",
            description = "Prayer, Bible wisdom, forgiveness, grace, and daily walk.",
            iconKey = "menu_book",
            accentColor = GoldBadge,
            subCategories = listOf(
                SubCategory("prayer_god", "Prayer & God", "Talking with God in real life"),
                SubCategory("bible_wisdom", "Bible & Wisdom", "Stories, verses, and honest doubts"),
                SubCategory("forgiveness_grace", "Forgiveness & Grace", "Letting go and second chances"),
                SubCategory("church_service", "Church & Service", "Loving people and community"),
                SubCategory("faith_daily", "Daily Faith", "Peace, trust, and gratitude")
            )
        ),
        Category(
            id = "late_nights",
            name = "Dreams, Sleep & Late Nights",
            shortName = "Night",
            description = "3 AM thoughts, wild dreams, silence, and deep wonder.",
            iconKey = "bedtime",
            accentColor = LavenderMind,
            subCategories = listOf(
                SubCategory("three_am", "3 AM Thoughts", "Honest thoughts after dark"),
                SubCategory("dreams_sleep", "Dreams & Sleep", "Weird dreams and cozy habits"),
                SubCategory("quiet_moments", "Quiet Moments", "Peace, sound, and slow nights"),
                SubCategory("big_wonder", "Big Wonder", "Stars, memories, and mystery")
            )
        ),
        Category(
            id = "travel_world",
            name = "Travel, Culture & World",
            shortName = "World",
            description = "Dream trips, home roots, food, and how others live.",
            iconKey = "public",
            accentColor = TealWave,
            subCategories = listOf(
                SubCategory("dream_trips", "Dream Trips", "Places to explore and wild trips"),
                SubCategory("home_roots", "Home & Roots", "Childhood smells and community"),
                SubCategory("street_food", "Food & Markets", "Street eats and family recipes"),
                SubCategory("different_lives", "Different Lives", "Languages, habits, and cultures")
            )
        ),
        Category(
            id = "creativity_wonder",
            name = "Creativity, Stories & Wonder",
            shortName = "Create",
            description = "Art, music, wild inventions, mysteries, and imagination.",
            iconKey = "palette",
            accentColor = RoseHeart,
            subCategories = listOf(
                SubCategory("art_music", "Art & Music", "Songs, colors, and feeling"),
                SubCategory("wild_ideas", "Wild Ideas", "Books, inventions, and dream rooms"),
                SubCategory("making_things", "Making Things", "Hobbies, craft, and creative flow"),
                SubCategory("magic_mystery", "Magic & Mystery", "Story worlds and coincidences")
            )
        ),
        Category(
            id = "bold_intimacy",
            name = "Bold, Spicy & Direct",
            shortName = "Spicy",
            description = "Straight-to-the-point desire, chemistry, flirting, and intimacy.",
            iconKey = "local_fire_department",
            accentColor = CoralAlert,
            subCategories = listOf(
                SubCategory("direct_intimacy", "Direct Intimacy", "Clear, bold intimacy talks without dodging"),
                SubCategory("desire_turnons", "Desire & Turn-Ons", "What sparks attraction and heat"),
                SubCategory("flirting_chemistry", "Flirting & Chemistry", "Bold moves, looks, and tension"),
                SubCategory("after_dark", "After Dark", "Confessions, boundaries, and fantasy talk")
            )
        ),
        Category(
            id = "teasing_truth",
            name = "Teasing, Truth & Past",
            shortName = "Truth",
            description = "Playful roasts, honest call-outs, secrets, and who you used to be.",
            iconKey = "psychology_alt",
            accentColor = RoseHeart,
            subCategories = listOf(
                SubCategory("reveal_truth", "Reveal the Truth", "Drop the mask and answer straight"),
                SubCategory("past_state", "Past Self & Mistakes", "Old versions of you, regrets, and glow-ups"),
                SubCategory("teasing_roast", "Teasing & Ego Checks", "Cheeky questions that stir the room"),
                SubCategory("secret_habits", "Secrets & Contradictions", "Things people hide or never admit")
            )
        ),
        Category(
            id = "wisdom_understanding",
            name = "Wisdom & Understanding",
            shortName = "Wisdom",
            description = "Judgment, clear thinking, life lessons, and tough trade-offs.",
            iconKey = "school",
            accentColor = SkyTech,
            subCategories = listOf(
                SubCategory("life_wisdom", "Life Wisdom", "Testing real maturity and foresight"),
                SubCategory("logic_reasoning", "Logic & Clarity", "Spotting flaws, motives, and root causes"),
                SubCategory("tough_tradeoffs", "Tough Trade-Offs", "Choosing wisely when both options cost you"),
                SubCategory("deep_understanding", "Understanding People", "Reading hearts, patterns, and behavior")
            )
        ),
        Category(
            id = "health_wellbeing",
            name = "Health & Wellbeing",
            shortName = "Wellbeing",
            description = "Rest, movement, balance, and caring for your whole self.",
            iconKey = "spa",
            accentColor = EmeraldGrowth,
            subCategories = listOf(
                SubCategory("healthy_habits", "Healthy Habits", "Small routines that support your days"),
                SubCategory("rest_balance", "Rest & Balance", "Making room to recharge and reset"),
                SubCategory("body_mind", "Body & Mind", "How your physical and emotional worlds connect"),
                SubCategory("wellbeing_goals", "Wellbeing Goals", "The kind of health you want to build")
            )
        ),
        Category(
            id = "learning_curiosity",
            name = "Learning & Curiosity",
            shortName = "Learning",
            description = "New skills, school memories, big questions, and lifelong learning.",
            iconKey = "lightbulb",
            accentColor = SkyTech,
            subCategories = listOf(
                SubCategory("new_skills", "New Skills", "Things you would love to learn"),
                SubCategory("school_days", "School Days", "Teachers, lessons, and classroom memories"),
                SubCategory("big_questions", "Big Questions", "Ideas that keep your mind curious"),
                SubCategory("learning_style", "Learning Style", "How you discover and remember things")
            )
        ),
        Category(
            id = "nature_environment",
            name = "Nature & Environment",
            shortName = "Nature",
            description = "The outdoors, animals, seasons, and caring for our shared home.",
            iconKey = "park",
            accentColor = TealWave,
            subCategories = listOf(
                SubCategory("outdoor_memories", "Outdoor Memories", "Places and moments outside"),
                SubCategory("animals", "Animals", "Wildlife, pets, and animal encounters"),
                SubCategory("seasons_weather", "Seasons & Weather", "How the natural world shapes your mood"),
                SubCategory("caring_for_earth", "Caring for Earth", "Choices that protect our environment")
            )
        ),
        Category(
            id = "hobbies_everyday",
            name = "Hobbies & Everyday Joy",
            shortName = "Everyday",
            description = "Free time, favorite routines, simple pleasures, and little joys.",
            iconKey = "interests",
            accentColor = AmberSpark,
            subCategories = listOf(
                SubCategory("free_time", "Free Time", "How you like to spend an open afternoon"),
                SubCategory("simple_joys", "Simple Joys", "Small things that make ordinary days better"),
                SubCategory("personal_style", "Personal Style", "The little choices that feel like you"),
                SubCategory("daily_routines", "Daily Routines", "Your favorite parts of an ordinary day")
            )
        )
    )

    val starterCollections: List<FeaturedCollectionDef> = listOf(
        FeaturedCollectionDef("col_favourites", "My Favourites", "Questions you love and want close by."),
        FeaturedCollectionDef("col_tonight", "For Tonight", "Great picks for your next hangout or dinner."),
        FeaturedCollectionDef("col_relationship", "Relationship Questions", "Talks that bring partners closer."),
        FeaturedCollectionDef("col_weekend", "Weekend Conversations", "Slow, relaxed questions for free days."),
        FeaturedCollectionDef("col_group", "Group Discussions", "Fun and lively questions for friends."),
        FeaturedCollectionDef("col_deep", "Deep Conversations", "Real talk for quiet late nights."),
        FeaturedCollectionDef("col_later", "Questions to Ask Later", "Save these for the right moment.")
    )

    data class BadgeRule(val id: String, val title: String, val description: String, val pointsNeeded: Int)

    val badgeRules = listOf(
        BadgeRule("badge_spark", "First Spark", "Earned your first 20 points", 20),
        BadgeRule("badge_listener", "Good Listener", "Reached 75 points talking and reflecting", 75),
        BadgeRule("badge_connector", "Bridge Builder", "Hit 150 points across decks and challenges", 150),
        BadgeRule("badge_deep", "Deep Thinker", "Earned 300 points of great conversations", 300),
        BadgeRule("badge_host", "Table Host", "Reached 500 points — you keep every room alive!", 500)
    )

    fun categoryById(id: String): Category? = categories.find { it.id == id }
}
