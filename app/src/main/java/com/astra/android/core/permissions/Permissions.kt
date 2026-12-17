package com.astra.android.core.permissions

import android.Manifest

/**
 * The set of runtime permissions the assistant may request, grouped by feature.
 */
object Permissions {

    /** Voice assistant. */
    val VOICE = listOf(Manifest.permission.RECORD_AUDIO)

    /** Notifications for assistant responses. */
    val NOTIFICATIONS = listOf(Manifest.permission.POST_NOTIFICATIONS)

    /** Screen vision (reading images from media). */
    val SCREEN_VISION = listOf(Manifest.permission.READ_MEDIA_IMAGES)

    /** All runtime permissions the app can request. */
    val ALL = (VOICE + NOTIFICATIONS + SCREEN_VISION).distinct()
}
