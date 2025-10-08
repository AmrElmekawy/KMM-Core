package com.superCommerceCore.util

import android.app.Activity
import java.lang.ref.WeakReference

/**
 * Singleton to hold a weak reference to the current Activity
 * This is needed for features that require Activity context (like Facebook login)
 */
object ActivityProvider {
    private var activityRef: WeakReference<Activity>? = null

    fun setActivity(activity: Activity) {
        activityRef = WeakReference(activity)
    }

    fun getActivity(): Activity? = activityRef?.get()

    fun clearActivity() {
        activityRef?.clear()
        activityRef = null
    }
}
