package diy.aaps.app.smshelper.utils

import android.os.Handler
import android.os.Looper
import java.util.concurrent.Executor
import java.util.concurrent.Executors

interface AppExecutors {
    val io: Executor
    val main: Executor
}

internal class AppExecutorsImpl : AppExecutors {
    private val uiHandler = Handler(Looper.getMainLooper())
    private val _io: Executor = Executors.newCachedThreadPool()
    private val _main: Executor = Executor { command -> uiHandler.post(command) }

    override val io: Executor
        get() = _io
    override val main: Executor
        get() = _main
}