package diy.aaps.app.smshelper.ui.compose.devices

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun QrScannerScreen(
    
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