package com.example.fitnesstracker.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workouts")
data class WorkoutEntity(
    @PrimaryKey(autoGenerate = true)
    val localId: Int = 0,
    val serverId: String?,
    val workout: String?,
    val sets: Long?,
    val reps: Long?,
    val date: String?,
    val notes: String?
)
