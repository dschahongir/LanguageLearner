package com.lexiora.app.ui.navigation

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.lexiora.app.ui.screens.collections.AddEditWordScreen
import com.lexiora.app.ui.screens.collections.CollectionDetailScreen
import com.lexiora.app.ui.screens.collections.CollectionsScreen
import com.lexiora.app.ui.screens.flashcards.FlashcardSessionScreen
import com.lexiora.app.ui.screens.flashcards.FlashcardsScreen
import com.lexiora.app.ui.screens.home.HomeScreen
import com.lexiora.app.ui.screens.quiz.QuizScreen
import com.lexiora.app.ui.screens.quiz.QuizSessionScreen
import com.lexiora.app.ui.screens.settings.SettingsScreen
import com.lexiora.app.ui.screens.statistics.StatisticsScreen
import com.lexiora.app.ui.theme.Purple

@Composable
fun LexioraNavGraph() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val bottomBarRoutes = bottomNavItems.map { it.screen.route }
    val showBottomBar = currentRoute in bottomBarRoutes

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    modifier = Modifier.clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)),
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 0.dp
                ) {
                    bottomNavItems.forEach { item ->
                        val selected = navBackStackEntry?.destination?.hierarchy?.any {
                            it.route == item.screen.route
                        } == true

                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.label,
                                    modifier = Modifier.size(24.dp)
                                )
                            },
                            label = {
                                Text(
                                    text = item.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            selected = selected,
                            onClick = {
                                navController.navigate(item.screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Purple,
                                selectedTextColor = Purple,
                                indicatorColor = Purple.copy(alpha = 0.1f),
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(
                bottom = if (showBottomBar) innerPadding.calculateBottomPadding() else 0.dp
            )
        ) {
            // Home
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToFlashcards = {
                        navController.navigate(Screen.Flashcards.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNavigateToSettings = {
                        navController.navigate(Screen.Settings.route)
                    }
                )
            }

            // Flashcards list
            composable(Screen.Flashcards.route) {
                FlashcardsScreen(
                    onStartSession = { collectionId ->
                        navController.navigate(Screen.FlashcardSession.createRoute(collectionId))
                    }
                )
            }

            // Flashcard session
            composable(
                route = Screen.FlashcardSession.route,
                arguments = listOf(navArgument("collectionId") { type = NavType.LongType })
            ) { backStackEntry ->
                val collectionId = backStackEntry.arguments?.getLong("collectionId") ?: -1L
                FlashcardSessionScreen(
                    collectionId = collectionId,
                    onBack = { navController.popBackStack() }
                )
            }

            // Quiz list
            composable(Screen.Quiz.route) {
                QuizScreen(
                    onStartQuiz = { collectionId ->
                        navController.navigate(Screen.QuizSession.createRoute(collectionId))
                    }
                )
            }

            // Quiz session
            composable(
                route = Screen.QuizSession.route,
                arguments = listOf(navArgument("collectionId") { type = NavType.LongType })
            ) { backStackEntry ->
                val collectionId = backStackEntry.arguments?.getLong("collectionId") ?: -1L
                QuizSessionScreen(
                    collectionId = collectionId,
                    onBack = { navController.popBackStack() }
                )
            }

            // Collections
            composable(Screen.Collections.route) {
                CollectionsScreen(
                    onCollectionClick = { collectionId ->
                        navController.navigate(Screen.CollectionDetail.createRoute(collectionId))
                    }
                )
            }

            // Collection detail
            composable(
                route = Screen.CollectionDetail.route,
                arguments = listOf(navArgument("collectionId") { type = NavType.LongType })
            ) { backStackEntry ->
                val collectionId = backStackEntry.arguments?.getLong("collectionId") ?: 0L
                CollectionDetailScreen(
                    collectionId = collectionId,
                    onBack = { navController.popBackStack() },
                    onAddWord = { cId ->
                        navController.navigate(Screen.AddEditWord.createRoute(cId))
                    }
                )
            }

            // Add/Edit word
            composable(
                route = Screen.AddEditWord.route,
                arguments = listOf(
                    navArgument("collectionId") { type = NavType.LongType },
                    navArgument("wordId") {
                        type = NavType.LongType
                        defaultValue = -1L
                    }
                )
            ) { backStackEntry ->
                val collectionId = backStackEntry.arguments?.getLong("collectionId") ?: 0L
                val wordId = backStackEntry.arguments?.getLong("wordId") ?: -1L
                AddEditWordScreen(
                    collectionId = collectionId,
                    wordId = if (wordId > 0) wordId else null,
                    onBack = { navController.popBackStack() }
                )
            }

            // Statistics
            composable(Screen.Statistics.route) {
                StatisticsScreen()
            }

            // Settings
            composable(Screen.Settings.route) {
                SettingsScreen(onBack = { navController.popBackStack() })
            }
        }
    }
}
