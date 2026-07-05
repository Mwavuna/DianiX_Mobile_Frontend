package com.networkX.dianix.features.auth.registration.domain

interface Validator {
     fun validateEmail(email:String?): List<RegistrationErrorCode>?=emptyList()
    fun validatePassword(password:String?): List<RegistrationErrorCode>?=emptyList()
    fun checkIfPasswordsMatch(password: String?,cPassword:String?):List<RegistrationErrorCode>?=emptyList()
}