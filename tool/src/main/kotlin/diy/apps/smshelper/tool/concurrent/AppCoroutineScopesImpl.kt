package diy.apps.smshelper.tool.concurrent

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.asCoroutineDispatcher

internal class AppCoroutineScopesImpl(
    private val appExecutors: AppExecutors
) : AppCoroutineScopes {
    private val _io = CoroutineScope(appExecutors.io.asCoroutineDispatcher() + SupervisorJob())
    private val _main = CoroutineScope(appExecutors.main.asCoroutineDispatcher() + SupervisorJob())

    override val io: CoroutineScope = _io
    override val main: CoroutineScope = _main
}