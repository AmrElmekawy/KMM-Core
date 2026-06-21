package com.superCommerceCore.socket

/**
 * Supplies the bearer token sent in the Socket.IO handshake `auth` field. Called
 * fresh on every (re)connect, since the token may be short-lived (e.g. Clerk
 * JWTs expire ~60s). Returns null when there is no active session.
 *
 * Kept as a `fun interface` so the consumer app can pass a one-line lambda over
 * its own auth provider — the socket component stays auth-agnostic.
 */
fun interface SocketTokenProvider {
    suspend fun token(): String?
}
