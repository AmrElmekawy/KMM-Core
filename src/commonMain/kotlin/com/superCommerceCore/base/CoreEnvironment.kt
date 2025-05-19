package com.superCommerceCore.base

import com.superCommerceCore.base.datasource.network.NetworkLogLevel
import com.superCommerceCore.util.CommonImageResource

open class CoreEnvironment(
    open val title: String,
    open val baseUrl: String,
    open val networkLogLevel: NetworkLogLevel,
    open val apiKey: String? = null,
    open val remoteNotificationIcon: CommonImageResource? = null,
    open val showRemoteNotifications: Boolean = false,
    open val askRemoteNotificationPermissionOnStart: Boolean = true,
    open val versionName: String = "",
)