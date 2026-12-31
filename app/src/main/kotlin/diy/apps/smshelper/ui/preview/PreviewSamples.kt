package diy.apps.smshelper.ui.preview

import android.content.res.Configuration
import androidx.compose.ui.tooling.preview.Preview
import diy.apps.smshelper.domain.RemoteDevice
import diy.apps.smshelper.repositories.CommandRepository
import diy.apps.smshelper.repositories.entites.RemoteDeviceEntity

@Preview(name = "浅色", widthDp = 390, heightDp = 844, locale = "zh-rCN",
    uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "深色", widthDp = 390, heightDp = 844, locale = "zh-rCN",
    uiMode = Configuration.UI_MODE_NIGHT_YES)
internal annotation class ScreenPreview

@Preview(name = "浅色", widthDp = 390, locale = "zh-rCN", uiMode = Configuration.UI_MODE_NIGHT_NO)
@Preview(name = "深色", widthDp = 390, locale = "zh-rCN", uiMode = Configuration.UI_MODE_NIGHT_YES)
internal annotation class ComponentPreview

// Only used from preview functions. No database, OTP generator or SMS app is required.
internal object PreviewSamples {
    val devices = listOf(
        RemoteDevice(RemoteDeviceEntity(1, "测试设备", "13800001234", "", "")),
        RemoteDevice(RemoteDeviceEntity(2, "备用设备", "13900005678", "", ""))
    )
    val commands = CommandRepository()
}
