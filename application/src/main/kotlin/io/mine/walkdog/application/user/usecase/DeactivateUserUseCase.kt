package io.mine.walkdog.application.user.usecase

import io.mine.walkdog.application.common.DomainBusinessRuleViolationException
import io.mine.walkdog.application.common.InvalidInputException
import io.mine.walkdog.application.common.ResourceNotFoundException
import io.mine.walkdog.application.common.UseCase
import io.mine.walkdog.application.user.command.DeactivateUserCommand
import io.mine.walkdog.application.user.dto.UserDto
import io.mine.walkdog.application.user.port.UserEventPublisher
import io.mine.walkdog.application.user.port.UserRepository
import io.mine.walkdog.domain.common.BusinessRuleViolationException
import io.mine.walkdog.domain.user.UserId

class DeactivateUserUseCase(
    private val userRepository: UserRepository,
    private val eventPublisher: UserEventPublisher
) : UseCase<DeactivateUserCommand, UserDto> {
    override fun execute(input: DeactivateUserCommand): UserDto {
        try {
            if (input.userId.isBlank()) {
                throw InvalidInputException("User Id cannot be blank")
            }

            val userId = UserId.of(input.userId)
            val user = userRepository.findById(userId)
                ?: throw ResourceNotFoundException("User not found : $userId")

            val deactivatedUser = user.deactivate()

            val savedUser = userRepository.save(deactivatedUser)

            eventPublisher.publish(savedUser.domainEvents)

            return UserDto.from(savedUser)
        } catch (e: BusinessRuleViolationException) {
            throw DomainBusinessRuleViolationException(e.message ?: "")
        }
    }
}