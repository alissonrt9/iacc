package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Style
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.ui.navigation.AppRoutes
import com.example.ui.screens.FlashcardsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.TheoryDetailScreen

private data class TopLevelDestination(
    val route: String,
    val labelResId: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topLevelDestinations = listOf(
    TopLevelDestination(
        route = AppRoutes.ROUTE_HOME,
        labelResId = R.string.nav_home,
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_tab_home"
    ),
    TopLevelDestination(
        route = AppRoutes.ROUTE_FLASHCARDS,
        labelResId = R.string.nav_flashcards,
        selectedIcon = Icons.Filled.Style,
        unselectedIcon = Icons.Outlined.Style,
        testTag = "nav_tab_flashcards"
    ),
    TopLevelDestination(
        route = AppRoutes.ROUTE_QUIZ,
        labelResId = R.string.nav_quiz,
        selectedIcon = Icons.Filled.Quiz,
        unselectedIcon = Icons.Outlined.Quiz,
        testTag = "nav_tab_quiz"
    ),
    TopLevelDestination(
        route = AppRoutes.ROUTE_PROGRESS,
        labelResId = R.string.nav_progress,
        selectedIcon = Icons.Filled.BarChart,
        unselectedIcon = Icons.Outlined.BarChart,
        testTag = "nav_tab_progress"
    )
)

@Composable
fun ContabCardsApp(
    viewModel: StudyViewModel,
    isDarkTheme: Boolean
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val isTopLevelRoute = topLevelDestinations.any { dest ->
        currentDestination?.hierarchy?.any { it.route == dest.route } == true
    }

    val homeUiState by viewModel.homeUiState.collectAsStateWithLifecycle()
    val allTheories by viewModel.allTheories.collectAsStateWithLifecycle()
    val allFlashcards by viewModel.allFlashcards.collectAsStateWithLifecycle()
    val flashcardDeck by viewModel.activeFlashcardsDeck.collectAsStateWithLifecycle()
    val flashcardSession by viewModel.flashcardSession.collectAsStateWithLifecycle()
    val quizSession by viewModel.quizSession.collectAsStateWithLifecycle()
    val quizAttempts by viewModel.quizAttempts.collectAsStateWithLifecycle()

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useNavigationRail && isTopLevelRoute) {
                    NavigationBar(
                        windowInsets = WindowInsets.navigationBars,
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topLevelDestinations.forEach { dest ->
                            val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                            val label = stringResource(dest.labelResId)
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag(dest.testTag),
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail && isTopLevelRoute) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topLevelDestinations.forEach { dest ->
                            val selected = currentDestination?.hierarchy?.any { it.route == dest.route } == true
                            val label = stringResource(dest.labelResId)
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = label
                                    )
                                },
                                label = { Text(label) },
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = AppRoutes.ROUTE_HOME,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(AppRoutes.ROUTE_HOME) {
                        HomeScreen(
                            uiState = homeUiState,
                            onSearchQueryChange = viewModel::updateSearchQuery,
                            onSelectCluster = viewModel::selectHomeCluster,
                            onToggleBookmarkedOnly = viewModel::toggleBookmarkedOnly,
                            onOpenTheory = { theoryId ->
                                navController.navigate(AppRoutes.theoryDetailRoute(theoryId))
                            },
                            onToggleTheoryBookmark = viewModel::toggleTheoryBookmark,
                            onOpenFlashcards = { navigateTopLevel(AppRoutes.ROUTE_FLASHCARDS) },
                            onOpenQuiz = { navigateTopLevel(AppRoutes.ROUTE_QUIZ) }
                        )
                    }

                    composable(
                        route = AppRoutes.ROUTE_THEORY_DETAIL_PATTERN,
                        arguments = listOf(navArgument(AppRoutes.ARG_THEORY_ID) { type = NavType.IntType })
                    ) { backStackEntry ->
                        val theoryId = backStackEntry.arguments?.getInt(AppRoutes.ARG_THEORY_ID) ?: 1
                        val item = allTheories.firstOrNull { it.theory.id == theoryId }
                        TheoryDetailScreen(
                            theoryWithProgress = item,
                            onBack = { navController.popBackStack() },
                            onToggleBookmark = viewModel::toggleTheoryBookmark,
                            onUpdateStatus = viewModel::updateTheoryStatus,
                            onStudyTheoryFlashcards = { id ->
                                viewModel.focusFlashcardsForTheory(id)
                                navigateTopLevel(AppRoutes.ROUTE_FLASHCARDS)
                            }
                        )
                    }

                    composable(AppRoutes.ROUTE_FLASHCARDS) {
                        FlashcardsScreen(
                            deck = flashcardDeck,
                            allFlashcardsCount = allFlashcards.size.coerceAtLeast(57),
                            masteredFlashcardsCount = allFlashcards.count { it.masteryScore >= 3 },
                            allTheories = allTheories,
                            session = flashcardSession,
                            isDarkTheme = isDarkTheme,
                            onToggleTheme = { viewModel.toggleDarkTheme(isDarkTheme) },
                            onToggleSound = viewModel::toggleSound,
                            onToggleFreeRecallMode = viewModel::toggleFreeRecallMode,
                            onToggleQuickListMode = viewModel::toggleQuickListMode,
                            onSearchQueryChange = viewModel::updateFlashcardSearchQuery,
                            onSelectTheoryFilter = viewModel::selectFlashcardTheory,
                            onSelectFilterMode = viewModel::setFlashcardFilterMode,
                            onSelectCluster = viewModel::setFlashcardCluster,
                            onResetFilters = viewModel::resetFlashcardFilters,
                            onSelectOption = viewModel::selectFlashcardOption,
                            onFlipCard = viewModel::flipCurrentCard,
                            onPrevCard = viewModel::goToPreviousFlashcard,
                            onNextCard = viewModel::goToNextFlashcard,
                            onSendToQueueEnd = viewModel::sendFlashcardToQueueEnd,
                            onMarkMastered = viewModel::markFlashcardMastered,
                            onToggleMasteredInList = viewModel::toggleFlashcardMasteredInList
                        )
                    }

                    composable(AppRoutes.ROUTE_QUIZ) {
                        QuizScreen(
                            session = quizSession,
                            allTheories = allTheories,
                            onStartQuiz = viewModel::startQuiz,
                            onSelectOption = viewModel::selectQuizOption,
                            onSubmitAnswer = viewModel::submitQuizAnswer,
                            onNextQuestion = viewModel::nextQuizQuestion,
                            onExitQuiz = viewModel::exitQuiz,
                            onReviewTheory = { theoryId ->
                                navController.navigate(AppRoutes.theoryDetailRoute(theoryId))
                            }
                        )
                    }

                    composable(AppRoutes.ROUTE_PROGRESS) {
                        ProgressScreen(
                            allTheories = allTheories,
                            allFlashcards = allFlashcards,
                            quizAttempts = quizAttempts,
                            onOpenTheory = { theoryId ->
                                navController.navigate(AppRoutes.theoryDetailRoute(theoryId))
                            },
                            onResetProgress = viewModel::resetAllProgress
                        )
                    }
                }
            }
        }
    }
}
