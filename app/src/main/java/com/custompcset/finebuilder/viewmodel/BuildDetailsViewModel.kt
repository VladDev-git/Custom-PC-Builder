package com.custompcset.finebuilder.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.custompcset.finebuilder.domain.PcBuildRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class BuildDetailsViewModel(
    private val repo: PcBuildRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val buildId: Long = savedStateHandle["buildId"] ?: 0

    val state = repo.getBuildFlow(buildId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun deleteBuild(onDone: () -> Unit) {
        val current = state.value ?: return

        viewModelScope.launch {
            repo.deleteBuild(current.build)
            onDone()
        }
    }
}