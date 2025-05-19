package com.superCommerceCore.util.notificationManager

import com.superCommerceCore.util.CommonImageResource
import dev.icerock.moko.resources.ImageResource

actual data class Notification(
    actual val id: Int? = null,
    actual val title: String,
    actual val body: String? = null,
    actual val icon: CommonImageResource? = null,
    actual val image: String? = null,
    actual val itemId: Int?,
    actual val type: Int?,
    actual val productId: Int? ,
) {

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
        ) = com.superCommerceCore.util.notificationManager.Notification(
            id = id,
            title = title,
            body = body,
            icon = icon,
            image = image,
            itemId = itemId,
            type = type,
            productId = productId,
        )
    }
}