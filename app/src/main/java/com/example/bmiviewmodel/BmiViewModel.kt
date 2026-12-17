package com.example.bmiviewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel: ViewModel() {
    var heightInput by mutableStateOf("")
        private set
    var weightInput by mutableStateOf("")
        private set
    var bmi by mutableStateOf(0.0)
        private set

    fun updateHeight(value: String) {
        heightInput = value
        calculateBmi()
    }

    fun updateWeight(value: String) {
        weightInput = value
        calculateBmi()
    }

    fun calculateBmi() {
        val h = heightInput.toDoubleOrNull()
        val w = weightInput.toDoubleOrNull()

        if (h != null && w != null && h > 0) {
            val heightInMeters = h / 100
            bmi = w / (heightInMeters * heightInMeters)
        } else {
            bmi = 0.0
        }
    }
}
