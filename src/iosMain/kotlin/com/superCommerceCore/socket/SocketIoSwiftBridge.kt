package com.superCommerceCore.socket

/**
 * Bridge protocol implemented by the iOS Swift layer over `Socket.IO-Client-Swift`.
 * Mirrors the existing Clerk bridge idiom (`ClerkSwiftBridge` + registrar): the
 * consumer app provides the Swift implementation and registers it at launch.
 *
 * Why a Swift bridge instead of cinterop: `Socket.IO-Client-Swift`'s configuration
 * API is Swift-only (enums like `.forceWebsockets`, `.connectParams`) and isn't
 * cleanly callable from Kotlin/Native — so the Swift side owns the native client
 * and exposes this narrow, string-based surface.
 *
 * Kept deliberately narrow: configure → connect → emit/on/off → disconnect, with
 * connection state and inbound payloads delivered as plain strings.
 */
interface SocketIoSwiftBridge {
    fun configure(url: String, path: String, webSocketOnly: Boolean)

    /** Opens the connection, sending [token] in the handshake `auth` field. */
    fun connect(token: String?)

    fun disconnect()

    /** Emits [event] with a JSON-object string payload. */
    fun emit(event: String, payloadJson: String)

    /** Registers a listener; Swift invokes [callback] with the JSON payload string. */
    fun on(event: String, callback: (String) -> Unit)

    fun off(event: String)

    /** Swift invokes [callback] with "Disconnected" | "Connecting" | "Connected". */
    fun observeConnectionState(callback: (String) -> Unit)
}

/**
 * Singleton the Swift side registers into at app launch (before the first socket
 * use). [IosRealtimeSocketClient] reads it lazily. See the consumer app's
 * `SocketIoSwiftBridgeImpl.swift` + `iOSApp.swift` for the call site.
 */
object SocketIoSwiftBridgeRegistrar {
    var bridge: SocketIoSwiftBridge? = null
        private set

    fun register(bridge: SocketIoSwiftBridge) {
        this.bridge = bridge
    }
}
