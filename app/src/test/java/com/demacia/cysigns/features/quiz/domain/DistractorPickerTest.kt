package com.demacia.cysigns.features.quiz.domain

import com.demacia.cysigns.data.SignFamily
import com.demacia.cysigns.data.Signs
import com.demacia.cysigns.data.family
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class DistractorPickerTest {

    private val picker = DistractorPicker(random = Random(42))

    @Test
    fun `every sign gets three distinct wrong answers without the right one`() {
        Signs.entries.forEach { sign ->
            val wrong = picker.pick(sign)
            assertEquals(3, wrong.size)
            assertEquals(3, wrong.toSet().size)
            assertFalse(sign in wrong)
        }
    }

    @Test
    fun `wrong answers come from the same family when it is big enough`() {
        Signs.entries
            .filter { sign -> Signs.entries.count { it.family == sign.family } > 3 }
            .forEach { sign ->
                assertTrue(sign.name, picker.pick(sign).all { it.family == sign.family })
            }
    }

    @Test
    fun `small family is topped up with signs of the same shape first`() {
        val pool = listOf(
            Signs.Noentry, // Prohibition, circle
            Signs.Turnleft, // Mandatory, circle
            Signs.Keepleft, // Mandatory, circle
            Signs.Slipperyroad, // Warning, triangle
            Signs.Tunnel, // Warning, triangle
        )
        val wrong = DistractorPicker(Random(1), pool).pick(Signs.Noentry)

        assertEquals(3, wrong.size)
        assertEquals(
            setOf(Signs.Turnleft, Signs.Keepleft),
            wrong.filter { it.family == SignFamily.Mandatory }.toSet(),
        )
    }
}
