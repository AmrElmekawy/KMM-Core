package com.superCommerceCore.permissions

import androidx.compose.runtime.Composable

@Suppress("FunctionNaming")
@Composable
expect fun BindEffect(permissionManager: IPermissionManager)
