package diy.apps.smshelper.compose

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.metadata
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.runtime.result.LocalResultEventBus
import androidx.navigation3.runtime.result.ResultEffect
import androidx.navigation3.runtime.result.rememberResultEventBusNavEntryDecorator
import androidx.navigation3.scene.DialogSceneStrategy
import androidx.navigation3.ui.NavDisplay
import diy.apps.smshelper.compose.commands.CommandsScreen
import diy.apps.smshelper.compose.console.ConsoleScreen
import diy.apps.smshelper.compose.console.ConsoleViewModel
import diy.apps.smshelper.compose.devices.RemoteDeviceScreen
import diy.apps.smshelper.compose.dialog.OkCancelDialog
import diy.apps.smshelper.compose.dialog.TipDialog
import diy.apps.smshelper.compose.editor.RemoteDeviceEditorScreen
import diy.apps.smshelper.compose.editor.RemoteDeviceEditorViewModel
import diy.apps.smshelper.compose.qr.QrScannerScreen
import diy.apps.smshelper.domain.NavCommands
import diy.apps.smshelper.domain.NavConsole
import diy.apps.smshelper.domain.NavOkCancelDialog
import diy.apps.smshelper.domain.NavQrScanner
import diy.apps.smshelper.domain.NavRemoteDeviceEditor
import diy.apps.smshelper.domain.NavRemoteDevices
import diy.apps.smshelper.domain.NavTipDialog
import java.util.UUID

@Composable
fun AppEntry() {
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
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberResultEventBusNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator(),
        ),
        sceneStrategies = remember { listOf(DialogSceneStrategy()) },
        entryProvider = entryProvider {
            entry<NavRemoteDevices> {
                RemoteDeviceScreen(
                    onAdd = {
                        backStack.add(NavRemoteDeviceEditor(null))
                    },
                    onEdit = {
                        backStack.add(NavRemoteDeviceEditor(it))
                    },
                    onCommands = {
                        backStack.add(NavCommands(it))
                    }
                )
            }

            entry<NavRemoteDeviceEditor> {
                val editorViewModel =
                    hiltViewModel<RemoteDeviceEditorViewModel, RemoteDeviceEditorViewModel.Factory>(
                        creationCallback = { factory ->
                            factory.create(it.id)
                        }
                    )
                val resultKeyGetQR = UUID.randomUUID().toString()
                ResultEffect<String>(resultKeyGetQR) { qrCode ->
                    editorViewModel.inputSecret(qrCode)
                }

                RemoteDeviceEditorScreen(
                    editorViewModel = editorViewModel,
                    onClickQrScan = {
                        backStack.add(NavQrScanner(resultKeyGetQR))
                    },
                    onSaved = {
                        backPressed()
                    },
                    onBack = {
                        backPressed()
                    }
                )
            }

            entry<NavConsole> {
                val consoleViewModel =
                    hiltViewModel<ConsoleViewModel, ConsoleViewModel.Factory>(
                        creationCallback = { factory ->
                            factory.create(it.deviceId, it.commandId)
                        }
                    )
                ConsoleScreen(
                    viewModel = consoleViewModel,
                    onBack = {
                        backPressed()
                    }
                )
            }

            entry<NavCommands> { nav ->
                CommandsScreen(
                    onBack = {
                        backPressed()
                    },
                    onCommand = {
                        backStack.add(NavConsole(nav.deviceId, "commandId"))
                    },
                    onClickAuthIcon = {
                        backStack.add(
                            NavTipDialog(
                                title = "提示",
                                message = it,
                                confirmText = "明白了"
                            )
                        )
                    }
                )
            }

            entry<NavQrScanner> {
                val resultBus = LocalResultEventBus.current
                QrScannerScreen(
                    onBack = {
                        backPressed()
                    },
                    onFinish = { qrCode ->
                        resultBus.sendResult(it.resultKey, qrCode)
                        backPressed()
                    }
                )
            }

            entry<NavOkCancelDialog>(
                metadata = metadata {
                    put(DialogSceneStrategy.Companion.DialogKey, DialogProperties())
                }
            ) {
                val resultBus = LocalResultEventBus.current

                OkCancelDialog()
            }

            entry<NavTipDialog>(
                metadata = metadata {
                    put(DialogSceneStrategy.Companion.DialogKey, DialogProperties())
                }
            ) {
                TipDialog(
                    title = it.title,
                    message = it.message,
                    confirmText = it.confirmText,
                    onConfirm = {
                        backPressed()
                    }
                )
            }
        }
    )
}

