package com.networkX.dianix.features.auth.registration.presentation.viewmodels

import androidx.lifecycle.ViewModel
import com.networkX.dianix.features.auth.registration.data.ValidatorImpl
import com.networkX.dianix.core.utils.states.FieldStates
import com.networkX.dianix.features.auth.registration.utils.states.RegisterFormStates
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class RegistrationViewmodel(
    val validator: ValidatorImpl
): ViewModel() {

    private val _state= MutableStateFlow(RegisterFormStates())
    val state=_state.asStateFlow()


    fun onEmailChange(input:String){
        val errors=validator.validateEmail(input)

        _state.value=_state.value.copy(
            email = FieldStates(
                value = input,
                errorCodes=errors,
                isValid = errors==null
            )
        )

    }


    fun onPasswordChange(input:String){
        val errors=validator.validatePassword(input)

        _state.value=_state.value.copy(
            password = FieldStates(
                value = input,
                errorCodes=errors,
                isValid = errors==null
            )
        )

    }


    fun onConfirmPasswordChange(input: String){
        val errors=validator.checkIfPasswordsMatch(_state.value.password.value,input)

        _state.value=_state.value.copy(
            confirmPassword = FieldStates(
                value = input,
                errorCodes=errors,
                isValid = errors==null
            )
        )

    }
}
