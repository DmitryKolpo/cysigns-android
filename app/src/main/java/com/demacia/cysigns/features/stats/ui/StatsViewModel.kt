package com.demacia.cysigns.features.stats.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demacia.cysigns.data.Signs
import com.demacia.cysigns.data.progress.ProgressStore
import com.demacia.cysigns.data.progress.SignProgress
import com.demacia.cysigns.data.progress.WeakSigns
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.math.roundToInt

@HiltViewModel
class StatsViewModel @Inject constructor(
    private val progressStore: ProgressStore,
) : ViewModel() {

    private val _uiState = MutableStateFlow<StatsUiState>(StatsUiState.Loading)
    val uiState: StateFlow<StatsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            progressStore.load()
            progressStore.progress.collect { _uiState.value = it.toUiState() }
        }
    }

    fun onResetConfirmed() {
        viewModelScope.launch { progressStore.reset() }
    }
}

internal fun Map<Signs, SignProgress>.toUiState(): StatsUiState.Content {
    val practiced = filterValues { it.attempts > 0 }
    val correct = practiced.values.sumOf { it.correct }
    val attempts = practiced.values.sumOf { it.attempts }
    return StatsUiState.Content(
        practicedSigns = practiced.size,
        totalSigns = Signs.entries.size,
        accuracyPercent = if (attempts == 0) 0 else (correct * 100f / attempts).roundToInt(),
        signs = practiced.entries
            // Same weight the quiz uses, so the top of the list is what the quiz drills most.
            .sortedByDescending { WeakSigns.weight(it.value) }
            .map { (sign, progress) ->
                SignStatUi(
                    imageRes = sign.imageResId,
                    name = sign.signName,
                    correct = progress.correct,
                    wrong = progress.wrong,
                    accuracyPercent = (progress.accuracy * 100).roundToInt(),
                )
            },
    )
}
