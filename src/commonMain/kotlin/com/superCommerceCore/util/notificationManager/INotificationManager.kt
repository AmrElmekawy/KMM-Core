package com.superCommerceCore.util.notificationManager

import com.superCommerceCore.util.Date

/**
 * Cross-platform FCM/local-notification manager, backed by KMPNotifier. Lifted from the
 * SuperCommerce app into core so any project can reuse it. WebEngage glue intentionally
 * dropped. Platform actuals add platform-only hooks (Android: show/onCreateOrOnNewIntent;
 * iOS: onApplicationDidReceiveRemoteNotification/onNotificationTapped).
 */
expect interface INotificationManager {
    fun schedule(notification: Notification, date: Date)

    fun removeDelivered(id: Int)

    fun removeAllDelivered()

    fun clearBadgeCount()

    suspend fun getPushNotificationToken(): String?

    suspend fun deletePushNotificationToken()

    suspend fun subscribeToTopic(topicName: String)

    suspend fun unSubscribeFromTopic(topicName: String)

    fun onNewTokenListener(listener: (String) -> Unit)

    fun onReceiveMessageNotification(listener: (title: String?, body: String?, image: String?) -> Unit)

    fun onReceiveDataNotification(listener: (payload: NotificationPayload) -> Unit)

    fun onNotificationClicked(listener: (payload: NotificationPayload) -> Unit)
}
