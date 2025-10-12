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
            fromViewController = null,
            handler = { result, error ->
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
        )
    }

    private fun fetchUserProfile(
        token: FBSDKAccessToken,
        continuation: kotlinx.coroutines.CancellableContinuation<FacebookLoginResult>
    ) {
        // For iOS, we'll use the token directly and get basic info
        // Facebook SDK on iOS doesn't expose Graph API in the same way
        
        val userId = token.userID() ?: ""
        val tokenString = token.tokenString() ?: ""
        
        println("✅ Facebook Login Success")
        println("🔑 Access Token: $tokenString")
        println("🆔 User ID: $userId")
        
        // Create result with available info
        // Note: Email and name would require Graph API call which needs different approach on iOS
        val loginResult = FacebookLoginResult(
            accessToken = tokenString,
            userId = userId,
            email = "", // Would need Graph API call
            name = null,
            profilePictureUrl = if (userId.isNotEmpty()) {
                "https://graph.facebook.com/$userId/picture?type=large"
            } else null
        )
        
        continuation.resume(loginResult)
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
