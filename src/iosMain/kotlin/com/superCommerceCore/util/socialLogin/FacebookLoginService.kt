@file:OptIn(ExperimentalForeignApi::class)

package com.superCommerceCore.util.socialLogin

import cocoapods.FBSDKLoginKit.*
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.suspendCancellableCoroutine
import platform.Foundation.NSError
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

actual class FacebookLoginService {

    private val loginManager = FBSDKLoginManager()

    actual suspend fun login(): FacebookLoginResult = suspendCancellableCoroutine { continuation ->
        loginManager.logInWithPermissions(
            permissions = listOf("email", "public_profile"),
            fromViewController = null
        ) { result, error ->
            when {
                error != null -> {
                    println("❌ Facebook Login Error: ${error.localizedDescription()}")
                    continuation.resumeWithException(
                        FacebookLoginException.Failed(
                            error.localizedDescription() ?: "Unknown error occurred"
                        )
                    )
                }
                result?.isCancelled() == true -> {
                    println("❌ Facebook Login Cancelled by user")
                    continuation.resumeWithException(FacebookLoginException.Cancelled)
                }
                result?.token() != null -> {
                    val token = result.token()!!
                    println("✅ Facebook Login Success - AccessToken: ${token.tokenString()}")
                    fetchUserProfile(token, continuation)
                }
                else -> {
                    println("❌ Facebook Login: Unknown result")
                    continuation.resumeWithException(
                        FacebookLoginException.Failed("Unknown login result")
                    )
                }
            }
        }
    }

    private fun fetchUserProfile(
        token: FBSDKAccessToken,
        continuation: kotlinx.coroutines.CancellableContinuation<FacebookLoginResult>
    ) {
        try {
            // For iOS, we'll use the token information directly
            // The backend will fetch additional profile data using the access token
            val userId = token.userID() ?: ""
            val accessTokenString = token.tokenString() ?: ""

            println("📧 Facebook User ID: $userId")
            println("🎫 Facebook Access Token length: ${accessTokenString.length}")

            val loginResult = FacebookLoginResult(
                accessToken = accessTokenString,
                userId = userId,
                email = "", // Email will be fetched by backend using the access token
                name = null, // Name will be fetched by backend
                profilePictureUrl = if (userId.isNotEmpty()) {
                    "https://graph.facebook.com/$userId/picture?type=large"
                } else null
            )

            continuation.resume(loginResult)
        } catch (e: Exception) {
            println("❌ Error creating Facebook login result: ${e.message}")
            continuation.resumeWithException(
                FacebookLoginException.Failed("Failed to create login result: ${e.message}")
            )
        }
    }

    actual fun logout() {
        try {
            loginManager.logOut()
            println("✅ Facebook Logout Successful")
        } catch (e: Exception) {
            println("❌ Facebook Logout Error: ${e.message}")
        }
    }
}
