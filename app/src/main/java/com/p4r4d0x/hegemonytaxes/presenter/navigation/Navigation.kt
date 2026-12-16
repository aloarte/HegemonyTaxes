package com.p4r4d0x.hegemonytaxes.presenter.navigation

import android.content.SharedPreferences
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole.CapitalistClass
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole.MiddleClass
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole.State
import com.p4r4d0x.hegemonytaxes.domain_data.model.HegemonyRole.WorkingClass
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent.ClearTaxes
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent.GoPickRole
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent.GoPolicySelector
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent.GoRole
import com.p4r4d0x.hegemonytaxes.presenter.UiEvent.GoWelcome
import com.p4r4d0x.hegemonytaxes.presenter.UiState
import com.p4r4d0x.hegemonytaxes.presenter.navigation.Screen.CapitalistClassScreen
import com.p4r4d0x.hegemonytaxes.presenter.navigation.Screen.MiddleClassScreen
import com.p4r4d0x.hegemonytaxes.presenter.navigation.Screen.PoliciesScreen
import com.p4r4d0x.hegemonytaxes.presenter.navigation.Screen.RoleSelectorScreen
import com.p4r4d0x.hegemonytaxes.presenter.navigation.Screen.StateScreen
import com.p4r4d0x.hegemonytaxes.presenter.navigation.Screen.WelcomeScreen
import com.p4r4d0x.hegemonytaxes.presenter.navigation.Screen.WorkingClassScreen
import com.p4r4d0x.hegemonytaxes.presenter.navigation.compose.HegemonyTopAppBar
import com.p4r4d0x.hegemonytaxes.presenter.features.policies.PoliciesScreenScrollable
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.capitalist.CapitalistClassScreenScrollable
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.middle.MiddleClassScreenScrollable
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.picker.RolesScreenScrollable
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.state.StateClassScreenScrollable
import com.p4r4d0x.hegemonytaxes.presenter.features.roles.working.WorkingClassScreenScrollable
import com.p4r4d0x.hegemonytaxes.presenter.ui.utils.UiConstants.PREFERENCE_WELCOME
import com.p4r4d0x.hegemonytaxes.presenter.features.welcome.WelcomeScreen

@Composable
fun NavigationComponent(
    uiState: UiState,
    preferences: SharedPreferences,
    onEventTriggered: (UiEvent) -> Unit
) {
    val navController = rememberNavController()
    //The the events that require any screen navigation are handled here
    val onInnerEventTriggered: (UiEvent) -> Unit =
        { manageNavigationEvent(it, navController, onEventTriggered) }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    HegemonyTopAppBar(
        uiState = uiState,
        isInsideRoles = isInsideRoles(currentRoute),
        onBackPressed = {
            //A quick double tap must never pop the root screen
            if (navController.previousBackStackEntry != null) {
                navController.popBackStack()
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = getStartDestination(preferences),
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None },
            popEnterTransition = { EnterTransition.None },
            popExitTransition = { ExitTransition.None },
            predictivePopEnterTransition = { EnterTransition.None },
            predictivePopExitTransition = { ExitTransition.None }
        ) {
            composable(route = WelcomeScreen.route) {
                WelcomeScreen(
                    modifier = Modifier.padding(paddingValues),
                    preferences = preferences,
                    onEventTriggered = onInnerEventTriggered
                )
            }
            composable(route = PoliciesScreen.route) {
                PoliciesScreenScrollable(
                    modifier = Modifier.padding(paddingValues),
                    uiState = uiState,
                    onEventTriggered = onInnerEventTriggered
                )
            }
            composable(route = RoleSelectorScreen.route) {
                RolesScreenScrollable(
                    modifier = Modifier.padding(paddingValues),
                    uiState = uiState,
                    onEventTriggered = onInnerEventTriggered
                )
            }
            composable(route = WorkingClassScreen.route) {
                WorkingClassScreenScrollable(
                    modifier = Modifier.padding(paddingValues),
                    uiState = uiState,
                    onEventTriggered = onInnerEventTriggered
                )
            }

            composable(route = MiddleClassScreen.route) {
                MiddleClassScreenScrollable(
                    modifier = Modifier.padding(paddingValues),
                    uiState = uiState,
                    onEventTriggered = onInnerEventTriggered
                )
            }

            composable(route = CapitalistClassScreen.route) {
                CapitalistClassScreenScrollable(
                    modifier = Modifier.padding(paddingValues),
                    uiState = uiState,
                    onEventTriggered = onInnerEventTriggered
                )
            }
            composable(route = StateScreen.route) {
                StateClassScreenScrollable(
                    modifier = Modifier.padding(paddingValues),
                    uiState = uiState,
                    onEventTriggered = onInnerEventTriggered
                )
            }
        }
    }
}

fun getStartDestination(preferences: SharedPreferences) =
    if (preferences.getBoolean(PREFERENCE_WELCOME, false)) {
        PoliciesScreen.route
    } else {
        WelcomeScreen.route
    }

/** The back arrow and the tax chips are displayed only in the role selector and the role screens */
fun isInsideRoles(route: String?) = when (route) {
    RoleSelectorScreen.route,
    WorkingClassScreen.route,
    MiddleClassScreen.route,
    CapitalistClassScreen.route,
    StateScreen.route -> true

    else -> false
}

fun manageNavigationEvent(
    event: UiEvent,
    navController: NavHostController,
    onEventTriggered: (UiEvent) -> Unit
) {
    when (event) {
        GoWelcome -> navController.navigateAsRoot(WelcomeScreen.route)
        GoPolicySelector -> navController.navigateAsRoot(PoliciesScreen.route)
        GoPickRole -> navController.navigate(RoleSelectorScreen.route) { launchSingleTop = true }
        is GoRole -> {
            onEventTriggered(ClearTaxes)
            when (event.role) {
                WorkingClass -> navController.navigateToRole(WorkingClassScreen.route)
                MiddleClass -> navController.navigateToRole(MiddleClassScreen.route)
                CapitalistClass -> navController.navigateToRole(CapitalistClassScreen.route)
                State -> navController.navigateToRole(StateScreen.route)
            }
        }

        else -> onEventTriggered.invoke(event)
    }
}

/** Navigates leaving the destination as the only screen in the back stack */
private fun NavHostController.navigateAsRoot(route: String) = navigate(route) {
    popUpTo(graph.id) { inclusive = true }
    launchSingleTop = true
}

/** Navigates to a role keeping always the role selector right below it */
private fun NavHostController.navigateToRole(route: String) = navigate(route) {
    popUpTo(RoleSelectorScreen.route)
    launchSingleTop = true
}
