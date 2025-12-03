package com.superCommerceCore.base.presentation.components.containers.boxContainer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.components.containers.CoreColumn
import com.superCommerceCore.base.presentation.components.dividers.VerticalDivider
import com.superCommerceCore.base.presentation.globalState.ICoreGlobalState
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.isKeyboardVisible
import org.koin.compose.koinInject

@Composable
fun ScreenBox(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    //main content padding
    topPadding: Dp = CoreTheme.spacings.screenPadding,
    bottomPadding: Dp = CoreTheme.spacings.screenPadding,
    startPadding: Dp = CoreTheme.spacings.screenPadding,
    endPadding: Dp = CoreTheme.spacings.screenPadding,
    //bottom content padding
    topPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    bottomPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    startPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    endPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    enableSafeInsets: Boolean = true,
    isScrollable: Boolean = false,
    onScrolled: (() -> Unit)? = null,
    isRefreshable: Boolean = false,
    isRefreshing: Boolean = false,
    onRefresh: (() -> Unit)? = null,
    refreshIndicatorColor: Color = CoreTheme.colors.pullRefreshIndicator,
    refreshIndicatorBgColor: Color = CoreTheme.colors.pullRefreshIndicatorBackground,
    showBottomDivider: Boolean = false,
    toolbar: @Composable () -> Unit = {},
    topContent: (@Composable () -> Unit)? = null,
    mainContent: @Composable () -> Unit = {},
    bottomContent: @Composable () -> Unit = {},
) {
    // Prepare main objects
    val globalState = koinInject<ICoreGlobalState>()
    val isKeyboardVisible by isKeyboardVisible()
    val onScrolledHandler: () -> Unit = {
        onScrolled?.invoke()

        // TODO: When tap on input field the view is getting scrolled and keyboard is dismissed instatly
        // We need to fix tat issue first then enable dismiss event
//        // Dismiss keyboard if it's visible
//        if (isKeyboardVisible) {
//            globalState.dismissKeyboard()
//        }
    }

    // Container column
    SafeInsetsBox(
        modifier = modifier.fillMaxSize(),
        enableSafeInsets = enableSafeInsets,
        topPaddingBottomContent = topPaddingBottomContent,
        bottomPaddingBottomContent = bottomPaddingBottomContent,
        startPaddingBottomContent = startPaddingBottomContent,
        endPaddingBottomContent = endPaddingBottomContent,
        toolbar = {
            // Render toolbar
            toolbar()
        },
        mainContent = {
            // Then render content column
            CoreColumn(
                verticalArrangement = verticalArrangement,
                horizontalAlignment = horizontalAlignment,
                isScrollable = isScrollable,
                onScrolled = onScrolledHandler,
                isRefreshable = isRefreshable,
                isRefreshing = isRefreshing,
                onRefresh = onRefresh,
                refreshIndicatorColor = refreshIndicatorColor,
                refreshIndicatorBgColor = refreshIndicatorBgColor,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = startPadding)
                    .padding(end = endPadding)
            ) {
                // Render top content if required
                topContent?.invoke()

                // Top padding
                Spacer(
                    modifier = Modifier.height(topPadding)
                )

                // Render content
                mainContent.invoke()

                // Bottom padding
                Spacer(
                    modifier = Modifier.height(bottomPadding)
                )
            }
        },
        bottomContent = {
            Column(
                verticalArrangement = Arrangement.spacedBy(CoreTheme.spacings.spacing16),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (showBottomDivider)
                    VerticalDivider()

                // Render bottom content
                bottomContent()
            }
        }
    )
}