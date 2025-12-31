package com.superCommerceCore.util.deepLink

val Class = IDeepLinkManager::class

interface IDeepLinkManager {
    fun emitDeepLink(link: String)
    suspend fun observeDeepLinks(callback: (DeepLink) -> Unit)

    /**
     * Store a deep link to be processed later (after splash completes).
     * Called when a deep link is received but the app is not ready yet.
     */
    fun setPendingDeepLink(link: String)

    /**
     * Get and clear the pending deep link.
     * Returns null if no pending deep link exists.
     */
    fun consumePendingDeepLink(): String?

    /**
     * Check if there's a pending deep link waiting to be processed.
     */
    fun hasPendingDeepLink(): Boolean

    /**
     * Parse a deep link URL and return the DeepLink type without emitting.
     * Used for direct navigation handling.
     */
    fun parseDeepLink(link: String): DeepLink?
}