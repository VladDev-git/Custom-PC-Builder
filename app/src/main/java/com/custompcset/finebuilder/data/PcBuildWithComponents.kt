package com.custompcset.finebuilder.data

import androidx.room.Embedded
import androidx.room.Relation
import com.custompcset.finebuilder.data.entity.ComponentEntity
import com.custompcset.finebuilder.data.entity.PcBuildEntity

data class PcBuildWithComponents(
    @Embedded val build: PcBuildEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "buildId"
    )
    val components: List<ComponentEntity>
)
