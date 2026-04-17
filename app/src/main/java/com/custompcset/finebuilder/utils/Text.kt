package com.custompcset.finebuilder.utils

import com.custompcset.finebuilder.data.entity.ComponentEntity
import com.custompcset.finebuilder.domain.model.ComponentType

fun formatSpecs(component: ComponentEntity): String {

    return when (component.type) {

        ComponentType.CPU -> {
            "${component.spec1 ?: ""} cores / ${component.spec2 ?: ""} GHz"
        }

        ComponentType.GPU -> {
            "${component.spec1 ?: ""} GB VRAM"
        }

        ComponentType.RAM -> {
            "${component.spec1 ?: ""} GB / DDR ${component.spec2 ?: ""} / ${component.spec3 ?: ""} MHz"
        }

        ComponentType.PSU -> {
            "${component.spec1 ?: ""} W"
        }

        ComponentType.STORAGE -> {
            "${component.spec1 ?: ""} GB"
        }

        else -> ""
    }
}

inline fun <reified T : Enum<T>> safeEnumValue(value: String?): T? {
    return try {
        value?.let { enumValueOf<T>(it) }
    } catch (e: Exception) {
        null
    }
}