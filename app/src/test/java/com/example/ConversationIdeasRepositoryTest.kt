package com.example

import com.example.data.repository.ConversationIdeasRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ConversationIdeasRepositoryTest {
    private val repository = ConversationIdeasRepository()

    @Test
    fun `custom topic creates the requested number of distinct local questions`() = runTest {
        val cards = repository.generateCards(
            "Create 5 original questions about 'trust and honesty' for a friend.",
            count = 5
        )

        assertEquals(5, cards.size)
        assertEquals(5, cards.map { it.question }.distinct().size)
        assertTrue(cards.all { it.question.contains("trust and honesty", ignoreCase = true) })
        assertTrue(cards.all { it.followUp.isNotBlank() && it.tip.isNotBlank() })
    }

    @Test
    fun `suggested answers use a matching offline answer set`() = runTest {
        val answers = repository.suggestAnswersOnly(
            question = "What helps you trust someone?",
            partnerLabel = "Best Friend",
            moodLabel = "Deep"
        )

        assertEquals(3, answers.size)
        assertTrue(answers.all { it.style.isNotBlank() && it.answer.isNotBlank() })
        assertTrue(answers.any { it.answer.contains("Trust grows", ignoreCase = true) })
    }

    @Test
    fun `related questions and text ideas are available without a service`() = runTest {
        val related = repository.generateRelatedQuestions(
            question = "What is one dream you hope to achieve?",
            partnerLabel = "Anyone",
            moodLabel = "Reflective"
        )
        val text = repository.streamText("Create questions about 'weekend plans'.", {})

        assertEquals(4, related.size)
        assertTrue(related.all { it.question.contains("future", ignoreCase = true) })
        assertTrue(text.contains("weekend plans", ignoreCase = true))
    }
}
