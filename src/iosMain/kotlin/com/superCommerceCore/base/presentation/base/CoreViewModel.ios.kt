package com.superCommerceCore.base.presentation.base

import com.superCommerceCore.base.errorhandling.AppException


actual fun com.superCommerceCore.base.errorhandling.AppException.getErrorCode(): Int? {
    return this.error.userInfo["errorCode"] as Int?
}

actual fun com.superCommerceCore.base.errorhandling.AppException.getErrorMessage(): String? {
    return this.error.localizedDescription
}

actual fun com.superCommerceCore.base.errorhandling.AppException.getHttpErrorCode(): Int? {
    return this.error.userInfo["httpErrorCode"] as Int?
}