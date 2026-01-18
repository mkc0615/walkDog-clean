package io.mine.walkdog.application.user.usecase

import io.mine.walkdog.application.common.DomainBusinessRuleViolationException
import io.mine.walkdog.application.common.InvalidInputException
import io.mine.walkdog.application.common.ResourceNotFoundException
import io.mine.walkdog.application.common.UseCase
import io.mine.walkdog.application.user.command.ActivateUserCommand
import io.mine.walkdog.application.user.dto.UserDto
import io.mine.walkdog.application.user.port.UserEventPublisher
import io.mine.walkdog.application.user.port.UserRepository
import io.mine.walkdog.domain.common.BusinessRuleViolationException
import io.mine.walkdog.domain.user.UserId

class ActivateUserUseCase(
    private val userRepository: UserRepository,
    private val eventPublisher: UserEventPublisher
) : UseCase<ActivateUserCommand, UserDto> {

    override fun execute(input: ActivateUserCommand): UserDto {
        try {
            if (input.userId.isBlank()) {
                throw InvalidInputException("User id is required")
            }

            val userId = UserId.of(input.userId)
            val user = userRepository.findById(userId)
                ?: throw ResourceNotFoundException("User not found : $userId")

            val activatedUser = user.activate()

            val savedUser = userRepository.save(activatedUser)

            eventPublisher.publish(savedUser.domainEvents)

            return UserDto.from(savedUser)
        } catch (ex: BusinessRuleViolationException) {
            throw DomainBusinessRuleViolationException(ex.message ?: "")
        }
    }
}
