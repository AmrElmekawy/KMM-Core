package com.superCommerceCore.permissions.helpers

import com.superCommerceCore.permissions.enums.Permission

interface IPermissionDelegateFactory {
    fun getDelegate(permission: Permission): com.superCommerceCore.permissions.helpers.PermissionDelegate
}