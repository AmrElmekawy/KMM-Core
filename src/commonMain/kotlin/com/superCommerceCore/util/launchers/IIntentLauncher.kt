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
}