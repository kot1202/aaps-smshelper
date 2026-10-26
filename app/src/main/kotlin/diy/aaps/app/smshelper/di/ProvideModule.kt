package diy.aaps.app.smshelper.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import diy.aaps.app.smshelper.sources.local.AppDatabase
import diy.aaps.app.smshelper.repositories.CommandRepository
import diy.aaps.app.smshelper.repositories.impl.CommandRepositoryImpl
import diy.aaps.app.smshelper.sources.local.command.CommandLocalSource
import diy.aaps.app.smshelper.repositories.DeviceRepository
import diy.aaps.app.smshelper.repositories.impl.DeviceRepositoryImpl
import diy.aaps.app.smshelper.sources.local.device.DeviceEntityDao
import diy.aaps.app.smshelper.utils.AppExecutors
import diy.aaps.app.smshelper.utils.AppExecutorsImpl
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