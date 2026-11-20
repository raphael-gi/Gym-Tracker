package com.kenji.gym.tracker.ui.screen.exercise.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.delete
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeFlexibleTopAppBar
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxDefaults
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.Equipment
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.entity.SetEntity
import com.kenji.gym.tracker.ui.component.ExerciseProfile
import com.kenji.gym.tracker.ui.component.button.ActionButton
import com.kenji.gym.tracker.ui.component.button.NavBackButton
import com.kenji.gym.tracker.ui.theme.GymTrackerTheme
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.axis.HorizontalAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.VerticalAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberAxisLineComponent
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.compose.cartesian.data.lineModel
import com.patrykandpatrick.vico.compose.cartesian.layer.LineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLine
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.compose.cartesian.rememberVicoScrollState
import com.patrykandpatrick.vico.compose.common.Fill
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.drop
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun ExerciseDetailScreen(
    viewModel: ExerciseDetailViewModel,
    onEdit: () -> Unit,
    onBackPressed: () -> Unit
) {
    val state = viewModel.state

    val focusManager = LocalFocusManager.current
    val scrollBehavior = TopAppBarDefaults.exitUntilCollapsedScrollBehavior()

    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            LargeFlexibleTopAppBar(
                navigationIcon = { NavBackButton(onClick = onBackPressed) },
                title = {
                    state.exercise?.let { ExerciseHeader(it) }
                },
                subtitle = {
                    state.exercise?.let { ExerciseSubHeader(it) }
                },
                scrollBehavior = scrollBehavior,
                actions = {
                    IconButton(onClick = onEdit) {
                        Icon(
                            painter = painterResource(R.drawable.edit),
                            contentDescription = stringResource(R.string.edit)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        state.exercise?.let {
            ExerciseDetailContent(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectTapGestures(onTap = { focusManager.clearFocus() })
                    },
                exercise = it,
                sets = state.sets,
                history = state.history,
                onAction = viewModel::onAction
            )
        }
    }
}

@Composable
private fun ExerciseDetailContent(
    modifier: Modifier = Modifier,
    exercise: ExerciseEntity,
    sets: List<SetEntity>,
    history: Map<Long, List<SetEntity>>,
    onAction: (ExerciseDetailAction) -> Unit
) {
    LazyColumn(modifier = modifier.padding(horizontal = 12.dp)) {
        item { Spacer(modifier = Modifier.height(12.dp)) }

        exerciseSets(sets, onAction)

        item {
            Spacer(modifier = Modifier.height(12.dp))
            HistoryChart(history)
            Spacer(modifier = Modifier.height(12.dp))
        }

        exerciseHistory(history)

        item { Spacer(modifier = Modifier.height(12.dp)) }

        exerciseDescription(exercise)
    }
}

@Composable
private fun ExerciseHeader(exercise: ExerciseEntity) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ExerciseProfile(
            modifier = Modifier.clip(RoundedCornerShape(8.dp)),
            exercise = exercise
        )
        Text(
            text = exercise.name,
            style = MaterialTheme.typography.titleLarge
        )
    }
}

@Composable
private fun ExerciseSubHeader(exercise: ExerciseEntity) {
    Text(
        text = "${exercise.muscleGroup} · ${exercise.equipment}",
        style = MaterialTheme.typography.labelMedium
    )
}

private fun LazyListScope.exerciseSets(
    sets: List<SetEntity>,
    onAction: (ExerciseDetailAction) -> Unit
) {
    itemsIndexed(sets, key = { _, set -> set.id }) { index, set ->
        ExerciseSet(
            modifier = Modifier.animateItem(),
            set = set,
            index = index,
            lastIndex = sets.lastIndex,
            onAction = onAction
        )
    }

    item {
        Spacer(modifier = Modifier.height(12.dp))
        ActionButton(text = R.string.add_set, icon = R.drawable.add) {
            onAction(ExerciseDetailAction.AddSet)
        }
    }
}

