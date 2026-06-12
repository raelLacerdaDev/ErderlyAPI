package org.example.elderlyapi.controllers.handlers

import jakarta.servlet.http.HttpServletRequest
import org.example.elderlyapi.dtos.utils.FieldMessage
import org.example.elderlyapi.dtos.utils.ValidationError
import org.example.elderlyapi.services.exceptions.ResourceNotFoundException
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import java.time.Clock
import java.time.Instant


@ControllerAdvice
class ControllerExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleResourceNotFound(
        ex: ResourceNotFoundException,
    ): ResponseEntity<ProblemDetail> {
        val problemDetail = ProblemDetail.forStatusAndDetail(
            HttpStatus.NOT_FOUND,
            ex.message
        ).apply {
            title = "Resource Not Found"
            setProperty("timestamp", Clock.systemDefaultZone().millis())
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problemDetail)
    }

    @ExceptionHandler(DataIntegrityViolationException::class)
    fun dataIntegrityViolationHandler(e: DataIntegrityViolationException, request: HttpServletRequest) : ResponseEntity<ProblemDetail> {
        val problemDetail = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            "Database Integrity Violation: This resource cannot be deleted because it is in use."
        ).apply {
            title = "Database Integrity Violation"
            setProperty("timestamp", Clock.systemDefaultZone().millis())
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun methodArgumentNotValid(e: MethodArgumentNotValidException, request: HttpServletRequest) : ResponseEntity<ValidationError> {
        val status = HttpStatus.UNPROCESSABLE_ENTITY.value()

        val err = ValidationError(
            timestamp = Instant.now(),
            status = status,
            error = "Invalid data",
            path = request.requestURI
        )
        for (error in e.bindingResult.fieldErrors) {
            val fieldName = error.field
            val fieldMessage = error.defaultMessage ?: ""
            err.addError(FieldMessage(fieldName, fieldMessage))
        }
        return ResponseEntity.status(status).body(err)
    }


}