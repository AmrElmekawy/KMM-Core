package com.superCommerceCore.util.deepLink

import com.superCommerceCore.base.domain.CoreConstants
import com.superCommerceCore.util.Logger
import io.ktor.http.Url
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.collectLatest

internal class DeepLinkManager(
    private val appLogger: Logger,
    private val parsers: Map<String, DeepLinkParser>,
) : IDeepLinkManager {
    private val deepLinksFlow = MutableSharedFlow<DeepLink>(replay = 1)
    private var pendingDeepLink: String? = null

    override fun emitDeepLink(link: String) {
        println("🔗 DeepLink [DeepLinkManager]: emitDeepLink() called with: $link")
        validAndParseDeepLink(link)
    }

    override fun setPendingDeepLink(link: String) {
        println("🔗 DeepLink [DeepLinkManager]: setPendingDeepLink() called with: $link")
        pendingDeepLink = link
        appLogger.log("Deep link stored as pending: $link")
    }

    override fun consumePendingDeepLink(): String? {
        val link = pendingDeepLink
        pendingDeepLink = null
        println("🔗 DeepLink [DeepLinkManager]: consumePendingDeepLink() called, returning: $link")
        if (link != null) {
            appLogger.log("Consuming pending deep link: $link")
        }
        return link
    }

    override fun hasPendingDeepLink(): Boolean {
        return pendingDeepLink != null
    }

    override fun parseDeepLink(link: String): DeepLink? {
        return try {
            val parsedUrl = Url(link)
            val path = parsedUrl.normalizePath()
            val deepLinkParser = parsers[path] ?: parsers.values.first()
            deepLinkParser.parse(link)
        } catch (e: Exception) {
            appLogger.log("Failed to parse deep link: $link - Error: ${e.message}")
            null
        }
    }

    private fun validAndParseDeepLink(url: String) {
        try {
            val parsedUrl = Url(url)

            // Extract path and parse the deep link
            val path = parsedUrl.normalizePath()
            println("🔗 DeepLink [DeepLinkManager]: Parsing URL, normalizedPath=$path")

            val deepLinkParser = parsers[path] ?: parsers.values.first()
            println("🔗 DeepLink [DeepLinkManager]: Using parser: ${deepLinkParser::class.simpleName}")

            val deepLink = deepLinkParser.parse(url)
            println("🔗 DeepLink [DeepLinkManager]: Parsed result: $deepLink (type=${deepLink?.let { it::class.simpleName }})")

            // Emit it if possible
            if (deepLink != null) {
                println("🔗 DeepLink [DeepLinkManager]: Emitting to flow...")
                val emitResult = deepLinksFlow.tryEmit(deepLink)
                println("🔗 DeepLink [DeepLinkManager]: Flow emit result: $emitResult")
            } else {
                println("🔗 DeepLink [DeepLinkManager]: ⚠️ Parsed deep link is null, not emitting")
            }

        } catch (e: Exception) {
            println("🔗 DeepLink [DeepLinkManager]: ❌ Error parsing: ${e.message}")
            appLogger.log("Failed to parse deep link: $url - Error: ${e.message}")
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override suspend fun observeDeepLinks(callback: (DeepLink) -> Unit) {
        deepLinksFlow.collectLatest {
            callback.invoke(it)
            deepLinksFlow.resetReplayCache()
        }
    }
}

fun Url.normalizePath(): String {
    return getFilteredSegments().first()
}

fun Url.getFilteredSegments(): List<String> {
    return pathSegments.filterNot { it.isEmpty() || it == CoreConstants.ARABIC || it == CoreConstants.ENGLISH }
}