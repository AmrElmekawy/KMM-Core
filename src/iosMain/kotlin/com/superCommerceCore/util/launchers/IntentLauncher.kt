package com.superCommerceCore.util.launchers

import platform.Foundation.NSURL
import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication
import platform.posix.exit

class IntentLauncher : IIntentLauncher {
    override fun launchEmail(email: String, subject: String?, body: String?) {
        // Create the url
        val urlString = "mailto:$email?subject=${subject.orEmpty()}&body=${body.orEmpty()}"
        val url = NSURL.URLWithString(urlString) ?: return

        // Validate can open url
        if (UIApplication.sharedApplication.canOpenURL(url).not()) return

        // Then open it
        UIApplication.sharedApplication.openURL(url)
    }

    override fun launchShareText(text: String) {
        // Get and validate the root view controller
        val rootViewController = UIApplication.sharedApplication
            .keyWindow
            ?.rootViewController
            ?: return

        // Create the activity controller
        val activityController = UIActivityViewController(
            activityItems = listOf(text),
            applicationActivities = null
        )

        // Then present it
        rootViewController.presentViewController(
            viewControllerToPresent = activityController,
            animated = true,
            completion = null
        )
    }

    override fun launchPhone(phone: String) {
        // Validate input phone number
        if (phone.isBlank()) {
            println("launchPhone: Phone number is blank")
            return
        }

        // Clean the phone number (remove spaces, dashes, etc.)
        val cleanPhone = phone.replace(Regex("[^0-9+]"), "")

        if (cleanPhone.isBlank()) {
            println("launchPhone: No valid digits found in phone number: $phone")
            return
        }

        println("launchPhone: Processing phone number = $cleanPhone")

        // Create the URL
        val urlString = "tel:$cleanPhone"
        val url = NSURL.URLWithString(urlString)

        if (url == null) {
            println("launchPhone: Failed to create NSURL from string: $urlString")
            return
        }

        println("launchPhone: Successfully created NSURL")

        // Use the modern API with completion handler
        UIApplication.sharedApplication.openURL(
            url = url,
            options = emptyMap<Any?, Any>(),
            completionHandler = { success ->
                if (success) {
                    println("launchPhone: Successfully opened phone dialer for: $cleanPhone")
                } else {
                    println("launchPhone: Failed to open phone dialer for: $cleanPhone")
                }
            }
        )
    }

    override fun launchBrowser(url: String) {
        println("launchBrowser: Received URL = $url")
        // Create the url
        val nsUrl = NSURL.URLWithString(url)
        if (nsUrl == null) {
            println("launchBrowser: Failed to create NSURL from string")
            return
        } else {
            println("launchBrowser: Successfully created NSURL")
        }

        // Validate can open url
        if (UIApplication.sharedApplication.canOpenURL(nsUrl).not()) {
            println("launchBrowser: Cannot open URL with UIApplication")
            return
        } else {
            println("launchBrowser: UIApplication can open URL")
        }

        // Then open it
        UIApplication.sharedApplication.openURL(
            nsUrl,
            options = emptyMap<Any?, Any>(),
            completionHandler = null
        )
        println("launchBrowser: URL opened")
    }

    override fun launchMaps(latitude: Double, longitude: Double) {
        val url = NSURL(string = "http://maps.apple.com/?daddr=$latitude,$longitude&dirflg=d")
        UIApplication.sharedApplication.openURL(url)
    }

    override fun killApp() {
        exit(0)
    }

    override fun launchMessenger(chatToken: String): Boolean {
        // Try fb-messenger URL scheme
        val urlString = "fb-messenger://user-thread/$chatToken"
        val url = NSURL.URLWithString(urlString) ?: return false

        // Check if Messenger is installed
        if (UIApplication.sharedApplication.canOpenURL(url).not()) {
            println("launchMessenger: Messenger app is not installed")
            return false
        }

        // Open Messenger
        UIApplication.sharedApplication.openURL(
            url = url,
            options = emptyMap<Any?, Any>(),
            completionHandler = { success ->
                if (success) {
                    println("launchMessenger: Successfully opened Messenger for user: $chatToken")
                } else {
                    println("launchMessenger: Failed to open Messenger for user: $chatToken")
                }
            }
        )
        return true
    }
}