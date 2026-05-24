package com.lexiora.app.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LibraryBooks
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String) {
    data object Onboarding : Screen("onboarding")
    data object Home : Screen("home")
    data object Flashcards : Screen("flashcards")
    data object FlashcardSession : Screen("flashcard_session/{collectionId}") {
        fun createRoute(collectionId: Long) = "flashcard_session/$collectionId"
    }
    data object Quiz : Screen("quiz")
    data object QuizSession : Screen("quiz_session/{collectionId}") {
        fun createRoute(collectionId: Long) = "quiz_session/$collectionId"
    }
    data object Collections : Screen("collections")
    data object CollectionDetail : Screen("collection_detail/{collectionId}") {
        fun createRoute(collectionId: Long) = "collection_detail/$collectionId"
    }
    data object AddEditWord : Screen("add_edit_word/{collectionId}?wordId={wordId}") {
        fun createRoute(collectionId: Long, wordId: Long? = null): String {
            return if (wordId != null) "add_edit_word/$collectionId?wordId=$wordId"
            else "add_edit_word/$collectionId"
        }
    }
    data object Statistics : Screen("statistics")
    data object Settings : Screen("settings")
}

data class BottomNavItem(
    val screen: Screen,
    val label: String,
    val icon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(Screen.Home, "Home", Icons.Rounded.Home),
    BottomNavItem(Screen.Flashcards, "Cards", Icons.Rounded.Style),
    BottomNavItem(Screen.Quiz, "Quiz", Icons.Rounded.Quiz),
    BottomNavItem(Screen.Collections, "Library", Icons.Rounded.LibraryBooks),
    BottomNavItem(Screen.Statistics, "Stats", Icons.Rounded.BarChart)
)
