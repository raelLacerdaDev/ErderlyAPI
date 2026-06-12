package org.example.elderlyapi.dtos.utils

import java.time.Instant

data class ValidationError(
    val timestamp: Instant,
    val status : Int,
    val error: String,
    val path: String
) {
    private val _errors: MutableList<FieldMessage> = mutableListOf()
    val errors : List<FieldMessage> get() = _errors.toList()

    fun addError(error: FieldMessage) {
        _errors.add(error)
    }
    fun removeError(error: FieldMessage) {
        _errors.remove(error)
    }
}