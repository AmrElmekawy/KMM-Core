package com.superCommerceCore.permissions.exceptions

import com.superCommerceCore.permissions.enums.Permission

class RequestCanceledException(
    val permission: Permission,
    message: String? = null
) : Exception(message)
