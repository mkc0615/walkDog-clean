package io.mine.walkdog.interfaces.restApi.user.dto.outputs

import java.time.Instant

data class UserResponse(
    val id: String,
    val email: String,
    val username: String,
    val status: String,
    val createdAt: Instant,
    val updatedAt: Instant
)
