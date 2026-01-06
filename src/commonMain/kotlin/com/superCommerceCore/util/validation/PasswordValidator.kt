package com.superCommerceCore.util.validation

/**
 * Password validation error types
 */
sealed class PasswordValidationError {
    data object TooShort : PasswordValidationError()
    data object Valid : PasswordValidationError()
}

/**
 * Password validator helper
 *
 * Requirements:
 * - Minimum 8 characters
 */
object PasswordValidator {
    private const val MIN_LENGTH = 8

    /**
     * Validates a password against all requirements
     *
     * @param password The password to validate
     * @return PasswordValidationError indicating the validation result
     */
    fun validate(password: String): PasswordValidationError {
        // Check minimum length
        if (password.length < MIN_LENGTH) {
            return PasswordValidationError.TooShort
        }

        // All validations passed
        return PasswordValidationError.Valid
    }

    /**
     * Quick check if password is valid
     *
     * @param password The password to validate
     * @return true if password meets all requirements, false otherwise
     */
    fun isValid(password: String): Boolean {
        return validate(password) == PasswordValidationError.Valid
    }
}
