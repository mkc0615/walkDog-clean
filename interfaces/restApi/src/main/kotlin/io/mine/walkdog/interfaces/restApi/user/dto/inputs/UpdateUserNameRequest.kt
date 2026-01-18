package io.mine.walkdog.interfaces.restApi.user.dto.inputs

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

class UpdateUserNameRequest(
    @field:NotBlank(message = "Username is required")
    @field:Size(min = 1, max = 50, message = "Username must be between 1 and 50 characters")
    val username: String,
)
