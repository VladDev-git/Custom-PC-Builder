package com.custompcset.finebuilder.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.custompcset.finebuilder.data.entity.ComponentEntity
import com.custompcset.finebuilder.domain.model.ComponentType
import com.custompcset.finebuilder.domain.PcBuildRepository
import kotlinx.coroutines.launch

class CreateBuildViewModel(
    private val repo: PcBuildRepository,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val buildId: Long? = savedStateHandle["buildId"]

    var name by mutableStateOf("")
    private val components = mutableStateListOf<ComponentEntity>()

    fun getComponents() = components

    init {
        if (buildId != null) {
            viewModelScope.launch {
                repo.getBuildFlow(buildId)
                    .collect { build ->
                        if (build != null) {
                            name = build.build.name
                            components.clear()
                            components.addAll(build.components)
                        }
                    }
            }
        }
    }

    fun addComponent(component: ComponentEntity) {
        components.removeAll { it.type == component.type }
        components.add(component)
    }

    fun removeComponent(type: ComponentType) {
        components.removeAll { it.type == type }
    }

    fun getTotalPrice(): Double {
        return components.sumOf { it.price }
    }

    fun save(onDone: () -> Unit) {
        if (name.isBlank() || components.isEmpty()) return

        viewModelScope.launch {
            if (buildId == null) {
                repo.createBuild(name, components.toList())
            } else {
                repo.updateBuild(buildId, name, components.toList())
            }
            onDone()
        }
    }
}