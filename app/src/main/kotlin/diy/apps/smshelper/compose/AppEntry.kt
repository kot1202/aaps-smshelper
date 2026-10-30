package diy.apps.smshelper.compose

import androidx.compose.foundation.layout.size
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import diy.apps.smshelper.R
import diy.apps.smshelper.compose.remotedevices.RemoteDeviceScreen
import diy.apps.smshelper.domain.AppBottomNavigation
import diy.apps.smshelper.domain.AppRoute
import diy.apps.smshelper.domain.appBottomNavigationItems
import diy.apps.smshelper.domain.supportBack
import diy.apps.smshelper.ui.theme.AppTheme

@Composable
fun AppEntry() {
    RemoteDeviceScreen()
}

