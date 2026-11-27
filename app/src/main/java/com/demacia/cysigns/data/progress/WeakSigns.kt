package com.demacia.cysigns.data.progress

import kotlin.math.ln
import kotlin.random.Random

/**
 * Decides how often a sign should come up in a quiz, based on its saved progress.
 */
object WeakSigns {

    /** Weight of a sign that was never answered. */
    const val UNSEEN_WEIGHT = 1.0

    /** Even a well known sign keeps a small chance to come up early. */
    private const val MIN_WEIGHT = 0.2
    private const val ERROR_FACTOR = 3.0

    /**
     * Higher weight means the sign is more likely to be asked early in a game.
     *
     * Uses a smoothed error rate, (wrong + 1) / (attempts + 2), so one lucky answer
     * does not mark a sign as learned, and divides it by the current correct streak.
     * Examples: one wrong answer gives 2.2, one correct gives 0.7,
     * five correct in a row gives about 0.27, an unseen sign gives 1.0.
     */
    fun weight(progress: SignProgress?): Double {
        if (progress == null || progress.attempts == 0) return UNSEEN_WEIGHT
        val errorRate = (progress.wrong + 1.0) / (progress.attempts + 2.0)
        return MIN_WEIGHT + ERROR_FACTOR * errorRate / (1 + progress.streak)
    }

    /**
     * Returns all [items] in a random order where items with a higher weight
     * tend to come first (weighted shuffle without repeats).
     */
    fun <T> weightedOrder(
        items: List<T>,
        weightOf: (T) -> Double,
        random: Random = Random.Default,
    ): List<T> {
        // Efraimidis-Spirakis: key = -ln(u) / w, smaller key goes first.
        return items
            .map { item ->
                val w = weightOf(item).coerceAtLeast(1e-6)
                val u = random.nextDouble().coerceAtLeast(1e-12)
                item to (-ln(u) / w)
            }
            .sortedBy { it.second }
            .map { it.first }
    }

    /** How many questions later a wrongly answered sign is asked again in the same game. */
    const val RETRY_GAP = 4

    /** Index to re-insert a missed question at, given the current index and list size. */
    fun retryIndex(currentIndex: Int, size: Int): Int =
        (currentIndex + 1 + RETRY_GAP).coerceAtMost(size)
}
