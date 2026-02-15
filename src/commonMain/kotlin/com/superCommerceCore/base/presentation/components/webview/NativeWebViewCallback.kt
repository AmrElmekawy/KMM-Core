package com.superCommerceCore.base.presentation.components.webview

/**
 * Called before each URL navigation.
 * Return true to block/reject the navigation, false to allow.
 */
typealias UrlInterceptor = (url: String) -> Boolean
