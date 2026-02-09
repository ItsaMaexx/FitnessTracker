package com.example.fitnesstracker.components

import android.util.Log
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import com.example.fitnesstracker.MainActivity
import com.example.fitnesstracker.apiHandlers.dataClasses.Workout
import com.example.fitnesstracker.apiHandlers.deleteWorkout
import com.example.fitnesstracker.db.AppDatabase.Companion.getDatabase
import kotlinx.coroutines.launch

@Composable
fun ConfirmDeleteWindow(workout: Workout?, onDismiss: () -> Unit) {
    val scope = rememberCoroutineScope()
    val db = getDatabase(MainActivity())


    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Are you sure to delete this workout?") },
        confirmButton = {
            Button(onClick = {
                val id = workout?.workoutNumber
                val localId = workout!!.localId
                scope.launch {
                    if (id != null) {
                        try {
                            deleteWorkout(id)
                            Log.i("DELETE", "Deleted workout with id $id")
                        } catch (e: Exception) {
                            Log.e("DELETE", "Failed to delete workout with id $id: ${e.message}")
                        }
                    } else {
                        db.workoutDao().deleteById(localId)
                        Log.i("DELETE", "Deleted locally workout with id $localId")
                    }
                }
                onDismiss()
        }) {
                Text("Yes")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) {
                Text("Cancel")
            }
        })
}