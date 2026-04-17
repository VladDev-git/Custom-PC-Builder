package com.custompcset.finebuilder.ui.theme.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.custompcset.finebuilder.data.entity.ComponentEntity
import com.custompcset.finebuilder.domain.model.Currency
import com.custompcset.finebuilder.utils.formatSpecs

@Composable
fun ComponentDetailsCard(
    component: ComponentEntity,
    currency: Currency,
) {

    val context = LocalContext.current
    val specs = formatSpecs(component)

    GlassCard (
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Column(Modifier.padding(16.dp)) {

            Text(
                component.type.name,
                style = MaterialTheme.typography.titleMedium,
                color = Color.White
            )

            Spacer(Modifier.height(4.dp))

            Text("${component.brand} ${component.model}", color = Color.White)

            if (specs.isNotBlank()) {
                Text(specs, color = Color.White)
            }

            Spacer(Modifier.height(4.dp))

            Text(
                "${currency.symbol}${component.price.toInt()}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )

            component.link?.takeIf { it.isNotBlank() }?.let { url ->

                Spacer(Modifier.height(8.dp))

                TextButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                        context.startActivity(intent)
                    }
                ) {
                    Text("Open in store")
                }
            }
        }
    }
}