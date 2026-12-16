package com.kenji.gym.tracker.ui.screen.exercise.modify

import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FabPosition
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.Equipment
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.ui.component.button.ActionButton
import com.kenji.gym.tracker.ui.component.button.CloseButton
import com.kenji.gym.tracker.ui.component.input.EquipmentChip
import com.kenji.gym.tracker.ui.component.input.FormTextField
import com.kenji.gym.tracker.ui.component.input.MuscleGroupChip
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.drop
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun ModifyExerciseScreen(viewModel: ModifyExerciseViewModel, onBackPressed: () -> Unit) {
    val state = viewModel.state

    val focusManager = LocalFocusManager.current

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                ModifyExerciseEffect.Created -> onBackPressed()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = { CloseButton(onClick = onBackPressed) },
                title = { Text(stringResource(R.string.new_exercise)) }
            )
        },
        floatingActionButton = {
            ActionButton(
                modifier = Modifier.padding(8.dp),
                text = R.string.save,
                icon = R.drawable.check,
                enabled = state.isValid()
            ) {
                viewModel.onAction(ModifyExerciseAction.Create)
            }
        },
        floatingActionButtonPosition = FabPosition.Center,
    ) { innerPadding ->
        ModifyExerciseContent(
            modifier = Modifier
                .padding(innerPadding)
                .padding(8.dp)
                .fillMaxSize()
                .pointerInput(Unit) {
                    detectTapGestures(onTap = { focusManager.clearFocus() })
                },
            nameState = state.nameState,
            descriptionState = state.descriptionState,
            muscleGroup = state.muscleGroup,
            equipment = state.equipment,
            onAction = viewModel::onAction
        )
    }
}

@OptIn(FlowPreview::class)
@Composable
private fun ModifyExerciseContent(
    modifier: Modifier = Modifier,
    nameState: TextFieldState,
    descriptionState: TextFieldState,
    muscleGroup: MuscleGroup?,
    equipment: Equipment?,
    onAction: (ModifyExerciseAction) -> Unit
) {
    val scrollState = rememberScrollState()
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    LaunchedEffect(nameState) {
        snapshotFlow { nameState.text.toString() }
            .drop(1)
            .debounce(200.milliseconds)
            .collectLatest { onAction(ModifyExerciseAction.SetName(it)) }
    }

    Column(
        modifier = modifier.verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        FormTextField(
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester),
            state = nameState,
            lineLimits = TextFieldLineLimits.SingleLine,
            label = stringResource(R.string.name),
        )

        FormTextField(
            modifier = Modifier.fillMaxWidth(),
            state = descriptionState,
            lineLimits = TextFieldLineLimits.MultiLine(),
            label = stringResource(R.string.description)
        )

        Column {
            Text(stringResource(R.string.muscleGroup))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                MuscleGroup.entries.forEach { muscleGroupOption ->
                    MuscleGroupChip(
                        muscleGroup = muscleGroupOption,
                        selected = muscleGroupOption == muscleGroup,
                        onClick = { onAction(ModifyExerciseAction.SetMuscleGroup(muscleGroupOption)) }
                    )
                }
            }
        }

        Column {
            Text(stringResource(R.string.equipment))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                Equipment.entries.forEach { equipmentOption ->
                    EquipmentChip(
                        equipment = equipmentOption,
                        selected = equipmentOption == equipment,
                        onClick = { onAction(ModifyExerciseAction.SetEquipment(equipmentOption)) }
                    )
                }
            }
        }
    }
}