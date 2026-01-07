package com.superCommerceCore.base.presentation.components.bottomSheets.boxContainer

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.bottomSheets.BottomSheetToolbar
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.compose.painterResource

@Composable
fun BottomSheetBoxContainer(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    title: String? = null,
    titleStyle: TextStyle = CoreTheme.typography.sheetTitle,
    startIcon: ImageVector? = Icons.Default.Close,
    endIcon: ImageVector? = Icons.Default.Close,
    endText: String? = null,
    showToolbarDivider: Boolean = true,
    isScrollable: Boolean = false,
    maxHeightFraction: Float = 0.9f,
    loadingFailed: Boolean = false,
    //main content padding
    topPaddingMainContnet: Dp = CoreTheme.spacings.screenPadding,
    bottomPaddingMainContnet: Dp = CoreTheme.spacings.screenPadding,
    startPaddingMainContnet: Dp = CoreTheme.spacings.screenPadding,
    endPaddingMainContnet: Dp = CoreTheme.spacings.screenPadding,
    //bottom content padding
    topPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    bottomPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    startPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    endPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    onStartIconClick: (() -> Unit)? = null,
    onEndIconClick: (() -> Unit)? = null,
    onEndTextClick: (() -> Unit)? = null,
    onRetryClick: (() -> Unit)? = null,
    bottomContent: @Composable () -> Unit = {},
    mainContent: @Composable ColumnScope.() -> Unit,
) {

    //check if scrollable
    val scrollModifier = if (isScrollable) {
        Modifier.verticalScroll(rememberScrollState())
    } else {
        Modifier
    }

    val mainModifier = Modifier
        .fillMaxWidth()
        .padding(
            start = startPaddingMainContnet,
            end = endPaddingMainContnet,
            top = topPaddingMainContnet +
                    CoreTheme.spacings.toolbarHeight,
            bottom = bottomPaddingMainContnet +
                    CoreTheme.spacings.toolbarHeight +
                    topPaddingBottomContent +
                    bottomPaddingBottomContent
        ).then(scrollModifier)

    val bottomModifier = Modifier.padding(
        top = topPaddingBottomContent,
        bottom = bottomPaddingBottomContent,
        start = startPaddingBottomContent,
        end = endPaddingBottomContent
    )

    // Container column
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight(maxHeightFraction)
            .then(modifier)
    ) {
        // show the bottom sheet drag handle
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = CoreTheme.spacings.paddingSmall)
        ) {
            Image(
                painter = painterResource(CoreMR.images.ic_bottom_sheet_drag),
                contentDescription = null,
                modifier = Modifier
                    .wrapContentHeight()
                    .align(Alignment.Center)
            )
        }

        // Render toolbar if required
        val showToolbar = title != null || startIcon != null || endIcon != null
        if (showToolbar) {
            BottomSheetToolbar(
                modifier = Modifier.fillMaxWidth(),
                title = title,
                titleStyle = titleStyle,
                startIcon = startIcon,
                endText = endText,
                onStartIconClick = onStartIconClick,
                endIcon = endIcon,
                onEndIconClick = onEndIconClick,
                onEndTextClick = onEndTextClick,
                showDivider = showToolbarDivider
            )
        }

        // Render content
        if (loadingFailed) {
            SheetFailedView(
                onClick = onRetryClick,
                mainModifier = mainModifier.align(Alignment.Center),
                bottomModifier = bottomModifier.align(Alignment.BottomCenter)
            )
        } else {
            //main content
            Column(
                modifier = mainModifier.align(Alignment.TopCenter),
                verticalArrangement = verticalArrangement,
                horizontalAlignment = horizontalAlignment
            ) {
                mainContent(this)
            }

            //bottom content
            Box(
                modifier = bottomModifier.align(Alignment.BottomCenter)
            ) {
                bottomContent()
            }
        }
    }
}