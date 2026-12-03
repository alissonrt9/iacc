package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyDao {
    @Query("SELECT * FROM theory_progress")
    fun observeTheoryProgress(): Flow<List<TheoryProgressEntity>>

    @Query("SELECT * FROM flashcard_progress")
    fun observeFlashcardProgress(): Flow<List<FlashcardProgressEntity>>

    @Query("SELECT * FROM quiz_attempts ORDER BY completedAt DESC")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Query("SELECT * FROM theory_progress WHERE theoryId = :theoryId LIMIT 1")
    suspend fun getTheoryProgress(theoryId: Int): TheoryProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTheoryProgress(entity: TheoryProgressEntity)

    @Query("SELECT * FROM flashcard_progress WHERE flashcardId = :flashcardId LIMIT 1")
    suspend fun getFlashcardProgress(flashcardId: Int): FlashcardProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFlashcardProgress(entity: FlashcardProgressEntity)

    @Insert
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

    @Query("DELETE FROM theory_progress")
    suspend fun clearTheoryProgress()

    @Query("DELETE FROM flashcard_progress")
    suspend fun clearFlashcardProgress()

    @Query("DELETE FROM quiz_attempts")
    suspend fun clearQuizAttempts()
}
