package com.superCommerceCore.base.presentation.base

import com.superCommerceCore.base.errorhandling.AppException

actual fun AppException.getErrorCode(): Int? {
    return this.errorCode
}

actual fun AppException.getErrorMessage(): String? {
    return this.errorMessage
}

actual fun AppException.getHttpErrorCode(): Int? {
    return this.errorCode
}