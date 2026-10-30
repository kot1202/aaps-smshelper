package diy.apps.smshelper.domain

enum class AppBottomNavigation {
    Commands,
    Devices
}

data class AppBottomNavigationItem(
    val navigation: AppBottomNavigation,
    val title: Int,
    val icon: Int
)

