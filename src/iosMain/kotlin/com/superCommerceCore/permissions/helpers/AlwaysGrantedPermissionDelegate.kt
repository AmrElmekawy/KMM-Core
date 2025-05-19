package com.superCommerceCore.permissions.helpers

import com.superCommerceCore.permissions.enums.PermissionState

class AlwaysGrantedPermissionDelegate :
    com.superCommerceCore.permissions.helpers.PermissionDelegate {
    override suspend fun providePermission() = Unit

    override suspend fun getPermissionState() = PermissionState.Granted
    override fun openSettingPage() = Unit
}
