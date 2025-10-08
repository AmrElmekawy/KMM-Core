package com.superCommerceCore.util.socialLogin

/**
 * Facebook Login Service
 * Provides cross-platform Facebook authentication
 */
expect class FacebookLoginService {
    /**
     * Initiates Facebook login flow
     * @return FacebookLoginResult containing access token and user info
     * @throws FacebookLoginException if login fails or is cancelled
     */
    suspend fun login(): FacebookLoginResult

    /**
     * Logs out the current Facebook user
     */
    fun logout()
}

/**
 * Result of successful Facebook login
 */
data class FacebookLoginResult(
    val accessToken: String,
    val userId: String,
    val email: String,
    val name: String?,
    val profilePictureUrl: String?
)

/**
 * Facebook login exceptions
 */
sealed class FacebookLoginException : Exception() {
    /**
     * User cancelled the login flow
     */
    object Cancelled : FacebookLoginException() {
        override val message: String = "Facebook login was cancelled by user"
    }

    /**
     * Login failed with an error
     */
    data class Failed(override val message: String) : FacebookLoginException()
}
