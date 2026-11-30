package com.kenji.gym.tracker.ui.screen.exercise.list

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.Equipment
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.ui.component.ExerciseProfile
import com.kenji.gym.tracker.ui.component.FullScreenLoading
import com.kenji.gym.tracker.ui.component.NoExercises
import com.kenji.gym.tracker.ui.component.SearchField
import com.kenji.gym.tracker.ui.component.input.MuscleGroupChip
import com.kenji.gym.tracker.ui.theme.GymTrackerTheme

@Composable
fun ExerciseListScreen(
    viewModel: ExerciseListViewModel = hiltViewModel(),
    onSelectExercise: (ExerciseEntity) -> Unit,
    onAddExercise: () -> Unit,
) {
    val state = viewModel.state

    val focusManager = LocalFocusManager.current

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ExerciseListEffect.ExerciseSelected -> onSelectExercise(effect.exercise)
                ExerciseListEffect.AddExercise -> onAddExercise()
            }
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { viewModel.onAction(ExerciseListAction.AddExercise) }) {
                Icon(
                    painter = painterResource(R.drawable.add),
                    contentDescription = stringResource(R.string.create)
                )
            }
        }
    ) { innerPadding ->
        ExerciseListContent(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures(onTap = { focusManager.clearFocus() })
                },
            exercises = state.exercises,
            queryState = state.queryState,
            muscleGroup = state.muscleGroup,
            onAction = viewModel::onAction
        )
    }
}

@Composable
private fun ExerciseListContent(
    modifier: Modifier = Modifier,
    exercises: List<ExerciseEntity>?,
    queryState: TextFieldState,
    muscleGroup: MuscleGroup?,
    onAction: (ExerciseListAction) -> Unit
) {
    Column(modifier = modifier.padding(horizontal = 8.dp)) {
        SearchField(
            modifier = Modifier.fillMaxWidth(),
            queryState = queryState,
            placeholder = stringResource(R.string.search_exercises),
        )

        val scrollState = rememberScrollState()

        Row(
            modifier = Modifier.horizontalScroll(scrollState),
            horizontalArrangement = spacedBy(5.dp)
        ) {
            InputChip(
                selected = muscleGroup == null,
                leadingIcon = {
                    if (muscleGroup == null) {
                        Icon(
                            painter = painterResource(R.drawable.check),
                            contentDescription = stringResource(R.string.all),
                        )
                    }
                },
                label = { Text(text = stringResource(R.string.all)) },
                onClick = { onAction(ExerciseListAction.SelectMuscleGroup(null)) }
            )

            MuscleGroup.entries.forEach { muscleGroupOption ->
                MuscleGroupChip(
                    muscleGroup = muscleGroupOption,
                    selected = muscleGroupOption == muscleGroup,
                    onClick = { onAction(ExerciseListAction.SelectMuscleGroup(muscleGroupOption)) }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        when (exercises?.size) {
            null -> FullScreenLoading()
            0 -> NoExercises { onAction(ExerciseListAction.AddExercise) }
            else -> LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                verticalItemSpacing = 8.dp,
                horizontalArrangement = spacedBy(8.dp)
            ) {
                items(items = exercises, key = ExerciseEntity::id) { exercise ->
                    ExerciseCard(exercise) {
                        onAction(ExerciseListAction.SelectExercise(exercise))
                    }
                }
            }
        }
    }
}

@Composable
private fun ExerciseCard(exercise: ExerciseEntity, onClick: () -> Unit) {
    ElevatedCard(
        modifier = Modifier.fillMaxSize(),
        onClick = onClick
    ) {
        ExerciseProfile(
            modifier = Modifier
                .height(70.dp)
                .fillMaxWidth(),
            exercise = exercise
        )

        Column(modifier = Modifier.padding(8.dp)) {
            Text(
                text = exercise.name,
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                text = "${exercise.muscleGroup} · ${exercise.equipment}",
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}


@Preview
@Composable
private fun PreviewExerciseList() {
    val exercises = listOf(
        ExerciseEntity(
            id = 0,
            name = "Testing 1",
            description = "",
            muscleGroup = MuscleGroup.SHOULDERS,
            equipment = Equipment.DUMBBELL
        ),
        ExerciseEntity(
            id = 1,
            name = "Testing 2",
            description = "This is a test for 2",
            muscleGroup = MuscleGroup.SHOULDERS,
            equipment = Equipment.DUMBBELL
        ),
        ExerciseEntity(
            id = 2,
            name = "Testing 3",
            description = "",
            muscleGroup = MuscleGroup.SHOULDERS,
            equipment = Equipment.DUMBBELL
        ),
    )

    GymTrackerTheme {
        Surface {
            ExerciseListContent(
                exercises = exercises,
                queryState = TextFieldState(),
                muscleGroup = MuscleGroup.SHOULDERS
            ) { }
        }
    }
}
