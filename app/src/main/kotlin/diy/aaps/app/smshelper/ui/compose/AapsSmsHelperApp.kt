package diy.aaps.app.smshelper.ui.compose

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import diy.aaps.app.smshelper.R
import diy.aaps.app.smshelper.domain.AppBottomNavigation
import diy.aaps.app.smshelper.domain.AppRoute
import diy.aaps.app.smshelper.domain.appBottomNavigationItems
import diy.aaps.app.smshelper.domain.supportBack
import diy.aaps.app.smshelper.ui.compose.commands.CommandConsoleScreen
import diy.aaps.app.smshelper.ui.compose.commands.CommandsScreen
import diy.aaps.app.smshelper.ui.compose.devices.DeviceEditorScreen
import diy.aaps.app.smshelper.ui.compose.devices.DevicesScreen
import diy.aaps.app.smshelper.ui.theme.AAPSSMSHelperTheme

@Composable
fun AapsSmsHelperApp(
) {
    // 堆栈
    val devicesBackStack = remember { NavBackStack<AppRoute>(AppRoute.Devices) }
    val commandsBackStack = remember { NavBackStack<AppRoute>(AppRoute.Commands) }

    // 当前底部导航
    var currentBottomNavigation by remember { mutableStateOf(AppBottomNavigation.Commands) }
    val currentBackStack = when (currentBottomNavigation) {
        AppBottomNavigation.Commands -> commandsBackStack
        AppBottomNavigation.Devices -> devicesBackStack
    }

    // 当前路由
    val currentRoute = currentBackStack.lastOrNull()

    Scaffold(
        topBar = {
            if (null != currentRoute) {
                AppTopBar(
                    current = currentRoute,
                    onAddDevice = {
                        currentBackStack.add(AppRoute.DeviceEditor())
                    },
                    onBack = {
                        currentBackStack.removeLastOrNull()
                    },
                )
            }
        },
        bottomBar = {
            if (currentBackStack.size == 1) {
                AppBottomBar(
                    isSelected = {
                        currentBottomNavigation == it
                    },
                    onClick = {
                        currentBottomNavigation = it
                    }
                )
            }
        },
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier.padding(innerPadding),
            backStack = currentBackStack,
            onBack = {
                currentBackStack.removeLastOrNull()
            },
            entryDecorators = listOf(
                rememberSaveableStateHolderNavEntryDecorator(),
                rememberViewModelStoreNavEntryDecorator()
            ),
            entryProvider = entryProvider {
                entry<AppRoute.Commands> {
                    CommandsScreen(
                        onClickCommand = {
                            currentBackStack.add(AppRoute.CommandConsole(it))
                        }
                    )
                }
                entry<AppRoute.CommandConsole> {
                    CommandConsoleScreen(
                        command = it.command
                    )
                }
                entry<AppRoute.Devices> {
                    DevicesScreen()
                }
                entry<AppRoute.DeviceEditor> {
                    DeviceEditorScreen(
                        onBack = {
                            currentBackStack.removeLastOrNull()
                        }
                    )
                }
            }
        )
    }
}

// ====================================================== 标题栏 ======================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppTopBar(
    current: AppRoute = AppRoute.Devices,
    onAddDevice: () -> Unit = {},
    onBack: () -> Unit = {},
) {
    CenterAlignedTopAppBar(
        navigationIcon = {
            if (supportBack.contains(current::class)) {
                IconButton(onClick = onBack) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_back),
                        contentDescription = ""
                    )
                }
            }
        },
        title = {
            Text(
                text = stringResource(
                    id = when (current) {
                        AppRoute.Commands -> R.string.top_bar_title_remote_controls
                        is AppRoute.CommandConsole -> R.string.top_bar_title_command_console
                        AppRoute.Devices -> R.string.top_bar_title_devices
                        is AppRoute.DeviceEditor -> R.string.top_bar_title_device_editor
                    }
                ),
                fontSize = 24.sp
            )
        },
        actions = {
            if (current == AppRoute.Devices) {
                IconButton(onClick = onAddDevice) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_added),
                        contentDescription = stringResource(id = R.string.top_bar_title_device_editor)
                    )
                }
            }
        },
    )
}

@Composable
@Preview
private fun PreviewAppTopBar() {
    AAPSSMSHelperTheme {
        AppTopBar()
    }
}

// ====================================================== 底部导航 ======================================================

@Composable
private fun AppBottomBar(
    isSelected: (AppBottomNavigation) -> Boolean = { false },
    onClick: (AppBottomNavigation) -> Unit = {},
) {
    NavigationBar {
        appBottomNavigationItems.forEach { item ->
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = painterResource(id = item.icon),
                        contentDescription = stringResource(item.title),
                        modifier = Modifier.size(24.dp)
                    )
                },
                label = {
                    Text(
                        text = stringResource(item.title),
                        fontSize = 16.sp
                    )
                },
                selected = isSelected(item.navigation),
                onClick = { onClick(item.navigation) }
            )
        }
    }
}

@Composable
@Preview
private fun PreviewAppBottomBar() {
    AAPSSMSHelperTheme {
        AppBottomBar(
            isSelected = { false },
            onClick = {},
        )
    }
}