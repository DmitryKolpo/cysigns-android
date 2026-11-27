package com.demacia.cysigns.features.quiz.domain

import com.demacia.cysigns.data.Signs
import com.demacia.cysigns.data.progress.ProgressStore
import com.demacia.cysigns.data.progress.WeakSigns
import com.demacia.cysigns.features.quiz.data.QuizQuestion
import javax.inject.Inject

class QuizRepository @Inject constructor(
    private val progressStore: ProgressStore,
) {

    fun getRandomQuestion(): QuizQuestion {
        val shuffledSigns = Signs.entries.toMutableList().shuffled()
        return QuizQuestion(
            correctSign = shuffledSigns[0],
            incorrectSigns = shuffledSigns.takeLast(3),
        )
    }

    /**
     * One question per sign. Signs that were often missed tend to come first,
     * well known signs tend to come last.
     */
    suspend fun getQuestions(): List<QuizQuestion> {
        val progress = progressStore.load()
        return WeakSigns
            .weightedOrder(Signs.entries, weightOf = { WeakSigns.weight(progress[it]) })
            .map(::questionFor)
    }

    /** A question about [sign] with fresh random wrong answers. */
    fun questionFor(sign: Signs): QuizQuestion {
        return QuizQuestion(
            correctSign = sign,
            incorrectSigns = getRandomSigns(exceptSign = sign),
        )
    }

    suspend fun recordAnswer(sign: Signs, isCorrect: Boolean) {
        progressStore.record(sign, isCorrect)
    }

    private fun getRandomSigns(
        exceptSign: Signs,
        count: Int = 3,
    ): List<Signs> {
        val otherSigns = Signs.entries.toMutableList().apply { remove(exceptSign) }
        return otherSigns.shuffled().take(count)
    }
}
