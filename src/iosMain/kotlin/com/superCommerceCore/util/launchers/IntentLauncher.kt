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
        // Create the url
        val urlString = "tel://$phone"
        val url = NSURL.URLWithString(urlString) ?: return

        // Validate can open url
        if (UIApplication.sharedApplication.canOpenURL(url).not()) return

        // Then open it
        UIApplication.sharedApplication.openURL(url)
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
}