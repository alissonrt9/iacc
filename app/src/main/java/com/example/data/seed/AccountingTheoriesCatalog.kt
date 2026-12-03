package com.example.data.seed

import com.example.data.model.FlashcardItem
import com.example.data.model.QuizQuestionItem
import com.example.data.model.TheoryContent

object AccountingTheoriesCatalog {
    val theories: List<TheoryContent> = theoriesPart1 + theoriesPart2
    val flashcards: List<FlashcardItem> =
        flashcardsPart1A + flashcardsPart1B + flashcardsPart2A + flashcardsPart2B
    val quizQuestions: List<QuizQuestionItem> = quizQuestionsSeed

    fun getTheoryById(id: Int): TheoryContent? = theories.firstOrNull { it.id == id }
}
