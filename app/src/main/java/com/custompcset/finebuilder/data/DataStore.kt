package com.custompcset.finebuilder.data

import android.content.Context
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore by preferencesDataStore(name = "settings")

object PrefKeys {
    val CURRENCY = stringPreferencesKey("currency")
}