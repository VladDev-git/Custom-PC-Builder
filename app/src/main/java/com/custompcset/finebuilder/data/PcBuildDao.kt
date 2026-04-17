package com.custompcset.finebuilder.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.custompcset.finebuilder.data.entity.ComponentEntity
import com.custompcset.finebuilder.data.entity.PcBuildEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PcBuildDao {

    @Transaction
    @Query("SELECT * FROM pc_builds ORDER BY createdAt DESC")
    fun getAllBuilds(): Flow<List<PcBuildWithComponents>>

    @Transaction
    @Query("SELECT * FROM pc_builds WHERE id = :id")
    fun getBuildFlow(id: Long): Flow<PcBuildWithComponents?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBuild(build: PcBuildEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComponents(components: List<ComponentEntity>)

    @Query("DELETE FROM components WHERE buildId = :buildId")
    suspend fun deleteComponentsByBuildId(buildId: Long)

    @Delete
    suspend fun deleteBuild(build: PcBuildEntity)
}