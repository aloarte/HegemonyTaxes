package com.p4r4d0x.hegemonytaxes.presenter.features.roles.picker.composables

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.p4r4d0x.hegemonytaxes.R
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole
import com.p4r4d0x.hegemonytaxes.presenter.ui.preview.PreviewData
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils.getRoleAvatar
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils.getRoleBackground
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.Utils.getRoleMainColor

@Composable
fun RoleSection(role: HegemonyRole, onRoleSelected: () -> Unit) {
    OutlinedButton(
        shape = RoundedCornerShape(5.dp),
        modifier = Modifier
            .height(120.dp)
            .width(120.dp),
        border = BorderStroke(1.dp, getRoleMainColor(role)),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = getRoleBackground(role)),
        onClick = onRoleSelected
    ) {

        Image(
            painterResource(id = getRoleAvatar(role)),
            contentDescription = stringResource(R.string.roles_description_button_image),
            modifier = Modifier.size(80.dp)
        )

    }
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun RoleSectionMiddlePreview() {
    RoleSection(role = HegemonyRole.MiddleClass) {}
}
@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun RoleSectionCapitalistPreview() {
    RoleSection(role = HegemonyRole.CapitalistClass) {}
}

@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun RoleSectionWorkingPreview() {
    RoleSection(role = HegemonyRole.WorkingClass) {}
}
@Preview(showBackground = true, backgroundColor = PreviewData.PREVIEW_BACKGROUND)
@Composable
private fun RoleSectionStatePreview() {
    RoleSection(role = HegemonyRole.State) {}
}

