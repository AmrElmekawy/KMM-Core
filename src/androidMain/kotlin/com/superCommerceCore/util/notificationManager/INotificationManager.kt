package com.superCommerceCore.util.notificationManager

import android.content.Intent
import com.superCommerceCore.util.Date

actual interface INotificationManager {

    fun show(notification: Notification)

    fun onCreateOrOnNewIntent(intent: Intent?)

    actual fun schedule(notification: Notification, date: Date)

    actual fun removeDelivered(id: Int)

    actual fun removeAllDelivered()

    actual fun clearBadgeCount()

    actual suspend fun getPushNotificationToken(): String?

    actual suspend fun deletePushNotificationToken()

    actual suspend fun subscribeToTopic(topicName: String)

    actual suspend fun unSubscribeFromTopic(topicName: String)

    actual fun onNewTokenListener(listener: (String) -> Unit)

    actual fun onReceiveMessageNotification(listener: (title: String?, body: String?, image: String?) -> Unit)

    actual fun onReceiveDataNotification(listener: (payload: NotificationPayload) -> Unit)

    actual fun onNotificationClicked(listener: (payload: NotificationPayload) -> Unit)

    companion object {
        const val APP_CHANNEL_ID = "AppNotifications"
        const val APP_CHANNEL_NAME = "App Notifications"
    }
}
