package io.mine.walkdog.application.user.usecase

import io.mine.walkdog.application.common.InvalidInputException
import io.mine.walkdog.application.common.ResourceNotFoundException
import io.mine.walkdog.application.common.UseCase
import io.mine.walkdog.application.user.dto.UserDto
import io.mine.walkdog.application.user.port.UserRepository
import io.mine.walkdog.application.user.query.GetUserByEmailQuery

class GetUserByEmailUseCase(
    private val userRepository: UserRepository,
) : UseCase<GetUserByEmailQuery, UserDto> {

    override fun execute(input: GetUserByEmailQuery): UserDto {
        if (input.email.isBlank()){
            throw InvalidInputException("User email is required")
        }

        val email = input.email
        val user = userRepository.findByEmail(email)
            ?: throw ResourceNotFoundException("User not found : ${input.email}")

        return UserDto.from(user)
    }
}
