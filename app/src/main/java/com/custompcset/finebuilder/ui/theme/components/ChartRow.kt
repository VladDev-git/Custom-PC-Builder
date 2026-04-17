package com.custompcset.finebuilder.ui.theme.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.custompcset.finebuilder.data.PcBuildWithComponents

@Composable
fun ChartRow(
    builds: List<PcBuildWithComponents>
) {

    Row(
        modifier = Modifier.fillMaxWidth()
    ) {

        GlassCard (
            modifier = Modifier
                .weight(1f)
                .padding(4.dp)
        ) {
            GpuPieChart(builds)
        }

        GlassCard (
            modifier = Modifier
                .weight(1f)
                .padding(4.dp)
        ) {
            CpuPieChart(builds)
        }
    }
}