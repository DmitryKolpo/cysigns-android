package com.demacia.cysigns

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.createGraph
import androidx.navigation.navArgument
import com.demacia.cysigns.data.QuizLength
import com.demacia.cysigns.data.SignSet
import com.demacia.cysigns.features.home.HomeScreen
import com.demacia.cysigns.features.info.InfoScreen
import com.demacia.cysigns.features.quiz.QuizScreen
import com.demacia.cysigns.features.quiz.ui.ARG_QUIZ_LENGTH
import com.demacia.cysigns.features.quiz.ui.ARG_SIGN_SET
import com.demacia.cysigns.ui.theme.CySignsTheme

@Composable
fun RootScreen() {
    CySignsTheme {
        Surface(
            color = Color(242, 242, 242),
            modifier = Modifier.fillMaxSize()
        ) {
            RootNavHost()
        }
    }
}

@Composable
private fun RootNavHost() {
    val navController = rememberNavController()
    val navGraph = remember(navController) {
        navController.createGraph(startDestination = "home") {
            composable("home") {
                HomeScreen(
                    startPictureQuiz = { set, length -> navController.navigate(quizRoute("picture", set, length)) },
                    startNameQuiz = { set, length -> navController.navigate(quizRoute("name", set, length)) },
                )
            }
            //TODO: implement Safe Arguments
            composable("quiz/name$QUIZ_ARGS", arguments = quizArguments) {
                QuizScreen(
                    mode = "name",
                    openInfo = { navController.navigate("info") },
                )
            }
            composable("quiz/picture$QUIZ_ARGS", arguments = quizArguments) {
                QuizScreen(
                    mode = "picture",
                    openInfo = { navController.navigate("info") },
                )
            }
            composable("info") { InfoScreen() }
        }
    }

    NavHost(navController, navGraph)
}

private const val QUIZ_ARGS = "?$ARG_SIGN_SET={$ARG_SIGN_SET}&$ARG_QUIZ_LENGTH={$ARG_QUIZ_LENGTH}"

private val quizArguments = listOf(
    navArgument(ARG_SIGN_SET) {
        type = NavType.StringType
        defaultValue = SignSet.All.name
    },
    navArgument(ARG_QUIZ_LENGTH) {
        type = NavType.StringType
        defaultValue = QuizLength.All.name
    },
)

private fun quizRoute(mode: String, set: SignSet, length: QuizLength): String =
    "quiz/$mode?$ARG_SIGN_SET=${set.name}&$ARG_QUIZ_LENGTH=${length.name}"
