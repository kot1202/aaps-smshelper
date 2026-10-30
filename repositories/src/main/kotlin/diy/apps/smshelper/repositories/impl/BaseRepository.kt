package diy.apps.smshelper.repositories.impl

import android.content.Context
import diy.apps.smshelper.repositories.database.AppDatabase
import diy.apps.smshelper.tool.concurrent.AppCoroutineScopes
import diy.apps.smshelper.tool.concurrent.AppExecutors

internal abstract class BaseRepository(
    protected val context: Context,
    protected val appExecutors: AppExecutors,
    protected val appCoroutineScopes: AppCoroutineScopes,
) {

    protected val database: AppDatabase = AppDatabase.getDatabase(context)
}