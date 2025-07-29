package com.superCommerceCore.base.presentation.components.dialogs.datePicker

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.buttons.PrimaryFilledButton
import com.superCommerceCore.base.presentation.components.dialogs.AppDialog
import com.superCommerceCore.base.presentation.components.wheelPicker.SelectorProperties
import com.superCommerceCore.base.presentation.components.wheelPicker.WheelPickerDefaults
import com.superCommerceCore.base.presentation.components.wheelPicker.datetime.CYBER_ERA
import com.superCommerceCore.base.presentation.components.wheelPicker.datetime.EPOCH
import com.superCommerceCore.base.presentation.components.wheelPicker.datetime.WheelDatePicker
import com.superCommerceCore.base.presentation.components.wheelPicker.datetime.now
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.getScreenSize
import com.superCommerceCore.util.extensions.toDp
import dev.icerock.moko.resources.compose.stringResource
import kotlinx.datetime.LocalDate

@Composable
fun DatePickerDialog(
    modifier: Modifier = Modifier,
    locale: String,
    isCancellable: Boolean = true,
    selectedDate: LocalDate? = null,
    minDate: LocalDate? = null,
    maxDate: LocalDate? = null,
    rowCount: Int = 5,
    selectorProperties: SelectorProperties = WheelPickerDefaults.selectorProperties(),
    onDatePicked: (LocalDate) -> Unit,
    onDismiss: () -> Unit = {},
    okButtonPaddingHorizontal: PaddingValues = PaddingValues(horizontal = CoreTheme.spacings.datePickerDialogOkBtnPaddingHorizontal),
    okButtonPaddingTop: PaddingValues = PaddingValues(horizontal = CoreTheme.spacings.datePickerDialogOkBtnPaddingTop),
    wheelHeight: Dp = CoreTheme.spacings.datePickerDialogWheelHeight,
    pickerPadding: Dp = CoreTheme.spacings.datePickerDialogPadding,
    padding: PaddingValues = PaddingValues(
        vertical = CoreTheme.spacings.datePickerDialogPaddingVertical,
        horizontal = CoreTheme.spacings.datePickerDialogPaddingHorizontal
    )
) {
    var currentDate by remember {
        mutableStateOf(selectedDate)
    }

    // Prepare ok click handler
    fun handleOkClick() {
        // Check if no selected date
        if (currentDate == null) {
            onDismiss.invoke()
            return
        }

        // Everything is ok
        onDatePicked.invoke(currentDate!!)
    }

    // Render app dialog
    AppDialog(
        modifier = modifier,
        onDismiss = onDismiss,
        isCancellable = isCancellable,
        showToolbar = false,
        contentPadding = padding
    ) {
        // Container column
        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Render date picker
            WheelDatePicker(
                locale = locale,
                rowCount = rowCount,
                startDate = currentDate ?: LocalDate.now(),
                minDate = minDate ?: LocalDate.EPOCH,
                maxDate = maxDate ?: LocalDate.CYBER_ERA,
                selectorProperties = selectorProperties,
                onSnappedDate = { localDate ->
                    currentDate = localDate
                },
                size = DpSize(
                    getScreenSize().first.toDp() - pickerPadding,
                    wheelHeight
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(wheelHeight)
            )

            // Ok button
            PrimaryFilledButton(
                backgroundColor = MaterialTheme.colorScheme.primary,
                text = stringResource(CoreMR.strings.ok),
                onClick = ::handleOkClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(okButtonPaddingTop)
                    .padding(okButtonPaddingHorizontal)
            )
        }
    }
}