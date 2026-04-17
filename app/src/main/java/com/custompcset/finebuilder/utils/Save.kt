package com.custompcset.finebuilder.utils

import androidx.lifecycle.SavedStateHandle

fun createSavedStateHandle(buildId: Long?): SavedStateHandle {
    return SavedStateHandle(mapOf("buildId" to buildId))
}