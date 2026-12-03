package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "theory_progress")
data class TheoryProgressEntity(
    @PrimaryKey val theoryId: Int,
    val status: String,
    val isBookmarked: Boolean,
    val lastStudiedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "flashcard_progress")
data class FlashcardProgressEntity(
    @PrimaryKey val flashcardId: Int,
    val theoryId: Int,
    val masteryScore: Int,
    val reviewCount: Int,
    val lastReviewedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val modeTitle: String,
    val correctCount: Int,
    val totalCount: Int,
    val completedAt: Long = System.currentTimeMillis()
)
