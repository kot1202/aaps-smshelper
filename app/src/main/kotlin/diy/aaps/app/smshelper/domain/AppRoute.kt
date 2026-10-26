package diy.aaps.app.smshelper.domain

import androidx.navigation3.runtime.NavKey

sealed interface AppRoute : NavKey {
    object Commands : AppRoute
    class CommandConsole(
        val command: Command
    ) : AppRoute

    object Devices : AppRoute
    class DeviceEditor : AppRoute
}

