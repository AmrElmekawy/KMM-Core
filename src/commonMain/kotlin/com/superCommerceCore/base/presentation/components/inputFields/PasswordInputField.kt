package com.superCommerceCore.base.presentation.components.inputFields

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.Dp

@Composable
fun PasswordInputField(
    modifier: Modifier = Modifier,
    text: String,
    label: String,
    placeholder: String,
    imeAction: ImeAction,
    error: String?,
    placeholderTextColor: Color,
    unFocusedBorderColor: Color,
    focusedBorderColor: Color,
    textColor: Color,
    textStyle: TextStyle,
    placeholderTextStyle: TextStyle,
    labelTextStyle: TextStyle,
    labelTextColor: Color,
    activePasswordIcon: Painter? = null,
    inActivePasswordIcon: Painter? = null,
    endIconSize: Dp,
    onValueChange: (String) -> Unit,
) {

    // Prepare value state of show or hide password
    var showPassword by remember { mutableStateOf(false) }

    val passwordIcon = if (showPassword) {
        activePasswordIcon
    } else {
        inActivePasswordIcon
    }

    //Show or hide new password behavior
    val passwordVisualTransformation = if (showPassword) {
        VisualTransformation.None
    } else {
        PasswordVisualTransformation()
    }

    TertiaryTextInputField(
        modifier = modifier,
        text = text,
        label = label,
        placeholder = placeholder,
        visualTransformation = passwordVisualTransformation,
        imeAction = imeAction,
        error = error,
        placeholderTextColor = placeholderTextColor,
        unFocusedBorderColor = unFocusedBorderColor,
        focusedBorderColor = focusedBorderColor,
        textColor = textColor,
        textStyle = textStyle,
        placeholderTextStyle = placeholderTextStyle,
        labelTextStyle = labelTextStyle,
        labelTextColor = labelTextColor,
        endIconPainter = passwordIcon,
        endIconSize = endIconSize,
        onValueChange = onValueChange,
        onEndIconClick = {
            showPassword = !showPassword
        },
    )
}