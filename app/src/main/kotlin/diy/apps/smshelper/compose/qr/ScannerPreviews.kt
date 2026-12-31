package diy.apps.smshelper.compose.qr

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import diy.apps.smshelper.ui.preview.ScreenPreview
import diy.apps.smshelper.ui.theme.AppTheme

/**
 * 预览未获得相机权限时的二维码扫描界面。
 */
@ScreenPreview
@Composable
private fun PreviewCameraPermission() {
    AppTheme {
        Surface {
            QrScannerContent(false, true, {}, {}, {})
        }
    }
}

@ScreenPreview
@Composable
private fun PreviewScanner() {
    AppTheme {
        Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.outline)) {
            ScannerControls(hasFlashUnit = true, torchEnabled = false) {}
            CloseButton({}, Modifier.align(Alignment.TopStart))
        }
    }
}
