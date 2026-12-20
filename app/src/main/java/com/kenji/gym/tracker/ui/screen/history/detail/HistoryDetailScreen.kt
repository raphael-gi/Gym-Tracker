package com.kenji.gym.tracker.ui.screen.history.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement.Absolute.spacedBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LargeFlexibleTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.Equipment
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.entity.SetEntity
import com.kenji.gym.tracker.ui.component.ExerciseProfile
import com.kenji.gym.tracker.ui.component.FullScreenLoading
import com.kenji.gym.tracker.ui.component.button.NavBackButton
import com.kenji.gym.tracker.ui.theme.GymTrackerTheme
import com.kenji.gym.tracker.util.DateConverter
import com.kenji.gym.tracker.util.Formatter

@Composable
fun HistoryDetailScreen(
    viewModel: HistoryDetailViewModel,
    onSelectExercise: (ExerciseEntity) -> Unit,
    onBackPressed: () -> Unit
) {
    val state = viewModel.state

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is HistoryDetailEffect.ExerciseSelected -> onSelectExercise(effect.exercise)
            }
        }
    }

    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            LargeFlexibleTopAppBar(
                navigationIcon = { NavBackButton(onClick = onBackPressed) },
                title = {
                    val day = remember(state.date) { Formatter.formatDayMonthYear(state.date) }
                    val dayOfWeek = remember(state.date) {
                        DateConverter.dayOfWeek(state.date).toString()
                    }

                    Column {
                        Text(
                            text = day,
                            style = MaterialTheme.typography.labelLarge
                        )
                        Text(
                            text = dayOfWeek,
                            style = MaterialTheme.typography.headlineLarge
                        )
                    }
                },
                subtitle = {
                    state.exerciseSets?.let {
                        val setCount = remember(it) {
                            it.values.sumOf { sets -> sets.size }
                        }
                        val exerciseCount = it.size

                        Text(stringResource(R.string.exerciseAndSetCount, exerciseCount, setCount))
                    }
                },
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (val sets = state.exerciseSets) {
                null -> FullScreenLoading()
                else -> HistoryDetailContent(
                    modifier = Modifier,
                    exerciseSets = sets,
                    onAction = viewModel::onAction
                )
            }
        }
    }
}

@Composable
private fun HistoryDetailContent(
    modifier: Modifier = Modifier,
    exerciseSets: Map<ExerciseEntity, List<SetEntity>>,
    onAction: (HistoryDetailAction) -> Unit
) {
    Column(modifier = modifier.padding(horizontal = 8.dp)) {
        exerciseSets.forEach { (exercise, sets) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Min)
                    .clickable { onAction(HistoryDetailAction.SelectExercise(exercise)) },
                horizontalArrangement = spacedBy(16.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    ExerciseProfile(
                        modifier = Modifier.clip(RoundedCornerShape(8.dp)),
                        exercise = exercise
                    )

                    if (exercise != exerciseSets.keys.last()) {
                        Box(
                            modifier = Modifier
                                .width(3.dp)
                                .weight(1f)
                                .padding(vertical = 2.dp)
                                .clip(RoundedCornerShape(.5.dp))
                                .background(color = MaterialTheme.colorScheme.surfaceContainerHighest)
                        )
                    }
                }

                Column(modifier = Modifier.padding(bottom = 8.dp)) {
                    Text(
                        text = exercise.name,
                        style = MaterialTheme.typography.labelLarge
                    )
                    Text(
                        text = "${exercise.muscleGroup} · ${exercise.equipment}",
                        style = MaterialTheme.typography.labelMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(horizontalArrangement = spacedBy(8.dp)) {
                        sets.forEach { set ->
                            Card(
                                shape = RoundedCornerShape(4.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerHighest
                                )
                            ) {
                                Text(
                                    modifier = Modifier.padding(vertical = 2.dp, horizontal = 8.dp),
                                    text = set.toString()
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}


@Preview
@Composable
private fun PreviewHistoryDetail() {
    val sets = mapOf(
        ExerciseEntity(
            id = 0,
            name = "Testing 1",
            description = "",
            muscleGroup = MuscleGroup.SHOULDERS,
            equipment = Equipment.DUMBBELL
        ) to listOf(
            SetEntity(exerciseId = 0, weight = 10.0, reps = 5, date = 0)
        ),
        ExerciseEntity(
            id = 1,
            name = "Testing 2",
            description = "This is a test for 2",
            muscleGroup = MuscleGroup.SHOULDERS,
            equipment = Equipment.DUMBBELL
        ) to listOf(
            SetEntity(exerciseId = 0, weight = 10.0, reps = 5, date = 0)
        ),
        ExerciseEntity(
            id = 2,
            name = "Testing 3",
            description = "",
            muscleGroup = MuscleGroup.SHOULDERS,
            equipment = Equipment.DUMBBELL
        ) to listOf(
            SetEntity(exerciseId = 0, weight = 10.0, reps = 5, date = 0)
        ),
    )

    GymTrackerTheme(darkTheme = true) {
        Surface {
            Scaffold(
                modifier = Modifier,
                topBar = {
                    LargeFlexibleTopAppBar(
                        navigationIcon = { NavBackButton(onClick = {}) },
                        title = {
                            Column {
                                Text("day")
                                Text(
                                    text = "dayOfWeek",
                                    style = MaterialTheme.typography.headlineLarge
                                )
                            }
                        },
                        subtitle = {

                        },
                    )
                }
            ) { innerPadding ->
                Box(modifier = Modifier.padding(innerPadding)) {
                    HistoryDetailContent(exerciseSets = sets) { }
                }
            }
        }
    }
}
