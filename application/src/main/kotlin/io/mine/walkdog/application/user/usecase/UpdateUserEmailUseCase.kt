package io.mine.walkdog.application.user.usecase

import io.mine.walkdog.application.common.ConflictException
import io.mine.walkdog.application.common.DomainBusinessRuleViolationException
import io.mine.walkdog.application.common.InvalidInputException
import io.mine.walkdog.application.common.ResourceNotFoundException
import io.mine.walkdog.application.common.UseCase
import io.mine.walkdog.application.user.command.UpdateEmailCommand
import io.mine.walkdog.application.user.dto.UserDto
import io.mine.walkdog.application.user.port.UserEventPublisher
import io.mine.walkdog.application.user.port.UserRepository
import io.mine.walkdog.domain.common.BusinessRuleViolationException
import io.mine.walkdog.domain.user.UserId

class UpdateUserEmailUseCase(
    private val userRepository: UserRepository,
    private val eventPublisher: UserEventPublisher
) : UseCase<UpdateEmailCommand, UserDto> {

    override fun execute(input: UpdateEmailCommand): UserDto {
        try {
            validateInput(input)

            val newEmail = input.email
            if(userRepository.existsByEmail(newEmail)) {
                throw ConflictException("User with email $newEmail already exists")
            }

            val userId = UserId.of(input.userId)
            val user = userRepository.findById(userId)
                ?: throw ResourceNotFoundException("User not found : $userId")

            val updatedUser = user.updateEmail(newEmail)

            val savedUser = userRepository.save(updatedUser)

            eventPublisher.publish(savedUser.domainEvents)

            return UserDto.from(savedUser)
        } catch (ex: BusinessRuleViolationException) {
            throw DomainBusinessRuleViolationException(ex.message ?: "")
        }
    }

    private fun validateInput(input: UpdateEmailCommand) {
        if (input.userId.isBlank()) {
            throw InvalidInputException("User id is required")
        }
        if (input.email.isBlank()) {
            throw InvalidInputException("User email is invalid")
        }
    }
}