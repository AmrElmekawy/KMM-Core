package com.superCommerceCore.util.notificationManager

import com.mmk.kmpnotifier.extensions.onApplicationDidReceiveRemoteNotification
import com.mmk.kmpnotifier.notification.NotificationImage
import com.mmk.kmpnotifier.notification.NotifierManager
import com.mmk.kmpnotifier.notification.PayloadData
import com.superCommerceCore.base.domain.CoreConstants
import com.superCommerceCore.util.Date
import com.superCommerceCore.util.toDateComponents
import kotlin.time.Clock
import platform.UIKit.UIApplication
import platform.UserNotifications.UNCalendarNotificationTrigger
import platform.UserNotifications.UNNotificationTrigger
import platform.UserNotifications.UNUserNotificationCenter

class NotificationManager(
    private val notificationCenter: UNUserNotificationCenter,
    private val notifier: NotifierManager,
) : INotificationManager, NotifierManager.Listener {

    private var onNewTokenListener: ((String) -> Unit)? = null
    private var onMessageNotificationListener: ((String?, String?, String?) -> Unit)? = null
    private var onDataNotificationListener: ((NotificationPayload) -> Unit)? = null
    private var onNotificationClickedListener: ((NotificationPayload) -> Unit)? = null

    init {
        notifier.addListener(this)
    }

    override fun onApplicationDidReceiveRemoteNotification(userInfo: Map<Any?, *>) {
        notifier.onApplicationDidReceiveRemoteNotification(userInfo)
    }

    override fun onNotificationTapped(userInfo: Map<Any?, *>) {
        val payload: Map<String, Any?> = userInfo.entries.associate { (key, value) ->
            key.toString() to value
        }
        onNotificationClickedListener?.invoke(payload)
    }

    override fun schedule(notification: Notification, date: Date) {
        val trigger = UNCalendarNotificationTrigger.triggerWithDateMatchingComponents(
            dateComponents = date.toDateComponents(),
            repeats = false,
        )
        show(notification = notification, trigger = trigger)
    }

    private fun show(notification: Notification, trigger: UNNotificationTrigger) {
        val notificationId = notification.id ?: Clock.System.now().toEpochMilliseconds().toInt()

        val extras = mapOf(
            CoreConstants.KEY_NOTIFICATION_ID to notificationId.toString(),
            CoreConstants.KEY_NOTIFICATION_ITEM_ID to notification.itemId.toString(),
            CoreConstants.KEY_NOTIFICATION_LIST_TYPE to notification.type.toString(),
            CoreConstants.KEY_NOTIFICATION_TITLE to notification.title,
        )
        val notificationImageUrl = if (!notification.image.isNullOrBlank()) {
            try {
                NotificationImage.Url(notification.image!!)
            } catch (e: Exception) {
                null
            }
        } else {
            null
        }

        notifier.getLocalNotifier().notify {
            id = notificationId
            title = notification.title
            body = notification.body.orEmpty()
            payloadData = extras
            image = notificationImageUrl
        }
    }

    override fun removeDelivered(id: Int) {
        notificationCenter.removeDeliveredNotificationsWithIdentifiers(listOf(id.toString()))
    }

    override fun removeAllDelivered() {
        notificationCenter.removeAllDeliveredNotifications()
    }

    override fun clearBadgeCount() {
        UIApplication.sharedApplication.applicationIconBadgeNumber = 0
    }

    override suspend fun getPushNotificationToken(): String? {
        return notifier.getPushNotifier().getToken()
    }

    override suspend fun deletePushNotificationToken() {
        notifier.getPushNotifier().deleteMyToken()
    }

    override suspend fun subscribeToTopic(topicName: String) {
        notifier.getPushNotifier().subscribeToTopic(topicName)
    }

    override suspend fun unSubscribeFromTopic(topicName: String) {
        notifier.getPushNotifier().unSubscribeFromTopic(topicName)
    }

    override fun onNewTokenListener(listener: (String) -> Unit) {
        onNewTokenListener = listener
    }

    override fun onReceiveMessageNotification(listener: (title: String?, body: String?, image: String?) -> Unit) {
        onMessageNotificationListener = listener
    }

    override fun onReceiveDataNotification(listener: (data: NotificationPayload) -> Unit) {
        onDataNotificationListener = listener
    }

    override fun onNotificationClicked(listener: (payload: NotificationPayload) -> Unit) {
        onNotificationClickedListener = listener
    }

    override fun onNewToken(token: String) {
        onNewTokenListener?.invoke(token)
    }

    override fun onPushNotification(title: String?, body: String?) {
        onMessageNotificationListener?.invoke(title, body, null)
    }

    override fun onPayloadData(data: PayloadData) {
        onDataNotificationListener?.invoke(data)
    }

    override fun onNotificationClicked(data: PayloadData) {
        onNotificationClickedListener?.invoke(data)
    }
}
