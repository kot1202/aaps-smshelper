package diy.apps.smshelper.compose.dialog

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import diy.apps.smshelper.R
import diy.apps.smshelper.ui.preview.ScreenPreview
import diy.apps.smshelper.ui.theme.AppTheme

@Composable
fun OkCancelDialog(
    title: String,
    message: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit,
    destructive: Boolean = false
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = { Text(message) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                if (destructive) Text(title, color = MaterialTheme.colorScheme.error)
                else Text(stringResource(R.string.action_confirm))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.action_cancel)) }
        }
    )
}

@ScreenPreview
@Composable
private fun PreviewDeleteConfirmation() {
    AppTheme {
        OkCancelDialog(
            title = stringResource(R.string.delete_device),
            message = stringResource(R.string.delete_prompt, "测试设备"),
            onDismiss = {},
            onConfirm = {},
            destructive = true
        )
    }
}
