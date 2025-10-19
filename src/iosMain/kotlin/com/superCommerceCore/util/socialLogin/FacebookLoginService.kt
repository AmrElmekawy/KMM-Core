@file:OptIn(ExperimentalForeignApi::class)

package com.superCommerceCore.util.socialLogin

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.coroutines.suspendCancellableCoroutine
import cocoapods.FBSDKLoginKit.FBSDKLoginManager
import cocoapods.FBSDKLoginKit.FBSDKAccessToken
import cocoapods.FBSDKCoreKit.FBSDKGraphRequest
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
                    println("❌ Facebook Login Error: ${error?.localizedDescription()}")
                    continuation.resumeWithException(
                        FacebookLoginException.Failed(
                            error?.localizedDescription() ?: "Unknown error occurred"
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
        val parameters: Map<Any?, Any?> = mapOf("fields" to "id,name,email")

        val request = FBSDKGraphRequest(
            graphPath = "me",
            parameters = parameters
        )

        request?.startWithCompletion { connection, result, error ->
            if (error != null) {
                println("❌ Facebook Graph API Error: ${error?.localizedDescription()}")
                continuation.resumeWithException(
                    FacebookLoginException.Failed(
                        error?.localizedDescription() ?: "Failed to fetch user profile"
                    )
                )
                return@startWithCompletion
            }

            try {
                val json = result as? Map<*, *>
                val email = json?.get("email") as? String ?: ""
                val name = json?.get("name") as? String
                val userId = token.userID() ?: ""

                println("📧 Facebook User Email: $email")
                println("👤 Facebook User Name: $name")
                println("🆔 Facebook User ID: $userId")

                val loginResult = FacebookLoginResult(
                    accessToken = token.tokenString() ?: "",
                    userId = userId,
                    email = email,
                    name = name,
                    profilePictureUrl = if (userId.isNotEmpty()) {
                        "https://graph.facebook.com/$userId/picture?type=large"
                    } else null
                )

                continuation.resume(loginResult)
            } catch (e: Exception) {
                println("❌ Error parsing Facebook user data: ${e.message}")
                continuation.resumeWithException(
                    FacebookLoginException.Failed("Failed to parse user data: ${e.message}")
                )
            }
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
