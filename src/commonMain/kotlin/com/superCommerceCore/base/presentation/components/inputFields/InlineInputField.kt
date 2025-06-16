package com.superCommerceCore.base.presentation.components.inputFields

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import com.superCommerceCore.base.presentation.theme.CoreTheme

@Composable
fun InlineInputField(
    modifier: Modifier = Modifier,
    text: String,
    placeholder: String,
    keyboardType: KeyboardType = KeyboardType.Text,
    verticalAlignment: Alignment.Vertical = Alignment.Top,
    fieldAlignment: Alignment = Alignment.Center,
    imeAction: ImeAction = ImeAction.Done,
    focused: Boolean = false,
    textColor: Color = CoreTheme.colors.inlineInputField.textColor,
    textStyle: TextStyle = CoreTheme.typography.inlineInputFieldTextStyle.copy(color = textColor),
    placeholderTextColor: Color = CoreTheme.colors.inlineInputField.placeholderColor,
    capitalization: KeyboardCapitalization = KeyboardCapitalization.Sentences,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    readOnly: Boolean = false,
    enabled: Boolean = true,
    maxLines: Int = Int.MAX_VALUE,
    onValueChange: (String) -> Unit,
) {
    val focusRequester = remember { FocusRequester() }
    val defaultModifier = if (focused) Modifier.focusRequester(focusRequester) else Modifier

    var textFieldValueState by remember {
        mutableStateOf(
            TextFieldValue(
                text = text, selection = TextRange(text.length)
            )
        )
    }
    if (textFieldValueState.text != text) {
        textFieldValueState = TextFieldValue(
            text = text, selection = TextRange(text.length)
        )
    }

    Box(modifier = modifier) {
        BasicTextField(
            modifier = defaultModifier
                .align(fieldAlignment)
                .background(color = Color.Transparent),
            value = textFieldValueState,
            onValueChange = {
                onValueChange(it.text)
                textFieldValueState = it
            },
            enabled = enabled,
            textStyle = textStyle,
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType, imeAction = imeAction, capitalization = capitalization
            ),
            visualTransformation = visualTransformation,
            keyboardActions = keyboardActions,
            readOnly = readOnly,
            maxLines = maxLines,
            decorationBox = { innerTextField ->
                innerTextField()
                if (text.isEmpty()) {
                    Row(
                        modifier = Modifier,
                        verticalAlignment = verticalAlignment
                    ) {
                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            textAlign = TextAlign.Start,
                            text = placeholder,
                            style = textStyle,
                            maxLines = maxLines,
                            color = placeholderTextColor
                        )
                    }
                }
            },
        )
    }
    if (focused) LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }
}

class FontsTransformation(private val textStyle: TextStyle) : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        return TransformedText(
            buildAnnotatedStringWithFonts(text.toString(), textStyle),
            OffsetMapping.Identity
        )
    }
}

fun buildAnnotatedStringWithFonts(
    text: String,
    textStyle: TextStyle,
): AnnotatedString {
    val words: List<String> = text.split("\\s+".toRegex())// splits by whitespace

    val builder = AnnotatedString.Builder()
    // loop the words list and check if contains # or @ to make it bold else it shall be normal font
    words.forEachIndexed { index, word ->
        builder.withStyle(
            style =
                if (word.startsWith("@") || word.startsWith("#")) {
                    textStyle.copy(fontWeight = FontWeight.ExtraBold).toSpanStyle()
                } else {
                    textStyle.toSpanStyle()
                }
        ) {
            // append each word
            append(word)
            if (index < words.lastIndex)
                append(" ")
        }
    }
    return builder.toAnnotatedString()
}