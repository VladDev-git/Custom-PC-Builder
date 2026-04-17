package com.custompcset.finebuilder.ui.theme.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Route {

    @Serializable
    data object Splash : Route

    @Serializable
    data object Home : Route

    @Serializable
    data object CreateBuild : Route

    @Serializable
    data class BuildDetails(val buildId: Long) : Route

    @Serializable
    data class EditBuild(val buildId: Long) : Route

    @Serializable
    data object Settings : Route
}