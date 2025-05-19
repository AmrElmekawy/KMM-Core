package com.superCommerceCore.permissions.helpers

import com.superCommerceCore.permissions.enums.PermissionState
import com.superCommerceCore.util.extensions.openAppSettingsPage

interface PermissionDelegate {
    suspend fun providePermission()

    suspend fun getPermissionState(): PermissionState

    fun openSettingPage() {
        com.superCommerceCore.util.extensions.openAppSettingsPage()
    }
}
