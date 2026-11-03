package diy.apps.smshelper.compose.qr

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun QrScannerScreen(
    onBack: () -> Unit = {},
    onFinish: (String) -> Unit = {}
) {
    QrScannerContent()
}

@Composable
private fun QrScannerContent() {
    Text(text = "QrScannerContent")
}

@Composable
@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "spec:width=411dp,height=891dp,dpi=160"
)
private fun PreviewQrScannerContent() {
    QrScannerContent()
}