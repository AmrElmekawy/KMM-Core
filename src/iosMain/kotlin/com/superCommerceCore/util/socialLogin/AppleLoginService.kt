package com.superCommerceCore.util.socialLogin

import kotlinx.cinterop.ExperimentalForeignApi
import platform.AuthenticationServices.*
import platform.Foundation.NSError
import platform.Foundation.NSString
import platform.Foundation.NSUTF8StringEncoding
import platform.Foundation.create
import platform.UIKit.UIApplication
import platform.darwin.NSObject
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

/**
 * iOS implementation of AppleLoginService
 * Uses AuthenticationServices framework (iOS 13+)
 */
@OptIn(ExperimentalForeignApi::class)
actual class AppleLoginService {

    actual suspend fun login(): AppleLoginResult = suspendCoroutine { continuation ->
        
        // Get the root view controller
        val rootViewController = UIApplication.sharedApplication.keyWindow?.rootViewController
        
        if (rootViewController == null) {
            continuation.resumeWithException(
                AppleLoginException.Failed("Root view controller not available")
            )
            return@suspendCoroutine
        }

        // Create Apple ID request
        val appleIDProvider = ASAuthorizationAppleIDProvider()
        val request = appleIDProvider.createRequest()
        
        // Request user information
        request.requestedScopes = listOf(
            ASAuthorizationScopeFullName,
            ASAuthorizationScopeEmail
        )

        // Create authorization controller
        val authorizationController = ASAuthorizationController(listOf(request))
        
        // Create delegate
        val delegate = object : NSObject(), ASAuthorizationControllerDelegateProtocol {
            
            override fun authorizationController(
                controller: ASAuthorizationController,
                didCompleteWithAuthorization: ASAuthorization
            ) {
                val appleIDCredential = didCompleteWithAuthorization.credential as? ASAuthorizationAppleIDCredential
                
                if (appleIDCredential == null) {
                    continuation.resumeWithException(
                        AppleLoginException.Failed("Invalid Apple ID credential")
                    )
                    return
                }
                
                // Extract identity token
                val identityTokenData = appleIDCredential.identityToken
                val identityToken = if (identityTokenData != null) {
                    NSString.create(
                        data = identityTokenData,
                        encoding = NSUTF8StringEncoding
                    )?.toString() ?: ""
                } else {
                    ""
                }
                
                // Extract authorization code
                val authCodeData = appleIDCredential.authorizationCode
                val authorizationCode = if (authCodeData != null) {
                    NSString.create(
                        data = authCodeData,
                        encoding = NSUTF8StringEncoding
                    )?.toString() ?: ""
                } else {
                    ""
                }
                
                // Extract user info
                val userId = appleIDCredential.user
                val email = appleIDCredential.email
                val fullName = appleIDCredential.fullName
                val firstName = fullName?.givenName
                val lastName = fullName?.familyName
                
                // Build full name
                val fullNameString = when {
                    firstName != null && lastName != null -> "$firstName $lastName"
                    firstName != null -> firstName
                    lastName != null -> lastName
                    else -> null
                }
                
                println("✅ Apple Login Success")
                println("🆔 User ID: $userId")
                println("📧 Email: ${email ?: "Not provided"}")
                println("👤 Name: ${fullNameString ?: "Not provided"}")
                
                // Create result
                val result = AppleLoginResult(
                    identityToken = identityToken,
                    authorizationCode = authorizationCode,
                    userId = userId,
                    email = email,
                    fullName = fullNameString,
                    firstName = firstName,
                    lastName = lastName
                )
                
                continuation.resume(result)
            }
            
            override fun authorizationController(
                controller: ASAuthorizationController,
                didCompleteWithError: NSError
            ) {
                println("❌ Apple Login Error: ${didCompleteWithError.localizedDescription}")
                
                // Check if user cancelled
                val errorCode = didCompleteWithError.code
                if (errorCode == ASAuthorizationErrorCanceled) {
                    continuation.resumeWithException(AppleLoginException.Cancelled)
                } else {
                    continuation.resumeWithException(
                        AppleLoginException.Failed(
                            didCompleteWithError.localizedDescription ?: "Unknown error occurred"
                        )
                    )
                }
            }
        }
        
        // Create presentation context provider
        val presentationDelegate = object : NSObject(), ASAuthorizationControllerPresentationContextProvidingProtocol {
            override fun presentationAnchorForAuthorizationController(
                controller: ASAuthorizationController
            ): ASPresentationAnchor {
                return rootViewController.view.window!!
            }
        }
        
        // Set delegates
        authorizationController.delegate = delegate
        authorizationController.presentationContextProvider = presentationDelegate
        
        // Start authorization flow
        authorizationController.performRequests()
    }

    actual fun logout() {
        // Apple doesn't have a logout method
        // The app should clear its own session/tokens
        println("✅ Apple Logout - Clear local session")
    }
}

