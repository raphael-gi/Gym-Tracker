package com.kenji.gym.tracker.ui.screen.workout.list

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.DayOfWeek
import com.kenji.gym.tracker.entity.Equipment
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.ui.component.ExerciseProfile
import com.kenji.gym.tracker.ui.component.IconIndicator
import com.kenji.gym.tracker.ui.component.dashedBorder
import com.kenji.gym.tracker.ui.theme.GymTrackerTheme

private const val EXERCISE_DISPLAY_LIMIT = 4

@Composable
fun WorkoutListScreen(
    viewModel: WorkoutListViewModel = hiltViewModel(),
    onSelectWorkout: (DayOfWeek) -> Unit
) {
    val state = viewModel.state

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ExerciseListEffect.WorkoutSelected -> onSelectWorkout(effect.dayOfWeek)
            }
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text(stringResource(R.string.weekly_plan)) }) }
    ) { innerPadding ->
        state.days?.let {
            WorkoutListContent(
                modifier = Modifier.padding(innerPadding),
                days = it,
                onAction = viewModel::onAction
            )
        }
    }
}

@Composable
private fun WorkoutListContent(
    modifier: Modifier = Modifier,
    days: Map<Int, List<ExerciseEntity>>,
    onAction: (WorkoutListAction) -> Unit
) {
    val today = remember { java.time.LocalDate.now().dayOfWeek }

    LazyColumn(
        modifier = modifier.padding(horizontal = 8.dp),
        verticalArrangement = spacedBy(8.dp)
    ) {
        items(DayOfWeek.entries) { dayOfWeek ->
            val exercises = remember(dayOfWeek) { days[dayOfWeek.ordinal] }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .then(
                        if (exercises?.size == 0) {
                            Modifier.dashedBorder()
                        } else Modifier
                    ),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                    .takeIf { dayOfWeek.ordinal == today.ordinal },
                colors = if (exercises?.size == 0) CardDefaults.outlinedCardColors()
                else CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                onClick = { onAction(WorkoutListAction.SelectWorkout(dayOfWeek)) }
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(dayOfWeek.toString())

                    when (exercises?.size) {
                        null -> {}
                        0 -> Row(horizontalArrangement = spacedBy(8.dp)) {
                            Icon(
                                painter = painterResource(R.drawable.rest_day),
                                contentDescription = stringResource(R.string.rest_day)
                            )
                            Text(stringResource(R.string.rest_day))
                        }

                        else -> {
                            val muscleGroups = exercises
                                .distinctBy { it.muscleGroup }
                                .joinToString(" · ") { it.muscleGroup.toString() }

                            Text(muscleGroups)

                            LazyRow(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = spacedBy(8.dp)
                            ) {
                                items(exercises.take(EXERCISE_DISPLAY_LIMIT)) {
                                    ExerciseProfile(
                                        modifier = Modifier.clip(RoundedCornerShape(8.dp)),
                                        exercise = it
                                    )
                                }

                                item {
                                    if (exercises.size > EXERCISE_DISPLAY_LIMIT) {
                                        IconIndicator(modifier = Modifier.aspectRatio(1f)) {
                                            Text(
                                                modifier = Modifier.padding(10.dp),
                                                text = "+${exercises.size - EXERCISE_DISPLAY_LIMIT}"
                                            )
                                        }
                                    }
                                }

                                item {
                                    Text(
                                        "${exercises.size} ${
                                            pluralStringResource(
                                                R.plurals.exercises,
                                                exercises.size
                                            )
                                        }"
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Preview
@Composable
private fun PreviewWorkoutList() {
    GymTrackerTheme(darkTheme = true) {
        val dummyExercise = ExerciseEntity(
            id = 0,
            name = "Core Thing",
            description = null,
            muscleGroup = MuscleGroup.CORE,
            equipment = Equipment.DUMBBELL
        )

        Surface {
            WorkoutListContent(
                days = mapOf(
                    1 to listOf(
                        ExerciseEntity(
                            id = 0,
                            name = "Core Thing",
                            description = null,
                            muscleGroup = MuscleGroup.CORE,
                            equipment = Equipment.DUMBBELL
                        )
                    ),
                    2 to listOf(
                        dummyExercise,
                        dummyExercise,
                        dummyExercise,
                        dummyExercise,
                        dummyExercise
                    ),
                    3 to emptyList()
                )
            ) {}
        }
    }
}
