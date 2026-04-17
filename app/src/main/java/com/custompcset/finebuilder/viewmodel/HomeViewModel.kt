package com.custompcset.finebuilder.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.custompcset.finebuilder.domain.PcBuildRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
    private val repo: PcBuildRepository
) : ViewModel() {

    val builds = repo.getBuildsFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val stats = builds.map { list ->
        val prices = list.map { it.build.totalPrice }

        HomeStats(
            avg = if (prices.isNotEmpty()) prices.average() else 0.0,
            max = prices.maxOrNull() ?: 0.0,
            min = prices.minOrNull() ?: 0.0
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        HomeStats()
    )
}

data class HomeStats(
    val avg: Double = 0.0,
    val max: Double = 0.0,
    val min: Double = 0.0
)