package com.custompcset.finebuilder.ui.theme.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.custompcset.finebuilder.ui.theme.components.AppBackground
import com.custompcset.finebuilder.ui.theme.components.BuildCard
import com.custompcset.finebuilder.ui.theme.components.ChartRow
import com.custompcset.finebuilder.ui.theme.components.HeaderSection
import com.custompcset.finebuilder.ui.theme.components.StatsSection
import com.custompcset.finebuilder.viewmodel.HomeViewModel
import com.custompcset.finebuilder.viewmodel.SettingsViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    onCreateClick: () -> Unit,
    onOpenBuild: (Long) -> Unit,
    onSettingsClick: () -> Unit,
    viewModel: HomeViewModel = koinViewModel(),
    settingsViewModel: SettingsViewModel = koinViewModel()
) {

    val builds by viewModel.builds.collectAsState()
    val stats by viewModel.stats.collectAsState()
    val currency by settingsViewModel.currency.collectAsState()

    Box(Modifier.fillMaxSize()) {

        AppBackground()

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            item {
                HeaderSection()
            }

            item {
                Spacer(Modifier.height(16.dp))
                StatsSection(stats, currency)
            }

            item {
                Spacer(Modifier.height(16.dp))
                ChartRow(builds)
            }

            item {
                Spacer(Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Button(
                        onClick = onCreateClick,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Add, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Add Build")
                    }

                    OutlinedButton(
                        onClick = onSettingsClick,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            Icons.Default.Settings,
                            null,
                            tint = Color.White
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Settings", color = Color.White)
                    }
                }
            }

            item {
                Spacer(Modifier.height(16.dp))
                Text(
                    "Your Builds",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White
                )
            }

            items(builds) { item ->
                BuildCard(item, onOpenBuild, currency)
            }

            item {
                Spacer(Modifier.height(80.dp))
            }
        }
    }
}