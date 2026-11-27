package com.demacia.cysigns.features.quiz.domain

import com.demacia.cysigns.data.SignSet
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizRepositoryTest {

    private val repository = QuizRepository()

    @Test
    fun `length limits the number of questions`() {
        val questions = repository.getQuestions(SignSet.Warning.signs, length = 10)
        assertEquals(10, questions.size)
    }

    @Test
    fun `no length means every sign in the set once`() {
        val questions = repository.getQuestions(SignSet.Essential.signs, length = null)
        assertEquals(SignSet.Essential.signs.toSet(), questions.map { it.correctSign }.toSet())
        assertEquals(SignSet.Essential.signs.size, questions.size)
    }

    @Test
    fun `length longer than the set gives the whole set`() {
        val questions = repository.getQuestions(SignSet.Mandatory.signs, length = 500)
        assertEquals(SignSet.Mandatory.signs.size, questions.size)
    }

    @Test
    fun `questions only ask about signs from the set, without repeats`() {
        val questions = repository.getQuestions(SignSet.Prohibitory.signs, length = 20)
        assertTrue(questions.all { it.correctSign in SignSet.Prohibitory.signs })
        assertEquals(questions.size, questions.map { it.correctSign }.distinct().size)
    }

    @Test
    fun `wrong answers never include the right one`() {
        repository.getQuestions().forEach {
            assertEquals(3, it.incorrectSigns.size)
            assertFalse(it.correctSign in it.incorrectSigns)
        }
    }
}
