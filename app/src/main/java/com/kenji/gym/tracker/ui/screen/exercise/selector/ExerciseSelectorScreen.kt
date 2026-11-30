package com.kenji.gym.tracker.ui.screen.exercise.selector

import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.ui.component.ExerciseCell
import com.kenji.gym.tracker.ui.component.FullScreenLoading
import com.kenji.gym.tracker.ui.component.NoExercises
import com.kenji.gym.tracker.ui.component.button.CloseButton

@Composable
fun ExerciseSelectorScreen(
    viewModel: ExerciseSelectorViewModel,
    onBackPressed: () -> Unit,
    onAddExercise: () -> Unit
) {
    val state = viewModel.state

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = { CloseButton(onClick = onBackPressed) },
                title = { Text(stringResource(R.string.amount_selected, state.selected.size)) }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .padding(8.dp)
        ) {
            when (state.exercises?.size) {
                null -> FullScreenLoading()
                0 -> NoExercises(onClick = onAddExercise)
                else -> ExerciseSelectorContent(
                    exercises = state.exercises,
                    selected = state.selected,
                    onAction = viewModel::onAction
                )
            }
        }
    }
}

@Composable
private fun ExerciseSelectorContent(
    exercises: List<ExerciseEntity>,
    selected: Set<Long>,
    onAction: (ExerciseSelectorAction) -> Unit
) {
    LazyColumn(
        modifier = Modifier.clip(RoundedCornerShape(8.dp)),
        verticalArrangement = spacedBy(2.dp)
    ) {
        items(exercises) { exercise ->
            ExerciseCell(
                modifier = Modifier.fillMaxWidth(),
                exercise = exercise,
                checked = selected.contains(exercise.id),
                onToggle = { onAction(ExerciseSelectorAction.ToggleSelection(exercise.id)) }
            )
        }
    }
}