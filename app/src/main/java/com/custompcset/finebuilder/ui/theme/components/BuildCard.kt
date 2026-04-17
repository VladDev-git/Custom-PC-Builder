package com.custompcset.finebuilder.ui.theme.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.custompcset.finebuilder.R
import com.custompcset.finebuilder.data.PcBuildWithComponents
import com.custompcset.finebuilder.domain.model.Currency

@Composable
fun BuildCard(
    item: PcBuildWithComponents,
    onOpen: (Long) -> Unit,
    currency: Currency
) {

    GlassCard (
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .clickable { onOpen(item.build.id) }
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(Modifier.padding(12.dp)) {

                Text(
                    item.build.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    "Total: ${currency.symbol}${item.build.totalPrice.toInt()}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    "Components: ${item.components.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White
                )
            }

            Spacer(Modifier.width(4.dp))

            Image(
                painter = painterResource(id = R.drawable.pc_icon),
                contentDescription = "",
                //tint = Color.White,
                modifier = Modifier.size(70.dp)
            )
        }
    }
}