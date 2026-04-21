package t.apps.aapssmshelper.repositories.device.sources.local

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * 远程设备
 *
 * @property name 设备名称
 * @property id 唯一ID
 * */
@Entity(tableName = TABLE_NAME_DEVICE)
data class DeviceEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val phone: String,
    val pin: String,
    val secret: String,
)
