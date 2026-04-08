package t.apps.aapssmshelper.ui.compose

import androidx.compose.foundation.layout.fillMaxSize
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import t.apps.aapssmshelper.R
import t.apps.aapssmshelper.domain.BottomNavigationItem
import t.apps.aapssmshelper.domain.NavControls
import t.apps.aapssmshelper.domain.NavDevices
import t.apps.aapssmshelper.domain.navigationItems
import t.apps.aapssmshelper.ui.compose.commands.CommandsScreen
import t.apps.aapssmshelper.ui.compose.devices.DeviceListScreen
import t.apps.aapssmshelper.ui.theme.AAPSSMSHelperTheme

@Composable
fun AapsSmsHelperApp(
    navController: NavHostController = rememberNavController(),
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = when {
        null == currentDestination -> null
        currentDestination.hasRoute(NavControls::class) -> NavControls
        currentDestination.hasRoute(NavDevices::class) -> NavDevices
        else -> null
    }

    Scaffold(
        topBar = {
            if (null != currentRoute) {
                AppTopBar(
                    current = currentRoute,
                    onAddDevice = {
                        // TODO: 添加设备
                    }
                )
            }
        },
        bottomBar = {
            if (null != currentRoute) {
                AppBottomBar(
                    isSelected = { item ->
                        item.route == currentRoute
                    },
                    onClick = { item ->
                        navController.navigate(item.route)
                    }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavControls,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            composable<NavControls> { CommandsScreen() }
            composable<NavDevices> { DeviceListScreen() }
        }
    }
}

// ====================================================== 标题栏 ======================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppTopBar(
    current: Any = NavDevices,
    onAddDevice: () -> Unit = {},
) {
    val titleRes = when (current) {
        is NavControls -> R.string.top_bar_remote_controls
        is NavDevices -> R.string.top_bar_remote_devices
        else -> throw IllegalArgumentException("unknown route")
    }

    CenterAlignedTopAppBar(
        title = {
            Text(
                text = stringResource(id = titleRes),
                fontSize = 24.sp
            )
        },
        actions = {
            if (current is NavDevices) {
                IconButton(onClick = onAddDevice) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_added),
                        contentDescription = stringResource(id = R.string.top_bar_menu_add_device)
                    )
                }
            }
        }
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
    isSelected: (BottomNavigationItem) -> Boolean,
    onClick: (BottomNavigationItem) -> Unit,
    items: List<BottomNavigationItem> = navigationItems,
) {
    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = {
                    Icon(
                        painter = painterResource(id = item.icon),
                        contentDescription = stringResource(item.name),
                        modifier = Modifier.size(24.dp)
                    )
                },
                label = {
                    Text(
                        text = stringResource(item.name),
                        fontSize = 16.sp
                    )
                },
                selected = isSelected(item),
                onClick = { onClick(item) }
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