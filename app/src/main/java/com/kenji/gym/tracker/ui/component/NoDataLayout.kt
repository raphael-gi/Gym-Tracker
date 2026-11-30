package com.kenji.gym.tracker.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun NoDataLayout(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = modifier.dashedBorder(),
        verticalArrangement = Arrangement.Center,
        content = content
    )
}

@Composable
fun Modifier.dashedBorder(): Modifier {
    val borderColor = MaterialTheme.colorScheme.surfaceContainerHighest

    return drawBehind {
        drawRoundRect(
            color = borderColor,
            cornerRadius = CornerRadius(8.dp.toPx()),
            style = Stroke(
                width = 2f,
                pathEffect = PathEffect.dashPathEffect(
                    floatArrayOf(10f, 10f),
                    0f
                )
            )
        )
    }
}