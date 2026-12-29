package com.example.data.seed.bulk

import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType

object BulkFaithAndNight {
    private fun ch(id: String, sub: String, topic: String, mood: Mood, type: QuestionType, depth: DepthLevel, text: String, followUp: String) =
        bq(id, "christian_faith", sub, topic, mood, type, depth, bulkAllPartners, text, followUp)

    private fun ln(id: String, sub: String, topic: String, mood: Mood, type: QuestionType, depth: DepthLevel, text: String, followUp: String) =
        bq(id, "late_nights", sub, topic, mood, type, depth, bulkAllPartners, text, followUp)

    val faithQuestions: List<QuestionItem> = listOf(
        ch("bch_01", "prayer_god", "Prayer", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "When God feels completely quiet, how do you keep praying honestly?", "Do you ever admit frustration in prayer?"),
        ch("bch_02", "prayer_god", "Prayer", Mood.PERSONAL, QuestionType.EXPERIENCE, DepthLevel.MEDIUM, "What prayer did God answer in a way totally different from what you begged for?", "Looking back, was His way better?"),
        ch("bch_03", "prayer_god", "Prayer", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Do you treat prayer more like a wish list, a panic button, or a daily friendship?", "What tiny shift makes it realer?"),
        ch("bch_04", "prayer_god", "Prayer", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.DEEP, "What burden are you still trying to carry alone instead of placing it in God's hands?", "Why is letting go so scary?"),
        ch("bch_05", "prayer_god", "Prayer", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "Where do you pray best—driving alone, early morning quiet, or walking outside?", "When does your mind drift fastest?"),
        ch("bch_06", "prayer_god", "Prayer", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "Does prayer mostly change circumstances around you—or change your heart inside them?", "Have you felt both happen?"),
        ch("bch_07", "prayer_god", "Prayer", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Who taught you how to pray by simply watching them live?", "What phrase of theirs stayed with you?"),
        ch("bch_08", "prayer_god", "Prayer", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "If someone asked you to pray out loud right now, does it bring peace or panic?", "What makes honest words enough?"),
        ch("bch_09", "bible_wisdom", "Bible", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Which Bible character feels most painfully relatable to your real flaws?", "What keeps you hopeful about them?"),
        ch("bch_10", "bible_wisdom", "Bible", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What Bible verse comforted you during a season when nothing else worked?", "How did you stumble on it?"),
        ch("bch_11", "bible_wisdom", "Bible", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Which command of Jesus is genuinely hardest for you to obey on a bad day?", "Is it loving enemies or staying humble?"),
        ch("bch_12", "bible_wisdom", "Bible", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "Why do people read Proverbs for wisdom but skip the hard verses about controlling their tongue?", "Which proverb hits you hardest?"),
        ch("bch_13", "bible_wisdom", "Bible", Mood.RESPECTFUL_HARD, QuestionType.OPEN, DepthLevel.DEEP, "What honest question or doubt about the Bible have you been shy to bring up in church?", "Did questioning weaken or deepen your faith?"),
        ch("bch_14", "bible_wisdom", "Bible", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.MEDIUM, "If you could sit down and ask one Bible person about one exact day in their life, who?", "What's your first question?"),
        ch("bch_15", "bible_wisdom", "Bible", Mood.DEEP, QuestionType.BELIEF, DepthLevel.MEDIUM, "Why did Jesus tell so many simple stories instead of dropping big rules?", "Which parable surprised you most?"),
        ch("bch_16", "bible_wisdom", "Bible", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "What happens when someone knows tons of Scripture yet shows very little love?", "How do knowledge and mercy stay balanced?"),
        ch("bch_17", "forgiveness_grace", "Grace", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "Who is someone you know God asks you to forgive—even though it still stings?", "What does letting go of revenge look like?"),
        ch("bch_18", "forgiveness_grace", "Grace", Mood.DIRECT, QuestionType.OPEN, DepthLevel.DEEP, "Does Christian forgiveness mean pretending the hurt never happened and letting them hurt you again?", "How do grace and boundaries work together?"),
        ch("bch_19", "forgiveness_grace", "Grace", Mood.EMOTIONAL, QuestionType.EXPERIENCE, DepthLevel.DEEP, "When did someone show you grace when you clearly deserved anger?", "How did it melt your defenses?"),
        ch("bch_20", "forgiveness_grace", "Grace", Mood.PERSONAL, QuestionType.REFLECTION, DepthLevel.DEEP, "Why is accepting God's mercy for your own past sometimes harder than trusting Him for others?", "What guilt do you need to leave down?"),
        ch("bch_21", "forgiveness_grace", "Grace", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "How do you show real grace to someone who isn't sorry yet?", "What keeps bitterness out of your chest?"),
        ch("bch_22", "forgiveness_grace", "Grace", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "Have you ever felt stunned by how many second chances God gave you?", "Who in your life needs a little of that patience?"),
        ch("bch_23", "forgiveness_grace", "Grace", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What happens to a heart that secretly keeps score of every offense?", "What frees it fastest?"),
        ch("bch_24", "forgiveness_grace", "Grace", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.DEEP, "If grace means un-earned love, where are you still secretly trying to earn it?", "How would resting feel?"),
        ch("bch_25", "church_service", "Church", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What makes a church feel genuinely like home instead of a weekly performance?", "Have you ever found that?"),
        ch("bch_26", "church_service", "Church", Mood.RESPECTFUL_HARD, QuestionType.OPEN, DepthLevel.DEEP, "How do believers heal when they've been hurt by judgmental church people?", "Separating God from broken people—how?"),
        ch("bch_27", "church_service", "Church", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What kind of practical serving actually lights your heart up?", "Working with kids, feeding neighbors, or behind-the-scenes?"),
        ch("bch_28", "church_service", "Church", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "When did a stranger or friend act like the hands of Jesus to you right on time?", "Did you ever tell them?"),
        ch("bch_29", "church_service", "Church", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.MEDIUM, "Why do so many Christians talk boldly online yet struggle to invite a lonely neighbor to dinner?", "What makes hospitality scary?"),
        ch("bch_30", "church_service", "Church", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "What would your neighborhood actually miss if your church disappeared tomorrow?", "That's a strong test—what would change?"),
        ch("bch_31", "church_service", "Church", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Do you feel stronger praising in a giant crowd or sitting with three honest friends?", "What helps your guard drop?"),
        ch("bch_32", "church_service", "Church", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "How do you talk about faith naturally without sounding pushy or preachy?", "What attracts people most?"),
        ch("bch_33", "faith_daily", "Daily Faith", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Does your Monday attitude look anything like your Sunday worship?", "Where is the biggest gap?"),
        ch("bch_34", "faith_daily", "Daily Faith", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What is God quietly trying to grow in your character during this exact season?", "Patience, trust, or letting go?"),
        ch("bch_35", "faith_daily", "Daily Faith", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What tiny worship song instantly lifts your spirit out of heaviness?", "Which lyric hits hardest?"),
        ch("bch_36", "faith_daily", "Daily Faith", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "How does trusting God stay real when your bank account or health shakes?", "What truth anchors you?"),
        ch("bch_37", "faith_daily", "Daily Faith", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What small idol—approval, money, comfort, or phones—steals first place in your heart?", "How do you spot it early?"),
        ch("bch_38", "faith_daily", "Daily Faith", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Looking back five years, where do you clearly see God protecting you?", "Even when you cried at the time?"),
        ch("bch_39", "faith_daily", "Daily Faith", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What simple blessing from today are you tempted to skip past without thanking God?", "Take ten seconds to name two!"),
        ch("bch_40", "faith_daily", "Daily Faith", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "How do you guard joy in a heavy news cycle full of fear and anger?", "What keeps hope steady?"),
        ch("bch_41", "prayer_god", "Prayer", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "Who do you quietly pray for every week without them even knowing?", "Have you told them lately?"),
        ch("bch_42", "bible_wisdom", "Bible", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "If your life right now preached a silent sermon, what message would people hear?", "Is it the sermon you want to live?")
    )

    val lateNightQuestions: List<QuestionItem> = listOf(
        ln("bln_01", "three_am", "3 AM", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What thought keeps knocking on your brain the second the lights switch off?", "Does talking it out make it shrink?"),
        ln("bln_02", "three_am", "3 AM", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.DEEP, "Who do you suddenly miss most when the house gets dead silent?", "Do you reach out or hold it inside?"),
        ln("bln_03", "three_am", "3 AM", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Why do tiny worries feel gigantic at 3 AM and silly by 9 AM?", "What's your trick for shutting them down?"),
        ln("bln_04", "three_am", "3 AM", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.DEEP, "What conversation do you keep replaying in the dark, wishing you said one brave line?", "Say that line out loud right now."),
        ln("bln_05", "three_am", "3 AM", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "At midnight, are you more scared of time running out or wasting it playing safe?", "Which clock ticks louder?"),
        ln("bln_06", "three_am", "3 AM", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "Do you make bolder honesty promises to yourself at night or in the morning?", "Which promises actually survive sunrise?"),
        ln("bln_07", "three_am", "3 AM", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.DEEP, "What part of you only comes out after everyone else has gone to sleep?", "Why does daylight keep it hidden?"),
        ln("bln_08", "three_am", "3 AM", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Have you ever stared at the ceiling and felt strangely proud of surviving something hard?", "What quiet victory came to mind?"),
        ln("bln_09", "three_am", "3 AM", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "If tonight were the last night of this chapter of life, what would you leave behind gently?", "And what must come with you?"),
        ln("bln_10", "three_am", "3 AM", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What's the weirdest rabbit hole your brain fell into at 2 AM instead of sleeping?", "Did you learn anything useful?"),
        ln("bln_11", "three_am", "3 AM", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What question about your future feels heaviest when everything is still?", "What tiny piece feels clear anyway?"),
        ln("bln_12", "three_am", "3 AM", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "When you can't sleep, do you chase comfort scrolling or sit with your thoughts?", "Which leaves you calmer?"),
        ln("bln_13", "dreams_sleep", "Dreams", Mood.FUNNY, QuestionType.EXPERIENCE, DepthLevel.LIGHT, "What is the most ridiculously bizarre dream you still remember vividly?", "Why did your brain cast those random people?"),
        ln("bln_14", "dreams_sleep", "Dreams", Mood.PERSONAL, QuestionType.EXPERIENCE, DepthLevel.MEDIUM, "Have you ever had a dream so sweet that waking up genuinely broke your heart for ten minutes?", "What happened inside it?"),
        ln("bln_15", "dreams_sleep", "Dreams", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "Do you think dreams mean something secret—or is it just your brain cleaning junk files?", "Have you ever had a recurring dream?"),
        ln("bln_16", "dreams_sleep", "Dreams", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "Are you a pitch-black silence sleeper or do you need fans, rain sounds, or a TV glow?", "What ruins your sleep fastest?"),
        ln("bln_17", "dreams_sleep", "Dreams", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "Have you ever woken up furious at someone for something they did in your dream?", "Did you actually give them side-eye all morning?"),
        ln("bln_18", "dreams_sleep", "Dreams", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.LIGHT, "What is your exact cozy ritual on a rainy night when you have zero plans tomorrow?", "Blanket, tea, or late movie?"),
        ln("bln_19", "dreams_sleep", "Dreams", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "If you could pick tonight's dream like a movie, what story hits play?", "Who gets a cameo?"),
        ln("bln_20", "dreams_sleep", "Dreams", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "How many snooze alarms does it actually take to defeat you on a Monday?", "Is your phone across the room yet?"),
        ln("bln_21", "dreams_sleep", "Dreams", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "Do you ever solve real problems right in that half-asleep drift before waking up?", "Ever write a brilliant idea that looked dumb at noon?"),
        ln("bln_22", "dreams_sleep", "Dreams", Mood.EMOTIONAL, QuestionType.EXPERIENCE, DepthLevel.DEEP, "Have you ever dreamed of someone you lost and woken up feeling like they just visited?", "Did it bring peace?"),
        ln("bln_23", "dreams_sleep", "Dreams", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "Cold room with heavy blankets, or warm cozy room?", "Is sticking one foot out legal?"),
        ln("bln_24", "dreams_sleep", "Dreams", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What recurring stress dream still chases you years after school ended?", "Forgetting an exam or showing up without pants?"),
        ln("bln_25", "quiet_moments", "Quiet", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What sound instantly slows your heart rate down after a loud week?", "Rain, ocean waves, crickets, or vinyl hum?"),
        ln("bln_26", "quiet_moments", "Quiet", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "When was the last time you sat in pure silence for twenty minutes with zero screens?", "Did it feel soothing or scary?"),
        ln("bln_27", "quiet_moments", "Quiet", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What street or view looks ten times more magical at midnight than at noon?", "Do you love night drives?"),
        ln("bln_28", "quiet_moments", "Quiet", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Who is someone you can sit next to in complete silence without feeling awkward?", "How rare is that feeling?"),
        ln("bln_29", "quiet_moments", "Quiet", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "What midnight snack hits completely differently than eating the exact same thing at lunch?", "Why does fridge light taste better?"),
        ln("bln_30", "quiet_moments", "Quiet", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "Why does honesty flow out way faster on a quiet porch at night than across a bright café?", "What drops our guard in the dark?"),
        ln("bln_31", "quiet_moments", "Quiet", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "Window slightly cracked for cool air, or sealed tight?", "What smells feel like home at night?"),
        ln("bln_32", "quiet_moments", "Quiet", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "What simple habit tells your nervous system 'today is finished—you're safe now'?", "Do you actually stop working mentally?"),
        ln("bln_33", "quiet_moments", "Quiet", Mood.EMOTIONAL, QuestionType.OPEN, DepthLevel.DEEP, "If you could relive one quiet ordinary evening from childhood, which one?", "Who else is sitting in that room?"),
        ln("bln_34", "quiet_moments", "Quiet", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What late-night radio voice, playlist, or podcast keeps you company when restless?", "Music with lyrics or instrumentals only?"),
        ln("bln_35", "quiet_moments", "Quiet", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "Have you ever watched a whole night turn slowly into pink sunrise?", "Were you celebrating or hurting?"),
        ln("bln_36", "quiet_moments", "Quiet", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "What heavy news do you need to ban from your bedroom after 9 PM?", "How fast does your sleep thank you?"),
        ln("bln_37", "big_wonder", "Wonder", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "When you look up at millions of stars, do you feel tiny and anxious—or tiny and relieved?", "Why do stars calm human ego?"),
        ln("bln_38", "big_wonder", "Wonder", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.DEEP, "Do you think life exists somewhere wildly far away beyond Earth?", "Would meeting them excite or terrify us?"),
        ln("bln_39", "big_wonder", "Wonder", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What memory from ten years ago still feels like it happened yesterday?", "Why did your heart glue onto that frame?"),
        ln("bln_40", "big_wonder", "Wonder", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "Do you believe people cross paths strictly by chance, or for quiet reasons?", "What meeting changed your story?"),
        ln("bln_41", "big_wonder", "Wonder", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.DEEP, "If you could see one lost moment from history with your own eyes, which exact night?", "Are you watching quietly or speaking?"),
        ln("bln_42", "big_wonder", "Wonder", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What does 'feeling truly alive' mean to you in one simple picture?", "When did you last feel it?"),
        ln("bln_43", "big_wonder", "Wonder", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.MEDIUM, "How many strangers have a tiny warm memory of you that you completely forgot?", "Ever think about the ripple effect?"),
        ln("bln_44", "big_wonder", "Wonder", Mood.PERSONAL, QuestionType.OPEN, DepthLevel.MEDIUM, "If your future self sent one three-word postcard back to tonight, what would it say?", "Would you believe it?"),
        ln("bln_45", "big_wonder", "Wonder", Mood.INTELLECTUAL, QuestionType.OPEN, DepthLevel.DEEP, "Why does music pull up memories faster than photographs ever could?", "Which song time-travels you instantly?"),
        ln("bln_46", "big_wonder", "Wonder", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What mystery about life do you actually hope stays a mystery forever?", "Does solving everything steal wonder?"),
        ln("bln_47", "three_am", "3 AM", Mood.DIRECT, QuestionType.OPEN, DepthLevel.DEEP, "If you texted the person on your mind right now, would it heal something or start chaos?", "Are you strong enough to wait till morning?"),
        ln("bln_48", "quiet_moments", "Quiet", Mood.CASUAL, QuestionType.OPEN, DepthLevel.LIGHT, "What cozy light—candles, fairy lights, moonlight, or fireplace—wins every single time?", "What color lamp calms you fastest?"),
        ln("bln_49", "dreams_sleep", "Dreams", Mood.DEEP, QuestionType.OPEN, DepthLevel.MEDIUM, "What daydream do you visit whenever real life feels too loud?", "Does it inspire real action too?"),
        ln("bln_50", "big_wonder", "Wonder", Mood.THOUGHT_PROVOKING, QuestionType.OPEN, DepthLevel.DEEP, "In a hundred years, what tiny thing about how we live today will look wonderfully strange?", "What human feeling will stay identical?")
    )
}
