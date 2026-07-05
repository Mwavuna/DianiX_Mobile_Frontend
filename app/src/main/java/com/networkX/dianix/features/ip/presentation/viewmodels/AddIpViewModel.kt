package com.networkX.dianix.features.ip.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.networkX.dianix.core.navigation.UiEffect
import com.networkX.dianix.features.ip.domain.model.CreateIp
import com.networkX.dianix.features.ip.domain.repository.IpRepository
import com.networkX.dianix.features.ip.presentation.events.AddIpEvent
import com.networkX.dianix.features.ip.presentation.states.AddIpUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddIpViewModel @Inject constructor(
    private val repository: IpRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddIpUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = MutableSharedFlow< UiEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: AddIpEvent) {
        when (event) {

            is AddIpEvent.IpAddressChanged ->
                _uiState.update { state ->
                    state.copy(
                        ip = state.ip.copy(ipAddress = event.value)
                    )
                }

            is AddIpEvent.StatusChanged ->
                _uiState.update { state ->
                    state.copy(
                        ip = state.ip.copy(status = event.value)
                    )
                }

            is AddIpEvent.OwnerNameChanged ->
                _uiState.update { state ->
                    state.copy(
                        ip = state.ip.copy(ownerName = event.value)
                    )
                }

            is AddIpEvent.SynNumberChanged ->
                _uiState.update { state ->
                    state.copy(
                        ip = state.ip.copy(synNumber = event.value)
                    )
                }

            is AddIpEvent.NotesChanged ->
                _uiState.update { state ->
                    state.copy(
                        ip = state.ip.copy(notes = event.value)
                    )

                }

            AddIpEvent.Save ->
                save()

            AddIpEvent.Reset ->
                reset()
        }
    }

    private fun save() {


        viewModelScope.launch {

            val state = _uiState.value

            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null
                    )
            }

            runCatching {

                repository.createIp(state.ip)

            }.onSuccess {

                _uiState.update {
                    AddIpUiState()
                }

                _effect.emit(
                    UiEffect.Snackbar("IP created successfully.")
                )

                _effect.emit(
                    UiEffect.NavigateBack
                )

            }.onFailure { throwable ->
                _effect.emit(
                    UiEffect.Snackbar("Failed to create IP.")
                )
            }
        }
    }

    private fun reset() {
        _uiState.value = AddIpUiState()
    }


}