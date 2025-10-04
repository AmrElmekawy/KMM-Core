package com.superCommerceCore.base.presentation.components.bottomSheets.boxContainer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.buttons.PrimaryFilledButton
import com.superCommerceCore.base.presentation.components.dividers.VerticalDivider
import com.superCommerceCore.base.presentation.theme.CoreTheme.spacings
import dev.icerock.moko.resources.compose.stringResource

@Composable
fun SheetFailedView(
    mainModifier: Modifier = Modifier,
    bottomModifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
) {
        Column(
            modifier = mainModifier,
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(spacings.spacing16)
        ) {
            //error message title
            Text(
                text = stringResource(CoreMR.strings.oops),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.wrapContentSize()
            )

            //error message content
            Text(
                text = stringResource(CoreMR.strings.error_occured),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }

        Column(
            modifier = bottomModifier,
            verticalArrangement = Arrangement.spacedBy(spacings.spacing16)
        ) {
            if (onClick != null) {
                // show the divider
                VerticalDivider(modifier = Modifier.fillMaxWidth())

                PrimaryFilledButton(
                    text = stringResource(CoreMR.strings.retry),
                    onClick = onClick,
                    backgroundColor = MaterialTheme.colorScheme.primary,
                    textStyle = MaterialTheme.typography.labelLarge,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
}