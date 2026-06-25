package com.superCommerceCore.util.notificationManager

import android.content.Intent
import com.mmk.kmpnotifier.extensions.onCreateOrOnNewIntent
import com.mmk.kmpnotifier.notification.NotificationImage
import com.mmk.kmpnotifier.notification.NotifierManager
import com.mmk.kmpnotifier.notification.PayloadData
import com.superCommerceCore.base.domain.CoreConstants.KEY_NOTIFICATION_ID
import com.superCommerceCore.base.domain.CoreConstants.KEY_NOTIFICATION_IMAGE
import com.superCommerceCore.base.domain.CoreConstants.KEY_NOTIFICATION_ITEM_ID
import com.superCommerceCore.base.domain.CoreConstants.KEY_NOTIFICATION_LIST_TYPE
import com.superCommerceCore.base.domain.CoreConstants.KEY_NOTIFICATION_PRODUCT_ID
import com.superCommerceCore.base.domain.CoreConstants.KEY_NOTIFICATION_TITLE
import com.superCommerceCore.util.Date
import kotlin.time.Clock

class NotificationManager(
    private val notifier: NotifierManager,
) : INotificationManager, NotifierManager.Listener {

    private var onNewTokenListener: ((String) -> Unit)? = null
    private var onMessageNotificationListener: ((String?, String?, String?) -> Unit)? = null
    private var onDataNotificationListener: ((NotificationPayload) -> Unit)? = null
    private var onNotificationClickedListener: ((NotificationPayload) -> Unit)? = null

    init {
        notifier.addListener(this)
    }

    override fun show(notification: Notification) {
        val notificationId = notification.id ?: Clock.System.now().toEpochMilliseconds().toInt()

        val extras = mapOf(
            KEY_NOTIFICATION_ID to notificationId.toString(),
            KEY_NOTIFICATION_TITLE to notification.title,
            KEY_NOTIFICATION_IMAGE to notification.image.orEmpty(),
            KEY_NOTIFICATION_ITEM_ID to notification.itemId.toString(),
            KEY_NOTIFICATION_LIST_TYPE to notification.type.toString(),
            KEY_NOTIFICATION_PRODUCT_ID to notification.productId?.toString().orEmpty(),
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

    override fun onCreateOrOnNewIntent(intent: Intent?) {
        notifier.onCreateOrOnNewIntent(intent)
    }

    override fun schedule(notification: Notification, date: Date) {
        show(notification)
    }

    override fun removeDelivered(id: Int) {}

    override fun removeAllDelivered() {}

    override fun clearBadgeCount() {}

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
