package com.superCommerceCore.base.presentation.components.dialogs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.superCommerceCore.base.presentation.components.buttons.PrimaryFilledButton
import com.superCommerceCore.base.presentation.components.buttons.PrimaryStrokedButton
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.compose.stringResource

@Composable
fun MessageConfirmationDialog(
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
    ) {
        // Container column
        Column(
            horizontalAlignment = Alignment.End,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Render body text
            Text(
                text = body.orEmpty(),
                textAlign = TextAlign.Center,
                color = bodyTextColor,
                style = bodyTextStyle,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = msgSpacing)
            )

            // Render buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(buttonsSpacings),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(buttonsPadding)
            ) {
                // Negative button
                PrimaryStrokedButton(
                    text = negativeButtonText ?: stringResource(CoreMR.strings.cancel),
                    isSmall = true,
                    onClick = {
                        onNegativeClick?.invoke()
                    },
                    modifier = Modifier.weight(1f)
                )

                // Positive button
                PrimaryFilledButton(
                    backgroundColor = MaterialTheme.colorScheme.primary,
                    text = positiveButtonText ?: stringResource(CoreMR.strings.confirm),
                    isSmall = true,
                    onClick = {
                        onPositiveClick?.invoke()
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}