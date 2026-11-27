package com.demacia.cysigns.features.home.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.demacia.cysigns.R
import com.demacia.cysigns.data.QuizLength
import com.demacia.cysigns.data.SignSet
import com.demacia.cysigns.ui.components.PrimaryButton
import com.demacia.cysigns.utils.Spacer
import com.demacia.cysigns.utils.resource

@Composable
internal fun HomeContent(
    selectedSet: SignSet,
    selectedLength: QuizLength,
    onSetSelected: (SignSet) -> Unit,
    onLengthSelected: (QuizLength) -> Unit,
    onStartPictureClicked: () -> Unit,
    onStartNameClicked: () -> Unit,
) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 24.dp),
    ) {
        SectionTitle(R.string.choose_sign_set.resource())
        ChipRow(
            items = SignSet.entries,
            selected = selectedSet,
            label = { R.string.sign_set_with_count.resource(it.title.resource(), it.signs.size) },
            onSelected = onSetSelected,
        )
        Spacer(24.dp)
        SectionTitle(R.string.choose_quiz_length.resource())
        ChipRow(
            items = QuizLength.entries,
            selected = selectedLength,
            label = { length -> length.count?.toString() ?: R.string.quiz_length_all.resource() },
            onSelected = onLengthSelected,
        )
        Spacer(8.dp)
        Text(
            text = R.string.questions_in_game.resource(questionCount(selectedSet, selectedLength)),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = 16.dp),
        )
        Spacer(32.dp)
        PrimaryButton(
            title = R.string.start_new_picture_game.resource(),
            onClick = onStartPictureClicked,
        )
        Spacer(16.dp)
        PrimaryButton(
            title = R.string.start_new_name_game.resource(),
            onClick = onStartNameClicked,
        )
    }
}

internal fun questionCount(set: SignSet, length: QuizLength): Int =
    length.count?.coerceAtMost(set.signs.size) ?: set.signs.size

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun <T> ChipRow(
    items: List<T>,
    selected: T,
    label: @Composable (T) -> String,
    onSelected: (T) -> Unit,
) {
    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
    ) {
        items.forEach { item ->
            FilterChip(
                selected = item == selected,
                onClick = { onSelected(item) },
                label = { Text(label(item)) },
            )
        }
    }
}

@Preview
@Composable
private fun Preview() {
    MaterialTheme {
        HomeContent(
            selectedSet = SignSet.Essential,
            selectedLength = QuizLength.Twenty,
            onSetSelected = {},
            onLengthSelected = {},
            onStartPictureClicked = {},
            onStartNameClicked = {},
        )
    }
}
