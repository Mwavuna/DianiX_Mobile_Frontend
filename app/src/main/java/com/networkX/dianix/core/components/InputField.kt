package com.networkX.dianix.core.components


import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.outlined.Web
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class InputType {
    PASSWORD,
    EMAIL,
    IP_ADDRESS,
    TEXT
}

@Composable
fun InputField(
    type: InputType,
    onValueChange: (String) -> Unit,
    placeholder: String,
    value: String,
    label: String,
    autoFocus: Boolean,
    modifier: Modifier = Modifier,
    errorMessages: List<String>? = emptyList(),
    hasBeenTouched: Boolean = false
) {

    /**
     *
     *
     * States and variable declarations
     *
     *
     */

    val keyboardType: KeyboardType = when (type) {
        InputType.PASSWORD -> KeyboardType.Password
        InputType.IP_ADDRESS -> KeyboardType.Number
        InputType.EMAIL -> KeyboardType.Email
        InputType.TEXT -> KeyboardType.Text
    }

    var isFocused by rememberSaveable {
        mutableStateOf(false)
    }
    var isPasswordVisible by rememberSaveable(label) {
        mutableStateOf(false)
    }

    val hasError = !errorMessages.isNullOrEmpty()

    /**
     * VisualTransformation controls appearance of input value eg * for password
     */

    val visualTransformation: VisualTransformation =
        if (type == InputType.PASSWORD && !isPasswordVisible)
            PasswordVisualTransformation('*')
        else
            VisualTransformation.None

    /**
     * Focus requester helps to ask for permission to gain focus
     *
     * Focus manager controls the focus behavior of the input fields
     *
     */
    val focusRequester: FocusRequester = remember { FocusRequester() }
    val focusManager: FocusManager = LocalFocusManager.current

    /**
     *
     * KeyboardActions control cursor behavior using keyboard
     *
     */
    val keyboardActions = KeyboardActions(
        onNext = { focusManager.moveFocus(focusDirection = FocusDirection.Down) },
        onDone = { focusManager.clearFocus() }
    )

    /**
     * ImeActions control how the arrow appears on the keyboard
     */
    val imeAction: ImeAction = if (type == InputType.PASSWORD) ImeAction.Done else ImeAction.Next


    /**
     * KeyboardActions controls the whole appearance of the keyboard
     */

    val keyboardOptions = KeyboardOptions(
        keyboardType = keyboardType,
        imeAction = imeAction
    )


    val borderWidth: Dp by animateDpAsState(
        targetValue = if (isFocused) {
            4.dp
        } else {
            2.dp
        },
        label = "BorderWidthAnimation"

    )

    val borderColor: Color by animateColorAsState(
        targetValue = when {
            hasError -> MaterialTheme.colorScheme.error
            isFocused -> MaterialTheme.colorScheme.primary
            else -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f)
        },
        label = "BorderColorAnimation"
    )

    val cursorBrush = SolidColor(value = MaterialTheme.colorScheme.primary)

    val iconTint: Color by animateColorAsState(
        if (isFocused)
            MaterialTheme.colorScheme.primary
        else
            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
    )



    val textStyle = TextStyle(
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 14.sp
    )



    LaunchedEffect(autoFocus) {
        if (autoFocus) focusRequester.requestFocus()
    }

    /**
     * InnerTextField composable to fix padding and sizing problems of BasicTextFields
     */
    @Composable
    fun ColumnScope.innerTextFieldComposable(
        innerTextField: @Composable () -> Unit
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
//                .weight(1f)
                .height(48.dp)
                .border(
                    borderWidth,
                    borderColor,
                    MaterialTheme.shapes.large
                ) // var(--radius) -> 10.dp
                .background(
                    // Drawing directly from our custom extended Figma background colors
                    if (isFocused) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.background,
                    MaterialTheme.shapes.large
                )
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = when (type) {
                    InputType.TEXT -> Icons.Outlined.Search
                    InputType.EMAIL -> Icons.Outlined.Email
                    InputType.PASSWORD -> Icons.Outlined.Lock
                    InputType.IP_ADDRESS -> Icons.Outlined.Web
                },
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )

            Spacer(Modifier.width(8.dp))

            Box(
                modifier = Modifier
                    .weight(1f),
                contentAlignment = Alignment.CenterStart
            ) {
                if (value.isEmpty())
                    Text(
                        text = placeholder,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        fontSize = 14.sp
                    )
                innerTextField()
            }

            if (type == InputType.PASSWORD) {
                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Icon(
                        imageVector = if (isPasswordVisible) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }

    @Composable
    fun Label() {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }


    /**
     *
     * Main field area
     *
     */

    Column(
        modifier = modifier
    ) {

        Label()

        Spacer(Modifier.height(4.dp))

        BasicTextField(
            value = value,
            onValueChange = { newValue -> onValueChange(newValue) },
            singleLine = true,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            visualTransformation = visualTransformation,
            cursorBrush = cursorBrush,
            textStyle = textStyle,
            modifier = Modifier
                .fillMaxWidth()
                .focusRequester(focusRequester)
                .onFocusChanged { isFocused = it.isFocused },
            decorationBox = { innerTextField ->
                innerTextFieldComposable(innerTextField)
            }


        )

        if (!errorMessages.isNullOrEmpty()) {
            Spacer(Modifier.height(4.dp))
            errorMessages.forEach { error ->
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Test() {
    Column(
        Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        InputField(
            label = "Email",
            placeholder = "Enter email",
            value = "",
            onValueChange = { },
            type = InputType.EMAIL,
            autoFocus = true,
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp),

            )
    }
}