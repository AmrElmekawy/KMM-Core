package com.superCommerceCore.util.socialLogin

/**
 * Apple Login Service
 * Provides cross-platform Apple authentication (iOS only)
 */
expect class AppleLoginService {
    /**
     * Initiates Apple login flow
     * @return AppleLoginResult containing identity token and user info
     * @throws AppleLoginException if login fails or is cancelled
     */
    suspend fun login(): AppleLoginResult

    /**
     * Logs out the current Apple user
     */
    fun logout()
}

/**
 * Result of successful Apple login
 */
data class AppleLoginResult(
    val identityToken: String,      // JWT token from Apple
    val authorizationCode: String,  // Authorization code
    val userId: String,              // Unique user identifier
    val email: String?,              // User email (optional, user can hide)
    val fullName: String?,           // User full name (optional)
    val firstName: String?,          // User first name
    val lastName: String?            // User last name
)

/**
 * Apple login exceptions
 */
sealed class AppleLoginException : Exception() {
    /**
     * User cancelled the login flow
     */
    object Cancelled : AppleLoginException() {
        override val message: String = "Apple login was cancelled by user"
    }

    /**
     * Login failed with an error
     */
    data class Failed(override val message: String) : AppleLoginException()
    
    /**
     * Apple login not available (Android or unsupported iOS version)
     */
    object NotAvailable : AppleLoginException() {
        override val message: String = "Apple login is only available on iOS 13+"
    }
}

