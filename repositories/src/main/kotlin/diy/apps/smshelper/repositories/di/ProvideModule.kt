package diy.apps.smshelper.repositories.di

import android.content.Context
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import diy.apps.smshelper.repositories.RemoteDeviceRepository
import diy.apps.smshelper.repositories.impl.RemoteDeviceRepositoryImpl
import diy.apps.smshelper.tool.concurrent.AppCoroutineScopes
import diy.apps.smshelper.tool.concurrent.AppExecutors
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
open class ProvideModule {

    @Singleton
    @Provides
    fun provideRemoteDeviceRepository(
        @ApplicationContext context: Context,
        appExecutors: AppExecutors,
        appCoroutineScopes: AppCoroutineScopes
    ): RemoteDeviceRepository {
        return RemoteDeviceRepositoryImpl(
            context,
            appExecutors,
            appCoroutineScopes
        )
    }
}