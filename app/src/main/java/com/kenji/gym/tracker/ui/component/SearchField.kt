package com.kenji.gym.tracker.ui.component

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.R

@Composable
fun SearchField(
    modifier: Modifier = Modifier,
    queryState: TextFieldState,
    placeholder: String = stringResource(R.string.search),
) {
    OutlinedTextField(
        modifier = modifier,
        state = queryState,
        placeholder = { Text(placeholder) },
        lineLimits = TextFieldLineLimits.SingleLine,
        leadingIcon = {
            Icon(
                painter = painterResource(R.drawable.search),
                contentDescription = stringResource(R.string.search)
            )
        },
        shape = RoundedCornerShape(8.dp),
        trailingIcon = {
            if (queryState.text.isNotEmpty()) {
                IconButton(onClick = { queryState.clearText() }) {
                    Icon(
                        painter = painterResource(R.drawable.close),
                        contentDescription = stringResource(R.string.clear)
                    )
                }
            }
        }
    )
}
