package  com.superCommerceCore.base.presentation.components.containers

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.toolbar.SecondaryToolbar

@Composable
fun SecondaryToolbarScreenLazyColumn(
    modifier: Modifier = Modifier,
    verticalArrangement: Arrangement.Vertical = Arrangement.Top,
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    title: String = "",
    showBack: Boolean = false,
    onBackClick: () -> Unit = {},
    showClose: Boolean = false,
    onCloseClick: () -> Unit = {},
    showToolbarDivider: Boolean = false,
    isScrollable: Boolean = false,
    contentPadding: PaddingValues = PaddingValues(),
    content: LazyListScope.() -> Unit,
) {
    // Prepare content modifier
    val contentModifier = if (isScrollable) {
        Modifier.verticalScroll(rememberScrollState())
    } else {
        Modifier
    }

    // Prepare other stuff
    val startIcon = if (showClose) CoreMR.images.ic_arrow_back else CoreMR.images.ic_arrow_back
    val showStartIcon = showBack || showClose
    val onStartIconClick = if (showClose) onCloseClick else onBackClick

    // Container column
    Column(
        verticalArrangement = verticalArrangement,
        horizontalAlignment = horizontalAlignment,
        modifier = modifier.fillMaxSize()
    ) {
        // App bar
        SecondaryToolbar(
            title = title,
            startIcon = startIcon,
            showStartIcon = showStartIcon,
            onStartIconClick = onStartIconClick,
            showEndIcon = false,
            showDivider = showToolbarDivider
        )

        // Render content
        LazyColumn(
            modifier = contentModifier.weight(1f),
            contentPadding = contentPadding
        ) {
            content()
        }
    }
}