package com.example.dessertclicker.iu

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert

class DessertViewModel: ViewModel() {
  private  var _uiState= mutableStateOf(
      UiState(
          desserts= Datasource.dessertList
      )

  )
    val uiState: UiState get() =  _uiState.value

   public fun onDessertClicked(){

       val currentState = _uiState.value

       val newDessertsSold = currentState.dessertsSold + 1

       val newRevenue = currentState.revenue + currentState.desserts[currentState.currentDessertIndex].price

       val dessertToShow = determineDessertToShow(currentState.desserts, newDessertsSold)

       val newCurrentDessertIndex =  currentState.desserts.indexOf(dessertToShow)

       _uiState.value = currentState.copy(
           dessertsSold = newDessertsSold,
           revenue = newRevenue,
           currentDessertIndex = newCurrentDessertIndex
       )
   }


    }
    fun determineDessertToShow(
        desserts: List<Dessert>,
        dessertsSold: Int
    ): Dessert {
        var dessertToShow = desserts.first()
        for (dessert in desserts) {
            if (dessertsSold >= dessert.startProductionAmount) {
                dessertToShow = dessert

            } else {
                // The list of desserts is sorted by startProductionAmount. As you sell more desserts,
                // you'll start producing more expensive desserts as determined by startProductionAmount
                // We know to break as soon as we see a dessert who's "startProductionAmount" is greater
                // than the amount sold.
                break
            }
        }
        return dessertToShow
    }