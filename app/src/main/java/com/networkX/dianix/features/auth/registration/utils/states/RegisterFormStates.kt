package com.networkX.dianix.features.auth.registration.utils.states

import com.networkX.dianix.core.utils.states.FieldStates

data class RegisterFormStates(
    val email: FieldStates = FieldStates(),
    val password: FieldStates = FieldStates(),
    val confirmPassword: FieldStates = FieldStates(),
)