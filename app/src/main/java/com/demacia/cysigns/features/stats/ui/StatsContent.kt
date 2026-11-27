package com.demacia.cysigns.features.stats.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.demacia.cysigns.R
import com.demacia.cysigns.data.Signs
import com.demacia.cysigns.ui.components.PrimaryButton
import com.demacia.cysigns.ui.theme.CySignsTheme
import com.demacia.cysigns.utils.Spacer
import com.demacia.cysigns.utils.painter
import com.demacia.cysigns.utils.resource

private val CorrectColor = Color(0, 160, 70)
private val WrongColor = Color(210, 40, 40)

@Composable
internal fun StatsContent(
    uiState: StatsUiState,
    onResetConfirmed: () -> Unit,
) {
    when (uiState) {
        is StatsUiState.Loading -> Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.fillMaxSize(),
        ) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }

        is StatsUiState.Content -> Data(uiState, onResetConfirmed)
    }
}

@Composable
private fun Data(
    uiState: StatsUiState.Content,
    onResetConfirmed: () -> Unit,
) {
    var showResetDialog by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
    ) {
        Summary(uiState)
        if (uiState.signs.isEmpty()) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(32.dp)
            ) {
                Text(
                    text = R.string.stats_empty.resource(),
                    color = Color.Black,
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding = PaddingValues(top = 8.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
                modifier = Modifier.weight(1f),
            ) {
                items(uiState.signs) { SignStatRow(it) }
            }
            PrimaryButton(
                title = R.string.stats_reset.resource(),
                onClick = { showResetDialog = true },
            )
        }
        Spacer(height = 16.dp)
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text(R.string.stats_reset_confirm_title.resource()) },
            text = { Text(R.string.stats_reset_confirm_text.resource()) },
            confirmButton = {
                TextButton(onClick = {
                    showResetDialog = false
                    onResetConfirmed()
                }) { Text(R.string.stats_reset_confirm.resource()) }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(R.string.cancel.resource())
                }
            },
        )
    }
}

@Composable
private fun Summary(uiState: StatsUiState.Content) {
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)) {
        Text(
            text = R.string.my_progress.resource(),
            color = Color.Black,
            style = MaterialTheme.typography.titleLarge,
        )
        Spacer(height = 8.dp)
        Text(
            text = R.string.stats_practiced.resource(uiState.practicedSigns, uiState.totalSigns),
            color = Color.Black,
            style = MaterialTheme.typography.bodyMedium,
        )
        if (uiState.practicedSigns > 0) {
            Text(
                text = R.string.stats_accuracy.resource(uiState.accuracyPercent),
                color = Color.Black,
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(height = 8.dp)
            Text(
                text = R.string.stats_weakest_first.resource(),
                color = Color.Gray,
                style = MaterialTheme.typography.bodySmall,
            )
        }
    }
}

@Composable
private fun SignStatRow(item: SignStatUi) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .padding(horizontal = 12.dp, vertical = 8.dp)
    ) {
        Box(modifier = Modifier.size(40.dp)) {
            Image(
                painter = item.imageRes.painter(),
                contentDescription = null,
                contentScale = ContentScale.Inside,
            )
        }
        Spacer(width = 12.dp)
        Text(
            text = item.name.resource(),
            color = Color.Black,
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.weight(1f),
        )
        Spacer(width = 8.dp)
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = "${item.accuracyPercent}%",
                color = if (item.accuracyPercent >= 80) CorrectColor else if (item.accuracyPercent < 50) WrongColor else Color.Black,
                style = MaterialTheme.typography.titleSmall,
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Check, contentDescription = null, tint = CorrectColor, modifier = Modifier.size(14.dp))
                Text(item.correct.toString(), color = Color.Black, style = MaterialTheme.typography.bodySmall)
                Spacer(width = 6.dp)
                Icon(Icons.Default.Close, contentDescription = null, tint = WrongColor, modifier = Modifier.size(14.dp))
                Text(item.wrong.toString(), color = Color.Black, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF2F2F2)
@Composable
private fun Preview() {
    CySignsTheme {
        StatsContent(
            uiState = StatsUiState.Content(
                practicedSigns = 3,
                totalSigns = Signs.entries.size,
                accuracyPercent = 61,
                signs = listOf(
                    SignStatUi(Signs.Crossroads.imageResId, Signs.Crossroads.signName, 1, 4, 20),
                    SignStatUi(Signs.Tunnel.imageResId, Signs.Tunnel.signName, 3, 2, 60),
                    SignStatUi(Signs.Maximumspeedlimit.imageResId, Signs.Maximumspeedlimit.signName, 7, 0, 100),
                ),
            ),
            onResetConfirmed = {},
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF2F2F2)
@Composable
private fun PreviewEmpty() {
    CySignsTheme {
        StatsContent(
            uiState = StatsUiState.Content(0, Signs.entries.size, 0, emptyList()),
            onResetConfirmed = {},
        )
    }
}
