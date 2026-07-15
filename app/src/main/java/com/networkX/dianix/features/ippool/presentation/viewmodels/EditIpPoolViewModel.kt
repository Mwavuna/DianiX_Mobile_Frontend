package com.networkX.dianix.features.ippool.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.networkX.dianix.core.navigation.UiEffect
import com.networkX.dianix.features.ippool.domain.repository.IpPoolRepository
import com.networkX.dianix.features.ippool.presentation.events.EditIpPoolEvent
import com.networkX.dianix.features.ippool.presentation.states.EditIpPoolUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditIpPoolViewModel @Inject constructor(
    private val repository: IpPoolRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(EditIpPoolUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = MutableSharedFlow<UiEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: EditIpPoolEvent) {
        when (event) {
            is EditIpPoolEvent.Load -> loadPool(event.id)
            is EditIpPoolEvent.NameChanged -> _uiState.update { it.copy(name = event.value) }
            EditIpPoolEvent.Update -> updatePool()
        }
    }

    private fun loadPool(id: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, id = id) }
            runCatching {
                repository.getIpPoolById(id)
            }.onSuccess { pool ->
                if (pool != null) {
                    _uiState.update { it.copy(isLoading = false, name = pool.name) }
                } else {
                    _uiState.update { it.copy(isLoading = false, error = "Pool not found") }
                    _effect.emit(UiEffect.Snackbar("IP Pool not found"))
                }
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
                _effect.emit(UiEffect.Snackbar("Failed to load IP Pool"))
            }
        }
    }

    private fun updatePool() {
        val state = _uiState.value
        if (state.name.isBlank()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            runCatching {
                repository.updateIpPoolName(state.id, state.name)
            }.onSuccess {
                _uiState.update { it.copy(isLoading = false) }
                _effect.emit(UiEffect.Snackbar("IP Pool updated"))
                _effect.emit(UiEffect.NavigateBack)
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
                _effect.emit(UiEffect.Snackbar("Failed to update IP Pool"))
            }
        }
    }
}
