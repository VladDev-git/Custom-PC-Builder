package com.custompcset.finebuilder.ui.theme.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.custompcset.finebuilder.data.entity.ComponentEntity
import com.custompcset.finebuilder.domain.model.ComponentType
import com.custompcset.finebuilder.domain.model.CpuBrand
import com.custompcset.finebuilder.domain.model.GpuBrand
import com.custompcset.finebuilder.domain.model.RamType
import com.custompcset.finebuilder.utils.safeEnumValue

@Composable
fun ComponentForm(
    type: ComponentType,
    onAdd: (ComponentEntity) -> Unit,
    existing: ComponentEntity? = null
) {

    val whiteFieldColors = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        cursorColor = Color.White,

        focusedBorderColor = Color.White,
        unfocusedBorderColor = Color.White.copy(alpha = 0.5f),

        focusedLabelColor = Color.White,
        unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
    )

    var brand by remember { mutableStateOf(existing?.brand ?: "") }
    var model by remember { mutableStateOf(existing?.model ?: "") }
    var price by remember { mutableStateOf(existing?.price?.toInt()?.toString() ?: "") }
    var link by remember { mutableStateOf(existing?.link ?: "") }

    var spec1 by remember { mutableStateOf(existing?.spec1 ?: "") }
    var spec2 by remember { mutableStateOf(existing?.spec2 ?: "") }
    var spec3 by remember { mutableStateOf(existing?.spec3 ?: "") }

    var cpuBrand by remember {
        mutableStateOf(safeEnumValue<CpuBrand>(existing?.brand))
    }

    var gpuBrand by remember {
        mutableStateOf(safeEnumValue<GpuBrand>(existing?.brand))
    }

    var ramType by remember {
        mutableStateOf(safeEnumValue<RamType>(existing?.spec2))
    }

    Column {

        when (type) {

            ComponentType.CPU -> {
                DropdownSelector(
                    "CPU Brand",
                    CpuBrand.values().map { it.name },
                    cpuBrand?.name
                ) {
                    cpuBrand = CpuBrand.valueOf(it)
                    brand = it
                }
            }

            ComponentType.GPU -> {
                DropdownSelector(
                    "GPU Brand",
                    GpuBrand.values().map { it.name },
                    gpuBrand?.name,
                ) {
                    gpuBrand = GpuBrand.valueOf(it)
                    brand = it
                }
            }

            else -> {
                OutlinedTextField(
                    value = brand,
                    onValueChange = { brand = it },
                    label = { Text("Brand", color = Color.White) },
                    textStyle = TextStyle(color = Color.White),
                    colors = whiteFieldColors,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        OutlinedTextField(
            value = model,
            onValueChange = { model = it },
            label = { Text("Model", color = Color.White) },
            textStyle = TextStyle(color = Color.White),
            colors = whiteFieldColors,
            modifier = Modifier.fillMaxWidth()
        )

        when (type) {

            ComponentType.CPU -> {
                OutlinedTextField(
                    value = spec1,
                    onValueChange = { spec1 = it.filter { c -> c.isDigit() } },
                    label = { Text("Cores", color = Color.White) },
                    textStyle = TextStyle(color = Color.White),
                    colors = whiteFieldColors
                )
                OutlinedTextField(
                    value = spec2,
                    onValueChange = { spec2 = it },
                    label = { Text("Frequency GHz", color = Color.White) },
                    textStyle = TextStyle(color = Color.White),
                    colors = whiteFieldColors
                )
            }

            ComponentType.GPU -> {
                OutlinedTextField(
                    value = spec1,
                    onValueChange = { spec1 = it.filter { c -> c.isDigit() } },
                    label = { Text("VRAM (GB)", color = Color.White) },
                    textStyle = TextStyle(color = Color.White),
                    colors = whiteFieldColors
                )
            }

            ComponentType.RAM -> {

                OutlinedTextField(
                    value = spec1,
                    onValueChange = { spec1 = it.filter { c -> c.isDigit() } },
                    label = { Text("Size (GB)", color = Color.White) },
                    textStyle = TextStyle(color = Color.White),
                    colors = whiteFieldColors
                )

                DropdownSelector(
                    title = "DDR Type",
                    options = RamType.values().map { it.name },
                    selected = ramType?.name,
                    onSelect = {
                        ramType = RamType.valueOf(it)
                        spec2 = it
                    }
                )

                OutlinedTextField(
                    value = spec3,
                    onValueChange = { spec3 = it.filter { c -> c.isDigit() } },
                    label = { Text("MHz", color = Color.White) },
                    textStyle = TextStyle(color = Color.White),
                    colors = whiteFieldColors
                )
            }

            ComponentType.PSU -> {
                OutlinedTextField(
                    value = spec1,
                    onValueChange = { spec1 = it.filter { c -> c.isDigit() } },
                    label = { Text("Power (W)", color = Color.White) },
                    textStyle = TextStyle(color = Color.White),
                    colors = whiteFieldColors
                )
            }

            ComponentType.STORAGE -> {
                OutlinedTextField(
                    value = spec1,
                    onValueChange = { spec1 = it.filter { c -> c.isDigit() } },
                    label = { Text("Size (GB)", color = Color.White) },
                    textStyle = TextStyle(color = Color.White),
                    colors = whiteFieldColors
                )
            }

            else -> {}
        }

        OutlinedTextField(
            value = price,
            onValueChange = { price = it.filter { c -> c.isDigit() } },
            label = { Text("Price", color = Color.White) },
            textStyle = TextStyle(color = Color.White),
            colors = whiteFieldColors,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = link,
            onValueChange = { link = it },
            label = { Text("Link (optional)", color = Color.White) },
            textStyle = TextStyle(color = Color.White),
            colors = whiteFieldColors,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        Button(
            onClick = {
                val finalBrand = when (type) {
                    ComponentType.CPU -> cpuBrand?.name
                    ComponentType.GPU -> gpuBrand?.name
                    else -> brand
                }

                if (
                    finalBrand.isNullOrBlank() ||
                    model.isBlank() ||
                    price.isBlank() ||
                    (type == ComponentType.RAM && ramType == null)
                ) return@Button

                onAdd(
                    ComponentEntity(
                        buildId = 0,
                        type = type,
                        brand = finalBrand,
                        model = model,
                        price = price.toDouble(),
                        link = link,
                        spec1 = spec1,
                        spec2 = spec2,
                        spec3 = spec3
                    )
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Component", color = Color.White)
        }
    }
}