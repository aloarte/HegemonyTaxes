package com.p4r4d0x.hegemonytaxes.presenter.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.StepperType
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.clamp
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.Blue
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.DarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.MidDarkGrey
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.Red
import com.p4r4d0x.hegemonytaxes.presenter.ui.theme.White
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.MONEY_SYMBOL
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.STEPPER_BUTTON_FONT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.STEPPER_BUTTON_HEIGHT
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.STEPPER_BUTTON_MIN_FONT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.STEPPER_BUTTON_SHAPE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.STEPPER_ICON_SIZE

@Composable
fun ValueStepperCard(
    modifier: Modifier = Modifier,
    label: String,
    value: Int,
    type: StepperType,
    accentColor: Color,
    step: Int = 1,
    imeAction: ImeAction = ImeAction.Done,
    onValueChange: (Int) -> Unit
) {
    val update: (Long) -> Unit = { onValueChange(type.clamp(it)) }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MidDarkGrey)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                color = White,
                fontSize = 14.sp,
                style = MaterialTheme.typography.labelMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StepButton(
                    enabled = value > type.min,
                    accentColor = accentColor,
                    isIncrement = false
                ) { update(value.toLong() - step) }

                EditableValue(
                    modifier = Modifier.weight(1f),
                    value = value,
                    suffix = if (type is StepperType.Money) MONEY_SYMBOL else null,
                    accentColor = accentColor,
                    imeAction = imeAction,
                    onCommit = update
                )

                StepButton(
                    enabled = value < type.max,
                    accentColor = accentColor,
                    isIncrement = true
                ) { update(value.toLong() + step) }
            }
            if (type is StepperType.Money && type.quickIncrements.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    type.quickIncrements.forEach { increment ->
                        StepperActionButton(
                            modifier = Modifier.weight(1f),
                            accentColor = accentColor,
                            onClick = { update(value.toLong() + increment) }
                        ) { contentColor ->
                            BasicText(
                                text = "+$increment",
                                maxLines = 1,
                                softWrap = false,
                                style = MaterialTheme.typography.labelMedium.copy(
                                    color = contentColor,
                                    fontWeight = FontWeight.Bold
                                ),
                                autoSize = TextAutoSize.StepBased(
                                    minFontSize = STEPPER_BUTTON_MIN_FONT_SIZE,
                                    maxFontSize = STEPPER_BUTTON_FONT_SIZE
                                )
                            )
                        }
                    }
                    StepperActionButton(
                        modifier = Modifier.weight(1f),
                        enabled = value != type.min,
                        accentColor = accentColor,
                        onClick = { onValueChange(type.min) }
                    ) { contentColor ->
                        Icon(
                            imageVector = Icons.Filled.RestartAlt,
                            contentDescription = "Reset",
                            tint = contentColor,
                            modifier = Modifier.size(STEPPER_ICON_SIZE)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StepperActionButton(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    accentColor: Color,
    onClick: () -> Unit,
    content: @Composable (contentColor: Color) -> Unit
) {
    Box(
        modifier = modifier
            .height(STEPPER_BUTTON_HEIGHT)
            .clip(STEPPER_BUTTON_SHAPE)
            .background(DarkGrey)
            .border(
                BorderStroke(1.5.dp, if (enabled) accentColor else accentColor.copy(alpha = 0.3f)),
                STEPPER_BUTTON_SHAPE
            )
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .padding(horizontal = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        content(if (enabled) White else White.copy(alpha = 0.3f))
    }
}

@Composable
private fun StepButton(
    enabled: Boolean,
    accentColor: Color,
    isIncrement: Boolean,
    onClick: () -> Unit
) {
    StepperActionButton(
        modifier = Modifier.width(STEPPER_BUTTON_HEIGHT),
        enabled = enabled,
        accentColor = accentColor,
        onClick = onClick
    ) { contentColor ->
        Icon(
            imageVector = if (isIncrement) Icons.Filled.Add else Icons.Filled.Remove,
            contentDescription = if (isIncrement) "+" else "-",
            tint = contentColor,
            modifier = Modifier.size(STEPPER_ICON_SIZE)
        )
    }
}

@Composable
private fun EditableValue(
    modifier: Modifier,
    value: Int,
    suffix: String?,
    accentColor: Color,
    imeAction: ImeAction,
    onCommit: (Long) -> Unit
) {
    var editing by rememberSaveable { mutableStateOf(false) }
    val textStyle = TextStyle(
        color = White,
        fontSize = 32.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )

    Box(modifier = modifier.height(56.dp), contentAlignment = Alignment.Center) {
        if (!editing) {
            Text(
                text = if (suffix != null) "$value$suffix" else value.toString(),
                style = textStyle,
                maxLines = 1,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { editing = true }
            )
        } else {
            val focusRequester = remember { FocusRequester() }
            val keyboard = LocalSoftwareKeyboardController.current
            var wasFocused by remember { mutableStateOf(false) }
            var field by remember {
                val text = value.toString()
                mutableStateOf(TextFieldValue(text, selection = TextRange(0, text.length)))
            }
            val commit = {
                field.text.toLongOrNull()?.let(onCommit)
                editing = false
                keyboard?.hide()
            }
            BasicTextField(
                value = field,
                onValueChange = { new ->
                    if (new.text.length <= 9 && new.text.all(Char::isDigit)) field = new
                },
                textStyle = textStyle,
                singleLine = true,
                cursorBrush = SolidColor(accentColor),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = imeAction
                ),
                keyboardActions = KeyboardActions(onAny = { commit() }),
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DarkGrey, RoundedCornerShape(8.dp))
                    .padding(vertical = 4.dp)
                    .focusRequester(focusRequester)
                    .onFocusChanged {
                        if (it.isFocused) wasFocused = true
                        else if (wasFocused) commit()
                    }
            )
            LaunchedEffect(Unit) { focusRequester.requestFocus() }
        }
    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun ValueStepperCardNumericPreview() {
    var value by remember { mutableIntStateOf(3) }
    ValueStepperCard(
        modifier = Modifier.padding(16.dp),
        label = "Population",
        value = value,
        type = StepperType.Numeric(min = 3, max = 10),
        accentColor = Red
    ) { value = it }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun ValueStepperCardMoneyPreview() {
    var value by remember { mutableIntStateOf(120) }
    ValueStepperCard(
        modifier = Modifier.padding(16.dp),
        label = "Revenue",
        value = value,
        type = StepperType.Money(),
        accentColor = Blue
    ) { value = it }
}
