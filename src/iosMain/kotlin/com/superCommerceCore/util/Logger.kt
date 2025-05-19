package com.superCommerceCore.util

import com.superCommerceCore.base.datasource.network.NetworkLogConfiguration
import com.superCommerceCore.base.datasource.network.NetworkLogLevel

actual class Logger actual constructor(
    private val className: String
) {
    actual fun log(msg: String) {
        if (NetworkLogConfiguration.logLevel == NetworkLogLevel.NONE) return

        val message = if(className.isEmpty()) msg else "$className: $msg"
        println(message)

        com.superCommerceCore.util.Logger.Companion.interceptors.forEach {
            it.intercept(message)
        }
    }

    actual companion object {
        actual fun setInterceptors(interceptors: List<LogInterceptor>) {
            com.superCommerceCore.util.Logger.Companion.interceptors.addAll(interceptors)
        }

        actual val interceptors: ArrayList<LogInterceptor> = arrayListOf()
    }
}