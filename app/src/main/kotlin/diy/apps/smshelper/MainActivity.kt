package diy.apps.smshelper

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import diy.apps.smshelper.compose.AapsSmsHelperApp

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _root_ide_package_.diy.apps.smshelper.ui.theme.AAPSSMSHelperTheme {
                AapsSmsHelperApp()
            }
        }
    }
}