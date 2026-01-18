package io.mine.walkdog.application.user.dto

import io.mine.walkdog.domain.user.User
import java.time.Instant

data class UserDto(
    val id: String,
    val username: String,
    val password: String,
    val email: String,
    val status: String,
    val createdAt: Instant,
    val updatedAt: Instant
) {
    companion object {
        fun from(user: User): UserDto {
            return UserDto(
                id = user.id.value,
                username = user.username,
                password = user.password,
                email = user.email,
                status = user.status.name,
                createdAt = user.createdAt,
                updatedAt = user.updatedAt
            )
        }
    }
}
