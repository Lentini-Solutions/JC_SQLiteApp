package com.example.jcsqliteapp.fakedata

import com.example.jcsqliteapp.model.Park
import kotlinx.coroutines.delay
import kotlin.random.Random


val parkPreview = Park(1, "Nombre del Parque", false)

val parksPreviews = listOf<Park>(parkPreview,parkPreview,parkPreview,parkPreview,parkPreview)

suspend fun delay(){
    delay(Random.nextLong(500, 2_000))
}

suspend fun simulateDelayLong(){
    delay(Random.nextLong(3_000, 5_000))
}