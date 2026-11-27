package com.demacia.cysigns.features.stats

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.demacia.cysigns.features.stats.ui.StatsContent
import com.demacia.cysigns.features.stats.ui.StatsViewModel

@Composable
fun StatsScreen(
    viewModel: StatsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    StatsContent(
        uiState = uiState,
        onResetConfirmed = viewModel::onResetConfirmed,
    )
}
