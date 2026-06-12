package org.example.elderlyapi.repositories

import org.example.elderlyapi.entities.Memory
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.Instant

@Repository
interface MemoryRepository : JpaRepository<Memory, Long> {

    @Query(value = "SELECT * FROM memory ORDER BY creation_date ASC", nativeQuery = true)
    fun searchAllOrderByCreationDateAsc(): List<Memory>

    @Query(value = "SELECT * FROM memory ORDER BY creation_date DESC", nativeQuery = true)
    fun searchAllOrderByCreationDateDesc(): List<Memory>

    @Query(value = "SELECT * FROM memory WHERE id = :id", nativeQuery = true)
    fun searchById(@Param("id") id: Long): Memory?

    @Query(value = "SELECT * FROM memory ORDER BY last_update DESC", nativeQuery = true)
    fun searchByLastUpdate(): List<Memory>

    @Query(
        value = "SELECT * FROM memory WHERE creation_date >= :start AND creation_date <= :end",
        nativeQuery = true
    )
    fun searchByCreationDateBetween(
        @Param("inicio") start: Instant,
        @Param("fim") end: Instant
    ): List<Memory>

}