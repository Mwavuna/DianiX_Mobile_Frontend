package com.networkX.dianix.features.ip.presentation.viewmodels

import android.R
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.networkX.dianix.core.navigation.UiEffect
import com.networkX.dianix.features.ip.domain.model.IpStatus
import com.networkX.dianix.features.ip.domain.repository.IpRepository
import com.networkX.dianix.features.ip.navigation.AddIp
import com.networkX.dianix.features.ip.presentation.events.IpListEvent
import com.networkX.dianix.features.ip.presentation.states.IpListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import retrofit2.http.Query
import javax.inject.Inject

@HiltViewModel
class IpListViewModel @Inject constructor(
    private val repository: IpRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(IpListUiState())
    val uiState = _uiState.asStateFlow()

    private val _effect = MutableSharedFlow<UiEffect>()
    val effect = _effect.asSharedFlow()

    init {
        loadIps();
        Log.d("ips", "init: ")
    }

    fun onEvent(event: IpListEvent) {
        when (event) {
            is IpListEvent.Delete -> delete(event.id)
            is IpListEvent.Edit -> edit(event.id)
            is IpListEvent.FilterByStatus -> filter(event.status)
            IpListEvent.Load -> loadIps()
            IpListEvent.Refresh -> loadIps()
            is IpListEvent.Search -> search(event.query)
            IpListEvent.AddClicked -> viewModelScope.launch { _effect.emit(UiEffect.NavigateTo(AddIp)) }
        }
    }

    fun loadIps() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }

            runCatching {
                repository.getAllIps()
            }.onSuccess { ips ->
                Log.d("ipss", "loadIps: $ips")
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        ips = ips,
                        error = null
                    )
                }
            }
                .onFailure { throwable ->
                    Log.d("ipss", "load Error: $throwable")

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            error = throwable.message ?: "An unexpected error occurred."
                        )
                    }

                }
        }
    }

    fun edit(id: String) {}


    fun delete(id: String) {
        viewModelScope.launch {

            runCatching {

                repository.deleteIp(id)

            }.onSuccess {

                loadIps()

            }.onFailure { throwable ->

                _uiState.update {
                    it.copy(error = throwable.message)
                }
            }
        }
    }

    fun search(query: String) {
        viewModelScope.launch {

            _uiState.update {
                it.copy(isLoading = true, searchQuery = query)
            }

            runCatching {
                if (query.isBlank()) {
                    repository.getAllIps()
                } else {
                    repository.searchIps(query)
                }
            }.onSuccess { ips ->

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        ips = ips,
                        error = null
                    )
                }

            }.onFailure { throwable ->

                _effect.emit(
                    UiEffect.Snackbar("Failed to search IP.")
                )
            }
        }
    }

    fun filter(status: IpStatus?) {
        viewModelScope.launch {

            _uiState.update {
                it.copy(isLoading = true, selectedStatus = status)
            }

            runCatching {

                if (status == null) {
                    repository.getAllIps()
                } else {
                    repository.getIpsByStatus(status)
                }

            }.onSuccess { ips ->

                _uiState.update {
                    it.copy(
                        isLoading = false,
                        ips = ips,
                        error = null
                    )
                }

            }.onFailure { throwable ->

                _effect.emit(
                    UiEffect.Snackbar("Failed to create IP.")
                )
            }
        }
    }


}