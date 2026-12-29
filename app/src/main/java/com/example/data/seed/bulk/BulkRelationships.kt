package com.example.data.seed.bulk

import com.example.data.model.DepthLevel
import com.example.data.model.Mood
import com.example.data.model.QuestionItem
import com.example.data.model.QuestionType

object BulkRelationships {
    private fun r(id: String, sub: String, topic: String, mood: Mood, type: QuestionType, depth: DepthLevel, text: String, followUp: String) =
        bq(id, "relationships", sub, topic, mood, type, depth, bulkRomanticPartners, text, followUp)

    val questions: List<QuestionItem> = listOf(
        r("br_01", "dating", "Dating", Mood.DIRECT, QuestionType.OPEN, DepthLevel.LIGHT, "What green flag on a first date makes you relax right away?", "Which 'green flag' actually turned out fake?"),
        r("br_02", "dating", "Dating", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What tiny date habit gives you the instant ick even if they're attractive?", "Could you laugh past it if everything else clicked?"),
        r("br_03", "dating", "Dating", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "How early should two people say straight out what they want—casual fun or real commitment?", "What happens when someone drags out the answer?"),
        r("br_04", "dating", "Dating", Mood.ROMANTIC, QuestionType.OPEN, DepthLevel.LIGHT, "What simple non-expensive date feels ten times better than a fancy restaurant?", "Have you ever actually been taken on one?"),
        r("br_05", "dating", "Dating", Mood.CHALLENGING, QuestionType.OPEN, DepthLevel.MEDIUM, "Do you believe opposites attract long term, or do they just annoy each other after year two?", "Where should partners be similar?"),
        r("br_06", "dating", "Dating", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Who should pay on the first date—and be honest about how it secretly makes you feel?", "Does that rule change by date three?"),
        r("br_07", "marriage", "Marriage", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "What small daily habit keeps a marriage alive when the honeymoon excitement fades?", "Which habit quietly ruins it instead?"),
        r("br_08", "marriage", "Marriage", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.DEEP, "How do you fight fair when both of you are exhausted and irritated?", "What one phrase resets a heated argument?"),
        r("br_09", "marriage", "Marriage", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Should married couples combine all money, keep separate accounts, or split down the middle?", "Where does money secrecy wreck trust fastest?"),
        r("br_10", "marriage", "Marriage", Mood.ROMANTIC, QuestionType.OPEN, DepthLevel.MEDIUM, "What makes you feel chosen by your partner on a boring random Tuesday?", "Do you tell them when you notice?"),
        r("br_11", "marriage", "Marriage", Mood.CHALLENGING, QuestionType.BELIEF, DepthLevel.DEEP, "Is love mostly a feeling that visits you, or a choice you make even when you're annoyed?", "When did that choice feel hardest?"),
        r("br_12", "intimacy", "Intimacy", Mood.NAUGHTY_RESPONSIBLE, QuestionType.OPEN, DepthLevel.MEDIUM, "When do you feel most wanted by a partner—words, closeness, effort, or bold passion?", "Do they actually give you enough of it?"),
        r("br_13", "intimacy", "Intimacy", Mood.DIRECT, QuestionType.OPEN, DepthLevel.DEEP, "What kills emotional intimacy faster than silence after a fight?", "How fast do you bounce back?"),
        r("br_14", "intimacy", "Intimacy", Mood.ROMANTIC, QuestionType.OPEN, DepthLevel.MEDIUM, "What tiny affectionate gesture melts your guard down in seconds?", "When did someone surprise you with it?"),
        r("br_15", "intimacy", "Intimacy", Mood.NAUGHTY_RESPONSIBLE, QuestionType.OPEN, DepthLevel.MEDIUM, "How do you keep spark and desire strong when work and bills take over?", "What's your best spontaneous reset?"),
        r("br_16", "trust", "Trust", Mood.DIRECT, QuestionType.OPEN, DepthLevel.DEEP, "Should partners have full access to each other's phones—or is that insecurity dressed as honesty?", "Where is the line between privacy and hiding?"),
        r("br_17", "trust", "Trust", Mood.SERIOUS, QuestionType.OPEN, DepthLevel.DEEP, "What tiny broken promise hurts trust way more than people expect?", "How long does rebuilding take?"),
        r("br_18", "trust", "Trust", Mood.RESPECTFUL_HARD, QuestionType.OPEN, DepthLevel.DEEP, "Have you ever tested someone's loyalty on purpose instead of just asking them?", "What did it actually prove?"),
        r("br_19", "trust", "Trust", Mood.DIRECT, QuestionType.BELIEF, DepthLevel.MEDIUM, "Can a partner have a very close best friend of the opposite sex with zero tension?", "What rule keeps it clean and fair?"),
        r("br_20", "jealousy", "Jealousy", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "What triggers jealousy in you fastest—attention from others, exes, or secret texting?", "How do you usually react first?"),
        r("br_21", "jealousy", "Jealousy", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "Be honest: have you ever pretended not to care when someone flirted with your partner right in front of you?", "What happened on the drive home?"),
        r("br_22", "jealousy", "Jealousy", Mood.DEEP, QuestionType.REFLECTION, DepthLevel.DEEP, "Is your jealousy usually about not trusting them—or fearing you're replaceable?", "What reassurance actually calms it?"),
        r("br_23", "cheating", "Cheating", Mood.DIRECT, QuestionType.BELIEF, DepthLevel.DEEP, "Where does cheating truly start—hiding messages, emotional flirting, or crossing the physical line?", "Which one feels harder to forgive?"),
        r("br_24", "cheating", "Cheating", Mood.CONTROVERSIAL, QuestionType.BELIEF, DepthLevel.DEEP, "Do you believe 'once a cheater, always a cheater,' or can real guilt change someone?", "What real proof would change your mind?"),
        r("br_25", "cheating", "Cheating", Mood.RESPECTFUL_HARD, QuestionType.OPEN, DepthLevel.DEEP, "If your partner cheated once and begged for one more chance, what decides whether you stay or walk?", "Could you ever truly stop checking?"),
        r("br_26", "cheating", "Cheating", Mood.DIRECT, QuestionType.DECISION, DepthLevel.DEEP, "If you caught your best friend cheating on their partner, do you confront them or tell the partner?", "Does your loyalty depend on who you knew first?"),
        r("br_27", "breakups", "Breakups", Mood.EMOTIONAL, QuestionType.EXPERIENCE, DepthLevel.DEEP, "What moment told you a past relationship was completely over before you said it out loud?", "Why do we stay past that moment?"),
        r("br_28", "breakups", "Breakups", Mood.DIRECT, QuestionType.OPEN, DepthLevel.MEDIUM, "Is staying friends with an ex actually mature, or usually leaving a door half open?", "When does it actually work?"),
        r("br_29", "breakups", "Breakups", Mood.PERSONAL, QuestionType.REFLECTION, DepthLevel.MEDIUM, "What lesson from your hardest breakup saved you in your next relationship?", "What pattern did you finally break?"),
        r("br_30", "breakups", "Breakups", Mood.FUNNY, QuestionType.OPEN, DepthLevel.LIGHT, "What petty post-breakup habit are you guilty of—even if you swore you're above it?", "Blocking, glowing up, or sad playlists?"),
        r("br_31", "dating", "Dating", Mood.ROMANTIC, QuestionType.OPEN, DepthLevel.LIGHT, "What song, smell, or place reminds you of someone you loved?", "Do you smile or wince when you notice it?"),
        r("br_32", "marriage", "Marriage", Mood.DEEP, QuestionType.OPEN, DepthLevel.DEEP, "How do you want to be loved when you're having your worst week and aren't easy to love?", "Do you tell people that before a bad week hits?")
    )
}
