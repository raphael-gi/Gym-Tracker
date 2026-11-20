package com.kenji.gym.tracker.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.entity.Equipment
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.ui.theme.GymTrackerTheme

@Composable
fun ExerciseProfile(modifier: Modifier = Modifier, exercise: ExerciseEntity) {
    Box(
        modifier = modifier.background(color = muscleGroupColorContainer(exercise.muscleGroup)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            modifier = Modifier.padding(10.dp),
            painter = equipmentIcon(equipment = exercise.equipment),
            contentDescription = exercise.equipment.toString()
        )
    }
}

@Preview
@Composable
private fun PreviewExerciseList() {
    val exercise = ExerciseEntity(
        id = 1,
        name = "Testing 3",
        description = "",
        muscleGroup = MuscleGroup.SHOULDERS,
        equipment = Equipment.DUMBBELL
    )

    GymTrackerTheme {
        Surface {
            ExerciseProfile(
                modifier = Modifier,
                exercise = exercise,
            )
        }
    }
}
