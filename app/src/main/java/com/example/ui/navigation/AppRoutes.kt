package com.example.ui.navigation

object AppRoutes {
    const val ROUTE_HOME = "home"
    const val ROUTE_THEORY_DETAIL = "theory_detail"
    const val ARG_THEORY_ID = "theoryId"
    const val ROUTE_THEORY_DETAIL_PATTERN = "$ROUTE_THEORY_DETAIL/{$ARG_THEORY_ID}"
    const val ROUTE_FLASHCARDS = "flashcards"
    const val ROUTE_QUIZ = "quiz"
    const val ROUTE_PROGRESS = "progress"

    fun theoryDetailRoute(theoryId: Int): String = "$ROUTE_THEORY_DETAIL/$theoryId"
}
