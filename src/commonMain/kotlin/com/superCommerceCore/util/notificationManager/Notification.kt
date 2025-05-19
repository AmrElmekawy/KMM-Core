package com.superCommerceCore.util.notificationManager

import com.superCommerceCore.util.CommonImageResource
import dev.icerock.moko.resources.ImageResource

expect class Notification {
    val id: Int?
    val title: String
    val body: String?
    val icon: CommonImageResource?
    val image: String?
    val itemId: Int?
    val type: Int?
    val productId: Int?

    companion object {
        fun new(
            id: Int? = null,
            title: String,
            body: String? = null,
            icon: ImageResource? = null,
            image: String? = null,
            itemId: Int? = null,
            type: Int? = null,
            productId: Int? = null,
        ): Notification
    }
}