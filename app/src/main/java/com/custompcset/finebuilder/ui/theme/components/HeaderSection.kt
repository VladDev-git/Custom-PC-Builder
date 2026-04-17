package com.custompcset.finebuilder.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

@Composable
fun HeaderSection() {

    Column {
        Text(
            "Custom PC Builder",
            color = Color.White,
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            "Build, track and analyze your PC setups",
            color = Color.White,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}