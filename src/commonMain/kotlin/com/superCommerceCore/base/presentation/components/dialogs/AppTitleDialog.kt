package com.superCommerceCore.base.presentation.components.dialogs

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.superCommerceCore.base.presentation.theme.CoreTheme

@Composable
fun AppTitleDialog(
    modifier: Modifier = Modifier,
    showToolbar: Boolean = false,
    title: String? = null,
    titleTextAlign: TextAlign = TextAlign.Start,
    isCancellable: Boolean = true,
    onDismiss: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(CoreTheme.spacings.appDialogContentPadding),
    containerPadding: PaddingValues = PaddingValues(CoreTheme.spacings.appDialogContainerPadding),
    shape: RoundedCornerShape = CoreTheme.shapes.appDialogShape,
    containerBackground: Color = CoreTheme.colors.appDialog.containerBgColor,
    content: @Composable () -> Unit
) {
    // Render dialog
    Dialog(
        onDismissRequest = {
            if (isCancellable) {
                onDismiss?.invoke()
            }
        },
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
        ),
    ) {
        // Container column
        Column(
            modifier = modifier
                .padding(containerPadding)
                .clip(shape)
                .background(containerBackground)
        ) {
            // Render toolbar if required
            if (showToolbar) {
                DialogTitleToolbar(
                    title = title,
                    titleTextAlign = titleTextAlign,
                    showClose = isCancellable,
                    onCloseClicked = {
                        onDismiss?.invoke()
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Render content
            Box(
                modifier = Modifier.padding(contentPadding)
            ) {
                content()
            }
        }
    }
}