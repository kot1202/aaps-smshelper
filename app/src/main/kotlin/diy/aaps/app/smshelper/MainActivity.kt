package diy.aaps.app.smshelper

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import dagger.hilt.android.AndroidEntryPoint
import diy.aaps.app.smshelper.ui.compose.AapsSmsHelperApp
import diy.aaps.app.smshelper.ui.theme.AAPSSMSHelperTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AAPSSMSHelperTheme {
                AapsSmsHelperApp()
            }
        }
    }
}