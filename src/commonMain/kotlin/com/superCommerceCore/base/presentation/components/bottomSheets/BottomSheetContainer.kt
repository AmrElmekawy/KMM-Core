package com.superCommerceCore.base.presentation.components.bottomSheets

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.compose.painterResource

@Composable
fun BottomSheetContainer(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    title: String? = null,
    titleStyle: TextStyle = CoreTheme.typography.sheetTitle,
    startIcon: ImageVector? = Icons.Default.Close,
    onStartIconClick: (() -> Unit)? = null,
    endIcon: ImageVector? = null,
    endText: String? = null,
    onEndIconClick: (() -> Unit)? = null,
    onEndTextClick: (() -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(),
    showToolbarDivider: Boolean = true,
    content: @Composable ColumnScope.() -> Unit
) {
    // Container column
    Column(
        modifier = Modifier
            .fillMaxWidth()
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
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(contentPadding),
            verticalArrangement = verticalArrangement,
            horizontalAlignment = horizontalAlignment
        ) {
            content(this)
        }
    }
}