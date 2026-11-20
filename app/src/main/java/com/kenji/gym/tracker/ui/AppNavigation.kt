package com.kenji.gym.tracker.ui

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.runtime.result.rememberResultEventBusNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.kenji.gym.tracker.ui.screen.exercise.detail.ExerciseDetailScreen
import com.kenji.gym.tracker.ui.screen.exercise.detail.ExerciseDetailViewModel
import com.kenji.gym.tracker.ui.screen.exercise.list.ExerciseListScreen
import com.kenji.gym.tracker.ui.screen.exercise.modify.ModifyExerciseScreen
import com.kenji.gym.tracker.ui.screen.exercise.modify.ModifyExerciseViewModel

@Composable
fun AppNavigation() {
    val backStack = rememberBackStack(Route.Exercises)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
            rememberResultEventBusNavEntryDecorator()
        ),
        entryProvider = { key ->
            when (key) {
                Route.Exercises -> NavEntry(key) {
                    ExerciseListScreen(
                        onSelectExercise = { exercise ->
                            backStack.add(Route.Exercise(exercise.id))
                        },
                        onAddExercise = {
                            backStack.add(Route.ModifyExercise())
                        },
                        onSelectWorkouts = {
                            backStack.add(Route.Workouts)
                        }
                    )
                }

                is Route.Exercise -> NavEntry(key) {
                    ExerciseDetailScreen(
                        viewModel = hiltViewModel<ExerciseDetailViewModel, ExerciseDetailViewModel.Factory>(
                            creationCallback = { factory -> factory.create(navKey = key) }
                        ),
                        onEdit = { backStack.add(Route.ModifyExercise(id = key.id)) },
                        onBackPressed = { backStack.removeLastOrNull() }
                    )
                }

                is Route.ModifyExercise -> NavEntry(key) {
                    ModifyExerciseScreen(
                        viewModel = hiltViewModel<ModifyExerciseViewModel, ModifyExerciseViewModel.Factory>(
                            creationCallback = { factory -> factory.create(navKey = key) }
                        ),
                        onBackPressed = { backStack.removeLastOrNull() }
                    )
                }

                Route.Workouts -> NavEntry(key) {}
            }
        }
    )
}
