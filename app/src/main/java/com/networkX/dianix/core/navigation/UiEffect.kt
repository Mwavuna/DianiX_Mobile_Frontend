package com.networkX.dianix.core.navigation

sealed interface UiEffect {

    data class NavigateTo<T : Any>(
        val destination: T
    ) : UiEffect

    data class NavigateAndPopUpTo<T : Any, P : Any>(
        val destination: T,
        val popUpTo: P,
        val inclusive: Boolean = true
    ) : UiEffect

    data class NavigateAndClearBackStack<T : Any>(
        val destination: T
    ) : UiEffect

    data object NavigateBack : UiEffect

    data class Snackbar(
        val message: String,
        val action: String? = null
    ) : UiEffect
}