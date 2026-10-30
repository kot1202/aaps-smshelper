package diy.apps.smshelper.domain

import diy.apps.smshelper.R
import diy.apps.smshelper.domain.AppRoute.CommandConsole
import diy.apps.smshelper.domain.AppRoute.DeviceEditor
import kotlin.reflect.KClass

val supportBack = listOf<KClass<out AppRoute>>(
    CommandConsole::class,
    DeviceEditor::class
)

val appBottomNavigationItems = listOf(
    AppBottomNavigationItem(
        navigation = AppBottomNavigation.Commands,
        title = R.string.bottom_nav_remote_controls,
        icon = R.drawable.ic_remote_controls
    ),
    AppBottomNavigationItem(
        navigation = AppBottomNavigation.Devices,
        title = R.string.bottom_nav_devices,
        icon = R.drawable.ic_remote_devices
    )
)