package io.mine.walkdog.application.user.usecase

import io.mine.walkdog.application.common.DomainBusinessRuleViolationException
import io.mine.walkdog.application.common.InvalidInputException
import io.mine.walkdog.application.common.ResourceNotFoundException
import io.mine.walkdog.application.common.UseCase
import io.mine.walkdog.application.user.command.UpdateUserNameCommand
import io.mine.walkdog.application.user.dto.UserDto
import io.mine.walkdog.application.user.port.UserEventPublisher
import io.mine.walkdog.application.user.port.UserRepository
import io.mine.walkdog.domain.common.BusinessRuleViolationException
import io.mine.walkdog.domain.user.UserId

class UpdateUserNameUseCase(
    private val userRepository: UserRepository,
    private val eventPublisher: UserEventPublisher
) : UseCase<UpdateUserNameCommand, UserDto> {
    override fun execute(input: UpdateUserNameCommand): UserDto {
        validateInput(input)

        try {
            val userId = UserId.of(input.userId)
            val user = userRepository.findById(userId)
                ?: throw ResourceNotFoundException("User not found : $userId")

            val newName = input.username

            val updatedUser = user.updateName(newName)

            val savedUser = userRepository.save(updatedUser)

            eventPublisher.publish(savedUser.domainEvents)

            return UserDto.from(savedUser)

        } catch (ex: BusinessRuleViolationException) {
            throw DomainBusinessRuleViolationException(ex.message ?: "")
        }
    }

    private fun validateInput(input: UpdateUserNameCommand) {
        if (input.userId.isBlank()) {
            throw InvalidInputException("User id is blank")
        }
        if (input.username.isBlank()) {
            throw InvalidInputException("User name is blank")
        }
    }
}