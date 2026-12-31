package diy.apps.smshelper.compose.console

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import diy.apps.smshelper.R
import diy.apps.smshelper.domain.RemoteDevice

internal fun Context.openDraft(device: RemoteDevice, body: String): Boolean {
    val intent = Intent(Intent.ACTION_SENDTO, Uri.fromParts("smsto", device.phone, null))
        .putExtra("sms_body", body)
    return try {
        startActivity(intent)
        true
    } catch (_: SecurityException) {
        Toast.makeText(this, R.string.console_sms_app_not_found, Toast.LENGTH_LONG).show()
        false
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(this, R.string.console_sms_app_not_found, Toast.LENGTH_LONG).show()
        false
    }
}

internal fun Context.openAuthentication(device: RemoteDevice) {
    val code = runCatching { device.code }.getOrNull()
    if (code == null || !code.matches(Regex("[0-9]{6}")) || !device.pin.matches(Regex("[0-9]{3}"))) {
        Toast.makeText(this, R.string.sms_auth_error, Toast.LENGTH_LONG).show()
        return
    }
    openDraft(device, code + device.pin)
}
