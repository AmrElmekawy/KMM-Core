package com.superCommerceCore.socket

/** Lifecycle of a [RealtimeSocketClient] connection. */
enum class SocketConnectionState {
    Disconnected,
    Connecting,
    Connected,
}
