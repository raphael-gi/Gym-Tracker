package com.kenji.gym.tracker.ui.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.Equipment

@Composable
fun equipmentIcon(equipment: Equipment): Painter {
    val drawableRed = when (equipment) {
        Equipment.BARBELL -> R.drawable.ic_equipment_barbell
        Equipment.DUMBBELL -> R.drawable.ic_equipment_dumbbell
        Equipment.CABLE -> R.drawable.ic_equipment_cable
        Equipment.MACHINE -> R.drawable.ic_equipment_machine
        Equipment.BODYWEIGHT -> R.drawable.ic_equipment_bodyweight
    }

    return painterResource(drawableRed)
}
