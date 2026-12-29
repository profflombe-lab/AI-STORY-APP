package com.example.data.repository

import java.util.Locale

data class GeneratedCard(
    val question: String,
    val followUp: String,
    val tip: String
)

data class SuggestedAnswer(
    val style: String,
    val answer: String
)

data class AnswerAndSimilarResult(
    val suggestedAnswers: List<SuggestedAnswer>,
    val similarQuestions: List<GeneratedCard>
)

class ConversationIdeasRepository {
    private val questionTemplates = listOf(
        "What's one thing about %s you wish more people understood?",
        "How has your view of %s changed as you've gotten older?",
        "What experience first shaped how you think about %s?",
        "What's one small step that could make %s better for you?",
        "When does %s feel easiest to talk about?",
        "What's something about %s you are still figuring out?",
        "Who has influenced the way you think about %s?",
        "What's a lesson about %s you learned through experience?",
        "What would you like your relationship with %s to look like next year?",
        "What's a common misunderstanding people have about %s?",
        "What's one memory connected to %s that makes you smile?",
        "What part of %s matters most to you right now?",
        "How do you know when you're making progress with %s?",
        "What would you tell a friend who was dealing with %s?",
        "What's one question about %s you wish people asked more often?",
        "What is something about %s you would like to try differently?"
    )

    private val followUps = listOf(
        "What makes that important to you?",
        "Can you remember a moment that shows that?",
        "Has your answer always been the same?",
        "What might help you take that next step?",
        "What would make that easier to share?",
        "What part feels most uncertain?",
        "What did you learn from them?",
        "How did that experience change you?",
        "What would be a good first step?",
        "Why do you think people see it that way?",
        "What detail do you remember most?",
        "How does that affect your choices?",
        "What progress are you proud of?",
        "What would you want them to know?",
        "What do you wish you understood sooner?",
        "What would you keep the same?"
    )

    private val relatedTemplates = listOf(
        "What experience has most shaped the way you feel about %s?",
        "Has your perspective on %s changed over time? What changed it?",
        "What do you wish others understood about %s?",
        "What is one thing you'd like to explore next about %s?"
    )

    private val playfulTemplates = listOf(
        "What's the funniest thing that has happened around %s?",
        "If %s had a theme song, what would it be?",
        "What's your most harmlessly dramatic opinion about %s?",
        "What would your friends tease you about when it comes to %s?"
    )

    private val romanticTemplates = listOf(
        "What small moment makes you feel closest to someone you love?",
        "What is one thoughtful thing about %s you still remember?",
        "How do you like to show someone you care about %s?",
        "What does a calm, happy future together look like to you?"
    )

    private val reflectiveTemplates = listOf(
        "What has %s taught you about yourself?",
        "How has your understanding of %s changed over time?",
        "What part of %s do you find hardest to explain to other people?",
        "What would you tell your younger self about %s?"
    )

    suspend fun generateCards(prompt: String, count: Int = 4): List<GeneratedCard> {
        val templates = when {
            prompt.contains("funny", ignoreCase = true) || prompt.contains("playful", ignoreCase = true) ->
                playfulTemplates + questionTemplates
            prompt.contains("romantic", ignoreCase = true) ->
                romanticTemplates + questionTemplates
            prompt.contains("deep", ignoreCase = true) || prompt.contains("reflective", ignoreCase = true) ->
                reflectiveTemplates + questionTemplates
            else -> questionTemplates
        }
        val safeCount = count.coerceIn(1, templates.size)
        val quotedTopic = QUOTED_TEXT.find(prompt)?.groupValues?.getOrNull(1)
        val topic = if (prompt.startsWith("Someone just asked", ignoreCase = true)) {
            topicFromQuestion(quotedTopic.orEmpty())
        } else {
            extractTopic(prompt)
        }
        val start = Math.floorMod(prompt.hashCode(), templates.size)
        return (0 until safeCount).map { offset ->
            val index = (start + offset) % templates.size
            GeneratedCard(
                question = templates[index].format(Locale.ROOT, topic),
                followUp = followUps[index % followUps.size],
                tip = listOf("Listen without rushing", "Stay curious", "Share your own story", "Make room for honesty")[index % 4]
            )
        }
    }

    suspend fun suggestAnswersAndSimilar(
        question: String,
        partnerLabel: String,
        moodLabel: String
    ): AnswerAndSimilarResult = AnswerAndSimilarResult(
        suggestedAnswers = suggestAnswersOnly(question, partnerLabel, moodLabel),
        similarQuestions = generateRelatedQuestions(question, partnerLabel, moodLabel)
    )

