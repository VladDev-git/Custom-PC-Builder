package com.custompcset.finebuilder.ui.theme.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.custompcset.finebuilder.domain.model.ComponentType
import com.custompcset.finebuilder.ui.theme.components.AppBackground
import com.custompcset.finebuilder.ui.theme.components.ComponentBlock
import com.custompcset.finebuilder.utils.createSavedStateHandle
import com.custompcset.finebuilder.viewmodel.CreateBuildViewModel
import com.custompcset.finebuilder.viewmodel.SettingsViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun CreateBuildScreen(
    onBack: () -> Unit,
    onSave: () -> Unit,
    buildId: Long? = null,
    viewModel: CreateBuildViewModel = koinViewModel(
        parameters = { parametersOf(createSavedStateHandle(buildId)) }
    ),
    settingsViewModel: SettingsViewModel = koinViewModel()
) {

    val total = viewModel.getTotalPrice()
    val currency by settingsViewModel.currency.collectAsState()

    val whiteFieldColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        cursorColor = Color.White,

        focusedBorderColor = Color.White,
        unfocusedBorderColor = Color.White.copy(alpha = 0.5f),

        focusedLabelColor = Color.White,
        unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
    )

    AppBackground()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {


        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack,
                    null,
                    tint = Color.White
                )
            }

            Text(
                "Create Build",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )
        }

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.name,
            onValueChange = { viewModel.name = it },
            label = { Text("Build name", color = Color.White) },
            textStyle = TextStyle(color = Color.White),
            colors = whiteFieldColors,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        ComponentBlock("Case", ComponentType.CASE, currency, viewModel)
        ComponentBlock("Motherboard", ComponentType.MOTHERBOARD, currency, viewModel)
        ComponentBlock("CPU", ComponentType.CPU, currency, viewModel)
        ComponentBlock("RAM", ComponentType.RAM, currency, viewModel)
        ComponentBlock("GPU", ComponentType.GPU, currency, viewModel)
        ComponentBlock("PSU", ComponentType.PSU, currency, viewModel)
        ComponentBlock("Cooling", ComponentType.COOLING, currency, viewModel)
        ComponentBlock("Storage", ComponentType.STORAGE, currency, viewModel)

        Spacer(Modifier.height(16.dp))

        Text(
            "Total: ${currency.symbol}${total.toInt()}",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { viewModel.save(onSave) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Build")
        }

        Spacer(Modifier.height(32.dp))
    }
}