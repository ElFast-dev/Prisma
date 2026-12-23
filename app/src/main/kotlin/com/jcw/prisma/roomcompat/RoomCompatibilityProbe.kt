package com.jcw.prisma.roomcompat

import kotlinx.coroutines.flow.Flow

// Room 2.x probe
@androidx.room.Entity(tableName = "room2_compat_probe")
data class Room2ProbeEntity(
    @androidx.room.PrimaryKey val id: String,
    val label: String
)

@androidx.room.Dao
interface Room2ProbeDao {
    @androidx.room.Query("SELECT * FROM room2_compat_probe ORDER BY id")
    fun observeAll(): Flow<List<Room2ProbeEntity>>
}

@androidx.room.Database(
    entities = [Room2ProbeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class Room2ProbeDatabase : androidx.room.RoomDatabase() {
    abstract fun probeDao(): Room2ProbeDao
}

// Room 3.x probe
@androidx.room3.Entity(tableName = "room3_compat_probe")
data class Room3ProbeEntity(
    @androidx.room3.PrimaryKey val id: String,
    val label: String
)

@androidx.room3.Dao
interface Room3ProbeDao {
    @androidx.room3.Query("SELECT * FROM room3_compat_probe ORDER BY id")
    fun observeAll(): Flow<List<Room3ProbeEntity>>
}

@androidx.room3.Database(
    entities = [Room3ProbeEntity::class],
    version = 1,
    exportSchema = false
)
abstract class Room3ProbeDatabase : androidx.room3.RoomDatabase() {
    abstract fun probeDao(): Room3ProbeDao
}
