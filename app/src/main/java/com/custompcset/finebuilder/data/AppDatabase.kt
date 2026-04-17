package com.custompcset.finebuilder.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.custompcset.finebuilder.data.converters.Converters
import com.custompcset.finebuilder.data.entity.ComponentEntity
import com.custompcset.finebuilder.data.entity.PcBuildEntity

@Database(
    entities = [PcBuildEntity::class, ComponentEntity::class],
    version = 1
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun pcBuildDao(): PcBuildDao
}