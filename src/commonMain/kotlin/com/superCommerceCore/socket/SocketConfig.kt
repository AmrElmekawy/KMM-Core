package com.superCommerceCore.socket

/**
 * Connection settings for a [RealtimeSocketClient].
 *
 * @param url   the Socket.IO origin (host root, NOT the REST `…/api/` base).
 * @param path  the Engine.IO path; Socket.IO's default is `/socket.io/`.
 * @param webSocketOnly  skip the HTTP long-polling upgrade and use WebSocket directly.
 */
data class SocketConfig(
    val url: String,
    val path: String = "/socket.io/",
    val webSocketOnly: Boolean = true,
)
