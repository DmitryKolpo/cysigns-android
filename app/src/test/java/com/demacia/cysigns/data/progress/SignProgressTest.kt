package com.demacia.cysigns.data.progress

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SignProgressTest {

    @Test
    fun `answers update counters and streak`() {
        val progress = SignProgress()
            .withAnswer(isCorrect = true, answeredAt = 1)
            .withAnswer(isCorrect = true, answeredAt = 2)
            .withAnswer(isCorrect = false, answeredAt = 3)
            .withAnswer(isCorrect = true, answeredAt = 4)

        assertEquals(SignProgress(correct = 3, wrong = 1, streak = 1, lastAnsweredAt = 4), progress)
        assertEquals(4, progress.attempts)
        assertEquals(0.75f, progress.accuracy)
    }

    @Test
    fun `encode and decode round trip`() {
        val progress = SignProgress(correct = 5, wrong = 2, streak = 3, lastAnsweredAt = 1_764_000_000_000)
        assertEquals(progress, SignProgress.decode(progress.encode()))
    }

    @Test
    fun `decode rejects broken values`() {
        assertNull(SignProgress.decode(""))
        assertNull(SignProgress.decode("1,2,3"))
        assertNull(SignProgress.decode("a,2,3,4"))
    }
}
