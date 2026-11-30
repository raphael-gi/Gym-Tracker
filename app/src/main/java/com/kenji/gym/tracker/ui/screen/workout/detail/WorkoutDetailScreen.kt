package com.kenji.gym.tracker.ui.screen.workout.detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.DayOfWeek
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.ui.component.ExerciseCell
import com.kenji.gym.tracker.ui.component.FullScreenLoading
import com.kenji.gym.tracker.ui.component.NoExercisesPlanned
import com.kenji.gym.tracker.ui.component.button.ActionButton
import com.kenji.gym.tracker.ui.component.button.NavBackButton
import com.kenji.gym.tracker.ui.theme.GymTrackerTheme

@Composable
fun WorkoutDetailScreen(
    viewModel: WorkoutDetailViewModel,
    onPressExerciseSelector: (DayOfWeek) -> Unit,
    onSelectExercises: (ExerciseEntity) -> Unit,
    onBackPressed: () -> Unit
) {
    val state = viewModel.state

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is WorkoutDetailEffect.AddExercise -> onPressExerciseSelector(effect.dayOfWeek)
                is WorkoutDetailEffect.ExerciseSelected -> onSelectExercises(effect.exercise)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = { NavBackButton(onClick = onBackPressed) },
                title = { Text(state.dayOfWeek.toString()) },
            )
        }
    ) { innerPadding ->
        WorkoutDetailContent(
            modifier = Modifier.padding(innerPadding),
            exercises = state.exercises,
            onAction = viewModel::onAction
        )
    }
}

@Composable
private fun WorkoutDetailContent(
    modifier: Modifier = Modifier,
    exercises: List<ExerciseEntity>?,
    onAction: (WorkoutDetailAction) -> Unit
) {
    Box(modifier = modifier.padding(8.dp)) {
        when (exercises?.size) {
            null -> FullScreenLoading()
            0 -> NoExercisesPlanned { onAction(WorkoutDetailAction.AddExercise) }
            else -> {
                LazyColumn(verticalArrangement = spacedBy(2.dp)) {
                    items(exercises) { exercise ->
                        ExerciseCell(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onAction(WorkoutDetailAction.SelectExercise(exercise)) },
                            exercise = exercise
                        )
                    }

                    item {
                        Spacer(modifier = Modifier.height(12.dp))
                        ActionButton(text = R.string.add_exercise, icon = R.drawable.add) {
                            onAction(WorkoutDetailAction.AddExercise)
                        }
                    }
                }
            }
        }
    }
}


@Preview
@Composable
private fun PreviewWorkoutDetail() {
    GymTrackerTheme(darkTheme = true) {
        Surface {
            WorkoutDetailContent(
                exercises = emptyList(),
                onAction = {}
            )
        }
    }
}