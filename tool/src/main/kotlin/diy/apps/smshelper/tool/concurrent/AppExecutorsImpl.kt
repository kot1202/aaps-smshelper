package diy.apps.smshelper.tool.concurrent

import android.os.Handler
import java.util.concurrent.Executor
import java.util.concurrent.Executors

internal class AppExecutorsImpl(
    private val mainHandler: Handler
) : AppExecutors {
    private val _io = Executors.newCachedThreadPool()
    private val _main: Executor = Executor { command -> mainHandler.post(command) }

    override val io: Executor = _io
    override val main: Executor = _main
}