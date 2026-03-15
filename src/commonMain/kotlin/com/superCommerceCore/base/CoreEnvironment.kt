package com.superCommerceCore.base

import com.superCommerceCore.base.datasource.network.NetworkLogLevel
import com.superCommerceCore.util.CommonImageResource

open class CoreEnvironment(
    open val baseUrl: String,
    open val buildType: BuildType,
    open val networkLogLevel: NetworkLogLevel,
    open val apiKey: String? = null,
    open val remoteNotificationIcon: CommonImageResource? = null,
    open val showRemoteNotifications: Boolean = false,
    open val askRemoteNotificationPermissionOnStart: Boolean = true,
    // TikTok Analytics Configuration
    open val tiktokPixelId: String? = null,
    open val tiktokAccessToken: String? = null,
    open val tiktokAppId: String? = null,
    open val tiktokEnabled: Boolean = false,
    // WebEngage Analytics Configuration
    open val webEngageEnabled: Boolean = false,
)


enum class BuildType {
    DEV, PROD
}