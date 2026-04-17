package com.custompcset.finebuilder.domain.model

import android.content.Context
import androidx.datastore.preferences.core.edit
import com.custompcset.finebuilder.data.PrefKeys
import com.custompcset.finebuilder.data.dataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsRepository(
    private val context: Context
) {

    val currencyFlow: Flow<Currency> =
        context.dataStore.data.map { prefs ->
            val value = prefs[PrefKeys.CURRENCY]
            try {
                value?.let { Currency.valueOf(it) } ?: Currency.USD
            } catch (e: Exception) {
                Currency.USD
            }
        }

    suspend fun setCurrency(currency: Currency) {
        context.dataStore.edit {
            it[PrefKeys.CURRENCY] = currency.name
        }
    }
}