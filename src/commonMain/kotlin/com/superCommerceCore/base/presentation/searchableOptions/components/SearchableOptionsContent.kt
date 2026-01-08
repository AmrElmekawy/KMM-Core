package com.superCommerceCore.base.presentation.searchableOptions.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.bottomSheets.BottomSheetContainer
import com.superCommerceCore.base.presentation.components.inputFields.PrimaryTextInputField
import com.superCommerceCore.base.presentation.components.options.OptionsList
import com.superCommerceCore.base.presentation.searchableOptions.SearchableOptionsContract.Event
import com.superCommerceCore.base.presentation.searchableOptions.SearchableOptionsContract.State
import com.superCommerceCore.base.presentation.theme.CoreTheme
import dev.icerock.moko.resources.compose.stringResource

@Composable
fun SearchableOptionsContent(
    state: State,
    onEvent: (Event) -> Unit
) {
    BottomSheetContainer(
        startIcon = Icons.Default.Close,
        onStartIconClick = {
            onEvent(Event.CloseClicked)
        }
    ) {
        // Search field
        PrimaryTextInputField(
            text = state.searchText,
            placeholder = stringResource(CoreMR.strings.search_here),
            startIconVector = Icons.Default.Search,
            endIconVector = if (state.searchText.isNotEmpty()) Icons.Default.Close else null,
            imeAction = ImeAction.Done,
            keyboardActions = KeyboardActions.Default,
            onValueChange = {
                onEvent(Event.SearchTextChanged(it))
            },
            onEndIconClick = {
                onEvent(Event.ClearSearchClicked)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    PaddingValues(
                        horizontal = CoreTheme.spacings.paddingMedium,
                        vertical = CoreTheme.spacings.paddingSmall
                    )
                )
        )

        // Options list (filtered)
        OptionsList(
            modifier = Modifier.fillMaxWidth(),
            options = state.filteredOptions,
            onItemClick = {
                onEvent(Event.OptionItemClicked(it))
            }
        )
    }
}
