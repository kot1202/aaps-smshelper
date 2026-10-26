package diy.aaps.app.smshelper.utils

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.asCoroutineDispatcher
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppCoroutineScopes @Inject constructor(
    private val appExecutors: AppExecutors
) {
    val io: CoroutineScope =
        CoroutineScope(appExecutors.io.asCoroutineDispatcher() + SupervisorJob())

    val main: CoroutineScope =
        CoroutineScope(appExecutors.main.asCoroutineDispatcher() + SupervisorJob())
}