@Composable
private fun ExerciseSet(
    modifier: Modifier,
    set: SetEntity,
    index: Int,
    lastIndex: Int,
    onAction: (ExerciseDetailAction) -> Unit
) {
    val topRadius = if (index == 0) 8.dp else 4.dp
    val bottomRadius = if (index == lastIndex) 8.dp else 4.dp

    val shape = RoundedCornerShape(
        topStart = topRadius,
        topEnd = topRadius,
        bottomStart = bottomRadius,
        bottomEnd = bottomRadius,
    )

    val position = SwipeToDismissBoxDefaults.positionalThreshold

    val swipeToDismissState = remember(set.id) {
        SwipeToDismissBoxState(
            initialValue = SwipeToDismissBoxValue.Settled,
            positionalThreshold = position
        )
    }

    SwipeToDismissBox(
        modifier = modifier
            .padding(vertical = 2.dp)
            .clip(shape),
        state = swipeToDismissState,
        enableDismissFromEndToStart = false,
        onDismiss = {
            onAction(ExerciseDetailAction.DeleteSet(set))
        },
        backgroundContent = {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.errorContainer),
                contentAlignment = Alignment.CenterStart
            ) {
                Icon(
                    modifier = Modifier.padding(8.dp),
                    painter = painterResource(R.drawable.delete),
                    contentDescription = stringResource(R.string.delete),
                    tint = MaterialTheme.colorScheme.onErrorContainer
                )
            }
        }
    ) {
        Row(
            modifier = Modifier.background(color = MaterialTheme.colorScheme.surfaceContainer),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SetIndicator(
                modifier = Modifier.padding(horizontal = 12.dp),
                set = index + 1
            )

            SetField(
                value = set.weight.toString(),
                suffix = { Text(stringResource(R.string.kg)) },
                align = TextAlign.Right,
                onUpdate = { onAction(ExerciseDetailAction.SetWeight(set, it)) }
            )

            Text(
                modifier = Modifier.padding(horizontal = 12.dp),
                text = "x"
            )

            SetField(set.reps?.toString() ?: "") {
                onAction(ExerciseDetailAction.SetReps(set, it))
            }
        }
    }
}

@Composable
private fun SetIndicator(modifier: Modifier = Modifier, set: Int) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(color = MaterialTheme.colorScheme.surfaceContainerHighest)
            .width(25.dp)
            .aspectRatio(1f),
        contentAlignment = Alignment.Center
    ) {
        Text("$set")
    }
}

@OptIn(FlowPreview::class)
@Composable
private fun RowScope.SetField(
    value: String,
    suffix: @Composable (() -> Unit)? = null,
    align: TextAlign = TextAlign.Left,
    onUpdate: (String) -> Unit
) {
    val focusManager = LocalFocusManager.current

    val usernameState = rememberTextFieldState(value)

    LaunchedEffect(usernameState) {
        snapshotFlow { usernameState.text.toString() }
            .drop(1)
            .debounce(200.milliseconds)
            .collectLatest { onUpdate(it) }
    }

    OutlinedTextField(
        modifier = Modifier.weight(1f),
        state = usernameState,
        suffix = suffix,
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        keyboardOptions = KeyboardOptions.Default.copy(
            keyboardType = KeyboardType.Number,
            imeAction = ImeAction.Done
        ),
        lineLimits = TextFieldLineLimits.SingleLine,
        textStyle = LocalTextStyle.current.copy(textAlign = align),
        onKeyboardAction = {
            val isMovedDown = focusManager.moveFocus(FocusDirection.Next)
            if (isMovedDown) {
                return@OutlinedTextField
            }

            focusManager.clearFocus()
        },
        outputTransformation = OutputTransformation {
            if (
                length >= 2 &&
                charAt(length - 2) == '.' &&
                charAt(length - 1) == '0'
            ) {
                delete(length - 2, length)
            }
        }
    )
}


