package com.p4r4d0x.hegemonytaxes.presenter

import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole
import com.p4r4d0x.hegemonytaxes.domain_data.model.PolicyData
import com.p4r4d0x.hegemonytaxes.domain_data.model.RoleInputs


sealed interface UiEvent {

    data class UpdatePolicy(val policy: PolicyData) : UiEvent

    abstract class GoScreen : UiEvent

    abstract class UiAction: UiEvent


    object GoWelcome : GoScreen()

    object GoPolicySelector : GoScreen()

    object GoPickRole : GoScreen()

    class GoRole(val role: HegemonyRole) : GoScreen()

    class CalculateTaxes(val roleData: RoleInputs) : UiAction()

    object ClearTaxes : UiAction()

    object ResetPolicies : UiAction()


}