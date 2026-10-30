package diy.apps.smshelper.tool.concurrent

import kotlinx.coroutines.CoroutineScope

interface AppCoroutineScopes {

    val io: CoroutineScope

    val main: CoroutineScope
}