package com.kenji.gym.tracker.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.entity.Equipment
import com.kenji.gym.tracker.entity.ExerciseEntity
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.ui.theme.GymTrackerTheme

@Composable
fun ExerciseCell(modifier: Modifier, exercise: ExerciseEntity) {
    ExerciseCellContainer(modifier = modifier) {
        ExerciseCellContent(exercise = exercise)
    }
}

@Composable
fun ExerciseCell(
    modifier: Modifier = Modifier,
    exercise: ExerciseEntity,
    checked: Boolean,
    onToggle: () -> Unit
) {
    ExerciseCellContainer(modifier = modifier.clickable(onClick = onToggle)) {
        ExerciseCellContent(exercise = exercise)

        Checkbox(checked, onCheckedChange = { onToggle() })
    }
}

@Composable
private fun ExerciseCellContent(modifier: Modifier = Modifier, exercise: ExerciseEntity) {
    Row(
        modifier = modifier.padding(8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = spacedBy(8.dp)
    ) {
        ExerciseProfile(
            modifier = Modifier.clip(RoundedCornerShape(8.dp)),
            exercise = exercise
        )
        Column {
            Text(
                text = exercise.name,
                style = MaterialTheme.typography.labelLarge
            )
            Text(
                text = "${exercise.muscleGroup} · ${exercise.equipment}",
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

@Composable
private fun ExerciseCellContainer(
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .background(color = MaterialTheme.colorScheme.surfaceContainer),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
        content = content
    )
}


@Preview
@Composable
private fun ExerciseCellPreview() {
    GymTrackerTheme(darkTheme = true) {
        Surface {
            ExerciseCell(
                exercise = ExerciseEntity(
                    id = 0,
                    name = "Bench",
                    description = null,
                    muscleGroup = MuscleGroup.SHOULDERS,
                    equipment = Equipment.DUMBBELL
                ),
                checked = true,
                onToggle = {}
            )
        }
    }
}
