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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.compose.painterResource

@Composable
fun BottomSheetContainerWithAction(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    contentPadding: PaddingValues = PaddingValues(),
    toolbarContent: (@Composable ColumnScope.() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    // Container column
    Column(
        verticalArrangement = Arrangement.spacedBy(CoreTheme.spacings.paddingSmall),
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
        toolbarContent?.invoke(this)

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