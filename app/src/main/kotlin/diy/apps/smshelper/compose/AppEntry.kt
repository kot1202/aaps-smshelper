package diy.apps.smshelper.compose

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import diy.apps.smshelper.compose.editor.RemoteDeviceEditorScreen
import diy.apps.smshelper.compose.remotedevices.RemoteDeviceScreen
import kotlinx.serialization.Serializable

/**
 * 远程设备列表
 * */
@Serializable
object NavRemoteDevices

/**
 * 远程设备编辑
 * */
@Serializable
data class NavRemoteDeviceEditor(
    val deviceId: Int? = null
)

@Composable
fun AppEntry() {

    val navController = rememberNavController()

    NavHost(
        modifier = Modifier,
        navController = navController,
        startDestination = NavRemoteDevices
    ) {
        composable<NavRemoteDevices> {
            RemoteDeviceScreen(
                onEditor = {
                    navController.navigate(NavRemoteDeviceEditor())
                }
            )
        }

        composable<NavRemoteDeviceEditor> {
            RemoteDeviceEditorScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

