package com.superCommerceCore.util.notificationManager

import com.superCommerceCore.util.CommonParcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class NotificationChannel(
    val id: String,
    val name: String,
) : CommonParcelable