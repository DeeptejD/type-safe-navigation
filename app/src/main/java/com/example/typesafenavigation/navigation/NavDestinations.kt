package com.example.typesafenavigation.navigation

import kotlinx.serialization.Serializable

sealed interface NavDestinations {
    @Serializable
    object ScreenA

    @Serializable
    data class ScreenB(
        val name: String,
        val age: Int?
    )
}