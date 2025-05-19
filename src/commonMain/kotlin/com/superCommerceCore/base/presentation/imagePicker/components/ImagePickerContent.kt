package com.superCommerceCore.base.presentation.imagePicker.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.runtime.Composable
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.components.bottomSheets.BottomSheetContainer
import com.superCommerceCore.base.presentation.components.options.OptionItem
import com.superCommerceCore.base.presentation.imagePicker.ImagePickerContract.Event
import com.superCommerceCore.base.presentation.imagePicker.ImagePickerContract.State
import com.superCommerceCore.base.presentation.options.models.OptionUIModel
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.asCommon
import dev.icerock.moko.resources.compose.stringResource

@Composable
fun ImagePickerContent(
    state: State,
    onEvent: (Event) -> Unit
) {
    // Bottom sheet container
    BottomSheetContainer(
        startIcon = Icons.Default.Close,
        onStartIconClick = {
            onEvent(Event.CloseClicked)
        }
    ) {
        // Render gallery option if required
        if (state.allowGallery) {
            OptionItem(
                option = OptionUIModel(
                    title = stringResource(CoreMR.strings.choose_from_library),
                    icon = CoreMR.images.ic_photo_library.asCommon()
                ),
                onClick = {
                    onEvent(Event.PickFromGalleryClicked)
                }
            )
        }

        // Render camera option if required
        if (state.allowCamera) {
            OptionItem(
                option = OptionUIModel(
                    title = stringResource(CoreMR.strings.take_photo),
                    icon = CoreMR.images.ic_camera.asCommon()
                ),
                onClick = {
                    onEvent(Event.CaptureUsingCameraClicked)
                }
            )
        }

        // Render delete option if required
        if (state.showDeleteAction) {
            OptionItem(
                option = OptionUIModel(
                    title = stringResource(CoreMR.strings.remove_current_photo),
                    icon = CoreMR.images.ic_delete.asCommon(),
                    color = CoreTheme.colors.danger.value
                ),
                onClick = {
                    onEvent(Event.DeleteCurrentPhotoClicked)
                }
            )
        }
    }
}