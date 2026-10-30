package diy.apps.smshelper.tool.concurrent

import java.util.concurrent.Executor

interface AppExecutors {
    val io: Executor

    val main: Executor
}