package com.kenji.gym.tracker.ui.screen.workout.detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.PointerInputChange
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.DayOfWeek
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.WorkoutExerciseEntity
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
                val listState = rememberLazyListState()

                var draggedIndex by remember { mutableIntStateOf(-1) }
                var targetIndex by remember { mutableIntStateOf(-1) }

                LazyColumn(
                    modifier = Modifier.pointerInput(Unit) {
                        /*
                        awaitEachGesture {
                            try {
                                val down = awaitFirstDown(requireUnconsumed = false)
                                val drag = awaitLongPressOrCancellation(down.id)
                                    ?: return@awaitEachGesture

                                val from = listState.layoutInfo.visibleItemsInfo.firstOrNull {
                                    drag.position.y >= it.offset && drag.position.y <= it.size + it.offset
                                } ?: return@awaitEachGesture

                                draggedIndex = from.index

                                var pointer = drag.id
                                var change: PointerInputChange? = null

                                while (change == null || change.pressed) {
                                    change = awaitVerticalDragOrCancellation(pointer)

                                    if (change != null) {
                                        dragOffset += change.positionChange().y
                                        pointer = change.id
                                    }
                                }

                                val to = listState.layoutInfo.visibleItemsInfo.firstOrNull {
                                    change.position.y >= it.offset && change.position.y <= it.size + it.offset
                                }

                                draggedIndex = -1
                                dragOffset = 0f

                                println("From: ${from.index}, To: ${to?.index}")

                                /*
                            if (
                                drag(drag.id) {
                                    onDrag(it, it.positionChange())
                                    it.consume()
                                }
                            ) {
                                // consume up if we quit drag gracefully with the up
                                currentEvent.changes.fastForEach { if (it.changedToUp()) it.consume() }
                                onDragEnd()
                            } else {
                                onDragCancel()
                            }
                             */
                            } catch (c: CancellationException) {
                                throw c
                            }
                        }
                         */

                        /*
                        detectDragGesturesAfterLongPress(
                            onDragStart = { offset ->
                                val selected = listState.layoutInfo.visibleItemsInfo.firstOrNull {
                                    offset.y >= it.offset && offset.y <= it.size + it.offset
                                }

                                selected?.index?.let { draggedIndex = it }
                            },
                            onDrag = { change, amount ->
                                dragOffset += amount.y

                                val info = listState.layoutInfo
                                    .visibleItemsInfo
                                    .firstOrNull {
                                        it.index == draggedIndex
                                    } ?: return@detectDragGesturesAfterLongPress

                                val draggedCenter = info.offset + info.size / 2f + dragOffset

                                val target = listState.layoutInfo
                                    .visibleItemsInfo
                                    .firstOrNull {
                                        draggedCenter >= it.offset &&
                                                draggedCenter <= it.offset + it.size
                                    }

                                target?.let {
                                    targetIndex = it.index
                                }
                            },
                            onDragEnd = {
                                if (
                                    draggedIndex >= 0 &&
                                    targetIndex >= 0 &&
                                    draggedIndex != targetIndex
                                ) {
                                    // Mocked reorder: commit only on drag end.
                                    println("From: $draggedIndex, To: $targetIndex")
                                }

                                draggedIndex = -1
                                targetIndex = -1
                                dragOffset = 0f
                            },
                            onDragCancel = {
                                draggedIndex = -1
                                targetIndex = -1
                                dragOffset = 0f
                            }
                        )
                         */
                    },
                    state = listState,
                    verticalArrangement = spacedBy(2.dp)
                ) {
                    itemsIndexed(exercises) { index, exercise ->
                        var dragOffset by remember { mutableFloatStateOf(0f) }
                        var recentChange by remember { mutableStateOf<PointerInputChange?>(null) }

                        ExerciseCell(
                            modifier = Modifier
                                .animateItem()
                                .fillMaxWidth()
                                .pointerInput(Unit) {
                                    detectVerticalDragGestures(
                                        onDragEnd = {
                                            val targetIndex =
                                                getTargetIndex(listState, index, dragOffset)

                                            dragOffset = 0f
                                            recentChange = null

                                            if (targetIndex == null) {
                                                return@detectVerticalDragGestures
                                            }


                                            onAction(
                                                WorkoutDetailAction.Reorder(
                                                    exercise.id,
                                                    index,
                                                    targetIndex
                                                )
                                            )
                                        },
                                        onVerticalDrag = { change, dragAmount ->
                                            change.consume()
                                            recentChange = change
                                            dragOffset += dragAmount
                                        }
                                    )
                                }
                                .clickable { onAction(WorkoutDetailAction.SelectExercise(exercise)) }
                                .offset { IntOffset(0, dragOffset.toInt()) },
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

private fun getTargetIndex(listState: LazyListState, fromIndex: Int, dragOffset: Float): Int? {
    val info = listState.layoutInfo
        .visibleItemsInfo
        .firstOrNull {
            it.index == fromIndex
        } ?: return null

    val draggedCenter = info.offset + info.size / 2f + dragOffset

    val target = listState.layoutInfo
        .visibleItemsInfo
        .firstOrNull {
            draggedCenter >= it.offset && draggedCenter <= it.offset + it.size
        }

    return target?.index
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