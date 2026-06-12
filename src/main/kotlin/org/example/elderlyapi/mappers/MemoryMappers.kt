package org.example.elderlyapi.mappers

import org.example.elderlyapi.dtos.MemoryDto
import org.example.elderlyapi.entities.Memory


fun Memory.toDto(): MemoryDto = MemoryDto(
    id = this.id,
    creationDate = this.creationDate,
    objectPhotoPath = this.objectPhotoPath,
    localPhotoPath = this.localPhotoPath,
    lastUpdate = this.lastUpdate,
)