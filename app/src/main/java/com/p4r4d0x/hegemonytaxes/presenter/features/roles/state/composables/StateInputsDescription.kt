package com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.composables

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.CAPITALIST_CLASS_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.MIDDLE_CLASS_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.domain_data.utils.Constants.STATE_MAX_COMPANIES
import com.p4r4d0x.hegemonytaxes.presenter.common.MultiStyleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.model.MultipleText
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.DESCRIPTION_TEXT_SIZE
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils

@Composable
internal fun StateInputsDescription() {
    MultiStyleText(
        modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
        textStyleList = listOf(
            MultipleText(
                stringResource(R.string.state_class_screen_inputs_description_start),
                false
            ),
            MultipleText(
                stringResource(R.string.state_class_screen_working_class_population),
                false
            ),
            MultipleText(3.toString(), true),
            MultipleText(
                stringResource(R.string.state_class_screen_to),
                false
            ),
            MultipleText(10.toString(), true),
            MultipleText(
                stringResource(R.string.state_class_screen_middle_class_external_worked_companies),
                false
            ),
            MultipleText(0.toString(), true),
            MultipleText(
                stringResource(R.string.state_class_screen_to),
                false
            ),
            MultipleText(
                (STATE_MAX_COMPANIES + CAPITALIST_CLASS_MAX_COMPANIES).toString(),
                true
            ),
            MultipleText(
                stringResource(R.string.state_class_screen_middle_class_own_companies),
                false
            ),
            MultipleText(0.toString(), true),
            MultipleText(
                stringResource(R.string.state_class_screen_to),
                false
            ),
            MultipleText(
                MIDDLE_CLASS_MAX_COMPANIES.toString(),
                true
            ),
            MultipleText(
                stringResource(R.string.state_class_screen_capitalist_class_companies),
                false
            ),
            MultipleText(0.toString(), true),
            MultipleText(
                stringResource(R.string.state_class_screen_to), false
            ),
            MultipleText(
                CAPITALIST_CLASS_MAX_COMPANIES.toString(), true
            ),
            MultipleText(
                stringResource(R.string.state_class_screen_capitalist_class_profit),
                false
            )
        ),
        highlightedStyle = Utils.getHighlightedSpanStyle(DESCRIPTION_TEXT_SIZE),
        regularStyle = Utils.getBoldSpanStyle(DESCRIPTION_TEXT_SIZE)
    )
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun StateInputsDescriptionPreview() {
    StateInputsDescription()
}
