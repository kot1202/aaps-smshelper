package t.apps.aapssmshelper.repositories.device.sources.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DeviceDao {

    @Query("SELECT * FROM $TABLE_NAME_REMOTE_DEVICE")
    fun observeAll(): Flow<List<LocalDevice>>

    @Insert
    suspend fun insert(remoteDevice: LocalDevice)
}