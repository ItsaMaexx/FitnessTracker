package com.example.fitnesstracker.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import com.example.fitnesstracker.apiHandlers.dataClasses.Workout
import com.example.fitnesstracker.apiHandlers.sendWorkout
import kotlinx.coroutines.launch

@Composable
fun InputDialog(onDismiss: () -> Unit) {
    var workoutDate by remember { mutableStateOf("") }
    var workoutType by remember { mutableStateOf("") }
    var workoutSets by remember { mutableStateOf("") }
    var workoutReps by remember { mutableStateOf("") }
    var workoutNotes by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Workout") },
        text = {
            Column {
                TextField(
                    value = workoutDate,
                    onValueChange = { workoutDate = it },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    label = { Text("Datum") })
                TextField(
                    value = workoutType,
                    onValueChange = { workoutType = it },
                    label = { Text("Welche Übung?") })
                TextField(
                    value = workoutSets,
                    onValueChange = { workoutSets = it },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    label = { Text("Wie viele Sätze?") })
                TextField(
                    value = workoutReps,
                    onValueChange = { workoutReps = it },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    label = { Text("Wie viele Wiederholungen?") })
                TextField(
                    value = workoutNotes,
                    onValueChange = { workoutNotes = it },
                    label = { Text("Notizen?") })
            }
        },
        confirmButton = {
            Button(onClick = {
                if (workoutDate.isNotEmpty() && workoutType.isNotEmpty() && workoutSets.isNotEmpty() && workoutReps.isNotEmpty()) {
                    scope.launch {
                        val workout = Workout(
                            id = null,
                            workout = workoutType,
                            sets = workoutSets.toLong(),
                            reps = workoutReps.toLong(),
                            date = workoutDate,
                            v = null,
                            workoutNumber = null,
                            notes = workoutNotes
                        )
                        sendWorkout(workout)
                        onDismiss()
                    }
                }
            }) {
                Text("Add")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
