package com.demacia.cysigns.data

import com.demacia.cysigns.data.presets.essential.essentialPreset
import com.demacia.cysigns.features.home.ui.questionCount
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SignSetTest {

    @Test
    fun `every category set is non-empty`() {
        SignSet.entries.forEach { assertTrue("$it is empty", it.signs.isNotEmpty()) }
    }

    @Test
    fun `category sets split all signs with no overlap`() {
        val categorySets = listOf(SignSet.Warning, SignSet.Prohibitory, SignSet.Mandatory, SignSet.Informational)
        val combined = categorySets.flatMap { it.signs }
        assertEquals(Signs.entries.size, combined.size)
        assertEquals(Signs.entries.toSet(), combined.toSet())
    }

    @Test
    fun `category set only holds signs of that category`() {
        SignSet.Warning.signs.forEach { assertEquals(SignCategory.Warning, it.category) }
        SignSet.Mandatory.signs.forEach { assertEquals(SignCategory.Mandatory, it.category) }
    }

    @Test
    fun `essential set is the essential preset`() {
        assertEquals(essentialPreset.signs, SignSet.Essential.signs)
    }

    @Test
    fun `unknown names fall back to defaults`() {
        assertEquals(SignSet.All, SignSet.fromName(null))
        assertEquals(SignSet.All, SignSet.fromName("nope"))
        assertEquals(SignSet.Warning, SignSet.fromName("Warning"))
        assertEquals(QuizLength.All, QuizLength.fromName(null))
        assertEquals(QuizLength.Ten, QuizLength.fromName("Ten"))
    }

    @Test
    fun `question count is capped by set size`() {
        assertEquals(10, questionCount(SignSet.Mandatory, QuizLength.Ten))
        assertEquals(SignSet.Mandatory.signs.size, questionCount(SignSet.Mandatory, QuizLength.Fifty))
        assertEquals(Signs.entries.size, questionCount(SignSet.All, QuizLength.All))
    }
}
