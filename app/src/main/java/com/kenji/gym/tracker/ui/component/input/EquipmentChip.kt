package com.kenji.gym.tracker.ui.component.input

import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.Equipment
import com.kenji.gym.tracker.ui.component.equipmentIcon

@Composable
fun EquipmentChip(equipment: Equipment, selected: Boolean, onClick: () -> Unit) {
    InputChip(
        selected = selected,
        leadingIcon = {
            Icon(
                painter = if (selected) painterResource(R.drawable.check)
                else equipmentIcon(equipment),
                contentDescription = equipment.toString()
            )
        },
        label = { Text(text = equipment.toString()) },
        onClick = onClick
    )
}