package com.networkX.dianix.features.ippool.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.networkX.dianix.core.navigation.UiEffect
import com.networkX.dianix.features.ippool.domain.model.CreateIpPool
import com.networkX.dianix.features.ippool.domain.repository.IpPoolRepository
import com.networkX.dianix.features.ippool.presentation.events.AddIpPoolEvent
import com.networkX.dianix.features.ippool.presentation.states.AddIpPoolUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddIpPoolViewModel @Inject constructor(
    private val repository: IpPoolRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddIpPoolUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = MutableSharedFlow<UiEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: AddIpPoolEvent) {
        when (event) {
            is AddIpPoolEvent.NameChanged -> _uiState.update { it.copy(name = event.value) }
            is AddIpPoolEvent.NetworkAddressChanged -> _uiState.update { it.copy(networkAddress = event.value) }
            is AddIpPoolEvent.SubnetMaskChanged -> _uiState.update { it.copy(subnetMask = event.value) }
            AddIpPoolEvent.Save -> savePool()
        }
    }

    private fun savePool() {
        val state = _uiState.value
        if (state.name.isBlank() || state.networkAddress.isBlank() || state.subnetMask.isBlank()) {
            viewModelScope.launch {
                _effect.emit(UiEffect.Snackbar("Please fill in all fields"))
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            runCatching {
                repository.createIpPool(
                    CreateIpPool(
                        name = state.name,
                        networkAddress = state.networkAddress,
                        subnetMask = state.subnetMask
                    )
                )
            }.onSuccess {
                _uiState.update { it.copy(isLoading = false) }
                _effect.emit(UiEffect.Snackbar("IP Pool created successfully"))
                _effect.emit(UiEffect.NavigateBack)
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
                _effect.emit(UiEffect.Snackbar("Failed to create IP Pool: ${e.message}"))
            }
        }
    }
}
