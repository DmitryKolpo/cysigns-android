package com.demacia.cysigns.features.quiz.domain

import com.demacia.cysigns.data.Signs
import com.demacia.cysigns.data.family
import kotlin.random.Random

class DistractorPicker(
    private val random: Random = Random.Default,
    private val allSigns: List<Signs> = Signs.entries,
) {

    fun pick(correctSign: Signs, count: Int = DEFAULT_COUNT): List<Signs> {
        val family = correctSign.family
        val candidates = allSigns.filter { it != correctSign }

        val sameFamily = candidates.filter { it.family == family }
        val sameShape = candidates.filter { it.family != family && it.family.shape == family.shape }
        val rest = candidates.filter { it.family.shape != family.shape }

        return (sameFamily.shuffled(random) + sameShape.shuffled(random) + rest.shuffled(random))
            .take(count)
    }

    companion object {
        const val DEFAULT_COUNT = 3
    }
}
