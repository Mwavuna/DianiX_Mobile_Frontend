package com.networkX.dianix.features.ip.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.networkX.dianix.core.navigation.UiEffect
import com.networkX.dianix.features.ip.domain.model.UpdateIp
import com.networkX.dianix.features.ip.domain.repository.IpRepository
import com.networkX.dianix.features.ip.presentation.events.EditIpEvent
import com.networkX.dianix.features.ip.presentation.states.EditIpUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditIpViewModel @Inject constructor(
    private val repository: IpRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditIpUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = MutableSharedFlow<UiEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: EditIpEvent) {
        when (event) {

            is EditIpEvent.Load ->
                load(event.id)

            is EditIpEvent.IpAddressChanged ->
                _uiState.update { state ->
                    state.copy(
                        ip = state.ip?.copy(
                            ipAddress = event.value
                        )
                    )
                }

            is EditIpEvent.StatusChanged ->
                _uiState.update { state ->
                    state.copy(
                        ip = state.ip?.copy(
                            status = event.value
                        )
                    )
                }

            is EditIpEvent.OwnerNameChanged ->
                _uiState.update { state ->
                    state.copy(
                        ip = state.ip?.copy(
                            ownerName = event.value
                        )
                    )
                }

            is EditIpEvent.SynNumberChanged ->
                _uiState.update { state ->
                    state.copy(
                        ip = state.ip?.copy(
                            synNumber = event.value
                        )
                    )
                }

            is EditIpEvent.NotesChanged ->
                _uiState.update { state ->
                    state.copy(
                        ip = state.ip?.copy(
                            notes = event.value
                        )
                    )
                }

            EditIpEvent.Update ->
                update()

        }
    }

    private fun load(id: String) {

        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }

            runCatching {

                repository.getIpById(id)

            }.onSuccess {
                _effect.emit(
                    UiEffect.Snackbar("IP updated.")
                )

                _effect.emit(
                    UiEffect.NavigateBack
                )


            }.onFailure { throwable ->

                _effect.emit(
                    UiEffect.Snackbar("Failed to load IP.")
                )
            }
        }
    }

    private fun update() {

        val state = _uiState.value
        val id = state.id
        val ip = state.ip ?: return

        viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }

            runCatching {

                repository.updateIp(id, ip)

            }.onSuccess {

                _uiState.update {
                    it.copy(isLoading = false)
                }

                _effect.emit(
                    UiEffect.Snackbar("IP created successfully.")
                )

                _effect.emit(
                    UiEffect.NavigateBack
                )
            }.onFailure { throwable ->

                _effect.emit(
                    UiEffect.Snackbar("Failed to update IP.")
                )
            }
        }
    }
}
