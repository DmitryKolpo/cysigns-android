package com.demacia.cysigns.data.progress

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class WeakSignsTest {

    private val missed = SignProgress(correct = 0, wrong = 2, streak = 0)
    private val known = SignProgress(correct = 6, wrong = 0, streak = 6)

    @Test
    fun `missed signs weigh more than unseen, unseen more than known`() {
        val missedWeight = WeakSigns.weight(missed)
        val unseenWeight = WeakSigns.weight(null)
        val knownWeight = WeakSigns.weight(known)

        assertTrue(missedWeight > unseenWeight)
        assertTrue(unseenWeight > knownWeight)
        assertEquals(WeakSigns.UNSEEN_WEIGHT, WeakSigns.weight(SignProgress()), 0.0)
    }

    @Test
    fun `a mistake raises weight and a correct streak lowers it`() {
        val base = SignProgress(correct = 3, wrong = 1, streak = 1)
        assertTrue(WeakSigns.weight(base.withAnswer(false, 0)) > WeakSigns.weight(base))
        assertTrue(WeakSigns.weight(base.withAnswer(true, 0)) < WeakSigns.weight(base))
    }

    @Test
    fun `weighted order keeps every item exactly once`() {
        val items = (1..50).toList()
        val ordered = WeakSigns.weightedOrder(items, weightOf = { it.toDouble() }, random = Random(1))
        assertEquals(items.sorted(), ordered.sorted())
    }

    @Test
    fun `missed signs tend to come early`() {
        // 1 missed sign among 99 well known ones: it should usually land in the first fifth.
        val items = (0 until 100).toList()
        val random = Random(42)
        val runs = 1000
        val early = (1..runs).count {
            val ordered = WeakSigns.weightedOrder(
                items,
                weightOf = { if (it == 0) WeakSigns.weight(missed) else WeakSigns.weight(known) },
                random = random,
            )
            ordered.indexOf(0) < 20
        }
        assertTrue("missed sign was early in $early of $runs runs", early > runs * 0.8)
    }

    @Test
    fun `retry index is a few questions later but never past the end`() {
        assertEquals(5, WeakSigns.retryIndex(currentIndex = 0, size = 100))
        assertEquals(100, WeakSigns.retryIndex(currentIndex = 98, size = 100))
        assertEquals(1, WeakSigns.retryIndex(currentIndex = 0, size = 1))
    }
}
