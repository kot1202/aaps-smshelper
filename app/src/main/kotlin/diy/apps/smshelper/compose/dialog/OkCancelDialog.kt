package diy.apps.smshelper.compose.dialog

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import diy.apps.smshelper.ui.theme.AppTheme


@Composable
fun OkCancelDialog(
    
) {
    AlertDialog(
        icon = {
            Icon(
                imageVector = Icons.Default.Warning,
                contentDescription = "Example Icon"
            )
        },
        title = {
            Text(text = "标题")
        },
        text = {
            Text(text = "文本")
        },
        onDismissRequest = {
        },
        confirmButton = {
            TextButton(
                onClick = {

                }
            ) {
                Text("确认")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                }
            ) {
                Text("取消")
            }
        }
    )
}

@Preview
@Composable
private fun PreviewOkCancelDialog() {
    AppTheme() {
        OkCancelDialog()
    }
}