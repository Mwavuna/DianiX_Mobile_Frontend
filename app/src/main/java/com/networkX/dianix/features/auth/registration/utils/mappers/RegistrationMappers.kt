package com.networkX.dianix.features.auth.registration.utils.mappers

import com.networkX.dianix.features.auth.registration.domain.RegistrationErrorCode

fun RegistrationErrorCode.toMessage(): String {
    return when (this) {
        RegistrationErrorCode.PASSWORDS_DO_NOT_MATCH -> "Passwords do not match!"
        RegistrationErrorCode.EMAIL_ADDRESS_IS_NULL -> "Email address is required!"
        RegistrationErrorCode.EMAIL_ADDRESS_IS_INVALID -> "Email address is invalid!"
        RegistrationErrorCode.PASSWORD_IS_NULL -> "Password must not be null!"
        RegistrationErrorCode.PASSWORD_REQUIRES_DIGIT -> "Password must contain a digit!"
        RegistrationErrorCode.PASSWORD_REQUIRES_LOWERCASE -> "Password must have lowercase letter!"
        RegistrationErrorCode.PASSWORD_REQUIRES_UPPERCASE -> "Password must have uppercase letter!"
        RegistrationErrorCode.PASSWORD_REQUIRES_CHARACTER -> "Password must have a special character!"
        RegistrationErrorCode.PASSWORD_IS_SHORT -> "Password must be at-least 8 characters!"
    }
}
