package com.example.numbersdrawer

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlin.random.Random

class DrawViewModel: ViewModel() {
    private val _uiState = MutableStateFlow<UiState>(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    fun setDrawAmountNumber(drawAmountNumber: Int){
        _uiState.value = _uiState.value.copy(drawNumber = drawAmountNumber)
    }

    fun setInitialLimit(initialLimit: Int){
        _uiState.value = _uiState.value.copy(initialLimit = initialLimit)
    }

    fun setFinalLimit(finalLimit: Int){
        _uiState.value = _uiState.value.copy(finalLimit = finalLimit)
    }

    fun setShouldRepeatNumber(shouldRepeatNumber: Boolean){
        _uiState.value = _uiState.value.copy(shouldRepeatNumbers = shouldRepeatNumber)
    }

    fun setDrawNumbersList(){
        val drewNumbersMutableList = mutableListOf<Int>()
        repeat(_uiState.value.drawNumber){
            var numberDrew = Random.nextInt(_uiState.value.initialLimit, _uiState.value.finalLimit + 1)
            if(!_uiState.value.shouldRepeatNumbers){
                while(drewNumbersMutableList.contains(numberDrew)){
                    numberDrew = (Random.nextInt(_uiState.value.initialLimit, _uiState.value.finalLimit + 1))
                }
            }
            drewNumbersMutableList.add(numberDrew)
        }
        _uiState.value = _uiState.value.copy(currentDrawNumber = _uiState.value.currentDrawNumber + 1, drawNumbersList = drewNumbersMutableList.toList())
    }

}

data class UiState(
    val drawNumber: Int = 1,
    val initialLimit: Int = 0,
    val finalLimit: Int = 1,
    val shouldRepeatNumbers: Boolean = false,
    val drawNumbersList: List<Int> = emptyList(),
    val currentDrawNumber: Int = 0
)