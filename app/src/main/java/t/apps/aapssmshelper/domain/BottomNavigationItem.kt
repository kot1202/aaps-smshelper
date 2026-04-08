package t.apps.aapssmshelper.domain

import t.apps.aapssmshelper.R

/**
 * 底部导航栏的条目
 * */
data class BottomNavigationItem(
    val icon: Int,
    val name: Int,
    val route: Any,
)

/**
 * 底部导航栏的条目列表
 * */
val navigationItems = listOf(
    BottomNavigationItem(
        icon = R.drawable.ic_remote_controls,
        name = R.string.bottom_nav_remote_controls,
        route = NavCommands
    ),
    BottomNavigationItem(
        icon = R.drawable.ic_remote_devices,
        name = R.string.bottom_nav_remote_devices,
        route = NavDevices
    )
)