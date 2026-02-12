package t.apps.aapssmshelper.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import t.apps.aapssmshelper.repositories.AppDatabase
import t.apps.aapssmshelper.repositories.device.RemoteDeviceRepository
import t.apps.aapssmshelper.repositories.device.RemoteDeviceRepositoryImpl
import t.apps.aapssmshelper.repositories.device.sources.local.DeviceDao
import t.apps.aapssmshelper.utils.AppExecutors
import t.apps.aapssmshelper.utils.AppExecutorsImpl
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
open class ProvideModule {

    @Singleton
    @Provides
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .build()
    }

    @Singleton
    @Provides
    fun provideAppExecutors(): AppExecutors {
        return AppExecutorsImpl()
    }

    @Singleton
    @Provides
    fun provideRemoteDeviceRepository(
        deviceDao: DeviceDao
    ): RemoteDeviceRepository {
        return RemoteDeviceRepositoryImpl(deviceDao)
    }

    @Provides
    fun provideRemoteDeviceDao(appDatabase: AppDatabase): DeviceDao {
        return appDatabase.remoteDeviceDao()
    }
}