package com.superCommerceCore.base.errorhandling

actual open class AppException(
    val errorCode: Int,
    val errorMessage: String,
    val errorBody: String? = null,
    val throwable: Throwable? = null
) : Throwable(errorMessage)