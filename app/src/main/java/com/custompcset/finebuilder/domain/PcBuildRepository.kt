package com.custompcset.finebuilder.domain

import com.custompcset.finebuilder.data.entity.ComponentEntity
import com.custompcset.finebuilder.data.PcBuildDao
import com.custompcset.finebuilder.data.entity.PcBuildEntity

class PcBuildRepository(
    private val dao: PcBuildDao
) {

    fun getBuildsFlow() = dao.getAllBuilds()

    fun getBuildFlow(id: Long) = dao.getBuildFlow(id)

    suspend fun createBuild(
        name: String,
        components: List<ComponentEntity>
    ) {
        val total = components.sumOf { it.price }

        val buildId = dao.insertBuild(
            PcBuildEntity(
                name = name,
                totalPrice = total
            )
        )

        dao.insertComponents(
            components.map { it.copy(buildId = buildId) }
        )
    }

    suspend fun updateBuild(
        buildId: Long,
        name: String,
        components: List<ComponentEntity>
    ) {
        val total = components.sumOf { it.price }

        dao.insertBuild(
            PcBuildEntity(
                id = buildId,
                name = name,
                totalPrice = total
            )
        )

        dao.deleteComponentsByBuildId(buildId)

        dao.insertComponents(
            components.map { it.copy(buildId = buildId) }
        )
    }

    suspend fun deleteBuild(build: PcBuildEntity) {
        dao.deleteBuild(build)
    }
}