package com.superCommerceCore.base.presentation.components.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.buttons.PrimaryTextButton
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.compose.stringResource

@Composable
fun ConfirmationDialog(
    modifier: Modifier = Modifier,
    isCancellable: Boolean = true,
    title: String? = null,
    body: String? = null,
    positiveButtonText: String? = null,
    negativeButtonText: String? = null,
    onPositiveClick: (() -> Unit)? = null,
    onNegativeClick: (() -> Unit)? = null,
    onDismiss: (() -> Unit)? = null,
    bodyTextStyle: TextStyle = CoreTheme.typography.confirmationDialogBodyTextStyle,
    bodyTextColor: Color = CoreTheme.colors.confirmationDialog.bodyTextColor,
    positiveButtonTextColor: Color = CoreTheme.colors.confirmationDialog.confirmActionTextColor,
    negativeButtonTextColor: Color = CoreTheme.colors.confirmationDialog.cancelActionTextColor,
    noTitlePadding: Dp = CoreTheme.spacings.confirmationDialogNoTitlePadding,
    titlePadding: Dp = CoreTheme.spacings.confirmationDialogTitlePadding,
    buttonsSpacings: Dp = CoreTheme.spacings.confirmationDialogButtonsSpacings,
    buttonsPadding: PaddingValues = PaddingValues(top = CoreTheme.spacings.confirmationDialogButtonsTopPadding)
) {
    // Prepare spacings
    val msgSpacing = if (title?.isNotEmpty() == true)
        titlePadding
    else
        noTitlePadding

    // Render app dialog
    AppTitleDialog(
        modifier = modifier,
        title = title,
        showToolbar = true,
        onDismiss = onDismiss,
        isCancellable = isCancellable,
        containerPadding = PaddingValues(
            horizontal = CoreTheme.spacings.paddingMedium,
            vertical = CoreTheme.spacings.paddingLarge
        )
    ) {
        // Container column
        Column(
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(CoreTheme.spacings.popupSpacingMedium),
            modifier = Modifier.fillMaxWidth()
        ) {
            // Render body text
            Text(
                text = body.orEmpty(),
                textAlign = TextAlign.Start,
                color = bodyTextColor,
                style = bodyTextStyle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = msgSpacing)
            )

            // Render buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(
                    buttonsSpacings,
                    alignment = Alignment.End
                )
            ) {
                // Negative button
                PrimaryTextButton(
                    modifier = Modifier.wrapContentSize(),
                    text = negativeButtonText ?: stringResource(CoreMR.strings.cancel),
                    textStyle = MaterialTheme.typography.labelLarge,
                    color = negativeButtonTextColor,
                    onClick = {
                        onNegativeClick?.invoke()
                    }
                )

                // Positive button
                PrimaryTextButton(
                    modifier = Modifier.wrapContentSize(),
                    text = positiveButtonText ?: stringResource(CoreMR.strings.confirm),
                    textStyle = MaterialTheme.typography.labelLarge,
                    color = positiveButtonTextColor,
                    onClick = {
                        onPositiveClick?.invoke()
                    },
                )
            }
        }
    }
}
