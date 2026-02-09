package com.example.fitnesstracker.apiHandlers

import com.example.fitnesstracker.apiHandlers.dataClasses.Root
import com.example.fitnesstracker.apiHandlers.dataClasses.Workout
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiHandler {

        @GET("workouts/{id}")
        suspend fun getWorkout(
            @Path("id") id: Int): Root

        @GET("workouts")
        suspend fun getWorkouts(): Root

        @POST("workouts")
        suspend fun sendWorkout(@Body workout: Workout): Workout

        @DELETE("workouts/{id}")
        suspend fun deleteWorkout(@Path("id") id: Long?)

}
