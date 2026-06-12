package org.example.elderlyapi.dtos


import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.PastOrPresent
import java.time.Instant

data class MemoryDto(
    val id: Long? = null,

    @field:PastOrPresent(message = "Creation date cannot be in the future")
    val creationDate: Instant = Instant.now(),

    @field:NotBlank(message = "Object photo path cannot be empty or null")
    val objectPhotoPath: String,

    @field:NotBlank(message = "Local photo path cannot be empty or null")
    val localPhotoPath: String,

    @field:PastOrPresent(message = "Last update date cannot be in the future")
    val lastUpdate: Instant = Instant.now()
)