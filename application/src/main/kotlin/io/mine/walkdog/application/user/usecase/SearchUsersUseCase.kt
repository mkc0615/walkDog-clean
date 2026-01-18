package io.mine.walkdog.application.user.usecase

import io.mine.walkdog.application.common.InvalidInputException
import io.mine.walkdog.application.common.UseCase
import io.mine.walkdog.application.user.dto.PageDto
import io.mine.walkdog.application.user.dto.UserDto
import io.mine.walkdog.application.user.port.UserRepository
import io.mine.walkdog.application.user.query.SearchUserQuery
import kotlin.math.ceil

class SearchUsersUseCase(
    private val userRepository: UserRepository,
) : UseCase<SearchUserQuery, PageDto<UserDto>> {

    override fun execute(input: SearchUserQuery): PageDto<UserDto> {
        validateInput(input)

        val users = userRepository.findByNameContaining(
            searchTerm = input.searchTerm,
            page = input.page,
            size = input.size
        )

        val totalElements = userRepository.countByNameContaining(input.searchTerm)
        val totalPages = ceil(totalElements.toDouble() / input.size).toInt()

        val userDtos = users.map { user -> UserDto.from(user) }

        return PageDto(
            content = userDtos,
            page = input.page,
            size = input.size,
            totalElements = totalElements,
            totalPages = totalPages
        )
    }

    private fun validateInput(input: SearchUserQuery) {
        if (input.searchTerm.isBlank()) {
            throw InvalidInputException("Search query cannot be blank")
        }
        if (input.page < 0) {
            throw InvalidInputException("Page must be greater than zero")
        }
        if (input.size <= 0){
            throw InvalidInputException("Size must be greater than zero")
        }
        if (input.size > 1000) {
            throw InvalidInputException("Size must be greater than 1000 characters")
        }
    }
}
