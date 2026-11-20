package com.kenji.gym.tracker.ui.component

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.ui.theme.armsAccent
import com.kenji.gym.tracker.ui.theme.armsContainer
import com.kenji.gym.tracker.ui.theme.armsOnContainer
import com.kenji.gym.tracker.ui.theme.backAccent
import com.kenji.gym.tracker.ui.theme.backContainer
import com.kenji.gym.tracker.ui.theme.backOnContainer
import com.kenji.gym.tracker.ui.theme.chestAccent
import com.kenji.gym.tracker.ui.theme.chestContainer
import com.kenji.gym.tracker.ui.theme.chestOnContainer
import com.kenji.gym.tracker.ui.theme.coreAccent
import com.kenji.gym.tracker.ui.theme.coreContainer
import com.kenji.gym.tracker.ui.theme.coreOnContainer
import com.kenji.gym.tracker.ui.theme.legsAccent
import com.kenji.gym.tracker.ui.theme.legsContainer
import com.kenji.gym.tracker.ui.theme.legsOnContainer
import com.kenji.gym.tracker.ui.theme.shouldersAccent
import com.kenji.gym.tracker.ui.theme.shouldersContainer
import com.kenji.gym.tracker.ui.theme.shouldersOnContainer

@Composable
fun muscleGroupColorContainer(muscleGroup: MuscleGroup): Color {
    return when (muscleGroup) {
        MuscleGroup.BACK -> MaterialTheme.colorScheme.backContainer
        MuscleGroup.CHEST -> MaterialTheme.colorScheme.chestContainer
        MuscleGroup.LEGS -> MaterialTheme.colorScheme.legsContainer
        MuscleGroup.ARMS -> MaterialTheme.colorScheme.armsContainer
        MuscleGroup.SHOULDERS -> MaterialTheme.colorScheme.shouldersContainer
        MuscleGroup.CORE -> MaterialTheme.colorScheme.coreContainer
    }
}

@Composable
fun muscleGroupColorOnContainer(muscleGroup: MuscleGroup): Color {
    return when (muscleGroup) {
        MuscleGroup.BACK -> MaterialTheme.colorScheme.backOnContainer
        MuscleGroup.CHEST -> MaterialTheme.colorScheme.chestOnContainer
        MuscleGroup.LEGS -> MaterialTheme.colorScheme.legsOnContainer
        MuscleGroup.ARMS -> MaterialTheme.colorScheme.armsOnContainer
        MuscleGroup.SHOULDERS -> MaterialTheme.colorScheme.shouldersOnContainer
        MuscleGroup.CORE -> MaterialTheme.colorScheme.coreOnContainer
    }
}

@Composable
fun muscleGroupColorAccent(muscleGroup: MuscleGroup): Color {
    return when (muscleGroup) {
        MuscleGroup.BACK -> MaterialTheme.colorScheme.backAccent
        MuscleGroup.CHEST -> MaterialTheme.colorScheme.chestAccent
        MuscleGroup.LEGS -> MaterialTheme.colorScheme.legsAccent
        MuscleGroup.ARMS -> MaterialTheme.colorScheme.armsAccent
        MuscleGroup.SHOULDERS -> MaterialTheme.colorScheme.shouldersAccent
        MuscleGroup.CORE -> MaterialTheme.colorScheme.coreAccent
    }
}
