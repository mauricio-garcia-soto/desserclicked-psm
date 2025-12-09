package com.example.dessertclicker.iu

import com.example.dessertclicker.model.Dessert

data class UiState(
val dessertsSold: Int =0,
val currentDessertIndex: Int=0,
    val revenue :Int=0,
    val desserts: List<Dessert> = emptyList()
)