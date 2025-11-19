package com.superCommerceCore.permissions

import com.superCommerceCore.permissions.enums.Permission
import com.superCommerceCore.permissions.enums.PermissionState

actual interface IPermissionManager {
    actual suspend fun requestPermission(permission: Permission)
    actual suspend fun isPermissionGranted(permission: Permission): Boolean
    actual suspend fun getPermissionState(permission: Permission): PermissionState
    actual fun openAppSettings()
    actual fun openLocationSettings()
    actual suspend fun grantPermission(permission: Permission)
}
