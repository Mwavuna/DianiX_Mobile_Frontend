package com.networkX.dianix.features.auth.registration.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.networkX.dianix.features.auth.registration.data.ValidatorImpl

class RegistrationViewModelFactory(
    private val validator: ValidatorImpl
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RegistrationViewmodel::class.java)) {
            return RegistrationViewmodel(validator) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}