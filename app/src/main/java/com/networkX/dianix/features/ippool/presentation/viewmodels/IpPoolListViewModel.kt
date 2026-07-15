package com.networkX.dianix.features.ippool.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.networkX.dianix.core.navigation.UiEffect
import com.networkX.dianix.features.ippool.domain.repository.IpPoolRepository
import com.networkX.dianix.features.ippool.presentation.events.IpPoolListEvent
import com.networkX.dianix.features.ippool.presentation.states.IpPoolListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class IpPoolListViewModel @Inject constructor(
    private val repository: IpPoolRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(IpPoolListUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = MutableSharedFlow<UiEffect>()
    val effect = _effect.asSharedFlow()

    init {
        loadPools()
    }

    fun onEvent(event: IpPoolListEvent) {
        when (event) {
            IpPoolListEvent.Load -> loadPools()
            IpPoolListEvent.Refresh -> loadPools()
            is IpPoolListEvent.Delete -> deletePool(event.id)
            is IpPoolListEvent.Archive -> archivePool(event.id)
            IpPoolListEvent.AddClicked -> {
                // Navigate to Add Ip Pool (to be implemented)
            }
            is IpPoolListEvent.Clicked -> {
                // Navigate to Details or Edit (to be implemented)
            }
        }
    }

    private fun loadPools() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            runCatching {
                repository.getAllIpPools()
            }.onSuccess { pools ->
                _uiState.update { it.copy(isLoading = false, pools = pools, error = null) }
            }.onFailure { e ->
                _uiState.update { it.copy(isLoading = false, error = e.message) }
                _effect.emit(UiEffect.Snackbar("Failed to load IP pools"))
            }
        }
    }

    private fun deletePool(id: String) {
        viewModelScope.launch {
            runCatching {
                repository.deleteIpPool(id)
            }.onSuccess {
                loadPools()
                _effect.emit(UiEffect.Snackbar("IP Pool deleted"))
            }.onFailure {
                _effect.emit(UiEffect.Snackbar("Failed to delete IP Pool"))
            }
        }
    }

    private fun archivePool(id: String) {
        viewModelScope.launch {
            runCatching {
                repository.archiveIpPool(id)
            }.onSuccess {
                loadPools()
                _effect.emit(UiEffect.Snackbar("IP Pool archived"))
            }.onFailure {
                _effect.emit(UiEffect.Snackbar("Failed to archive IP Pool"))
            }
        }
    }
}
