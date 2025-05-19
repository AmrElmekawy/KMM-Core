package com.superCommerceCore.base.presentation.components.dialogs

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.superCommerceCore.base.presentation.components.images.AppImage
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.noRippleClickable
import com.superCommerceCore.util.extensions.tintIfNotNull

@Composable
fun PopupAdsDialog(
    isCancellable: Boolean = true,
    icon: String? = null,
    onDismiss: (() -> Unit)? = null,
    onAdsClick: () -> Unit
) {
    val shape = RoundedCornerShape(CoreTheme.spacings.spacing50)

    // Render app dialog
    AppDialog(
        modifier = Modifier.size(CoreTheme.spacings.spacing350),
        showToolbar = false,
        onDismiss = onDismiss,
        isCancellable = isCancellable,
        contentPadding = PaddingValues(0.dp),
    ) {
        Box {
            //render icon
            AppImage(
                url = icon,
                modifier = Modifier.fillMaxSize().align(Alignment.Center)
                    .noRippleClickable(onClick = onAdsClick)
            )

            //close button
            Image(
                imageVector = Icons.Filled.Close,
                contentDescription = null,
                colorFilter = tintIfNotNull(CoreTheme.colors.black),
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(CoreTheme.spacings.popupSpacingLarge)
                    .padding(end = CoreTheme.spacings.paddingMedium, top = CoreTheme.spacings.paddingMedium)
                    .background(CoreTheme.colors.white, shape = shape)
                    .noRippleClickable(onClick = onDismiss)
            )
        }
    }
}