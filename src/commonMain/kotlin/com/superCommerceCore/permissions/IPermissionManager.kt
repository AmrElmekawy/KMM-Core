package com.superCommerceCore.permissions

import com.superCommerceCore.permissions.enums.Permission
import com.superCommerceCore.permissions.enums.PermissionState

expect interface IPermissionManager {
    suspend fun requestPermission(permission: Permission)
    suspend fun isPermissionGranted(permission: Permission): Boolean
    suspend fun getPermissionState(permission: Permission): PermissionState
    fun openAppSettings()
    fun openLocationSettings()
    suspend fun grantPermission(permission: Permission)
}
