package com.kenji.gym.tracker.ui

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.runtime.result.rememberResultEventBusNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.ui.Route.Exercise
import com.kenji.gym.tracker.ui.Route.ExerciseSelector
import com.kenji.gym.tracker.ui.Route.Exercises
import com.kenji.gym.tracker.ui.Route.HistoryDetail
import com.kenji.gym.tracker.ui.Route.ModifyExercise
import com.kenji.gym.tracker.ui.Route.Workout
import com.kenji.gym.tracker.ui.Route.Workouts
import com.kenji.gym.tracker.ui.screen.exercise.detail.ExerciseDetailScreen
import com.kenji.gym.tracker.ui.screen.exercise.detail.ExerciseDetailViewModel
import com.kenji.gym.tracker.ui.screen.exercise.list.ExerciseListScreen
import com.kenji.gym.tracker.ui.screen.exercise.modify.ModifyExerciseScreen
import com.kenji.gym.tracker.ui.screen.exercise.modify.ModifyExerciseViewModel
import com.kenji.gym.tracker.ui.screen.exercise.selector.ExerciseSelectorScreen
import com.kenji.gym.tracker.ui.screen.exercise.selector.ExerciseSelectorViewModel
import com.kenji.gym.tracker.ui.screen.history.detail.HistoryDetailScreen
import com.kenji.gym.tracker.ui.screen.history.detail.HistoryDetailViewModel
import com.kenji.gym.tracker.ui.screen.workout.detail.WorkoutDetailScreen
import com.kenji.gym.tracker.ui.screen.workout.detail.WorkoutDetailViewModel
import com.kenji.gym.tracker.ui.screen.workout.list.WorkoutListScreen

@Composable
fun AppNavigation() {
    val backStack = rememberBackStack(Exercises)

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = backStack.lastOrNull() == Exercises,
                    onClick = {
                        backStack.clear()
                        backStack.add(Exercises)
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.ic_equipment_barbell),
                            contentDescription = stringResource(R.string.exercises)
                        )
                    }
                )

                NavigationBarItem(
                    selected = backStack.lastOrNull() == Workouts,
                    onClick = {
                        backStack.clear()
                        backStack.add(Workouts)
                    },
                    icon = {
                        Icon(
                            painter = painterResource(R.drawable.calendar),
                            contentDescription = stringResource(R.string.workouts)
                        )
                    }
                )
            }
        },
        contentWindowInsets = WindowInsets()
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier.padding(innerPadding),
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator(),
                rememberResultEventBusNavEntryDecorator()
            ),
            entryProvider = { key ->
                return@NavDisplay when (key) {
                    Exercises -> NavEntry(key) {
                        ExerciseListScreen(
                            onSelectExercise = { exercise ->
                                backStack.add(Exercise(exercise.id))
                            },
                            onAddExercise = {
                                backStack.add(ModifyExercise())
                            }
                        )
                    }

                    is Exercise -> NavEntry(key) {
                        ExerciseDetailScreen(
                            viewModel = hiltViewModel<ExerciseDetailViewModel, ExerciseDetailViewModel.Factory>(
                                creationCallback = { factory -> factory.create(navKey = key) }
                            ),
                            onEdit = { backStack.add(ModifyExercise(id = key.id)) },
                            onBackPressed = { backStack.removeLastOrNull() },
                            onSelectDay = { day -> backStack.add(HistoryDetail(day)) }
                        )
                    }

                    is ModifyExercise -> NavEntry(key) {
                        ModifyExerciseScreen(
                            viewModel = hiltViewModel<ModifyExerciseViewModel, ModifyExerciseViewModel.Factory>(
                                creationCallback = { factory -> factory.create(navKey = key) }
                            ),
                            onBackPressed = { backStack.removeLastOrNull() }
                        )
                    }

                    Workouts -> NavEntry(key) {
                        WorkoutListScreen(
                            onSelectWorkout = { day -> backStack.add(Workout(day.ordinal)) }
                        )
                    }

                    is Workout -> NavEntry(key) {
                        WorkoutDetailScreen(
                            viewModel = hiltViewModel<WorkoutDetailViewModel, WorkoutDetailViewModel.Factory>(
                                creationCallback = { factory -> factory.create(navKey = key) }
                            ),
                            onPressExerciseSelector = { backStack.add(ExerciseSelector(day = it.ordinal)) },
                            onSelectExercises = { backStack.add(Exercise(id = it.id)) },
                            onBackPressed = { backStack.removeLastOrNull() }
                        )
                    }

                    is ExerciseSelector -> NavEntry(key) {
                        ExerciseSelectorScreen(
                            viewModel = hiltViewModel<ExerciseSelectorViewModel, ExerciseSelectorViewModel.Factory>(
                                creationCallback = { factory -> factory.create(navKey = key) }
                            ),
                            onBackPressed = { backStack.removeLastOrNull() },
                            onAddExercise = { backStack.add(ModifyExercise()) }
                        )
                    }

                    is HistoryDetail -> NavEntry(key) {
                        HistoryDetailScreen(
                            viewModel = hiltViewModel<HistoryDetailViewModel, HistoryDetailViewModel.Factory>(
                                creationCallback = { factory -> factory.create(navKey = key) }
                            ),
                            onSelectExercise = { exercise -> backStack.add(Exercise(exercise.id)) },
                            onBackPressed = { backStack.removeLastOrNull() }
                        )
                    }
                }
            }
        )
    }
}
