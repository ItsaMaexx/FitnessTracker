package com.example.fitnesstracker.components

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitnesstracker.apiHandlers.dataClasses.Workout


@Composable
fun WorkoutCard(workout: Workout, modifier: Modifier = Modifier, onClick: () -> Unit ) {
    Log.i("WorkoutCard", "Workout: $workout")
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        ), border = BorderStroke(1.dp, Color.Gray)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Column(
                modifier = Modifier.weight(1f).padding(end = 8.dp)
            ) {
                Text(text = workout.date ?: "No Date");
                Text(text = "Übung: ${workout.workout}");
                Text(text = "Sätze: ${workout.sets}");
                Text(text = "Wiederholungen: ${workout.reps}");
                Text(text = "Notiz: ${workout.notes ?: "Keine Notiz"}");
                Text(text = "ID: ${workout.id ?: "Keine Notiz"}");
            }
            FilledTonalIconButton(
                onClick = onClick,
            ) {
                Text(text = "X")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WorkoutCardPreview(){
    val workout = Workout(
        id = "123515",
        workoutNumber = 1,
        workout = "Bankdrücken",
        sets = 3,
        reps = 12,
        date = "12.02.2025aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa",
        v = 0,
        notes = null,
    )
    WorkoutCard(workout , onClick = {})
}
