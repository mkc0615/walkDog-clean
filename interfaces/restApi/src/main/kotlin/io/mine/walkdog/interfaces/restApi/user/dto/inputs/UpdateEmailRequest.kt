package io.mine.walkdog.interfaces.restApi.user.dto.inputs

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank

data class UpdateEmailRequest(
    @field:Email(message = "Email must be valid")
    @field:NotBlank(message = "Email is required")
    val newEmail: String
)
