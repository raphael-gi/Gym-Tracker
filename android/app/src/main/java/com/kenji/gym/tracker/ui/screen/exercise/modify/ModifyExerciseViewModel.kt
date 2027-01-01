package com.kenji.gym.tracker.ui.screen.exercise.modify

import androidx.appstate.transform.transform
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kenji.gym.tracker.data.db.dao.ExerciseDao
import com.kenji.gym.tracker.entity.Equipment
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.ui.Route
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

@HiltViewModel(assistedFactory = ModifyExerciseViewModel.Factory::class)
class ModifyExerciseViewModel @AssistedInject constructor(
    private val dao: ExerciseDao,
    @Assisted navKey: Route.ModifyExercise,
) : ViewModel() {
    companion object {
        private val backKeywords = arrayOf("Pull", "Row")
        private val chestKeywords = arrayOf("Bench")
        private val armsKeywords = arrayOf("Curl", "Pushdown")
    }

    @AssistedFactory
    interface Factory {
        fun create(navKey: Route.ModifyExercise): ModifyExerciseViewModel
    }

    private var nameState by mutableStateOf(TextFieldState())
    private var descriptionState by mutableStateOf(TextFieldState())
    private var muscleGroup by mutableStateOf<MuscleGroup?>(null)
    private var equipment by mutableStateOf<Equipment?>(null)

    val state by transform(
        initialValue = ModifyExerciseState(),
        scope = viewModelScope,
        dispatcher = Dispatchers.Default
    ) {
        ModifyExerciseState(
            id = navKey.id,
            nameState = nameState,
            descriptionState = descriptionState,
            muscleGroup = muscleGroup,
            equipment = equipment
        )
    }

    private val _effect = Channel<ModifyExerciseEffect>()
    val effect = _effect.receiveAsFlow()

    fun onAction(action: ModifyExerciseAction) {
        when (action) {
            is ModifyExerciseAction.SetName -> onSetName(action.name)
            is ModifyExerciseAction.SetMuscleGroup -> onSetMuscleGroup(action.muscleGroup)
            is ModifyExerciseAction.SetEquipment -> onSetEquipment(action.equipment)
            ModifyExerciseAction.Create -> onCreate()
        }
    }

    private fun onSetName(name: String) {
        if (muscleGroup == null) {
            if (backKeywords.any { name.contains(it, ignoreCase = true) }) {
                muscleGroup = MuscleGroup.BACK
            } else if (chestKeywords.any { name.contains(it, ignoreCase = true) }) {
                muscleGroup = MuscleGroup.CHEST
            } else if (armsKeywords.any { name.contains(it, ignoreCase = true) }) {
                muscleGroup = MuscleGroup.ARMS
            }
        }
    }

    private fun onSetMuscleGroup(muscleGroup: MuscleGroup) {
        this.muscleGroup = muscleGroup
    }

    private fun onSetEquipment(equipment: Equipment) {
        this.equipment = equipment
    }

    private fun onCreate() {
        val exercise = ExerciseEntity(
            id = state.id ?: 0,
            name = state.nameState.text.toString(),
            description = state.descriptionState.text.toString().ifEmpty { null },
            muscleGroup = muscleGroup ?: return,
            equipment = equipment ?: return
        )

        viewModelScope.launch {
            dao.upsertExercise(exercise)
            _effect.send(ModifyExerciseEffect.Created)
        }
    }

    init {
        navKey.id?.let { exerciseId ->
            viewModelScope.launch {
                dao.getExerciseById(exerciseId).collect { exercise ->
                    nameState = TextFieldState(exercise.name)
                    exercise.description?.let { descriptionState = TextFieldState(it) }
                    muscleGroup = exercise.muscleGroup
                    equipment = exercise.equipment
                }
            }
        }
    }
}