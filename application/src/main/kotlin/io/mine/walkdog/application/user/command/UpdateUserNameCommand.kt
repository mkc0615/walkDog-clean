package io.mine.walkdog.application.user.command

data class UpdateUserNameCommand(
    val userId: String,
    val username: String
)
