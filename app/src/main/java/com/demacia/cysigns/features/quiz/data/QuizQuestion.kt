package com.demacia.cysigns.features.quiz.data

import com.demacia.cysigns.data.Signs

data class QuizQuestion(
    val correctSign: Signs,
    val incorrectSigns: List<Signs>,
    /** True when this is a second try of a sign that was missed earlier in the same game. */
    val isRetry: Boolean = false,
)
