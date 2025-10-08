package com.superCommerceCore.util.socialLogin

import android.content.Context
import android.os.Bundle
import com.facebook.AccessToken
import com.facebook.CallbackManager
import com.facebook.FacebookCallback
import com.facebook.FacebookException
import com.facebook.GraphRequest
import com.facebook.login.LoginManager
import com.facebook.login.LoginResult
import com.superCommerceCore.util.ActivityProvider
import kotlin.coroutines.Continuation
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

actual class FacebookLoginService(private val context: Context) {

    private val callbackManager: CallbackManager = CallbackManager.Factory.create()

    actual suspend fun login(): FacebookLoginResult = suspendCoroutine { continuation ->
        val activity = ActivityProvider.getActivity() ?: run {
            continuation.resumeWithException(
                FacebookLoginException.Failed("Activity not available. Please try again.")
            )
            return@suspendCoroutine
        }

        val loginManager = LoginManager.getInstance()

        // Register callback
        loginManager.registerCallback(callbackManager, object : FacebookCallback<LoginResult> {
            override fun onSuccess(result: LoginResult) {
                println("✅ Facebook Login Success - AccessToken: ${result.accessToken.token}")
                fetchUserProfile(result.accessToken, continuation)
            }

            override fun onCancel() {
                println("❌ Facebook Login Cancelled by user")
                continuation.resumeWithException(FacebookLoginException.Cancelled)
            }

            override fun onError(error: FacebookException) {
                println("❌ Facebook Login Error: ${error.message}")
                continuation.resumeWithException(
                    FacebookLoginException.Failed(error.message ?: "Unknown error occurred")
                )
            }
        })

        // Start login flow
        // activity must be ActivityResultRegistryOwner (ComponentActivity implements this)
        if (activity is androidx.activity.result.ActivityResultRegistryOwner) {
            loginManager.logInWithReadPermissions(
                activity,
                callbackManager,
                listOf("email", "public_profile")
            )
        } else {
            continuation.resumeWithException(
                FacebookLoginException.Failed("Activity must be a ComponentActivity for Facebook login")
            )
        }
    }

    private fun fetchUserProfile(
        accessToken: AccessToken,
        continuation: Continuation<FacebookLoginResult>
    ) {
        val request = GraphRequest.newMeRequest(accessToken) { jsonObject, response ->
            if (response?.error != null) {
                println("❌ Facebook Graph API Error: ${response.error?.errorMessage}")
                continuation.resumeWithException(
                    FacebookLoginException.Failed(
                        response.error?.errorMessage ?: "Failed to fetch user profile"
                    )
                )
                return@newMeRequest
            }

            try {
                val email = jsonObject?.optString("email") ?: ""
                val name = jsonObject?.optString("name")
                val userId = accessToken.userId

                println("📧 Facebook User Email: $email")
                println("👤 Facebook User Name: $name")
                println("🆔 Facebook User ID: $userId")

                val result = FacebookLoginResult(
                    accessToken = accessToken.token,
                    userId = userId,
                    email = email,
                    name = name,
                    profilePictureUrl = if (userId.isNotEmpty()) {
                        "https://graph.facebook.com/$userId/picture?type=large"
                    } else null
                )

                continuation.resume(result)
            } catch (e: Exception) {
                println("❌ Error parsing Facebook user data: ${e.message}")
                continuation.resumeWithException(
                    FacebookLoginException.Failed("Failed to parse user data: ${e.message}")
                )
            }
        }

        val parameters = Bundle()
        parameters.putString("fields", "id,name,email")
        request.parameters = parameters
        request.executeAsync()
    }

    actual fun logout() {
        try {
            LoginManager.getInstance().logOut()
            println("✅ Facebook Logout Successful")
        } catch (e: Exception) {
            println("❌ Facebook Logout Error: ${e.message}")
        }
    }

    /**
     * Get the callback manager for activity result handling
     * This should be called in onActivityResult of the Activity
     */
    fun getCallbackManager(): CallbackManager = callbackManager
}
