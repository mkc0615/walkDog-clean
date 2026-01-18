package io.mine.walkdog.interfaces.restApi.user.dto.inputs

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateUserRequest(
    @field:Size(min = 1, max = 50, message = "User name must be between 1 and 50 characters")
    @field:NotBlank(message = "username is required")
    val username: String,

    @field:Size(min = 1, max = 50, message = "password must be between 1 and 50 characters")
    @field:NotBlank(message = "password is required")
    val password: String,

    @field:Email(message = "Email must be valid")
    @field:NotBlank(message = "email is required")
    val email: String,
)
