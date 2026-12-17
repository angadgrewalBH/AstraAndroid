package com.astra.android.feature.permissions

import androidx.lifecycle.ViewModel
import com.astra.android.core.permissions.PermissionManager

class PermissionsViewModel(
    private val permissionManager: PermissionManager
) : ViewModel() {

    fun isGranted(permission: String): Boolean = permissionManager.isGranted(permission)
}
