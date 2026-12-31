package diy.apps.smshelper.compose.editor

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import diy.apps.smshelper.R
import diy.apps.smshelper.ui.preview.ScreenPreview
import diy.apps.smshelper.ui.theme.AppTheme
import diy.apps.smshelper.ui.widget.*

@Composable
fun RemoteDeviceEditorScreen(
    editorViewModel: RemoteDeviceEditorViewModel,
    onClickQrScan: () -> Unit,
    onSaved: () -> Unit,
    onBack: () -> Unit
) {
    val vm = editorViewModel
    LaunchedEffect(vm.saved) { if (vm.saved) onSaved() }
    BackHandler(enabled = vm.saving) {}
    EditorContent(
        EditorForm(
            editing = vm.editing, name = vm.name, phone = vm.phone, pin = vm.pin, secret = vm.secret,
            canSave = vm.canSave, loading = vm.loading, missing = vm.missing, saving = vm.saving,
            failed = vm.failed, invalidSecret = vm.invalidSecret, pinError = vm.pin.isNotEmpty() && !vm.validPin
        ),
        onBack, onClickQrScan, vm::save,
        { vm.name = it }, { vm.phone = it }, { vm.pin = it }, vm::inputSecret
    )
}

private data class EditorForm(
    val editing: Boolean = false,
    val name: String = "",
    val phone: String = "",
    val pin: String = "",
    val secret: String = "",
    val canSave: Boolean = false,
    val loading: Boolean = false,
    val missing: Boolean = false,
    val saving: Boolean = false,
    val failed: Boolean = false,
    val invalidSecret: Boolean = false,
    val pinError: Boolean = false
)

@Composable
private fun EditorContent(
    form: EditorForm,
    onBack: () -> Unit,
    onClickQrScan: () -> Unit,
    save: () -> Unit,
    changeName: (String) -> Unit,
    changePhone: (String) -> Unit,
    changePin: (String) -> Unit,
    changeSecret: (String) -> Unit
) {
    Page(if (form.editing) R.string.edit_device else R.string.add_device, { if (!form.saving) onBack() }, {
        if (form.failed) Hint(stringResource(R.string.save_failed), true)
        Action(R.string.save, form.canSave, click = save)
    }) { modifier ->
        Column(modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(Space.row)) {
            when {
                form.loading -> LinearProgressIndicator(Modifier.fillMaxWidth())
                form.missing -> Hint(stringResource(R.string.unavailable), true)
                else -> {
                    HeadingText(R.string.basic_info)
                    Panel {
                        Field(R.string.device_name, form.name, !form.saving) { changeName(it) }
                        Field(R.string.phone, form.phone, !form.saving, KeyboardType.Phone) { changePhone(it) }
                    }
                    HeadingText(R.string.auth_info)
                    Panel {
                        val pinError = form.pinError
                        Field(R.string.pin, form.pin, !form.saving, KeyboardType.NumberPassword, true, pinError) { changePin(it) }
                        if (pinError) Hint(stringResource(R.string.invalid_pin), true)
                        Field(R.string.secret, form.secret, !form.saving, KeyboardType.Password, true,
                            form.invalidSecret, changeSecret)
                        if (form.invalidSecret) Hint(stringResource(R.string.invalid_secret), true)
                        FilledTonalButton(onClick = onClickQrScan, enabled = !form.saving,
                            modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
                            Glyph(R.drawable.ic_qr_scan)
                            Spacer(Modifier.width(Space.small))
                            Text(stringResource(R.string.scan_import))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Field(
    label: Int, value: String, enabled: Boolean, type: KeyboardType = KeyboardType.Text,
    privateField: Boolean = false, error: Boolean = false, change: (String) -> Unit
) {
    var visible by remember { mutableStateOf(false) }
    OutlinedTextField(
        value, change, Modifier.fillMaxWidth(), enabled = enabled, singleLine = true,
        label = { Text(stringResource(label)) }, shape = MaterialTheme.shapes.medium,
        isError = error, keyboardOptions = KeyboardOptions(keyboardType = type),
        visualTransformation = if (privateField && !visible) PasswordVisualTransformation() else VisualTransformation.None,
        trailingIcon = if (privateField) ({
            IconButton(onClick = { visible = !visible }) { Glyph(R.drawable.line_eye, R.string.visibility) }
        }) else null
    )
}

@ScreenPreview
@Composable
private fun PreviewNewDevice() {
    AppTheme { EditorContent(EditorForm(), {}, {}, {}, {}, {}, {}, {}) }
}

@ScreenPreview
@Composable
private fun PreviewEditDevice() {
    val form = EditorForm(true, "测试设备", "13800001234", "000", "PREVIEWONLY", canSave = true)
    AppTheme { EditorContent(form, {}, {}, {}, {}, {}, {}, {}) }
}
