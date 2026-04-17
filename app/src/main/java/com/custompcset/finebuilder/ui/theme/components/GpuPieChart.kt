package com.custompcset.finebuilder.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.custompcset.finebuilder.data.PcBuildWithComponents
import com.custompcset.finebuilder.domain.model.ComponentType
import ir.ehsannarmani.compose_charts.PieChart
import ir.ehsannarmani.compose_charts.models.LabelHelperProperties
import ir.ehsannarmani.compose_charts.models.Pie

@Composable
fun GpuPieChart(
    builds: List<PcBuildWithComponents>
) {

    val gpuComponents = builds.flatMap { it.components }
        .filter { it.type == ComponentType.GPU }

    val grouped = gpuComponents.groupBy {
        when {
            it.brand.contains("nvidia", true) -> "NVIDIA"
            it.brand.contains("amd", true) -> "AMD"
            else -> "Other"
        }
    }

    if (grouped.isEmpty()) {
        EmptyMiniChart("GPU Trend")
        return
    }

    val total = grouped.values.sumOf { it.size }

    val slices = grouped.map { (type, list) ->
        Pie(
            label = type,
            data = list.size.toDouble(),
            color = when (type) {
                "NVIDIA" -> Color(0xFF76B900)
                "AMD" -> Color(0xFFED1C24)
                else -> Color.Gray
            }
        )
    }

    Column(
        modifier = Modifier
            .padding(7.dp)
    ) {

        Text(
            "GPU Trend",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = Color.White
        )

        Spacer(Modifier.height(12.dp))

        PieChart(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp),
            data = slices,
            labelHelperProperties = LabelHelperProperties(
                textStyle = TextStyle(
                    color = Color.White,
                    fontSize = 12.sp
                )
            )
        )

        Spacer(Modifier.height(8.dp))

        grouped.forEach { (type, list) ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(type, color = Color.White)
                Text("${(list.size * 100) / total}%", color = Color.White)
            }
        }
    }
}