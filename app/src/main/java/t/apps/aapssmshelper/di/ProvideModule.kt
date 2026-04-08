package t.apps.aapssmshelper.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import t.apps.aapssmshelper.repositories.AppDatabase
import t.apps.aapssmshelper.repositories.commands.CommandRepository
import t.apps.aapssmshelper.repositories.commands.CommandRepositoryImpl
import t.apps.aapssmshelper.repositories.commands.source.local.CommandLocalSource
import t.apps.aapssmshelper.repositories.device.DeviceRepository
import t.apps.aapssmshelper.repositories.device.DeviceRepositoryImpl
import t.apps.aapssmshelper.repositories.device.sources.local.DeviceEntityDao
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
        deviceDao: DeviceEntityDao
    ): DeviceRepository {
        return DeviceRepositoryImpl(deviceDao)
    }

    @Provides
    fun provideRemoteDeviceDao(appDatabase: AppDatabase): DeviceEntityDao {
        return appDatabase.remoteDeviceDao()
    }

    @Provides
    @Singleton
    fun provideCommandRepository(
        localSource: CommandLocalSource
    ): CommandRepository {
        return CommandRepositoryImpl(localSource)
    }
}