package com.kenji.gym.tracker.ui.screen.exercise.modify

import androidx.compose.foundation.text.input.TextFieldState
import com.kenji.gym.tracker.entity.Equipment
import com.kenji.gym.tracker.entity.MuscleGroup

data class ModifyExerciseState(
    val id: Long? = null,
    val nameState: TextFieldState = TextFieldState(),
    val descriptionState: TextFieldState = TextFieldState(),
    val muscleGroup: MuscleGroup? = null,
    val equipment: Equipment? = null
) {
    fun isValid(): Boolean {
        return nameState.text.isNotEmpty() && muscleGroup != null && equipment != null
    }
}

sealed interface ModifyExerciseAction {
    data class SetName(val name: String) : ModifyExerciseAction
    data class SetMuscleGroup(val muscleGroup: MuscleGroup) : ModifyExerciseAction
    data class SetEquipment(val equipment: Equipment) : ModifyExerciseAction
    data object Create : ModifyExerciseAction
}

sealed interface ModifyExerciseEffect {
    data object Created : ModifyExerciseEffect
}
