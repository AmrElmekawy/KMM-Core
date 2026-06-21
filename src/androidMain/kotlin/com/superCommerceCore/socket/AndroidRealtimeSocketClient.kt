package com.superCommerceCore.socket

import io.socket.client.IO
import io.socket.client.Manager
import io.socket.client.Socket
import io.socket.emitter.Emitter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch
import org.json.JSONObject

actual fun provideRealtimeSocketClient(
    config: SocketConfig,
    tokenProvider: SocketTokenProvider,
): RealtimeSocketClient = AndroidRealtimeSocketClient(config, tokenProvider)

/**
 * Android [RealtimeSocketClient] backed by `io.socket:socket.io-client`. The token
 * goes into the handshake `auth` map and is refreshed before each reconnect.
 *
 * Listeners registered via [events] are kept in a registry and (re)attached every
 * time a socket is (re)created, so observing an event before [connect] still works.
 */
internal class AndroidRealtimeSocketClient(
    private val config: SocketConfig,
    private val tokenProvider: SocketTokenProvider,
) : RealtimeSocketClient {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    private val _connectionState = MutableStateFlow(SocketConnectionState.Disconnected)
    override val connectionState: StateFlow<SocketConnectionState> = _connectionState.asStateFlow()

    private val authMap = mutableMapOf<String, String>()
    private val listeners = mutableMapOf<String, MutableSet<Emitter.Listener>>()
    private var socket: Socket? = null

    override fun connect() {
        if (socket != null) return
        _connectionState.value = SocketConnectionState.Connecting
        scope.launch {
            refreshToken()

            val options = IO.Options().apply {
                path = config.path
                if (config.webSocketOnly) transports = arrayOf("websocket")
                auth = authMap
                reconnection = true
            }

            val s = IO.socket(config.url, options)
            socket = s

            s.on(Socket.EVENT_CONNECT) { _connectionState.value = SocketConnectionState.Connected }
            s.on(Socket.EVENT_DISCONNECT) { _connectionState.value = SocketConnectionState.Disconnected }
            s.on(Socket.EVENT_CONNECT_ERROR) { _connectionState.value = SocketConnectionState.Disconnected }

            // Refresh the (mutated-in-place) auth token before each reconnect.
            s.io().on(Manager.EVENT_RECONNECT_ATTEMPT) {
                scope.launch { refreshToken() }
            }

            // (Re)attach any listeners registered before the socket existed.
            listeners.forEach { (event, ls) -> ls.forEach { s.on(event, it) } }

            s.connect()
        }
    }

    override fun disconnect() {
        socket?.let { s ->
            s.disconnect()
            s.off()
        }
        socket = null
        _connectionState.value = SocketConnectionState.Disconnected
    }

    override fun emit(event: String, payloadJson: String) {
        val s = socket ?: return
        val payload = runCatching { JSONObject(payloadJson) }.getOrNull()
        if (payload != null) s.emit(event, payload) else s.emit(event, payloadJson)
    }

    override fun events(event: String): Flow<String> = callbackFlow {
        val listener = Emitter.Listener { args ->
            trySend(args.firstOrNull()?.toString().orEmpty())
        }
        listeners.getOrPut(event) { mutableSetOf() }.add(listener)
        socket?.on(event, listener)

        awaitClose {
            listeners[event]?.remove(listener)
            socket?.off(event, listener)
        }
    }

    private suspend fun refreshToken() {
        val token = tokenProvider.token()
        authMap.clear()
        if (!token.isNullOrBlank()) authMap["token"] = token
    }
}
