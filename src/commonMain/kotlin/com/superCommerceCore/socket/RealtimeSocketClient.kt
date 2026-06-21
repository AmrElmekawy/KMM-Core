package com.superCommerceCore.socket

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

/**
 * A thin, app-agnostic realtime Socket.IO transport. Connects with a
 * caller-supplied token, exposes connection state, and lets callers emit events
 * and observe inbound events as raw JSON strings. Wesam-specific semantics
 * (parsing `message:stream:*`, chat state) are layered on top by consumers.
 *
 * Payloads are JSON strings in both directions; (de)serialization is the
 * caller's job — the transport passes strings through.
 */
interface RealtimeSocketClient {
    val connectionState: StateFlow<SocketConnectionState>

    /** Fetches a fresh token and opens the connection. No-op if already open. */
    fun connect()

    /** Closes the connection and detaches all listeners. */
    fun disconnect()

    /** Emits [event] with a JSON-object [payloadJson] (e.g. `{"channelId":"…"}`). */
    fun emit(event: String, payloadJson: String)

    /** A cold flow of inbound [event] payloads (JSON string per emission). */
    fun events(event: String): Flow<String>
}

/**
 * Platform factory. Android uses `io.socket:socket.io-client`; iOS delegates to a
 * Swift bridge (`Socket.IO-Client-Swift`) registered by the consumer app.
 */
expect fun provideRealtimeSocketClient(
    config: SocketConfig,
    tokenProvider: SocketTokenProvider,
): RealtimeSocketClient
