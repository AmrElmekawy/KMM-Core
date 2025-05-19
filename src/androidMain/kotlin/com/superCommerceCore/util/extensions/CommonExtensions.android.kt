package com.superCommerceCore.util.extensions

import dev.icerock.moko.resources.AssetResource
import java.util.UUID

actual fun randomUUID() = UUID.randomUUID().toString()

fun AssetResource.getAbsolutePath() = "file:///android_asset/$path"
