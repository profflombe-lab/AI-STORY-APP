package com.example

import com.example.data.seed.SeedCategoriesAndMeta
import com.example.data.seed.SeedQuestionsOffline
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OfflineQuestionCatalogTest {
    @Test
    fun `offline questions are unique and map to declared topics`() {
        val categories = SeedCategoriesAndMeta.categories.associateBy { it.id }
        val questions = SeedQuestionsOffline.questions

        assertEquals(64, questions.size)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        assertTrue(questions.all { it.text.isNotBlank() && it.followUp.isNotBlank() })
        assertEquals(
            mapOf(
                "health_wellbeing" to 16,
                "learning_curiosity" to 16,
                "nature_environment" to 16,
                "hobbies_everyday" to 16
            ),
            questions.groupingBy { it.categoryId }.eachCount()
        )
        assertTrue(questions.all { question ->
            categories[question.categoryId]?.subCategories?.any { it.id == question.subCategoryId } == true
        })
        assertEquals(
            setOf("health_wellbeing", "learning_curiosity", "nature_environment", "hobbies_everyday"),
            questions.map { it.categoryId }.toSet()
        )
        assertTrue(questions.all { it.isNew && !it.isCustom })
    }
}
