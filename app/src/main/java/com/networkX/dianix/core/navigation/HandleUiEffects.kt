package com.networkX.dianix.core.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import kotlinx.coroutines.flow.Flow

@Composable
fun HandleUiEffects(
    effects: Flow<UiEffect>,
    navController: NavHostController,
    snackbarHostState: SnackbarHostState
) {

    LaunchedEffect(effects) {

        effects.collect { effect ->

            when (effect) {

                is UiEffect.NavigateTo<*> -> {
                    navController.navigate(effect.destination)
                }

                is UiEffect.NavigateAndClearBackStack<*> -> {
                    navController.navigate(effect.destination) {
                        popUpTo(navController.graph.id) {
                            inclusive = true
                        }
                    }
                }

                UiEffect.NavigateBack -> {
                    navController.popBackStack()
                }

                is UiEffect.Snackbar -> {
                    snackbarHostState.showSnackbar(
                        message = effect.message,
                        actionLabel = effect.action
                    )
                }

                is UiEffect.NavigateAndPopUpTo<*, *> -> {

                    navController.navigate(effect.destination) {
                        popUpTo(effect.popUpTo) {
                            inclusive = effect.inclusive
                        }
                    }
                }
            }
        }
    }
}