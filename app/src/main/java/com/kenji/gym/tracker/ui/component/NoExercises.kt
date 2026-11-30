package com.kenji.gym.tracker.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement.spacedBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.kenji.gym.tracker.R

@Composable
fun NoExercises(onClick: () -> Unit) {
    NoDataLayout(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = spacedBy(8.dp)
        ) {
            IconIndicator(R.drawable.ic_equipment_barbell, R.string.exercises)
            Text(stringResource(R.string.no_exercises_yet))
            Row {
                Icon(
                    painter = painterResource(R.drawable.add),
                    contentDescription = stringResource(R.string.add_set)
                )
                Text(stringResource(R.string.create_exercise))
            }
        }
    }
}

@Composable
fun NoExercisesPlanned(onClick: () -> Unit) {
    NoDataLayout(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = spacedBy(8.dp)
        ) {
            IconIndicator(R.drawable.rest_day, R.string.rest_day)
            Text(stringResource(R.string.rest_day))
            Text(stringResource(R.string.no_exercises_planned))
            Row {
                Icon(
                    painter = painterResource(R.drawable.add),
                    contentDescription = stringResource(R.string.add_set)
                )
                Text(stringResource(R.string.add_exercise))
            }
        }
    }
}
