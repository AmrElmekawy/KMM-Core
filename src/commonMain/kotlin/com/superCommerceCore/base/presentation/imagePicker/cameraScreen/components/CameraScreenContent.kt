package com.superCommerceCore.base.presentation.imagePicker.cameraScreen.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
//import com.preat.peekaboo.ui.camera.CameraMode
//import com.preat.peekaboo.ui.camera.PeekabooCamera
//import com.preat.peekaboo.ui.camera.rememberPeekabooCameraState
import com.superCommerceApp.app.CoreMR
import com.superCommerceCore.base.presentation.imagePicker.cameraScreen.CameraScreenContract.Event
import com.superCommerceCore.base.presentation.imagePicker.cameraScreen.CameraScreenContract.State
import com.superCommerceCore.base.presentation.theme.CoreTheme
import com.superCommerceCore.util.extensions.noRippleClickable
import dev.icerock.moko.resources.compose.painterResource

@Composable
internal fun CameraScreenContent(
    state: State,
    onEvent: (Event) -> Unit,
) {
//
//    val cameraState = rememberPeekabooCameraState(
//        initialCameraMode = CameraMode.Back,
//        onCapture = { onEvent(Event.CaptureImageResult(it)) },
//    )

    // init shape
    val shape = CoreTheme.shapes.circle

    // Container column
    Box(modifier = Modifier.fillMaxSize()) {

        // show the camera view
//        PeekabooCamera(
//            modifier = Modifier.fillMaxSize(),
//            state = cameraState,
//            permissionDeniedContent = {
//                PermissionDenied(modifier = Modifier.fillMaxSize())
//            }
//        )

        // show the actions
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 36.dp)
        ) {
            // handle the capture action
            Image(
                painter = painterResource(CoreMR.images.ic_capture),
                contentDescription = "capture",
                modifier = Modifier
                    .size(52.dp)
                    .align(Alignment.BottomCenter)
                    .noRippleClickable {
//                        cameraState.capture()
                    }
            )

            // show the close button
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(shape)
                    .background(
                        shape = shape,
                        color = CoreTheme.colors.white
                    )
                    .align(Alignment.TopStart)
            ) {
                Image(
                    painter = painterResource(CoreMR.images.ic_close),
                    contentDescription = "back",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(24.dp)
                        .align(Alignment.Center)
                        .noRippleClickable {
                            onEvent(Event.BackClicked)
                        }
                )
            }
        }
    }
}

@Composable
fun PermissionDenied(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.background(color = MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(
            painter = painterResource(CoreMR.images.ic_error),
            contentDescription = "Warning Icon",
            tint = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Please grant the camera permission!",
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
        )
    }
}
