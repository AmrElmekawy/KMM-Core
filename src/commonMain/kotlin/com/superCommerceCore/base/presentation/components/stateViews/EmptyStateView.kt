package com.superCommerceCore.base.presentation.components.stateViews

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.buttons.PrimaryFilledButton
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.fillMaxWidthIf
import com.superCommerceCore.util.extensions.widthIf
import dev.icerock.moko.resources.ImageResource
import dev.icerock.moko.resources.StringResource
import dev.icerock.moko.resources.compose.painterResource
import dev.icerock.moko.resources.compose.stringResource

@Composable
fun EmptyStateView(
    modifier: Modifier = Modifier,
    // TODO will need to add the missing resources
    icon: ImageResource? = CoreMR.images.ic_error,
    iconSize: Dp = CoreTheme.spacings.genericListNoDataViewIconSize,
    title: StringResource? = CoreMR.strings.no_results,
    titleStyle: TextStyle = CoreTheme.typography.toolbarTitleStyle,
    subTitle: StringResource? = null,
    actionTitle: StringResource? = null,
    onActionClick: (() -> Unit)? = null,
    isActionBtnFullWidth: Boolean = false,
    actionBtnWidth: Dp? = null,
) {
    val actualBtnWidth = actionBtnWidth ?: CoreTheme.spacings.genericListEmptyViewActionBtnWidth

    // Container column
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Render icon if possible
        if (icon != null)
            Image(
                painter = painterResource(icon),
                contentDescription = "Empty view icon",
                modifier = Modifier.size(iconSize)
            )

        // Render title if possible
        if (title != null) {
            Text(
                text = stringResource(title),
                style = titleStyle,
                color = CoreTheme.colors.secondary,
                modifier = Modifier.padding(
                    top = CoreTheme.spacings.paddingXLarge
                )
            )
        }

        // Render subtitle if possible
        if (subTitle != null) {
            Text(
                text = stringResource(subTitle),
                style = CoreTheme.typography.successDialogBodyTextStyle,
                color = CoreTheme.colors.tertiary,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = CoreTheme.spacings.paddingSmall)
            )
        }

        // Render action if possible
        if (actionTitle != null) {
            PrimaryFilledButton(
                backgroundColor = MaterialTheme.colorScheme.primary,
                text = stringResource(actionTitle),
                onClick = {
                    onActionClick?.invoke()
                },
                modifier = Modifier
                    .fillMaxWidthIf(isActionBtnFullWidth)
                    .widthIf(
                        condition = isActionBtnFullWidth.not(),
                        width = actualBtnWidth
                    )
                    .padding(top = CoreTheme.spacings.paddingXLarge)
                    .padding(horizontal = CoreTheme.spacings.paddingLarge)
            )
        }
    }
}