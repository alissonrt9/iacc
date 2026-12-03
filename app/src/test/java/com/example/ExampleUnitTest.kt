package com.example

import com.example.data.seed.AccountingTheoriesCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun catalog_contains_all_19_theories_57_multiple_choice_flashcards_and_19_quizzes() {
        assertEquals(19, AccountingTheoriesCatalog.theories.size)
        assertEquals(57, AccountingTheoriesCatalog.flashcards.size)
        assertEquals(19, AccountingTheoriesCatalog.quizQuestions.size)

        val theoryIds = AccountingTheoriesCatalog.theories.map { it.id }.toSet()
        assertEquals((1..19).toSet(), theoryIds)

        AccountingTheoriesCatalog.theories.forEach { theory ->
            val cardsForTheory = AccountingTheoriesCatalog.flashcards.filter { it.theoryId == theory.id }
            assertEquals("Expected 3 flashcards for theory ${theory.id}", 3, cardsForTheory.size)
            cardsForTheory.forEach { card ->
                assertTrue(card.prompt.isNotBlank())
                assertTrue(card.correctOption.isNotBlank())
                assertEquals("Expected 3 distractors for card ${card.id}", 3, card.distractors.size)
                assertTrue(card.distractors.all { it.isNotBlank() })
                assertFalse("Correct option must not appear in distractors for card ${card.id}", card.correctOption in card.distractors)
                assertTrue(card.directAnswer.isNotBlank())
                assertTrue(card.whyOthersAreWrong.isNotBlank())
                assertTrue(card.practicalExample.isNotBlank())
            }
            assertTrue(
                "Expected quiz question for theory ${theory.id}",
                AccountingTheoriesCatalog.quizQuestions.any { it.theoryId == theory.id }
            )
        }
    }
}
