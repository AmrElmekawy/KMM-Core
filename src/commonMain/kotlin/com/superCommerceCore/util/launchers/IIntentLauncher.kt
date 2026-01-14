package com.superCommerceCore.util.launchers

interface IIntentLauncher {
    fun launchEmail(
        email: String,
        subject: String? = null,
        body: String? = null,
    )

    fun launchShareText(text: String)

    fun launchPhone(phone: String)

    fun launchBrowser(url: String)

    fun launchMaps(latitude: Double, longitude: Double)

    fun killApp()

    /**
     * Opens Facebook Messenger with the specified chat token (user ID).
     * @param chatToken The Messenger user ID to open chat with
     * @return true if Messenger was launched successfully, false if not installed
     */
    fun launchMessenger(chatToken: String): Boolean
}