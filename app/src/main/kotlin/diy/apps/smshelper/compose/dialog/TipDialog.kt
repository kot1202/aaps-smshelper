package diy.apps.smshelper.compose.dialog

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import diy.apps.smshelper.ui.theme.AppTheme

@Composable
fun TipDialog(
    title: String,
    message: String,
    confirmText: String,
    onConfirm: () -> Unit,
) {
    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(dismissOnBackPress = false, dismissOnClickOutside = false)
    ) {
        TipDialogContent(
            title = title,
            tip = message,
            confirmText = confirmText,
            onConfirm = onConfirm
        )
    }
}

@Composable
private fun TipDialogContent(
    title: String,
    tip: String,
    confirmText: String,
    onConfirm: () -> Unit,
) {
    Card(
        modifier = Modifier
            .wrapContentHeight()
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .wrapContentHeight()
                .padding(16.dp)
        ) {
            Text(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
            )
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                text = tip,
                fontSize = 16.sp,
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onConfirm
            ) {
                Text(text = confirmText)
            }
        }
    }
}

@Composable
@Preview(
    showBackground = true
)
fun PreviewTipDialogContent() {
    AppTheme() {
        TipDialogContent(
            title = "提示",
            tip = "这是一条提示信息",
            confirmText = "确定",
            onConfirm = {}
        )
    }
}



