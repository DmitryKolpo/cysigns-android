package com.demacia.cysigns.features.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.demacia.cysigns.data.QuizLength
import com.demacia.cysigns.data.SignSet
import com.demacia.cysigns.features.home.ui.HomeContent

@Composable
fun HomeScreen(
    startPictureQuiz: (SignSet, QuizLength) -> Unit,
    startNameQuiz: (SignSet, QuizLength) -> Unit,
) {
    var signSet by rememberSaveable { mutableStateOf(SignSet.All) }
    var quizLength by rememberSaveable { mutableStateOf(QuizLength.Twenty) }

    HomeContent(
        selectedSet = signSet,
        selectedLength = quizLength,
        onSetSelected = { signSet = it },
        onLengthSelected = { quizLength = it },
        onStartPictureClicked = { startPictureQuiz(signSet, quizLength) },
        onStartNameClicked = { startNameQuiz(signSet, quizLength) },
    )
}
