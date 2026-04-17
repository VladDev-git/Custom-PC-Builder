package com.custompcset.finebuilder.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.custompcset.finebuilder.domain.model.ComponentType

@Entity(
    tableName = "components",
    foreignKeys = [
        ForeignKey(
            entity = PcBuildEntity::class,
            parentColumns = ["id"],
            childColumns = ["buildId"],
            onDelete = ForeignKey.Companion.CASCADE
        )
    ],
    indices = [Index("buildId")]
)
data class ComponentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val buildId: Long,
    val type: ComponentType,

    val brand: String,
    val model: String,

    val price: Double,
    val link: String?,

    val spec1: String? = null,
    val spec2: String? = null,
    val spec3: String? = null
)