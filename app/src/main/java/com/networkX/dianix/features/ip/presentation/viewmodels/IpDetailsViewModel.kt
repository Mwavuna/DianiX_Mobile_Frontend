package com.networkX.dianix.features.ip.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.networkX.dianix.core.navigation.UiEffect
import com.networkX.dianix.features.ip.domain.repository.IpRepository
import com.networkX.dianix.features.ip.presentation.events.IpDetailsEvent
import com.networkX.dianix.features.ip.presentation.states.IpDetailsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class IpDetailsViewModel @Inject constructor(
    private val repository: IpRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(IpDetailsUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = MutableSharedFlow<UiEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: IpDetailsEvent) {
        when (event) {

            is IpDetailsEvent.Load ->
                loadIp(event.id)

            is IpDetailsEvent.Edit -> {
                // TODO: Emit navigation effect
            }

            is IpDetailsEvent.Delete ->
                deleteIp()

            is IpDetailsEvent.Refresh -> {
                _uiState.value.ip?.let {
                    loadIp(it.id)
                }
            }
        }
    }

    private fun loadIp(id: String) {
        viewModelScope.launch {

            _uiState.update {
                it.copy(isLoading = true)
            }

            runCatching {
                repository.getIpById(id)
            }.onSuccess { ip ->

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        ip = ip,
                        error = null
                    )
                }

            }.onFailure { throwable ->
                _effect.emit(
                    UiEffect.Snackbar("Failed to load IP.")
                )
            }
        }
    }

    private fun deleteIp() {

        val id = _uiState.value.ip?.id ?: return
        viewModelScope.launch {

            runCatching {

                repository.deleteIp(id)

            }.onSuccess {

                _effect.emit(
                    UiEffect.Snackbar("IP deleted.")
                )

                _effect.emit(
                    UiEffect.NavigateBack
                )
            }.onFailure { throwable ->
                _effect.emit(
                    UiEffect.Snackbar("Failed to delete IP.")
                )
            }
        }
    }
}