package com.superCommerceCore.util.notificationManager

import android.app.PendingIntent
import androidx.core.app.NotificationCompat
import com.superCommerceCore.util.CommonImageResource
import com.superCommerceCore.util.CommonParcelable
import dev.icerock.moko.resources.ImageResource
import kotlinx.android.parcel.Parcelize

@Parcelize
actual data class Notification(
    actual val id: Int? = null,
    actual val title: String,
    actual val body: String? = null,
    actual val icon: CommonImageResource? = null,
    actual val image: String? = null,
    actual val itemId: Int?,
    actual val type: Int?,
    actual val productId: Int? = null,
    val autoCancel: Boolean = true,
    val channel: NotificationChannel? = null,
    val priority: Int = NotificationCompat.PRIORITY_DEFAULT,
    val defaults: Int = NotificationCompat.DEFAULT_VIBRATE,
    val pendingIntent: PendingIntent? = null,
) : CommonParcelable {

    actual companion object {
        actual fun new(
            id: Int?,
            title: String,
            body: String?,
            icon: ImageResource?,
            image: String?,
            itemId: Int?,
            type: Int?,
            productId: Int?,
        ) = Notification(
            id = id,
            title = title,
            body = body,
            icon = icon?.drawableResId,
            image = image,
            itemId = itemId,
            type = type,
            productId = productId,
        )
    }
}