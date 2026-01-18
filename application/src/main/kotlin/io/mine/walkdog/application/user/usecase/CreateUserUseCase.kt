package io.mine.walkdog.application.user.usecase

import io.mine.walkdog.application.common.ConflictException
import io.mine.walkdog.application.common.InvalidInputException
import io.mine.walkdog.application.common.UseCase
import io.mine.walkdog.application.user.command.CreateUserCommand
import io.mine.walkdog.application.user.dto.UserDto
import io.mine.walkdog.application.user.port.UserEventPublisher
import io.mine.walkdog.application.user.port.UserRepository
import io.mine.walkdog.domain.user.User

class CreateUserUseCase(
    private val userRepository: UserRepository,
    private val eventPublisher: UserEventPublisher
) : UseCase<CreateUserCommand, UserDto> {
    override fun execute(input: CreateUserCommand): UserDto {
        validateInput(input)

        val email = input.email
        if (userRepository.existsByEmail(email)) {
            throw ConflictException("User with email $email already exists")
        }

        val user = User.create(
            email = email,
            username = input.username,
            password = input.password
        )

        val savedUser = userRepository.save(user)

        eventPublisher.publish(savedUser.domainEvents)

        return UserDto.from(savedUser)
    }

    private fun validateInput(input: CreateUserCommand) {
        if (input.email.isBlank()) {
            throw InvalidInputException("Email cannot be blank")
        }
        if (input.username.isBlank()) {
            throw InvalidInputException("Username cannot be blank")
        }
        if (input.password.isBlank()) {
            throw InvalidInputException("Password cannot be blank")
        }
    }
}
