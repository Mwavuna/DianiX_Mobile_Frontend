package com.networkX.dianix.features.auth.registration.data

import android.util.Patterns
import com.networkX.dianix.features.auth.registration.domain.RegistrationErrorCode
import com.networkX.dianix.features.auth.registration.domain.Validator

class ValidatorImpl : Validator {



    override  fun validateEmail(email: String?): List<RegistrationErrorCode> ?{
        val errors = mutableListOf<RegistrationErrorCode>()

           if(email.isNullOrEmpty()) {
               errors.add(RegistrationErrorCode.EMAIL_ADDRESS_IS_NULL)

           }else if(!Patterns.EMAIL_ADDRESS.matcher(email).matches())
               errors.add( RegistrationErrorCode.EMAIL_ADDRESS_IS_INVALID)

        return if(!errors.isEmpty()){
            errors
        }else{
            emptyList()
        }
    }



    private val LOWERCASE_REGEX=Regex("(?=.*[a-z])")
    private val UPPERCASE_REGEX=Regex("(?=.*[A-Z])")
    private val DIGIT_REGEX=Regex("(?=.*\\d)")
    private val CHARACTER_REGEX=Regex("(?=.*[^A-Za-z\\d])")
    override  fun validatePassword(password: String?): List<RegistrationErrorCode>?{
        val errors = mutableListOf<RegistrationErrorCode>()

           if(password.isNullOrEmpty()) {
               errors.add(RegistrationErrorCode.PASSWORD_IS_NULL)
               return errors
           }
           else {
               if (password.length < 8)
                   errors.add(RegistrationErrorCode.PASSWORD_IS_SHORT)
               if(!LOWERCASE_REGEX.containsMatchIn(password))
                   errors.add(RegistrationErrorCode.PASSWORD_REQUIRES_LOWERCASE)
               if(!UPPERCASE_REGEX.containsMatchIn(password))
                   errors.add(RegistrationErrorCode.PASSWORD_REQUIRES_UPPERCASE)
               if(!DIGIT_REGEX.containsMatchIn(password))
                   errors.add(RegistrationErrorCode.PASSWORD_REQUIRES_DIGIT)
               if(!CHARACTER_REGEX.containsMatchIn(password))
                   errors.add(RegistrationErrorCode.PASSWORD_REQUIRES_CHARACTER)


           }

        return if(!errors.isEmpty()){
            errors
        }else{
            emptyList()
        }
    }

    override fun checkIfPasswordsMatch(
        password: String?,
        cPassword: String?
    ): List<RegistrationErrorCode>?{
        val errors = mutableListOf<RegistrationErrorCode>()

        if ((password?.trim() != cPassword?.trim())){
            errors.add(RegistrationErrorCode.PASSWORDS_DO_NOT_MATCH)
       }

        return if(!errors.isEmpty()){
            errors
        }else{
            emptyList()
        }
    }
}