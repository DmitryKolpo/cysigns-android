package com.demacia.cysigns.data.progress

/**
 * Saved answer history for one sign.
 *
 * @param correct how many times the sign was answered correctly.
 * @param wrong how many times the sign was answered wrongly.
 * @param streak correct answers in a row since the last mistake.
 * @param lastAnsweredAt time of the last answer, in epoch millis.
 */
data class SignProgress(
    val correct: Int = 0,
    val wrong: Int = 0,
    val streak: Int = 0,
    val lastAnsweredAt: Long = 0L,
) {
    val attempts: Int get() = correct + wrong

    /** Share of correct answers, from 0 to 1. Zero when the sign was never answered. */
    val accuracy: Float get() = if (attempts == 0) 0f else correct.toFloat() / attempts

    fun withAnswer(isCorrect: Boolean, answeredAt: Long): SignProgress = copy(
        correct = if (isCorrect) correct + 1 else correct,
        wrong = if (isCorrect) wrong else wrong + 1,
        streak = if (isCorrect) streak + 1 else 0,
        lastAnsweredAt = answeredAt,
    )

    /** Compact form for storage: "correct,wrong,streak,lastAnsweredAt". */
    fun encode(): String = "$correct,$wrong,$streak,$lastAnsweredAt"

    companion object {
        fun decode(value: String): SignProgress? {
            val parts = value.split(',')
            if (parts.size != 4) return null
            return SignProgress(
                correct = parts[0].toIntOrNull() ?: return null,
                wrong = parts[1].toIntOrNull() ?: return null,
                streak = parts[2].toIntOrNull() ?: return null,
                lastAnsweredAt = parts[3].toLongOrNull() ?: return null,
            )
        }
    }
}
