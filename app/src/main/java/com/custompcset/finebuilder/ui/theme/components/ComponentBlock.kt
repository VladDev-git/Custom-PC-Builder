package com.custompcset.finebuilder.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.custompcset.finebuilder.domain.model.ComponentType
import com.custompcset.finebuilder.domain.model.Currency
import com.custompcset.finebuilder.viewmodel.CreateBuildViewModel

@Composable
fun ComponentBlock(
    title: String,
    type: ComponentType,
    currency: Currency,
    viewModel: CreateBuildViewModel
) {

    var expanded by rememberSaveable(type) { mutableStateOf(false) }

    val components = viewModel.getComponents()
    val existing = components.find { it.type == type }
    val buttonText = when {
        expanded -> "Hide"
        existing != null -> "Edit"
        else -> "Add"
    }

    GlassCard (
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {

        Column(Modifier.padding(12.dp)) {

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(title, style = MaterialTheme.typography.titleMedium, color = Color.White)

                Row {
                    TextButton(onClick = { expanded = !expanded }) {
                        Text(buttonText)
                    }

                    if (existing != null) {
                        TextButton(onClick = { viewModel.removeComponent(type) }) {
                            Text("Remove")
                        }
                    }
                }
            }

            if (existing != null) {
                Text("${existing.brand} ${existing.model}", color = Color.White)
                Text("${currency.symbol}${existing.price.toInt()}", color = Color.White)
            }

            if (expanded) {
                ComponentForm(
                    type,
                    onAdd = { viewModel.addComponent(it)},
                    existing = existing,
                )
            }
        }
    }
}