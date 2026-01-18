package io.mine.walkdog.application.user.command

data class CreateUserCommand(
    val username: String,
    val password: String,
    val email: String
)