@Composable
private fun HistoryChart(history: Map<Long, List<SetEntity>>) {
    val modelProducer = remember { CartesianChartModelProducer() }

    LaunchedEffect(history) {
        val x = history.keys
        val y = history.values.map { it.maxOf(SetEntity::weight) }

        modelProducer.runTransaction {
            lineModel { series(x = x, y = y) }
        }
    }

    Box(
        modifier = Modifier.background(
            color = MaterialTheme.colorScheme.surfaceContainer,
            shape = RoundedCornerShape(8.dp)
        )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(stringResource(R.string.progress))

            Spacer(modifier = Modifier.height(8.dp))

            CartesianChartHost(
                modifier = Modifier,
                scrollState = rememberVicoScrollState(scrollEnabled = false),
                chart = rememberCartesianChart(
                    rememberLineCartesianLayer(
                        lineProvider = LineCartesianLayer.LineProvider.series(
                            LineCartesianLayer.rememberLine(
                                fill = LineCartesianLayer.LineFill.single(Fill(MaterialTheme.colorScheme.primary)),
                                areaFill = LineCartesianLayer.AreaFill.single(
                                    Fill(MaterialTheme.colorScheme.surfaceContainerHighest)
                                ),
                                interpolator = LineCartesianLayer.Interpolator.catmullRom(),
                            )
                        ),
                    ),
                    startAxis = VerticalAxis.rememberStart(
                        line = null,
                        guideline = rememberAxisLineComponent(),
                        tick = null
                    ),
                    bottomAxis = HorizontalAxis.rememberBottom(
                        line = null,
                        guideline = null,
                        tick = null,
                        valueFormatter = { _, value, _ ->
                            formatDate(value.toLong(), "dd.MM")
                        }
                    ),
                ),
                modelProducer = modelProducer,
            )
        }
    }
}

private fun LazyListScope.exerciseHistory(history: Map<Long, List<SetEntity>>) {
    stickyHeader { Text(stringResource(R.string.history)) }

    item {
        Spacer(modifier = Modifier.height(8.dp))
    }

    history.forEach { (date, sets) ->
        item {
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(formatDate(date, "dd.MM.yyyy"))

                    Spacer(modifier = Modifier.height(8.dp))

                    sets.forEachIndexed { index, set ->
                        Row {
                            SetIndicator(set = index + 1)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("${set.weight} ${stringResource(R.string.kg)} x ${set.reps}")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

private fun LazyListScope.exerciseDescription(exercise: ExerciseEntity) {
    exercise.description?.let { description ->
        stickyHeader { Text(stringResource(R.string.description)) }
        item { Text(description) }
    }
}

private fun formatDate(dateTime: Long, pattern: String): String {
    val formatter = DateTimeFormatter.ofPattern(pattern).withZone(ZoneId.systemDefault())
    return formatter.format(Instant.ofEpochMilli(dateTime))
}


@Preview
@Composable
private fun PreviewExerciseDetail() {
    GymTrackerTheme(darkTheme = true) {
        Surface {
            ExerciseDetailContent(
                exercise = ExerciseEntity(
                    id = 0,
                    name = "Bench",
                    description = "testing",
                    muscleGroup = MuscleGroup.SHOULDERS,
                    equipment = Equipment.BARBELL
                ),
                sets = listOf(
                    SetEntity(
                        id = 0,
                        exerciseId = 0,
                        weight = 2.0,
                        reps = 5,
                        date = 0
                    )
                ),
                history = mapOf(
                    1795136146141 to listOf(
                        SetEntity(
                            id = 0,
                            exerciseId = 0,
                            weight = 2.0,
                            reps = 5,
                            date = 0
                        )
                    ),
                    1791126146141 to listOf(
                        SetEntity(
                            id = 0,
                            exerciseId = 0,
                            weight = 2.0,
                            reps = 5,
                            date = 0
                        )
                    )
                ),
            ) {}
        }
    }
}
