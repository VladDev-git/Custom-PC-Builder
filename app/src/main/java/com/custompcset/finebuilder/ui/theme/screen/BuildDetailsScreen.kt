package com.custompcset.finebuilder.ui.theme.screen

import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.custompcset.finebuilder.ui.theme.components.AppBackground
import com.custompcset.finebuilder.ui.theme.components.ComponentDetailsCard
import com.custompcset.finebuilder.ui.theme.components.GlassCard
import com.custompcset.finebuilder.utils.createSavedStateHandle
import com.custompcset.finebuilder.viewmodel.BuildDetailsViewModel
import com.custompcset.finebuilder.viewmodel.SettingsViewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun BuildDetailsScreen(
    buildId: Long,
    onBack: () -> Unit,
    onEdit: (Long) -> Unit,
    viewModel: BuildDetailsViewModel = koinViewModel(
        parameters = { parametersOf(createSavedStateHandle(buildId)) }
    ),
    settingsViewModel: SettingsViewModel = koinViewModel()
) {

    var showDeleteDialog by remember { mutableStateOf(false) }

    val state = viewModel.state.collectAsState().value ?: run {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    val build = state.build
    val components = state.components

    val currency by settingsViewModel.currency.collectAsState()

    AppBackground()

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteBuild {
                            onBack()
                        }
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDeleteDialog = false }
                ) {
                    Text("Cancel")
                }
            },
            title = { Text("Delete build?") },
            text = { Text("This action cannot be undone") }
        )
    }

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
                build.name,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { onEdit(build.id) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Edit Build", color = Color.White)
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = { showDeleteDialog = true },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Red),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Delete Build", color = Color.White)
        }

        Spacer(Modifier.height(16.dp))

        GlassCard (
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text("Total Price", color = Color.White)
                Text(
                    "${currency.symbol}${build.totalPrice.toInt()}",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        components.forEach {
            ComponentDetailsCard(it, currency)
        }

        Spacer(Modifier.height(32.dp))
    }
}