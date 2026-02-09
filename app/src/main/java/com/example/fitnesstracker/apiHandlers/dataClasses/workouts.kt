package com.example.fitnesstracker.apiHandlers.dataClasses

import com.squareup.moshi.Json

data class Root(
    val workouts: List<Workout>,
)


data class Workout(
    @Json(name = "_id")
    val id: String?,
    val workout: String?,
    val sets: Long?,
    val reps: Long?,
    val date: String?,
    @Json(name = "__v")
    val v: Long?,
    val workoutNumber: Long?,
    val notes: String?
)

