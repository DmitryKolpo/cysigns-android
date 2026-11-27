package com.demacia.cysigns

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.createGraph
import com.demacia.cysigns.features.home.HomeScreen
import com.demacia.cysigns.features.info.InfoScreen
import com.demacia.cysigns.features.quiz.QuizScreen
import com.demacia.cysigns.features.stats.StatsScreen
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
                    startPictureQuiz = { navController.navigate("quiz/picture") },
                    startNameQuiz = { navController.navigate("quiz/name") },
                    openProgress = { navController.navigate("stats") },
                )
            }
            //TODO: implement Safe Arguments
            composable("quiz/name") {
                QuizScreen(
                    mode = "name",
                    openInfo = { navController.navigate("info") },
                )
            }
            composable("quiz/picture") {
                QuizScreen(
                    mode = "picture",
                    openInfo = { navController.navigate("info") },
                )
            }
            composable("info") { InfoScreen() }
            composable("stats") { StatsScreen() }
        }
    }

    NavHost(navController, navGraph)
}