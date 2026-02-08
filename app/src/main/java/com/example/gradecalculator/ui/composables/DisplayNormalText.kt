package com.example.gradecalculator.ui.composables

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun DisplayNormalText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge
    )
}