package com.custompcset.finebuilder.ui.theme.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.custompcset.finebuilder.domain.model.Currency
import com.custompcset.finebuilder.viewmodel.HomeStats

@Composable
fun StatsSection(
    stats: HomeStats,
    currency: Currency,
) {

    Row(
        Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        StatCard("Avg", stats.avg, currency)
        StatCard("Max", stats.max, currency)
        StatCard("Min", stats.min, currency)
    }
}

@Composable
fun StatCard(title: String, value: Double, currency: Currency) {
    GlassCard (
        modifier = Modifier
            .padding(4.dp)
    ) {
        Column(
            Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(title, color = Color.White)
            Text("${currency.symbol}${value.toInt()}", color = Color.White)
        }
    }
}