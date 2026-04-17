package com.custompcset.finebuilder.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pc_builds")
data class PcBuildEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val createdAt: Long = System.currentTimeMillis(),
    val totalPrice: Double
)