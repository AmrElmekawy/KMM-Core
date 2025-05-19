package com.superCommerceCore.base.errorhandling.errortype

actual fun Throwable.isNetworkException() = this is java.net.UnknownHostException || this is java.net.SocketTimeoutException