package diy.apps.smshelper.compose

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import diy.apps.smshelper.compose.commands.CommandsScreen
import diy.apps.smshelper.compose.console.ConsoleScreen
import diy.apps.smshelper.compose.devices.RemoteDeviceScreen
import diy.apps.smshelper.compose.editor.RemoteDeviceEditorScreen
import diy.apps.smshelper.compose.editor.RemoteDeviceEditorViewModel
import diy.apps.smshelper.compose.qr.QrScannerScreen
import diy.apps.smshelper.domain.NavCommands
import diy.apps.smshelper.domain.NavConsole
import diy.apps.smshelper.domain.NavQrScanner
import diy.apps.smshelper.domain.NavRemoteDeviceEditor
import diy.apps.smshelper.domain.NavRemoteDevices

@Composable
fun AppEntry(
    editorViewModel: RemoteDeviceEditorViewModel = hiltViewModel()
) {
    val backStack = rememberNavBackStack(NavRemoteDevices)

    /**
     * 常规的退出栈
     * */
    fun backPressed() {
        backStack.removeLastOrNull()
    }

    NavDisplay(
        backStack = backStack,
        onBack = { backPressed() },
        entryProvider = entryProvider {
            entry<NavRemoteDevices> {
                RemoteDeviceScreen(
                    onAdd = {
                        backStack.add(NavRemoteDeviceEditor(null))
                    },
                    onEdit = {
                        backStack.add(NavRemoteDeviceEditor(it))
                    }
                )
            }
            entry<NavRemoteDeviceEditor> {
                editorViewModel.editBy(it.id)
                RemoteDeviceEditorScreen(
                    editorViewModel = editorViewModel,
                    onSaved = {
                        backPressed()
                    },
                    onBack = {
                        backPressed()
                    }
                )
            }

            entry<NavQrScanner> {
                QrScannerScreen(
                    onBack = {

                    },
                    onFinish = {

                    }
                )
            }

            entry<NavConsole> {
                ConsoleScreen()
            }

            entry<NavCommands> {
                CommandsScreen()
            }
        }
    )
}

