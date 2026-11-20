package com.kenji.gym.tracker.ui.component.button

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.R
import com.kenji.gym.tracker.ui.theme.GymTrackerTheme

@Composable
fun ActionButton(
    modifier: Modifier = Modifier,
    @StringRes text: Int,
    @DrawableRes icon: Int,
    enabled: Boolean = true,
    onClick: () -> Unit
) {
    val shape = RoundedCornerShape(8.dp)
    ElevatedButton(
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        colors = ButtonDefaults.elevatedButtonColors(
            containerColor = FloatingActionButtonDefaults.containerColor,
            contentColor = contentColorFor(FloatingActionButtonDefaults.containerColor)
        ),
        enabled = enabled,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(icon),
                contentDescription = stringResource(text)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = stringResource(text))
        }
    }

    // ExtendedFloatingActionButton()
}

@Preview
@Composable
private fun PreviewActionButton() {
    GymTrackerTheme {
        Surface {
            ActionButton(
                modifier = Modifier.padding(20.dp),
                text = R.string.add_set,
                icon = R.drawable.add,
                enabled = true
            ) { }
        }
    }
}
