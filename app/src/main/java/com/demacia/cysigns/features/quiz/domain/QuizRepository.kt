package com.demacia.cysigns.features.quiz.domain

import com.demacia.cysigns.data.Signs
import com.demacia.cysigns.features.quiz.data.QuizQuestion
import javax.inject.Inject

class QuizRepository @Inject constructor() {

    /**
     * Builds one game: every sign in [signs] in random order, cut to [length] questions
     * (null means no limit).
     */
    fun getQuestions(
        signs: List<Signs> = Signs.entries,
        length: Int? = null,
    ): List<QuizQuestion> {
        val questionSigns = signs.distinct().shuffled()
        val limited = if (length != null) questionSigns.take(length) else questionSigns
        return limited.map {
            QuizQuestion(
                correctSign = it,
                incorrectSigns = getRandomSigns(exceptSign = it),
            )
        }
    }

    private fun getRandomSigns(
        exceptSign: Signs,
        count: Int = 3,
    ): List<Signs> {
        val otherSigns = Signs.entries.toMutableList().apply { remove(exceptSign) }
        return otherSigns.shuffled().take(count)
    }
}