    suspend fun suggestAnswersOnly(
        question: String,
        partnerLabel: String,
        moodLabel: String
    ): List<SuggestedAnswer> {
        val key = question.lowercase(Locale.ROOT)
        val examples = when {
            key.hasAny("love", "care", "relationship", "partner", "feel close") -> listOf(
                "I feel cared for when someone makes time to listen and remembers the little things.",
                "For me, closeness comes from being honest and still feeling accepted.",
                "The small everyday moments usually mean more to me than grand gestures."
            )
            key.hasAny("future", "dream", "goal", "hope", "plan") -> listOf(
                "I hope to build a life that feels meaningful and leaves room for the people I care about.",
                "One thing I want to work toward is a little more balance and confidence.",
                "My plans can change, but I want to keep making time for what matters."
            )
            key.hasAny("memory", "childhood", "remember", "past", "story") -> listOf(
                "A memory I come back to is a simple moment when I felt safe and understood.",
                "The older I get, the more I appreciate the small details from that time.",
                "I have a story about that, but the funny part is probably what I remember best."
            )
            key.hasAny("fear", "worry", "hard", "difficult", "challenge") -> listOf(
                "I find it easier when I can take things one step at a time and talk honestly.",
                "I don't have it all figured out, but I know what support would help.",
                "I try to remember that asking for help is part of handling it well."
            )
            key.hasAny("trust", "honest", "secret", "truth") -> listOf(
                "Trust grows for me when words and actions match, especially in everyday moments.",
                "I value honesty that is kind, clear, and shared at the right time.",
                "I can be open when I know we will listen to each other without judging."
            )
            key.hasAny("money", "spend", "save", "budget", "work") -> listOf(
                "I feel better when we can talk about money openly and make a plan together.",
                "I am learning to balance being prepared with enjoying life now.",
                "A practical plan helps me feel calmer, as long as we leave room to adjust."
            )
            key.hasAny("family", "friend", "people", "community") -> listOf(
                "I value people who make an effort to understand each other, even when we disagree.",
                "The relationships that matter most are the ones where we can show up as ourselves.",
                "I appreciate the people who check in and make ordinary days feel lighter."
            )
            else -> listOf(
                "My honest answer is that the small everyday moments matter most to me.",
                "I am still figuring it out, but one thing I know is that being understood matters.",
                "The first thing that comes to mind is a moment that made me feel relaxed and understood."
            )
        }

        return listOf(
            SuggestedAnswer("Honest", examples[0]),
            SuggestedAnswer("Thoughtful", examples[1]),
            SuggestedAnswer(if (moodLabel.contains("fun", ignoreCase = true)) "Playful" else "Warm", examples[2])
        )
    }

    suspend fun generateRelatedQuestions(
        question: String,
        partnerLabel: String,
        moodLabel: String,
        count: Int = 4
    ): List<GeneratedCard> {
        val topic = topicFromQuestion(question)
        return relatedTemplates.take(count.coerceIn(1, relatedTemplates.size)).mapIndexed { index, template ->
            GeneratedCard(
                question = template.format(Locale.ROOT, topic),
                followUp = followUps[(index + 2) % followUps.size],
                tip = listOf("Listen with curiosity", "Ask for an example", "Share your perspective", "Keep it kind")[index]
            )
        }
    }

    suspend fun streamText(prompt: String, onChunk: (String) -> Unit): String {
        val topic = extractTopic(prompt)
        val result = when {
            "rewrite" in prompt.lowercase(Locale.ROOT) -> listOf(
                "What's one part of $topic that matters most to you?",
                "How has your experience with $topic shaped what you want next?",
                "What would you like someone to understand about $topic?"
            ).joinToString("\n\n")
            "scenario" in prompt.lowercase(Locale.ROOT) -> "Imagine two people who care about $topic but see the next step differently. What would a fair solution look like, and what would each person need to feel heard?"
            "challenge" in prompt.lowercase(Locale.ROOT) -> listOf(
                "Day 1: Share one thing you appreciate about each other.",
                "Day 2: Ask what has been taking up the most energy lately.",
                "Day 3: Talk about one small goal you could support.",
                "Day 4: Share a favorite memory and why it matters.",
                "Day 5: Choose one simple way to stay connected this week."
            ).joinToString("\n")
            "rescue" in prompt.lowercase(Locale.ROOT) -> listOf(
                "What's something small that made you laugh this week?",
                "If we could take a spontaneous day trip, where would you go?",
                "What's a story you never get tired of telling?"
            ).joinToString("\n\n")
            else -> generateCards(prompt, 4).joinToString("\n\n") { "• ${it.question}\n  Follow-up: ${it.followUp}" }
        }
        onChunk(result)
        return result
    }

    private fun extractTopic(prompt: String): String {
        val quoted = QUOTED_TEXT.find(prompt)?.groupValues?.getOrNull(1)
        val raw = quoted ?: prompt
            .substringAfter("about ", prompt)
            .substringBefore(" for ")
            .substringBefore(".")
        return raw.trim().trimEnd('?', '.', '!', '"', '\'').ifBlank { "everyday life" }.take(80)
    }

    private fun topicFromQuestion(question: String): String {
        val lower = question.lowercase(Locale.ROOT)
        return when {
            lower.hasAny("love", "relationship", "partner", "care") -> "love and connection"
            lower.hasAny("future", "dream", "goal", "hope") -> "your hopes for the future"
            lower.hasAny("memory", "childhood", "past", "remember") -> "memories that shaped you"
            lower.hasAny("fear", "worry", "hard", "challenge") -> "handling life's challenges"
            lower.hasAny("trust", "honest", "truth") -> "trust and honesty"
            lower.hasAny("money", "spend", "save", "work") -> "money and work"
            lower.hasAny("family", "friend") -> "the people close to you"
            else -> "what matters most to you"
        }
    }

    private fun String.hasAny(vararg terms: String): Boolean = terms.any { it in this }

    private companion object {
        val QUOTED_TEXT = Regex("'([^']+)'")
    }
}
