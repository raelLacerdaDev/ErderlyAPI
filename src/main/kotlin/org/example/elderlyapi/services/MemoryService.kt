package org.example.elderlyapi.services

import org.example.elderlyapi.dtos.MemoryDto
import org.example.elderlyapi.entities.Memory
import org.example.elderlyapi.mappers.toDto
import org.example.elderlyapi.repositories.MemoryRepository
import org.example.elderlyapi.services.exceptions.ResourceNotFoundException
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.Instant


@Service
class MemoryService(private val memoryRepository: MemoryRepository) {

    @Transactional(readOnly = true)
    fun searchAllOrderByCreationDateAsc() : List<MemoryDto> {
        return memoryRepository.searchAllOrderByCreationDateAsc().map { it.toDto() }
    }

    @Transactional(readOnly = true)
    fun searchAllOrderByCreationDateDesc() : List<MemoryDto> {
        return memoryRepository.searchAllOrderByCreationDateDesc().map { it.toDto() }
    }

    @Transactional(readOnly = true)
    fun searchByLastUpdate() : List<MemoryDto>{
        return memoryRepository.searchByLastUpdate().map { it.toDto() }
    }

    @Transactional(readOnly = true)
    fun searchById(id: Long) : MemoryDto {
        return memoryRepository.searchById(id)?.toDto() ?: throw ResourceNotFoundException("Memory with $id was not found")
    }

    @Transactional(readOnly = true)
    fun searchByCreationDateBetween(start: Instant, end: Instant) : List<MemoryDto>{
        return memoryRepository.searchByCreationDateBetween(start,end).map { it.toDto() }
    }


    @Transactional
    fun createMemory(dto: MemoryDto): MemoryDto {
        val item = Memory(
            creationDate = dto.creationDate,
            objectPhotoPath = dto.objectPhotoPath,
            localPhotoPath = dto.localPhotoPath,
            lastUpdate = dto.lastUpdate,
        )
        val newItem =  memoryRepository.save(item)
        return newItem.toDto()
    }


    @Transactional
    fun updateMemory(id: Long,dto: MemoryDto): MemoryDto {
        val memory = memoryRepository.findByIdOrNull(id) ?: throw ResourceNotFoundException("Memory with ID $id not found")
        val updatedMemory = Memory(
            id = memory.id,
            objectPhotoPath = dto.objectPhotoPath,
            localPhotoPath = dto.localPhotoPath,
            lastUpdate = dto.lastUpdate,
        )
        val updatedItem =  memoryRepository.save(updatedMemory)
        return updatedItem.toDto()
    }

    @Transactional
    fun deleteMemory(id: Long) {
        if (!memoryRepository.existsById(id)) {
            throw ResourceNotFoundException("Memory with ID $id not found")
        }
        memoryRepository.deleteById(id)
    }

}