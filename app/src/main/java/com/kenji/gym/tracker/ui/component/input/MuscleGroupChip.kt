package com.kenji.gym.tracker.ui.component.input

import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.entity.MuscleGroup
import com.kenji.gym.tracker.ui.component.muscleGroupColorAccent

@Composable
fun MuscleGroupChip(muscleGroup: MuscleGroup, selected: Boolean, onClick: () -> Unit) {
    val circlePainter = remember {
        object : Painter() {
            override val intrinsicSize = Size(24f, 24f)
            override fun DrawScope.onDraw() {
                drawCircle(color = Color.White)
            }
        }
    }

    InputChip(
        selected = selected,
        leadingIcon = {
            Icon(
                painter = if (selected) painterResource(R.drawable.check) else circlePainter,
                contentDescription = muscleGroup.toString(),
                tint = muscleGroupColorAccent(muscleGroup),
            )
        },
        label = { Text(text = muscleGroup.toString()) },
        onClick = onClick
    )
}