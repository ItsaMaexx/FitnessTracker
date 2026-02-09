package com.example.fitnesstracker.apiHandlers.dataClasses

import com.example.fitnesstracker.db.WorkoutEntity
import com.squareup.moshi.Json

data class Root(
    val workouts: List<Workout>,
)

data class Workout(
    @Json(name = "_id")
    val _id: String?,
    val workout: String?,
    val sets: Long?,
    val reps: Long?,
    val date: String?,
    @Json(name = "__v")
    val __v: Long?,
    val workoutNumber: Long?,
    val notes: String?,
    val localId: Int = 0
)



