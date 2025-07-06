package com.superCommerceCore.base.presentation.components.containers.boxContainer

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.isGesturesNavBarEnabled

@Composable
fun SafeInsetsBox(
    modifier: Modifier = Modifier,
    enableSafeInsets: Boolean = true,
    topPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    bottomPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    startPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    endPaddingBottomContent: Dp = CoreTheme.spacings.noSpacing,
    toolbar: @Composable () -> Unit,
    mainContent: @Composable ColumnScope.() -> Unit,
    bottomContent: @Composable () -> Unit = {},
) {
    // Prepare status bars modifier
    val statusBarsModifier = if (enableSafeInsets) {
        Modifier.windowInsetsPadding(WindowInsets.statusBars)
    } else {
        Modifier
    }

    // Prepare nav bars modifier
    val navBarsModifier = if (enableSafeInsets && isGesturesNavBarEnabled().not()) {
        Modifier.windowInsetsPadding(WindowInsets.navigationBars)
    } else {
        Modifier
    }

    // Prepare safe drawing modifier
    val safeDrawingModifier = if (enableSafeInsets) {
        Modifier.windowInsetsPadding(WindowInsets.safeDrawing)
    } else {
        Modifier
    }

    // Render outer box that will respect status and nav bars
    Box(
        modifier = modifier
            .then(statusBarsModifier)
            .then(navBarsModifier)
    ) {
        Box(modifier = Modifier.align(Alignment.TopCenter)) {
            toolbar()
        }

        // Render inner column that will respect ime padding
        Column(
            modifier = Modifier
                .then(safeDrawingModifier)
                .windowInsetsPadding(WindowInsets.ime)
                .align(Alignment.Center)
                .padding(
                    top = CoreTheme.spacings.toolbarHeight,
                    bottom = CoreTheme.spacings.toolbarHeight +
                            topPaddingBottomContent +
                            bottomPaddingBottomContent
                )
        ) {
            // Then render content
            mainContent.invoke(this)
        }

        Box(
            modifier = Modifier.align(Alignment.BottomCenter)
                .then(safeDrawingModifier)
                .windowInsetsPadding(WindowInsets.ime)
                .padding(
                    top = topPaddingBottomContent,
                    bottom = bottomPaddingBottomContent,
                    start = startPaddingBottomContent,
                    end = endPaddingBottomContent
                )
        ) {
            bottomContent()
        }
    }
}