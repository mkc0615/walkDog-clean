package io.mine.walkdog.application.user.usecase

import io.mine.walkdog.application.common.InvalidInputException
import io.mine.walkdog.application.common.ResourceNotFoundException
import io.mine.walkdog.application.common.UseCase
import io.mine.walkdog.application.user.dto.UserDto
import io.mine.walkdog.application.user.port.UserRepository
import io.mine.walkdog.application.user.query.GetUserQuery
import io.mine.walkdog.domain.user.UserId

class GetUserUseCase(
    private val userRepository: UserRepository,
) : UseCase<GetUserQuery, UserDto> {

    override fun execute(input: GetUserQuery): UserDto {
        if (input.userId.isBlank()){
            throw InvalidInputException("User id is required")
        }

        val userId = UserId.of(input.userId)
        val user = userRepository.findById(userId)
            ?: throw ResourceNotFoundException("User not found : $userId")

        return UserDto.from(user)
    }
}
