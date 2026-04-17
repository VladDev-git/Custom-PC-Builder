package com.custompcset.finebuilder.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.custompcset.finebuilder.domain.model.Currency
import com.custompcset.finebuilder.domain.model.SettingsRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(
    private val repo: SettingsRepository
) : ViewModel() {

    val currency = repo.currencyFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), Currency.USD)

    fun setCurrency(currency: Currency) {
        viewModelScope.launch {
            repo.setCurrency(currency)
        }
    }
}