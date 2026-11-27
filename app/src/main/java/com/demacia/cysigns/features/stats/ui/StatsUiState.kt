package com.demacia.cysigns.features.stats.ui

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

sealed interface StatsUiState {
    data object Loading : StatsUiState

    data class Content(
        val practicedSigns: Int,
        val totalSigns: Int,
        /** Overall share of correct answers, 0..100. */
        val accuracyPercent: Int,
        /** Practiced signs, weakest first. */
        val signs: List<SignStatUi>,
    ) : StatsUiState
}

data class SignStatUi(
    @DrawableRes val imageRes: Int,
    @StringRes val name: Int,
    val correct: Int,
    val wrong: Int,
    val accuracyPercent: Int,
)
