package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import com.example.data.seed.AccountingTheoriesCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun `read app name from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("ContabCards", appName)
    }

    @Test
    fun `catalog contains all 19 theories, 57 flashcards, and 19 quiz questions`() {
        assertEquals(19, AccountingTheoriesCatalog.theories.size)
        assertEquals(57, AccountingTheoriesCatalog.flashcards.size)
        assertEquals(19, AccountingTheoriesCatalog.quizQuestions.size)

        val theoryIds = AccountingTheoriesCatalog.theories.map { it.id }.toSet()
        assertEquals((1..19).toSet(), theoryIds)

        AccountingTheoriesCatalog.theories.forEach { theory ->
            val cardsForTheory = AccountingTheoriesCatalog.flashcards.filter { it.theoryId == theory.id }
            assertEquals("Expected 3 flashcards for theory ${theory.id}", 3, cardsForTheory.size)
            assertTrue(
                "Expected at least 1 quiz question for theory ${theory.id}",
                AccountingTheoriesCatalog.quizQuestions.any { it.theoryId == theory.id }
            )
        }
    }

    @Test
    fun `main navigation and flashcard interaction work without errors`() {
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("home_flashcards_button").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_tab_flashcards").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("flashcard_surface").assertIsDisplayed()
        composeTestRule.onNodeWithTag("toggle_theme_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("reveal_answer_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("rate_mastered_button").assertIsDisplayed().performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("toggle_search_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("flashcards_search_input").performTextInput("agência")
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("clear_flashcards_search_button").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("nav_tab_quiz").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("start_quick_quiz_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("quiz_option_0").assertIsDisplayed()

        composeTestRule.onNodeWithTag("nav_tab_progress").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("reset_progress_button").performScrollTo().assertIsDisplayed()
    }
}
