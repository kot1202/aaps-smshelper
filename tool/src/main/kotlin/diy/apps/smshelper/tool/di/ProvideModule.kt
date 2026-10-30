package diy.apps.smshelper.tool.di

import android.os.Handler
import android.os.Looper
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import diy.apps.smshelper.tool.concurrent.AppCoroutineScopes
import diy.apps.smshelper.tool.concurrent.AppCoroutineScopesImpl
import diy.apps.smshelper.tool.concurrent.AppExecutors
import diy.apps.smshelper.tool.concurrent.AppExecutorsImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
open class ProvideModule {

    @Provides
    @Singleton
    @MainHandler
    fun provideMainHandler() = Handler(Looper.getMainLooper())

    @Provides
    @Singleton
    fun provideAppExecutors(
        @MainHandler handler: Handler
    ): AppExecutors {
        return AppExecutorsImpl(handler)
    }

    @Provides
    @Singleton
    fun provideAppCoroutineScopes(
        appExecutors: AppExecutors
    ): AppCoroutineScopes {
        return AppCoroutineScopesImpl(appExecutors)
    }
}