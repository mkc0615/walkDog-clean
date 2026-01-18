package io.mine.walkdog.interfaces.restApi.user.mapper

import io.mine.walkdog.application.user.command.ActivateUserCommand
import io.mine.walkdog.application.user.command.CreateUserCommand
import io.mine.walkdog.application.user.command.DeactivateUserCommand
import io.mine.walkdog.application.user.command.UpdateEmailCommand
import io.mine.walkdog.application.user.command.UpdateUserNameCommand
import io.mine.walkdog.application.user.dto.PageDto
import io.mine.walkdog.application.user.dto.UserDto
import io.mine.walkdog.application.user.query.GetUserByEmailQuery
import io.mine.walkdog.application.user.query.GetUserQuery
import io.mine.walkdog.application.user.query.SearchUserQuery
import io.mine.walkdog.interfaces.restApi.user.dto.inputs.CreateUserRequest
import io.mine.walkdog.interfaces.restApi.user.dto.inputs.UpdateEmailRequest
import io.mine.walkdog.interfaces.restApi.user.dto.inputs.UpdateUserNameRequest
import io.mine.walkdog.interfaces.restApi.user.dto.outputs.UserListResponse
import io.mine.walkdog.interfaces.restApi.user.dto.outputs.UserResponse
import org.apache.catalina.User
import org.springframework.stereotype.Component

@Component
class UserRestMapper {
    fun toCommand(request: CreateUserRequest) : CreateUserCommand {
        return CreateUserCommand(
            email = request.email,
            username = request.username,
            password = request.password,
        )
    }

    fun toCommand(userId: String, request: UpdateUserNameRequest): UpdateUserNameCommand {
        return UpdateUserNameCommand(
            userId = userId,
            username = request.username,
        )
    }

    fun toCommand(userId: String, request: UpdateEmailRequest): UpdateEmailCommand {
        return UpdateEmailCommand(
            userId = userId,
            email = request.newEmail
        )
    }

    fun toActivateCommand(userId: String) : ActivateUserCommand {
        return ActivateUserCommand(userId)
    }

    fun toDeactivateCommand(userId: String) : DeactivateUserCommand {
        return DeactivateUserCommand(userId)
    }

    fun toQuery(userId: String) : GetUserQuery {
        return GetUserQuery(userId = userId)
    }

    fun toEmailQuery(email: String) : GetUserByEmailQuery {
        return GetUserByEmailQuery(email = email)
    }

    fun toQuery(searchTerm: String, page: Int, size: Int): SearchUserQuery {
        return SearchUserQuery(
            searchTerm = searchTerm,
            page = page,
            size = size,
        )
    }

    fun toResponse(dto: UserDto) : UserResponse {
        return UserResponse(
            id = dto.id,
            username = dto.username,
            email = dto.email,
            status = dto.status,
            createdAt = dto.createdAt,
            updatedAt = dto.updatedAt,
        )
    }

    fun toListResponse(pageDto: PageDto<UserDto>) : UserListResponse {
        return UserListResponse(
            users = pageDto.content.map { toResponse(it) },
            page = pageDto.page,
            size = pageDto.size,
            totalElements = pageDto.totalElements,
            totalPages = pageDto.totalPages,
            hasNext = pageDto.hasNext,
            hasPrevious = pageDto.hasPrevious,
        )
    }
}
