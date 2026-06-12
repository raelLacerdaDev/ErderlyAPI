package org.example.elderlyapi.controllers

import jakarta.validation.Valid
import org.example.elderlyapi.dtos.MemoryDto
import org.example.elderlyapi.services.MemoryService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.servlet.support.ServletUriComponentsBuilder
import java.time.Instant


@RestController
@RequestMapping(value = ["/memories"])
class MemoryController (private val memoryService: MemoryService) {

    @GetMapping
    fun searchAllOrderByCreationDateAsc(): ResponseEntity<List<MemoryDto>> {
        val list = memoryService.searchAllOrderByCreationDateAsc()
        return ResponseEntity.ok(list)
    }

    @GetMapping("/desc")
    fun searchAllOrderByCreationDateDesc(): ResponseEntity<List<MemoryDto>> {
        val list = memoryService.searchAllOrderByCreationDateDesc()
        return ResponseEntity.ok(list)
    }

    @GetMapping("/last-update")
    fun searchByLastUpdate(): ResponseEntity<List<MemoryDto>> {
        val list = memoryService.searchByLastUpdate()
        return ResponseEntity.ok(list)
    }

    @GetMapping("/{id}")
    fun searchById(@PathVariable id: Long): ResponseEntity<MemoryDto> {
        val dto = memoryService.searchById(id)
        return if (dto != null) {
            ResponseEntity.ok(dto)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @GetMapping("/period")
    fun searchByCreationDateBetween(
        @RequestParam start: Instant,
        @RequestParam end: Instant
    ): ResponseEntity<List<MemoryDto>> {
        val list = memoryService.searchByCreationDateBetween(start, end)
        return ResponseEntity.ok(list)
    }

    @PostMapping
    fun createMemory( @Valid @RequestBody dto: MemoryDto) : ResponseEntity<MemoryDto> {
        val item = memoryService.createMemory(dto)
        val uri = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(dto.id)
            .toUri()

        return ResponseEntity.created(uri).body(item)
    }

    @PutMapping( "/{id}")
    fun update(@PathVariable id: Long,@Valid @RequestBody dto: MemoryDto) : ResponseEntity<MemoryDto> {
        val dto = memoryService.updateMemory(id, dto)
        return ResponseEntity.ok(dto)
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) : ResponseEntity<Unit> {
        memoryService.deleteMemory(id)
        return ResponseEntity.noContent().build()
    }

}