package diy.apps.smshelper.compose

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import diy.apps.smshelper.compose.devices.RemoteDeviceScreen
import diy.apps.smshelper.compose.editor.RemoteDeviceEditorScreen
import diy.apps.smshelper.compose.editor.RemoteDeviceEditorViewModel
import diy.apps.smshelper.compose.qr.QrScannerScreen
import diy.apps.smshelper.domain.NavQrScanner
import diy.apps.smshelper.domain.NavRemoteDeviceEditor
import diy.apps.smshelper.domain.NavRemoteDevices

@Composable
fun AppEntry(
    editorViewModel: RemoteDeviceEditorViewModel = hiltViewModel()
) {

    val navController = rememberNavController()

    NavHost(
        modifier = Modifier,
        navController = navController,
        startDestination = NavRemoteDevices
    ) {
        composable<NavRemoteDevices> {
            RemoteDeviceScreen(
                onAdd = {
                    navController.navigate(NavRemoteDeviceEditor(null))
                },
                onEdit = {
                    navController.navigate(NavRemoteDeviceEditor(it))
                }
            )
        }

        composable<NavRemoteDeviceEditor> {
            val navRemoteDeviceEditor = it.toRoute<NavRemoteDeviceEditor>()
            editorViewModel.editBy(navRemoteDeviceEditor.id)
            RemoteDeviceEditorScreen(
                editorViewModel = editorViewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<NavQrScanner> {
            QrScannerScreen(
                onBack = {
                    navController.popBackStack()
                },
                onFinish = {
                    navController.popBackStack()
                }
            )
        }
    }
}

