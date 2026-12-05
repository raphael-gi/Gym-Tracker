package com.kenji.gym.tracker.ui.screen.exercise.selector

import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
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
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.ui.component.ExerciseCell
import com.kenji.gym.tracker.ui.component.FullScreenLoading
import com.kenji.gym.tracker.ui.component.NoExercises
import com.kenji.gym.tracker.ui.component.SearchField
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
        Column(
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
                    queryState = state.queryState,
                    onAction = viewModel::onAction
                )
            }
        }
    }
}

@Composable
private fun ExerciseSelectorContent(
    exercises: Map<MuscleGroup, List<ExerciseEntity>>,
    selected: Set<Long>,
    queryState: TextFieldState,
    onAction: (ExerciseSelectorAction) -> Unit
) {
    SearchField(
        modifier = Modifier.fillMaxWidth(),
        queryState = queryState,
        placeholder = stringResource(R.string.search_exercises)
    )
    Spacer(modifier = Modifier.height(8.dp))

    LazyColumn(verticalArrangement = spacedBy(2.dp)) {
        exercises.forEach { (group, entity) ->
            stickyHeader {
                Text(group.toString())
            }

            itemsIndexed(entity) { index, exercise ->
                val shape = RoundedCornerShape(
                    topStart = if (index == 0) 8.dp else 4.dp,
                    topEnd = if (index == 0) 8.dp else 4.dp,
                    bottomStart = if (index == entity.lastIndex) 8.dp else 4.dp,
                    bottomEnd = if (index == entity.lastIndex) 8.dp else 4.dp
                )

                ExerciseCell(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(shape),
                    exercise = exercise,
                    checked = selected.contains(exercise.id),
                    onToggle = { onAction(ExerciseSelectorAction.ToggleSelection(exercise.id)) }
                )
            }
        }
    }
}