package com.astra.android.core.permissions

import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

/**
 * A thin wrapper over the platform permission APIs.
 */
class PermissionManager(private val context: Context) {

    fun isGranted(permission: String): Boolean {
        return ContextCompat.checkSelfPermission(context, permission) ==
            PackageManager.PERMISSION_GRANTED
    }

    fun allGranted(permissions: List<String>): Boolean {
        return permissions.all(::isGranted)
    }

    fun grantedCount(permissions: List<String>): Int {
        return permissions.count(::isGranted)
    }
}
