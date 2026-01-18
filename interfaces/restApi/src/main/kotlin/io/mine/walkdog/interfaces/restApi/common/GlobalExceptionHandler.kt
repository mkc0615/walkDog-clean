package io.mine.walkdog.interfaces.restApi.common

import io.mine.walkdog.application.common.*
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.FieldError
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    private val logger = LoggerFactory.getLogger(javaClass)

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationException(ex: MethodArgumentNotValidException): ResponseEntity<ApiResponse<Unit>> {
        val errors = ex.bindingResult.allErrors.associate { error ->
            val fieldName = (error as? FieldError)?.field ?: "unknown"
            val errorMessage = error.defaultMessage ?: "Validation error"
            fieldName to errorMessage
        }

        val errorDetails = ErrorDetails(
            code = "VALIDATION_ERROR",
            message = "Invalid request data",
            details = errors
        )

        logger.warn("Validation error: {}", errors)

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ApiResponse.error(errorDetails))
    }

    /**
     * Handle invalid input exception.
     */
    @ExceptionHandler(InvalidInputException::class)
    fun handleInvalidInputException(ex: InvalidInputException): ResponseEntity<ApiResponse<Unit>> {
        val errorDetails = ErrorDetails(
            code = "INVALID_INPUT",
            message = ex.message ?: "Invalid input"
        )

        logger.warn("Invalid input: {}", ex.message)

        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(ApiResponse.error(errorDetails))
    }

    /**
     * Handle resource not found exception.
     */
    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleResourceNotFoundException(ex: ResourceNotFoundException): ResponseEntity<ApiResponse<Unit>> {
        val errorDetails = ErrorDetails(
            code = "RESOURCE_NOT_FOUND",
            message = ex.message ?: "Resource not found"
        )

        logger.warn("Resource not found: {}", ex.message)

        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(ApiResponse.error(errorDetails))
    }

    /**
     * Handle conflict exception.
     */
    @ExceptionHandler(ConflictException::class)
    fun handleConflictException(ex: ConflictException): ResponseEntity<ApiResponse<Unit>> {
        val errorDetails = ErrorDetails(
            code = "CONFLICT",
            message = ex.message ?: "Resource conflict"
        )

        logger.warn("Conflict: {}", ex.message)

        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(ApiResponse.error(errorDetails))
    }

    @ExceptionHandler(DomainBusinessRuleViolationException::class)
    fun handleBusinessRuleViolationException(ex: DomainBusinessRuleViolationException): ResponseEntity<ApiResponse<Unit>> {
        val errorDetails = ErrorDetails(
            code = "BUSINESS_RULE_VIOLATION",
            message = ex.message ?: "Business rule violated"
        )

        logger.warn("Business rule violation: {}", ex.message)

        return ResponseEntity
            .status(HttpStatus.UNPROCESSABLE_ENTITY)
            .body(ApiResponse.error(errorDetails))
    }

    @ExceptionHandler(UnauthorizedException::class)
    fun handleUnauthorizedException(ex: UnauthorizedException): ResponseEntity<ApiResponse<Unit>> {
        val errorDetails = ErrorDetails(
            code = "UNAUTHORIZED",
            message = ex.message ?: "Unauthorized access"
        )

        logger.warn("Unauthorized access: {}", ex.message)

        return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body(ApiResponse.error(errorDetails))
    }

    @ExceptionHandler(Exception::class)
    fun handleGenericException(ex: Exception): ResponseEntity<ApiResponse<Unit>> {
        val errorDetails = ErrorDetails(
            code = "INTERNAL_SERVER_ERROR",
            message = "An unexpected error occurred"
        )

        logger.error("Unexpected error", ex)

        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(ApiResponse.error(errorDetails))
    }
}