package com.example.fitnesstracker

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.fitnesstracker.apiHandlers.dataClasses.Workout
import com.example.fitnesstracker.apiHandlers.getWorkouts
import com.example.fitnesstracker.apiHandlers.sendWorkout
import com.example.fitnesstracker.components.ConfirmDeleteWindow
import com.example.fitnesstracker.components.FloatingButton
import com.example.fitnesstracker.components.InputDialog
import com.example.fitnesstracker.components.WorkoutCard
import com.example.fitnesstracker.db.AppDatabase.Companion.getDatabase
import com.example.fitnesstracker.db.WorkoutEntity
import com.example.fitnesstracker.ui.theme.FitnessTrackerTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitnessTrackerTheme {
                var workouts by remember { mutableStateOf<List<Workout>>(emptyList()) }
                var isLoading by remember { mutableStateOf(true) }
                var addingWindowOpen by remember { mutableStateOf(false) }
                var confirmDeleteWindow by remember { mutableStateOf(false) }
                val scope = rememberCoroutineScope()
                val db = getDatabase(this)
                val activeCard = remember { mutableStateOf<Workout?>(null) }


                val refreshWorkouts: suspend () -> Unit = {
                    isLoading = true
                    try {
                        val allLocalEntities = db.workoutDao().getAll()
                        val unsyncedEntities = allLocalEntities.filter { it.serverId == "" }

                        if (unsyncedEntities.isNotEmpty()) {
                            Log.i("API_SYNC", "Found ${unsyncedEntities.size} unsynced workouts. Uploading...")
                            for (entity in unsyncedEntities) {
                                val workoutToSync = Workout(
                                    _id = null,
                                    workout = entity.workout,
                                    sets = entity.sets,
                                    reps = entity.reps,
                                    date = entity.date,
                                    notes = entity.notes,
                                    __v = null,
                                    workoutNumber = null,
                                    localId = entity.localId

                                )
                                sendWorkout(workoutToSync)
                            }
                            Log.i("API_SYNC", "Finished uploading unsynced workouts.")
                        }

                        val networkRoot = getWorkouts()
                        val networkWorkouts = networkRoot?.workouts ?: emptyList()
                        Log.i("API", "Successfully fetched ${networkWorkouts.size} workouts from network.")

                        val workoutEntities = networkWorkouts.map { workout ->
                            WorkoutEntity(
                                serverId = workout.localId.toString(),
                                workout = workout.workout,
                                sets = workout.sets,
                                reps = workout.reps,
                                date = workout.date,
                                notes = workout.notes
                            )
                        }
                        db.workoutDao().clearAll()
                        db.workoutDao().insertAll(workoutEntities)

                        workouts = networkWorkouts

                    } catch (e: Exception) {
                        Log.e("API", "Sync/Fetch failed, loading from local DB: ${e.message}")
                        val localEntities = db.workoutDao().getAll()
                        var id = 0
                        workouts = localEntities.map { entity ->
                            id++
                            Workout(
                                _id = entity.serverId,
                                workout = entity.workout,
                                sets = entity.sets,
                                reps = entity.reps,
                                date = entity.date,
                                notes = entity.notes,
                                __v = null,
                                workoutNumber = null,
                                localId = id
                            )

                        }
                    } finally {
                        isLoading = false
                    }
                }

                LaunchedEffect(Unit) {
                    refreshWorkouts()
                }

                Scaffold(
                    topBar = { TopAppBar(title = { Text("Fitness Tracker") }) },
                    floatingActionButton = { FloatingButton(onClick = { addingWindowOpen = true }) }
                ) {
                    if (isLoading) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    } else {
                        Column(
                            modifier = Modifier
                                .padding(it)
                                .verticalScroll(rememberScrollState())
                                .padding(top = 16.dp, bottom = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            for (workout in workouts.reversed()) {
                                WorkoutCard(workout, onClick = {
                                    confirmDeleteWindow = true
                                    activeCard.value = workout
                                })
                            }
                        }
                        if (addingWindowOpen) {
                            InputDialog(
                                onDismiss = { 
                                    addingWindowOpen = false;
                                    scope.launch {
                                        refreshWorkouts()
                                    }
                                }
                            )
                        }
                        if (confirmDeleteWindow) {
                            ConfirmDeleteWindow(activeCard.value,
                                onDismiss = {
                                    confirmDeleteWindow = false
                                    scope.launch {
                                        refreshWorkouts()
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
