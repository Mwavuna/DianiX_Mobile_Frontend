package com.networkX.dianix.core.utils.states

import com.networkX.dianix.features.auth.registration.domain.RegistrationErrorCode

data class FieldStates(
    val value:String="",
    val errorCodes: List<RegistrationErrorCode>? = emptyList(),
    val isValid: Boolean=false,
    val hasBeenTouched:Boolean=false
)