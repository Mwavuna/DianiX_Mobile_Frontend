package com.networkX.dianix.features.ippool.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.networkX.dianix.core.navigation.UiEffect
import com.networkX.dianix.features.ippool.domain.repository.IpPoolRepository
import com.networkX.dianix.features.ippool.presentation.events.IpPoolDetailsEvent
import com.networkX.dianix.features.ippool.presentation.states.IpPoolDetailsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class IpPoolDetailsViewModel @Inject constructor(
    private val repository: IpPoolRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(IpPoolDetailsUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = MutableSharedFlow<UiEffect>()
    val effect = _effect.asSharedFlow()

    private var currentId: String? = null

    fun onEvent(event: IpPoolDetailsEvent) {
        when (event) {
            is IpPoolDetailsEvent.Load -> {
                currentId = event.id
                loadPool(event.id)
            }
            IpPoolDetailsEvent.Refresh -> {
                currentId?.let { loadPool(it) }
            }
        }
    }

    private fun loadPool(id: String) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            runCatching {
                repository.getIpPoolById(id)
            }.onSuccess { pool ->
                if (pool != null) {
                    _uiState.update { it.copy(isLoading = false, pool = pool, error = null) }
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
}
