package com.superCommerceCore.socket

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.buffer
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch

actual fun provideRealtimeSocketClient(
    config: SocketConfig,
    tokenProvider: SocketTokenProvider,
): RealtimeSocketClient = IosRealtimeSocketClient(config, tokenProvider)

/**
 * iOS [RealtimeSocketClient] that delegates to a [SocketIoSwiftBridge] registered
 * by the app (Swift, over `Socket.IO-Client-Swift`). The bridge handles the
 * native client; this class adapts it to the common `StateFlow`/`Flow` surface and
 * supplies a fresh token from [tokenProvider] on each connect.
 */
internal class IosRealtimeSocketClient(
    private val config: SocketConfig,
    private val tokenProvider: SocketTokenProvider,
) : RealtimeSocketClient {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _connectionState = MutableStateFlow(SocketConnectionState.Disconnected)
    override val connectionState: StateFlow<SocketConnectionState> = _connectionState.asStateFlow()

    private val bridge: SocketIoSwiftBridge?
        get() = SocketIoSwiftBridgeRegistrar.bridge

    override fun connect() {
        val b = bridge ?: return
        _connectionState.value = SocketConnectionState.Connecting
        b.configure(config.url, config.path, config.webSocketOnly)
        b.observeConnectionState { state -> _connectionState.value = state.toConnectionState() }
        scope.launch {
            val token = tokenProvider.token()
            b.connect(token)
        }
    }

    override fun disconnect() {
        bridge?.disconnect()
        _connectionState.value = SocketConnectionState.Disconnected
    }

    override fun emit(event: String, payloadJson: String) {
        bridge?.emit(event, payloadJson)
    }

    override fun events(event: String): Flow<String> = callbackFlow {
        val b = bridge
        b?.on(event) { payload -> trySend(payload) }
        awaitClose { b?.off(event) }
    }
        // See AndroidRealtimeSocketClient: callbackFlow's default RENDEZVOUS buffer
        // drops trySend emissions when the collector is busy, losing back-to-back
        // events (e.g. two quick agent replies). Buffer so bursts queue instead.
        .buffer(Channel.UNLIMITED)
}

private fun String.toConnectionState(): SocketConnectionState = when (this) {
    "Connected" -> SocketConnectionState.Connected
    "Connecting" -> SocketConnectionState.Connecting
    else -> SocketConnectionState.Disconnected
}
