package com.example.bmiviewmodel.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bmiviewmodel.BmiViewModel

@Composable
fun Bmi(modifier: Modifier = Modifier) {
    val viewModel: BmiViewModel = viewModel()

    Column (
        modifier = modifier.padding(all = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Bmi calculator",
            style=MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = viewModel.heightInput,
            onValueChange = {viewModel.updateHeight(it) },
            label={Text("Height in cm")},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType =
                    KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = viewModel.weightInput,
            onValueChange = { viewModel.updateWeight(it) },
            label={Text("Weight in kg")},
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType =
                    KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Text(text = "Your bmi is %.1f".format(viewModel.bmi))
    }
}