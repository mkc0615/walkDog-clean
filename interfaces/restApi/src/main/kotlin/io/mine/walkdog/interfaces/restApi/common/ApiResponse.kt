package io.mine.walkdog.interfaces.restApi.common

import com.fasterxml.jackson.annotation.JsonInclude
import java.time.Instant

@JsonInclude(JsonInclude.Include.NON_NULL)
data class ApiResponse<T>(
    val success: Boolean,
    val data: T? = null,
    val message: String? = null,
    val error: ErrorDetails? = null,
    val timestamp: Instant = Instant.now(),
) {
    companion object {
        fun <T> success(data: T, message: String? = null) : ApiResponse<T> {
            return ApiResponse(
                success = true,
                data = data,
                message = message,
            )
        }

        fun <T> error(error: ErrorDetails) : ApiResponse<T> {
            return ApiResponse(
                success = false,
                error = error,
            )
        }
    }
}

data class ErrorDetails(
    val code: String,
    val message: String,
    val details: Map<String, Any>? = null
)
