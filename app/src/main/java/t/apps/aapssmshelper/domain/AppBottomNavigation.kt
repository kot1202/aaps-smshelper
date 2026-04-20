package t.apps.aapssmshelper.domain

import t.apps.aapssmshelper.R

enum class AppBottomNavigation {
    Commands,
    Devices
}

data class AppBottomNavigationItem(
    val navigation: AppBottomNavigation,
    val title: Int,
    val icon: Int
)

