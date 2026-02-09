package com.example.fitnesstracker.apiHandlers

import android.util.Log
import com.example.fitnesstracker.apiHandlers.dataClasses.Root
import com.example.fitnesstracker.apiHandlers.dataClasses.Workout
import com.squareup.moshi.Moshi
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory


    val moshi: Moshi = Moshi.Builder().build()

    val retrofit = Retrofit.Builder()
        .baseUrl("http://192.168.178.22:3321/fitnessApp/api/")
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    val apiHandler: ApiHandler = retrofit.create(ApiHandler::class.java)

fun getHandler(): ApiHandler {
    return apiHandler
}



suspend fun getWorkout(id : Int): Root? {
    return try{
        val result = apiHandler.getWorkout(id)
        Log.i("Success", "Data: $result")
        result
    } catch(e: Exception) {
        Log.e("Error","Failed: ${e.message}")
        null
    }
}

suspend fun getWorkouts(): Root? {
    return try{
        val result = apiHandler.getWorkouts()
        Log.i("Success", "Data: $result")
        result
    } catch(e: Exception) {
        Log.e("Error","Failed: ${e.message}")
        throw e
    }
}

suspend fun sendWorkout(workout: Workout) {
    try{
        val result = apiHandler.sendWorkout(workout)
        Log.i("Success", "Data: $result")
    } catch(e: Exception) {
        Log.e("Error","Failed: ${e.message}")
        throw Exception(e.message)
    }
}

suspend fun deleteWorkout(id: Long?) {
    try {
        val result = apiHandler.deleteWorkout(id)
        Log.i("DELETE", "Data: $result")
    } catch (e: Exception) {
        Log.e("DELETE", "Failed: ${e.message}")
    }
}


