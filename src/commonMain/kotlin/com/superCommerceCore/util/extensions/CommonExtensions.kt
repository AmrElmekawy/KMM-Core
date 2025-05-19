package com.superCommerceCore.util.extensions

import kotlinx.coroutines.CancellableContinuation

fun <R> ifTrue(expression: Boolean, block: () -> R): R? {
    return if (expression) block() else null
}

fun CancellableContinuation<*>.cancelIfActive() {
    if (isActive) cancel()
}


expect fun randomUUID(): String